package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab227Stage7Part1Exercises = listOf(
    Exercise(
        id = "u227_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大年初一我们全家去给爷爷奶奶拜年",
        targetPinyin = "Dàniánchūyī wǒmen quánjiā qù gěi yéye nǎinai bàinián",
        targetTranslation = "Hari pertama Imlek sekeluarga pergi bersilaturahmi ke kakek nenek.",
        dialogueSpeakerText = "历史剧里经常出现忠心耿耿的古代大臣",
        dialogueSpeakerPinyin = "Lìshǐ jù lǐ jīngcháng chūxiàn zhōngxīngěnggěng de gǔdài dàchén",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "我们:wǒmen", "奶奶:nǎinai", "给:gěi", "大年初一:Dàniánchūyī", "爷爷:yéye", "全家:quánjiā", "拜年:bàinián"),
        correctAnswer = "大年初一,我们,全家,去,给,爷爷,奶奶,拜年",
        audioToSpeak = "大年初一我们全家去给爷爷奶奶拜年"
    ),
    Exercise(
        id = "u227_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "历史剧里经常出现忠心耿耿的古代大臣",
        targetPinyin = "Lìshǐ jù lǐ jīngcháng chūxiàn zhōngxīngěnggěng de gǔdài dàchén",
        targetTranslation = "Dalam drama sejarah sering muncul menteri kuno yang setia.",
        dialogueSpeakerText = "大年初一我们全家去给爷爷奶奶拜年",
        dialogueSpeakerPinyin = "Dàniánchūyī wǒmen quánjiā qù gěi yéye nǎinai bàinián",
        dialogueBlankIsFirst = false,
        wordChips = listOf("剧:jù", "经常:jīngcháng", "大臣:dàchén", "古代:gǔdài", "出现:chūxiàn", "里:lǐ", "忠心耿耿:zhōngxīngěnggěng", "历史:Lìshǐ", "的:de"),
        correctAnswer = "历史,剧,里,经常,出现,忠心耿耿,的,古代,大臣",
        audioToSpeak = "历史剧里经常出现忠心耿耿的古代大臣"
    ),
    Exercise(
        id = "u227_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大年初一我们全家去给爷爷奶奶拜年",
        targetPinyin = "Dàniánchūyī wǒmen quánjiā qù gěi yéye nǎinai bàinián",
        targetTranslation = "Hari pertama Imlek sekeluarga pergi bersilaturahmi ke kakek nenek.",
        sentenceWithBlank = "____ 我们 全家 去 给 爷爷 奶奶 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大年初一:Dàniánchūyī", "拜年:bàinián", "去:qù", "我们:wǒmen"),
        correctAnswer = "大年初一,拜年",
        audioToSpeak = "大年初一我们全家去给爷爷奶奶拜年"
    ),
    Exercise(
        id = "u227_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "历史剧里经常出现忠心耿耿的古代大臣",
        targetPinyin = "Lìshǐ jù lǐ jīngcháng chūxiàn zhōngxīngěnggěng de gǔdài dàchén",
        targetTranslation = "Dalam drama sejarah sering muncul menteri kuno yang setia.",
        sentenceWithBlank = "____ 剧 里 经常 出现 忠心耿耿 的 古代 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("历史:Lìshǐ", "大臣:dàchén", "剧:jù", "经常:jīngcháng"),
        correctAnswer = "历史,大臣",
        audioToSpeak = "历史剧里经常出现忠心耿耿的古代大臣"
    ),
    Exercise(
        id = "u227_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拜年",
        targetPinyin = "bàinián",
        targetTranslation = "mengucapkan selamat Tahun B.",
        correctAnswer = "mengucapkan selamat Tahun B.",
        audioToSpeak = "拜年",
        pictureOptions = listOf(
            PictureOption("u227_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u227_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u227_s7_p1_opt1_1", "mengucapkan selamat Tahun B.", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u227_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u227_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大臣",
        targetPinyin = "dàchén",
        targetTranslation = "menteri (era kerajaan)",
        correctAnswer = "menteri (era kerajaan)",
        audioToSpeak = "大臣",
        pictureOptions = listOf(
            PictureOption("u227_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u227_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u227_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u227_s7_p1_opt2_1", "menteri (era kerajaan)", "", R.drawable.art_rel_uncle, true)
        )
    ),

    Exercise(
        id = "u227_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s7_p1_m3_1", "拜年", "bàinián", "mengucapkan selamat Tahun B."),
            MatchPairItem("u227_s7_p1_m3_2", "大臣", "dàchén", "menteri (era kerajaan)")
        )
    ),

    Exercise(
        id = "u227_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengucapkan selamat Tahun B.",
        sentenceWithBlank = "拜年 (________)",
        targetHanzi = "拜年",
        targetPinyin = "bàinián",
        correctAnswer = "bainian",
        keyboardKeys = listOf("b", "a", "i", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "拜年"
    ),

    Exercise(
        id = "u227_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menteri (era kerajaan)",
        sentenceWithBlank = "大臣 (________)",
        targetHanzi = "大臣",
        targetPinyin = "dàchén",
        correctAnswer = "dachen",
        keyboardKeys = listOf("d", "a", "c", "h", "e", "n", "i", "o", "u", "g", "s", "t"),
        audioToSpeak = "大臣"
    ),

    Exercise(
        id = "u227_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大年初一 我们 全家 去 给 爷爷 奶奶 拜年",
        targetPinyin = "Dàniánchūyī wǒmen quánjiā qù gěi yéye nǎinai bàinián",
        targetTranslation = "Hari pertama Imlek sekeluarga pergi bersilaturahmi ke kakek nenek.",
        correctAnswer = "Hari pertama Imlek sekeluarga pergi bersilaturahmi ke kakek nenek.",
        audioToSpeak = "大年初一我们全家去给爷爷奶奶拜年",
        options = listOf(
            "Hari pertama Imlek sekeluarga pergi bersilaturahmi ke kakek nenek.",
            "Dia sejak kecil suka membaca novel fiksi ilmiah klasik.",
            "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?",
            "Klinik spesialis gigi rumah sakit ini reputasinya sangat baik."
        )
    ),

    Exercise(
        id = "u227_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "历史 剧 里 经常 出现 忠心耿耿 的 古代 大臣",
        targetPinyin = "Lìshǐ jù lǐ jīngcháng chūxiàn zhōngxīngěnggěng de gǔdài dàchén",
        targetTranslation = "Dalam drama sejarah sering muncul menteri kuno yang setia.",
        correctAnswer = "Dalam drama sejarah sering muncul menteri kuno yang setia.",
        illustrationRes = 0,
        audioToSpeak = "历史剧里经常出现忠心耿耿的古代大臣",
        options = listOf(
            "Dalam drama sejarah sering muncul menteri kuno yang setia.",
            "Komunikasi tenang bisa menghindari banyak konflik tak perlu.",
            "Hari pertama Imlek sekeluarga pergi bersilaturahmi ke kakek nenek.",
            "Sekarang semua biasa mengirim pesan suara ucapan Imlek di WeChat."
        )
    ),

    Exercise(
        id = "u227_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari pertama Imlek sekeluarga pergi bersilaturahmi ke kakek nenek.",
        targetHanzi = "大年初一 我们 全家 去 给 爷爷 奶奶 拜年",
        targetPinyin = "Dàniánchūyī wǒmen quánjiā qù gěi yéye nǎinai bàinián",
        wordChips = listOf("去:qù", "我们:wǒmen", "奶奶:nǎinai", "给:gěi", "大年初一:Dàniánchūyī", "爷爷:yéye", "全家:quánjiā", "拜年:bàinián"),
        correctAnswer = "大年初一,我们,全家,去,给,爷爷,奶奶,拜年",
        illustrationRes = 0,
        audioToSpeak = "大年初一我们全家去给爷爷奶奶拜年"
    ),

    Exercise(
        id = "u227_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam drama sejarah sering muncul menteri kuno yang setia.",
        targetHanzi = "历史 剧 里 经常 出现 忠心耿耿 的 古代 大臣",
        targetPinyin = "Lìshǐ jù lǐ jīngcháng chūxiàn zhōngxīngěnggěng de gǔdài dàchén",
        wordChips = listOf("剧:jù", "经常:jīngcháng", "大臣:dàchén", "古代:gǔdài", "出现:chūxiàn", "里:lǐ", "忠心耿耿:zhōngxīngěnggěng", "历史:Lìshǐ", "的:de"),
        correctAnswer = "历史,剧,里,经常,出现,忠心耿耿,的,古代,大臣",
        audioToSpeak = "历史剧里经常出现忠心耿耿的古代大臣"
    )
)

val bab227Stage7Part2Exercises = listOf(
    Exercise(
        id = "u227_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大臣",
        targetPinyin = "dàchén",
        targetTranslation = "menteri (era kerajaan)",
        correctAnswer = "menteri (era kerajaan)",
        audioToSpeak = "大臣",
        pictureOptions = listOf(
            PictureOption("u227_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u227_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u227_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u227_s7_p2_opt1_1", "menteri (era kerajaan)", "", R.drawable.art_rel_uncle, true)
        )
    ),

    Exercise(
        id = "u227_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拜年",
        targetPinyin = "bàinián",
        targetTranslation = "mengucapkan selamat Tahun B.",
        correctAnswer = "mengucapkan selamat Tahun B.",
        audioToSpeak = "拜年",
        pictureOptions = listOf(
            PictureOption("u227_s7_p2_q2_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u227_s7_p2_q2_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u227_s7_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u227_s7_p2_q2_pc1_opt4", "mengucapkan selamat Tahun B.", "", R.drawable.art_trophy_celebration, true)
        )
    ),
    Exercise(
        id = "u227_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s7_p2_m2_1", "拜年", "bàinián", "mengucapkan selamat Tahun B."),
            MatchPairItem("u227_s7_p2_m2_2", "大臣", "dàchén", "menteri (era kerajaan)")
        )
    ),

    Exercise(
        id = "u227_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menteri (era kerajaan)",
        sentenceWithBlank = "大臣 (________)",
        targetHanzi = "大臣",
        targetPinyin = "dàchén",
        correctAnswer = "dachen",
        keyboardKeys = listOf("d", "a", "c", "h", "e", "n", "i", "o", "u", "g", "s", "t"),
        audioToSpeak = "大臣"
    ),

    Exercise(
        id = "u227_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 大家 习惯 在 微信 里 发 语音 拜年",
        targetPinyin = "Xiànzài dàjiā xíguàn zài Wēixìn lǐ fā yǔyīn bàinián",
        targetTranslation = "Sekarang semua biasa mengirim pesan suara ucapan Imlek di WeChat.",
        correctAnswer = "Sekarang semua biasa mengirim pesan suara ucapan Imlek di WeChat.",
        audioToSpeak = "现在大家习惯在微信里发语音拜年",
        options = listOf(
            "Sekarang semua biasa mengirim pesan suara ucapan Imlek di WeChat.",
            "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?",
            "Klinik spesialis gigi rumah sakit ini reputasinya sangat baik.",
            "Mie daging sapi kedai kecil ini rasanya sangat harum."
        )
    ),

    Exercise(
        id = "u227_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 位 贤明 的 大臣 深受 当时 百姓 爱戴",
        targetPinyin = "Zhè wèi xiánmíng de dàchén shēnshòu dāngshí bǎixìng àidài",
        targetTranslation = "Menteri bijaksana ini sangat dicintai rakyat pada masanya.",
        correctAnswer = "Menteri bijaksana ini sangat dicintai rakyat pada masanya.",
        illustrationRes = 0,
        audioToSpeak = "这位贤明的大臣深受当时百姓爱戴",
        options = listOf(
            "Menteri bijaksana ini sangat dicintai rakyat pada masanya.",
            "Hari pertama Imlek sekeluarga pergi bersilaturahmi ke kakek nenek.",
            "Dalam drama sejarah sering muncul menteri kuno yang setia.",
            "Sekarang semua biasa mengirim pesan suara ucapan Imlek di WeChat."
        )
    ),

    Exercise(
        id = "u227_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang semua biasa mengirim pesan suara ucapan Imlek di WeChat.",
        targetHanzi = "现在 大家 习惯 在 微信 里 发 语音 拜年",
        targetPinyin = "Xiànzài dàjiā xíguàn zài Wēixìn lǐ fā yǔyīn bàinián",
        wordChips = listOf("里:lǐ", "在:zài", "发:fā", "大家:dàjiā", "微信:Wēixìn", "习惯:xíguàn", "拜年:bàinián", "现在:Xiànzài", "语音:yǔyīn"),
        correctAnswer = "现在,大家,习惯,在,微信,里,发,语音,拜年",
        illustrationRes = 0,
        audioToSpeak = "现在大家习惯在微信里发语音拜年"
    ),

    Exercise(
        id = "u227_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menteri bijaksana ini sangat dicintai rakyat pada masanya.",
        targetHanzi = "这 位 贤明 的 大臣 深受 当时 百姓 爱戴",
        targetPinyin = "Zhè wèi xiánmíng de dàchén shēnshòu dāngshí bǎixìng àidài",
        wordChips = listOf("深受:shēnshòu", "百姓:bǎixìng", "这:Zhè", "的:de", "位:wèi", "大臣:dàchén", "当时:dāngshí", "贤明:xiánmíng", "爱戴:àidài"),
        correctAnswer = "这,位,贤明,的,大臣,深受,当时,百姓,爱戴",
        audioToSpeak = "这位贤明的大臣深受当时百姓爱戴"
    )
)
