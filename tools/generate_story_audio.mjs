#!/usr/bin/env node
/**
 * Generate offline story voice-over MP3 files using Microsoft Edge Neural TTS:
 *   voice:  zh-CN-XiaoxiaoNeural
 *   format: audio-24khz-48kbitrate-mono-mp3
 *   rate:   -30%
 *
 * Output: app/src/main/assets/story_audio/{storyId}/{sentenceId}.mp3
 *
 * Usage:
 *   node tools/generate_story_audio.mjs --start 1 --end 20 --concurrency 6
 */

import fs from "fs";
import path from "path";
import { createRequire } from "module";

const require = createRequire(import.meta.url);
const { MsEdgeTTS, OUTPUT_FORMAT } = require("/tmp/tts-node/node_modules/msedge-tts");

const REPO_DIR = "app/src/main/java/com/example/chineselearning/data/repository";
const OUT_ROOT = "app/src/main/assets/story_audio";

function parseArgs() {
  const args = process.argv.slice(2);
  let start = 1;
  let end = 20;
  let concurrency = 6;
  for (let i = 0; i < args.length; i++) {
    if (args[i] === "--start" && args[i + 1]) start = parseInt(args[++i], 10);
    else if (args[i] === "--end" && args[i + 1]) end = parseInt(args[++i], 10);
    else if (args[i] === "--concurrency" && args[i + 1]) concurrency = parseInt(args[++i], 10);
  }
  return { start, end, concurrency };
}

function extractStoriesFromFile(filePath) {
  const txt = fs.readFileSync(filePath, "utf-8");
  const tasks = [];

  // Split by line-start `Story(` blocks (avoid splitting inside comments)
  const storyParts = txt.split(/^[ \t]*Story\s*\(/m);
  for (let i = 1; i < storyParts.length; i++) {
    const block = storyParts[i];
    const idMatch = block.match(/\bid\s*=\s*"([^"]+)"/);
    if (!idMatch) continue;
    const storyId = idMatch[1];

    // Find all Sentence(...) blocks within this story (both named and positional args)
    const sentRegex = /\bSentence\s*\(\s*(?:id\s*=\s*)?"([^"]+)"\s*,\s*(?:hanzi\s*=\s*)?"((?:[^"\\]|\\.)*)"/g;
    let m;
    while ((m = sentRegex.exec(block)) !== null) {
      const sentenceId = m[1];
      const hanzi = m[2].replace(/\\"/g, '"').replace(/\\n/g, " ").trim();
      if (hanzi.length > 0 && /[\u4e00-\u9fffA-Za-z0-9]/.test(hanzi)) {
        tasks.push({ storyId, sentenceId, hanzi });
      }
    }
  }
  return tasks;
}

async function synthesizeOne(task, maxRetries = 4) {
  const dir = path.join(OUT_ROOT, task.storyId);
  const outFile = path.join(dir, `${task.sentenceId}.mp3`);

  if (fs.existsSync(outFile) && fs.statSync(outFile).size > 1024) {
    return "skipped";
  }

  fs.mkdirSync(dir, { recursive: true });

  for (let attempt = 1; attempt <= maxRetries; attempt++) {
    try {
      const tts = new MsEdgeTTS();
      await tts.setMetadata(
        "zh-CN-XiaoxiaoNeural",
        OUTPUT_FORMAT.AUDIO_24KHZ_48KBITRATE_MONO_MP3
      );
      const { audioStream } = tts.toStream(task.hanzi, { rate: "-30%" });
      const chunks = [];
      await new Promise((resolve, reject) => {
        const timer = setTimeout(() => reject(new Error("Stream timeout (15s)")), 15000);
        audioStream.on("data", (c) => chunks.push(c));
        audioStream.on("end", () => { clearTimeout(timer); resolve(); });
        audioStream.on("error", (err) => { clearTimeout(timer); reject(err); });
      });
      const buf = Buffer.concat(chunks);
      if (buf.length <= 1024) {
        throw new Error(`Audio too small (${buf.length} bytes)`);
      }
      fs.writeFileSync(outFile, buf);
      return "generated";
    } catch (err) {
      if (attempt === maxRetries) {
        throw new Error(`Failed ${task.storyId}/${task.sentenceId}: ${err.message}`);
      }
      await new Promise((r) => setTimeout(r, 800 * attempt));
    }
  }
}

async function main() {
  const { start, end, concurrency } = parseArgs();
  const allTasks = [];

  for (let n = start; n <= end; n++) {
    const file = path.join(REPO_DIR, `MandarinBeanStoriesPart${n}.kt`);
    if (fs.existsSync(file)) {
      allTasks.push(...extractStoriesFromFile(file));
    }
  }

  console.log(`Parts ${start}..${end}: found ${allTasks.length} sentences (concurrency=${concurrency})`);

  let idx = 0;
  let generated = 0;
  let skipped = 0;
  let failed = 0;

  async function worker() {
    while (true) {
      const myIdx = idx++;
      if (myIdx >= allTasks.length) break;
      const task = allTasks[myIdx];
      try {
        const res = await synthesizeOne(task);
        if (res === "generated") generated++;
        else skipped++;
      } catch (e) {
        failed++;
        console.error(e.message);
      }
      const done = generated + skipped + failed;
      if (done % 50 === 0 || done === allTasks.length) {
        console.log(`Progress: ${done}/${allTasks.length} (gen=${generated}, skip=${skipped}, fail=${failed})`);
      }
    }
  }

  const workers = Array.from({ length: concurrency }, () => worker());
  await Promise.all(workers);

  console.log(`DONE! total=${allTasks.length}, generated=${generated}, skipped=${skipped}, failed=${failed}`);
  if (failed > 0) process.exit(1);
}

main().catch((e) => {
  console.error(e);
  process.exit(1);
});
