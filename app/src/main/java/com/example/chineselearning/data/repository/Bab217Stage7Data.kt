package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab217Stage7Part1Exercises = listOf(
    Exercise(
        id = "u217_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门锁好自行车防止被小偷偷走",
        targetPinyin = "Chūmén suǒ hǎo zìxíngchē fángzhǐ bèi xiǎotōu tōu zǒu",
        targetTranslation = "Keluar rumah kunci sepeda baik-baik cegah dicuri pencuri.",
        dialogueSpeakerText = "高温度煮沸可以杀死水中的细菌",
        dialogueSpeakerPinyin = "Gāo wēndù zhǔfèi kěyǐ shā sǐ shuǐzhōng de xìjūn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("被:bèi", "防止:fángzhǐ", "偷:tōu", "锁:suǒ", "好:hǎo", "走:zǒu", "自行车:zìxíngchē", "小偷:xiǎotōu", "出门:Chūmén"),
        correctAnswer = "出门,锁,好,自行车,防止,被,小偷,偷,走",
        audioToSpeak = "出门锁好自行车防止被小偷偷走"
    ),
    Exercise(
        id = "u217_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "高温度煮沸可以杀死水中的细菌",
        targetPinyin = "Gāo wēndù zhǔfèi kěyǐ shā sǐ shuǐzhōng de xìjūn",
        targetTranslation = "Merebus suhu tinggi bisa membunuh bakteri di dalam air.",
        dialogueSpeakerText = "出门锁好自行车防止被小偷偷走",
        dialogueSpeakerPinyin = "Chūmén suǒ hǎo zìxíngchē fángzhǐ bèi xiǎotōu tōu zǒu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("死:sǐ", "水中:shuǐzhōng", "温度:wēndù", "煮沸:zhǔfèi", "高:Gāo", "细菌:xìjūn", "杀:shā", "的:de", "可以:kěyǐ"),
        correctAnswer = "高,温度,煮沸,可以,杀,死,水中,的,细菌",
        audioToSpeak = "高温度煮沸可以杀死水中的细菌"
    ),
    Exercise(
        id = "u217_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门锁好自行车防止被小偷偷走",
        targetPinyin = "Chūmén suǒ hǎo zìxíngchē fángzhǐ bèi xiǎotōu tōu zǒu",
        targetTranslation = "Keluar rumah kunci sepeda baik-baik cegah dicuri pencuri.",
        sentenceWithBlank = "____ 锁 好 自行车 防止 被 小偷 偷 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "走:zǒu", "被:bèi", "防止:fángzhǐ"),
        correctAnswer = "出门,走",
        audioToSpeak = "出门锁好自行车防止被小偷偷走"
    ),
    Exercise(
        id = "u217_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "高温度煮沸可以杀死水中的细菌",
        targetPinyin = "Gāo wēndù zhǔfèi kěyǐ shā sǐ shuǐzhōng de xìjūn",
        targetTranslation = "Merebus suhu tinggi bisa membunuh bakteri di dalam air.",
        sentenceWithBlank = "____ 温度 煮沸 可以 杀 死 水中 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("高:Gāo", "细菌:xìjūn", "死:sǐ", "水中:shuǐzhōng"),
        correctAnswer = "高,细菌",
        audioToSpeak = "高温度煮沸可以杀死水中的细菌"
    ),
    Exercise(
        id = "u217_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "偷",
        targetPinyin = "tōu",
        targetTranslation = "mencuri / diam-diam",
        correctAnswer = "mencuri / diam-diam",
        audioToSpeak = "偷",
        pictureOptions = listOf(
            PictureOption("u217_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u217_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u217_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u217_s7_p1_opt1_1", "mencuri / diam-diam", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u217_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "杀",
        targetPinyin = "shā",
        targetTranslation = "membunuh",
        correctAnswer = "membunuh",
        audioToSpeak = "杀",
        pictureOptions = listOf(
            PictureOption("u217_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u217_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u217_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u217_s7_p1_opt2_1", "membunuh", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u217_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s7_p1_m3_1", "偷", "tōu", "mencuri / diam-diam"),
            MatchPairItem("u217_s7_p1_m3_2", "杀", "shā", "membunuh")
        )
    ),

    Exercise(
        id = "u217_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencuri / diam-diam",
        sentenceWithBlank = "偷 (________)",
        targetHanzi = "偷",
        targetPinyin = "tōu",
        correctAnswer = "tou",
        keyboardKeys = listOf("t", "o", "u", "a", "e", "i", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "偷"
    ),

    Exercise(
        id = "u217_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membunuh",
        sentenceWithBlank = "杀 (________)",
        targetHanzi = "杀",
        targetPinyin = "shā",
        correctAnswer = "sha",
        keyboardKeys = listOf("s", "h", "a", "e", "i", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "杀"
    ),

    Exercise(
        id = "u217_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 锁 好 自行车 防止 被 小偷 偷 走",
        targetPinyin = "Chūmén suǒ hǎo zìxíngchē fángzhǐ bèi xiǎotōu tōu zǒu",
        targetTranslation = "Keluar rumah kunci sepeda baik-baik cegah dicuri pencuri.",
        correctAnswer = "Keluar rumah kunci sepeda baik-baik cegah dicuri pencuri.",
        audioToSpeak = "出门锁好自行车防止被小偷偷走",
        options = listOf(
            "Keluar rumah kunci sepeda baik-baik cegah dicuri pencuri.",
            "Suasana kerja tim perusahaan selain santai juga efisien.",
            "Mendengar libur wajahnya menampakkan senyum gembira.",
            "Pagi buta di atas daun bergantung tetesan embun bening."
        )
    ),

    Exercise(
        id = "u217_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "高 温度 煮沸 可以 杀 死 水中 的 细菌",
        targetPinyin = "Gāo wēndù zhǔfèi kěyǐ shā sǐ shuǐzhōng de xìjūn",
        targetTranslation = "Merebus suhu tinggi bisa membunuh bakteri di dalam air.",
        correctAnswer = "Merebus suhu tinggi bisa membunuh bakteri di dalam air.",
        illustrationRes = 0,
        audioToSpeak = "高温度煮沸可以杀死水中的细菌",
        options = listOf(
            "Merebus suhu tinggi bisa membunuh bakteri di dalam air.",
            "Rice cooker pintar ini juga bisa dijadwalkan memasak bubur.",
            "Keluar rumah kunci sepeda baik-baik cegah dicuri pencuri.",
            "Saat semua berusaha jangan sampai bermalas-malasan."
        )
    ),

    Exercise(
        id = "u217_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluar rumah kunci sepeda baik-baik cegah dicuri pencuri.",
        targetHanzi = "出门 锁 好 自行车 防止 被 小偷 偷 走",
        targetPinyin = "Chūmén suǒ hǎo zìxíngchē fángzhǐ bèi xiǎotōu tōu zǒu",
        wordChips = listOf("被:bèi", "防止:fángzhǐ", "偷:tōu", "锁:suǒ", "好:hǎo", "走:zǒu", "自行车:zìxíngchē", "小偷:xiǎotōu", "出门:Chūmén"),
        correctAnswer = "出门,锁,好,自行车,防止,被,小偷,偷,走",
        illustrationRes = 0,
        audioToSpeak = "出门锁好自行车防止被小偷偷走"
    ),

    Exercise(
        id = "u217_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Merebus suhu tinggi bisa membunuh bakteri di dalam air.",
        targetHanzi = "高 温度 煮沸 可以 杀 死 水中 的 细菌",
        targetPinyin = "Gāo wēndù zhǔfèi kěyǐ shā sǐ shuǐzhōng de xìjūn",
        wordChips = listOf("死:sǐ", "水中:shuǐzhōng", "温度:wēndù", "煮沸:zhǔfèi", "高:Gāo", "细菌:xìjūn", "杀:shā", "的:de", "可以:kěyǐ"),
        correctAnswer = "高,温度,煮沸,可以,杀,死,水中,的,细菌",
        audioToSpeak = "高温度煮沸可以杀死水中的细菌"
    )
)

val bab217Stage7Part2Exercises = listOf(
    Exercise(
        id = "u217_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "杀",
        targetPinyin = "shā",
        targetTranslation = "membunuh",
        correctAnswer = "membunuh",
        audioToSpeak = "杀",
        pictureOptions = listOf(
            PictureOption("u217_s7_p2_opt1_1", "membunuh", "", R.drawable.art_mod_wrong, true),
            PictureOption("u217_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u217_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u217_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u217_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "偷",
        targetPinyin = "tōu",
        targetTranslation = "mencuri / diam-diam",
        correctAnswer = "mencuri / diam-diam",
        audioToSpeak = "偷",
        pictureOptions = listOf(
            PictureOption("u217_s7_p2_q2_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u217_s7_p2_q2_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u217_s7_p2_q2_pc1_opt3", "mencuri / diam-diam", "", R.drawable.art_mod_wrong, true),
            PictureOption("u217_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u217_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s7_p2_m2_1", "偷", "tōu", "mencuri / diam-diam"),
            MatchPairItem("u217_s7_p2_m2_2", "杀", "shā", "membunuh")
        )
    ),

    Exercise(
        id = "u217_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membunuh",
        sentenceWithBlank = "杀 (________)",
        targetHanzi = "杀",
        targetPinyin = "shā",
        correctAnswer = "sha",
        keyboardKeys = listOf("s", "h", "a", "e", "i", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "杀"
    ),

    Exercise(
        id = "u217_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 都 努力 时 千万 不能 偷 懒",
        targetPinyin = "Dàjiā dōu nǔlì shí qiānwàn bùnéng tōu lǎn",
        targetTranslation = "Saat semua berusaha jangan sampai bermalas-malasan.",
        correctAnswer = "Saat semua berusaha jangan sampai bermalas-malasan.",
        audioToSpeak = "大家都努力时千万不能偷懒",
        options = listOf(
            "Saat semua berusaha jangan sampai bermalas-malasan.",
            "Mendengar libur wajahnya menampakkan senyum gembira.",
            "Pagi buta di atas daun bergantung tetesan embun bening.",
            "Silakan duduk sebentar saya seduhkan seteko teh hijau."
        )
    ),

    Exercise(
        id = "u217_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "法律 严禁 捕 杀 国家 保护 动物",
        targetPinyin = "Fǎlǜ yánjìn bǔ shā guójiā bǎohù dòngwù",
        targetTranslation = "Hukum melarang keras perburuan satwa dilindungi negara.",
        correctAnswer = "Hukum melarang keras perburuan satwa dilindungi negara.",
        illustrationRes = 0,
        audioToSpeak = "法律严禁捕杀国家保护动物",
        options = listOf(
            "Hukum melarang keras perburuan satwa dilindungi negara.",
            "Keluar rumah kunci sepeda baik-baik cegah dicuri pencuri.",
            "Merebus suhu tinggi bisa membunuh bakteri di dalam air.",
            "Saat semua berusaha jangan sampai bermalas-malasan."
        )
    ),

    Exercise(
        id = "u217_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat semua berusaha jangan sampai bermalas-malasan.",
        targetHanzi = "大家 都 努力 时 千万 不能 偷 懒",
        targetPinyin = "Dàjiā dōu nǔlì shí qiānwàn bùnéng tōu lǎn",
        wordChips = listOf("努力:nǔlì", "千万:qiānwàn", "懒:lǎn", "时:shí", "偷:tōu", "不能:bùnéng", "大家:Dàjiā", "都:dōu"),
        correctAnswer = "大家,都,努力,时,千万,不能,偷,懒",
        illustrationRes = 0,
        audioToSpeak = "大家都努力时千万不能偷懒"
    ),

    Exercise(
        id = "u217_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hukum melarang keras perburuan satwa dilindungi negara.",
        targetHanzi = "法律 严禁 捕 杀 国家 保护 动物",
        targetPinyin = "Fǎlǜ yánjìn bǔ shā guójiā bǎohù dòngwù",
        wordChips = listOf("国家:guójiā", "捕:bǔ", "法律:Fǎlǜ", "杀:shā", "动物:dòngwù", "严禁:yánjìn", "保护:bǎohù"),
        correctAnswer = "法律,严禁,捕,杀,国家,保护,动物",
        audioToSpeak = "法律严禁捕杀国家保护动物"
    )
)
