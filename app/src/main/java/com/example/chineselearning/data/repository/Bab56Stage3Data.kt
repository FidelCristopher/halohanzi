package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage3Part1Exercises = listOf(
    Exercise(
        id = "u56_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家长",
        targetPinyin = "jiāzhǎng",
        targetTranslation = "orang tua",
        correctAnswer = "orang tua",
        audioToSpeak = "家长",
        pictureOptions = listOf(
            PictureOption("u56_s3_p1_opt1_1", "orang tua", "", R.drawable.art_fam_home, true),
            PictureOption("u56_s3_p1_opt1_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u56_s3_p1_opt1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u56_s3_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u56_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah mengundang para orang tua menghadiri rapat hari Jumat.",
        targetHanzi = "学校 邀请 家长 星期五 参加 家长会",
        targetPinyin = "Xuéxiào yāoqǐng jiāzhǎng xīngqīwǔ cānjiā jiāzhǎnghuì",
        wordChips = listOf("学校:Xuéxiào", "邀请:yāoqǐng", "家长:jiāzhǎng", "星期五:xīngqīwǔ", "参加:cānjiā", "家长会:jiāzhǎnghuì"),
        correctAnswer = "学校,邀请,家长,星期五,参加,家长会",
        audioToSpeak = "学校邀请家长星期五参加家长会。"
    ),

    Exercise(
        id = "u56_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s3_p1_m3_1", "家长", "jiāzhǎng", "orang tua / wali"),
            MatchPairItem("u56_s3_p1_m3_2", "母女", "mǔnǚ", "ibu dan putri"),
            MatchPairItem("u56_s3_p1_m3_3", "邀请", "yāoqǐng", "mengundang"),
            MatchPairItem("u56_s3_p1_m3_4", "逛街", "guàngjiē", "jalan-jalan belanja")
        )
    ),

    Exercise(
        id = "u56_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang tua / kepala keluarga",
        sentenceWithBlank = "家长 (________)",
        targetHanzi = "家长",
        targetPinyin = "jiāzhǎng",
        correctAnswer = "jiazhang",
        keyboardKeys = listOf("j", "i", "a", "z", "h", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "家长"
    ),

    Exercise(
        id = "u56_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu dan anak perempuannya sering memasak bersama di dapur.",
        targetHanzi = "母女 俩 常常 一起 在 厨房 做饭",
        targetPinyin = "Mǔnǚ liǎ chángcháng yìqǐ zài chúfáng zuòfàn",
        wordChips = listOf("母女:Mǔnǚ", "俩:liǎ", "常常:chángcháng", "一起:yìqǐ", "在:zài", "厨房:chúfáng", "做饭:zuòfàn"),
        correctAnswer = "母女,俩,常常,一起,在,厨房,做饭",
        illustrationRes = 0,
        audioToSpeak = "母女俩常常一起在厨房做饭。"
    ),

    Exercise(
        id = "u56_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每位 家长 都 希望 孩子 健康 成长",
        targetPinyin = "Měiwèi jiāzhǎng dōu xīwàng háizi jiànkāng chéngzhǎng",
        targetTranslation = "Setiap orang tua berharap anak-anak mereka tumbuh sehat dan bahagia.",
        correctAnswer = "Měiwèi jiāzhǎng dōu xīwàng háizi jiànkāng chéngzhǎng\n每位 家长 都 希望 孩子 健康 成长",
        options = listOf(
            "Měiwèi jiāzhǎng dōu xīwàng háizi jiànkāng chéngzhǎng\n每位 家长 都 希望 孩子 健康 成长",
            "Měiběn cídiǎn dōu shōulù chángyòng Hànyǔ cíhuì\n每本 词典 都 收录 常用 汉语 词汇",
            "Měitiān zǎochen tā jiānchí qíchē qiánwǎng gōngsī\n每天 早晨 他 坚持 骑车 前往 公司"
        ),
        audioToSpeak = "每位家长都希望孩子健康成长。"
    ),

    Exercise(
        id = "u56_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母女",
        targetPinyin = "mǔnǚ",
        targetTranslation = "ibu dan putri",
        correctAnswer = "ibu dan putri",
        audioToSpeak = "母女",
        pictureOptions = listOf(
            PictureOption("u56_s3_p1_opt7_1", "ibu dan putri", "", R.drawable.art_rel_aunt, true),
            PictureOption("u56_s3_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u56_s3_p1_opt7_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u56_s3_p1_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u56_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ibu dan anak perempuan",
        sentenceWithBlank = "母女 (________)",
        targetHanzi = "母女",
        targetPinyin = "mǔnǚ",
        correctAnswer = "munv",
        keyboardKeys = listOf("m", "u", "n", "v", "a", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "母女"
    ),

    Exercise(
        id = "u56_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu dan putrinya membeli dua helai rok baru.",
        targetHanzi = "母女 俩 买 了 两条 新 裙子",
        targetPinyin = "Mǔnǚ liǎ mǎi le liǎngtiáo xīn qúnzi",
        wordChips = listOf("母女:Mǔnǚ", "俩:liǎ", "买:mǎi", "了:le", "两条:liǎngtiáo", "新:xīn", "裙子:qúnzi"),
        correctAnswer = "母女,俩,买,了,两条,新,裙子",
        audioToSpeak = "母女俩买了两条新裙子。"
    ),

    Exercise(
        id = "u56_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s3_p1_m10_1", "家长", "jiāzhǎng", "orang tua"),
            MatchPairItem("u56_s3_p1_m10_2", "母女", "mǔnǚ", "ibu dan putri"),
            MatchPairItem("u56_s3_p1_m10_3", "成长", "chéngzhǎng", "tumbuh berkembang"),
            MatchPairItem("u56_s3_p1_m10_4", "厨房", "chúfáng", "dapur")
        )
    )
)

val bab56Stage3Part2Exercises = listOf(
    Exercise(
        id = "u56_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母亲",
        targetPinyin = "mǔqīn",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "母亲",
        pictureOptions = listOf(
            PictureOption("u56_s3_p2_opt1_1", "ibu", "", R.drawable.art_rel_aunt, true),
            PictureOption("u56_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u56_s3_p2_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u56_s3_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u56_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari Ibu saya membelikan seikat bunga segar untuk ibu.",
        targetHanzi = "母亲节 我 给 母亲 买 了 鲜花",
        targetPinyin = "Mǔqīnjié wǒ gěi mǔqīn mǎi le xiānhuā",
        wordChips = listOf("母亲节:Mǔqīnjié", "我:wǒ", "给:gěi", "母亲:mǔqīn", "买:mǎi", "了:le", "鲜花:xiānhuā"),
        correctAnswer = "母亲节,我,给,母亲,买,了,鲜花",
        audioToSpeak = "母亲节我给母亲买了鲜花。"
    ),

    Exercise(
        id = "u56_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s3_p2_m3_1", "母亲", "mǔqīn", "ibu"),
            MatchPairItem("u56_s3_p2_m3_2", "母子", "mǔzǐ", "ibu dan putra"),
            MatchPairItem("u56_s3_p2_m3_3", "鲜花", "xiānhuā", "bunga segar"),
            MatchPairItem("u56_s3_p2_m3_4", "照顾", "zhàogù", "merawat menjaga")
        )
    ),

    Exercise(
        id = "u56_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ibu",
        sentenceWithBlank = "母亲 (________)",
        targetHanzi = "母亲",
        targetPinyin = "mǔqīn",
        correctAnswer = "muqin",
        keyboardKeys = listOf("m", "u", "q", "i", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "母亲"
    ),

    Exercise(
        id = "u56_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu dan anak laki-lakinya saling merawat dan mendukung.",
        targetHanzi = "母子 俩 互相 照顾 互相 支持",
        targetPinyin = "Mǔzǐ liǎ hùxiāng zhàogù hùxiāng zhīchí",
        wordChips = listOf("母子:Mǔzǐ", "俩:liǎ", "互相:hùxiāng", "照顾:zhàogù", "互相:hùxiāng", "支持:zhīchí"),
        correctAnswer = "母子,俩,互相,照顾,互相,支持",
        illustrationRes = 0,
        audioToSpeak = "母子俩互相照顾，互相支持。"
    ),

    Exercise(
        id = "u56_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "母亲 的 爱 是 生命 中 最美 的 礼物",
        targetPinyin = "Mǔqīn de ài shì shēngmìng zhōng zuìměi de lǐwù",
        targetTranslation = "Kasih sayang seorang ibu adalah hadiah terindah dalam hidup.",
        correctAnswer = "Mǔqīn de ài shì shēngmìng zhōng zuìměi de lǐwù\n母亲 的 爱 是 生命 中 最美 的 礼物",
        options = listOf(
            "Mǔqīn de ài shì shēngmìng zhōng zuìměi de lǐwù\n母亲 的 爱 是 生命 中 最美 的 礼物",
            "Qiūtiān de fēng shì shāngǔ lǐ zuìliáng de qìhòu\n秋天 的 风 是 山谷 里 最凉 的 气候",
            "Chéngshì de yè shì guǎngchǎng shang zuìliàng de dēngguāng\n城市 的 夜 是 广场 上 最亮 的 灯光"
        ),
        audioToSpeak = "母亲的爱是生命中最美的礼物。"
    ),

    Exercise(
        id = "u56_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母子",
        targetPinyin = "mǔzǐ",
        targetTranslation = "ibu dan putra",
        correctAnswer = "ibu dan putra",
        audioToSpeak = "母子",
        pictureOptions = listOf(
            PictureOption("u56_s3_p2_opt7_1", "ibu dan putra", "", R.drawable.art_child_boy, true),
            PictureOption("u56_s3_p2_opt7_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u56_s3_p2_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u56_s3_p2_opt7_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u56_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ibu dan anak laki-laki",
        sentenceWithBlank = "母子 (________)",
        targetHanzi = "母子",
        targetPinyin = "mǔzǐ",
        correctAnswer = "muzi",
        keyboardKeys = listOf("m", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "母子"
    ),

    Exercise(
        id = "u56_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu dan putranya menonton film bersama malam ini.",
        targetHanzi = "今晚 母子 俩 一起 去 看 电影",
        targetPinyin = "Jīnwǎn mǔzǐ liǎ yìqǐ qù kàn diànyǐng",
        wordChips = listOf("今晚:Jīnwǎn", "母子:mǔzǐ", "俩:liǎ", "一起:yìqǐ", "去:qù", "看:kàn", "电影:diànyǐng"),
        correctAnswer = "今晚,母子,俩,一起,去,看,电影",
        audioToSpeak = "今晚母子俩一起去看电影。"
    ),

    Exercise(
        id = "u56_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s3_p2_m10_1", "家长", "jiāzhǎng", "orang tua"),
            MatchPairItem("u56_s3_p2_m10_2", "母女", "mǔnǚ", "ibu dan putri"),
            MatchPairItem("u56_s3_p2_m10_3", "母亲", "mǔqīn", "ibu"),
            MatchPairItem("u56_s3_p2_m10_4", "母子", "mǔzǐ", "ibu dan putra")
        )
    )
)
