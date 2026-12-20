package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage2Part1Exercises = listOf(
    Exercise(
        id = "u89_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家具",
        targetPinyin = "jiājù",
        targetTranslation = "perabot / mebel",
        correctAnswer = "perabot / mebel",
        audioToSpeak = "家具",
        pictureOptions = listOf(
            PictureOption("u89_s2_p1_opt1_1", "perabot / mebel", "", R.drawable.art_fam_table, true),
            PictureOption("u89_s2_p1_opt1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u89_s2_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u89_s2_p1_opt1_4", "renang", "", R.drawable.art_sport_swim, false)
        )
    ),

    Exercise(
        id = "u89_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di ruang tamu rumah baru tertata satu set perabot kayu yang sederhana.",
        targetHanzi = "新家 客厅 里 摆 着 一 套 简约 木质 家具 。",
        targetPinyin = "Xīnjiā kètīng lǐ bǎi zhe yí tào jiǎnyuē mùzhì jiājù .",
        wordChips = listOf("新家:Xīnjiā", "客厅:kètīng", "里:lǐ", "摆:bǎi", "着:zhe", "一:yí", "套:tào", "简约:jiǎnyuē", "木质:mùzhì", "家具:jiājù", "。:."),
        correctAnswer = "新家,客厅,里,摆,着,一,套,简约,木质,家具,。",
        audioToSpeak = "新家客厅里摆着一套简约木质家具。"
    ),

    Exercise(
        id = "u89_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s2_p1_m3_1", "家具", "jiājù", "perabot / mebel"),
            MatchPairItem("u89_s2_p1_m3_2", "家庭", "jiātíng", "keluarga"),
            MatchPairItem("u89_s2_p1_m3_3", "家务", "jiāwù", "pekerjaan rumah"),
            MatchPairItem("u89_s2_p1_m3_4", "分担", "fēndān", "berbagi tugas")
        )
    ),

    Exercise(
        id = "u89_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perabot / mebel",
        sentenceWithBlank = "家具 (________)",
        targetHanzi = "家具",
        targetPinyin = "jiājù",
        correctAnswer = "jiaju",
        keyboardKeys = listOf("j", "i", "a", "u", "e", "o", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "家具"
    ),

    Exercise(
        id = "u89_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap anggota keluarga hendaknya bersama-sama berbagi pekerjaan rumah.",
        targetHanzi = "每个 家庭 成员 都 应该 一起 分担 家务 。",
        targetPinyin = "Měigè jiātíng chéngyuán dōu yīnggāi yìqǐ fēndān jiāwù .",
        wordChips = listOf("每个:Měigè", "家庭:jiātíng", "成员:chéngyuán", "都:dōu", "应该:yīnggāi", "一起:yìqǐ", "分担:fēndān", "家务:jiāwù", "。:."),
        correctAnswer = "每个,家庭,成员,都,应该,一起,分担,家务,。",
        illustrationRes = 0,
        audioToSpeak = "每个家庭成员都应该一起分担家务。"
    ),

    Exercise(
        id = "u89_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 去 商场 挑选 了 几 件 实用 的 新 家具 。",
        targetPinyin = "Zhōumò wǒmen qù shāngchǎng tiāoxuǎn le jǐ jiàn shíyòng de xīn jiājù .",
        targetTranslation = "Akhir pekan kami pergi ke mal memilih beberapa perabot baru yang praktis.",
        correctAnswer = "Zhōumò wǒmen qù shāngchǎng tiāoxuǎn le jǐ jiàn shíyòng de xīn jiājù .\n周末 我们 去 商场 挑选 了 几 件 实用 的 新 家具 。",
        options = listOf(
            "Zhōumò wǒmen qù shāngchǎng tiāoxuǎn le jǐ jiàn shíyòng de xīn jiājù .\n周末 我们 去 商场 挑选 了 几 件 实用 的 新 家具 。",
            "Zhè běn lìshǐ shū jièshào le gǔdài de jiànzhù yìshù .\n这 本 历史 书 介绍 了 古代 的 建筑 艺术 。",
            "Wǒ zài túshūguǎn jiè le sān běn hànyǔ yuèdú kèběn .\n我 在 图书馆 借 了 三 本 汉语 阅读 课本 。"
        ),
        audioToSpeak = "周末我们去商场挑选了几件实用的新家具。"
    ),

    Exercise(
        id = "u89_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家庭",
        targetPinyin = "jiātíng",
        targetTranslation = "keluarga",
        correctAnswer = "keluarga",
        audioToSpeak = "家庭",
        pictureOptions = listOf(
            PictureOption("u89_s2_p1_opt7_1", "keluarga", "", R.drawable.art_fam_home, true),
            PictureOption("u89_s2_p1_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u89_s2_p1_opt7_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u89_s2_p1_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u89_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluarga",
        sentenceWithBlank = "家庭 (________)",
        targetHanzi = "家庭",
        targetPinyin = "jiātíng",
        correctAnswer = "jiating",
        keyboardKeys = listOf("j", "i", "a", "t", "n", "g", "e", "o", "u", "b", "c", "h"),
        audioToSpeak = "家庭"
    ),

    Exercise(
        id = "u89_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suasana keluarga yang harmonis membuat setiap orang merasa hangat.",
        targetHanzi = "和谐 幸福 的 家庭 让 人 感到 非常 温暖 。",
        targetPinyin = "Héxié xìngfú de jiātíng ràng rén gǎndào fēicháng wēnnuǎn .",
        wordChips = listOf("和谐:Héxié", "幸福:xìngfú", "的:de", "家庭:jiātíng", "让:ràng", "人:rén", "感到:gǎndào", "非常:fēicháng", "温暖:wēnnuǎn", "。:."),
        correctAnswer = "和谐,幸福,的,家庭,让,人,感到,非常,温暖,。",
        audioToSpeak = "和谐幸福的家庭让人感到非常温暖。"
    ),

    Exercise(
        id = "u89_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s2_p1_m10_1", "家具", "jiājù", "mebel rumah"),
            MatchPairItem("u89_s2_p1_m10_2", "家庭", "jiātíng", "rumah tangga"),
            MatchPairItem("u89_s2_p1_m10_3", "实用", "shíyòng", "praktis dipakai"),
            MatchPairItem("u89_s2_p1_m10_4", "和谐", "héxié", "harmonis")
        )
    )
)

val bab89Stage2Part2Exercises = listOf(
    Exercise(
        id = "u89_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "镜子",
        targetPinyin = "jìngzi",
        targetTranslation = "cermin",
        correctAnswer = "cermin",
        audioToSpeak = "镜子",
        pictureOptions = listOf(
            PictureOption("u89_s2_p2_opt1_1", "cermin", "", R.drawable.art_body_face, true),
            PictureOption("u89_s2_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u89_s2_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u89_s2_p2_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u89_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dinding kamar mandi tergantung sebuah cermin bulat yang bersih.",
        targetHanzi = "洗手间 墙 上 挂 着 一 面 圆 镜子 。",
        targetPinyin = "Xǐshǒujiān qiáng shàng guà zhe yí miàn yuán jìngzi .",
        wordChips = listOf("洗手间:Xǐshǒujiān", "墙:qiáng", "上:shàng", "挂:guà", "着:zhe", "一:yí", "面:miàn", "圆:yuán", "镜子:jìngzi", "。:."),
        correctAnswer = "洗手间,墙,上,挂,着,一,面,圆,镜子,。",
        audioToSpeak = "洗手间墙上挂着一面圆镜子。"
    ),

    Exercise(
        id = "u89_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s2_p2_m3_1", "镜子", "jìngzi", "cermin"),
            MatchPairItem("u89_s2_p2_m3_2", "举办", "jǔbàn", "menyelenggarakan"),
            MatchPairItem("u89_s2_p2_m3_3", "聚会", "jùhuì", "acara kumpul"),
            MatchPairItem("u89_s2_p2_m3_4", "洗手间", "xǐshǒujiān", "kamar mandi")
        )
    ),

    Exercise(
        id = "u89_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cermin",
        sentenceWithBlank = "镜子 (________)",
        targetHanzi = "镜子",
        targetPinyin = "jìngzi",
        correctAnswer = "jingzi",
        keyboardKeys = listOf("j", "i", "n", "g", "z", "a", "e", "o", "u", "b", "c", "h"),
        audioToSpeak = "镜子"
    ),

    Exercise(
        id = "u89_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan ini kami berencana mengadakan acara kumpul keluarga di rumah.",
        targetHanzi = "这个 周末 我们 打算 在 家 举办 家庭 聚会 。",
        targetPinyin = "Zhège zhōumò wǒmen dǎsuàn zài jiā jǔbàn jiātíng jùhuì .",
        wordChips = listOf("这个:Zhège", "周末:zhōumò", "我们:wǒmen", "打算:dǎsuàn", "在:zài", "家:jiā", "举办:jǔbàn", "家庭:jiātíng", "聚会:jùhuì", "。:."),
        correctAnswer = "这个,周末,我们,打算,在,家,举办,家庭,聚会,。",
        illustrationRes = 0,
        audioToSpeak = "这个周末我们打算在家举办家庭聚会。"
    ),

    Exercise(
        id = "u89_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 前 对 着 镜子 整理 一下 衣服 和 头发 。",
        targetPinyin = "Chūmén qián duì zhe jìngzi zhěnglǐ yíxià yīfu hé tóufa .",
        targetTranslation = "Sebelum keluar rumah rapikan pakaian dan rambut di depan cermin.",
        correctAnswer = "Chūmén qián duì zhe jìngzi zhěnglǐ yíxià yīfu hé tóufa .\n出门 前 对 着 镜子 整理 一下 衣服 和 头发 。",
        options = listOf(
            "Chūmén qián duì zhe jìngzi zhěnglǐ yíxià yīfu hé tóufa .\n出门 前 对 着 镜子 整理 一下 衣服 和 头发 。",
            "Zhè běn xiǎoshuō de gùshi qíngjié fēicháng gǎnrén dòngtīng .\n这 本 小说 的 故事 情节 非常 感人 动听 。",
            "Míngtiān xiàwǔ wǒmen qù shāngchǎng mǎi xīn yīfu hé xiézi .\n明天 下午 我们 去 商场 买 新 衣服 和 鞋子 。"
        ),
        audioToSpeak = "出门前对着镜子整理一下衣服和头发。"
    ),

    Exercise(
        id = "u89_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举办",
        targetPinyin = "jǔbàn",
        targetTranslation = "menyelenggarakan",
        correctAnswer = "menyelenggarakan",
        audioToSpeak = "举办",
        pictureOptions = listOf(
            PictureOption("u89_s2_p2_opt7_1", "menyelenggarakan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u89_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u89_s2_p2_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u89_s2_p2_opt7_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u89_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelenggarakan",
        sentenceWithBlank = "举办 (________)",
        targetHanzi = "举办",
        targetPinyin = "jǔbàn",
        correctAnswer = "juban",
        keyboardKeys = listOf("j", "u", "b", "a", "n", "e", "i", "o", "g", "c", "d", "h"),
        audioToSpeak = "举办"
    ),

    Exercise(
        id = "u89_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komunitas warga minggu ini menyelenggarakan kegiatan bersih-bersih lingkungan.",
        targetHanzi = "社区 这周 举办 了 一次 环保 清洁 活动 。",
        targetPinyin = "Shèqū zhèzhōu jǔbàn le yícì huánbǎo qīngjié huódòng .",
        wordChips = listOf("社区:Shèqū", "这周:zhèzhōu", "举办:jǔbàn", "了:le", "一次:yícì", "环保:huánbǎo", "清洁:qīngjié", "活动:huódòng", "。:."),
        correctAnswer = "社区,这周,举办,了,一次,环保,清洁,活动,。",
        audioToSpeak = "社区这周举办了一次环保清洁活动。"
    ),

    Exercise(
        id = "u89_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s2_p2_m10_1", "镜子", "jìngzi", "kaca cermin"),
            MatchPairItem("u89_s2_p2_m10_2", "举办", "jǔbàn", "mengadakan acara"),
            MatchPairItem("u89_s2_p2_m10_3", "清洁", "qīngjié", "kebersihan"),
            MatchPairItem("u89_s2_p2_m10_4", "面", "miàn", "satuan cermin")
        )
    )
)
