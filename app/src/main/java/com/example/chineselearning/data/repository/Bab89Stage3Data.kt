package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage3Part1Exercises = listOf(
    Exercise(
        id = "u89_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "垃圾",
        targetPinyin = "lājī",
        targetTranslation = "sampah",
        correctAnswer = "sampah",
        audioToSpeak = "垃圾",
        pictureOptions = listOf(
            PictureOption("u89_s3_p1_opt1_1", "sampah", "", R.drawable.art_clean_bath, true),
            PictureOption("u89_s3_p1_opt1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u89_s3_p1_opt1_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u89_s3_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u89_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong pilah sampah lalu buang ke dalam tempat sampah yang sesuai.",
        targetHanzi = "请 把 垃圾 分类 后 放进 对应 的 桶 里 。",
        targetPinyin = "Qǐng bǎ lājī fēnlèi hòu fàngjìn duìyìng de tǒng lǐ .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "垃圾:lājī", "分类:fēnlèi", "后:hòu", "放进:fàngjìn", "对应:duìyìng", "的:de", "桶:tǒng", "里:lǐ", "。:."),
        correctAnswer = "请,把,垃圾,分类,后,放进,对应,的,桶,里,。",
        audioToSpeak = "请把垃圾分类后放进对应的桶里。"
    ),

    Exercise(
        id = "u89_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s3_p1_m3_1", "垃圾", "lājī", "sampah"),
            MatchPairItem("u89_s3_p1_m3_2", "老家", "lǎojiā", "kampung halaman"),
            MatchPairItem("u89_s3_p1_m3_3", "垃圾桶", "lājītǒng", "tempat sampah"),
            MatchPairItem("u89_s3_p1_m3_4", "扔", "rēng", "membuang")
        )
    ),

    Exercise(
        id = "u89_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sampah",
        sentenceWithBlank = "垃圾 (________)",
        targetHanzi = "垃圾",
        targetPinyin = "lājī",
        correctAnswer = "laji",
        keyboardKeys = listOf("l", "a", "j", "i", "e", "o", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "垃圾"
    ),

    Exercise(
        id = "u89_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap Tahun Baru Imlek kami sekeluarga pulang ke kampung halaman menemui kakek nenek.",
        targetHanzi = "每年 春节 我们 全家 都 回 老家 看望 爷爷 奶奶 。",
        targetPinyin = "Měinián chūnjié wǒmen quánjiā dōu huí lǎojiā kànwàng yéye nǎinai .",
        wordChips = listOf("每年:Měinián", "春节:chūnjié", "我们:wǒmen", "全家:quánjiā", "都:dōu", "回:huí", "老家:lǎojiā", "看望:kànwàng", "爷爷:yéye", "奶奶:nǎinai", "。:."),
        correctAnswer = "每年,春节,我们,全家,都,回,老家,看望,爷爷,奶奶,。",
        illustrationRes = 0,
        audioToSpeak = "每年春节我们全家都回老家看望爷爷奶奶。"
    ),

    Exercise(
        id = "u89_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 晚上 散步 时 ， 我 顺便 把 垃圾 扔 掉 。",
        targetPinyin = "Měitiān wǎnshang sànbù shí , wǒ shùnbiàn bǎ lājī rēng diào .",
        targetTranslation = "Setiap malam saat jalan santai, saya sekalian membuang sampah.",
        correctAnswer = "Měitiān wǎnshang sànbù shí , wǒ shùnbiàn bǎ lājī rēng diào .\n每天 晚上 散步 时 ， 我 顺便 把 垃圾 扔 掉 。",
        options = listOf(
            "Měitiān wǎnshang sànbù shí , wǒ shùnbiàn bǎ lājī rēng diào .\n每天 晚上 散步 时 ， 我 顺便 把 垃圾 扔 掉 。",
            "Gēge měi gè xīngqītiān dōu qù túshūguǎn kàn shū .\n哥哥 每 个 星期天 都 去 图书馆 看 书 。",
            "Zhè jiàn chènshān de miànliào fēicháng shūfu tòuqì .\n这 件 衬衫 的 面料 非常 舒服 透气 。"
        ),
        audioToSpeak = "每天晚上散步时，我顺便把垃圾扔掉。"
    ),

    Exercise(
        id = "u89_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老家",
        targetPinyin = "lǎojiā",
        targetTranslation = "kampung halaman",
        correctAnswer = "kampung halaman",
        audioToSpeak = "老家",
        pictureOptions = listOf(
            PictureOption("u89_s3_p1_opt7_1", "kampung halaman", "", R.drawable.art_fam_home, true),
            PictureOption("u89_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u89_s3_p1_opt7_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u89_s3_p1_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u89_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kampung halaman",
        sentenceWithBlank = "老家 (________)",
        targetHanzi = "老家",
        targetPinyin = "lǎojiā",
        correctAnswer = "laojia",
        keyboardKeys = listOf("l", "a", "o", "j", "i", "e", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "老家"
    ),

    Exercise(
        id = "u89_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rumah lama di kampung halaman saya punya halaman yang sangat luas.",
        targetHanzi = "我 老家 的 房子 有 一个 很 大 的 院子 。",
        targetPinyin = "Wǒ lǎojiā de fángzi yǒu yígè hěn dà de yuànzi .",
        wordChips = listOf("我:Wǒ", "老家:lǎojiā", "的:de", "房子:fángzi", "有:yǒu", "一个:yígè", "很:hěn", "大:dà", "的:de", "院子:yuànzi", "。:."),
        correctAnswer = "我,老家,的,房子,有,一个,很,大,的,院子,。",
        audioToSpeak = "我老家的房子有一个很大的院子。"
    ),

    Exercise(
        id = "u89_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s3_p1_m10_1", "垃圾", "lājī", "sampah rumah"),
            MatchPairItem("u89_s3_p1_m10_2", "老家", "lǎojiā", "tanah kelahiran"),
            MatchPairItem("u89_s3_p1_m10_3", "看望", "kànwàng", "menjenguk"),
            MatchPairItem("u89_s3_p1_m10_4", "顺便", "shùnbiàn", "sekalian")
        )
    )
)

val bab89Stage3Part2Exercises = listOf(
    Exercise(
        id = "u89_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乱",
        targetPinyin = "luàn",
        targetTranslation = "berantakan",
        correctAnswer = "berantakan",
        audioToSpeak = "乱",
        pictureOptions = listOf(
            PictureOption("u89_s3_p2_opt1_1", "berantakan", "", R.drawable.art_fam_room, true),
            PictureOption("u89_s3_p2_opt1_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u89_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u89_s3_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u89_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meja belajar terlalu berantakan, ayo cepat kita rapikan bersama.",
        targetHanzi = "书桌 上 太 乱 了 ， 赶紧 收拾 整齐 吧 。",
        targetPinyin = "Shūzhuō shàng tài luàn le , gǎnjǐn shōushi zhěngqí ba .",
        wordChips = listOf("书桌:Shūzhuō", "上:shàng", "太:tài", "乱:luàn", "了:le", "，:,", "赶紧:gǎnjǐn", "收拾:shōushi", "整齐:zhěngqí", "吧:ba", "。:."),
        correctAnswer = "书桌,上,太,乱,了,，,赶紧,收拾,整齐,吧,。",
        audioToSpeak = "书桌上太乱了，赶紧收拾整齐吧。"
    ),

    Exercise(
        id = "u89_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s3_p2_m3_1", "乱", "luàn", "berantakan / kacau"),
            MatchPairItem("u89_s3_p2_m3_2", "毛巾", "máojīn", "handuk"),
            MatchPairItem("u89_s3_p2_m3_3", "条", "tiáo", "satuan handuk"),
            MatchPairItem("u89_s3_p2_m3_4", "晾干", "liànggān", "menjemur kering")
        )
    ),

    Exercise(
        id = "u89_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berantakan",
        sentenceWithBlank = "乱 (________)",
        targetHanzi = "乱",
        targetPinyin = "luàn",
        correctAnswer = "luan",
        keyboardKeys = listOf("l", "u", "a", "n", "e", "i", "o", "g", "b", "c", "d", "h"),
        audioToSpeak = "乱"
    ),

    Exercise(
        id = "u89_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah cuci muka, gantung handuk basah di balkon agar cepat kering.",
        targetHanzi = "洗完 脸 后 ， 把 湿 毛巾 挂 在 阳台 晾干 。",
        targetPinyin = "Xǐwán liǎn hòu , bǎ shī máojīn guà zài yángtái liànggān .",
        wordChips = listOf("洗完:Xǐwán", "脸:liǎn", "后:hòu", "，:,", "把:bǎ", "湿:shī", "毛巾:máojīn", "挂:guà", "在:zài", "阳台:yángtái", "晾干:liànggān", "。:."),
        correctAnswer = "洗完,脸,后,，,把,湿,毛巾,挂,在,阳台,晾干,。",
        illustrationRes = 0,
        audioToSpeak = "洗完脸后，把湿毛巾挂在阳台晾干。"
    ),

    Exercise(
        id = "u89_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "衣服 不要 乱 放 ， 请 把 它们 叠 整齐 收 好 。",
        targetPinyin = "Yīfu búyào luàn fàng , qǐng bǎ tāmen dié zhěngqí shōu hǎo .",
        targetTranslation = "Pakaian jangan ditaruh sembarangan, tolong lipat rapi dan simpan baik-baik.",
        correctAnswer = "Yīfu búyào luàn fàng , qǐng bǎ tāmen dié zhěngqí shōu hǎo .\n衣服 不要 乱 放 ， 请 把 它们 叠 整齐 收 好 。",
        options = listOf(
            "Yīfu búyào luàn fàng , qǐng bǎ tāmen dié zhěngqí shōu hǎo .\n衣服 不要 乱 放 ， 请 把 它们 叠 整齐 收 好 。",
            "Māma zài yángtái shàng zhòng le hěnduō piàoliang huā .\n妈妈 在 阳台 上 种 了 很多 漂亮 花 。",
            "Zuótiān xiàwǔ wǒ hé péngyou qù shūdiàn mǎi xīn cídiǎn .\n昨天 下午 我 和 朋友 去 书店 买 新 词典 。"
        ),
        audioToSpeak = "衣服不要乱放，请把它们叠整齐收好。"
    ),

    Exercise(
        id = "u89_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛巾",
        targetPinyin = "máojīn",
        targetTranslation = "handuk",
        correctAnswer = "handuk",
        audioToSpeak = "毛巾",
        pictureOptions = listOf(
            PictureOption("u89_s3_p2_opt7_1", "handuk", "", R.drawable.art_clean_bath, true),
            PictureOption("u89_s3_p2_opt7_2", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u89_s3_p2_opt7_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u89_s3_p2_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u89_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "handuk",
        sentenceWithBlank = "毛巾 (________)",
        targetHanzi = "毛巾",
        targetPinyin = "máojīn",
        correctAnswer = "maojin",
        keyboardKeys = listOf("m", "a", "o", "j", "i", "n", "e", "u", "g", "b", "c", "h"),
        audioToSpeak = "毛巾"
    ),

    Exercise(
        id = "u89_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya baru membeli dua helai handuk katun yang sangat lembut di supermarket.",
        targetHanzi = "我 在 超市 买 了 两 条 柔软 的 纯棉 毛巾 。",
        targetPinyin = "Wǒ zài chāoshì mǎi le liǎng tiáo róuruǎn de chúnmián máojīn .",
        wordChips = listOf("我:Wǒ", "在:zài", "超市:chāoshì", "买:mǎi", "了:le", "两:liǎng", "条:tiáo", "柔软:róuruǎn", "的:de", "纯棉:chúnmián", "毛巾:máojīn", "。:."),
        correctAnswer = "我,在,超市,买,了,两,条,柔软,的,纯棉,毛巾,。",
        audioToSpeak = "我在超市买了两条柔软的纯棉毛巾。"
    ),

    Exercise(
        id = "u89_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s3_p2_m10_1", "乱", "luàn", "sembarangan / kacau"),
            MatchPairItem("u89_s3_p2_m10_2", "毛巾", "máojīn", "handuk mandi"),
            MatchPairItem("u89_s3_p2_m10_3", "叠", "dié", "melipat pakaian"),
            MatchPairItem("u89_s3_p2_m10_4", "柔软", "róuruǎn", "lembut / empuk")
        )
    )
)
