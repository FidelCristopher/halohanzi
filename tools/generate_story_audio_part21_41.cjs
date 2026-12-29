const fs = require('fs');
const path = require('path');
const { MsEdgeTTS, OUTPUT_FORMAT } = require('/tmp/tts-node/node_modules/msedge-tts');

const REPO_ROOT = process.cwd();
const STORY_DIR = path.join(REPO_ROOT, 'app/src/main/java/com/example/chineselearning/data/repository');
const OUT_BASE = path.join(REPO_ROOT, 'app/src/main/assets/story_audio');

const START_PART = 21;
const END_PART = 41;
const CONCURRENCY = 6;
const MAX_RETRIES = 4;

function unescapeKt(str) {
  return str.replace(/\\"/g, '"').replace(/\\n/g, ' ').replace(/\\\\/g, '\\').trim();
}

function parseStories() {
  const tasks = [];
  for (let p = START_PART; p <= END_PART; p++) {
    const filePath = path.join(STORY_DIR, `MandarinBeanStoriesPart${p}.kt`);
    if (!fs.existsSync(filePath)) {
      console.error(`Missing file: ${filePath}`);
      continue;
    }
    const content = fs.readFileSync(filePath, 'utf8');
    // Split by Story(
    const storyMatches = [...content.matchAll(/Story\s*\(\s*id\s*=\s*"([^"]+)"/g)];
    for (let i = 0; i < storyMatches.length; i++) {
      const storyId = storyMatches[i][1];
      const startIdx = storyMatches[i].index;
      const endIdx = i + 1 < storyMatches.length ? storyMatches[i + 1].index : content.length;
      const block = content.slice(startIdx, endIdx);

      // Extract Sentence( id = "...", hanzi = "..." )
      const sentRe = /Sentence\s*\(\s*id\s*=\s*"([^"]+)"\s*,\s*hanzi\s*=\s*"((?:[^"\\]|\\.)*)"/g;
      let m;
      while ((m = sentRe.exec(block)) !== null) {
        const sentenceId = m[1];
        const hanzi = unescapeKt(m[2]);
        if (hanzi) {
          tasks.push({ part: p, storyId, sentenceId, hanzi });
        }
      }
    }
  }
  return tasks;
}

async function synthOne(task) {
  const dir = path.join(OUT_BASE, task.storyId);
  const outPath = path.join(dir, `${task.sentenceId}.mp3`);

  if (fs.existsSync(outPath) && fs.statSync(outPath).size > 1024) {
    return 'skipped';
  }

  fs.mkdirSync(dir, { recursive: true });

  let lastErr;
  for (let attempt = 1; attempt <= MAX_RETRIES; attempt++) {
    try {
      const tts = new MsEdgeTTS();
      await tts.setMetadata('zh-CN-XiaoxiaoNeural', OUTPUT_FORMAT.AUDIO_24KHZ_48KBITRATE_MONO_MP3);
      const safeText = task.hanzi.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
      const { audioStream } = tts.toStream(safeText, { rate: '-30%' });
      const chunks = [];
      await new Promise((resolve, reject) => {
        audioStream.on('data', (c) => chunks.push(c));
        audioStream.on('end', resolve);
        audioStream.on('error', reject);
      });
      const buf = Buffer.concat(chunks);
      if (buf.length <= 1024) {
        throw new Error(`Audio too small (${buf.length} bytes)`);
      }
      fs.writeFileSync(outPath, buf);
      return 'generated';
    } catch (err) {
      lastErr = err;
      await new Promise((r) => setTimeout(r, 800 * attempt));
    }
  }
  throw new Error(`Failed ${task.storyId}/${task.sentenceId}: ${lastErr?.message || lastErr}`);
}

async function main() {
  const tasks = parseStories();
  console.log(`Parsed ${tasks.length} sentences across Part ${START_PART}..${END_PART}`);

  let idx = 0;
  let generated = 0;
  let skipped = 0;
  const failures = [];

  async function worker() {
    while (true) {
      const myIdx = idx++;
      if (myIdx >= tasks.length) break;
      const t = tasks[myIdx];
      try {
        const res = await synthOne(t);
        if (res === 'generated') generated++;
        else skipped++;
      } catch (e) {
        failures.push(e.message);
        console.error(e.message);
      }
      const done = generated + skipped + failures.length;
      if (done % 50 === 0 || done === tasks.length) {
        console.log(`Progress: ${done}/${tasks.length} (gen=${generated}, skip=${skipped}, fail=${failures.length})`);
      }
    }
  }

  await Promise.all(Array.from({ length: CONCURRENCY }, () => worker()));
  console.log(`DONE: total=${tasks.length}, generated=${generated}, skipped=${skipped}, failures=${failures.length}`);
  if (failures.length > 0) {
    process.exit(1);
  }
}

main().catch((e) => {
  console.error(e);
  process.exit(1);
});
