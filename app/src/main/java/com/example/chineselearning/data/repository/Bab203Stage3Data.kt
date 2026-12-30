package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab203Stage3Part1Exercises = listOf(
    Exercise(
        id = "u203_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "刚才停电让现场出现了短暂混乱",
        targetPinyin = "Gāngcái tíngdiàn ràng xiànchǎng chūxiàn le duǎnzàn hùnluàn",
        targetTranslation = "Mati lampu barusan membuat lokasi sempat kacau sebentar.",
        dialogueSpeakerText = "那段山路非常险开车要小心",
        dialogueSpeakerPinyin = "Nà duàn shānlù fēicháng xiǎn kāichē yào xiǎoxīn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("短暂:duǎnzàn", "刚才:Gāngcái", "了:le", "现场:xiànchǎng", "混乱:hùnluàn", "停电:tíngdiàn", "让:ràng", "出现:chūxiàn"),
        correctAnswer = "刚才,停电,让,现场,出现,了,短暂,混乱",
        audioToSpeak = "刚才停电让现场出现了短暂混乱"
    ),
    Exercise(
        id = "u203_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那段山路非常险开车要小心",
        targetPinyin = "Nà duàn shānlù fēicháng xiǎn kāichē yào xiǎoxīn",
        targetTranslation = "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati.",
        dialogueSpeakerText = "刚才停电让现场出现了短暂混乱",
        dialogueSpeakerPinyin = "Gāngcái tíngdiàn ràng xiànchǎng chūxiàn le duǎnzàn hùnluàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("小心:xiǎoxīn", "山路:shānlù", "要:yào", "险:xiǎn", "那:Nà", "开车:kāichē", "非常:fēicháng", "段:duàn"),
        correctAnswer = "那,段,山路,非常,险,开车,要,小心",
        audioToSpeak = "那段山路非常险开车要小心"
    ),
    Exercise(
        id = "u203_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "刚才停电让现场出现了短暂混乱",
        targetPinyin = "Gāngcái tíngdiàn ràng xiànchǎng chūxiàn le duǎnzàn hùnluàn",
        targetTranslation = "Mati lampu barusan membuat lokasi sempat kacau sebentar.",
        sentenceWithBlank = "____ 停电 让 现场 出现 了 短暂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("刚才:Gāngcái", "混乱:hùnluàn", "短暂:duǎnzàn", "了:le"),
        correctAnswer = "刚才,混乱",
        audioToSpeak = "刚才停电让现场出现了短暂混乱"
    ),
    Exercise(
        id = "u203_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那段山路非常险开车要小心",
        targetPinyin = "Nà duàn shānlù fēicháng xiǎn kāichē yào xiǎoxīn",
        targetTranslation = "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati.",
        sentenceWithBlank = "____ 段 山路 非常 险 开车 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "小心:xiǎoxīn", "山路:shānlù", "要:yào"),
        correctAnswer = "那,小心",
        audioToSpeak = "那段山路非常险开车要小心"
    ),
    Exercise(
        id = "u203_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "混乱",
        targetPinyin = "hùnluàn",
        targetTranslation = "kacau / semrawut",
        correctAnswer = "kacau / semrawut",
        audioToSpeak = "混乱",
        pictureOptions = listOf(
            PictureOption("u203_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u203_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u203_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u203_s3_p1_opt1_1", "kacau / semrawut", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u203_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "险",
        targetPinyin = "xiǎn",
        targetTranslation = "berbahaya / nyaris",
        correctAnswer = "berbahaya / nyaris",
        audioToSpeak = "险",
        pictureOptions = listOf(
            PictureOption("u203_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u203_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u203_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u203_s3_p1_opt2_1", "berbahaya / nyaris", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u203_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "隐藏",
        targetPinyin = "yǐncáng",
        targetTranslation = "tersembunyi / menyembunyikan",
        correctAnswer = "tersembunyi / menyembunyikan",
        audioToSpeak = "隐藏",
        pictureOptions = listOf(
            PictureOption("u203_s3_p1_q3_pc1_opt3", "tersembunyi / menyembunyikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u203_s3_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u203_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u203_s3_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u203_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s3_p1_m3_1", "混乱", "hùnluàn", "kacau / semrawut"),
            MatchPairItem("u203_s3_p1_m3_2", "险", "xiǎn", "berbahaya / nyaris"),
            MatchPairItem("u203_s3_p1_m3_3", "隐藏", "yǐncáng", "tersembunyi / menyembunyikan")
        )
    ),

    Exercise(
        id = "u203_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kacau / semrawut",
        sentenceWithBlank = "混乱 (________)",
        targetHanzi = "混乱",
        targetPinyin = "hùnluàn",
        correctAnswer = "hunluan",
        keyboardKeys = listOf("h", "u", "n", "l", "a", "e", "i", "o", "g", "s", "t", "m"),
        audioToSpeak = "混乱"
    ),

    Exercise(
        id = "u203_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbahaya / nyaris",
        sentenceWithBlank = "险 (________)",
        targetHanzi = "险",
        targetPinyin = "xiǎn",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "险"
    ),

    Exercise(
        id = "u203_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才 停电 让 现场 出现 了 短暂 混乱",
        targetPinyin = "Gāngcái tíngdiàn ràng xiànchǎng chūxiàn le duǎnzàn hùnluàn",
        targetTranslation = "Mati lampu barusan membuat lokasi sempat kacau sebentar.",
        correctAnswer = "Mati lampu barusan membuat lokasi sempat kacau sebentar.",
        audioToSpeak = "刚才停电让现场出现了短暂混乱",
        options = listOf(
            "Mati lampu barusan membuat lokasi sempat kacau sebentar.",
            "Dokter memperingatkannya tidak boleh terlalu kelelahan lagi.",
            "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati.",
            "Di gang jalan tua tersembunyi banyak kedai kuliner enak."
        )
    ),

    Exercise(
        id = "u203_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那 段 山路 非常 险 开车 要 小心",
        targetPinyin = "Nà duàn shānlù fēicháng xiǎn kāichē yào xiǎoxīn",
        targetTranslation = "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati.",
        correctAnswer = "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati.",
        illustrationRes = 0,
        audioToSpeak = "那段山路非常险开车要小心",
        options = listOf(
            "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati.",
            "Pelatih lebih dulu mencontohkan gerakan standar untuk semua.",
            "Dia adalah ketua kelas unggul yang diakui semua orang.",
            "Hari ini saya mendampingi nenek periksa ulang ke rumah sakit."
        )
    ),

    Exercise(
        id = "u203_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mati lampu barusan membuat lokasi sempat kacau sebentar.",
        targetHanzi = "刚才 停电 让 现场 出现 了 短暂 混乱",
        targetPinyin = "Gāngcái tíngdiàn ràng xiànchǎng chūxiàn le duǎnzàn hùnluàn",
        wordChips = listOf("短暂:duǎnzàn", "刚才:Gāngcái", "了:le", "现场:xiànchǎng", "混乱:hùnluàn", "停电:tíngdiàn", "让:ràng", "出现:chūxiàn"),
        correctAnswer = "刚才,停电,让,现场,出现,了,短暂,混乱",
        illustrationRes = 0,
        audioToSpeak = "刚才停电让现场出现了短暂混乱"
    ),

    Exercise(
        id = "u203_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati.",
        targetHanzi = "那 段 山路 非常 险 开车 要 小心",
        targetPinyin = "Nà duàn shānlù fēicháng xiǎn kāichē yào xiǎoxīn",
        wordChips = listOf("小心:xiǎoxīn", "山路:shānlù", "要:yào", "险:xiǎn", "那:Nà", "开车:kāichē", "非常:fēicháng", "段:duàn"),
        correctAnswer = "那,段,山路,非常,险,开车,要,小心",
        audioToSpeak = "那段山路非常险开车要小心"
    )
)

val bab203Stage3Part2Exercises = listOf(
    Exercise(
        id = "u203_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "险",
        targetPinyin = "xiǎn",
        targetTranslation = "berbahaya / nyaris",
        correctAnswer = "berbahaya / nyaris",
        audioToSpeak = "险",
        pictureOptions = listOf(
            PictureOption("u203_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u203_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u203_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u203_s3_p2_opt1_1", "berbahaya / nyaris", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u203_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "隐藏",
        targetPinyin = "yǐncáng",
        targetTranslation = "tersembunyi / menyembunyikan",
        correctAnswer = "tersembunyi / menyembunyikan",
        audioToSpeak = "隐藏",
        pictureOptions = listOf(
            PictureOption("u203_s3_p2_opt2_1", "tersembunyi / menyembunyikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u203_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u203_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u203_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u203_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "混乱",
        targetPinyin = "hùnluàn",
        targetTranslation = "kacau / semrawut",
        correctAnswer = "kacau / semrawut",
        audioToSpeak = "混乱",
        pictureOptions = listOf(
            PictureOption("u203_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u203_s3_p2_q3_pc1_opt3", "kacau / semrawut", "", R.drawable.art_mod_wrong, true),
            PictureOption("u203_s3_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u203_s3_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u203_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s3_p2_m3_1", "混乱", "hùnluàn", "kacau / semrawut"),
            MatchPairItem("u203_s3_p2_m3_2", "险", "xiǎn", "berbahaya / nyaris"),
            MatchPairItem("u203_s3_p2_m3_3", "隐藏", "yǐncáng", "tersembunyi / menyembunyikan")
        )
    ),

    Exercise(
        id = "u203_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbahaya / nyaris",
        sentenceWithBlank = "险 (________)",
        targetHanzi = "险",
        targetPinyin = "xiǎn",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "险"
    ),

    Exercise(
        id = "u203_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersembunyi / menyembunyikan",
        sentenceWithBlank = "隐藏 (________)",
        targetHanzi = "隐藏",
        targetPinyin = "yǐncáng",
        correctAnswer = "yincang",
        keyboardKeys = listOf("y", "i", "n", "c", "a", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "隐藏"
    ),

    Exercise(
        id = "u203_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老街 的 巷子 里 隐藏 着 许多 美食 小店",
        targetPinyin = "Lǎojiē de xiàngzi lǐ yǐncáng zhe xǔduō měishí xiǎodiàn",
        targetTranslation = "Di gang jalan tua tersembunyi banyak kedai kuliner enak.",
        correctAnswer = "Di gang jalan tua tersembunyi banyak kedai kuliner enak.",
        audioToSpeak = "老街的巷子里隐藏着许多美食小店",
        options = listOf(
            "Di gang jalan tua tersembunyi banyak kedai kuliner enak.",
            "Mati lampu barusan membuat lokasi sempat kacau sebentar.",
            "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati.",
            "Kamar terlalu berantakan, akhir pekan harus dirapikan."
        )
    ),

    Exercise(
        id = "u203_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "房间 太 混乱 了 周末 得 好好 整理 一下",
        targetPinyin = "Fángjiān tài hùnluàn le zhōumò děi hǎohāo zhěnglǐ yíxià",
        targetTranslation = "Kamar terlalu berantakan, akhir pekan harus dirapikan.",
        correctAnswer = "Kamar terlalu berantakan, akhir pekan harus dirapikan.",
        illustrationRes = 0,
        audioToSpeak = "房间太混乱了周末得好好整理一下",
        options = listOf(
            "Kamar terlalu berantakan, akhir pekan harus dirapikan.",
            "Dia adalah ketua kelas unggul yang diakui semua orang.",
            "Hari ini saya mendampingi nenek periksa ulang ke rumah sakit.",
            "Mohon guru mencontohkan sekali lagi pelafalan ini."
        )
    ),

    Exercise(
        id = "u203_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di gang jalan tua tersembunyi banyak kedai kuliner enak.",
        targetHanzi = "老街 的 巷子 里 隐藏 着 许多 美食 小店",
        targetPinyin = "Lǎojiē de xiàngzi lǐ yǐncáng zhe xǔduō měishí xiǎodiàn",
        wordChips = listOf("美食:měishí", "着:zhe", "小店:xiǎodiàn", "巷子:xiàngzi", "里:lǐ", "许多:xǔduō", "隐藏:yǐncáng", "老街:Lǎojiē", "的:de"),
        correctAnswer = "老街,的,巷子,里,隐藏,着,许多,美食,小店",
        illustrationRes = 0,
        audioToSpeak = "老街的巷子里隐藏着许多美食小店"
    ),

    Exercise(
        id = "u203_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamar terlalu berantakan, akhir pekan harus dirapikan.",
        targetHanzi = "房间 太 混乱 了 周末 得 好好 整理 一下",
        targetPinyin = "Fángjiān tài hùnluàn le zhōumò děi hǎohāo zhěnglǐ yíxià",
        wordChips = listOf("房间:Fángjiān", "混乱:hùnluàn", "太:tài", "得:děi", "好好:hǎohāo", "整理:zhěnglǐ", "一下:yíxià", "周末:zhōumò", "了:le"),
        correctAnswer = "房间,太,混乱,了,周末,得,好好,整理,一下",
        audioToSpeak = "房间太混乱了周末得好好整理一下"
    )
)
