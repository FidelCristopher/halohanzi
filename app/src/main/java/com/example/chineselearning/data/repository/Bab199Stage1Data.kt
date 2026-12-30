package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab199Stage1Part1Exercises = listOf(
    Exercise(
        id = "u199_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今晚的欢迎宴会气氛非常融洽",
        targetPinyin = "Jīnwǎn de huānyíng yànhuì qìfēn fēicháng róngqià",
        targetTranslation = "Suasana jamuan penyambutan malam ini sangat akrab.",
        dialogueSpeakerText = "主人热情地招待了远道而来的客人",
        dialogueSpeakerPinyin = "Zhǔrén rèqíng de zhāodài le yuǎndào’érlái de kèrén",
        dialogueBlankIsFirst = true,
        wordChips = listOf("宴会:yànhuì", "今晚:Jīnwǎn", "欢迎:huānyíng", "融洽:róngqià", "非常:fēicháng", "的:de", "气氛:qìfēn"),
        correctAnswer = "今晚,的,欢迎,宴会,气氛,非常,融洽",
        audioToSpeak = "今晚的欢迎宴会气氛非常融洽"
    ),
    Exercise(
        id = "u199_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "主人热情地招待了远道而来的客人",
        targetPinyin = "Zhǔrén rèqíng de zhāodài le yuǎndào’érlái de kèrén",
        targetTranslation = "Tuan rumah menjamu tamu dari jauh dengan ramah.",
        dialogueSpeakerText = "今晚的欢迎宴会气氛非常融洽",
        dialogueSpeakerPinyin = "Jīnwǎn de huānyíng yànhuì qìfēn fēicháng róngqià",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "客人:kèrén", "了:le", "招待:zhāodài", "热情:rèqíng", "远道而来:yuǎndào’érlái", "主人:Zhǔrén", "地:de"),
        correctAnswer = "主人,热情,地,招待,了,远道而来,的,客人",
        audioToSpeak = "主人热情地招待了远道而来的客人"
    ),
    Exercise(
        id = "u199_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今晚的欢迎宴会气氛非常融洽",
        targetPinyin = "Jīnwǎn de huānyíng yànhuì qìfēn fēicháng róngqià",
        targetTranslation = "Suasana jamuan penyambutan malam ini sangat akrab.",
        sentenceWithBlank = "____ 的 欢迎 宴会 气氛 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今晚:Jīnwǎn", "融洽:róngqià", "宴会:yànhuì", "欢迎:huānyíng"),
        correctAnswer = "今晚,融洽",
        audioToSpeak = "今晚的欢迎宴会气氛非常融洽"
    ),
    Exercise(
        id = "u199_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "主人热情地招待了远道而来的客人",
        targetPinyin = "Zhǔrén rèqíng de zhāodài le yuǎndào’érlái de kèrén",
        targetTranslation = "Tuan rumah menjamu tamu dari jauh dengan ramah.",
        sentenceWithBlank = "____ 热情 地 招待 了 远道而来 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("主人:Zhǔrén", "客人:kèrén", "的:de", "了:le"),
        correctAnswer = "主人,客人",
        audioToSpeak = "主人热情地招待了远道而来的客人"
    ),
    Exercise(
        id = "u199_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宴会",
        targetPinyin = "yànhuì",
        targetTranslation = "jamuan makan / pesta resmi",
        correctAnswer = "jamuan makan / pesta resmi",
        audioToSpeak = "宴会",
        pictureOptions = listOf(
            PictureOption("u199_s1_p1_opt1_1", "jamuan makan / pesta resmi", "", R.drawable.art_social_party, true),
            PictureOption("u199_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u199_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u199_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u199_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "招待",
        targetPinyin = "zhāodài",
        targetTranslation = "menjamu / melayani tamu",
        correctAnswer = "menjamu / melayani tamu",
        audioToSpeak = "招待",
        pictureOptions = listOf(
            PictureOption("u199_s1_p1_opt2_1", "menjamu / melayani tamu", "", R.drawable.art_etq_bow, true),
            PictureOption("u199_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u199_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u199_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u199_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打交道",
        targetPinyin = "dǎjiāodao",
        targetTranslation = "bergaul / berurusan dengan",
        correctAnswer = "bergaul / berurusan dengan",
        audioToSpeak = "打交道",
        pictureOptions = listOf(
            PictureOption("u199_s1_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u199_s1_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u199_s1_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u199_s1_p1_q3_pc1_opt4", "bergaul / berurusan dengan", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u199_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s1_p1_m3_1", "宴会", "yànhuì", "jamuan makan / pesta resmi"),
            MatchPairItem("u199_s1_p1_m3_2", "招待", "zhāodài", "menjamu / melayani tamu"),
            MatchPairItem("u199_s1_p1_m3_3", "打交道", "dǎjiāodao", "bergaul / berurusan dengan")
        )
    ),

    Exercise(
        id = "u199_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jamuan makan / pesta resmi",
        sentenceWithBlank = "宴会 (________)",
        targetHanzi = "宴会",
        targetPinyin = "yànhuì",
        correctAnswer = "yanhui",
        keyboardKeys = listOf("y", "a", "n", "h", "u", "i", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "宴会"
    ),

    Exercise(
        id = "u199_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjamu / melayani tamu",
        sentenceWithBlank = "招待 (________)",
        targetHanzi = "招待",
        targetPinyin = "zhāodài",
        correctAnswer = "zhaodai",
        keyboardKeys = listOf("z", "h", "a", "o", "d", "i", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "招待"
    ),

    Exercise(
        id = "u199_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今晚 的 欢迎 宴会 气氛 非常 融洽",
        targetPinyin = "Jīnwǎn de huānyíng yànhuì qìfēn fēicháng róngqià",
        targetTranslation = "Suasana jamuan penyambutan malam ini sangat akrab.",
        correctAnswer = "Suasana jamuan penyambutan malam ini sangat akrab.",
        audioToSpeak = "今晚的欢迎宴会气氛非常融洽",
        options = listOf(
            "Suasana jamuan penyambutan malam ini sangat akrab.",
            "Setiap industri memiliki aturannya sendiri.",
            "Membeli obat harus ke apotek yang resmi.",
            "Ini hanyalah pemeriksaan kesehatan rutin."
        )
    ),

    Exercise(
        id = "u199_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "主人 热情 地 招待 了 远道而来 的 客人",
        targetPinyin = "Zhǔrén rèqíng de zhāodài le yuǎndào’érlái de kèrén",
        targetTranslation = "Tuan rumah menjamu tamu dari jauh dengan ramah.",
        correctAnswer = "Tuan rumah menjamu tamu dari jauh dengan ramah.",
        illustrationRes = 0,
        audioToSpeak = "主人热情地招待了远道而来的客人",
        options = listOf(
            "Tuan rumah menjamu tamu dari jauh dengan ramah.",
            "Ini hanyalah pemeriksaan kesehatan rutin.",
            "Dia jujur dan sangat menaati aturan dalam bekerja.",
            "Selama kuliah harus membuat perencanaan karier yang baik."
        )
    ),

    Exercise(
        id = "u199_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suasana jamuan penyambutan malam ini sangat akrab.",
        targetHanzi = "今晚 的 欢迎 宴会 气氛 非常 融洽",
        targetPinyin = "Jīnwǎn de huānyíng yànhuì qìfēn fēicháng róngqià",
        wordChips = listOf("宴会:yànhuì", "今晚:Jīnwǎn", "欢迎:huānyíng", "融洽:róngqià", "非常:fēicháng", "的:de", "气氛:qìfēn"),
        correctAnswer = "今晚,的,欢迎,宴会,气氛,非常,融洽",
        illustrationRes = 0,
        audioToSpeak = "今晚的欢迎宴会气氛非常融洽"
    ),

    Exercise(
        id = "u199_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tuan rumah menjamu tamu dari jauh dengan ramah.",
        targetHanzi = "主人 热情 地 招待 了 远道而来 的 客人",
        targetPinyin = "Zhǔrén rèqíng de zhāodài le yuǎndào’érlái de kèrén",
        wordChips = listOf("的:de", "客人:kèrén", "了:le", "招待:zhāodài", "热情:rèqíng", "远道而来:yuǎndào’érlái", "主人:Zhǔrén", "地:de"),
        correctAnswer = "主人,热情,地,招待,了,远道而来,的,客人",
        audioToSpeak = "主人热情地招待了远道而来的客人"
    )
)

val bab199Stage1Part2Exercises = listOf(
    Exercise(
        id = "u199_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "招待",
        targetPinyin = "zhāodài",
        targetTranslation = "menjamu / melayani tamu",
        correctAnswer = "menjamu / melayani tamu",
        audioToSpeak = "招待",
        pictureOptions = listOf(
            PictureOption("u199_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u199_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u199_s1_p2_opt1_1", "menjamu / melayani tamu", "", R.drawable.art_etq_bow, true),
            PictureOption("u199_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u199_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打交道",
        targetPinyin = "dǎjiāodao",
        targetTranslation = "bergaul / berurusan dengan",
        correctAnswer = "bergaul / berurusan dengan",
        audioToSpeak = "打交道",
        pictureOptions = listOf(
            PictureOption("u199_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u199_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u199_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u199_s1_p2_opt2_1", "bergaul / berurusan dengan", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u199_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宴会",
        targetPinyin = "yànhuì",
        targetTranslation = "jamuan makan / pesta resmi",
        correctAnswer = "jamuan makan / pesta resmi",
        audioToSpeak = "宴会",
        pictureOptions = listOf(
            PictureOption("u199_s1_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u199_s1_p2_q3_pc1_opt3", "jamuan makan / pesta resmi", "", R.drawable.art_social_party, true),
            PictureOption("u199_s1_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u199_s1_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u199_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s1_p2_m3_1", "宴会", "yànhuì", "jamuan makan / pesta resmi"),
            MatchPairItem("u199_s1_p2_m3_2", "招待", "zhāodài", "menjamu / melayani tamu"),
            MatchPairItem("u199_s1_p2_m3_3", "打交道", "dǎjiāodao", "bergaul / berurusan dengan")
        )
    ),

    Exercise(
        id = "u199_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjamu / melayani tamu",
        sentenceWithBlank = "招待 (________)",
        targetHanzi = "招待",
        targetPinyin = "zhāodài",
        correctAnswer = "zhaodai",
        keyboardKeys = listOf("z", "h", "a", "o", "d", "i", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "招待"
    ),

    Exercise(
        id = "u199_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergaul / berurusan dengan",
        sentenceWithBlank = "打交道 (________)",
        targetHanzi = "打交道",
        targetPinyin = "dǎjiāodao",
        correctAnswer = "dajiaodao",
        keyboardKeys = listOf("d", "a", "j", "i", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "打交道"
    ),

    Exercise(
        id = "u199_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 销售 每天 都 要 和 不同 的 人 打交道",
        targetPinyin = "Zuò xiāoshòu měitiān dōu yào hé bùtóng de rén dǎjiāodao",
        targetTranslation = "Bekerja di penjualan setiap hari harus berurusan dengan berbagai orang.",
        correctAnswer = "Bekerja di penjualan setiap hari harus berurusan dengan berbagai orang.",
        audioToSpeak = "做销售每天都要和不同的人打交道",
        options = listOf(
            "Bekerja di penjualan setiap hari harus berurusan dengan berbagai orang.",
            "Membeli obat harus ke apotek yang resmi.",
            "Ini hanyalah pemeriksaan kesehatan rutin.",
            "Dia jujur dan sangat menaati aturan dalam bekerja."
        )
    ),

    Exercise(
        id = "u199_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "谢谢 你们 今天 这么 周到 的 招待",
        targetPinyin = "Xièxie nǐmen jīntiān zhème zhōudào de zhāodài",
        targetTranslation = "Terima kasih atas jamuan kalian yang sangat perhatian hari ini.",
        correctAnswer = "Terima kasih atas jamuan kalian yang sangat perhatian hari ini.",
        illustrationRes = 0,
        audioToSpeak = "谢谢你们今天这么周到的招待",
        options = listOf(
            "Terima kasih atas jamuan kalian yang sangat perhatian hari ini.",
            "Dia jujur dan sangat menaati aturan dalam bekerja.",
            "Selama kuliah harus membuat perencanaan karier yang baik.",
            "Kami membagi tugas menjadi tiga tahap."
        )
    ),

    Exercise(
        id = "u199_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bekerja di penjualan setiap hari harus berurusan dengan berbagai orang.",
        targetHanzi = "做 销售 每天 都 要 和 不同 的 人 打交道",
        targetPinyin = "Zuò xiāoshòu měitiān dōu yào hé bùtóng de rén dǎjiāodao",
        wordChips = listOf("的:de", "要:yào", "销售:xiāoshòu", "不同:bùtóng", "人:rén", "都:dōu", "做:Zuò", "打交道:dǎjiāodao", "和:hé", "每天:měitiān"),
        correctAnswer = "做,销售,每天,都,要,和,不同,的,人,打交道",
        illustrationRes = 0,
        audioToSpeak = "做销售每天都要和不同的人打交道"
    ),

    Exercise(
        id = "u199_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih atas jamuan kalian yang sangat perhatian hari ini.",
        targetHanzi = "谢谢 你们 今天 这么 周到 的 招待",
        targetPinyin = "Xièxie nǐmen jīntiān zhème zhōudào de zhāodài",
        wordChips = listOf("的:de", "周到:zhōudào", "你们:nǐmen", "谢谢:Xièxie", "今天:jīntiān", "这么:zhème", "招待:zhāodài"),
        correctAnswer = "谢谢,你们,今天,这么,周到,的,招待",
        audioToSpeak = "谢谢你们今天这么周到的招待"
    )
)
