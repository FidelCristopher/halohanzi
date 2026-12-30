package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab206Stage7Part1Exercises = listOf(
    Exercise(
        id = "u206_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "因天气原因今日航班略有延误",
        targetPinyin = "Yīn tiānqì yuányīn jīnrì hángbān lüèyǒu yánwù",
        targetTranslation = "Karena faktor cuaca penerbangan hari ini sedikit tertunda.",
        dialogueSpeakerText = "这本书的第一章写得非常吸引人",
        dialogueSpeakerPinyin = "Zhè běn shū de dìyī zhāng xiě de fēicháng xīyǐnrén",
        dialogueBlankIsFirst = true,
        wordChips = listOf("延误:yánwù", "天气:tiānqì", "因:Yīn", "原因:yuányīn", "航班:hángbān", "略有:lüèyǒu", "今日:jīnrì"),
        correctAnswer = "因,天气,原因,今日,航班,略有,延误",
        audioToSpeak = "因天气原因今日航班略有延误"
    ),
    Exercise(
        id = "u206_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本书的第一章写得非常吸引人",
        targetPinyin = "Zhè běn shū de dìyī zhāng xiě de fēicháng xīyǐnrén",
        targetTranslation = "Bab pertama buku ini ditulis sangat menarik.",
        dialogueSpeakerText = "因天气原因今日航班略有延误",
        dialogueSpeakerPinyin = "Yīn tiānqì yuányīn jīnrì hángbān lüèyǒu yánwù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "第一:dìyī", "的:de", "本:běn", "吸引人:xīyǐnrén", "非常:fēicháng", "得:de", "写:xiě", "书:shū", "章:zhāng"),
        correctAnswer = "这,本,书,的,第一,章,写,得,非常,吸引人",
        audioToSpeak = "这本书的第一章写得非常吸引人"
    ),
    Exercise(
        id = "u206_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "因天气原因今日航班略有延误",
        targetPinyin = "Yīn tiānqì yuányīn jīnrì hángbān lüèyǒu yánwù",
        targetTranslation = "Karena faktor cuaca penerbangan hari ini sedikit tertunda.",
        sentenceWithBlank = "____ 天气 原因 今日 航班 略有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("因:Yīn", "延误:yánwù", "天气:tiānqì", "原因:yuányīn"),
        correctAnswer = "因,延误",
        audioToSpeak = "因天气原因今日航班略有延误"
    ),
    Exercise(
        id = "u206_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本书的第一章写得非常吸引人",
        targetPinyin = "Zhè běn shū de dìyī zhāng xiě de fēicháng xīyǐnrén",
        targetTranslation = "Bab pertama buku ini ditulis sangat menarik.",
        sentenceWithBlank = "____ 本 书 的 第一 章 写 得 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "吸引人:xīyǐnrén", "第一:dìyī", "的:de"),
        correctAnswer = "这,吸引人",
        audioToSpeak = "这本书的第一章写得非常吸引人"
    ),
    Exercise(
        id = "u206_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因",
        targetPinyin = "yīn",
        targetTranslation = "karena / sebab",
        correctAnswer = "karena / sebab",
        audioToSpeak = "因",
        pictureOptions = listOf(
            PictureOption("u206_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u206_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u206_s7_p1_opt1_1", "karena / sebab", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u206_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u206_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "章",
        targetPinyin = "zhāng",
        targetTranslation = "bab (buku) / stempel",
        correctAnswer = "bab (buku) / stempel",
        audioToSpeak = "章",
        pictureOptions = listOf(
            PictureOption("u206_s7_p1_opt2_1", "bab (buku) / stempel", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u206_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u206_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u206_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u206_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s7_p1_m3_1", "因", "yīn", "karena / sebab"),
            MatchPairItem("u206_s7_p1_m3_2", "章", "zhāng", "bab (buku) / stempel")
        )
    ),

    Exercise(
        id = "u206_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karena / sebab",
        sentenceWithBlank = "因 (________)",
        targetHanzi = "因",
        targetPinyin = "yīn",
        correctAnswer = "yin",
        keyboardKeys = listOf("y", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "因"
    ),

    Exercise(
        id = "u206_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bab (buku) / stempel",
        sentenceWithBlank = "章 (________)",
        targetHanzi = "章",
        targetPinyin = "zhāng",
        correctAnswer = "zhang",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "e", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "章"
    ),

    Exercise(
        id = "u206_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因 天气 原因 今日 航班 略有 延误",
        targetPinyin = "Yīn tiānqì yuányīn jīnrì hángbān lüèyǒu yánwù",
        targetTranslation = "Karena faktor cuaca penerbangan hari ini sedikit tertunda.",
        correctAnswer = "Karena faktor cuaca penerbangan hari ini sedikit tertunda.",
        audioToSpeak = "因天气原因今日航班略有延误",
        options = listOf(
            "Karena faktor cuaca penerbangan hari ini sedikit tertunda.",
            "Di dinding pintu dapur terpasang dua buah sakelar.",
            "Hakim mengadili kasus ini dengan adil.",
            "Komandan memberi perintah untuk segera berangkat."
        )
    ),

    Exercise(
        id = "u206_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 本 书 的 第一 章 写 得 非常 吸引人",
        targetPinyin = "Zhè běn shū de dìyī zhāng xiě de fēicháng xīyǐnrén",
        targetTranslation = "Bab pertama buku ini ditulis sangat menarik.",
        correctAnswer = "Bab pertama buku ini ditulis sangat menarik.",
        illustrationRes = 0,
        audioToSpeak = "这本书的第一章写得非常吸引人",
        options = listOf(
            "Bab pertama buku ini ditulis sangat menarik.",
            "Sebelum topan tiba semua kapal kembali ke pelabuhan berlindung.",
            "Karena faktor cuaca penerbangan hari ini sedikit tertunda.",
            "Surat keterangan ini perlu dibubuhi stempel perusahaan."
        )
    ),

    Exercise(
        id = "u206_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena faktor cuaca penerbangan hari ini sedikit tertunda.",
        targetHanzi = "因 天气 原因 今日 航班 略有 延误",
        targetPinyin = "Yīn tiānqì yuányīn jīnrì hángbān lüèyǒu yánwù",
        wordChips = listOf("延误:yánwù", "天气:tiānqì", "因:Yīn", "原因:yuányīn", "航班:hángbān", "略有:lüèyǒu", "今日:jīnrì"),
        correctAnswer = "因,天气,原因,今日,航班,略有,延误",
        illustrationRes = 0,
        audioToSpeak = "因天气原因今日航班略有延误"
    ),

    Exercise(
        id = "u206_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bab pertama buku ini ditulis sangat menarik.",
        targetHanzi = "这 本 书 的 第一 章 写 得 非常 吸引人",
        targetPinyin = "Zhè běn shū de dìyī zhāng xiě de fēicháng xīyǐnrén",
        wordChips = listOf("这:Zhè", "第一:dìyī", "的:de", "本:běn", "吸引人:xīyǐnrén", "非常:fēicháng", "得:de", "写:xiě", "书:shū", "章:zhāng"),
        correctAnswer = "这,本,书,的,第一,章,写,得,非常,吸引人",
        audioToSpeak = "这本书的第一章写得非常吸引人"
    )
)

val bab206Stage7Part2Exercises = listOf(
    Exercise(
        id = "u206_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "章",
        targetPinyin = "zhāng",
        targetTranslation = "bab (buku) / stempel",
        correctAnswer = "bab (buku) / stempel",
        audioToSpeak = "章",
        pictureOptions = listOf(
            PictureOption("u206_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u206_s7_p2_opt1_1", "bab (buku) / stempel", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u206_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u206_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u206_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因",
        targetPinyin = "yīn",
        targetTranslation = "karena / sebab",
        correctAnswer = "karena / sebab",
        audioToSpeak = "因",
        pictureOptions = listOf(
            PictureOption("u206_s7_p2_q2_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u206_s7_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u206_s7_p2_q2_pc1_opt1", "karena / sebab", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u206_s7_p2_q2_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u206_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s7_p2_m2_1", "因", "yīn", "karena / sebab"),
            MatchPairItem("u206_s7_p2_m2_2", "章", "zhāng", "bab (buku) / stempel")
        )
    ),

    Exercise(
        id = "u206_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bab (buku) / stempel",
        sentenceWithBlank = "章 (________)",
        targetHanzi = "章",
        targetPinyin = "zhāng",
        correctAnswer = "zhang",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "e", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "章"
    ),

    Exercise(
        id = "u206_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这份 证明 文件 需要 盖 上 公司 的 章",
        targetPinyin = "Zhèfèn zhèngmíng wénjiàn xūyào gài shàng gōngsī de zhāng",
        targetTranslation = "Surat keterangan ini perlu dibubuhi stempel perusahaan.",
        correctAnswer = "Surat keterangan ini perlu dibubuhi stempel perusahaan.",
        audioToSpeak = "这份证明文件需要盖上公司的章",
        options = listOf(
            "Surat keterangan ini perlu dibubuhi stempel perusahaan.",
            "Hakim mengadili kasus ini dengan adil.",
            "Komandan memberi perintah untuk segera berangkat.",
            "Ayahnya selama bertahun-tahun berbisnis di wilayah selatan."
        )
    ),

    Exercise(
        id = "u206_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 因 工作 表现 突出 获得 了 表扬",
        targetPinyin = "Tā yīn gōngzuò biǎoxiàn tūchū huòdé le biǎoyáng",
        targetTranslation = "Dia mendapat pujian karena kinerja kerjanya menonjol.",
        correctAnswer = "Dia mendapat pujian karena kinerja kerjanya menonjol.",
        illustrationRes = 0,
        audioToSpeak = "他因工作表现突出获得了表扬",
        options = listOf(
            "Dia mendapat pujian karena kinerja kerjanya menonjol.",
            "Karena faktor cuaca penerbangan hari ini sedikit tertunda.",
            "Bab pertama buku ini ditulis sangat menarik.",
            "Surat keterangan ini perlu dibubuhi stempel perusahaan."
        )
    ),

    Exercise(
        id = "u206_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Surat keterangan ini perlu dibubuhi stempel perusahaan.",
        targetHanzi = "这份 证明 文件 需要 盖 上 公司 的 章",
        targetPinyin = "Zhèfèn zhèngmíng wénjiàn xūyào gài shàng gōngsī de zhāng",
        wordChips = listOf("证明:zhèngmíng", "需要:xūyào", "上:shàng", "文件:wénjiàn", "的:de", "这份:Zhèfèn", "盖:gài", "章:zhāng", "公司:gōngsī"),
        correctAnswer = "这份,证明,文件,需要,盖,上,公司,的,章",
        illustrationRes = 0,
        audioToSpeak = "这份证明文件需要盖上公司的章"
    ),

    Exercise(
        id = "u206_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mendapat pujian karena kinerja kerjanya menonjol.",
        targetHanzi = "他 因 工作 表现 突出 获得 了 表扬",
        targetPinyin = "Tā yīn gōngzuò biǎoxiàn tūchū huòdé le biǎoyáng",
        wordChips = listOf("工作:gōngzuò", "他:Tā", "因:yīn", "表现:biǎoxiàn", "突出:tūchū", "获得:huòdé", "表扬:biǎoyáng", "了:le"),
        correctAnswer = "他,因,工作,表现,突出,获得,了,表扬",
        audioToSpeak = "他因工作表现突出获得了表扬"
    )
)
