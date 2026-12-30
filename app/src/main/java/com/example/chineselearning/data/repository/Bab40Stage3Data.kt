package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 40 - Stage 3: Teks Bacaan, Semester & Kertas
 * Kosakata: 课文 (kèwén), 学期 (xuéqī), 纸 (zhǐ)
 */

val bab40Stage3Part1Exercises = listOf(
    Exercise(
        id = "u40_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这篇课文很有趣",
        targetPinyin = "Zhè piān kèwén hěn yǒuqù",
        targetTranslation = "Teks bacaan ini sangat menarik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("篇:piān", "有趣:yǒuqù", "很:hěn", "课文:kèwén", "这:Zhè"),
        correctAnswer = "这,篇,课文,很,有趣",
        audioToSpeak = "这篇课文很有趣。"
    ),
    Exercise(
        id = "u40_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新学期马上开始了",
        targetPinyin = "Xīn xuéqī mǎshàng kāishǐ le",
        targetTranslation = "Semester baru segera dimulai.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("开始:kāishǐ", "马上:mǎshàng", "学期:xuéqī", "新:Xīn", "了:le"),
        correctAnswer = "新,学期,马上,开始,了",
        audioToSpeak = "新学期马上开始了。"
    ),
    Exercise(
        id = "u40_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这篇课文很有趣",
        targetPinyin = "Zhè piān kèwén hěn yǒuqù",
        targetTranslation = "Teks bacaan ini sangat menarik.",
        sentenceWithBlank = "____ 篇 课文 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "有趣:yǒuqù", "篇:piān", "很:hěn"),
        correctAnswer = "这,有趣",
        audioToSpeak = "这篇课文很有趣。"
    ),
    Exercise(
        id = "u40_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新学期马上开始了",
        targetPinyin = "Xīn xuéqī mǎshàng kāishǐ le",
        targetTranslation = "Semester baru segera dimulai.",
        sentenceWithBlank = "____ 学期 马上 开始 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新:Xīn", "了:le", "开始:kāishǐ", "马上:mǎshàng"),
        correctAnswer = "新,了",
        audioToSpeak = "新学期马上开始了。"
    ),
    Exercise(
        id = "u40_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课文",
        targetPinyin = "kèwén",
        targetTranslation = "teks bacaan",
        correctAnswer = "teks bacaan",
        audioToSpeak = "课文",
        pictureOptions = listOf(
            PictureOption("u40_s3_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u40_s3_p1_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u40_s3_p1_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u40_s3_p1_p1_1", "teks bacaan", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u40_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学期",
        targetPinyin = "xuéqī",
        targetTranslation = "semester",
        correctAnswer = "semester",
        audioToSpeak = "学期",
        pictureOptions = listOf(
            PictureOption("u40_s3_p1_p2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u40_s3_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u40_s3_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u40_s3_p1_p2_1", "semester", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u40_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s3_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u40_s3_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u40_s3_p1_q3_pc1_opt2", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s3_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u40_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s3_p1_q3_pc2_opt2", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s3_p1_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u40_s3_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u40_s3_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u40_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s3_p1_q3_1", "课文", "kèwén", "teks bacaan"),
            MatchPairItem("u40_s3_p1_q3_2", "学期", "xuéqī", "semester"),
            MatchPairItem("u40_s3_p1_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s3_p1_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teks bacaan",
        sentenceWithBlank = "课文 (________)",
        targetHanzi = "课文",
        targetPinyin = "kèwén",
        correctAnswer = "kewen",
        keyboardKeys = listOf("k", "e", "w", "n", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "课文"
    ),
    Exercise(
        id = "u40_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semester",
        sentenceWithBlank = "学期 (________)",
        targetHanzi = "学期",
        targetPinyin = "xuéqī",
        correctAnswer = "xueqi",
        keyboardKeys = listOf("x", "u", "e", "q", "i", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "学期"
    ),
    Exercise(
        id = "u40_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 篇 课文 很 有趣",
        targetPinyin = "Zhè piān kèwén hěn yǒuqù",
        targetTranslation = "Teks bacaan ini sangat menarik.",
        options = listOf(
            "Teks bacaan ini sangat menarik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teks bacaan ini sangat menarik.",
        audioToSpeak = "这篇课文很有趣。"
    ),
    Exercise(
        id = "u40_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 学期 马上 开始 了",
        targetPinyin = "Xīn xuéqī mǎshàng kāishǐ le",
        targetTranslation = "Semester baru segera dimulai.",
        options = listOf(
            "Semester baru segera dimulai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semester baru segera dimulai.",
        audioToSpeak = "新学期马上开始了。"
    ),
    Exercise(
        id = "u40_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 篇 课文 很 有趣",
        targetPinyin = "Zhè piān kèwén hěn yǒuqù",
        targetTranslation = "Teks bacaan ini sangat menarik.",
        sentenceWithBlank = "________ ini sangat menarik.",
        options = listOf("tingkat kelas", "teks bacaan", "SMP", "rombongan belajar"),
        correctAnswer = "teks bacaan",
        audioToSpeak = "这篇课文很有趣。"
    ),
    Exercise(
        id = "u40_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teks bacaan ini sangat menarik.",
        targetHanzi = "这 篇 课文 很 有趣",
        targetPinyin = "Zhè piān kèwén hěn yǒuqù",
        wordChips = listOf("篇:piān", "有趣:yǒuqù", "很:hěn", "课文:kèwén", "这:Zhè"),
        correctAnswer = "这,篇,课文,很,有趣",
        illustrationRes = 0,
        audioToSpeak = "这篇课文很有趣。"
    ),
    Exercise(
        id = "u40_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semester baru segera dimulai.",
        targetHanzi = "新 学期 马上 开始 了",
        targetPinyin = "Xīn xuéqī mǎshàng kāishǐ le",
        wordChips = listOf("开始:kāishǐ", "马上:mǎshàng", "学期:xuéqī", "新:Xīn", "了:le"),
        correctAnswer = "新,学期,马上,开始,了",
        audioToSpeak = "新学期马上开始了。"
    )
)

val bab40Stage3Part2Exercises = listOf(
    Exercise(
        id = "u40_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学期",
        targetPinyin = "xuéqī",
        targetTranslation = "semester",
        correctAnswer = "semester",
        audioToSpeak = "学期",
        pictureOptions = listOf(
            PictureOption("u40_s3_p2_p1_1", "semester", "", R.drawable.art_edu_study, true),
            PictureOption("u40_s3_p2_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u40_s3_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u40_s3_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u40_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纸",
        targetPinyin = "zhǐ",
        targetTranslation = "kertas",
        correctAnswer = "kertas",
        audioToSpeak = "纸",
        pictureOptions = listOf(
            PictureOption("u40_s3_p2_p2_1", "kertas", "", R.drawable.art_tour_travel, true),
            PictureOption("u40_s3_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u40_s3_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u40_s3_p2_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u40_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s3_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u40_s3_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u40_s3_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u40_s3_p2_q3_pc1_opt3", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u40_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s3_p2_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u40_s3_p2_q3_pc2_opt3", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s3_p2_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u40_s3_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u40_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s3_p2_q3_1", "学期", "xuéqī", "semester"),
            MatchPairItem("u40_s3_p2_q3_2", "纸", "zhǐ", "kertas"),
            MatchPairItem("u40_s3_p2_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s3_p2_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semester",
        sentenceWithBlank = "学期 (________)",
        targetHanzi = "学期",
        targetPinyin = "xuéqī",
        correctAnswer = "xueqi",
        keyboardKeys = listOf("x", "u", "e", "q", "i", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "学期"
    ),
    Exercise(
        id = "u40_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kertas",
        sentenceWithBlank = "纸 (________)",
        targetHanzi = "纸",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "纸"
    ),
    Exercise(
        id = "u40_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请先预习 明天 要讲的 课文并 划出 生词",
        targetPinyin = "Qǐngxiānyùxí míngtiān yàojiǎngde kèwénbìng huàchū shēngcí",
        targetTranslation = "Harap pelajari dulu teks bacaan besok dan tandai kosakata baru.",
        options = listOf(
            "Harap pelajari dulu teks bacaan besok dan tandai kosakata baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harap pelajari dulu teks bacaan besok dan tandai kosakata baru.",
        audioToSpeak = "请先预习明天要讲的课文并划出生词。"
    ),
    Exercise(
        id = "u40_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "打印 资料时 尽量双面 用纸节约 森林 资源",
        targetPinyin = "Dǎyìn zīliàoshí jǐnliàngshuāngmiàn yòngzhǐjiéyuē sēnlín zīyuán",
        targetTranslation = "Saat mencetak dokumen usahakan pakai kertas bolak-balik demi hemat sumber daya.",
        options = listOf(
            "Saat mencetak dokumen usahakan pakai kertas bolak-balik demi hemat sumber daya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat mencetak dokumen usahakan pakai kertas bolak-balik demi hemat sumber daya.",
        audioToSpeak = "打印资料时尽量双面用纸节约森林资源。"
    ),
    Exercise(
        id = "u40_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请先预习 明天 要讲的 课文并 划出 生词",
        targetPinyin = "Qǐngxiānyùxí míngtiān yàojiǎngde kèwénbìng huàchū shēngcí",
        targetTranslation = "Harap pelajari dulu teks bacaan besok dan tandai kosakata baru.",
        sentenceWithBlank = "Arti dari 「学期」 adalah ________.",
        options = listOf("tingkat kelas", "rombongan belajar", "SMP", "semester"),
        correctAnswer = "semester",
        audioToSpeak = "请先预习明天要讲的课文并划出生词。"
    ),
    Exercise(
        id = "u40_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap pelajari dulu teks bacaan besok dan tandai kosakata baru.",
        targetHanzi = "请先预习 明天 要讲的 课文并 划出 生词",
        targetPinyin = "Qǐngxiānyùxí míngtiān yàojiǎngde kèwénbìng huàchū shēngcí",
        wordChips = listOf("划出:huàchū", "要讲的:yàojiǎngde", "明天:míngtiān", "生词:shēngcí", "请先预习:Qǐngxiānyùxí", "课文并:kèwénbìng"),
        correctAnswer = "请先预习,明天,要讲的,课文并,划出,生词",
        illustrationRes = 0,
        audioToSpeak = "请先预习明天要讲的课文并划出生词。"
    ),
    Exercise(
        id = "u40_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat mencetak dokumen usahakan pakai kertas bolak-balik demi hemat sumber daya.",
        targetHanzi = "打印 资料时 尽量双面 用纸节约 森林 资源",
        targetPinyin = "Dǎyìn zīliàoshí jǐnliàngshuāngmiàn yòngzhǐjiéyuē sēnlín zīyuán",
        wordChips = listOf("资料时:zīliàoshí", "用纸节约:yòngzhǐjiéyuē", "打印:Dǎyìn", "资源:zīyuán", "尽量双面:jǐnliàngshuāngmiàn", "森林:sēnlín"),
        correctAnswer = "打印,资料时,尽量双面,用纸节约,森林,资源",
        audioToSpeak = "打印资料时尽量双面用纸节约森林资源。"
    )
)
