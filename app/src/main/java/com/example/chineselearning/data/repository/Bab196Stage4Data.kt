package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab196Stage4Part1Exercises = listOf(
    Exercise(
        id = "u196_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校致力于培育优秀的人才",
        targetPinyin = "Xuéxiào zhìlì yú péiyù yōuxiù de réncái",
        targetTranslation = "Sekolah berkomitmen membina talenta unggul.",
        dialogueSpeakerText = "图书馆二楼设有少儿阅览室",
        dialogueSpeakerPinyin = "Túshūguǎn èrlóu shè yǒu shào’ér yuèlǎnshì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("培育:péiyù", "学校:Xuéxiào", "于:yú", "致力:zhìlì", "优秀:yōuxiù", "人才:réncái", "的:de"),
        correctAnswer = "学校,致力,于,培育,优秀,的,人才",
        audioToSpeak = "学校致力于培育优秀的人才"
    ),
    Exercise(
        id = "u196_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "图书馆二楼设有少儿阅览室",
        targetPinyin = "Túshūguǎn èrlóu shè yǒu shào’ér yuèlǎnshì",
        targetTranslation = "Lantai dua perpustakaan menyediakan ruang baca anak-anak.",
        dialogueSpeakerText = "学校致力于培育优秀的人才",
        dialogueSpeakerPinyin = "Xuéxiào zhìlì yú péiyù yōuxiù de réncái",
        dialogueBlankIsFirst = false,
        wordChips = listOf("少儿:shào’ér", "二楼:èrlóu", "设:shè", "阅览室:yuèlǎnshì", "有:yǒu", "图书馆:Túshūguǎn"),
        correctAnswer = "图书馆,二楼,设,有,少儿,阅览室",
        audioToSpeak = "图书馆二楼设有少儿阅览室"
    ),
    Exercise(
        id = "u196_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校致力于培育优秀的人才",
        targetPinyin = "Xuéxiào zhìlì yú péiyù yōuxiù de réncái",
        targetTranslation = "Sekolah berkomitmen membina talenta unggul.",
        sentenceWithBlank = "____ 致力 于 培育 优秀 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "人才:réncái", "培育:péiyù", "于:yú"),
        correctAnswer = "学校,人才",
        audioToSpeak = "学校致力于培育优秀的人才"
    ),
    Exercise(
        id = "u196_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "图书馆二楼设有少儿阅览室",
        targetPinyin = "Túshūguǎn èrlóu shè yǒu shào’ér yuèlǎnshì",
        targetTranslation = "Lantai dua perpustakaan menyediakan ruang baca anak-anak.",
        sentenceWithBlank = "____ 二楼 设 有 少儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("图书馆:Túshūguǎn", "阅览室:yuèlǎnshì", "少儿:shào’ér", "二楼:èrlóu"),
        correctAnswer = "图书馆,阅览室",
        audioToSpeak = "图书馆二楼设有少儿阅览室"
    ),
    Exercise(
        id = "u196_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "培育",
        targetPinyin = "péiyù",
        targetTranslation = "membina / menumbuhkan",
        correctAnswer = "membina / menumbuhkan",
        audioToSpeak = "培育",
        pictureOptions = listOf(
            PictureOption("u196_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u196_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u196_s4_p1_opt1_1", "membina / menumbuhkan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u196_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u196_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少儿",
        targetPinyin = "shào’ér",
        targetTranslation = "anak-anak dan remaja",
        correctAnswer = "anak-anak dan remaja",
        audioToSpeak = "少儿",
        pictureOptions = listOf(
            PictureOption("u196_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u196_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u196_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u196_s4_p1_opt2_1", "anak-anak dan remaja", "", R.drawable.art_person_murid, true)
        )
    ),

    Exercise(
        id = "u196_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "侄子",
        targetPinyin = "zhízi",
        targetTranslation = "keponakan laki-laki",
        correctAnswer = "keponakan laki-laki",
        audioToSpeak = "侄子",
        pictureOptions = listOf(
            PictureOption("u196_s4_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u196_s4_p1_q3_pc1_opt1", "keponakan laki-laki", "", R.drawable.art_person_murid, true),
            PictureOption("u196_s4_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u196_s4_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u196_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s4_p1_m3_1", "培育", "péiyù", "membina / menumbuhkan"),
            MatchPairItem("u196_s4_p1_m3_2", "少儿", "shào’ér", "anak-anak dan remaja"),
            MatchPairItem("u196_s4_p1_m3_3", "侄子", "zhízi", "keponakan laki-laki")
        )
    ),

    Exercise(
        id = "u196_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membina / menumbuhkan",
        sentenceWithBlank = "培育 (________)",
        targetHanzi = "培育",
        targetPinyin = "péiyù",
        correctAnswer = "peiyu",
        keyboardKeys = listOf("p", "e", "i", "y", "u", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "培育"
    ),

    Exercise(
        id = "u196_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak-anak dan remaja",
        sentenceWithBlank = "少儿 (________)",
        targetHanzi = "少儿",
        targetPinyin = "shào’ér",
        correctAnswer = "shaoer",
        keyboardKeys = listOf("s", "h", "a", "o", "e", "r", "i", "u", "n", "g", "t", "l"),
        audioToSpeak = "少儿"
    ),

    Exercise(
        id = "u196_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 致力 于 培育 优秀 的 人才",
        targetPinyin = "Xuéxiào zhìlì yú péiyù yōuxiù de réncái",
        targetTranslation = "Sekolah berkomitmen membina talenta unggul.",
        correctAnswer = "Sekolah berkomitmen membina talenta unggul.",
        audioToSpeak = "学校致力于培育优秀的人才",
        options = listOf(
            "Sekolah berkomitmen membina talenta unggul.",
            "Bumi adalah rumah bersama umat manusia.",
            "Kakek dan nenek menjalani seumur hidup dengan penuh kasih.",
            "Kita harus bersama menjaga kampung halaman yang indah."
        )
    ),

    Exercise(
        id = "u196_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "图书馆 二楼 设 有 少儿 阅览室",
        targetPinyin = "Túshūguǎn èrlóu shè yǒu shào’ér yuèlǎnshì",
        targetTranslation = "Lantai dua perpustakaan menyediakan ruang baca anak-anak.",
        correctAnswer = "Lantai dua perpustakaan menyediakan ruang baca anak-anak.",
        illustrationRes = 0,
        audioToSpeak = "图书馆二楼设有少儿阅览室",
        options = listOf(
            "Lantai dua perpustakaan menyediakan ruang baca anak-anak.",
            "Sabtu saya mau mengajak keponakan ke toko buku anak.",
            "Menunduk melihat ponsel terlalu lama membuat leher pegal.",
            "Kemarin terlalu banyak bernyanyi hari ini suara serak."
        )
    ),

    Exercise(
        id = "u196_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah berkomitmen membina talenta unggul.",
        targetHanzi = "学校 致力 于 培育 优秀 的 人才",
        targetPinyin = "Xuéxiào zhìlì yú péiyù yōuxiù de réncái",
        wordChips = listOf("培育:péiyù", "学校:Xuéxiào", "于:yú", "致力:zhìlì", "优秀:yōuxiù", "人才:réncái", "的:de"),
        correctAnswer = "学校,致力,于,培育,优秀,的,人才",
        illustrationRes = 0,
        audioToSpeak = "学校致力于培育优秀的人才"
    ),

    Exercise(
        id = "u196_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lantai dua perpustakaan menyediakan ruang baca anak-anak.",
        targetHanzi = "图书馆 二楼 设 有 少儿 阅览室",
        targetPinyin = "Túshūguǎn èrlóu shè yǒu shào’ér yuèlǎnshì",
        wordChips = listOf("少儿:shào’ér", "二楼:èrlóu", "设:shè", "阅览室:yuèlǎnshì", "有:yǒu", "图书馆:Túshūguǎn"),
        correctAnswer = "图书馆,二楼,设,有,少儿,阅览室",
        audioToSpeak = "图书馆二楼设有少儿阅览室"
    )
)

val bab196Stage4Part2Exercises = listOf(
    Exercise(
        id = "u196_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少儿",
        targetPinyin = "shào’ér",
        targetTranslation = "anak-anak dan remaja",
        correctAnswer = "anak-anak dan remaja",
        audioToSpeak = "少儿",
        pictureOptions = listOf(
            PictureOption("u196_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u196_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u196_s4_p2_opt1_1", "anak-anak dan remaja", "", R.drawable.art_person_murid, true),
            PictureOption("u196_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u196_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "侄子",
        targetPinyin = "zhízi",
        targetTranslation = "keponakan laki-laki",
        correctAnswer = "keponakan laki-laki",
        audioToSpeak = "侄子",
        pictureOptions = listOf(
            PictureOption("u196_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u196_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u196_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u196_s4_p2_opt2_1", "keponakan laki-laki", "", R.drawable.art_person_murid, true)
        )
    ),

    Exercise(
        id = "u196_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "培育",
        targetPinyin = "péiyù",
        targetTranslation = "membina / menumbuhkan",
        correctAnswer = "membina / menumbuhkan",
        audioToSpeak = "培育",
        pictureOptions = listOf(
            PictureOption("u196_s4_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u196_s4_p2_q3_pc1_opt4", "membina / menumbuhkan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u196_s4_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u196_s4_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u196_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u196_s4_p2_m3_1", "培育", "péiyù", "membina / menumbuhkan"),
            MatchPairItem("u196_s4_p2_m3_2", "少儿", "shào’ér", "anak-anak dan remaja"),
            MatchPairItem("u196_s4_p2_m3_3", "侄子", "zhízi", "keponakan laki-laki")
        )
    ),

    Exercise(
        id = "u196_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak-anak dan remaja",
        sentenceWithBlank = "少儿 (________)",
        targetHanzi = "少儿",
        targetPinyin = "shào’ér",
        correctAnswer = "shaoer",
        keyboardKeys = listOf("s", "h", "a", "o", "e", "r", "i", "u", "n", "g", "t", "l"),
        audioToSpeak = "少儿"
    ),

    Exercise(
        id = "u196_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keponakan laki-laki",
        sentenceWithBlank = "侄子 (________)",
        targetHanzi = "侄子",
        targetPinyin = "zhízi",
        correctAnswer = "zhizi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "侄子"
    ),

    Exercise(
        id = "u196_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 小 侄子 今年 上 小学 一年级",
        targetPinyin = "Wǒ de xiǎo zhízi jīnnián shàng xiǎoxué yìniánjí",
        targetTranslation = "Keponakan laki-laki saya tahun ini masuk kelas satu SD.",
        correctAnswer = "Keponakan laki-laki saya tahun ini masuk kelas satu SD.",
        audioToSpeak = "我的小侄子今年上小学一年级",
        options = listOf(
            "Keponakan laki-laki saya tahun ini masuk kelas satu SD.",
            "Kakek dan nenek menjalani seumur hidup dengan penuh kasih.",
            "Kita harus bersama menjaga kampung halaman yang indah.",
            "Sekolah berkomitmen membina talenta unggul."
        )
    ),

    Exercise(
        id = "u196_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周六 我 要 带 侄子 去 少儿 书店",
        targetPinyin = "Zhōuliù wǒ yào dài zhízi qù shào’ér shūdiàn",
        targetTranslation = "Sabtu saya mau mengajak keponakan ke toko buku anak.",
        correctAnswer = "Sabtu saya mau mengajak keponakan ke toko buku anak.",
        illustrationRes = 0,
        audioToSpeak = "周六我要带侄子去少儿书店",
        options = listOf(
            "Sabtu saya mau mengajak keponakan ke toko buku anak.",
            "Menunduk melihat ponsel terlalu lama membuat leher pegal.",
            "Kemarin terlalu banyak bernyanyi hari ini suara serak.",
            "Ayah setiap pagi selalu mencukur jenggot."
        )
    ),

    Exercise(
        id = "u196_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keponakan laki-laki saya tahun ini masuk kelas satu SD.",
        targetHanzi = "我 的 小 侄子 今年 上 小学 一年级",
        targetPinyin = "Wǒ de xiǎo zhízi jīnnián shàng xiǎoxué yìniánjí",
        wordChips = listOf("上:shàng", "的:de", "我:Wǒ", "今年:jīnnián", "小学:xiǎoxué", "小:xiǎo", "一年级:yìniánjí", "侄子:zhízi"),
        correctAnswer = "我,的,小,侄子,今年,上,小学,一年级",
        illustrationRes = 0,
        audioToSpeak = "我的小侄子今年上小学一年级"
    ),

    Exercise(
        id = "u196_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sabtu saya mau mengajak keponakan ke toko buku anak.",
        targetHanzi = "周六 我 要 带 侄子 去 少儿 书店",
        targetPinyin = "Zhōuliù wǒ yào dài zhízi qù shào’ér shūdiàn",
        wordChips = listOf("去:qù", "书店:shūdiàn", "我:wǒ", "要:yào", "带:dài", "少儿:shào’ér", "周六:Zhōuliù", "侄子:zhízi"),
        correctAnswer = "周六,我,要,带,侄子,去,少儿,书店",
        audioToSpeak = "周六我要带侄子去少儿书店"
    )
)
