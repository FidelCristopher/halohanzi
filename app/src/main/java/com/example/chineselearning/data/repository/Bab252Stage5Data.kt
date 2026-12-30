package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 252 - Stage 5: Bersih, Terang & Secukupnya
 * Kosakata: 清洁 (qīngjié), 明亮 (míngliàng), 适度 (shìdù)
 */

val bab252Stage5Part1Exercises = listOf(
    Exercise(
        id = "u252_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "阿姨每天把办公室打扫得非常清洁",
        targetPinyin = "Āyí měitiān bǎ bàngōngshì dǎsǎo de fēicháng qīngjié",
        targetTranslation = "Bibi setiap hari membersihkan kantor dengan sangat bersih.",
        dialogueSpeakerText = "这间新教室宽敞又明亮大家很喜欢",
        dialogueSpeakerPinyin = "Zhèjiānxīn jiàoshì kuānchang yòu míngliàng dàjiā hěn xǐhuan",
        dialogueBlankIsFirst = true,
        wordChips = listOf("每天:měitiān", "阿姨:Āyí", "得:de", "非常:fēicháng", "办公室:bàngōngshì", "清洁:qīngjié", "打扫:dǎsǎo", "把:bǎ"),
        correctAnswer = "阿姨,每天,把,办公室,打扫,得,非常,清洁",
        audioToSpeak = "阿姨每天把办公室打扫得非常清洁。"
    ),
    Exercise(
        id = "u252_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这间新教室宽敞又明亮大家很喜欢",
        targetPinyin = "Zhèjiānxīn jiàoshì kuānchang yòu míngliàng dàjiā hěn xǐhuan",
        targetTranslation = "Ruang kelas baru ini luas dan terang, semua orang suka.",
        dialogueSpeakerText = "阿姨每天把办公室打扫得非常清洁",
        dialogueSpeakerPinyin = "Āyí měitiān bǎ bàngōngshì dǎsǎo de fēicháng qīngjié",
        dialogueBlankIsFirst = false,
        wordChips = listOf("宽敞:kuānchang", "很:hěn", "喜欢:xǐhuan", "这间新:Zhèjiānxīn", "又:yòu", "教室:jiàoshì", "大家:dàjiā", "明亮:míngliàng"),
        correctAnswer = "这间新,教室,宽敞,又,明亮,大家,很,喜欢",
        audioToSpeak = "这间新教室宽敞又明亮大家很喜欢。"
    ),
    Exercise(
        id = "u252_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "阿姨每天把办公室打扫得非常清洁",
        targetPinyin = "Āyí měitiān bǎ bàngōngshì dǎsǎo de fēicháng qīngjié",
        targetTranslation = "Bibi setiap hari membersihkan kantor dengan sangat bersih.",
        sentenceWithBlank = "____ 每天 把 办公室 打扫 得 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("阿姨:Āyí", "清洁:qīngjié", "每天:měitiān", "得:de"),
        correctAnswer = "阿姨,清洁",
        audioToSpeak = "阿姨每天把办公室打扫得非常清洁。"
    ),
    Exercise(
        id = "u252_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这间新教室宽敞又明亮大家很喜欢",
        targetPinyin = "Zhèjiānxīn jiàoshì kuānchang yòu míngliàng dàjiā hěn xǐhuan",
        targetTranslation = "Ruang kelas baru ini luas dan terang, semua orang suka.",
        sentenceWithBlank = "____ 教室 宽敞 又 明亮 大家 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这间新:Zhèjiānxīn", "喜欢:xǐhuan", "宽敞:kuānchang", "很:hěn"),
        correctAnswer = "这间新,喜欢",
        audioToSpeak = "这间新教室宽敞又明亮大家很喜欢。"
    ),
    Exercise(
        id = "u252_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清洁",
        targetPinyin = "qīngjié",
        targetTranslation = "bersih / membersihkan",
        correctAnswer = "bersih / membersihkan",
        audioToSpeak = "清洁",
        pictureOptions = listOf(
            PictureOption("u252_s5_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u252_s5_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u252_s5_p1_p1_1", "bersih / membersihkan", "", R.drawable.art_clean_bath, true),
            PictureOption("u252_s5_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u252_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明亮",
        targetPinyin = "míngliàng",
        targetTranslation = "terang benderang",
        correctAnswer = "terang benderang",
        audioToSpeak = "明亮",
        pictureOptions = listOf(
            PictureOption("u252_s5_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u252_s5_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u252_s5_p1_p2_1", "terang benderang", "", R.drawable.art_sun_morning, true),
            PictureOption("u252_s5_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u252_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s5_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u252_s5_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u252_s5_p1_q3_pc1_opt4", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u252_s5_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u252_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s5_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u252_s5_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u252_s5_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u252_s5_p1_q3_pc2_opt2", "mengawasi", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u252_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s5_p1_q3_1", "清洁", "qīngjié", "bersih / membersihkan"),
            MatchPairItem("u252_s5_p1_q3_2", "明亮", "míngliàng", "terang benderang"),
            MatchPairItem("u252_s5_p1_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s5_p1_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersih / membersihkan",
        sentenceWithBlank = "清洁 (________)",
        targetHanzi = "清洁",
        targetPinyin = "qīngjié",
        correctAnswer = "qingjie",
        keyboardKeys = listOf("q", "i", "n", "g", "j", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "清洁"
    ),
    Exercise(
        id = "u252_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terang benderang",
        sentenceWithBlank = "明亮 (________)",
        targetHanzi = "明亮",
        targetPinyin = "míngliàng",
        correctAnswer = "mingliang",
        keyboardKeys = listOf("m", "i", "n", "g", "l", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "明亮"
    ),
    Exercise(
        id = "u252_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阿姨 每天 把 办公室 打扫 得 非常 清洁",
        targetPinyin = "Āyí měitiān bǎ bàngōngshì dǎsǎo de fēicháng qīngjié",
        targetTranslation = "Bibi setiap hari membersihkan kantor dengan sangat bersih.",
        options = listOf(
            "Bibi setiap hari membersihkan kantor dengan sangat bersih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bibi setiap hari membersihkan kantor dengan sangat bersih.",
        audioToSpeak = "阿姨每天把办公室打扫得非常清洁。"
    ),
    Exercise(
        id = "u252_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这间新 教室 宽敞 又 明亮 大家 很 喜欢",
        targetPinyin = "Zhèjiānxīn jiàoshì kuānchang yòu míngliàng dàjiā hěn xǐhuan",
        targetTranslation = "Ruang kelas baru ini luas dan terang, semua orang suka.",
        options = listOf(
            "Ruang kelas baru ini luas dan terang, semua orang suka.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ruang kelas baru ini luas dan terang, semua orang suka.",
        audioToSpeak = "这间新教室宽敞又明亮大家很喜欢。"
    ),
    Exercise(
        id = "u252_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "阿姨 每天 把 办公室 打扫 得 非常 清洁",
        targetPinyin = "Āyí měitiān bǎ bàngōngshì dǎsǎo de fēicháng qīngjié",
        targetTranslation = "Bibi setiap hari membersihkan kantor dengan sangat bersih.",
        sentenceWithBlank = "Bibi setiap hari membersihkan kantor dengan sangat ________.",
        options = listOf("transparan", "bersih", "mengawasi", "memantau"),
        correctAnswer = "bersih",
        audioToSpeak = "阿姨每天把办公室打扫得非常清洁。"
    ),
    Exercise(
        id = "u252_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bibi setiap hari membersihkan kantor dengan sangat bersih.",
        targetHanzi = "阿姨 每天 把 办公室 打扫 得 非常 清洁",
        targetPinyin = "Āyí měitiān bǎ bàngōngshì dǎsǎo de fēicháng qīngjié",
        wordChips = listOf("每天:měitiān", "阿姨:Āyí", "得:de", "非常:fēicháng", "办公室:bàngōngshì", "清洁:qīngjié", "打扫:dǎsǎo", "把:bǎ"),
        correctAnswer = "阿姨,每天,把,办公室,打扫,得,非常,清洁",
        illustrationRes = 0,
        audioToSpeak = "阿姨每天把办公室打扫得非常清洁。"
    ),
    Exercise(
        id = "u252_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ruang kelas baru ini luas dan terang, semua orang suka.",
        targetHanzi = "这间新 教室 宽敞 又 明亮 大家 很 喜欢",
        targetPinyin = "Zhèjiānxīn jiàoshì kuānchang yòu míngliàng dàjiā hěn xǐhuan",
        wordChips = listOf("宽敞:kuānchang", "很:hěn", "喜欢:xǐhuan", "这间新:Zhèjiānxīn", "又:yòu", "教室:jiàoshì", "大家:dàjiā", "明亮:míngliàng"),
        correctAnswer = "这间新,教室,宽敞,又,明亮,大家,很,喜欢",
        audioToSpeak = "这间新教室宽敞又明亮大家很喜欢。"
    )
)

val bab252Stage5Part2Exercises = listOf(
    Exercise(
        id = "u252_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明亮",
        targetPinyin = "míngliàng",
        targetTranslation = "terang benderang",
        correctAnswer = "terang benderang",
        audioToSpeak = "明亮",
        pictureOptions = listOf(
            PictureOption("u252_s5_p2_p1_1", "terang benderang", "", R.drawable.art_sun_morning, true),
            PictureOption("u252_s5_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u252_s5_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u252_s5_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u252_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适度",
        targetPinyin = "shìdù",
        targetTranslation = "secukupnya / moderat",
        correctAnswer = "secukupnya / moderat",
        audioToSpeak = "适度",
        pictureOptions = listOf(
            PictureOption("u252_s5_p2_p2_1", "secukupnya / moderat", "", R.drawable.art_work_clipboard, true),
            PictureOption("u252_s5_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u252_s5_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u252_s5_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u252_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s5_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u252_s5_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u252_s5_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u252_s5_p2_q3_pc1_opt2", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u252_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s5_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u252_s5_p2_q3_pc2_opt3", "mengawasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u252_s5_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u252_s5_p2_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u252_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s5_p2_q3_1", "明亮", "míngliàng", "terang benderang"),
            MatchPairItem("u252_s5_p2_q3_2", "适度", "shìdù", "secukupnya / moderat"),
            MatchPairItem("u252_s5_p2_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s5_p2_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terang benderang",
        sentenceWithBlank = "明亮 (________)",
        targetHanzi = "明亮",
        targetPinyin = "míngliàng",
        correctAnswer = "mingliang",
        keyboardKeys = listOf("m", "i", "n", "g", "l", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "明亮"
    ),
    Exercise(
        id = "u252_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secukupnya / moderat",
        sentenceWithBlank = "适度 (________)",
        targetHanzi = "适度",
        targetPinyin = "shìdù",
        correctAnswer = "shidu",
        keyboardKeys = listOf("s", "h", "i", "d", "u", "a", "e", "o", "b", "g", "j", "l"),
        audioToSpeak = "适度"
    ),
    Exercise(
        id = "u252_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 劳累 时 适度 休息 能 提高 效率",
        targetPinyin = "Gōngzuò láolèi shí shìdù xiūxi néng tígāo xiàolǜ",
        targetTranslation = "Saat lelah bekerja, istirahat secukupnya dapat meningkatkan efisiensi.",
        options = listOf(
            "Saat lelah bekerja, istirahat secukupnya dapat meningkatkan efisiensi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat lelah bekerja, istirahat secukupnya dapat meningkatkan efisiensi.",
        audioToSpeak = "工作劳累时适度休息能提高效率。"
    ),
    Exercise(
        id = "u252_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 用 清洁 能源 有利于 保护 地球 环境",
        targetPinyin = "Duō yòng qīngjié néngyuán yǒulìyú bǎohù dìqiú huánjìng",
        targetTranslation = "Lebih banyak memakai energi bersih baik untuk melindungi bumi.",
        options = listOf(
            "Lebih banyak memakai energi bersih baik untuk melindungi bumi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lebih banyak memakai energi bersih baik untuk melindungi bumi.",
        audioToSpeak = "多用清洁能源有利于保护地球环境。"
    ),
    Exercise(
        id = "u252_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "工作 劳累 时 适度 休息 能 提高 效率",
        targetPinyin = "Gōngzuò láolèi shí shìdù xiūxi néng tígāo xiàolǜ",
        targetTranslation = "Saat lelah bekerja, istirahat secukupnya dapat meningkatkan efisiensi.",
        sentenceWithBlank = "Arti dari 「明亮」 adalah ________.",
        options = listOf("memantau", "terang benderang", "transparan", "mengawasi"),
        correctAnswer = "terang benderang",
        audioToSpeak = "工作劳累时适度休息能提高效率。"
    ),
    Exercise(
        id = "u252_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat lelah bekerja, istirahat secukupnya dapat meningkatkan efisiensi.",
        targetHanzi = "工作 劳累 时 适度 休息 能 提高 效率",
        targetPinyin = "Gōngzuò láolèi shí shìdù xiūxi néng tígāo xiàolǜ",
        wordChips = listOf("效率:xiàolǜ", "休息:xiūxi", "能:néng", "适度:shìdù", "劳累:láolèi", "工作:Gōngzuò", "提高:tígāo", "时:shí"),
        correctAnswer = "工作,劳累,时,适度,休息,能,提高,效率",
        illustrationRes = 0,
        audioToSpeak = "工作劳累时适度休息能提高效率。"
    ),
    Exercise(
        id = "u252_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lebih banyak memakai energi bersih baik untuk melindungi bumi.",
        targetHanzi = "多 用 清洁 能源 有利于 保护 地球 环境",
        targetPinyin = "Duō yòng qīngjié néngyuán yǒulìyú bǎohù dìqiú huánjìng",
        wordChips = listOf("能源:néngyuán", "保护:bǎohù", "地球:dìqiú", "环境:huánjìng", "有利于:yǒulìyú", "用:yòng", "多:Duō", "清洁:qīngjié"),
        correctAnswer = "多,用,清洁,能源,有利于,保护,地球,环境",
        audioToSpeak = "多用清洁能源有利于保护地球环境。"
    )
)
