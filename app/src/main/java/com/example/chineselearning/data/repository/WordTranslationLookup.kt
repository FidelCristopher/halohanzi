package com.example.chineselearning.data.repository

import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.Word
import java.util.Locale

data class WordTranslationEntry(
    val hanzi: String,
    val pinyin: String,
    val translation: String
)

/**
 * Lightweight dictionary lookup indexing vocabulary from all chapters in [LearningRepository.units]
 * plus a curated fallback map of high-frequency Indonesian <-> Mandarin words.
 * Supports long-press inline word translation across all HSK 1-5 chapters.
 */
object WordTranslationLookup {

    private val commonFallbackEntries: List<WordTranslationEntry> = listOf(
        // Pronouns & people
        WordTranslationEntry("我", "wǒ", "saya / aku"),
        WordTranslationEntry("你", "nǐ", "kamu / Anda"),
        WordTranslationEntry("您", "nín", "Anda (sopan)"),
        WordTranslationEntry("他", "tā", "dia (laki-laki)"),
        WordTranslationEntry("她", "tā", "dia (perempuan)"),
        WordTranslationEntry("它", "tā", "ia / itu (benda)"),
        WordTranslationEntry("我们", "wǒmen", "kami / kita"),
        WordTranslationEntry("你们", "nǐmen", "kalian"),
        WordTranslationEntry("他们", "tāmen", "mereka"),
        WordTranslationEntry("人", "rén", "orang"),
        WordTranslationEntry("朋友", "péngyou", "teman"),
        WordTranslationEntry("老师", "lǎoshī", "guru"),
        WordTranslationEntry("学生", "xuésheng", "siswa / murid / pelajar"),
        WordTranslationEntry("同学", "tóngxué", "teman sekelas"),
        WordTranslationEntry("同事", "tóngshì", "rekan kerja"),
        WordTranslationEntry("医生", "yīshēng", "dokter"),
        WordTranslationEntry("爸爸", "bàba", "ayah"),
        WordTranslationEntry("妈妈", "māma", "ibu"),
        WordTranslationEntry("哥哥", "gēge", "kakak laki-laki"),
        WordTranslationEntry("姐姐", "jiějie", "kakak perempuan"),
        WordTranslationEntry("弟弟", "dìdi", "adik laki-laki"),
        WordTranslationEntry("妹妹", "mèimei", "adik perempuan"),
        WordTranslationEntry("孩子", "háizi", "anak"),
        WordTranslationEntry("大家", "dàjiā", "semua orang"),
        WordTranslationEntry("自己", "zìjǐ", "diri sendiri"),

        // Core verbs & auxiliaries
        WordTranslationEntry("是", "shì", "adalah"),
        WordTranslationEntry("有", "yǒu", "ada / punya / memiliki"),
        WordTranslationEntry("在", "zài", "di / berada / sedang"),
        WordTranslationEntry("去", "qù", "pergi"),
        WordTranslationEntry("来", "lái", "datang"),
        WordTranslationEntry("吃", "chī", "makan"),
        WordTranslationEntry("喝", "hē", "minum"),
        WordTranslationEntry("看", "kàn", "melihat / menonton / membaca"),
        WordTranslationEntry("听", "tīng", "mendengar / mendengarkan"),
        WordTranslationEntry("说", "shuō", "berbicara / berkata"),
        WordTranslationEntry("读", "dú", "membaca"),
        WordTranslationEntry("写", "xiě", "menulis"),
        WordTranslationEntry("学", "xué", "belajar"),
        WordTranslationEntry("学习", "xuéxí", "belajar"),
        WordTranslationEntry("工作", "gōngzuò", "bekerja / pekerjaan"),
        WordTranslationEntry("做", "zuò", "melakukan / membuat"),
        WordTranslationEntry("买", "mǎi", "membeli"),
        WordTranslationEntry("卖", "mài", "menjual"),
        WordTranslationEntry("喜欢", "xǐhuan", "suka / menyukai"),
        WordTranslationEntry("爱", "ài", "cinta / mencintai"),
        WordTranslationEntry("想", "xiǎng", "ingin / mau / berpikir / rindu"),
        WordTranslationEntry("要", "yào", "mau / perlu / akan"),
        WordTranslationEntry("会", "huì", "bisa / dapat / akan"),
        WordTranslationEntry("能", "néng", "bisa / dapat / mampu"),
        WordTranslationEntry("可以", "kěyǐ", "boleh / dapat"),
        WordTranslationEntry("应该", "yīnggāi", "seharusnya / sebaiknya"),
        WordTranslationEntry("必须", "bìxū", "harus / wajib"),
        WordTranslationEntry("知道", "zhīdào", "tahu / mengetahui"),
        WordTranslationEntry("认识", "rènshi", "kenal / mengenal"),
        WordTranslationEntry("觉得", "juéde", "merasa / berpendapat"),
        WordTranslationEntry("希望", "xīwàng", "berharap / harapan"),
        WordTranslationEntry("帮助", "bāngzhù", "membantu / bantuan"),
        WordTranslationEntry("准备", "zhǔnbèi", "bersiap / menyiapkan"),
        WordTranslationEntry("开始", "kāishǐ", "mulai / memulai"),
        WordTranslationEntry("结束", "jiéshù", "selesai / berakhir"),
        WordTranslationEntry("完成", "wánchéng", "menyelesaikan"),
        WordTranslationEntry("参加", "cānjiā", "mengikuti / berpartisipasi"),
        WordTranslationEntry("使用", "shǐyòng", "menggunakan / memakai"),
        WordTranslationEntry("需要", "xūyào", "membutuhkan / perlu"),
        WordTranslationEntry("给", "gěi", "memberi / untuk"),
        WordTranslationEntry("找", "zhǎo", "mencari"),
        WordTranslationEntry("问", "wèn", "bertanya"),
        WordTranslationEntry("回答", "huídá", "menjawab / jawaban"),
        WordTranslationEntry("告诉", "gàosu", "memberitahu"),
        WordTranslationEntry("叫", "jiào", "bernama / memanggil"),
        WordTranslationEntry("住", "zhù", "tinggal"),
        WordTranslationEntry("坐", "zuò", "duduk / naik"),
        WordTranslationEntry("走", "zǒu", "berjalan / pergi"),
        WordTranslationEntry("跑", "pǎo", "berlari"),
        WordTranslationEntry("睡觉", "shuìjiào", "tidur"),
        WordTranslationEntry("休息", "xiūxi", "istirahat"),
        WordTranslationEntry("玩", "wán", "bermain"),
        WordTranslationEntry("笑", "xiào", "tersenyum / tertawa"),
        WordTranslationEntry("哭", "kū", "menangis"),

        // Negation, adverbs, conjunctions, prepositions, particles
        WordTranslationEntry("不", "bù", "tidak"),
        WordTranslationEntry("没", "méi", "belum / tidak"),
        WordTranslationEntry("没有", "méiyǒu", "tidak ada / tidak punya"),
        WordTranslationEntry("很", "hěn", "sangat"),
        WordTranslationEntry("非常", "fēicháng", "sangat / luar biasa"),
        WordTranslationEntry("太", "tài", "terlalu"),
        WordTranslationEntry("也", "yě", "juga"),
        WordTranslationEntry("都", "dōu", "semua / semuanya"),
        WordTranslationEntry("还", "hái", "masih"),
        WordTranslationEntry("已经", "yǐjīng", "sudah / telah"),
        WordTranslationEntry("正在", "zhèngzài", "sedang"),
        WordTranslationEntry("常常", "chángcháng", "sering"),
        WordTranslationEntry("总是", "zǒngshì", "selalu"),
        WordTranslationEntry("一起", "yìqǐ", "bersama"),
        WordTranslationEntry("和", "hé", "dan / dengan"),
        WordTranslationEntry("跟", "gēn", "dengan / bersama"),
        WordTranslationEntry("或者", "huòzhě", "atau"),
        WordTranslationEntry("因为", "yīnwèi", "karena"),
        WordTranslationEntry("所以", "suǒyǐ", "jadi / maka / oleh karena itu"),
        WordTranslationEntry("但是", "dànshì", "tetapi / tapi / namun"),
        WordTranslationEntry("虽然", "suīrán", "meskipun / walaupun"),
        WordTranslationEntry("如果", "rúguǒ", "jika / kalau / apabila"),
        WordTranslationEntry("从", "cóng", "dari"),
        WordTranslationEntry("到", "dào", "ke / sampai"),
        WordTranslationEntry("为", "wèi", "untuk / demi"),
        WordTranslationEntry("为了", "wèile", "demi / agar / untuk"),
        WordTranslationEntry("比", "bǐ", "dibanding / lebih dari"),
        WordTranslationEntry("的", "de", "milik / yang"),
        WordTranslationEntry("了", "le", "sudah / telah"),
        WordTranslationEntry("吗", "ma", "apakah"),
        WordTranslationEntry("呢", "ne", "bagaimana dengan"),

        // Demonstratives & question words
        WordTranslationEntry("这", "zhè", "ini"),
        WordTranslationEntry("那", "nà", "itu"),
        WordTranslationEntry("什么", "shénme", "apa"),
        WordTranslationEntry("谁", "shéi", "siapa"),
        WordTranslationEntry("哪", "nǎ", "mana"),
        WordTranslationEntry("哪里", "nǎlǐ", "di mana"),
        WordTranslationEntry("什么时候", "shénme shíhou", "kapan"),
        WordTranslationEntry("为什么", "wèishénme", "mengapa / kenapa"),
        WordTranslationEntry("怎么", "zěnme", "bagaimana"),
        WordTranslationEntry("多少", "duōshao", "berapa"),
        WordTranslationEntry("几", "jǐ", "berapa / beberapa"),

        // Time
        WordTranslationEntry("今天", "jīntiān", "hari ini"),
        WordTranslationEntry("明天", "míngtiān", "besok"),
        WordTranslationEntry("昨天", "zuótiān", "kemarin"),
        WordTranslationEntry("现在", "xiànzài", "sekarang"),
        WordTranslationEntry("以前", "yǐqián", "dulu / sebelumnya"),
        WordTranslationEntry("以后", "yǐhòu", "nanti / setelahnya"),
        WordTranslationEntry("早上", "zǎoshang", "pagi"),
        WordTranslationEntry("上午", "shàngwǔ", "pagi / menjelang siang"),
        WordTranslationEntry("中午", "zhōngwǔ", "siang"),
        WordTranslationEntry("下午", "xiàwǔ", "sore"),
        WordTranslationEntry("晚上", "wǎnshang", "malam"),
        WordTranslationEntry("时间", "shíjiān", "waktu"),
        WordTranslationEntry("天", "tiān", "hari / langit"),
        WordTranslationEntry("年", "nián", "tahun"),
        WordTranslationEntry("月", "yuè", "bulan"),
        WordTranslationEntry("星期", "xīngqī", "minggu / pekan"),
        WordTranslationEntry("小时", "xiǎoshí", "jam"),
        WordTranslationEntry("分钟", "fēnzhōng", "menit"),

        // Places, things & everyday nouns
        WordTranslationEntry("家", "jiā", "rumah / keluarga"),
        WordTranslationEntry("学校", "xuéxiào", "sekolah"),
        WordTranslationEntry("大学", "dàxué", "universitas / kampus"),
        WordTranslationEntry("公司", "gōngsī", "perusahaan"),
        WordTranslationEntry("办公室", "bàngōngshì", "kantor"),
        WordTranslationEntry("医院", "yīyuàn", "rumah sakit"),
        WordTranslationEntry("商店", "shāngdiàn", "toko"),
        WordTranslationEntry("城市", "chéngshì", "kota"),
        WordTranslationEntry("国家", "guójiā", "negara"),
        WordTranslationEntry("中国", "Zhōngguó", "Tiongkok / China"),
        WordTranslationEntry("印度尼西亚", "Yìndùníxīyà", "Indonesia"),
        WordTranslationEntry("中文", "Zhōngwén", "bahasa Mandarin"),
        WordTranslationEntry("汉语", "Hànyǔ", "bahasa Mandarin"),
        WordTranslationEntry("语言", "yǔyán", "bahasa"),
        WordTranslationEntry("书", "shū", "buku"),
        WordTranslationEntry("水", "shuǐ", "air"),
        WordTranslationEntry("茶", "chá", "teh"),
        WordTranslationEntry("咖啡", "kāfēi", "kopi"),
        WordTranslationEntry("米饭", "mǐfàn", "nasi"),
        WordTranslationEntry("水果", "shuǐguǒ", "buah"),
        WordTranslationEntry("食物", "shíwù", "makanan"),
        WordTranslationEntry("钱", "qián", "uang"),
        WordTranslationEntry("车", "chē", "mobil / kendaraan"),
        WordTranslationEntry("飞机", "fēijī", "pesawat"),
        WordTranslationEntry("火车", "huǒchē", "kereta"),
        WordTranslationEntry("路", "lù", "jalan"),
        WordTranslationEntry("天气", "tiānqì", "cuaca"),
        WordTranslationEntry("问题", "wèntí", "masalah / pertanyaan"),
        WordTranslationEntry("计划", "jìhuà", "rencana"),
        WordTranslationEntry("目标", "mùbiāo", "tujuan / target"),
        WordTranslationEntry("结果", "jiéguǒ", "hasil"),
        WordTranslationEntry("机会", "jīhuì", "kesempatan / peluang"),
        WordTranslationEntry("经验", "jīngyàn", "pengalaman"),
        WordTranslationEntry("方法", "fāngfǎ", "cara / metode"),
        WordTranslationEntry("生活", "shēnghuó", "kehidupan / hidup"),
        WordTranslationEntry("世界", "shìjiè", "dunia"),
        WordTranslationEntry("社会", "shèhuì", "masyarakat / sosial"),
        WordTranslationEntry("文化", "wénhuà", "budaya"),
        WordTranslationEntry("经济", "jīngjì", "ekonomi"),
        WordTranslationEntry("环境", "huánjìng", "lingkungan"),
        WordTranslationEntry("健康", "jiànkāng", "kesehatan / sehat"),

        // Common adjectives
        WordTranslationEntry("好", "hǎo", "baik / bagus"),
        WordTranslationEntry("大", "dà", "besar"),
        WordTranslationEntry("小", "xiǎo", "kecil"),
        WordTranslationEntry("多", "duō", "banyak"),
        WordTranslationEntry("少", "shǎo", "sedikit"),
        WordTranslationEntry("新", "xīn", "baru"),
        WordTranslationEntry("旧", "jiù", "lama / usang"),
        WordTranslationEntry("快", "kuài", "cepat"),
        WordTranslationEntry("慢", "màn", "lambat"),
        WordTranslationEntry("长", "cháng", "panjang"),
        WordTranslationEntry("短", "duǎn", "pendek"),
        WordTranslationEntry("高", "gāo", "tinggi"),
        WordTranslationEntry("热", "rè", "panas"),
        WordTranslationEntry("冷", "lěng", "dingin"),
        WordTranslationEntry("贵", "guì", "mahal"),
        WordTranslationEntry("便宜", "piányi", "murah"),
        WordTranslationEntry("好吃", "hǎochī", "enak / lezat"),
        WordTranslationEntry("高兴", "gāoxìng", "senang / gembira"),
        WordTranslationEntry("开心", "kāixīn", "bahagia / senang"),
        WordTranslationEntry("累", "lèi", "lelah / capek"),
        WordTranslationEntry("忙", "máng", "sibuk"),
        WordTranslationEntry("重要", "zhòngyào", "penting"),
        WordTranslationEntry("容易", "róngyì", "mudah"),
        WordTranslationEntry("难", "nán", "sulit / susah"),
        WordTranslationEntry("漂亮", "piàoliang", "cantik / indah"),
        WordTranslationEntry("正确", "zhèngquè", "benar / tepat"),
        WordTranslationEntry("安全", "ānquán", "aman"),
        // Context-aware synonym coverage (measure words, adverbs, conjunctions, verbs)
        WordTranslationEntry("一对", "yí duì", "sepasang"),
        WordTranslationEntry("对", "duì", "sepasang / pasangan / benar / terhadap"),
        WordTranslationEntry("特别", "tèbié", "sangat / istimewa / khusus"),
        WordTranslationEntry("十分", "shífēn", "sangat / amat"),
        WordTranslationEntry("挺", "tǐng", "sangat / cukup"),
        WordTranslationEntry("极其", "jíqí", "sangat / amat"),
        WordTranslationEntry("可是", "kěshì", "tetapi / tapi / namun"),
        WordTranslationEntry("不过", "búguò", "tetapi / namun / hanya saja"),
        WordTranslationEntry("然而", "rán'ér", "namun / tetapi"),
        WordTranslationEntry("由于", "yóuyú", "karena / disebabkan"),
        WordTranslationEntry("能够", "nénggòu", "bisa / dapat / mampu"),
        WordTranslationEntry("用", "yòng", "menggunakan / memakai"),
        WordTranslationEntry("采用", "cǎiyòng", "menggunakan / menerapkan")
    )

    private data class GlobalIndices(
        val byHanzi: Map<String, WordTranslationEntry>,
        val byIndonesianExact: Map<String, List<WordTranslationEntry>>,
        val byIndonesianWord: Map<String, List<WordTranslationEntry>>
    )

    private val indices: GlobalIndices by lazy { buildGlobalIndices() }

    private fun buildGlobalIndices(): GlobalIndices {
        val byHanzi = LinkedHashMap<String, WordTranslationEntry>(4096)
        val byIdExact = LinkedHashMap<String, MutableList<WordTranslationEntry>>(8192)
        val byIdWord = LinkedHashMap<String, MutableList<WordTranslationEntry>>(8192)

        fun appendCandidate(map: MutableMap<String, MutableList<WordTranslationEntry>>, key: String, entry: WordTranslationEntry) {
            val list = map.getOrPut(key) { mutableListOf() }
            val cleanHz = cleanHanzi(entry.hanzi)
            if (list.none { cleanHanzi(it.hanzi) == cleanHz }) {
                list.add(entry)
            }
        }

        fun registerEntry(entry: WordTranslationEntry, preferExisting: Boolean) {
            val cleanHz = cleanHanzi(entry.hanzi)
            if (cleanHz.isBlank() || entry.translation.isBlank()) return
            if (!preferExisting || !byHanzi.containsKey(cleanHz)) {
                byHanzi[cleanHz] = entry
            }
            for (phrase in extractIndonesianPhrases(entry.translation)) {
                appendCandidate(byIdExact, phrase, entry)
                val words = phrase.split(" ").filter { it.isNotBlank() }
                if (words.size == 1) {
                    appendCandidate(byIdWord, words[0], entry)
                } else {
                    for (w in words) {
                        if (w.length >= 3 && !isIndonesianStopword(w)) {
                            appendCandidate(byIdWord, w, entry)
                        }
                    }
                }
            }
        }

        // 1. Curated common entries first for clean Indonesian -> Mandarin mappings of everyday words
        commonFallbackEntries.forEach { registerEntry(it, preferExisting = true) }

        // 2. All vocabulary from all HSK 1-5 units in LearningRepository
        LearningRepository.units.forEach { unit ->
            unit.lessons.forEach { lesson ->
                lesson.newWords.forEach { word ->
                    registerEntry(
                        WordTranslationEntry(
                            hanzi = word.hanzi.trim(),
                            pinyin = word.pinyin.trim(),
                            translation = word.translation.trim()
                        ),
                        preferExisting = true
                    )
                }
            }
            // 3. Story word tokens for even richer coverage
            unit.story.sentences.forEach { sentence ->
                sentence.tokens.forEach { token ->
                    if (token.hanzi.isNotBlank() && token.meaning.isNotBlank()) {
                        registerEntry(
                            WordTranslationEntry(
                                hanzi = token.hanzi.trim(),
                                pinyin = token.pinyin.trim(),
                                translation = token.meaning.trim()
                            ),
                            preferExisting = true
                        )
                    }
                }
            }
        }

        return GlobalIndices(
            byHanzi = byHanzi,
            byIndonesianExact = byIdExact,
            byIndonesianWord = byIdWord
        )
    }

    /**
     * Looks up a Mandarin word (Hanzi) and returns its [WordTranslationEntry].
     * Prioritizes [preferredWords] (active chapter/lesson vocabulary) before global dictionary.
     */
    fun lookupByHanzi(
        rawHanzi: String,
        preferredWords: List<Word> = emptyList(),
        exerciseContext: Exercise? = null
    ): WordTranslationEntry? {
        val clean = cleanHanzi(rawHanzi)
        if (clean.isBlank()) return null

        // 1. Active lesson vocabulary first
        preferredWords.firstOrNull { cleanHanzi(it.hanzi) == clean }?.let { w ->
            return WordTranslationEntry(w.hanzi.trim(), w.pinyin.trim(), w.translation.trim())
        }

        // 2. Global dictionary exact match
        indices.byHanzi[clean]?.let { return it }

        // 3. Exercise context fallback (single-word exercise)
        if (exerciseContext != null &&
            cleanHanzi(exerciseContext.targetHanzi) == clean &&
            exerciseContext.targetTranslation.isNotBlank()
        ) {
            return WordTranslationEntry(
                hanzi = clean,
                pinyin = exerciseContext.targetPinyin.trim(),
                translation = exerciseContext.targetTranslation.trim()
            )
        }

        // 4. Single-character fallback if multi-char compound wasn't indexed
        if (clean.length == 1) {
            preferredWords.firstOrNull { cleanHanzi(it.hanzi).contains(clean) }?.let { w ->
                return WordTranslationEntry(w.hanzi.trim(), w.pinyin.trim(), w.translation.trim())
            }
        }

        return null
    }

    /**
     * Looks up an Indonesian word (or 2-word phrase) and returns its [WordTranslationEntry].
     * Prioritizes candidates that actually appear in [exerciseContext] (targetHanzi / wordChips /
     * options) so synonyms always match the active exercise (e.g., "sepasang" -> 一对/对 instead of 双,
     * "sangat" -> 非常 instead of 很). For SENTENCE_BUILDER with wordChips, suppresses ghost hints
     * that do not appear in the exercise's chips or target sentence.
     */
    fun lookupByIndonesian(
        rawWord: String,
        preferredWords: List<Word> = emptyList(),
        nextRawWord: String? = null,
        exerciseContext: Exercise? = null
    ): WordTranslationEntry? {
        val clean = cleanIndonesianToken(rawWord)
        if (clean.isBlank()) return null

        val twoWordCandidate = nextRawWord?.let { cleanIndonesianToken(it) }
            ?.takeIf { it.isNotBlank() }
            ?.let { "$clean $it" }

        val candidates = ArrayList<WordTranslationEntry>(16)
        val seenHanzi = HashSet<String>(16)
        fun addCandidate(entry: WordTranslationEntry) {
            val hz = cleanHanzi(entry.hanzi)
            if (hz.isNotBlank() && seenHanzi.add(hz)) {
                candidates.add(entry)
            }
        }
        fun addCandidates(list: List<WordTranslationEntry>?) {
            list?.forEach { addCandidate(it) }
        }

        // 1. Active lesson vocabulary first (2-word phrase, 1-word exact, stems)
        if (preferredWords.isNotEmpty()) {
            if (twoWordCandidate != null) {
                collectMatchesInWordList(twoWordCandidate, preferredWords).forEach { addCandidate(it) }
            }
            collectMatchesInWordList(clean, preferredWords).forEach { addCandidate(it) }
            for (stem in indonesianMorphStems(clean)) {
                collectMatchesInWordList(stem, preferredWords).forEach { addCandidate(it) }
            }
        }

        // 2. Global dictionary exact phrase & word candidates (all synonyms preserved!)
        addCandidates(indices.byIndonesianExact[clean])
        addCandidates(indices.byIndonesianWord[clean])

        // 3. Morphological stem fallback (e.g., "bukunya" -> "buku", "temanku" -> "teman")
        for (stem in indonesianMorphStems(clean)) {
            addCandidates(indices.byIndonesianExact[stem])
            addCandidates(indices.byIndonesianWord[stem])
        }

        // 4. Two-word phrase fallback (e.g., "rumah sakit", "hari ini", "bahasa Mandarin")
        if (twoWordCandidate != null) {
            addCandidates(indices.byIndonesianExact[twoWordCandidate])
        }

        if (candidates.isEmpty()) return null

        // 5. Context-aware filtering against the active exercise's Mandarin target & chips
        if (exerciseContext != null) {
            val targetClean = cleanHanzi(exerciseContext.targetHanzi)
            val chipHanziSet = exerciseContext.wordChips
                .map { cleanHanzi(it.substringBefore(":")) }
                .filter { it.isNotBlank() }
                .toSet()
            val optionHanziClean = exerciseContext.options
                .map { cleanHanzi(it.substringAfter("\n", it)) }
                .filter { it.isNotBlank() }

            val hasContextMandarin = targetClean.isNotBlank() || chipHanziSet.isNotEmpty() || optionHanziClean.isNotEmpty()
            if (hasContextMandarin) {
                fun matchesExercise(entry: WordTranslationEntry): Boolean {
                    val hz = cleanHanzi(entry.hanzi)
                    if (hz.isBlank()) return false
                    if (hz in chipHanziSet) return true
                    if (targetClean.isNotBlank() && targetClean.contains(hz)) return true
                    if (optionHanziClean.any { it.contains(hz) }) return true
                    return false
                }

                // Prefer exact chip match first, then target/options substring match
                candidates.firstOrNull { cleanHanzi(it.hanzi) in chipHanziSet }?.let { return it }
                candidates.firstOrNull { matchesExercise(it) }?.let { return it }

                // For SENTENCE_BUILDER with wordChips: never show a ghost Mandarin word that isn't in the chips/target!
                if (exerciseContext.type == ExerciseType.SENTENCE_BUILDER && exerciseContext.wordChips.isNotEmpty()) {
                    return null
                }
            }
        }

        return candidates.first()
    }

    private fun collectMatchesInWordList(query: String, words: List<Word>): List<WordTranslationEntry> {
        val exact = mutableListOf<WordTranslationEntry>()
        val partial = mutableListOf<WordTranslationEntry>()
        for (w in words) {
            val phrases = extractIndonesianPhrases(w.translation)
            if (phrases.any { it == query }) {
                exact.add(WordTranslationEntry(w.hanzi.trim(), w.pinyin.trim(), w.translation.trim()))
            } else if (query.length >= 3 && !isIndonesianStopword(query) &&
                phrases.any { phrase -> phrase.split(" ").any { it == query } }
            ) {
                partial.add(WordTranslationEntry(w.hanzi.trim(), w.pinyin.trim(), w.translation.trim()))
            }
        }
        return exact + partial
    }

    private fun cleanHanzi(raw: String): String {
        return raw.trim().filter { ch ->
            ch !in "，。？！,?.!：:；;“”\"'()（）《》—-…· \t\n"
        }
    }

    fun cleanIndonesianToken(raw: String): String {
        return raw.trim()
            .lowercase(Locale.ROOT)
            .trim { ch -> !ch.isLetterOrDigit() && ch != '-' }
    }

    private fun extractIndonesianPhrases(rawTranslation: String): List<String> {
        val withoutParens = rawTranslation.replace(Regex("\\([^)]*\\)"), " ")
        return withoutParens.split('/', ',', ';', '·')
            .map { part ->
                part.trim()
                    .lowercase(Locale.ROOT)
                    .replace(Regex("[^a-z0-9\\s-]"), " ")
                    .replace(Regex("\\s+"), " ")
                    .trim()
            }
            .filter { it.isNotBlank() }
    }

    private fun indonesianMorphStems(word: String): List<String> {
        if (word.length < 4) return emptyList()
        val stems = mutableListOf<String>()
        listOf("nya", "kan", "lah", "kah", "ku", "mu").forEach { suffix ->
            if (word.endsWith(suffix) && word.length - suffix.length >= 3) {
                stems.add(word.dropLast(suffix.length))
            }
        }
        listOf("ber", "ter", "men", "mem", "meng", "me", "di", "ke", "se").forEach { prefix ->
            if (word.startsWith(prefix) && word.length - prefix.length >= 3) {
                stems.add(word.drop(prefix.length))
            }
        }
        return stems.distinct()
    }

    private fun isIndonesianStopword(word: String): Boolean {
        return word in setOf(
            "yang", "di", "ke", "dari", "dan", "atau", "untuk", "dengan",
            "pada", "dalam", "sebagai", "oleh", "adalah", "itu", "ini", "tersebut"
        )
    }
}
