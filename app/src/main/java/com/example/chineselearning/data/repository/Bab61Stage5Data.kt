package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage5Part1Exercises = listOf(
    Exercise(
        id = "u61_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想申请奖学金。",
        targetPinyin = "Wǒ xiǎng shēnqǐng jiǎngxuéjīn.",
        targetTranslation = "Saya ingin mengajukan beasiswa.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("想:xiǎng", "申请:shēnqǐng", "我:Wǒ", "奖学金。:jiǎngxuéjīn."),
        correctAnswer = "我,想,申请,奖学金。",
        audioToSpeak = "我想申请奖学金。"
    ),
    Exercise(
        id = "u61_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥是研究生。",
        targetPinyin = "Gēge shì yánjiūshēng.",
        targetTranslation = "Kakak laki-laki adalah mahasiswa pascasarjana.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("哥哥:Gēge", "研究生。:yánjiūshēng.", "是:shì"),
        correctAnswer = "哥哥,是,研究生。",
        audioToSpeak = "哥哥是研究生。"
    ),
    Exercise(
        id = "u61_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想申请奖学金。",
        targetPinyin = "Wǒ xiǎng shēnqǐng jiǎngxuéjīn.",
        targetTranslation = "Saya ingin mengajukan beasiswa.",
        sentenceWithBlank = "____ 想 申请 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "奖学金。:jiǎngxuéjīn.", "想:xiǎng", "申请:shēnqǐng"),
        correctAnswer = "我,奖学金。",
        audioToSpeak = "我想申请奖学金。"
    ),
    Exercise(
        id = "u61_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥是研究生。",
        targetPinyin = "Gēge shì yánjiūshēng.",
        targetTranslation = "Kakak laki-laki adalah mahasiswa pascasarjana.",
        sentenceWithBlank = "____ 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "研究生。:yánjiūshēng.", "是:shì", "想:xiǎng"),
        correctAnswer = "哥哥,研究生。",
        audioToSpeak = "哥哥是研究生。"
    ),
    Exercise(
        id = "u61_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "申请",
        targetPinyin = "shēnqǐng",
        targetTranslation = "Mengajukan / melamar",
        correctAnswer = "Mengajukan / melamar",
        audioToSpeak = "申请",
        pictureOptions = listOf(
            PictureOption("u61_s5_p1_opt1_1", "Mengajukan / melamar", "", R.drawable.art_rel_wedding, true),
            PictureOption("u61_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u61_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u61_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u61_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖学金",
        targetPinyin = "jiǎngxuéjīn",
        targetTranslation = "Beasiswa",
        correctAnswer = "Beasiswa",
        audioToSpeak = "奖学金",
        pictureOptions = listOf(
            PictureOption("u61_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u61_s5_p1_opt2_1", "Beasiswa", "", R.drawable.art_eval_trophy, true),
            PictureOption("u61_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u61_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u61_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研究生",
        targetPinyin = "yánjiūshēng",
        targetTranslation = "Mahasiswa pascasarjana",
        correctAnswer = "Mahasiswa pascasarjana",
        audioToSpeak = "研究生",
        pictureOptions = listOf(
            PictureOption("u61_s5_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u61_s5_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u61_s5_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u61_s5_p1_q3_pc1_opt1", "Mahasiswa pascasarjana", "", R.drawable.art_person_murid, true)
        )
    ),
    Exercise(
        id = "u61_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s5_p1_m3_1", "申请", "shēnqǐng", "Mengajukan / melamar"),
            MatchPairItem("u61_s5_p1_m3_2", "奖学金", "jiǎngxuéjīn", "Beasiswa"),
            MatchPairItem("u61_s5_p1_m3_3", "研究生", "yánjiūshēng", "Mahasiswa pascasarjana")
        )
    ),

    Exercise(
        id = "u61_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengajukan / melamar",
        sentenceWithBlank = "申请 (________)",
        targetHanzi = "申请",
        targetPinyin = "shēnqǐng",
        correctAnswer = "shenqing",
        keyboardKeys = listOf("s", "h", "e", "n", "q", "i", "g", "a", "o", "u", "t", "l"),
        audioToSpeak = "申请"
    ),

    Exercise(
        id = "u61_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Beasiswa",
        sentenceWithBlank = "奖学金 (________)",
        targetHanzi = "奖学金",
        targetPinyin = "jiǎngxuéjīn",
        correctAnswer = "jiangxuejin",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "x", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "奖学金"
    ),

    Exercise(
        id = "u61_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 想 申请 奖学金。",
        targetPinyin = "Wǒ xiǎng shēnqǐng jiǎngxuéjīn.",
        targetTranslation = "Saya ingin mengajukan beasiswa.",
        correctAnswer = "Saya ingin mengajukan beasiswa.",
        audioToSpeak = "我想申请奖学金。",
        options = listOf(
            "Saya ingin mengajukan beasiswa.",
            "Profesor mengajar dengan sangat baik di kelas.",
            "Pendidikan sangat penting.",
            "Mayoritas orang semuanya setuju."
        )
    ),

    Exercise(
        id = "u61_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哥哥 是 研究生。",
        targetPinyin = "Gēge shì yánjiūshēng.",
        targetTranslation = "Kakak laki-laki adalah mahasiswa pascasarjana.",
        correctAnswer = "Kakak laki-laki adalah mahasiswa pascasarjana.",
        illustrationRes = 0,
        audioToSpeak = "哥哥是研究生。",
        options = listOf(
            "Kakak laki-laki adalah mahasiswa pascasarjana.",
            "Dia belajar giat dan mendapatkan beasiswa.",
            "Tahun depan saya ingin melamar kuliah pascasarjana.",
            "Tahun depan saya lulus kuliah."
        )
    ),

    Exercise(
        id = "u61_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin mengajukan beasiswa.",
        targetHanzi = "我 想 申请 奖学金。",
        targetPinyin = "Wǒ xiǎng shēnqǐng jiǎngxuéjīn.",
        wordChips = listOf("想:xiǎng", "申请:shēnqǐng", "我:Wǒ", "奖学金。:jiǎngxuéjīn."),
        correctAnswer = "我,想,申请,奖学金。",
        illustrationRes = 0,
        audioToSpeak = "我想申请奖学金。"
    ),

    Exercise(
        id = "u61_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-laki adalah mahasiswa pascasarjana.",
        targetHanzi = "哥哥 是 研究生。",
        targetPinyin = "Gēge shì yánjiūshēng.",
        wordChips = listOf("哥哥:Gēge", "研究生。:yánjiūshēng.", "是:shì"),
        correctAnswer = "哥哥,是,研究生。",
        audioToSpeak = "哥哥是研究生。"
    )
)

val bab61Stage5Part2Exercises = listOf(
    Exercise(
        id = "u61_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖学金",
        targetPinyin = "jiǎngxuéjīn",
        targetTranslation = "Beasiswa",
        correctAnswer = "Beasiswa",
        audioToSpeak = "奖学金",
        pictureOptions = listOf(
            PictureOption("u61_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u61_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u61_s5_p2_opt1_1", "Beasiswa", "", R.drawable.art_eval_trophy, true),
            PictureOption("u61_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u61_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研究生",
        targetPinyin = "yánjiūshēng",
        targetTranslation = "Mahasiswa pascasarjana",
        correctAnswer = "Mahasiswa pascasarjana",
        audioToSpeak = "研究生",
        pictureOptions = listOf(
            PictureOption("u61_s5_p2_opt2_1", "Mahasiswa pascasarjana", "", R.drawable.art_person_murid, true),
            PictureOption("u61_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u61_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u61_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u61_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "申请",
        targetPinyin = "shēnqǐng",
        targetTranslation = "Mengajukan / melamar",
        correctAnswer = "Mengajukan / melamar",
        audioToSpeak = "申请",
        pictureOptions = listOf(
            PictureOption("u61_s5_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u61_s5_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u61_s5_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u61_s5_p2_q3_pc1_opt3", "Mengajukan / melamar", "", R.drawable.art_rel_wedding, true)
        )
    ),
    Exercise(
        id = "u61_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s5_p2_m3_1", "申请", "shēnqǐng", "Mengajukan / melamar"),
            MatchPairItem("u61_s5_p2_m3_2", "奖学金", "jiǎngxuéjīn", "Beasiswa"),
            MatchPairItem("u61_s5_p2_m3_3", "研究生", "yánjiūshēng", "Mahasiswa pascasarjana")
        )
    ),

    Exercise(
        id = "u61_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Beasiswa",
        sentenceWithBlank = "奖学金 (________)",
        targetHanzi = "奖学金",
        targetPinyin = "jiǎngxuéjīn",
        correctAnswer = "jiangxuejin",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "x", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "奖学金"
    ),

    Exercise(
        id = "u61_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mahasiswa pascasarjana",
        sentenceWithBlank = "研究生 (________)",
        targetHanzi = "研究生",
        targetPinyin = "yánjiūshēng",
        correctAnswer = "yanjiusheng",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "u", "s", "h", "e", "g", "o", "t"),
        audioToSpeak = "研究生"
    ),

    Exercise(
        id = "u61_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 努力 学习， 得到 了 奖学金。",
        targetPinyin = "Tā nǔlì xuéxí, dédào le jiǎngxuéjīn.",
        targetTranslation = "Dia belajar giat dan mendapatkan beasiswa.",
        correctAnswer = "Dia belajar giat dan mendapatkan beasiswa.",
        audioToSpeak = "她努力学习，得到了奖学金。",
        options = listOf(
            "Dia belajar giat dan mendapatkan beasiswa.",
            "Pendidikan sangat penting.",
            "Mayoritas orang semuanya setuju.",
            "Pengajaran di sekolah ini sangat baik."
        )
    ),

    Exercise(
        id = "u61_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明年 我 想 申请 读 研究生。",
        targetPinyin = "Míngnián wǒ xiǎng shēnqǐng dú yánjiūshēng.",
        targetTranslation = "Tahun depan saya ingin melamar kuliah pascasarjana.",
        correctAnswer = "Tahun depan saya ingin melamar kuliah pascasarjana.",
        illustrationRes = 0,
        audioToSpeak = "明年我想申请读研究生。",
        options = listOf(
            "Tahun depan saya ingin melamar kuliah pascasarjana.",
            "Dia belajar giat dan mendapatkan beasiswa.",
            "Tahun depan saya lulus kuliah.",
            "Kakak perempuan adalah seorang doktor."
        )
    ),

    Exercise(
        id = "u61_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia belajar giat dan mendapatkan beasiswa.",
        targetHanzi = "她 努力 学习， 得到 了 奖学金。",
        targetPinyin = "Tā nǔlì xuéxí, dédào le jiǎngxuéjīn.",
        wordChips = listOf("奖学金。:jiǎngxuéjīn.", "了:le", "努力:nǔlì", "她:Tā", "得到:dédào", "学习，:xuéxí,"),
        correctAnswer = "她,努力,学习，,得到,了,奖学金。",
        illustrationRes = 0,
        audioToSpeak = "她努力学习，得到了奖学金。"
    ),

    Exercise(
        id = "u61_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun depan saya ingin melamar kuliah pascasarjana.",
        targetHanzi = "明年 我 想 申请 读 研究生。",
        targetPinyin = "Míngnián wǒ xiǎng shēnqǐng dú yánjiūshēng.",
        wordChips = listOf("读:dú", "我:wǒ", "研究生。:yánjiūshēng.", "申请:shēnqǐng", "明年:Míngnián", "想:xiǎng"),
        correctAnswer = "明年,我,想,申请,读,研究生。",
        audioToSpeak = "明年我想申请读研究生。"
    )
)
