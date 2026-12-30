package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab223Stage4Part1Exercises = listOf(
    Exercise(
        id = "u223_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有趣的实验激发了孩子们对科学的热爱",
        targetPinyin = "Yǒuqùde shíyàn jīfā le háizi men duì kēxué de rè’ài",
        targetTranslation = "Eksperimen seru membangkitkan kecintaan anak-anak pada sains.",
        dialogueSpeakerText = "你刚才那番话给了我很大的启发",
        dialogueSpeakerPinyin = "Nǐ gāngcái nà fān huà gěi le wǒ hěn dà de qǐfā",
        dialogueBlankIsFirst = true,
        wordChips = listOf("孩子:háizi", "实验:shíyàn", "了:le", "热爱:rè’ài", "激发:jīfā", "有趣的:Yǒuqùde", "科学:kēxué", "对:duì", "的:de", "们:men"),
        correctAnswer = "有趣的,实验,激发,了,孩子,们,对,科学,的,热爱",
        audioToSpeak = "有趣的实验激发了孩子们对科学的热爱"
    ),
    Exercise(
        id = "u223_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你刚才那番话给了我很大的启发",
        targetPinyin = "Nǐ gāngcái nà fān huà gěi le wǒ hěn dà de qǐfā",
        targetTranslation = "Ucapanmu barusan memberi saya inspirasi yang sangat besar.",
        dialogueSpeakerText = "有趣的实验激发了孩子们对科学的热爱",
        dialogueSpeakerPinyin = "Yǒuqùde shíyàn jīfā le háizi men duì kēxué de rè’ài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("番:fān", "很:hěn", "话:huà", "的:de", "刚才:gāngcái", "我:wǒ", "你:Nǐ", "启发:qǐfā", "给:gěi", "了:le", "大:dà", "那:nà"),
        correctAnswer = "你,刚才,那,番,话,给,了,我,很,大,的,启发",
        audioToSpeak = "你刚才那番话给了我很大的启发"
    ),
    Exercise(
        id = "u223_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有趣的实验激发了孩子们对科学的热爱",
        targetPinyin = "Yǒuqùde shíyàn jīfā le háizi men duì kēxué de rè’ài",
        targetTranslation = "Eksperimen seru membangkitkan kecintaan anak-anak pada sains.",
        sentenceWithBlank = "____ 实验 激发 了 孩子 们 对 科学 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有趣的:Yǒuqùde", "热爱:rè’ài", "孩子:háizi", "实验:shíyàn"),
        correctAnswer = "有趣的,热爱",
        audioToSpeak = "有趣的实验激发了孩子们对科学的热爱"
    ),
    Exercise(
        id = "u223_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你刚才那番话给了我很大的启发",
        targetPinyin = "Nǐ gāngcái nà fān huà gěi le wǒ hěn dà de qǐfā",
        targetTranslation = "Ucapanmu barusan memberi saya inspirasi yang sangat besar.",
        sentenceWithBlank = "____ 刚才 那 番 话 给 了 我 很 大 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "启发:qǐfā", "番:fān", "很:hěn"),
        correctAnswer = "你,启发",
        audioToSpeak = "你刚才那番话给了我很大的启发"
    ),
    Exercise(
        id = "u223_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激发",
        targetPinyin = "jīfā",
        targetTranslation = "membangkitkan / memicu",
        correctAnswer = "membangkitkan / memicu",
        audioToSpeak = "激发",
        pictureOptions = listOf(
            PictureOption("u223_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u223_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u223_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u223_s4_p1_opt1_1", "membangkitkan / memicu", "", R.drawable.art_body_hair, true)
        )
    ),

    Exercise(
        id = "u223_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启发",
        targetPinyin = "qǐfā",
        targetTranslation = "menginspirasi / mencerahkan",
        correctAnswer = "menginspirasi / mencerahkan",
        audioToSpeak = "启发",
        pictureOptions = listOf(
            PictureOption("u223_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u223_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u223_s4_p1_opt2_1", "menginspirasi / mencerahkan", "", R.drawable.art_edu_study, true),
            PictureOption("u223_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u223_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理性",
        targetPinyin = "lǐxìng",
        targetTranslation = "rasional / logis",
        correctAnswer = "rasional / logis",
        audioToSpeak = "理性",
        pictureOptions = listOf(
            PictureOption("u223_s4_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u223_s4_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u223_s4_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u223_s4_p1_q3_pc1_opt1", "rasional / logis", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u223_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s4_p1_m3_1", "激发", "jīfā", "membangkitkan / memicu"),
            MatchPairItem("u223_s4_p1_m3_2", "启发", "qǐfā", "menginspirasi / mencerahkan"),
            MatchPairItem("u223_s4_p1_m3_3", "理性", "lǐxìng", "rasional / logis")
        )
    ),

    Exercise(
        id = "u223_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangkitkan / memicu",
        sentenceWithBlank = "激发 (________)",
        targetHanzi = "激发",
        targetPinyin = "jīfā",
        correctAnswer = "jifa",
        keyboardKeys = listOf("j", "i", "f", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "激发"
    ),

    Exercise(
        id = "u223_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menginspirasi / mencerahkan",
        sentenceWithBlank = "启发 (________)",
        targetHanzi = "启发",
        targetPinyin = "qǐfā",
        correctAnswer = "qifa",
        keyboardKeys = listOf("q", "i", "f", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "启发"
    ),

    Exercise(
        id = "u223_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有趣的 实验 激发 了 孩子 们 对 科学 的 热爱",
        targetPinyin = "Yǒuqùde shíyàn jīfā le háizi men duì kēxué de rè’ài",
        targetTranslation = "Eksperimen seru membangkitkan kecintaan anak-anak pada sains.",
        correctAnswer = "Eksperimen seru membangkitkan kecintaan anak-anak pada sains.",
        audioToSpeak = "有趣的实验激发了孩子们对科学的热爱",
        options = listOf(
            "Eksperimen seru membangkitkan kecintaan anak-anak pada sains.",
            "Performa pendinginan laptop keluaran baru ini sangat unggul.",
            "Gizi cukup sangat krusial bagi tumbuh kembang fisik remaja.",
            "Ganti sudut pandang dan ubah pola pikir, masalah jadi sederhana."
        )
    ),

    Exercise(
        id = "u223_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 刚才 那 番 话 给 了 我 很 大 的 启发",
        targetPinyin = "Nǐ gāngcái nà fān huà gěi le wǒ hěn dà de qǐfā",
        targetTranslation = "Ucapanmu barusan memberi saya inspirasi yang sangat besar.",
        correctAnswer = "Ucapanmu barusan memberi saya inspirasi yang sangat besar.",
        illustrationRes = 0,
        audioToSpeak = "你刚才那番话给了我很大的启发",
        options = listOf(
            "Ucapanmu barusan memberi saya inspirasi yang sangat besar.",
            "Buku ini menginspirasi saya memikirkan ulang tujuan hidup.",
            "Sering mengerjakan soal logika membuat otak tetap gesit.",
            "Menjaga lingkungan umum mencerminkan kualitas budi warga."
        )
    ),

    Exercise(
        id = "u223_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Eksperimen seru membangkitkan kecintaan anak-anak pada sains.",
        targetHanzi = "有趣的 实验 激发 了 孩子 们 对 科学 的 热爱",
        targetPinyin = "Yǒuqùde shíyàn jīfā le háizi men duì kēxué de rè’ài",
        wordChips = listOf("孩子:háizi", "实验:shíyàn", "了:le", "热爱:rè’ài", "激发:jīfā", "有趣的:Yǒuqùde", "科学:kēxué", "对:duì", "的:de", "们:men"),
        correctAnswer = "有趣的,实验,激发,了,孩子,们,对,科学,的,热爱",
        illustrationRes = 0,
        audioToSpeak = "有趣的实验激发了孩子们对科学的热爱"
    ),

    Exercise(
        id = "u223_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ucapanmu barusan memberi saya inspirasi yang sangat besar.",
        targetHanzi = "你 刚才 那 番 话 给 了 我 很 大 的 启发",
        targetPinyin = "Nǐ gāngcái nà fān huà gěi le wǒ hěn dà de qǐfā",
        wordChips = listOf("番:fān", "很:hěn", "话:huà", "的:de", "刚才:gāngcái", "我:wǒ", "你:Nǐ", "启发:qǐfā", "给:gěi", "了:le", "大:dà", "那:nà"),
        correctAnswer = "你,刚才,那,番,话,给,了,我,很,大,的,启发",
        audioToSpeak = "你刚才那番话给了我很大的启发"
    )
)

val bab223Stage4Part2Exercises = listOf(
    Exercise(
        id = "u223_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启发",
        targetPinyin = "qǐfā",
        targetTranslation = "menginspirasi / mencerahkan",
        correctAnswer = "menginspirasi / mencerahkan",
        audioToSpeak = "启发",
        pictureOptions = listOf(
            PictureOption("u223_s4_p2_opt1_1", "menginspirasi / mencerahkan", "", R.drawable.art_edu_study, true),
            PictureOption("u223_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u223_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u223_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u223_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理性",
        targetPinyin = "lǐxìng",
        targetTranslation = "rasional / logis",
        correctAnswer = "rasional / logis",
        audioToSpeak = "理性",
        pictureOptions = listOf(
            PictureOption("u223_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u223_s4_p2_opt2_1", "rasional / logis", "", R.drawable.art_edu_study, true),
            PictureOption("u223_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u223_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u223_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激发",
        targetPinyin = "jīfā",
        targetTranslation = "membangkitkan / memicu",
        correctAnswer = "membangkitkan / memicu",
        audioToSpeak = "激发",
        pictureOptions = listOf(
            PictureOption("u223_s4_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u223_s4_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u223_s4_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u223_s4_p2_q3_pc1_opt3", "membangkitkan / memicu", "", R.drawable.art_body_hair, true)
        )
    ),
    Exercise(
        id = "u223_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s4_p2_m3_1", "激发", "jīfā", "membangkitkan / memicu"),
            MatchPairItem("u223_s4_p2_m3_2", "启发", "qǐfā", "menginspirasi / mencerahkan"),
            MatchPairItem("u223_s4_p2_m3_3", "理性", "lǐxìng", "rasional / logis")
        )
    ),

    Exercise(
        id = "u223_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menginspirasi / mencerahkan",
        sentenceWithBlank = "启发 (________)",
        targetHanzi = "启发",
        targetPinyin = "qǐfā",
        correctAnswer = "qifa",
        keyboardKeys = listOf("q", "i", "f", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "启发"
    ),

    Exercise(
        id = "u223_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rasional / logis",
        sentenceWithBlank = "理性 (________)",
        targetHanzi = "理性",
        targetPinyin = "lǐxìng",
        correctAnswer = "lixing",
        keyboardKeys = listOf("l", "i", "x", "n", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "理性"
    ),

    Exercise(
        id = "u223_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 促销 活动 我们 应该 保持 理性 消费",
        targetPinyin = "Miànduì cùxiāo huódòng wǒmen yīnggāi bǎochí lǐxìng xiāofèi",
        targetTranslation = "Menghadapi promo diskon kita harus tetap berbelanja rasional.",
        correctAnswer = "Menghadapi promo diskon kita harus tetap berbelanja rasional.",
        audioToSpeak = "面对促销活动我们应该保持理性消费",
        options = listOf(
            "Menghadapi promo diskon kita harus tetap berbelanja rasional.",
            "Gizi cukup sangat krusial bagi tumbuh kembang fisik remaja.",
            "Ganti sudut pandang dan ubah pola pikir, masalah jadi sederhana.",
            "Eksperimen seru membangkitkan kecintaan anak-anak pada sains."
        )
    ),

    Exercise(
        id = "u223_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 本 书 启发 我 重新 思考 了 人生 目标",
        targetPinyin = "Zhè běn shū qǐfā wǒ chóngxīn sīkǎo le rénshēng mùbiāo",
        targetTranslation = "Buku ini menginspirasi saya memikirkan ulang tujuan hidup.",
        correctAnswer = "Buku ini menginspirasi saya memikirkan ulang tujuan hidup.",
        illustrationRes = 0,
        audioToSpeak = "这本书启发我重新思考了人生目标",
        options = listOf(
            "Buku ini menginspirasi saya memikirkan ulang tujuan hidup.",
            "Sering mengerjakan soal logika membuat otak tetap gesit.",
            "Menjaga lingkungan umum mencerminkan kualitas budi warga.",
            "Profesor senior itu hidup sangat sederhana tidak mengejar kemewahan."
        )
    ),

    Exercise(
        id = "u223_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi promo diskon kita harus tetap berbelanja rasional.",
        targetHanzi = "面对 促销 活动 我们 应该 保持 理性 消费",
        targetPinyin = "Miànduì cùxiāo huódòng wǒmen yīnggāi bǎochí lǐxìng xiāofèi",
        wordChips = listOf("促销:cùxiāo", "活动:huódòng", "应该:yīnggāi", "我们:wǒmen", "面对:Miànduì", "消费:xiāofèi", "保持:bǎochí", "理性:lǐxìng"),
        correctAnswer = "面对,促销,活动,我们,应该,保持,理性,消费",
        illustrationRes = 0,
        audioToSpeak = "面对促销活动我们应该保持理性消费"
    ),

    Exercise(
        id = "u223_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ini menginspirasi saya memikirkan ulang tujuan hidup.",
        targetHanzi = "这 本 书 启发 我 重新 思考 了 人生 目标",
        targetPinyin = "Zhè běn shū qǐfā wǒ chóngxīn sīkǎo le rénshēng mùbiāo",
        wordChips = listOf("了:le", "书:shū", "启发:qǐfā", "本:běn", "这:Zhè", "人生:rénshēng", "我:wǒ", "重新:chóngxīn", "目标:mùbiāo", "思考:sīkǎo"),
        correctAnswer = "这,本,书,启发,我,重新,思考,了,人生,目标",
        audioToSpeak = "这本书启发我重新思考了人生目标"
    )
)
