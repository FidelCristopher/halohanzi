package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage1Part1Exercises = listOf(
    Exercise(
        id = "u157_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天去公司报到。",
        targetPinyin = "Míngtiān qù gōngsī bàodào.",
        targetTranslation = "Besok pergi melapor ke perusahaan.",
        dialogueSpeakerText = "我写好报告了。",
        dialogueSpeakerPinyin = "Wǒ xiěhǎo bàogào le.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公司:gōngsī", "明天:Míngtiān", "去:qù", "报到。:bàodào."),
        correctAnswer = "明天,去,公司,报到。",
        audioToSpeak = "明天去公司报到。"
    ),
    Exercise(
        id = "u157_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我写好报告了。",
        targetPinyin = "Wǒ xiěhǎo bàogào le.",
        targetTranslation = "Saya sudah selesai menulis laporan.",
        dialogueSpeakerText = "明天去公司报到。",
        dialogueSpeakerPinyin = "Míngtiān qù gōngsī bàodào.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "写好:xiěhǎo", "了。:le.", "报告:bàogào"),
        correctAnswer = "我,写好,报告,了。",
        audioToSpeak = "我写好报告了。"
    ),
    Exercise(
        id = "u157_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天去公司报到。",
        targetPinyin = "Míngtiān qù gōngsī bàodào.",
        targetTranslation = "Besok pergi melapor ke perusahaan.",
        sentenceWithBlank = "____ 去 公司 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "报到。:bàodào.", "公司:gōngsī", "去:qù"),
        correctAnswer = "明天,报到。",
        audioToSpeak = "明天去公司报到。"
    ),
    Exercise(
        id = "u157_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我写好报告了。",
        targetPinyin = "Wǒ xiěhǎo bàogào le.",
        targetTranslation = "Saya sudah selesai menulis laporan.",
        sentenceWithBlank = "____ 写好 报告 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "写好:xiěhǎo", "报告:bàogào"),
        correctAnswer = "我,了。",
        audioToSpeak = "我写好报告了。"
    ),
    Exercise(
        id = "u157_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报到",
        targetPinyin = "bàodào",
        targetTranslation = "Melapor tugas / check-in",
        correctAnswer = "Melapor tugas / check-in",
        audioToSpeak = "报到",
        pictureOptions = listOf(
            PictureOption("u157_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u157_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u157_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u157_s1_p1_opt1_1", "Melapor tugas / check-in", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u157_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报道",
        targetPinyin = "bàodào",
        targetTranslation = "Melaporkan berita / berita",
        correctAnswer = "Melaporkan berita / berita",
        audioToSpeak = "报道",
        pictureOptions = listOf(
            PictureOption("u157_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u157_s1_p1_opt2_1", "Melaporkan berita / berita", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u157_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u157_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u157_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报告",
        targetPinyin = "bàogào",
        targetTranslation = "Laporan / melaporkan",
        correctAnswer = "Laporan / melaporkan",
        audioToSpeak = "报告",
        pictureOptions = listOf(
            PictureOption("u157_s1_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u157_s1_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u157_s1_p1_q3_pc1_opt2", "Laporan / melaporkan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u157_s1_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u157_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s1_p1_m3_1", "报到", "bàodào", "Melapor tugas / check-in"),
            MatchPairItem("u157_s1_p1_m3_2", "报道", "bàodào", "Melaporkan berita / berita"),
            MatchPairItem("u157_s1_p1_m3_3", "报告", "bàogào", "Laporan / melaporkan")
        )
    ),

    Exercise(
        id = "u157_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melapor tugas / check-in",
        sentenceWithBlank = "报到 (________)",
        targetHanzi = "报到",
        targetPinyin = "bàodào",
        correctAnswer = "baodao",
        keyboardKeys = listOf("b", "a", "o", "d", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "报到"
    ),

    Exercise(
        id = "u157_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melaporkan berita / berita",
        sentenceWithBlank = "报道 (________)",
        targetHanzi = "报道",
        targetPinyin = "bàodào",
        correctAnswer = "baodao",
        keyboardKeys = listOf("b", "a", "o", "d", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "报道"
    ),

    Exercise(
        id = "u157_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 去 公司 报到。",
        targetPinyin = "Míngtiān qù gōngsī bàodào.",
        targetTranslation = "Besok pergi melapor ke perusahaan.",
        correctAnswer = "Besok pergi melapor ke perusahaan.",
        audioToSpeak = "明天去公司报到。",
        options = listOf(
            "Besok pergi melapor ke perusahaan.",
            "Semuanya berkumpul pukul delapan pagi.",
            "Ayo kita foto bersama!",
            "Besok pagi ada rapat umum yang penting."
        )
    ),

    Exercise(
        id = "u157_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 写好 报告 了。",
        targetPinyin = "Wǒ xiěhǎo bàogào le.",
        targetTranslation = "Saya sudah selesai menulis laporan.",
        correctAnswer = "Saya sudah selesai menulis laporan.",
        illustrationRes = 0,
        audioToSpeak = "我写好报告了。",
        options = listOf(
            "Saya sudah selesai menulis laporan.",
            "Besok pagi ada rapat umum yang penting.",
            "Setelah rapat selesai semuanya berfoto bersama.",
            "Tim kami sangat unggul."
        )
    ),

    Exercise(
        id = "u157_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pergi melapor ke perusahaan.",
        targetHanzi = "明天 去 公司 报到。",
        targetPinyin = "Míngtiān qù gōngsī bàodào.",
        wordChips = listOf("公司:gōngsī", "明天:Míngtiān", "去:qù", "报到。:bàodào."),
        correctAnswer = "明天,去,公司,报到。",
        illustrationRes = 0,
        audioToSpeak = "明天去公司报到。"
    ),

    Exercise(
        id = "u157_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah selesai menulis laporan.",
        targetHanzi = "我 写好 报告 了。",
        targetPinyin = "Wǒ xiěhǎo bàogào le.",
        wordChips = listOf("我:Wǒ", "写好:xiěhǎo", "了。:le.", "报告:bàogào"),
        correctAnswer = "我,写好,报告,了。",
        audioToSpeak = "我写好报告了。"
    )
)

val bab157Stage1Part2Exercises = listOf(
    Exercise(
        id = "u157_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报道",
        targetPinyin = "bàodào",
        targetTranslation = "Melaporkan berita / berita",
        correctAnswer = "Melaporkan berita / berita",
        audioToSpeak = "报道",
        pictureOptions = listOf(
            PictureOption("u157_s1_p2_opt1_1", "Melaporkan berita / berita", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u157_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u157_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u157_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u157_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报告",
        targetPinyin = "bàogào",
        targetTranslation = "Laporan / melaporkan",
        correctAnswer = "Laporan / melaporkan",
        audioToSpeak = "报告",
        pictureOptions = listOf(
            PictureOption("u157_s1_p2_opt2_1", "Laporan / melaporkan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u157_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u157_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u157_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u157_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报到",
        targetPinyin = "bàodào",
        targetTranslation = "Melapor tugas / check-in",
        correctAnswer = "Melapor tugas / check-in",
        audioToSpeak = "报到",
        pictureOptions = listOf(
            PictureOption("u157_s1_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u157_s1_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u157_s1_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u157_s1_p2_q3_pc1_opt1", "Melapor tugas / check-in", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u157_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s1_p2_m3_1", "报到", "bàodào", "Melapor tugas / check-in"),
            MatchPairItem("u157_s1_p2_m3_2", "报道", "bàodào", "Melaporkan berita / berita"),
            MatchPairItem("u157_s1_p2_m3_3", "报告", "bàogào", "Laporan / melaporkan")
        )
    ),

    Exercise(
        id = "u157_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melaporkan berita / berita",
        sentenceWithBlank = "报道 (________)",
        targetHanzi = "报道",
        targetPinyin = "bàodào",
        correctAnswer = "baodao",
        keyboardKeys = listOf("b", "a", "o", "d", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "报道"
    ),

    Exercise(
        id = "u157_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Laporan / melaporkan",
        sentenceWithBlank = "报告 (________)",
        targetHanzi = "报告",
        targetPinyin = "bàogào",
        correctAnswer = "baogao",
        keyboardKeys = listOf("b", "a", "o", "g", "e", "i", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "报告"
    ),

    Exercise(
        id = "u157_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电视 报道 了 这 件 事。",
        targetPinyin = "Diànshì bàodào le zhè jiàn shì.",
        targetTranslation = "Televisi melaporkan kejadian ini.",
        correctAnswer = "Televisi melaporkan kejadian ini.",
        audioToSpeak = "电视报道了这件事。",
        options = listOf(
            "Televisi melaporkan kejadian ini.",
            "Ayo kita foto bersama!",
            "Besok pagi ada rapat umum yang penting.",
            "Setelah rapat selesai semuanya berfoto bersama."
        )
    ),

    Exercise(
        id = "u157_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 同学 今天 来 学校 报到。",
        targetPinyin = "Xīn tóngxué jīntiān lái xuéxiào bàodào.",
        targetTranslation = "Siswa baru hari ini datang melapor ke sekolah.",
        correctAnswer = "Siswa baru hari ini datang melapor ke sekolah.",
        illustrationRes = 0,
        audioToSpeak = "新同学今天来学校报到。",
        options = listOf(
            "Siswa baru hari ini datang melapor ke sekolah.",
            "Setelah rapat selesai semuanya berfoto bersama.",
            "Tim kami sangat unggul.",
            "Mari kita bekerja sama."
        )
    ),

    Exercise(
        id = "u157_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Televisi melaporkan kejadian ini.",
        targetHanzi = "电视 报道 了 这 件 事。",
        targetPinyin = "Diànshì bàodào le zhè jiàn shì.",
        wordChips = listOf("件:jiàn", "了:le", "报道:bàodào", "这:zhè", "事。:shì.", "电视:Diànshì"),
        correctAnswer = "电视,报道,了,这,件,事。",
        illustrationRes = 0,
        audioToSpeak = "电视报道了这件事。"
    ),

    Exercise(
        id = "u157_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siswa baru hari ini datang melapor ke sekolah.",
        targetHanzi = "新 同学 今天 来 学校 报到。",
        targetPinyin = "Xīn tóngxué jīntiān lái xuéxiào bàodào.",
        wordChips = listOf("同学:tóngxué", "来:lái", "学校:xuéxiào", "今天:jīntiān", "新:Xīn", "报到。:bàodào."),
        correctAnswer = "新,同学,今天,来,学校,报到。",
        audioToSpeak = "新同学今天来学校报到。"
    )
)
