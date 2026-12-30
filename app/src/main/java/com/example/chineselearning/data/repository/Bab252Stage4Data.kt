package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 252 - Stage 4: Melalui, Membocorkan & Menembus
 * Kosakata: 透过 (tòuguò), 透露 (tòulù), 透 (tòu)
 */

val bab252Stage4Part1Exercises = listOf(
    Exercise(
        id = "u252_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "温暖的阳光透过窗户照在书桌上",
        targetPinyin = "Wēnnuǎnde yángguāng tòuguò chuānghu zhào zài shūzhuō shàng",
        targetTranslation = "Sinar matahari hangat menembus jendela menyinari meja belajar.",
        dialogueSpeakerText = "导演提前透露了新电影的部分剧情",
        dialogueSpeakerPinyin = "Dǎoyǎn tíqián tòulù lexīn diànyǐng de bùfen jùqíng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("上:shàng", "在:zài", "温暖的:Wēnnuǎnde", "书桌:shūzhuō", "照:zhào", "阳光:yángguāng", "透过:tòuguò", "窗户:chuānghu"),
        correctAnswer = "温暖的,阳光,透过,窗户,照,在,书桌,上",
        audioToSpeak = "温暖的阳光透过窗户照在书桌上。"
    ),
    Exercise(
        id = "u252_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "导演提前透露了新电影的部分剧情",
        targetPinyin = "Dǎoyǎn tíqián tòulù lexīn diànyǐng de bùfen jùqíng",
        targetTranslation = "Sutradara lebih dulu mengungkapkan sebagian alur film barunya.",
        dialogueSpeakerText = "温暖的阳光透过窗户照在书桌上",
        dialogueSpeakerPinyin = "Wēnnuǎnde yángguāng tòuguò chuānghu zhào zài shūzhuō shàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("提前:tíqián", "电影:diànyǐng", "部分:bùfen", "剧情:jùqíng", "导演:Dǎoyǎn", "透露:tòulù", "的:de", "了新:lexīn"),
        correctAnswer = "导演,提前,透露,了新,电影,的,部分,剧情",
        audioToSpeak = "导演提前透露了新电影的部分剧情。"
    ),
    Exercise(
        id = "u252_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "温暖的阳光透过窗户照在书桌上",
        targetPinyin = "Wēnnuǎnde yángguāng tòuguò chuānghu zhào zài shūzhuō shàng",
        targetTranslation = "Sinar matahari hangat menembus jendela menyinari meja belajar.",
        sentenceWithBlank = "____ 阳光 透过 窗户 照 在 书桌 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("温暖的:Wēnnuǎnde", "上:shàng", "在:zài", "书桌:shūzhuō"),
        correctAnswer = "温暖的,上",
        audioToSpeak = "温暖的阳光透过窗户照在书桌上。"
    ),
    Exercise(
        id = "u252_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "导演提前透露了新电影的部分剧情",
        targetPinyin = "Dǎoyǎn tíqián tòulù lexīn diànyǐng de bùfen jùqíng",
        targetTranslation = "Sutradara lebih dulu mengungkapkan sebagian alur film barunya.",
        sentenceWithBlank = "____ 提前 透露 了新 电影 的 部分 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("导演:Dǎoyǎn", "剧情:jùqíng", "提前:tíqián", "电影:diànyǐng"),
        correctAnswer = "导演,剧情",
        audioToSpeak = "导演提前透露了新电影的部分剧情。"
    ),
    Exercise(
        id = "u252_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "透过",
        targetPinyin = "tòuguò",
        targetTranslation = "melalui / menembus",
        correctAnswer = "melalui / menembus",
        audioToSpeak = "透过",
        pictureOptions = listOf(
            PictureOption("u252_s4_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u252_s4_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u252_s4_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u252_s4_p1_p1_1", "melalui / menembus", "", R.drawable.art_trans_go, true)
        )
    ),
    Exercise(
        id = "u252_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "透露",
        targetPinyin = "tòulù",
        targetTranslation = "mengungkapkan / membocorkan",
        correctAnswer = "mengungkapkan / membocorkan",
        audioToSpeak = "透露",
        pictureOptions = listOf(
            PictureOption("u252_s4_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u252_s4_p1_p2_1", "mengungkapkan / membocorkan", "", R.drawable.art_pos_out, true),
            PictureOption("u252_s4_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u252_s4_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u252_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s4_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u252_s4_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u252_s4_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u252_s4_p1_q3_pc1_opt1", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u252_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s4_p1_q3_pc2_opt4", "mengawasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u252_s4_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u252_s4_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u252_s4_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u252_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s4_p1_q3_1", "透过", "tòuguò", "melalui / menembus"),
            MatchPairItem("u252_s4_p1_q3_2", "透露", "tòulù", "mengungkapkan / membocorkan"),
            MatchPairItem("u252_s4_p1_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s4_p1_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melalui / menembus",
        sentenceWithBlank = "透过 (________)",
        targetHanzi = "透过",
        targetPinyin = "tòuguò",
        correctAnswer = "touguo",
        keyboardKeys = listOf("t", "o", "u", "g", "a", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "透过"
    ),
    Exercise(
        id = "u252_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengungkapkan / membocorkan",
        sentenceWithBlank = "透露 (________)",
        targetHanzi = "透露",
        targetPinyin = "tòulù",
        correctAnswer = "toulu",
        keyboardKeys = listOf("t", "o", "u", "l", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "透露"
    ),
    Exercise(
        id = "u252_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "温暖的 阳光 透过 窗户 照 在 书桌 上",
        targetPinyin = "Wēnnuǎnde yángguāng tòuguò chuānghu zhào zài shūzhuō shàng",
        targetTranslation = "Sinar matahari hangat menembus jendela menyinari meja belajar.",
        options = listOf(
            "Sinar matahari hangat menembus jendela menyinari meja belajar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sinar matahari hangat menembus jendela menyinari meja belajar.",
        audioToSpeak = "温暖的阳光透过窗户照在书桌上。"
    ),
    Exercise(
        id = "u252_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "导演 提前 透露 了新 电影 的 部分 剧情",
        targetPinyin = "Dǎoyǎn tíqián tòulù lexīn diànyǐng de bùfen jùqíng",
        targetTranslation = "Sutradara lebih dulu mengungkapkan sebagian alur film barunya.",
        options = listOf(
            "Sutradara lebih dulu mengungkapkan sebagian alur film barunya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sutradara lebih dulu mengungkapkan sebagian alur film barunya.",
        audioToSpeak = "导演提前透露了新电影的部分剧情。"
    ),
    Exercise(
        id = "u252_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "温暖的 阳光 透过 窗户 照 在 书桌 上",
        targetPinyin = "Wēnnuǎnde yángguāng tòuguò chuānghu zhào zài shūzhuō shàng",
        targetTranslation = "Sinar matahari hangat menembus jendela menyinari meja belajar.",
        sentenceWithBlank = "Arti dari 「透过」 adalah ________.",
        options = listOf("melalui", "mengawasi", "memantau", "transparan"),
        correctAnswer = "melalui",
        audioToSpeak = "温暖的阳光透过窗户照在书桌上。"
    ),
    Exercise(
        id = "u252_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sinar matahari hangat menembus jendela menyinari meja belajar.",
        targetHanzi = "温暖的 阳光 透过 窗户 照 在 书桌 上",
        targetPinyin = "Wēnnuǎnde yángguāng tòuguò chuānghu zhào zài shūzhuō shàng",
        wordChips = listOf("上:shàng", "在:zài", "温暖的:Wēnnuǎnde", "书桌:shūzhuō", "照:zhào", "阳光:yángguāng", "透过:tòuguò", "窗户:chuānghu"),
        correctAnswer = "温暖的,阳光,透过,窗户,照,在,书桌,上",
        illustrationRes = 0,
        audioToSpeak = "温暖的阳光透过窗户照在书桌上。"
    ),
    Exercise(
        id = "u252_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sutradara lebih dulu mengungkapkan sebagian alur film barunya.",
        targetHanzi = "导演 提前 透露 了新 电影 的 部分 剧情",
        targetPinyin = "Dǎoyǎn tíqián tòulù lexīn diànyǐng de bùfen jùqíng",
        wordChips = listOf("提前:tíqián", "电影:diànyǐng", "部分:bùfen", "剧情:jùqíng", "导演:Dǎoyǎn", "透露:tòulù", "的:de", "了新:lexīn"),
        correctAnswer = "导演,提前,透露,了新,电影,的,部分,剧情",
        audioToSpeak = "导演提前透露了新电影的部分剧情。"
    )
)

val bab252Stage4Part2Exercises = listOf(
    Exercise(
        id = "u252_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "透露",
        targetPinyin = "tòulù",
        targetTranslation = "mengungkapkan / membocorkan",
        correctAnswer = "mengungkapkan / membocorkan",
        audioToSpeak = "透露",
        pictureOptions = listOf(
            PictureOption("u252_s4_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u252_s4_p2_p1_1", "mengungkapkan / membocorkan", "", R.drawable.art_pos_out, true),
            PictureOption("u252_s4_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u252_s4_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u252_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "透",
        targetPinyin = "tòu",
        targetTranslation = "menembus / sangat",
        correctAnswer = "menembus / sangat",
        audioToSpeak = "透",
        pictureOptions = listOf(
            PictureOption("u252_s4_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u252_s4_p2_p2_1", "menembus / sangat", "", R.drawable.art_two_friends, true),
            PictureOption("u252_s4_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u252_s4_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u252_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s4_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u252_s4_p2_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u252_s4_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u252_s4_p2_q3_pc1_opt3", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u252_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s4_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u252_s4_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u252_s4_p2_q3_pc2_opt3", "mengawasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u252_s4_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u252_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s4_p2_q3_1", "透露", "tòulù", "mengungkapkan / membocorkan"),
            MatchPairItem("u252_s4_p2_q3_2", "透", "tòu", "menembus / sangat"),
            MatchPairItem("u252_s4_p2_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s4_p2_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengungkapkan / membocorkan",
        sentenceWithBlank = "透露 (________)",
        targetHanzi = "透露",
        targetPinyin = "tòulù",
        correctAnswer = "toulu",
        keyboardKeys = listOf("t", "o", "u", "l", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "透露"
    ),
    Exercise(
        id = "u252_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menembus / sangat",
        sentenceWithBlank = "透 (________)",
        targetHanzi = "透",
        targetPinyin = "tòu",
        correctAnswer = "tou",
        keyboardKeys = listOf("t", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "透"
    ),
    Exercise(
        id = "u252_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面的 大雨 把他 的 鞋子 淋 透 了",
        targetPinyin = "Wàimiànde dàyǔ bǎtā de xiézi lín tòu le",
        targetTranslation = "Hujan deras di luar membuat sepatunya basah kuyup menembus ke dalam.",
        options = listOf(
            "Hujan deras di luar membuat sepatunya basah kuyup menembus ke dalam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hujan deras di luar membuat sepatunya basah kuyup menembus ke dalam.",
        audioToSpeak = "外面的大雨把他的鞋子淋透了。"
    ),
    Exercise(
        id = "u252_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 放心 我 绝对 不会 透露 你的 秘密",
        targetPinyin = "Qǐng fàngxīn wǒ juéduì búhuì tòulù nǐde mìmì",
        targetTranslation = "Tenang saja, saya pasti tidak akan membocorkan rahasiamu.",
        options = listOf(
            "Tenang saja, saya pasti tidak akan membocorkan rahasiamu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tenang saja, saya pasti tidak akan membocorkan rahasiamu.",
        audioToSpeak = "请放心我绝对不会透露你的秘密。"
    ),
    Exercise(
        id = "u252_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "外面的 大雨 把他 的 鞋子 淋 透 了",
        targetPinyin = "Wàimiànde dàyǔ bǎtā de xiézi lín tòu le",
        targetTranslation = "Hujan deras di luar membuat sepatunya basah kuyup menembus ke dalam.",
        sentenceWithBlank = "Arti dari 「透露」 adalah ________.",
        options = listOf("memantau", "transparan", "mengungkapkan", "mengawasi"),
        correctAnswer = "mengungkapkan",
        audioToSpeak = "外面的大雨把他的鞋子淋透了。"
    ),
    Exercise(
        id = "u252_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan deras di luar membuat sepatunya basah kuyup menembus ke dalam.",
        targetHanzi = "外面的 大雨 把他 的 鞋子 淋 透 了",
        targetPinyin = "Wàimiànde dàyǔ bǎtā de xiézi lín tòu le",
        wordChips = listOf("淋:lín", "大雨:dàyǔ", "鞋子:xiézi", "把他:bǎtā", "外面的:Wàimiànde", "透:tòu", "了:le", "的:de"),
        correctAnswer = "外面的,大雨,把他,的,鞋子,淋,透,了",
        illustrationRes = 0,
        audioToSpeak = "外面的大雨把他的鞋子淋透了。"
    ),
    Exercise(
        id = "u252_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tenang saja, saya pasti tidak akan membocorkan rahasiamu.",
        targetHanzi = "请 放心 我 绝对 不会 透露 你的 秘密",
        targetPinyin = "Qǐng fàngxīn wǒ juéduì búhuì tòulù nǐde mìmì",
        wordChips = listOf("透露:tòulù", "你的:nǐde", "我:wǒ", "请:Qǐng", "秘密:mìmì", "放心:fàngxīn", "绝对:juéduì", "不会:búhuì"),
        correctAnswer = "请,放心,我,绝对,不会,透露,你的,秘密",
        audioToSpeak = "请放心我绝对不会透露你的秘密。"
    )
)
