package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab196Stage3Part1Exercises = listOf(
    Exercise(
        id = "u196_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "医院门口有许多等待的病人家属",
        targetPinyin = "Yīyuàn ménkǒu yǒu xǔduō děngdài de bìngrén jiāshǔ",
        targetTranslation = "Di depan rumah sakit ada banyak keluarga pasien yang menunggu.",
        dialogueSpeakerText = "地球是人类共同的家园",
        dialogueSpeakerPinyin = "Dìqiú shì rénlèi gòngtóng de jiāyuán",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "许多:xǔduō", "有:yǒu", "医院:Yīyuàn", "门口:ménkǒu", "家属:jiāshǔ", "病人:bìngrén", "等待:děngdài"),
        correctAnswer = "医院,门口,有,许多,等待,的,病人,家属",
        audioToSpeak = "医院门口有许多等待的病人家属"
    ),
    Exercise(
        id = "u196_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "地球是人类共同的家园",
        targetPinyin = "Dìqiú shì rénlèi gòngtóng de jiāyuán",
        targetTranslation = "Bumi adalah rumah bersama umat manusia.",
        dialogueSpeakerText = "医院门口有许多等待的病人家属",
        dialogueSpeakerPinyin = "Yīyuàn ménkǒu yǒu xǔduō děngdài de bìngrén jiāshǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("家园:jiāyuán", "的:de", "共同:gòngtóng", "是:shì", "地球:Dìqiú", "人类:rénlèi"),
        correctAnswer = "地球,是,人类,共同,的,家园",
        audioToSpeak = "地球是人类共同的家园"
    ),
    Exercise(
        id = "u196_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "医院门口有许多等待的病人家属",
        targetPinyin = "Yīyuàn ménkǒu yǒu xǔduō děngdài de bìngrén jiāshǔ",
        targetTranslation = "Di depan rumah sakit ada banyak keluarga pasien yang menunggu.",
        sentenceWithBlank = "____ 门口 有 许多 等待 的 病人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("医院:Yīyuàn", "家属:jiāshǔ", "的:de", "许多:xǔduō"),
        correctAnswer = "医院,家属",
        audioToSpeak = "医院门口有许多等待的病人家属"
    ),
    Exercise(
        id = "u196_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "地球是人类共同的家园",
        targetPinyin = "Dìqiú shì rénlèi gòngtóng de jiāyuán",
        targetTranslation = "Bumi adalah rumah bersama umat manusia.",
        sentenceWithBlank = "____ 是 人类 共同 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("地球:Dìqiú", "家园:jiāyuán", "的:de", "共同:gòngtóng"),
        correctAnswer = "地球,家园",
        audioToSpeak = "地球是人类共同的家园"
    ),
    Exercise(
        id = "u196_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家属",
        targetPinyin = "jiāshǔ",
        targetTranslation = "anggota keluarga",
        correctAnswer = "anggota keluarga",
        audioToSpeak = "家属",
        pictureOptions = listOf(
            PictureOption("u196_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u196_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u196_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u196_s3_p1_opt1_1", "anggota keluarga", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u196_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家园",
        targetPinyin = "jiāyuán",
        targetTranslation = "kampung halaman",
        correctAnswer = "kampung halaman",
        audioToSpeak = "家园",
        pictureOptions = listOf(
            PictureOption("u196_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u196_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u196_s3_p1_opt2_1", "kampung halaman", "", R.drawable.art_fam_home, true),
            PictureOption("u196_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u196_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一辈子",
        targetPinyin = "yíbèizi",
        targetTranslation = "seumur hidup",
        correctAnswer = "seumur hidup",
        audioToSpeak = "一辈子",
        pictureOptions = listOf(
            PictureOption("u196_s3_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u196_s3_p1_q3_pc1_opt1", "seumur hidup", "", R.drawable.art_calendar_clock, true),
            PictureOption("u196_s3_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u196_s3_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u196_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s3_p1_m3_1", "家属", "jiāshǔ", "anggota keluarga"),
            MatchPairItem("u196_s3_p1_m3_2", "家园", "jiāyuán", "kampung halaman"),
            MatchPairItem("u196_s3_p1_m3_3", "一辈子", "yíbèizi", "seumur hidup")
        )
    ),

    Exercise(
        id = "u196_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anggota keluarga",
        sentenceWithBlank = "家属 (________)",
        targetHanzi = "家属",
        targetPinyin = "jiāshǔ",
        correctAnswer = "jiashu",
        keyboardKeys = listOf("j", "i", "a", "s", "h", "u", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "家属"
    ),

    Exercise(
        id = "u196_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kampung halaman",
        sentenceWithBlank = "家园 (________)",
        targetHanzi = "家园",
        targetPinyin = "jiāyuán",
        correctAnswer = "jiayuan",
        keyboardKeys = listOf("j", "i", "a", "y", "u", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "家园"
    ),

    Exercise(
        id = "u196_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医院 门口 有 许多 等待 的 病人 家属",
        targetPinyin = "Yīyuàn ménkǒu yǒu xǔduō děngdài de bìngrén jiāshǔ",
        targetTranslation = "Di depan rumah sakit ada banyak keluarga pasien yang menunggu.",
        correctAnswer = "Di depan rumah sakit ada banyak keluarga pasien yang menunggu.",
        audioToSpeak = "医院门口有许多等待的病人家属",
        options = listOf(
            "Di depan rumah sakit ada banyak keluarga pasien yang menunggu.",
            "Menghormati tetua adalah tradisi keluarga kami.",
            "Bumi adalah rumah bersama umat manusia.",
            "Kakek dan nenek menjalani seumur hidup dengan penuh kasih."
        )
    ),

    Exercise(
        id = "u196_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "地球 是 人类 共同 的 家园",
        targetPinyin = "Dìqiú shì rénlèi gòngtóng de jiāyuán",
        targetTranslation = "Bumi adalah rumah bersama umat manusia.",
        correctAnswer = "Bumi adalah rumah bersama umat manusia.",
        illustrationRes = 0,
        audioToSpeak = "地球是人类共同的家园",
        options = listOf(
            "Bumi adalah rumah bersama umat manusia.",
            "Sekolah berkomitmen membina talenta unggul.",
            "Lantai dua perpustakaan menyediakan ruang baca anak-anak.",
            "Keponakan laki-laki saya tahun ini masuk kelas satu SD."
        )
    ),

    Exercise(
        id = "u196_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan rumah sakit ada banyak keluarga pasien yang menunggu.",
        targetHanzi = "医院 门口 有 许多 等待 的 病人 家属",
        targetPinyin = "Yīyuàn ménkǒu yǒu xǔduō děngdài de bìngrén jiāshǔ",
        wordChips = listOf("的:de", "许多:xǔduō", "有:yǒu", "医院:Yīyuàn", "门口:ménkǒu", "家属:jiāshǔ", "病人:bìngrén", "等待:děngdài"),
        correctAnswer = "医院,门口,有,许多,等待,的,病人,家属",
        illustrationRes = 0,
        audioToSpeak = "医院门口有许多等待的病人家属"
    ),

    Exercise(
        id = "u196_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bumi adalah rumah bersama umat manusia.",
        targetHanzi = "地球 是 人类 共同 的 家园",
        targetPinyin = "Dìqiú shì rénlèi gòngtóng de jiāyuán",
        wordChips = listOf("家园:jiāyuán", "的:de", "共同:gòngtóng", "是:shì", "地球:Dìqiú", "人类:rénlèi"),
        correctAnswer = "地球,是,人类,共同,的,家园",
        audioToSpeak = "地球是人类共同的家园"
    )
)

val bab196Stage3Part2Exercises = listOf(
    Exercise(
        id = "u196_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家园",
        targetPinyin = "jiāyuán",
        targetTranslation = "kampung halaman",
        correctAnswer = "kampung halaman",
        audioToSpeak = "家园",
        pictureOptions = listOf(
            PictureOption("u196_s3_p2_opt1_1", "kampung halaman", "", R.drawable.art_fam_home, true),
            PictureOption("u196_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u196_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u196_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u196_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一辈子",
        targetPinyin = "yíbèizi",
        targetTranslation = "seumur hidup",
        correctAnswer = "seumur hidup",
        audioToSpeak = "一辈子",
        pictureOptions = listOf(
            PictureOption("u196_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u196_s3_p2_opt2_1", "seumur hidup", "", R.drawable.art_calendar_clock, true),
            PictureOption("u196_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u196_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u196_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家属",
        targetPinyin = "jiāshǔ",
        targetTranslation = "anggota keluarga",
        correctAnswer = "anggota keluarga",
        audioToSpeak = "家属",
        pictureOptions = listOf(
            PictureOption("u196_s3_p2_q3_pc1_opt4", "anggota keluarga", "", R.drawable.art_fam_home, true),
            PictureOption("u196_s3_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u196_s3_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u196_s3_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u196_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s3_p2_m3_1", "家属", "jiāshǔ", "anggota keluarga"),
            MatchPairItem("u196_s3_p2_m3_2", "家园", "jiāyuán", "kampung halaman"),
            MatchPairItem("u196_s3_p2_m3_3", "一辈子", "yíbèizi", "seumur hidup")
        )
    ),

    Exercise(
        id = "u196_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kampung halaman",
        sentenceWithBlank = "家园 (________)",
        targetHanzi = "家园",
        targetPinyin = "jiāyuán",
        correctAnswer = "jiayuan",
        keyboardKeys = listOf("j", "i", "a", "y", "u", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "家园"
    ),

    Exercise(
        id = "u196_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seumur hidup",
        sentenceWithBlank = "一辈子 (________)",
        targetHanzi = "一辈子",
        targetPinyin = "yíbèizi",
        correctAnswer = "yibeizi",
        keyboardKeys = listOf("y", "i", "b", "e", "z", "a", "o", "u", "n", "g", "h", "s"),
        audioToSpeak = "一辈子"
    ),

    Exercise(
        id = "u196_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 奶奶 恩爱 地 走过 了 一辈子",
        targetPinyin = "Yéye nǎinai ēn’ài de zǒuguò le yíbèizi",
        targetTranslation = "Kakek dan nenek menjalani seumur hidup dengan penuh kasih.",
        correctAnswer = "Kakek dan nenek menjalani seumur hidup dengan penuh kasih.",
        audioToSpeak = "爷爷奶奶恩爱地走过了一辈子",
        options = listOf(
            "Kakek dan nenek menjalani seumur hidup dengan penuh kasih.",
            "Di depan rumah sakit ada banyak keluarga pasien yang menunggu.",
            "Bumi adalah rumah bersama umat manusia.",
            "Kita harus bersama menjaga kampung halaman yang indah."
        )
    ),

    Exercise(
        id = "u196_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 一起 守护 美丽 的 家园",
        targetPinyin = "Wǒmen yào yìqǐ shǒuhù měilì de jiāyuán",
        targetTranslation = "Kita harus bersama menjaga kampung halaman yang indah.",
        correctAnswer = "Kita harus bersama menjaga kampung halaman yang indah.",
        illustrationRes = 0,
        audioToSpeak = "我们要一起守护美丽的家园",
        options = listOf(
            "Kita harus bersama menjaga kampung halaman yang indah.",
            "Lantai dua perpustakaan menyediakan ruang baca anak-anak.",
            "Keponakan laki-laki saya tahun ini masuk kelas satu SD.",
            "Sabtu saya mau mengajak keponakan ke toko buku anak."
        )
    ),

    Exercise(
        id = "u196_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek dan nenek menjalani seumur hidup dengan penuh kasih.",
        targetHanzi = "爷爷 奶奶 恩爱 地 走过 了 一辈子",
        targetPinyin = "Yéye nǎinai ēn’ài de zǒuguò le yíbèizi",
        wordChips = listOf("走过:zǒuguò", "奶奶:nǎinai", "一辈子:yíbèizi", "了:le", "爷爷:Yéye", "地:de", "恩爱:ēn’ài"),
        correctAnswer = "爷爷,奶奶,恩爱,地,走过,了,一辈子",
        illustrationRes = 0,
        audioToSpeak = "爷爷奶奶恩爱地走过了一辈子"
    ),

    Exercise(
        id = "u196_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus bersama menjaga kampung halaman yang indah.",
        targetHanzi = "我们 要 一起 守护 美丽 的 家园",
        targetPinyin = "Wǒmen yào yìqǐ shǒuhù měilì de jiāyuán",
        wordChips = listOf("家园:jiāyuán", "的:de", "美丽:měilì", "一起:yìqǐ", "要:yào", "守护:shǒuhù", "我们:Wǒmen"),
        correctAnswer = "我们,要,一起,守护,美丽,的,家园",
        audioToSpeak = "我们要一起守护美丽的家园"
    )
)
