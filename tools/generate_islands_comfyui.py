#!/usr/bin/env python3
"""
HaloHanzi Island World Map Auto-Generator (Local ComfyUI + DreamShaperXL Lightning)
Generates unique 704x1472 tall vertical 2.5D island backdrops (`island_bab_<N>.webp`)
for each chapter in `docs/ISLAND_WORLDS_MASTER_PLAN.md` (and optional HSK 5-6 plan).

Usage:
    python3 tools/generate_islands_comfyui.py --start 1 --end 16
    python3 tools/generate_islands_comfyui.py --start 17 --end 30
"""

import argparse
import json
import os
import re
import subprocess
import sys
import time
from pathlib import Path
from PIL import Image

REPO_ROOT = Path(__file__).resolve().parent.parent
MASTER_PLAN_PATH = REPO_ROOT / "docs" / "ISLAND_WORLDS_MASTER_PLAN.md"
FULL_PLAN_FALLBACK = Path("/tmp/ISLAND_WORLDS_MASTER_PLAN_FULL.md")
DRAWABLE_DIR = REPO_ROOT / "app" / "src" / "main" / "res" / "drawable"
COMFY_OUTPUT_DIR = Path("/mnt/c/Users/Pongo/AppData/Local/Comfy-Desktop/ComfyUI-Shared/output")
WIN_TEMP_PAYLOAD = Path("/mnt/c/Users/Pongo/AppData/Local/Temp/halohanzi_comfy_payload.json")
WIN_TEMP_PAYLOAD_WIN = r"C:\Users\Pongo\AppData\Local\Temp\halohanzi_comfy_payload.json"

COMFY_URL = "http://127.0.0.1:8188"
CHECKPOINT = "DreamShaperXL_Lightning-SFW.safetensors"

NEGATIVE_PROMPT = (
    "single small round island, giant central tower blocking road, text, letters, numbers, "
    "UI buttons, HUD, icons, coins, markers, watermark, signature, blurry, dark, muddy, ugly, "
    "photorealistic photo, split panels, collage"
)

# Curated rich English visual prompts for HSK 1 (Bab 1-16) & key chapters so SDXL renders
# unmistakable, distinct landmarks with zero Indonesian translation ambiguity.
CURATED_PROMPTS = {
    1: ("Era 1 Dawn of Nature, sunlit green morning dew meadow island, sparkling crystal stream, wooden greeting arch, cozy timber hut, blossoming wildflowers, turquoise lagoon shore", "fresh lime green grass, sky blue water, sunny yellow wildflowers"),
    2: ("Era 1 Dawn of Nature, lush terraced green grass hillside island, gentle wooden fences, grazing white sheep, blooming clover meadows, rustic wooden footbridge over a clear brook", "vibrant emerald meadow, turquoise stream, warm cream wood"),
    3: ("Era 1 Dawn of Nature, serene emerald bamboo valley island, tall swaying green bamboo groves, stone lantern path, wooden tea pavilion by a clear pond, mossy boulders", "jade bamboo green, misty cyan water, warm timber brown"),
    4: ("Era 1 Dawn of Nature, winding crystal river delta island, miniature wooden waterwheel, stepping stones, clear waterfalls, weeping willow trees along sandy riverbanks", "sparkling aqua water, sunlit leaf green, warm sandy shore"),
    5: ("Era 1 Dawn of Nature, first cozy timber village island, cute thatched-roof wooden cottages with warm glowing windows, vegetable gardens, wooden well, stone plaza", "warm honey wood, sunlit meadow green, terracotta accents"),
    6: ("Era 1 Dawn of Nature, sunny tropical coconut cove island, leaning palm trees, golden sandy beaches, turquoise coral shallows, colorful wooden fishing boats and tiki pier", "bright turquoise ocean, golden sand, tropical palm green"),
    7: ("Era 1 Dawn of Nature, abundant tropical fruit orchard island, lush orange, peach and apple trees heavy with colorful fruit, wooden harvest baskets, rustic cider barn", "orchard green, sunny orange and coral red fruit accents"),
    8: ("Era 1 Dawn of Nature, charming riverside boat market island, colorful striped market canopies along a stone pier, wooden sampan boats filled with fresh produce, lanterns", "vibrant turquoise bay, cheerful coral and yellow awnings"),
    9: ("Era 1 Dawn of Nature, breezy sunlit windmill hill island, two charming wooden Dutch-style windmills with spinning white sails, golden wheat patches, wooden fences", "golden wheat yellow, crisp sky blue, fresh meadow green"),
    10: ("Era 1 Dawn of Nature, colorful wildflower botanical garden island, vibrant lavender, tulip and sunflower terraces, white wooden gazebo, stone garden fountain, butterflies", "pastel pink, sunny yellow, lavender purple, lush green"),
    11: ("Era 1 Dawn of Nature, tranquil pink lotus lake island, crystal clear emerald pond covered in blooming pink lotus flowers and lily pads, red curved wooden bridge, koi pond", "lotus pink, emerald lily green, serene turquoise water"),
    12: ("Era 1 Dawn of Nature, coastal red-and-white striped lighthouse beach island, rocky cliffs with sea spray, wooden boardwalk, seagulls, sailboats in bright blue ocean", "crisp red and white lighthouse, bright azure ocean, warm sand"),
    13: ("Era 1 Dawn of Nature, cozy fishermen harbor pier island, sturdy wooden docks, drying fishing nets, cute blue-roofed boathouses, anchored wooden sailboats, wooden crates", "nautical blue, warm weathered timber, sunny turquoise cove"),
    14: ("Era 1 Dawn of Nature, crisp highland young pine forest island, tall conical evergreen pine trees, rocky mossy ledges, log cabin ranger lodge, wooden suspension bridge", "deep pine emerald, warm cedar brown, clear alpine stream"),
    15: ("Era 1 Dawn of Nature, sunlit rainbow waterfall valley island, cascading turquoise waterfalls plunging into a sparkling pool, misty sunlit rainbow arc, lush fern cliffs", "prism pastel accents, vivid emerald cliffs, sparkling cyan mist"),
    16: ("Era 1 Dawn of Nature, grand sunlit dawn gateway island, carved wooden triumphal arch covered in blooming vines, twin stone beacon towers, ceremonial cobblestone avenue, harbor", "golden sunrise light, lush emerald cliffs, turquoise bay"),
}


def era_style_hint(unit_num: int) -> str:
    if unit_num <= 16:
        return "Era 1 Dawn of Nature tropical sunlit meadow and wooden village island, turquoise coastal ocean"
    if unit_num <= 30:
        return "Era 2 Prehistoric Ancient Megalithic island, mossy standing stones, warm terracotta cliffs, ancient fern jungle, emerald lagoon"
    if unit_num <= 55:
        return "Era 3 Classical Silk Road and Ancient Dynasty Wonder island, golden sandstone, ornate curved pavilion roofs, red lanterns, oasis bay"
    if unit_num <= 105:
        return "Era 4 Maritime Steampunk island, brass gears embedded in rocky cliffs, copper steam pipes, terracotta workshops, wrought-iron arched bridge, turquoise sea"
    if unit_num <= 185:
        return "Era 5 Eco-Futuristic Metropolis island, sleek white glass domes, solar gardens, glowing cyan waterways, skywalks, vibrant sunlit futuristic architecture"
    return "Era 6 Mythic Floating Celestial Fantasy island, glowing jade pagodas, bioluminescent crystal trees, golden cloud sea, aurora sky"


def parse_master_plan() -> dict:
    chapters = {}
    for path in (MASTER_PLAN_PATH, FULL_PLAN_FALLBACK):
        if not path.exists():
            continue
        text = path.read_text(encoding="utf-8")
        for line in text.splitlines():
            m = re.match(
                r"^\|\s*\*\*(\d+)\*\*\s*\|\s*([^|]+)\|\s*([^|]+)\|\s*\*\*([^*]+)\*\*\s*\|\s*([^|]+)\|\s*([^|]+)\|",
                line.strip(),
            )
            if m:
                num = int(m.group(1))
                chapters[num] = {
                    "unit": num,
                    "title": m.group(2).strip(),
                    "biome": m.group(3).strip(),
                    "island_name": m.group(4).strip(),
                    "palette": m.group(5).strip(),
                    "landmarks": m.group(6).strip(),
                }
    return chapters


def build_prompt(unit_num: int, meta: dict | None) -> str:
    if unit_num in CURATED_PROMPTS:
        theme_desc, palette_desc = CURATED_PROMPTS[unit_num]
    elif meta:
        era_hint = era_style_hint(unit_num)
        theme_desc = f"{era_hint}, {meta['biome']}, {meta['island_name']}, featuring {meta['landmarks']}"
        palette_desc = f"vibrant harmonious color palette inspired by {meta['palette']}, sunlit ocean foam and layered cliffs"
    else:
        theme_desc = f"{era_style_hint(unit_num)}, unique fantasy adventure island chapter {unit_num}"
        palette_desc = "bright turquoise sea, sunlit lush terrain, warm architectural details"

    return (
        f"tall vertical top-down 2.5D casual mobile game level map, elongated lush {theme_desc} "
        f"stretching from bottom to top, one wide winding S-curve cream cobblestone road snaking "
        f"continuously from the bottom edge all the way to the top edge with open space along the road, "
        f"{palette_desc}, bright sunlit vibrant colors, crisp clean stylized game map art, high detail, "
        f"masterpiece, NO text, NO letters, NO UI buttons, NO numbers, NO icons, NO circles on road"
    )


def win_curl_get(url: str) -> str:
    res = subprocess.run(
        ["cmd.exe", "/c", "curl", "-s", url],
        capture_output=True,
        text=True,
        timeout=30,
    )
    return res.stdout.strip()


def win_curl_post_file(url: str, win_json_path: str) -> str:
    res = subprocess.run(
        [
            "cmd.exe",
            "/c",
            "curl",
            "-s",
            "-X",
            "POST",
            url,
            "-H",
            "Content-Type: application/json",
            "-d",
            f"@{win_json_path}",
        ],
        capture_output=True,
        text=True,
        timeout=30,
    )
    return res.stdout.strip()


def queue_comfy_island(unit_num: int, prompt_text: str, seed: int) -> str:
    prefix = f"halohanzi_island_bab_{unit_num}"
    workflow = {
        "prompt": {
            "3": {
                "class_type": "KSampler",
                "inputs": {
                    "cfg": 2.0,
                    "denoise": 1.0,
                    "latent_image": ["5", 0],
                    "model": ["4", 0],
                    "negative": ["7", 0],
                    "positive": ["6", 0],
                    "sampler_name": "dpmpp_sde",
                    "scheduler": "karras",
                    "seed": seed,
                    "steps": 6,
                },
            },
            "4": {
                "class_type": "CheckpointLoaderSimple",
                "inputs": {"ckpt_name": CHECKPOINT},
            },
            "5": {
                "class_type": "EmptyLatentImage",
                "inputs": {"batch_size": 1, "height": 1472, "width": 704},
            },
            "6": {
                "class_type": "CLIPTextEncode",
                "inputs": {"clip": ["4", 1], "text": prompt_text},
            },
            "7": {
                "class_type": "CLIPTextEncode",
                "inputs": {"clip": ["4", 1], "text": NEGATIVE_PROMPT},
            },
            "8": {
                "class_type": "VAEDecode",
                "inputs": {"samples": ["3", 0], "vae": ["4", 2]},
            },
            "9": {
                "class_type": "SaveImage",
                "inputs": {"filename_prefix": prefix, "images": ["8", 0]},
            },
        }
    }
    WIN_TEMP_PAYLOAD.write_text(json.dumps(workflow), encoding="utf-8")
    raw = win_curl_post_file(f"{COMFY_URL}/prompt", WIN_TEMP_PAYLOAD_WIN)
    data = json.loads(raw)
    if "prompt_id" not in data:
        raise RuntimeError(f"ComfyUI rejected prompt for Bab {unit_num}: {raw}")
    return data["prompt_id"]


def wait_for_output(prompt_id: str, timeout_sec: int = 240) -> Path:
    t0 = time.time()
    while time.time() - t0 < timeout_sec:
        raw = win_curl_get(f"{COMFY_URL}/history/{prompt_id}")
        if raw and raw != "{}":
            hist = json.loads(raw)
            if prompt_id in hist:
                outputs = hist[prompt_id].get("outputs", {})
                for node_out in outputs.values():
                    images = node_out.get("images", [])
                    if images:
                        fname = images[0]["filename"]
                        sub = images[0].get("subfolder", "")
                        out_path = COMFY_OUTPUT_DIR / sub / fname if sub else COMFY_OUTPUT_DIR / fname
                        if out_path.exists():
                            return out_path
        time.sleep(2.0)
    raise TimeoutError(f"Timed out waiting for ComfyUI prompt_id={prompt_id}")


def convert_to_webp(png_path: Path, webp_path: Path, quality: int = 82) -> float:
    with Image.open(png_path) as im:
        rgb = im.convert("RGB")
        if rgb.size != (704, 1472):
            rgb = rgb.resize((704, 1472), Image.Resampling.LANCZOS)
        rgb.save(webp_path, "WEBP", quality=quality, method=6)
    # Verify output WebP is valid & readable
    with Image.open(webp_path) as check:
        check.verify()
    return webp_path.stat().st_size / 1024.0


def main():
    parser = argparse.ArgumentParser(description="Generate unique HaloHanzi Island WebP backdrops via local ComfyUI.")
    parser.add_argument("--start", type=int, required=True, help="Start chapter number (inclusive)")
    parser.add_argument("--end", type=int, required=True, help="End chapter number (inclusive)")
    parser.add_argument("--quality", type=int, default=82, help="WebP quality (default: 82)")
    parser.add_argument("--force", action="store_true", help="Regenerate even if WebP already exists")
    args = parser.parse_args()

    DRAWABLE_DIR.mkdir(parents=True, exist_ok=True)
    chapters = parse_master_plan()
    print(f"Loaded {len(chapters)} chapters from master plan.")

    # Quick health check
    stats = win_curl_get(f"{COMFY_URL}/system_stats")
    if not stats:
        print("ERROR: ComfyUI not reachable at http://127.0.0.1:8188", file=sys.stderr)
        sys.exit(1)

    generated = 0
    skipped = 0
    total_kb = 0.0
    batch_t0 = time.time()

    for unit_num in range(args.start, args.end + 1):
        out_webp = DRAWABLE_DIR / f"island_bab_{unit_num}.webp"
        if out_webp.exists() and not args.force:
            kb = out_webp.stat().st_size / 1024.0
            print(f"[SKIP] Bab {unit_num:3d} -> {out_webp.name} already exists ({kb:.1f} KB)")
            skipped += 1
            total_kb += kb
            continue

        meta = chapters.get(unit_num)
        prompt_text = build_prompt(unit_num, meta)
        seed = 810000 + unit_num * 1337
        t_item = time.time()
        print(f"[GEN ] Bab {unit_num:3d} ({meta['island_name'] if meta else 'Island'}) ...", flush=True)
        prompt_id = queue_comfy_island(unit_num, prompt_text, seed)
        png_path = wait_for_output(prompt_id)
        kb = convert_to_webp(png_path, out_webp, quality=args.quality)
        elapsed = time.time() - t_item
        print(f"[DONE] Bab {unit_num:3d} -> {out_webp.name} ({kb:.1f} KB, {elapsed:.1f}s)", flush=True)
        generated += 1
        total_kb += kb

    if WIN_TEMP_PAYLOAD.exists():
        WIN_TEMP_PAYLOAD.unlink()

    total_time = time.time() - batch_t0
    print(
        f"\nBatch Bab {args.start}..{args.end} COMPLETE! "
        f"Generated: {generated}, Skipped: {skipped}, Total Size: {total_kb:.1f} KB, Time: {total_time:.1f}s"
    )


if __name__ == "__main__":
    main()
