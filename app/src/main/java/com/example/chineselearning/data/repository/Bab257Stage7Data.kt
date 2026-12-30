package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 257 - Stage 7: Kuning & Jarum
 * Kosakata: 黄 (huáng), 针 (zhēn)
 */

val bab257Stage7Part1Exercises = listOf(
    Exercise(
        id = "u257_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "秋天到了银杏树叶全部变黄了",
        targetPinyin = "Qiūtiān dàole yínxìng shùyè quánbù biàn huáng le",
        targetTranslation = "Musim gugur tiba, daun ginkgo semuanya berubah kuning.",
        dialogueSpeakerText = "扣子掉了我找根针帮你缝上",
        dialogueSpeakerPinyin = "Kòuzi diàole wǒzhǎo gēn zhēn bāng nǐ féngshàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("银杏:yínxìng", "树叶:shùyè", "到了:dàole", "变:biàn", "秋天:Qiūtiān", "黄:huáng", "全部:quánbù", "了:le"),
        correctAnswer = "秋天,到了,银杏,树叶,全部,变,黄,了",
        audioToSpeak = "秋天到了银杏树叶全部变黄了。"
    ),
    Exercise(
        id = "u257_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "扣子掉了我找根针帮你缝上",
        targetPinyin = "Kòuzi diàole wǒzhǎo gēn zhēn bāng nǐ féngshàng",
        targetTranslation = "Kancingnya lepas, saya cari jarum untuk menjahitnya kembali.",
        dialogueSpeakerText = "秋天到了银杏树叶全部变黄了",
        dialogueSpeakerPinyin = "Qiūtiān dàole yínxìng shùyè quánbù biàn huáng le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("针:zhēn", "我找:wǒzhǎo", "你:nǐ", "根:gēn", "帮:bāng", "扣子:Kòuzi", "掉了:diàole", "缝上:féngshàng"),
        correctAnswer = "扣子,掉了,我找,根,针,帮,你,缝上",
        audioToSpeak = "扣子掉了我找根针帮你缝上。"
    ),
    Exercise(
        id = "u257_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "秋天到了银杏树叶全部变黄了",
        targetPinyin = "Qiūtiān dàole yínxìng shùyè quánbù biàn huáng le",
        targetTranslation = "Musim gugur tiba, daun ginkgo semuanya berubah kuning.",
        sentenceWithBlank = "____ 到了 银杏 树叶 全部 变 黄 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("秋天:Qiūtiān", "了:le", "银杏:yínxìng", "树叶:shùyè"),
        correctAnswer = "秋天,了",
        audioToSpeak = "秋天到了银杏树叶全部变黄了。"
    ),
    Exercise(
        id = "u257_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "扣子掉了我找根针帮你缝上",
        targetPinyin = "Kòuzi diàole wǒzhǎo gēn zhēn bāng nǐ féngshàng",
        targetTranslation = "Kancingnya lepas, saya cari jarum untuk menjahitnya kembali.",
        sentenceWithBlank = "____ 掉了 我找 根 针 帮 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("扣子:Kòuzi", "缝上:féngshàng", "针:zhēn", "我找:wǒzhǎo"),
        correctAnswer = "扣子,缝上",
        audioToSpeak = "扣子掉了我找根针帮你缝上。"
    ),
    Exercise(
        id = "u257_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黄",
        targetPinyin = "huáng",
        targetTranslation = "kuning",
        correctAnswer = "kuning",
        audioToSpeak = "黄",
        pictureOptions = listOf(
            PictureOption("u257_s7_p1_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u257_s7_p1_p1_1", "kuning", "", R.drawable.art_hobby_painting, true),
            PictureOption("u257_s7_p1_p1_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u257_s7_p1_p1_2", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u257_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "针",
        targetPinyin = "zhēn",
        targetTranslation = "jarum / suntikan",
        correctAnswer = "jarum / suntikan",
        audioToSpeak = "针",
        pictureOptions = listOf(
            PictureOption("u257_s7_p1_p2_1", "jarum / suntikan", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u257_s7_p1_p2_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u257_s7_p1_p2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u257_s7_p1_p2_3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u257_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s7_p1_q3_pc1_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u257_s7_p1_q3_pc1_opt2", "puisi klasik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s7_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u257_s7_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u257_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s7_p1_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u257_s7_p1_q3_pc2_opt3", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s7_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u257_s7_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u257_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s7_p1_q3_1", "黄", "huáng", "kuning"),
            MatchPairItem("u257_s7_p1_q3_2", "针", "zhēn", "jarum / suntikan"),
            MatchPairItem("u257_s7_p1_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s7_p1_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuning",
        sentenceWithBlank = "黄 (________)",
        targetHanzi = "黄",
        targetPinyin = "huáng",
        correctAnswer = "huang",
        keyboardKeys = listOf("h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "j", "l"),
        audioToSpeak = "黄"
    ),
    Exercise(
        id = "u257_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jarum / suntikan",
        sentenceWithBlank = "针 (________)",
        targetHanzi = "针",
        targetPinyin = "zhēn",
        correctAnswer = "zhen",
        keyboardKeys = listOf("z", "h", "e", "n", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "针"
    ),
    Exercise(
        id = "u257_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 到了 银杏 树叶 全部 变 黄 了",
        targetPinyin = "Qiūtiān dàole yínxìng shùyè quánbù biàn huáng le",
        targetTranslation = "Musim gugur tiba, daun ginkgo semuanya berubah kuning.",
        options = listOf(
            "Musim gugur tiba, daun ginkgo semuanya berubah kuning.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim gugur tiba, daun ginkgo semuanya berubah kuning.",
        audioToSpeak = "秋天到了银杏树叶全部变黄了。"
    ),
    Exercise(
        id = "u257_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "扣子 掉了 我找 根 针 帮 你 缝上",
        targetPinyin = "Kòuzi diàole wǒzhǎo gēn zhēn bāng nǐ féngshàng",
        targetTranslation = "Kancingnya lepas, saya cari jarum untuk menjahitnya kembali.",
        options = listOf(
            "Kancingnya lepas, saya cari jarum untuk menjahitnya kembali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kancingnya lepas, saya cari jarum untuk menjahitnya kembali.",
        audioToSpeak = "扣子掉了我找根针帮你缝上。"
    ),
    Exercise(
        id = "u257_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "秋天 到了 银杏 树叶 全部 变 黄 了",
        targetPinyin = "Qiūtiān dàole yínxìng shùyè quánbù biàn huáng le",
        targetTranslation = "Musim gugur tiba, daun ginkgo semuanya berubah kuning.",
        sentenceWithBlank = "Musim gugur tiba, daun ginkgo semuanya berubah ________.",
        options = listOf("kuning", "prosa", "puisi", "puisi klasik"),
        correctAnswer = "kuning",
        audioToSpeak = "秋天到了银杏树叶全部变黄了。"
    ),
    Exercise(
        id = "u257_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim gugur tiba, daun ginkgo semuanya berubah kuning.",
        targetHanzi = "秋天 到了 银杏 树叶 全部 变 黄 了",
        targetPinyin = "Qiūtiān dàole yínxìng shùyè quánbù biàn huáng le",
        wordChips = listOf("银杏:yínxìng", "树叶:shùyè", "到了:dàole", "变:biàn", "秋天:Qiūtiān", "黄:huáng", "全部:quánbù", "了:le"),
        correctAnswer = "秋天,到了,银杏,树叶,全部,变,黄,了",
        illustrationRes = 0,
        audioToSpeak = "秋天到了银杏树叶全部变黄了。"
    ),
    Exercise(
        id = "u257_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kancingnya lepas, saya cari jarum untuk menjahitnya kembali.",
        targetHanzi = "扣子 掉了 我找 根 针 帮 你 缝上",
        targetPinyin = "Kòuzi diàole wǒzhǎo gēn zhēn bāng nǐ féngshàng",
        wordChips = listOf("针:zhēn", "我找:wǒzhǎo", "你:nǐ", "根:gēn", "帮:bāng", "扣子:Kòuzi", "掉了:diàole", "缝上:féngshàng"),
        correctAnswer = "扣子,掉了,我找,根,针,帮,你,缝上",
        audioToSpeak = "扣子掉了我找根针帮你缝上。"
    )
)

val bab257Stage7Part2Exercises = listOf(
    Exercise(
        id = "u257_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黄",
        targetPinyin = "huáng",
        targetTranslation = "kuning",
        correctAnswer = "kuning",
        audioToSpeak = "黄",
        pictureOptions = listOf(
            PictureOption("u257_s7_p2_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u257_s7_p2_p1_1", "kuning", "", R.drawable.art_hobby_painting, true),
            PictureOption("u257_s7_p2_p1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u257_s7_p2_p1_2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u257_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "针",
        targetPinyin = "zhēn",
        targetTranslation = "jarum / suntikan",
        correctAnswer = "jarum / suntikan",
        audioToSpeak = "针",
        pictureOptions = listOf(
            PictureOption("u257_s7_p2_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u257_s7_p2_p2_1", "jarum / suntikan", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u257_s7_p2_p2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u257_s7_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u257_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s7_p2_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u257_s7_p2_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u257_s7_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u257_s7_p2_q3_pc1_opt4", "puisi klasik", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u257_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s7_p2_q3_pc2_opt4", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s7_p2_q3_pc2_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u257_s7_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u257_s7_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u257_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s7_p2_q3_1", "黄", "huáng", "kuning"),
            MatchPairItem("u257_s7_p2_q3_2", "针", "zhēn", "jarum / suntikan"),
            MatchPairItem("u257_s7_p2_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s7_p2_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuning",
        sentenceWithBlank = "黄 (________)",
        targetHanzi = "黄",
        targetPinyin = "huáng",
        correctAnswer = "huang",
        keyboardKeys = listOf("h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "j", "l"),
        audioToSpeak = "黄"
    ),
    Exercise(
        id = "u257_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jarum / suntikan",
        sentenceWithBlank = "针 (________)",
        targetHanzi = "针",
        targetPinyin = "zhēn",
        correctAnswer = "zhen",
        keyboardKeys = listOf("z", "h", "e", "n", "a", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "针"
    ),
    Exercise(
        id = "u257_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小朋友 很勇敢 打 预防 针 一点 也 没哭",
        targetPinyin = "Xiǎopéngyou hěnyǒnggǎn dǎ yùfáng zhēn yìdiǎn yě méikū",
        targetTranslation = "Anak kecil itu sangat berani, disuntik vaksin tidak menangis sama sekali.",
        options = listOf(
            "Anak kecil itu sangat berani, disuntik vaksin tidak menangis sama sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak kecil itu sangat berani, disuntik vaksin tidak menangis sama sekali.",
        audioToSpeak = "小朋友很勇敢打预防针一点也没哭。"
    ),
    Exercise(
        id = "u257_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夕阳 下 金 黄 色的 稻田 格外 迷人",
        targetPinyin = "Xīyáng xià jīn huáng sède dàotián géwài mírén",
        targetTranslation = "Di bawah senja, sawah kuning keemasan terlihat sangat mempesona.",
        options = listOf(
            "Di bawah senja, sawah kuning keemasan terlihat sangat mempesona.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di bawah senja, sawah kuning keemasan terlihat sangat mempesona.",
        audioToSpeak = "夕阳下金黄色的稻田格外迷人。"
    ),
    Exercise(
        id = "u257_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小朋友 很勇敢 打 预防 针 一点 也 没哭",
        targetPinyin = "Xiǎopéngyou hěnyǒnggǎn dǎ yùfáng zhēn yìdiǎn yě méikū",
        targetTranslation = "Anak kecil itu sangat berani, disuntik vaksin tidak menangis sama sekali.",
        sentenceWithBlank = "Arti dari 「黄」 adalah ________.",
        options = listOf("puisi", "puisi klasik", "kuning", "prosa"),
        correctAnswer = "kuning",
        audioToSpeak = "小朋友很勇敢打预防针一点也没哭。"
    ),
    Exercise(
        id = "u257_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak kecil itu sangat berani, disuntik vaksin tidak menangis sama sekali.",
        targetHanzi = "小朋友 很勇敢 打 预防 针 一点 也 没哭",
        targetPinyin = "Xiǎopéngyou hěnyǒnggǎn dǎ yùfáng zhēn yìdiǎn yě méikū",
        wordChips = listOf("小朋友:Xiǎopéngyou", "没哭:méikū", "针:zhēn", "也:yě", "预防:yùfáng", "打:dǎ", "一点:yìdiǎn", "很勇敢:hěnyǒnggǎn"),
        correctAnswer = "小朋友,很勇敢,打,预防,针,一点,也,没哭",
        illustrationRes = 0,
        audioToSpeak = "小朋友很勇敢打预防针一点也没哭。"
    ),
    Exercise(
        id = "u257_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di bawah senja, sawah kuning keemasan terlihat sangat mempesona.",
        targetHanzi = "夕阳 下 金 黄 色的 稻田 格外 迷人",
        targetPinyin = "Xīyáng xià jīn huáng sède dàotián géwài mírén",
        wordChips = listOf("色的:sède", "金:jīn", "稻田:dàotián", "格外:géwài", "下:xià", "迷人:mírén", "黄:huáng", "夕阳:Xīyáng"),
        correctAnswer = "夕阳,下,金,黄,色的,稻田,格外,迷人",
        audioToSpeak = "夕阳下金黄色的稻田格外迷人。"
    )
)
