package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 274 - Stage 7: Hangat & Saus
 * Kosakata: 暖 (nuǎn), 酱 (jiàng)
 */

val bab274Stage7Part1Exercises = listOf(
    Exercise(
        id = "u274_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "冬天晒着太阳喝热茶心里暖烘烘的",
        targetPinyin = "Dōngtiān shàizhe tàiyánghē rèchá xīnlǐ nuǎn hōnghōng de",
        targetTranslation = "Musim dingin berjemur sambil minum teh panas, hati terasa hangat sekali.",
        dialogueSpeakerText = "早上烤面包涂一点草莓酱特别好吃",
        dialogueSpeakerPinyin = "Zǎoshang kǎomiànbāo tú yìdiǎn cǎoméi jiàng tèbié hǎochī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("太阳喝:tàiyánghē", "烘烘:hōnghōng", "晒着:shàizhe", "热茶:rèchá", "的:de", "暖:nuǎn", "心里:xīnlǐ", "冬天:Dōngtiān"),
        correctAnswer = "冬天,晒着,太阳喝,热茶,心里,暖,烘烘,的",
        audioToSpeak = "冬天晒着太阳喝热茶心里暖烘烘的。"
    ),
    Exercise(
        id = "u274_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早上烤面包涂一点草莓酱特别好吃",
        targetPinyin = "Zǎoshang kǎomiànbāo tú yìdiǎn cǎoméi jiàng tèbié hǎochī",
        targetTranslation = "Pagi hari roti panggang diolesi sedikit selai stroberi sangat lezat.",
        dialogueSpeakerText = "冬天晒着太阳喝热茶心里暖烘烘的",
        dialogueSpeakerPinyin = "Dōngtiān shàizhe tàiyánghē rèchá xīnlǐ nuǎn hōnghōng de",
        dialogueBlankIsFirst = false,
        wordChips = listOf("特别:tèbié", "涂:tú", "酱:jiàng", "一点:yìdiǎn", "草莓:cǎoméi", "早上:Zǎoshang", "烤面包:kǎomiànbāo", "好吃:hǎochī"),
        correctAnswer = "早上,烤面包,涂,一点,草莓,酱,特别,好吃",
        audioToSpeak = "早上烤面包涂一点草莓酱特别好吃。"
    ),
    Exercise(
        id = "u274_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "冬天晒着太阳喝热茶心里暖烘烘的",
        targetPinyin = "Dōngtiān shàizhe tàiyánghē rèchá xīnlǐ nuǎn hōnghōng de",
        targetTranslation = "Musim dingin berjemur sambil minum teh panas, hati terasa hangat sekali.",
        sentenceWithBlank = "____ 晒着 太阳喝 热茶 心里 暖 烘烘 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("冬天:Dōngtiān", "的:de", "太阳喝:tàiyánghē", "烘烘:hōnghōng"),
        correctAnswer = "冬天,的",
        audioToSpeak = "冬天晒着太阳喝热茶心里暖烘烘的。"
    ),
    Exercise(
        id = "u274_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早上烤面包涂一点草莓酱特别好吃",
        targetPinyin = "Zǎoshang kǎomiànbāo tú yìdiǎn cǎoméi jiàng tèbié hǎochī",
        targetTranslation = "Pagi hari roti panggang diolesi sedikit selai stroberi sangat lezat.",
        sentenceWithBlank = "____ 烤面包 涂 一点 草莓 酱 特别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早上:Zǎoshang", "好吃:hǎochī", "特别:tèbié", "涂:tú"),
        correctAnswer = "早上,好吃",
        audioToSpeak = "早上烤面包涂一点草莓酱特别好吃。"
    ),
    Exercise(
        id = "u274_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暖",
        targetPinyin = "nuǎn",
        targetTranslation = "hangat",
        correctAnswer = "hangat",
        audioToSpeak = "暖",
        pictureOptions = listOf(
            PictureOption("u274_s7_p1_p1_1", "hangat", "", R.drawable.art_rel_care, true),
            PictureOption("u274_s7_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u274_s7_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u274_s7_p1_p1_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u274_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酱",
        targetPinyin = "jiàng",
        targetTranslation = "saus / selai",
        correctAnswer = "saus / selai",
        audioToSpeak = "酱",
        pictureOptions = listOf(
            PictureOption("u274_s7_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u274_s7_p1_p2_1", "saus / selai", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u274_s7_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u274_s7_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u274_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s7_p1_q3_pc1_opt4", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u274_s7_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u274_s7_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u274_s7_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u274_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s7_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u274_s7_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u274_s7_p1_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u274_s7_p1_q3_pc2_opt4", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u274_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s7_p1_q3_1", "暖", "nuǎn", "hangat"),
            MatchPairItem("u274_s7_p1_q3_2", "酱", "jiàng", "saus / selai"),
            MatchPairItem("u274_s7_p1_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s7_p1_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hangat",
        sentenceWithBlank = "暖 (________)",
        targetHanzi = "暖",
        targetPinyin = "nuǎn",
        correctAnswer = "nuan",
        keyboardKeys = listOf("n", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "暖"
    ),
    Exercise(
        id = "u274_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saus / selai",
        sentenceWithBlank = "酱 (________)",
        targetHanzi = "酱",
        targetPinyin = "jiàng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "酱"
    ),
    Exercise(
        id = "u274_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 晒着 太阳喝 热茶 心里 暖 烘烘 的",
        targetPinyin = "Dōngtiān shàizhe tàiyánghē rèchá xīnlǐ nuǎn hōnghōng de",
        targetTranslation = "Musim dingin berjemur sambil minum teh panas, hati terasa hangat sekali.",
        options = listOf(
            "Musim dingin berjemur sambil minum teh panas, hati terasa hangat sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim dingin berjemur sambil minum teh panas, hati terasa hangat sekali.",
        audioToSpeak = "冬天晒着太阳喝热茶心里暖烘烘的。"
    ),
    Exercise(
        id = "u274_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 烤面包 涂 一点 草莓 酱 特别 好吃",
        targetPinyin = "Zǎoshang kǎomiànbāo tú yìdiǎn cǎoméi jiàng tèbié hǎochī",
        targetTranslation = "Pagi hari roti panggang diolesi sedikit selai stroberi sangat lezat.",
        options = listOf(
            "Pagi hari roti panggang diolesi sedikit selai stroberi sangat lezat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi hari roti panggang diolesi sedikit selai stroberi sangat lezat.",
        audioToSpeak = "早上烤面包涂一点草莓酱特别好吃。"
    ),
    Exercise(
        id = "u274_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "冬天 晒着 太阳喝 热茶 心里 暖 烘烘 的",
        targetPinyin = "Dōngtiān shàizhe tàiyánghē rèchá xīnlǐ nuǎn hōnghōng de",
        targetTranslation = "Musim dingin berjemur sambil minum teh panas, hati terasa hangat sekali.",
        sentenceWithBlank = "Musim dingin berjemur sambil minum teh panas, hati terasa ________ sekali.",
        options = listOf("sangat krusial", "hangat", "segala aspek", "sebagaimana diketahui umum"),
        correctAnswer = "hangat",
        audioToSpeak = "冬天晒着太阳喝热茶心里暖烘烘的。"
    ),
    Exercise(
        id = "u274_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin berjemur sambil minum teh panas, hati terasa hangat sekali.",
        targetHanzi = "冬天 晒着 太阳喝 热茶 心里 暖 烘烘 的",
        targetPinyin = "Dōngtiān shàizhe tàiyánghē rèchá xīnlǐ nuǎn hōnghōng de",
        wordChips = listOf("太阳喝:tàiyánghē", "烘烘:hōnghōng", "晒着:shàizhe", "热茶:rèchá", "的:de", "暖:nuǎn", "心里:xīnlǐ", "冬天:Dōngtiān"),
        correctAnswer = "冬天,晒着,太阳喝,热茶,心里,暖,烘烘,的",
        illustrationRes = 0,
        audioToSpeak = "冬天晒着太阳喝热茶心里暖烘烘的。"
    ),
    Exercise(
        id = "u274_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pagi hari roti panggang diolesi sedikit selai stroberi sangat lezat.",
        targetHanzi = "早上 烤面包 涂 一点 草莓 酱 特别 好吃",
        targetPinyin = "Zǎoshang kǎomiànbāo tú yìdiǎn cǎoméi jiàng tèbié hǎochī",
        wordChips = listOf("特别:tèbié", "涂:tú", "酱:jiàng", "一点:yìdiǎn", "草莓:cǎoméi", "早上:Zǎoshang", "烤面包:kǎomiànbāo", "好吃:hǎochī"),
        correctAnswer = "早上,烤面包,涂,一点,草莓,酱,特别,好吃",
        audioToSpeak = "早上烤面包涂一点草莓酱特别好吃。"
    )
)

val bab274Stage7Part2Exercises = listOf(
    Exercise(
        id = "u274_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暖",
        targetPinyin = "nuǎn",
        targetTranslation = "hangat",
        correctAnswer = "hangat",
        audioToSpeak = "暖",
        pictureOptions = listOf(
            PictureOption("u274_s7_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u274_s7_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u274_s7_p2_p1_1", "hangat", "", R.drawable.art_rel_care, true),
            PictureOption("u274_s7_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u274_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酱",
        targetPinyin = "jiàng",
        targetTranslation = "saus / selai",
        correctAnswer = "saus / selai",
        audioToSpeak = "酱",
        pictureOptions = listOf(
            PictureOption("u274_s7_p2_p2_1", "saus / selai", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u274_s7_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u274_s7_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u274_s7_p2_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u274_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s7_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u274_s7_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u274_s7_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u274_s7_p2_q3_pc1_opt1", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u274_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s7_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u274_s7_p2_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u274_s7_p2_q3_pc2_opt2", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s7_p2_q3_pc2_opt1", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u274_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s7_p2_q3_1", "暖", "nuǎn", "hangat"),
            MatchPairItem("u274_s7_p2_q3_2", "酱", "jiàng", "saus / selai"),
            MatchPairItem("u274_s7_p2_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s7_p2_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hangat",
        sentenceWithBlank = "暖 (________)",
        targetHanzi = "暖",
        targetPinyin = "nuǎn",
        correctAnswer = "nuan",
        keyboardKeys = listOf("n", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "暖"
    ),
    Exercise(
        id = "u274_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saus / selai",
        sentenceWithBlank = "酱 (________)",
        targetHanzi = "酱",
        targetPinyin = "jiàng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "酱"
    ),
    Exercise(
        id = "u274_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这碗 老北京 炸酱 面 香味 扑鼻 非常 地道",
        targetPinyin = "Zhèwǎn LǎoBěijīng zhájiàng miàn xiāngwèi pūbí fēicháng dìdào",
        targetTranslation = "Semangkuk mi saus khas Beijing ini aromanya harum dan sangat autentik.",
        options = listOf(
            "Semangkuk mi saus khas Beijing ini aromanya harum dan sangat autentik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semangkuk mi saus khas Beijing ini aromanya harum dan sangat autentik.",
        audioToSpeak = "这碗老北京炸酱面香味扑鼻非常地道。"
    ),
    Exercise(
        id = "u274_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 慢慢 转暖了 公园 里的 柳树 发芽 了",
        targetPinyin = "Tiānqì mànmàn zhuǎnnuǎnle gōngyuán lǐde liǔshù fāyá le",
        targetTranslation = "Cuaca perlahan menghangat, pohon willow di taman mulai bertunas.",
        options = listOf(
            "Cuaca perlahan menghangat, pohon willow di taman mulai bertunas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca perlahan menghangat, pohon willow di taman mulai bertunas.",
        audioToSpeak = "天气慢慢转暖了公园里的柳树发芽了。"
    ),
    Exercise(
        id = "u274_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这碗 老北京 炸酱 面 香味 扑鼻 非常 地道",
        targetPinyin = "Zhèwǎn LǎoBěijīng zhájiàng miàn xiāngwèi pūbí fēicháng dìdào",
        targetTranslation = "Semangkuk mi saus khas Beijing ini aromanya harum dan sangat autentik.",
        sentenceWithBlank = "Arti dari 「暖」 adalah ________.",
        options = listOf("segala aspek", "sangat krusial", "hangat", "sebagaimana diketahui umum"),
        correctAnswer = "hangat",
        audioToSpeak = "这碗老北京炸酱面香味扑鼻非常地道。"
    ),
    Exercise(
        id = "u274_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semangkuk mi saus khas Beijing ini aromanya harum dan sangat autentik.",
        targetHanzi = "这碗 老北京 炸酱 面 香味 扑鼻 非常 地道",
        targetPinyin = "Zhèwǎn LǎoBěijīng zhájiàng miàn xiāngwèi pūbí fēicháng dìdào",
        wordChips = listOf("老北京:LǎoBěijīng", "扑鼻:pūbí", "炸酱:zhájiàng", "这碗:Zhèwǎn", "非常:fēicháng", "香味:xiāngwèi", "面:miàn", "地道:dìdào"),
        correctAnswer = "这碗,老北京,炸酱,面,香味,扑鼻,非常,地道",
        illustrationRes = 0,
        audioToSpeak = "这碗老北京炸酱面香味扑鼻非常地道。"
    ),
    Exercise(
        id = "u274_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cuaca perlahan menghangat, pohon willow di taman mulai bertunas.",
        targetHanzi = "天气 慢慢 转暖了 公园 里的 柳树 发芽 了",
        targetPinyin = "Tiānqì mànmàn zhuǎnnuǎnle gōngyuán lǐde liǔshù fāyá le",
        wordChips = listOf("天气:Tiānqì", "公园:gōngyuán", "里的:lǐde", "慢慢:mànmàn", "转暖了:zhuǎnnuǎnle", "了:le", "发芽:fāyá", "柳树:liǔshù"),
        correctAnswer = "天气,慢慢,转暖了,公园,里的,柳树,发芽,了",
        audioToSpeak = "天气慢慢转暖了公园里的柳树发芽了。"
    )
)
