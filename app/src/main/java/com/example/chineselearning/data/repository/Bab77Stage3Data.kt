package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 77: Perangkat Pintar, Komputer & Data - STAGE 3
// =========================================================================

val bab77Stage3Part1Exercises = listOf(
    Exercise(
        id = "u77_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活泼",
        targetPinyin = "huópō",
        targetTranslation = "lincah / ceria",
        correctAnswer = "lincah / ceria",
        audioToSpeak = "活泼",
        pictureOptions = listOf(
            PictureOption("u77_s3_p1_opt1_1", "lincah / ceria", "", R.drawable.art_child_girl, true),
            PictureOption("u77_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u77_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u77_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u77_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gaya desain antarmuka aplikasi anak-anak ini sangat ceria dan penuh warna.",
        targetHanzi = "这款 儿童 应用 的 界面 风格 十分 活泼 可爱",
        targetPinyin = "Zhèkuǎn értóng yìngyòng de jièmiàn fēnggé shífēn huópō kě'ài",
        wordChips = listOf("这款:Zhèkuǎn", "儿童:értóng", "应用:yìngyòng", "的:de", "界面:jièmiàn", "风格:fēnggé", "十分:shífēn", "活泼:huópō", "可爱:kě'ài"),
        correctAnswer = "这款,儿童,应用,的,界面,风格,十分,活泼,可爱",
        audioToSpeak = "这款儿童应用的界面风格十分活泼可爱。"
    ),

    Exercise(
        id = "u77_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s3_p1_m3_1", "活泼", "huópō", "lincah / ceria"),
            MatchPairItem("u77_s3_p1_m3_2", "开玩笑", "kāi wánxiào", "bercanda / bergurau"),
            MatchPairItem("u77_s3_p1_m3_3", "界面", "jièmiàn", "antarmuka layar"),
            MatchPairItem("u77_s3_p1_m3_4", "严肃", "yánsù", "serius")
        )
    ),

    Exercise(
        id = "u77_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lincah / ceria",
        sentenceWithBlank = "活泼 (________)",
        targetHanzi = "活泼",
        targetPinyin = "huópō",
        correctAnswer = "huopo",
        keyboardKeys = listOf("h", "u", "o", "p", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "活泼"
    ),

    Exercise(
        id = "u77_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tenang saja, dia hanya bercanda denganmu, jangan dianggap serius.",
        targetHanzi = "别 紧张 他 只是 跟 你 开玩笑 而已",
        targetPinyin = "Bié jǐnzhāng tā zhǐshì gēn nǐ kāiwánxiào éryǐ",
        wordChips = listOf("别:Bié", "紧张:jǐnzhāng", "他:tā", "只是:zhǐshì", "跟:gēn", "你:nǐ", "开玩笑:kāiwánxiào", "而已:éryǐ"),
        correctAnswer = "别,紧张,他,只是,跟,你,开玩笑,而已",
        illustrationRes = 0,
        audioToSpeak = "别紧张，他只是跟你开玩笑而已。"
    ),

    Exercise(
        id = "u77_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 团队 氛围 轻松 ， 大家 经常 互相 开玩笑 。",
        targetPinyin = "Wǒmen tuánduì fēnwéi qīngsōng , dàjiā jīngcháng hùxiāng kāiwánxiào .",
        targetTranslation = "Suasana tim teknologi kami santai dan rekan-rekan sering bercanda akrab.",
        correctAnswer = "Wǒmen tuánduì fēnwéi qīngsōng , dàjiā jīngcháng hùxiāng kāiwánxiào .\n我们 团队 氛围 轻松 ， 大家 经常 互相 开玩笑 。",
        options = listOf(
            "Wǒmen tuánduì fēnwéi qīngsōng , dàjiā jīngcháng hùxiāng kāiwánxiào .\n我们 团队 氛围 轻松 ， 大家 经常 互相 开玩笑 。",
            "Wǒmen xuéxiào shítáng kuānchǎng , fàncài měitiān gēnghuàn xīn kǒuwèi .\n我们 学校 食堂 宽敞 ， 饭菜 每天 更换 新 口味 。",
            "Wǒmen jiāxiāng dōngtiān hěnlěng , jīngcháng huì xià émáo dàxuě .\n我们 家乡 冬天 很冷 ， 经常 会 下 鹅毛 大雪 。"
        ),
        audioToSpeak = "我们团队氛围轻松，大家经常互相开玩笑。"
    ),

    Exercise(
        id = "u77_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开玩笑",
        targetPinyin = "kāi wánxiào",
        targetTranslation = "bercanda / bergurau",
        correctAnswer = "bercanda / bergurau",
        audioToSpeak = "开玩笑",
        pictureOptions = listOf(
            PictureOption("u77_s3_p1_opt7_1", "bercanda / bergurau", "", R.drawable.art_two_friends, true),
            PictureOption("u77_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u77_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u77_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u77_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bercanda / bergurau",
        sentenceWithBlank = "开玩笑 (________)",
        targetHanzi = "开玩笑",
        targetPinyin = "kāi wánxiào",
        correctAnswer = "kaiwanxiao",
        keyboardKeys = listOf("k", "a", "i", "w", "n", "x", "o", "e", "u", "b", "d", "g"),
        audioToSpeak = "开玩笑"
    ),

    Exercise(
        id = "u77_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuannya bersifat ceria dan sangat disukai teman sekelas.",
        targetHanzi = "她 的 妹妹 性格 活泼 开朗 很 受 欢迎",
        targetPinyin = "Tā de mèimei xìnggé huópō kāilǎng hěn shòu huānyíng",
        wordChips = listOf("她:Tā", "的:de", "妹妹:mèimei", "性格:xìnggé", "活泼:huópō", "开朗:kāilǎng", "很:hěn", "受:shòu", "欢迎:huānyíng"),
        correctAnswer = "她,的,妹妹,性格,活泼,开朗,很,受,欢迎",
        audioToSpeak = "她的妹妹性格活泼开朗，很受欢迎。"
    ),

    Exercise(
        id = "u77_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s3_p1_m10_1", "活泼", "huópō", "lincah / ceria"),
            MatchPairItem("u77_s3_p1_m10_2", "开玩笑", "kāi wánxiào", "bercanda"),
            MatchPairItem("u77_s3_p1_m10_3", "性格", "xìnggé", "sifat / karakter"),
            MatchPairItem("u77_s3_p1_m10_4", "可爱", "kě'ài", "lucu / menggemaskan")
        )
    )
)

val bab77Stage3Part2Exercises = listOf(
    Exercise(
        id = "u77_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "例如",
        targetPinyin = "lìrú",
        targetTranslation = "misalnya / contohnya",
        correctAnswer = "misalnya / contohnya",
        audioToSpeak = "例如",
        pictureOptions = listOf(
            PictureOption("u77_s3_p2_opt1_1", "misalnya / contohnya", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u77_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u77_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u77_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u77_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perangkat pintar banyak membantu hidup kita, misalnya ponsel dan jam pintar.",
        targetHanzi = "智能 设备 很 多 例如 手机 和 智能 手表",
        targetPinyin = "Zhìnéng shèbèi hěn duō lìrú shǒujī hé zhìnéng shǒubiǎo",
        wordChips = listOf("智能:Zhìnéng", "设备:shèbèi", "很:hěn", "多:duō", "例如:lìrú", "手机:shǒujī", "和:hé", "智能:zhìnéng", "手表:shǒubiǎo"),
        correctAnswer = "智能,设备,很,多,例如,手机,和,智能,手表",
        audioToSpeak = "智能设备很多，例如手机和智能手表。"
    ),

    Exercise(
        id = "u77_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s3_p2_m3_1", "例如", "lìrú", "misalnya / contohnya"),
            MatchPairItem("u77_s3_p2_m3_2", "例子", "lìzi", "contoh / teladan"),
            MatchPairItem("u77_s3_p2_m3_3", "手表", "shǒubiǎo", "jam tangan"),
            MatchPairItem("u77_s3_p2_m3_4", "生动", "shēngdòng", "hidup / jelas")
        )
    ),

    Exercise(
        id = "u77_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "misalnya / contohnya",
        sentenceWithBlank = "例如 (________)",
        targetHanzi = "例如",
        targetPinyin = "lìrú",
        correctAnswer = "liru",
        keyboardKeys = listOf("l", "i", "r", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "例如"
    ),

    Exercise(
        id = "u77_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memberikan sebuah contoh konkret untuk menjelaskan cara kerja data.",
        targetHanzi = "老师 用 一个 生动 的 例子 解释 数据 原理",
        targetPinyin = "Lǎoshī yòng yíge shēngdòng de lìzi jiěshì shùjù yuánlǐ",
        wordChips = listOf("老师:Lǎoshī", "用:yòng", "一个:yíge", "生动:shēngdòng", "的:de", "例子:lìzi", "解释:jiěshì", "数据:shùjù", "原理:yuánlǐ"),
        correctAnswer = "老师,用,一个,生动,的,例子,解释,数据,原理",
        illustrationRes = 0,
        audioToSpeak = "老师用一个生动的例子解释数据原理。"
    ),

    Exercise(
        id = "u77_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 成功 是 坚持 不懈 最 好 的 例子 。",
        targetPinyin = "Tā de chénggōng shì jiānchí búxiè zuì hǎo de lìzi .",
        targetTranslation = "Kisah kesuksesannya adalah contoh teladan paling nyata dari ketekunan.",
        correctAnswer = "Tā de chénggōng shì jiānchí búxiè zuì hǎo de lìzi .\n她 的 成功 是 坚持 不懈 最 好 的 例子 。",
        options = listOf(
            "Tā de chénggōng shì jiānchí búxiè zuì hǎo de lìzi .\n她 的 成功 是 坚持 不懈 最 好 的 例子 。",
            "Jīntiān de tiānqì shì shìhé jiāoyóu zuì bàng de rìzi .\n今天 的 天气 是 适合 郊游 最 棒 的 日子 。",
            "Zhèjiā de shūdiàn shì fùjìn jūmín zuì ài de dìfang .\n这家 的 书店 是 附近 居民 最 爱 的 地方 。"
        ),
        audioToSpeak = "她的成功是坚持不懈最好的例子。"
    ),

    Exercise(
        id = "u77_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "例子",
        targetPinyin = "lìzi",
        targetTranslation = "contoh / teladan",
        correctAnswer = "contoh / teladan",
        audioToSpeak = "例子",
        pictureOptions = listOf(
            PictureOption("u77_s3_p2_opt7_1", "contoh / teladan", "", R.drawable.art_person_guru, true),
            PictureOption("u77_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u77_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u77_s3_p2_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u77_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "contoh / teladan",
        sentenceWithBlank = "例子 (________)",
        targetHanzi = "例子",
        targetPinyin = "lìzi",
        correctAnswer = "lizi",
        keyboardKeys = listOf("l", "i", "z", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "例子"
    ),

    Exercise(
        id = "u77_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak layanan daring memudahkan kita, misalnya pesan tiket dan bayar tagihan.",
        targetHanzi = "网上 能 办 很多 事 例如 订票 和 交费",
        targetPinyin = "Wǎngshang néng bàn hěnduō shì lìrú dìngpiào hé jiāofèi",
        wordChips = listOf("网上:Wǎngshang", "能:néng", "办:bàn", "很多:hěnduō", "事:shì", "例如:lìrú", "订票:dìngpiào", "和:hé", "交费:jiāofèi"),
        correctAnswer = "网上,能,办,很多,事,例如,订票,和,交费",
        audioToSpeak = "网上能办很多事，例如订票和交费。"
    ),

    Exercise(
        id = "u77_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s3_p2_m10_1", "活泼", "huópō", "lincah / ceria"),
            MatchPairItem("u77_s3_p2_m10_2", "开玩笑", "kāi wánxiào", "bercanda"),
            MatchPairItem("u77_s3_p2_m10_3", "例如", "lìrú", "misalnya"),
            MatchPairItem("u77_s3_p2_m10_4", "例子", "lìzi", "contoh")
        )
    )
)
