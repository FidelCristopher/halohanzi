package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage5Part1Exercises = listOf(
    Exercise(
        id = "u173_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小于",
        targetPinyin = "xiǎoyú",
        targetTranslation = "kurang dari",
        correctAnswer = "kurang dari",
        audioToSpeak = "小于",
        pictureOptions = listOf(
            PictureOption("u173_s5_p1_opt1_1", "kurang dari", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u173_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u173_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u173_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u173_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演讲",
        targetPinyin = "yǎnjiǎng",
        targetTranslation = "pidato / ceramah",
        correctAnswer = "pidato / ceramah",
        audioToSpeak = "演讲",
        pictureOptions = listOf(
            PictureOption("u173_s5_p1_opt2_1", "pidato / ceramah", "", R.drawable.art_person_guru, true),
            PictureOption("u173_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u173_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u173_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u173_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s5_p1_m3_1", "小于", "xiǎoyú", "kurang dari"),
            MatchPairItem("u173_s5_p1_m3_2", "演讲", "yǎnjiǎng", "pidato / ceramah"),
            MatchPairItem("u173_s5_p1_m3_3", "影片", "yǐngpiàn", "film / rekaman video"),
            MatchPairItem("u173_s5_p1_m3_4", "影视", "yǐngshì", "perfilman & pertelevisian")
        )
    ),

    Exercise(
        id = "u173_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kurang dari",
        sentenceWithBlank = "小于 (________)",
        targetHanzi = "小于",
        targetPinyin = "xiǎoyú",
        correctAnswer = "xiaoyu",
        keyboardKeys = listOf("x", "i", "a", "o", "y", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "小于"
    ),

    Exercise(
        id = "u173_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pidato / ceramah",
        sentenceWithBlank = "演讲 (________)",
        targetHanzi = "演讲",
        targetPinyin = "yǎnjiǎng",
        correctAnswer = "yanjiang",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "演讲"
    ),

    Exercise(
        id = "u173_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "报名 参加 少儿 组 的 选手 年龄 必须 小于 十二 岁 。",
        targetPinyin = "Bàomíng cānjiā shào'ér zǔ de xuǎnshǒu niánlíng bìxū xiǎoyú shí'èr suì .",
        targetTranslation = "Peserta yang mendaftar kategori anak usianya harus kurang dari dua belas tahun.",
        correctAnswer = "Peserta yang mendaftar kategori anak usianya harus kurang dari dua belas tahun.",
        audioToSpeak = "报名参加少儿组的选手年龄必须小于十二岁。",
        options = listOf(
            "Peserta yang mendaftar kategori anak usianya harus kurang dari dua belas tahun.",
            "Pidatonya di panggung sangat menginspirasi para pelajar.",
            "Film pendek ini memenangkan penghargaan sutradara terbaik.",
            "Industri perfilman dan televisi berkembang pesat tahun ini."
        )
    ),

    Exercise(
        id = "u173_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 演讲 充满 激情 ， 赢得 了 全场 掌声 。",
        targetPinyin = "Tā de yǎnjiǎng chōngmǎn jīqíng , yíngdé le quánchǎng zhǎngshēng .",
        targetTranslation = "Pidatonya penuh semangat dan mendapat tepuk tangan seluruh hadirin.",
        correctAnswer = "Pidatonya penuh semangat dan mendapat tepuk tangan seluruh hadirin.",
        illustrationRes = 0,
        audioToSpeak = "他的演讲充满激情，赢得了全场掌声。",
        options = listOf(
            "Pidatonya penuh semangat dan mendapat tepuk tangan seluruh hadirin.",
            "Durasi video lomba tidak boleh kurang dari tiga menit.",
            "Film ini menceritakan persahabatan yang hangat.",
            "Banyak novel populer diadaptasi menjadi karya film dan televisi."
        )
    ),

    Exercise(
        id = "u173_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Biaya ini seharusnya kurang dari lima ratus yuan.",
        targetHanzi = "这 项 费用 应该 小于 五百 元 。",
        targetPinyin = "Zhè xiàng fèiyòng yīnggāi xiǎoyú wǔbǎi yuán .",
        wordChips = listOf("这:Zhè", "项:xiàng", "费用:fèiyòng", "应该:yīnggāi", "小于:xiǎoyú", "五百:wǔbǎi", "元:yuán", "。:."),
        correctAnswer = "这,项,费用,应该,小于,五百,元,。",
        illustrationRes = 0,
        audioToSpeak = "这项费用应该小于五百元。"
    ),

    Exercise(
        id = "u173_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi mempersiapkan pidato ini, ia berlatih selama beberapa hari.",
        targetHanzi = "为了 准备 这 次 演讲 ， 她 练习 了 好 几 天 。",
        targetPinyin = "Wèile zhǔnbèi zhè cì yǎnjiǎng , tā liànxí le hǎo jǐ tiān .",
        wordChips = listOf("为了:Wèile", "准备:zhǔnbèi", "这:zhè", "次:cì", "演讲:yǎnjiǎng", "，:,", "她:tā", "练习:liànxí", "了:le", "好:hǎo", "几:jǐ", "天:tiān", "。:."),
        correctAnswer = "为了,准备,这,次,演讲,，,她,练习,了,好,几,天,。",
        audioToSpeak = "为了准备这次演讲，她练习了好几天。"
    ),

    Exercise(
        id = "u173_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok sore di aula ada satu ceramah umum gratis.",
        targetHanzi = "明天 下午 礼堂 有 一 场 免费 的 公开 演讲 。",
        targetPinyin = "Míngtiān xiàwǔ lǐtáng yǒu yì chǎng miǎnfèi de gōngkāi yǎnjiǎng .",
        wordChips = listOf("明天:Míngtiān", "下午:xiàwǔ", "礼堂:lǐtáng", "有:yǒu", "一:yì", "场:chǎng", "免费:miǎnfèi", "的:de", "公开:gōngkāi", "演讲:yǎnjiǎng", "。:."),
        correctAnswer = "明天,下午,礼堂,有,一,场,免费,的,公开,演讲,。",
        audioToSpeak = "明天下午礼堂有一场免费的公开演讲。"
    )
)

val bab173Stage5Part2Exercises = listOf(
    Exercise(
        id = "u173_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影片",
        targetPinyin = "yǐngpiàn",
        targetTranslation = "film / rekaman video",
        correctAnswer = "film / rekaman video",
        audioToSpeak = "影片",
        pictureOptions = listOf(
            PictureOption("u173_s5_p2_opt1_1", "film / rekaman video", "", R.drawable.art_digi_camera, true),
            PictureOption("u173_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u173_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u173_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u173_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影视",
        targetPinyin = "yǐngshì",
        targetTranslation = "perfilman & pertelevisian",
        correctAnswer = "perfilman & pertelevisian",
        audioToSpeak = "影视",
        pictureOptions = listOf(
            PictureOption("u173_s5_p2_opt2_1", "perfilman & pertelevisian", "", R.drawable.art_digi_internet, true),
            PictureOption("u173_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u173_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u173_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u173_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s5_p2_m3_1", "小于", "xiǎoyú", "kurang dari"),
            MatchPairItem("u173_s5_p2_m3_2", "演讲", "yǎnjiǎng", "pidato / ceramah"),
            MatchPairItem("u173_s5_p2_m3_3", "影片", "yǐngpiàn", "film / rekaman video"),
            MatchPairItem("u173_s5_p2_m3_4", "影视", "yǐngshì", "perfilman & pertelevisian")
        )
    ),

    Exercise(
        id = "u173_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "film / rekaman video",
        sentenceWithBlank = "影片 (________)",
        targetHanzi = "影片",
        targetPinyin = "yǐngpiàn",
        correctAnswer = "yingpian",
        keyboardKeys = listOf("y", "i", "n", "g", "p", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "影片"
    ),

    Exercise(
        id = "u173_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perfilman & pertelevisian",
        sentenceWithBlank = "影视 (________)",
        targetHanzi = "影视",
        targetPinyin = "yǐngshì",
        correctAnswer = "yingshi",
        keyboardKeys = listOf("y", "i", "n", "g", "s", "h", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "影视"
    ),

    Exercise(
        id = "u173_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 纪录 影片 真实 地 展示 了 大自然 的 美丽 。",
        targetPinyin = "Zhè bù jìlù yǐngpiàn zhēnshí de zhǎnshì le dàzìrán de měilì .",
        targetTranslation = "Film dokumenter ini menampilkan keindahan alam secara nyata.",
        correctAnswer = "Film dokumenter ini menampilkan keindahan alam secara nyata.",
        audioToSpeak = "这部纪录影片真实地展示了大自然的美丽。",
        options = listOf(
            "Film dokumenter ini menampilkan keindahan alam secara nyata.",
            "Ia sudah bekerja di industri film dan televisi selama sepuluh tahun.",
            "Jumlah peserta di kelas ini kurang dari dua puluh orang.",
            "Pidato pembukaan berlangsung sekitar sepuluh menit."
        )
    ),

    Exercise(
        id = "u173_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 城市 建 了 一 个 很 大 的 影视 拍摄 基地 。",
        targetPinyin = "Zhè zuò chéngshì jiàn le yí ge hěn dà de yǐngshì pāishè jīdì .",
        targetTranslation = "Kota ini membangun sebuah lokasi syuting film dan televisi yang sangat besar.",
        correctAnswer = "Kota ini membangun sebuah lokasi syuting film dan televisi yang sangat besar.",
        illustrationRes = 0,
        audioToSpeak = "这座城市建了一个很大的影视拍摄基地。",
        options = listOf(
            "Kota ini membangun sebuah lokasi syuting film dan televisi yang sangat besar.",
            "Film baru ini akan mulai tayang di bioskop minggu depan.",
            "Tingkat kesalahan pada tes ini kurang dari satu persen.",
            "Saya terkesan dengan gaya pidatonya yang santai."
        )
    ),

    Exercise(
        id = "u173_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musik pengiring film ini sangat merdu.",
        targetHanzi = "这 部 影片 的 配乐 非常 动听 。",
        targetPinyin = "Zhè bù yǐngpiàn de pèiyuè fēicháng dòngtīng .",
        wordChips = listOf("这:Zhè", "部:bù", "影片:yǐngpiàn", "的:de", "配乐:pèiyuè", "非常:fēicháng", "动听:dòngtīng", "。:."),
        correctAnswer = "这,部,影片,的,配乐,非常,动听,。",
        illustrationRes = 0,
        audioToSpeak = "这部影片的配乐非常动听。"
    ),

    Exercise(
        id = "u173_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belakangan ini, kualitas karya film dan televisi dalam negeri semakin tinggi.",
        targetHanzi = "近年 来 ， 国产 影视 作品 的 质量 越 来 越 高 。",
        targetPinyin = "Jìnnián lái , guóchǎn yǐngshì zuòpǐn de zhìliàng yuè lái yuè gāo .",
        wordChips = listOf("近年:Jìnnián", "来:lái", "，:,", "国产:guóchǎn", "影视:yǐngshì", "作品:zuòpǐn", "的:de", "质量:zhìliàng", "越:yuè", "来:lái", "越:yuè", "高:gāo", "。:."),
        correctAnswer = "近年,来,，,国产,影视,作品,的,质量,越,来,越,高,。",
        audioToSpeak = "近年来，国产影视作品的质量越来越高。"
    ),

    Exercise(
        id = "u173_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya berencana akhir pekan ini pergi menonton film baru ini bersama teman.",
        targetHanzi = "我 打算 周末 和 朋友 一起 去 看 这 部 新 影片 。",
        targetPinyin = "Wǒ dǎsuàn zhōumò hé péngyou yìqǐ qù kàn zhè bù xīn yǐngpiàn .",
        wordChips = listOf("我:Wǒ", "打算:dǎsuàn", "周末:zhōumò", "和:hé", "朋友:péngyou", "一起:yìqǐ", "去:qù", "看:kàn", "这:zhè", "部:bù", "新:xīn", "影片:yǐngpiàn", "。:."),
        correctAnswer = "我,打算,周末,和,朋友,一起,去,看,这,部,新,影片,。",
        audioToSpeak = "我打算周末和朋友一起去看这部新影片。"
    )
)
