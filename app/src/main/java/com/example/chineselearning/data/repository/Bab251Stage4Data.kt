package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 251 - Stage 4: Mewakili, Menyelenggarakan & Saat Ini
 * Kosakata: 代理 (dàilǐ), 主办 (zhǔbàn), 当下 (dāngxià)
 */

val bab251Stage4Part1Exercises = listOf(
    Exercise(
        id = "u251_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家公司负责代理多个知名品牌",
        targetPinyin = "Zhèjiā gōngsī fùzé dàilǐ duōgè zhīmíng pǐnpái",
        targetTranslation = "Perusahaan ini menjadi agen perwakilan beberapa merek ternama.",
        dialogueSpeakerText = "这次读书节由市图书馆负责主办",
        dialogueSpeakerPinyin = "Zhècì dúshūjié yóu shìtúshūguǎn fùzé zhǔbàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("代理:dàilǐ", "负责:fùzé", "多个:duōgè", "品牌:pǐnpái", "知名:zhīmíng", "这家:Zhèjiā", "公司:gōngsī"),
        correctAnswer = "这家,公司,负责,代理,多个,知名,品牌",
        audioToSpeak = "这家公司负责代理多个知名品牌。"
    ),
    Exercise(
        id = "u251_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次读书节由市图书馆负责主办",
        targetPinyin = "Zhècì dúshūjié yóu shìtúshūguǎn fùzé zhǔbàn",
        targetTranslation = "Festival buku kali ini diselenggarakan oleh perpustakaan kota.",
        dialogueSpeakerText = "这家公司负责代理多个知名品牌",
        dialogueSpeakerPinyin = "Zhèjiā gōngsī fùzé dàilǐ duōgè zhīmíng pǐnpái",
        dialogueBlankIsFirst = false,
        wordChips = listOf("负责:fùzé", "市图书馆:shìtúshūguǎn", "读书节:dúshūjié", "由:yóu", "主办:zhǔbàn", "这次:Zhècì"),
        correctAnswer = "这次,读书节,由,市图书馆,负责,主办",
        audioToSpeak = "这次读书节由市图书馆负责主办。"
    ),
    Exercise(
        id = "u251_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家公司负责代理多个知名品牌",
        targetPinyin = "Zhèjiā gōngsī fùzé dàilǐ duōgè zhīmíng pǐnpái",
        targetTranslation = "Perusahaan ini menjadi agen perwakilan beberapa merek ternama.",
        sentenceWithBlank = "____ 公司 负责 代理 多个 知名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "品牌:pǐnpái", "代理:dàilǐ", "负责:fùzé"),
        correctAnswer = "这家,品牌",
        audioToSpeak = "这家公司负责代理多个知名品牌。"
    ),
    Exercise(
        id = "u251_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次读书节由市图书馆负责主办",
        targetPinyin = "Zhècì dúshūjié yóu shìtúshūguǎn fùzé zhǔbàn",
        targetTranslation = "Festival buku kali ini diselenggarakan oleh perpustakaan kota.",
        sentenceWithBlank = "____ 读书节 由 市图书馆 负责 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "主办:zhǔbàn", "负责:fùzé", "市图书馆:shìtúshūguǎn"),
        correctAnswer = "这次,主办",
        audioToSpeak = "这次读书节由市图书馆负责主办。"
    ),
    Exercise(
        id = "u251_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代理",
        targetPinyin = "dàilǐ",
        targetTranslation = "mewakili / agen",
        correctAnswer = "mewakili / agen",
        audioToSpeak = "代理",
        pictureOptions = listOf(
            PictureOption("u251_s4_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u251_s4_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u251_s4_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u251_s4_p1_p1_1", "mewakili / agen", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u251_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主办",
        targetPinyin = "zhǔbàn",
        targetTranslation = "menyelenggarakan",
        correctAnswer = "menyelenggarakan",
        audioToSpeak = "主办",
        pictureOptions = listOf(
            PictureOption("u251_s4_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u251_s4_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u251_s4_p1_p2_1", "menyelenggarakan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u251_s4_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u251_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s4_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u251_s4_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u251_s4_p1_q3_pc1_opt3", "warga negara", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u251_s4_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u251_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s4_p1_q3_pc2_opt2", "demokrasi", "", R.drawable.art_law_court, true),
            PictureOption("u251_s4_p1_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u251_s4_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u251_s4_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u251_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s4_p1_q3_1", "代理", "dàilǐ", "mewakili / agen"),
            MatchPairItem("u251_s4_p1_q3_2", "主办", "zhǔbàn", "menyelenggarakan"),
            MatchPairItem("u251_s4_p1_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s4_p1_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mewakili / agen",
        sentenceWithBlank = "代理 (________)",
        targetHanzi = "代理",
        targetPinyin = "dàilǐ",
        correctAnswer = "daili",
        keyboardKeys = listOf("d", "a", "i", "l", "e", "o", "u", "b", "g", "h", "j", "m"),
        audioToSpeak = "代理"
    ),
    Exercise(
        id = "u251_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelenggarakan",
        sentenceWithBlank = "主办 (________)",
        targetHanzi = "主办",
        targetPinyin = "zhǔbàn",
        correctAnswer = "zhuban",
        keyboardKeys = listOf("z", "h", "u", "b", "a", "n", "e", "i", "o", "d", "g", "j"),
        audioToSpeak = "主办"
    ),
    Exercise(
        id = "u251_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 公司 负责 代理 多个 知名 品牌",
        targetPinyin = "Zhèjiā gōngsī fùzé dàilǐ duōgè zhīmíng pǐnpái",
        targetTranslation = "Perusahaan ini menjadi agen perwakilan beberapa merek ternama.",
        options = listOf(
            "Perusahaan ini menjadi agen perwakilan beberapa merek ternama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perusahaan ini menjadi agen perwakilan beberapa merek ternama.",
        audioToSpeak = "这家公司负责代理多个知名品牌。"
    ),
    Exercise(
        id = "u251_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 读书节 由 市图书馆 负责 主办",
        targetPinyin = "Zhècì dúshūjié yóu shìtúshūguǎn fùzé zhǔbàn",
        targetTranslation = "Festival buku kali ini diselenggarakan oleh perpustakaan kota.",
        options = listOf(
            "Festival buku kali ini diselenggarakan oleh perpustakaan kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Festival buku kali ini diselenggarakan oleh perpustakaan kota.",
        audioToSpeak = "这次读书节由市图书馆负责主办。"
    ),
    Exercise(
        id = "u251_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 公司 负责 代理 多个 知名 品牌",
        targetPinyin = "Zhèjiā gōngsī fùzé dàilǐ duōgè zhīmíng pǐnpái",
        targetTranslation = "Perusahaan ini menjadi agen perwakilan beberapa merek ternama.",
        sentenceWithBlank = "Arti dari 「代理」 adalah ________.",
        options = listOf("mewakili", "setara", "demokrasi", "warga negara"),
        correctAnswer = "mewakili",
        audioToSpeak = "这家公司负责代理多个知名品牌。"
    ),
    Exercise(
        id = "u251_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan ini menjadi agen perwakilan beberapa merek ternama.",
        targetHanzi = "这家 公司 负责 代理 多个 知名 品牌",
        targetPinyin = "Zhèjiā gōngsī fùzé dàilǐ duōgè zhīmíng pǐnpái",
        wordChips = listOf("代理:dàilǐ", "负责:fùzé", "多个:duōgè", "品牌:pǐnpái", "知名:zhīmíng", "这家:Zhèjiā", "公司:gōngsī"),
        correctAnswer = "这家,公司,负责,代理,多个,知名,品牌",
        illustrationRes = 0,
        audioToSpeak = "这家公司负责代理多个知名品牌。"
    ),
    Exercise(
        id = "u251_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Festival buku kali ini diselenggarakan oleh perpustakaan kota.",
        targetHanzi = "这次 读书节 由 市图书馆 负责 主办",
        targetPinyin = "Zhècì dúshūjié yóu shìtúshūguǎn fùzé zhǔbàn",
        wordChips = listOf("负责:fùzé", "市图书馆:shìtúshūguǎn", "读书节:dúshūjié", "由:yóu", "主办:zhǔbàn", "这次:Zhècì"),
        correctAnswer = "这次,读书节,由,市图书馆,负责,主办",
        audioToSpeak = "这次读书节由市图书馆负责主办。"
    )
)

val bab251Stage4Part2Exercises = listOf(
    Exercise(
        id = "u251_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主办",
        targetPinyin = "zhǔbàn",
        targetTranslation = "menyelenggarakan",
        correctAnswer = "menyelenggarakan",
        audioToSpeak = "主办",
        pictureOptions = listOf(
            PictureOption("u251_s4_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u251_s4_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u251_s4_p2_p1_1", "menyelenggarakan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u251_s4_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u251_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当下",
        targetPinyin = "dāngxià",
        targetTranslation = "saat ini / masa kini",
        correctAnswer = "saat ini / masa kini",
        audioToSpeak = "当下",
        pictureOptions = listOf(
            PictureOption("u251_s4_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u251_s4_p2_p2_1", "saat ini / masa kini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u251_s4_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u251_s4_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u251_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s4_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u251_s4_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u251_s4_p2_q3_pc1_opt2", "warga negara", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u251_s4_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u251_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s4_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u251_s4_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u251_s4_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u251_s4_p2_q3_pc2_opt3", "demokrasi", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u251_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s4_p2_q3_1", "主办", "zhǔbàn", "menyelenggarakan"),
            MatchPairItem("u251_s4_p2_q3_2", "当下", "dāngxià", "saat ini / masa kini"),
            MatchPairItem("u251_s4_p2_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s4_p2_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelenggarakan",
        sentenceWithBlank = "主办 (________)",
        targetHanzi = "主办",
        targetPinyin = "zhǔbàn",
        correctAnswer = "zhuban",
        keyboardKeys = listOf("z", "h", "u", "b", "a", "n", "e", "i", "o", "d", "g", "j"),
        audioToSpeak = "主办"
    ),
    Exercise(
        id = "u251_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saat ini / masa kini",
        sentenceWithBlank = "当下 (________)",
        targetHanzi = "当下",
        targetPinyin = "dāngxià",
        correctAnswer = "dangxia",
        keyboardKeys = listOf("d", "a", "n", "g", "x", "i", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "当下"
    ),
    Exercise(
        id = "u251_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 总 担心 未来 好好 珍惜 当下 吧",
        targetPinyin = "Bié zǒng dānxīn wèilái hǎohāo zhēnxī dāngxià ba",
        targetTranslation = "Jangan terus mencemaskan masa depan, nikmati saja saat ini.",
        options = listOf(
            "Jangan terus mencemaskan masa depan, nikmati saja saat ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan terus mencemaskan masa depan, nikmati saja saat ini.",
        audioToSpeak = "别总担心未来好好珍惜当下吧。"
    ),
    Exercise(
        id = "u251_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经理 出差 时 由 副经理 代理 日常 事务",
        targetPinyin = "Jīnglǐ chūchāi shí yóu fùjīnglǐ dàilǐ rìcháng shìwù",
        targetTranslation = "Saat manajer dinas, wakil manajer mewakili urusan harian.",
        options = listOf(
            "Saat manajer dinas, wakil manajer mewakili urusan harian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat manajer dinas, wakil manajer mewakili urusan harian.",
        audioToSpeak = "经理出差时由副经理代理日常事务。"
    ),
    Exercise(
        id = "u251_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "别 总 担心 未来 好好 珍惜 当下 吧",
        targetPinyin = "Bié zǒng dānxīn wèilái hǎohāo zhēnxī dāngxià ba",
        targetTranslation = "Jangan terus mencemaskan masa depan, nikmati saja saat ini.",
        sentenceWithBlank = "Arti dari 「主办」 adalah ________.",
        options = listOf("demokrasi", "setara", "menyelenggarakan", "warga negara"),
        correctAnswer = "menyelenggarakan",
        audioToSpeak = "别总担心未来好好珍惜当下吧。"
    ),
    Exercise(
        id = "u251_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan terus mencemaskan masa depan, nikmati saja saat ini.",
        targetHanzi = "别 总 担心 未来 好好 珍惜 当下 吧",
        targetPinyin = "Bié zǒng dānxīn wèilái hǎohāo zhēnxī dāngxià ba",
        wordChips = listOf("好好:hǎohāo", "珍惜:zhēnxī", "当下:dāngxià", "担心:dānxīn", "未来:wèilái", "总:zǒng", "别:Bié", "吧:ba"),
        correctAnswer = "别,总,担心,未来,好好,珍惜,当下,吧",
        illustrationRes = 0,
        audioToSpeak = "别总担心未来好好珍惜当下吧。"
    ),
    Exercise(
        id = "u251_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat manajer dinas, wakil manajer mewakili urusan harian.",
        targetHanzi = "经理 出差 时 由 副经理 代理 日常 事务",
        targetPinyin = "Jīnglǐ chūchāi shí yóu fùjīnglǐ dàilǐ rìcháng shìwù",
        wordChips = listOf("日常:rìcháng", "事务:shìwù", "出差:chūchāi", "时:shí", "由:yóu", "副经理:fùjīnglǐ", "经理:Jīnglǐ", "代理:dàilǐ"),
        correctAnswer = "经理,出差,时,由,副经理,代理,日常,事务",
        audioToSpeak = "经理出差时由副经理代理日常事务。"
    )
)
