package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 243 - Stage 3: Membawa, Melewati & Menghampar
 * Kosakata: 端 (duān), 穿过 (chuānguò), 铺 (pū)
 */

val bab243Stage3Part1Exercises = listOf(
    Exercise(
        id = "u243_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "服务员端来两碗热腾腾的牛肉面",
        targetPinyin = "Fúwùyuán duān lái liǎngwǎn rèténgténg de niúròumiàn",
        targetTranslation = "Pelayan membawakan dua mangkuk mi daging sapi yang masih panas.",
        dialogueSpeakerText = "穿过这条小巷就能看到地铁站了",
        dialogueSpeakerPinyin = "Chuānguò zhètiáo xiǎoxiàng jiùnéng kàndào dìtiězhàn le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("来:lái", "服务员:Fúwùyuán", "热腾腾:rèténgténg", "的:de", "端:duān", "牛肉面:niúròumiàn", "两碗:liǎngwǎn"),
        correctAnswer = "服务员,端,来,两碗,热腾腾,的,牛肉面",
        audioToSpeak = "服务员端来两碗热腾腾的牛肉面。"
    ),
    Exercise(
        id = "u243_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "穿过这条小巷就能看到地铁站了",
        targetPinyin = "Chuānguò zhètiáo xiǎoxiàng jiùnéng kàndào dìtiězhàn le",
        targetTranslation = "Melewati gang kecil ini kita sudah bisa melihat stasiun MRT.",
        dialogueSpeakerText = "服务员端来两碗热腾腾的牛肉面",
        dialogueSpeakerPinyin = "Fúwùyuán duān lái liǎngwǎn rèténgténg de niúròumiàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("就能:jiùnéng", "看到:kàndào", "穿过:Chuānguò", "了:le", "小巷:xiǎoxiàng", "地铁站:dìtiězhàn", "这条:zhètiáo"),
        correctAnswer = "穿过,这条,小巷,就能,看到,地铁站,了",
        audioToSpeak = "穿过这条小巷就能看到地铁站了。"
    ),
    Exercise(
        id = "u243_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "服务员端来两碗热腾腾的牛肉面",
        targetPinyin = "Fúwùyuán duān lái liǎngwǎn rèténgténg de niúròumiàn",
        targetTranslation = "Pelayan membawakan dua mangkuk mi daging sapi yang masih panas.",
        sentenceWithBlank = "____ 端 来 两碗 热腾腾 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("服务员:Fúwùyuán", "牛肉面:niúròumiàn", "来:lái", "热腾腾:rèténgténg"),
        correctAnswer = "服务员,牛肉面",
        audioToSpeak = "服务员端来两碗热腾腾的牛肉面。"
    ),
    Exercise(
        id = "u243_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "穿过这条小巷就能看到地铁站了",
        targetPinyin = "Chuānguò zhètiáo xiǎoxiàng jiùnéng kàndào dìtiězhàn le",
        targetTranslation = "Melewati gang kecil ini kita sudah bisa melihat stasiun MRT.",
        sentenceWithBlank = "____ 这条 小巷 就能 看到 地铁站 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("穿过:Chuānguò", "了:le", "就能:jiùnéng", "看到:kàndào"),
        correctAnswer = "穿过,了",
        audioToSpeak = "穿过这条小巷就能看到地铁站了。"
    ),
    Exercise(
        id = "u243_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "端",
        targetPinyin = "duān",
        targetTranslation = "membawa (dengan tangan)",
        correctAnswer = "membawa (dengan tangan)",
        audioToSpeak = "端",
        pictureOptions = listOf(
            PictureOption("u243_s3_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u243_s3_p1_p1_1", "membawa (dengan tangan)", "", R.drawable.art_trans_go, true),
            PictureOption("u243_s3_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u243_s3_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u243_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "穿过",
        targetPinyin = "chuānguò",
        targetTranslation = "melewati / melintasi",
        correctAnswer = "melewati / melintasi",
        audioToSpeak = "穿过",
        pictureOptions = listOf(
            PictureOption("u243_s3_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u243_s3_p1_p2_1", "melewati / melintasi", "", R.drawable.art_trans_go, true),
            PictureOption("u243_s3_p1_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u243_s3_p1_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u243_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s3_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u243_s3_p1_q3_pc1_opt2", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true),
            PictureOption("u243_s3_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u243_s3_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u243_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s3_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u243_s3_p1_q3_pc2_opt4", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s3_p1_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u243_s3_p1_q3_pc2_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u243_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s3_p1_q3_1", "端", "duān", "membawa (dengan tangan)"),
            MatchPairItem("u243_s3_p1_q3_2", "穿过", "chuānguò", "melewati / melintasi"),
            MatchPairItem("u243_s3_p1_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s3_p1_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membawa (dengan tangan)",
        sentenceWithBlank = "端 (________)",
        targetHanzi = "端",
        targetPinyin = "duān",
        correctAnswer = "duan",
        keyboardKeys = listOf("d", "u", "a", "n", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "端"
    ),
    Exercise(
        id = "u243_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melewati / melintasi",
        sentenceWithBlank = "穿过 (________)",
        targetHanzi = "穿过",
        targetPinyin = "chuānguò",
        correctAnswer = "chuanguo",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "o", "e", "i", "b", "d", "j"),
        audioToSpeak = "穿过"
    ),
    Exercise(
        id = "u243_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "服务员 端 来 两碗 热腾腾 的 牛肉面",
        targetPinyin = "Fúwùyuán duān lái liǎngwǎn rèténgténg de niúròumiàn",
        targetTranslation = "Pelayan membawakan dua mangkuk mi daging sapi yang masih panas.",
        options = listOf(
            "Pelayan membawakan dua mangkuk mi daging sapi yang masih panas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pelayan membawakan dua mangkuk mi daging sapi yang masih panas.",
        audioToSpeak = "服务员端来两碗热腾腾的牛肉面。"
    ),
    Exercise(
        id = "u243_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "穿过 这条 小巷 就能 看到 地铁站 了",
        targetPinyin = "Chuānguò zhètiáo xiǎoxiàng jiùnéng kàndào dìtiězhàn le",
        targetTranslation = "Melewati gang kecil ini kita sudah bisa melihat stasiun MRT.",
        options = listOf(
            "Melewati gang kecil ini kita sudah bisa melihat stasiun MRT.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Melewati gang kecil ini kita sudah bisa melihat stasiun MRT.",
        audioToSpeak = "穿过这条小巷就能看到地铁站了。"
    ),
    Exercise(
        id = "u243_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "服务员 端 来 两碗 热腾腾 的 牛肉面",
        targetPinyin = "Fúwùyuán duān lái liǎngwǎn rèténgténg de niúròumiàn",
        targetTranslation = "Pelayan membawakan dua mangkuk mi daging sapi yang masih panas.",
        sentenceWithBlank = "Pelayan ________kan dua mangkuk mi daging sapi yang masih panas.",
        options = listOf("membawa (dengan tangan)", "pegawai", "memimpin", "bersemangat maju"),
        correctAnswer = "membawa (dengan tangan)",
        audioToSpeak = "服务员端来两碗热腾腾的牛肉面。"
    ),
    Exercise(
        id = "u243_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelayan membawakan dua mangkuk mi daging sapi yang masih panas.",
        targetHanzi = "服务员 端 来 两碗 热腾腾 的 牛肉面",
        targetPinyin = "Fúwùyuán duān lái liǎngwǎn rèténgténg de niúròumiàn",
        wordChips = listOf("来:lái", "服务员:Fúwùyuán", "热腾腾:rèténgténg", "的:de", "端:duān", "牛肉面:niúròumiàn", "两碗:liǎngwǎn"),
        correctAnswer = "服务员,端,来,两碗,热腾腾,的,牛肉面",
        illustrationRes = 0,
        audioToSpeak = "服务员端来两碗热腾腾的牛肉面。"
    ),
    Exercise(
        id = "u243_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Melewati gang kecil ini kita sudah bisa melihat stasiun MRT.",
        targetHanzi = "穿过 这条 小巷 就能 看到 地铁站 了",
        targetPinyin = "Chuānguò zhètiáo xiǎoxiàng jiùnéng kàndào dìtiězhàn le",
        wordChips = listOf("就能:jiùnéng", "看到:kàndào", "穿过:Chuānguò", "了:le", "小巷:xiǎoxiàng", "地铁站:dìtiězhàn", "这条:zhètiáo"),
        correctAnswer = "穿过,这条,小巷,就能,看到,地铁站,了",
        audioToSpeak = "穿过这条小巷就能看到地铁站了。"
    )
)

val bab243Stage3Part2Exercises = listOf(
    Exercise(
        id = "u243_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "穿过",
        targetPinyin = "chuānguò",
        targetTranslation = "melewati / melintasi",
        correctAnswer = "melewati / melintasi",
        audioToSpeak = "穿过",
        pictureOptions = listOf(
            PictureOption("u243_s3_p2_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u243_s3_p2_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u243_s3_p2_p1_1", "melewati / melintasi", "", R.drawable.art_trans_go, true),
            PictureOption("u243_s3_p2_p1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u243_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铺",
        targetPinyin = "pū",
        targetTranslation = "membentangkan / melapisi",
        correctAnswer = "membentangkan / melapisi",
        audioToSpeak = "铺",
        pictureOptions = listOf(
            PictureOption("u243_s3_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u243_s3_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u243_s3_p2_p2_1", "membentangkan / melapisi", "", R.drawable.art_shop_store, true),
            PictureOption("u243_s3_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u243_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职员",
        targetPinyin = "zhíyuán",
        targetTranslation = "pegawai / staf kantor",
        correctAnswer = "pegawai / staf kantor",
        audioToSpeak = "职员",
        pictureOptions = listOf(
            PictureOption("u243_s3_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u243_s3_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u243_s3_p2_q3_pc1_opt4", "pegawai / staf kantor", "", R.drawable.art_work_gentleman, true),
            PictureOption("u243_s3_p2_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u243_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主导",
        targetPinyin = "zhǔdǎo",
        targetTranslation = "memimpin / mendominasi",
        correctAnswer = "memimpin / mendominasi",
        audioToSpeak = "主导",
        pictureOptions = listOf(
            PictureOption("u243_s3_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u243_s3_p2_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u243_s3_p2_q3_pc2_opt1", "memimpin / mendominasi", "", R.drawable.art_food_rice, true),
            PictureOption("u243_s3_p2_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u243_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u243_s3_p2_q3_1", "穿过", "chuānguò", "melewati / melintasi"),
            MatchPairItem("u243_s3_p2_q3_2", "铺", "pū", "membentangkan / melapisi"),
            MatchPairItem("u243_s3_p2_q3_3", "职员", "zhíyuán", "pegawai / staf kantor"),
            MatchPairItem("u243_s3_p2_q3_4", "主导", "zhǔdǎo", "memimpin / mendominasi")
        )
    ),
    Exercise(
        id = "u243_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melewati / melintasi",
        sentenceWithBlank = "穿过 (________)",
        targetHanzi = "穿过",
        targetPinyin = "chuānguò",
        correctAnswer = "chuanguo",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "o", "e", "i", "b", "d", "j"),
        audioToSpeak = "穿过"
    ),
    Exercise(
        id = "u243_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membentangkan / melapisi",
        sentenceWithBlank = "铺 (________)",
        targetHanzi = "铺",
        targetPinyin = "pū",
        correctAnswer = "pu",
        keyboardKeys = listOf("p", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "铺"
    ),
    Exercise(
        id = "u243_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 给 餐桌 铺 上 了 新 桌布",
        targetPinyin = "Māma gěi cānzhuō pū shàng le xīn zhuōbù",
        targetTranslation = "Ibu membentangkan taplak meja baru di atas meja makan.",
        options = listOf(
            "Ibu membentangkan taplak meja baru di atas meja makan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu membentangkan taplak meja baru di atas meja makan.",
        audioToSpeak = "妈妈给餐桌铺上了新桌布。"
    ),
    Exercise(
        id = "u243_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汤 很 烫 端 的 时候 请 小心",
        targetPinyin = "Tāng hěn tàng duān de shíhou qǐng xiǎoxīn",
        targetTranslation = "Supnya sangat panas, hati-hati saat membawanya.",
        options = listOf(
            "Supnya sangat panas, hati-hati saat membawanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Supnya sangat panas, hati-hati saat membawanya.",
        audioToSpeak = "汤很烫端的时候请小心。"
    ),
    Exercise(
        id = "u243_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 给 餐桌 铺 上 了 新 桌布",
        targetPinyin = "Māma gěi cānzhuō pū shàng le xīn zhuōbù",
        targetTranslation = "Ibu membentangkan taplak meja baru di atas meja makan.",
        sentenceWithBlank = "Arti dari 「穿过」 adalah ________.",
        options = listOf("melewati", "memimpin", "pegawai", "bersemangat maju"),
        correctAnswer = "melewati",
        audioToSpeak = "妈妈给餐桌铺上了新桌布。"
    ),
    Exercise(
        id = "u243_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu membentangkan taplak meja baru di atas meja makan.",
        targetHanzi = "妈妈 给 餐桌 铺 上 了 新 桌布",
        targetPinyin = "Māma gěi cānzhuō pū shàng le xīn zhuōbù",
        wordChips = listOf("铺:pū", "妈妈:Māma", "桌布:zhuōbù", "餐桌:cānzhuō", "给:gěi", "上:shàng", "了:le", "新:xīn"),
        correctAnswer = "妈妈,给,餐桌,铺,上,了,新,桌布",
        illustrationRes = 0,
        audioToSpeak = "妈妈给餐桌铺上了新桌布。"
    ),
    Exercise(
        id = "u243_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Supnya sangat panas, hati-hati saat membawanya.",
        targetHanzi = "汤 很 烫 端 的 时候 请 小心",
        targetPinyin = "Tāng hěn tàng duān de shíhou qǐng xiǎoxīn",
        wordChips = listOf("汤:Tāng", "时候:shíhou", "小心:xiǎoxīn", "端:duān", "很:hěn", "的:de", "请:qǐng", "烫:tàng"),
        correctAnswer = "汤,很,烫,端,的,时候,请,小心",
        audioToSpeak = "汤很烫端的时候请小心。"
    )
)
