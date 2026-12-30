package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 272 - Stage 2: Mempersiapkan, Menerapkan & Memenuhi
 * Kosakata: 筹备 (chóubèi), 推行 (tuīxíng), 履行 (lǚxíng)
 */

val bab272Stage2Part1Exercises = listOf(
    Exercise(
        id = "u272_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "为了这次婚礼他们提前半年开始筹备",
        targetPinyin = "Wèile zhècì hūnlǐ tāmen tíqián bànnián kāishǐ chóubèi",
        targetTranslation = "Demi pernikahan ini, mereka mulai mempersiapkan sejak setengah tahun lalu.",
        dialogueSpeakerText = "小区推行垃圾分类后环境整洁多了",
        dialogueSpeakerPinyin = "Xiǎoqū tuīxíng lājī fēnlèi hòu huánjìng zhěngjié duōle",
        dialogueBlankIsFirst = true,
        wordChips = listOf("提前:tíqián", "婚礼:hūnlǐ", "为了:Wèile", "他们:tāmen", "筹备:chóubèi", "这次:zhècì", "半年:bànnián", "开始:kāishǐ"),
        correctAnswer = "为了,这次,婚礼,他们,提前,半年,开始,筹备",
        audioToSpeak = "为了这次婚礼他们提前半年开始筹备。"
    ),
    Exercise(
        id = "u272_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小区推行垃圾分类后环境整洁多了",
        targetPinyin = "Xiǎoqū tuīxíng lājī fēnlèi hòu huánjìng zhěngjié duōle",
        targetTranslation = "Setelah kompleks menerapkan pemilahan sampah, lingkungan jauh lebih bersih.",
        dialogueSpeakerText = "为了这次婚礼他们提前半年开始筹备",
        dialogueSpeakerPinyin = "Wèile zhècì hūnlǐ tāmen tíqián bànnián kāishǐ chóubèi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("环境:huánjìng", "推行:tuīxíng", "小区:Xiǎoqū", "垃圾:lājī", "整洁:zhěngjié", "多了:duōle", "后:hòu", "分类:fēnlèi"),
        correctAnswer = "小区,推行,垃圾,分类,后,环境,整洁,多了",
        audioToSpeak = "小区推行垃圾分类后环境整洁多了。"
    ),
    Exercise(
        id = "u272_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "为了这次婚礼他们提前半年开始筹备",
        targetPinyin = "Wèile zhècì hūnlǐ tāmen tíqián bànnián kāishǐ chóubèi",
        targetTranslation = "Demi pernikahan ini, mereka mulai mempersiapkan sejak setengah tahun lalu.",
        sentenceWithBlank = "____ 这次 婚礼 他们 提前 半年 开始 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("为了:Wèile", "筹备:chóubèi", "提前:tíqián", "婚礼:hūnlǐ"),
        correctAnswer = "为了,筹备",
        audioToSpeak = "为了这次婚礼他们提前半年开始筹备。"
    ),
    Exercise(
        id = "u272_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小区推行垃圾分类后环境整洁多了",
        targetPinyin = "Xiǎoqū tuīxíng lājī fēnlèi hòu huánjìng zhěngjié duōle",
        targetTranslation = "Setelah kompleks menerapkan pemilahan sampah, lingkungan jauh lebih bersih.",
        sentenceWithBlank = "____ 推行 垃圾 分类 后 环境 整洁 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小区:Xiǎoqū", "多了:duōle", "环境:huánjìng", "推行:tuīxíng"),
        correctAnswer = "小区,多了",
        audioToSpeak = "小区推行垃圾分类后环境整洁多了。"
    ),
    Exercise(
        id = "u272_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "筹备",
        targetPinyin = "chóubèi",
        targetTranslation = "mempersiapkan acara",
        correctAnswer = "mempersiapkan acara",
        audioToSpeak = "筹备",
        pictureOptions = listOf(
            PictureOption("u272_s2_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u272_s2_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u272_s2_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u272_s2_p1_p1_1", "mempersiapkan acara", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u272_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推行",
        targetPinyin = "tuīxíng",
        targetTranslation = "menerapkan kebijakan",
        correctAnswer = "menerapkan kebijakan",
        audioToSpeak = "推行",
        pictureOptions = listOf(
            PictureOption("u272_s2_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u272_s2_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u272_s2_p1_p2_1", "menerapkan kebijakan", "", R.drawable.art_law_court, true),
            PictureOption("u272_s2_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u272_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s2_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u272_s2_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u272_s2_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u272_s2_p1_q3_pc1_opt4", "memulai / meluncurkan", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u272_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s2_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u272_s2_p1_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u272_s2_p1_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u272_s2_p1_q3_pc2_opt4", "membuka babak baru", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u272_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s2_p1_q3_1", "筹备", "chóubèi", "mempersiapkan acara"),
            MatchPairItem("u272_s2_p1_q3_2", "推行", "tuīxíng", "menerapkan kebijakan"),
            MatchPairItem("u272_s2_p1_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s2_p1_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempersiapkan acara",
        sentenceWithBlank = "筹备 (________)",
        targetHanzi = "筹备",
        targetPinyin = "chóubèi",
        correctAnswer = "choubei",
        keyboardKeys = listOf("c", "h", "o", "u", "b", "e", "i", "a", "d", "g", "j", "l"),
        audioToSpeak = "筹备"
    ),
    Exercise(
        id = "u272_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerapkan kebijakan",
        sentenceWithBlank = "推行 (________)",
        targetHanzi = "推行",
        targetPinyin = "tuīxíng",
        correctAnswer = "tuixing",
        keyboardKeys = listOf("t", "u", "i", "x", "n", "g", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "推行"
    ),
    Exercise(
        id = "u272_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 这次 婚礼 他们 提前 半年 开始 筹备",
        targetPinyin = "Wèile zhècì hūnlǐ tāmen tíqián bànnián kāishǐ chóubèi",
        targetTranslation = "Demi pernikahan ini, mereka mulai mempersiapkan sejak setengah tahun lalu.",
        options = listOf(
            "Demi pernikahan ini, mereka mulai mempersiapkan sejak setengah tahun lalu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Demi pernikahan ini, mereka mulai mempersiapkan sejak setengah tahun lalu.",
        audioToSpeak = "为了这次婚礼他们提前半年开始筹备。"
    ),
    Exercise(
        id = "u272_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 推行 垃圾 分类 后 环境 整洁 多了",
        targetPinyin = "Xiǎoqū tuīxíng lājī fēnlèi hòu huánjìng zhěngjié duōle",
        targetTranslation = "Setelah kompleks menerapkan pemilahan sampah, lingkungan jauh lebih bersih.",
        options = listOf(
            "Setelah kompleks menerapkan pemilahan sampah, lingkungan jauh lebih bersih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah kompleks menerapkan pemilahan sampah, lingkungan jauh lebih bersih.",
        audioToSpeak = "小区推行垃圾分类后环境整洁多了。"
    ),
    Exercise(
        id = "u272_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "为了 这次 婚礼 他们 提前 半年 开始 筹备",
        targetPinyin = "Wèile zhècì hūnlǐ tāmen tíqián bànnián kāishǐ chóubèi",
        targetTranslation = "Demi pernikahan ini, mereka mulai mempersiapkan sejak setengah tahun lalu.",
        sentenceWithBlank = "Arti dari 「筹备」 adalah ________.",
        options = listOf("membuka babak baru", "mempersiapkan acara", "merintis", "memulai"),
        correctAnswer = "mempersiapkan acara",
        audioToSpeak = "为了这次婚礼他们提前半年开始筹备。"
    ),
    Exercise(
        id = "u272_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi pernikahan ini, mereka mulai mempersiapkan sejak setengah tahun lalu.",
        targetHanzi = "为了 这次 婚礼 他们 提前 半年 开始 筹备",
        targetPinyin = "Wèile zhècì hūnlǐ tāmen tíqián bànnián kāishǐ chóubèi",
        wordChips = listOf("提前:tíqián", "婚礼:hūnlǐ", "为了:Wèile", "他们:tāmen", "筹备:chóubèi", "这次:zhècì", "半年:bànnián", "开始:kāishǐ"),
        correctAnswer = "为了,这次,婚礼,他们,提前,半年,开始,筹备",
        illustrationRes = 0,
        audioToSpeak = "为了这次婚礼他们提前半年开始筹备。"
    ),
    Exercise(
        id = "u272_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah kompleks menerapkan pemilahan sampah, lingkungan jauh lebih bersih.",
        targetHanzi = "小区 推行 垃圾 分类 后 环境 整洁 多了",
        targetPinyin = "Xiǎoqū tuīxíng lājī fēnlèi hòu huánjìng zhěngjié duōle",
        wordChips = listOf("环境:huánjìng", "推行:tuīxíng", "小区:Xiǎoqū", "垃圾:lājī", "整洁:zhěngjié", "多了:duōle", "后:hòu", "分类:fēnlèi"),
        correctAnswer = "小区,推行,垃圾,分类,后,环境,整洁,多了",
        audioToSpeak = "小区推行垃圾分类后环境整洁多了。"
    )
)

val bab272Stage2Part2Exercises = listOf(
    Exercise(
        id = "u272_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推行",
        targetPinyin = "tuīxíng",
        targetTranslation = "menerapkan kebijakan",
        correctAnswer = "menerapkan kebijakan",
        audioToSpeak = "推行",
        pictureOptions = listOf(
            PictureOption("u272_s2_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u272_s2_p2_p1_1", "menerapkan kebijakan", "", R.drawable.art_law_court, true),
            PictureOption("u272_s2_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u272_s2_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u272_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "履行",
        targetPinyin = "lǚxíng",
        targetTranslation = "menunaikan / memenuhi",
        correctAnswer = "menunaikan / memenuhi",
        audioToSpeak = "履行",
        pictureOptions = listOf(
            PictureOption("u272_s2_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u272_s2_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u272_s2_p2_p2_1", "menunaikan / memenuhi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u272_s2_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u272_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s2_p2_q3_pc1_opt4", "memulai / meluncurkan", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s2_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u272_s2_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u272_s2_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u272_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s2_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u272_s2_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u272_s2_p2_q3_pc2_opt2", "membuka babak baru", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s2_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u272_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s2_p2_q3_1", "推行", "tuīxíng", "menerapkan kebijakan"),
            MatchPairItem("u272_s2_p2_q3_2", "履行", "lǚxíng", "menunaikan / memenuhi"),
            MatchPairItem("u272_s2_p2_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s2_p2_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerapkan kebijakan",
        sentenceWithBlank = "推行 (________)",
        targetHanzi = "推行",
        targetPinyin = "tuīxíng",
        correctAnswer = "tuixing",
        keyboardKeys = listOf("t", "u", "i", "x", "n", "g", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "推行"
    ),
    Exercise(
        id = "u272_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunaikan / memenuhi",
        sentenceWithBlank = "履行 (________)",
        targetHanzi = "履行",
        targetPinyin = "lǚxíng",
        correctAnswer = "lvxing",
        keyboardKeys = listOf("l", "v", "x", "i", "n", "g", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "履行"
    ),
    Exercise(
        id = "u272_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "双方 认真 履行 合同 条款 合作 非常 愉快",
        targetPinyin = "Shuāngfāng rènzhēn lǚxíng hétong tiáokuǎn hézuò fēicháng yúkuài",
        targetTranslation = "Kedua pihak memenuhi isi kontrak dengan baik sehingga kerja sama lancar.",
        options = listOf(
            "Kedua pihak memenuhi isi kontrak dengan baik sehingga kerja sama lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kedua pihak memenuhi isi kontrak dengan baik sehingga kerja sama lancar.",
        audioToSpeak = "双方认真履行合同条款合作非常愉快。"
    ),
    Exercise(
        id = "u272_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "校庆 活动 正在 紧张 有序 地 筹备 中",
        targetPinyin = "Xiàoqìng huódòng zhèngzài jǐnzhāng yǒuxù de chóubèi zhōng",
        targetTranslation = "Acara ulang tahun sekolah sedang dipersiapkan dengan rapi.",
        options = listOf(
            "Acara ulang tahun sekolah sedang dipersiapkan dengan rapi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Acara ulang tahun sekolah sedang dipersiapkan dengan rapi.",
        audioToSpeak = "校庆活动正在紧张有序地筹备中。"
    ),
    Exercise(
        id = "u272_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "双方 认真 履行 合同 条款 合作 非常 愉快",
        targetPinyin = "Shuāngfāng rènzhēn lǚxíng hétong tiáokuǎn hézuò fēicháng yúkuài",
        targetTranslation = "Kedua pihak memenuhi isi kontrak dengan baik sehingga kerja sama lancar.",
        sentenceWithBlank = "Arti dari 「推行」 adalah ________.",
        options = listOf("memulai", "membuka babak baru", "merintis", "menerapkan kebijakan"),
        correctAnswer = "menerapkan kebijakan",
        audioToSpeak = "双方认真履行合同条款合作非常愉快。"
    ),
    Exercise(
        id = "u272_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua pihak memenuhi isi kontrak dengan baik sehingga kerja sama lancar.",
        targetHanzi = "双方 认真 履行 合同 条款 合作 非常 愉快",
        targetPinyin = "Shuāngfāng rènzhēn lǚxíng hétong tiáokuǎn hézuò fēicháng yúkuài",
        wordChips = listOf("认真:rènzhēn", "条款:tiáokuǎn", "愉快:yúkuài", "合同:hétong", "双方:Shuāngfāng", "履行:lǚxíng", "非常:fēicháng", "合作:hézuò"),
        correctAnswer = "双方,认真,履行,合同,条款,合作,非常,愉快",
        illustrationRes = 0,
        audioToSpeak = "双方认真履行合同条款合作非常愉快。"
    ),
    Exercise(
        id = "u272_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Acara ulang tahun sekolah sedang dipersiapkan dengan rapi.",
        targetHanzi = "校庆 活动 正在 紧张 有序 地 筹备 中",
        targetPinyin = "Xiàoqìng huódòng zhèngzài jǐnzhāng yǒuxù de chóubèi zhōng",
        wordChips = listOf("活动:huódòng", "校庆:Xiàoqìng", "有序:yǒuxù", "地:de", "正在:zhèngzài", "紧张:jǐnzhāng", "中:zhōng", "筹备:chóubèi"),
        correctAnswer = "校庆,活动,正在,紧张,有序,地,筹备,中",
        audioToSpeak = "校庆活动正在紧张有序地筹备中。"
    )
)
