package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab51Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (害怕 -> takut / waswas)
    Exercise(
        id = "u51_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "害怕",
        targetPinyin = "hàipà",
        targetTranslation = "takut",
        correctAnswer = "takut",
        audioToSpeak = "害怕",
        pictureOptions = listOf(
            PictureOption("u51_s2_p1_opt1", "takut", "", R.drawable.art_body_face, true),
            PictureOption("u51_s2_p1_opt2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pidato pertama di panggung dia merasa takut.)
    Exercise(
        id = "u51_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertama kali pidato di panggung, hatinya tak pelak merasa takut.",
        targetHanzi = "第一次 登台 演讲 ， 他 心里 难免 害怕 。",
        targetPinyin = "Dìyīcì dēngtái yǎnjiǎng , tā xīnlǐ nánmiǎn hàipà .",
        wordChips = listOf("第一次:Dìyīcì", "登台:dēngtái", "演讲:yǎnjiǎng", "，:,", "他:tā", "心里:xīnlǐ", "难免:nánmiǎn", "害怕:hàipà", "。:."),
        correctAnswer = "第一次,登台,演讲,，,他,心里,难免,害怕,。",
        audioToSpeak = "第一次在数百人面前公开演讲，他心里难免有些害怕。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Takut & Khawatir)
    Exercise(
        id = "u51_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s2_p1_m1", "害怕", "hàipà", "takut waswas"),
            MatchPairItem("u51_s2_p1_m2", "怕", "pà", "takut pada"),
            MatchPairItem("u51_s2_p1_m3", "演讲", "yǎnjiǎng", "pidato"),
            MatchPairItem("u51_s2_p1_m4", "黑夜", "hēiyè", "kegelapan malam")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (takut -> hàipà)
    Exercise(
        id = "u51_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "takut / waswas",
        sentenceWithBlank = "害怕 (________)",
        targetHanzi = "害怕",
        targetPinyin = "hàipà",
        correctAnswer = "haipa",
        keyboardKeys = listOf("h", "a", "i", "p", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "害怕"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik laki-laki sejak kecil sangat takut gelap malam.",
        targetHanzi = "小 弟弟 从小 就 非常 怕 黑夜 。",
        targetPinyin = "Xiǎo dìdi cóngxiǎo jiù fēicháng pà hēiyè .",
        wordChips = listOf("小:Xiǎo", "弟弟:dìdi", "从小:cóngxiǎo", "就:jiù", "非常:fēicháng", "怕:pà", "黑夜:hēiyè", "。:."),
        correctAnswer = "小,弟弟,从小,就,非常,怕,黑夜,。",
        illustrationRes = 0,
        audioToSpeak = "小弟弟从小就很怕黑，晚上睡觉必须在卧室点一盏小夜灯。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要 害怕 ， 我们 大家 永远 支持 你 。",
        targetPinyin = "Búyào hàipà , wǒmen dàjiā yǒngyuǎn zhīchí nǐ .",
        targetTranslation = "Jangan takut, kita semua senantiasa mendukungmu.",
        correctAnswer = "Búyào hàipà , wǒmen dàjiā yǒngyuǎn zhīchí nǐ .\n不要 害怕 ， 我们 大家 永远 支持 你 。",
        options = listOf(
            "Búyào hàipà , wǒmen dàjiā yǒngyuǎn zhīchí nǐ .\n不要 害怕 ， 我们 大家 永远 支持 你 。",
            "Qièmò huángkǒng , zhūwèi shīyǒu shǐzhōng xiézhù nín .\n切莫 惶恐 ， 诸位 师友 始终 协助 您 。",
            "Xiūyào dānyōu , quántǐ tóngrén bìdìng zhīyuán ěr .\n休要 担忧 ， 全体 同仁 必定 支援 尔 。"
        ),
        audioToSpeak = "不要害怕，我们大家永远支持你。"
    ),

    // 7. Soal 7: Pilihan Gambar (怕 -> takut khawatir)
    Exercise(
        id = "u51_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怕",
        targetPinyin = "pà",
        targetTranslation = "takut pada",
        correctAnswer = "takut pada",
        audioToSpeak = "怕",
        pictureOptions = listOf(
            PictureOption("u51_s2_p1_opt7_1", "takut pada", "", R.drawable.ic_moon_night, true),
            PictureOption("u51_s2_p1_opt7_2", "matahari", "", R.drawable.art_sun_morning, false),
            PictureOption("u51_s2_p1_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u51_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (takut pada -> pà)
    Exercise(
        id = "u51_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "takut pada / khawatir",
        sentenceWithBlank = "怕 (________)",
        targetHanzi = "怕",
        targetPinyin = "pà",
        correctAnswer = "pa",
        keyboardKeys = listOf("p", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "怕"
    ),

    // 9. Soal 9: Susun Kalimat (Dia paling takut kehilangan peluang belajar.)
    Exercise(
        id = "u51_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia paling takut melewatkan kesempatan belajar kali ini.",
        targetHanzi = "他 最 怕 错失 这 次 学习 机会 。",
        targetPinyin = "Tā zuì pà cuòshī zhè cì xuéxí jīhuì .",
        wordChips = listOf("他:Tā", "最:zuì", "怕:pà", "错失:cuòshī", "这:zhè", "次:cì", "学习:xuéxí", "机会:jīhuì", "。:."),
        correctAnswer = "他,最,怕,错失,这,次,学习,机会,。",
        audioToSpeak = "他最怕错失这次学习机会。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Gentar & Takut)
    Exercise(
        id = "u51_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s2_p1_m10_1", "害怕", "hàipà", "waswas takut"),
            MatchPairItem("u51_s2_p1_m10_2", "怕", "pà", "takut pada"),
            MatchPairItem("u51_s2_p1_m3", "支持", "zhīchí", "mendukung"),
            MatchPairItem("u51_s2_p1_m4", "错失", "cuòshī", "melewatkan")
        )
    )
)

val bab51Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (哭 -> menangis)
    Exercise(
        id = "u51_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哭",
        targetPinyin = "kū",
        targetTranslation = "menangis",
        correctAnswer = "menangis",
        audioToSpeak = "哭",
        pictureOptions = listOf(
            PictureOption("u51_s2_p2_opt1", "menangis", "", R.drawable.art_body_face, true),
            PictureOption("u51_s2_p2_opt2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u51_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Ini surat mendesak butuh lekas ditandatangani.)
    Exercise(
        id = "u51_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah berkas mendesak, perlu segera ditandatangani.",
        targetHanzi = "这 是 加急 文件 ， 需要 赶快 签字 。",
        targetPinyin = "Zhè shì jiājí wénjiàn , xūyào gǎnkuài qiānzì .",
        wordChips = listOf("这:Zhè", "是:shì", "加急:jiājí", "文件:wénjiàn", "，:,", "需要:xūyào", "赶快:gǎnkuài", "签字:qiānzì", "。:."),
        correctAnswer = "这,是,加急,文件,，,需要,赶快,签字,。",
        audioToSpeak = "这是一件十分要紧的加急公文，需要部门主管火速签字。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mendesak & Tangisan)
    Exercise(
        id = "u51_s2_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s2_p2_m1", "急", "jí", "mendesak / tergesa"),
            MatchPairItem("u51_s2_p2_m2", "哭", "kū", "menangis"),
            MatchPairItem("u51_s2_p2_m3_1", "文件", "wénjiàn", "dokumen berkas"),
            MatchPairItem("u51_s2_p2_m4", "安慰", "ānwèi", "menghibur")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mendesak -> jí)
    Exercise(
        id = "u51_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendesak / tergesa-gesa",
        sentenceWithBlank = "急 (________)",
        targetHanzi = "急",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "急"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bayi terjatuh lalu menangis sedih.",
        targetHanzi = "小 宝宝 摔倒 后 委屈 地 哭 了 。",
        targetPinyin = "Xiǎo bǎobao shuāidǎo hòu wěiqu de kū le .",
        wordChips = listOf("小:Xiǎo", "宝宝:bǎobao", "摔倒:shuāidǎo", "后:hòu", "委屈:wěiqu", "地:de", "哭:kū", "了:le", "。:."),
        correctAnswer = "小,宝宝,摔倒,后,委屈,地,哭,了,。",
        illustrationRes = 0,
        audioToSpeak = "小宝宝摔倒在软垫上，委屈地放声大哭了起来。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 伤心 哭 了 ， 妈妈 温柔 安慰 。",
        targetPinyin = "Háizi shāngxīn kū le , māma wēnróu ānwèi .",
        targetTranslation = "Anak menangis sedih, ibu lembut menenangkan.",
        correctAnswer = "Háizi shāngxīn kū le , māma wēnróu ānwèi .\n孩子 伤心 哭 了 ， 妈妈 温柔 安慰 。",
        options = listOf(
            "Háizi shāngxīn kū le , māma wēnróu ānwèi .\n孩子 伤心 哭 了 ， 妈妈 温柔 安慰 。",
            "Háitóng wěiqu qì ba , címǔ xìyǔ kuānwèi .\n孩童 委屈 泣 罢 ， 慈母 细语 宽慰 。",
            "Yòuzǐ téngtòng tí zhǐ , qīnniáng qīngfǔ guānhuái .\n幼子 疼痛 啼 止 ， 亲娘 轻抚 关怀 。"
        ),
        audioToSpeak = "孩子伤心哭了，妈妈温柔安慰。"
    ),

    // 7. Soal 7: Pilihan Gambar (急 -> mendesak gawat)
    Exercise(
        id = "u51_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急",
        targetPinyin = "jí",
        targetTranslation = "mendesak",
        correctAnswer = "mendesak",
        audioToSpeak = "急",
        pictureOptions = listOf(
            PictureOption("u51_s2_p2_opt7_1", "mendesak", "", R.drawable.ic_story_timer, true),
            PictureOption("u51_s2_p2_opt7_2", "tenang", "", R.drawable.ic_cal_date, false),
            PictureOption("u51_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u51_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menangis -> kū)
    Exercise(
        id = "u51_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangis",
        sentenceWithBlank = "哭 (________)",
        targetHanzi = "哭",
        targetPinyin = "kū",
        correctAnswer = "ku",
        keyboardKeys = listOf("k", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "哭"
    ),

    // 9. Soal 9: Susun Kalimat (Hal ini sangat mendesak harus selesai hari ini.)
    Exercise(
        id = "u51_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hal ini sangat mendesak, harus dituntaskan hari ini.",
        targetHanzi = "这 件 事情 很 急 ， 必须 今天 办完 。",
        targetPinyin = "Zhè jiàn shìqing hěn jí , bìxū jīntiān bànwán .",
        wordChips = listOf("这:Zhè", "件:jiàn", "事情:shìqing", "很:hěn", "急:jí", "，:,", "必须:bìxū", "今天:jīntiān", "办完:bànwán", "。:."),
        correctAnswer = "这,件,事情,很,急,，,必须,今天,办完,。",
        audioToSpeak = "这件事情很急，必须今天办完。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mendesak & Menangis)
    Exercise(
        id = "u51_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s2_p2_m10_1", "急", "jí", "mendesak"),
            MatchPairItem("u51_s2_p2_m10_2", "哭", "kū", "menangis"),
            MatchPairItem("u51_s2_p2_m3", "委屈", "wěiqu", "merasa pilu"),
            MatchPairItem("u51_s2_p2_m4", "温柔", "wēnróu", "lemah lembut")
        )
    )
)
