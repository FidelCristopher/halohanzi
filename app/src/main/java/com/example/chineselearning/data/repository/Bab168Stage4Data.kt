package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage4Part1Exercises = listOf(
    Exercise(
        id = "u168_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合法",
        targetPinyin = "héfǎ",
        targetTranslation = "sah / legal",
        correctAnswer = "sah / legal",
        audioToSpeak = "合法",
        pictureOptions = listOf(
            PictureOption("u168_s4_p1_opt1_1", "sah / legal", "", R.drawable.art_eval_trophy, true),
            PictureOption("u168_s4_p1_opt1_2", "salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u168_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u168_s4_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u168_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "没法儿",
        targetPinyin = "méifǎr",
        targetTranslation = "tidak ada cara",
        correctAnswer = "tidak ada cara",
        audioToSpeak = "没法儿",
        pictureOptions = listOf(
            PictureOption("u168_s4_p1_opt2_1", "tidak ada cara", "", R.drawable.art_log_question, true),
            PictureOption("u168_s4_p1_opt2_2", "matahari pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u168_s4_p1_opt2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u168_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u168_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s4_p1_m3_1", "合法", "héfǎ", "sah / legal"),
            MatchPairItem("u168_s4_p1_m3_2", "没法儿", "méifǎr", "tidak ada cara"),
            MatchPairItem("u168_s4_p1_m3_3", "派出所", "pàichūsuǒ", "kantor polisi setempat"),
            MatchPairItem("u168_s4_p1_m3_4", "碰见", "pèngjiàn", "bertemu kebetulan")
        )
    ),

    Exercise(
        id = "u168_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sah / legal",
        sentenceWithBlank = "合法 (________)",
        targetHanzi = "合法",
        targetPinyin = "héfǎ",
        correctAnswer = "hefa",
        keyboardKeys = listOf("h", "e", "f", "a", "m", "i", "r", "p", "c", "u", "s", "o"),
        audioToSpeak = "合法"
    ),

    Exercise(
        id = "u168_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak ada cara",
        sentenceWithBlank = "没法儿 (________)",
        targetHanzi = "没法儿",
        targetPinyin = "méifǎr",
        correctAnswer = "meifar",
        keyboardKeys = listOf("m", "e", "i", "f", "a", "r", "h", "p", "c", "u", "s", "o"),
        audioToSpeak = "没法儿"
    ),

    Exercise(
        id = "u168_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 公民 的 合法 权益 都 受 法律 保护 。",
        targetPinyin = "Měigè gōngmín de héfǎ quányì dōu shòu fǎlǜ bǎohù .",
        targetTranslation = "Hak dan kepentingan sah setiap warga negara dilindungi oleh hukum.",
        correctAnswer = "Hak dan kepentingan sah setiap warga negara dilindungi oleh hukum.",
        audioToSpeak = "每个公民的合法权益都受法律保护。",
        options = listOf(
            "Hak dan kepentingan sah setiap warga negara dilindungi oleh hukum.",
            "Karena jalan tergenang banjir, mobil tidak ada cara untuk melintas.",
            "Ia pergi ke kantor polisi setempat untuk mengurus surat kehilangan.",
            "Kemarin saya kebetulan bertemu teman lama di depan perpustakaan."
        )
    ),

    Exercise(
        id = "u168_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "雨 下 得 太 大 了 ， 我们 实在 没法儿 出门 。",
        targetPinyin = "Yǔ xià de tài dà le , wǒmen shízài méifǎr chūmén .",
        targetTranslation = "Hujan turun terlalu deras, kami sungguh tidak ada cara untuk keluar rumah.",
        correctAnswer = "Hujan turun terlalu deras, kami sungguh tidak ada cara untuk keluar rumah.",
        illustrationRes = 0,
        audioToSpeak = "雨下得太大了，我们实在没法儿出门。",
        options = listOf(
            "Hujan turun terlalu deras, kami sungguh tidak ada cara untuk keluar rumah.",
            "Semua prosedur pendirian usaha ini sudah sah sesuai ketentuan.",
            "Kantor polisi setempat buka dua puluh empat jam melayani warga.",
            "Di bandara saya kebetulan bertemu rekan kerja dari cabang lain."
        )
    ),

    Exercise(
        id = "u168_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus memperjuangkan hak pribadi melalui jalur hukum yang sah.",
        targetHanzi = "我们 应当 通过 合法 途径 维护 自身 权益 。",
        targetPinyin = "Wǒmen yīngdāng tōngguò héfǎ tújìng wéihù zìshēn quányì .",
        wordChips = listOf("我们:Wǒmen", "应当:yīngdāng", "通过:tōngguò", "合法:héfǎ", "途径:tújìng", "维护:wéihù", "自身:zìshēn", "权益:quányì", "。:."),
        correctAnswer = "我们,应当,通过,合法,途径,维护,自身,权益,。",
        illustrationRes = 0,
        audioToSpeak = "我们应当通过合法途径维护自身权益。"
    ),

    Exercise(
        id = "u168_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanpa tanda tangan asli, dokumen ini tidak ada cara untuk disahkan.",
        targetHanzi = "没有 本人 签字 ， 这 份 文件 没法儿 生效 。",
        targetPinyin = "Méiyǒu běnrén qiānzì , zhè fèn wénjiàn méifǎr shēngxiào .",
        wordChips = listOf("没有:Méiyǒu", "本人:běnrén", "签字:qiānzì", "，:,", "这:zhè", "份:fèn", "文件:wénjiàn", "没法儿:méifǎr", "生效:shēngxiào", "。:."),
        correctAnswer = "没有,本人,签字,，,这,份,文件,没法儿,生效,。",
        audioToSpeak = "没有本人签字，这份文件没法儿生效。"
    ),

    Exercise(
        id = "u168_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan ini selalu menjalankan bisnis secara sah dan membayar pajak tepat waktu.",
        targetHanzi = "这 家 公司 一直 合法 经营 ， 按时 纳税 。",
        targetPinyin = "Zhè jiā gōngsī yìzhí héfǎ jīngyíng , ànshí nàshuì .",
        wordChips = listOf("这:Zhè", "家:jiā", "公司:gōngsī", "一直:yìzhí", "合法:héfǎ", "经营:jīngyíng", "，:,", "按时:ànshí", "纳税:nàshuì", "。:."),
        correctAnswer = "这,家,公司,一直,合法,经营,，,按时,纳税,。",
        audioToSpeak = "这家公司一直合法经营，按时纳税。"
    )
)

val bab168Stage4Part2Exercises = listOf(
    Exercise(
        id = "u168_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "派出所",
        targetPinyin = "pàichūsuǒ",
        targetTranslation = "kantor polisi setempat",
        correctAnswer = "kantor polisi setempat",
        audioToSpeak = "派出所",
        pictureOptions = listOf(
            PictureOption("u168_s4_p2_opt1_1", "kantor polisi setempat", "", R.drawable.art_work_office, true),
            PictureOption("u168_s4_p2_opt1_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u168_s4_p2_opt1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u168_s4_p2_opt1_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u168_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碰见",
        targetPinyin = "pèngjiàn",
        targetTranslation = "bertemu kebetulan",
        correctAnswer = "bertemu kebetulan",
        audioToSpeak = "碰见",
        pictureOptions = listOf(
            PictureOption("u168_s4_p2_opt2_1", "bertemu kebetulan", "", R.drawable.art_two_friends, true),
            PictureOption("u168_s4_p2_opt2_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u168_s4_p2_opt2_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u168_s4_p2_opt2_4", "minum", "", R.drawable.art_action_drink, false)
        )
    ),

    Exercise(
        id = "u168_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s4_p2_m3_1", "派出所", "pàichūsuǒ", "kantor polisi setempat"),
            MatchPairItem("u168_s4_p2_m3_2", "碰见", "pèngjiàn", "bertemu kebetulan"),
            MatchPairItem("u168_s4_p2_m3_3", "合法", "héfǎ", "sah / legal"),
            MatchPairItem("u168_s4_p2_m3_4", "没法儿", "méifǎr", "tidak ada cara")
        )
    ),

    Exercise(
        id = "u168_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kantor polisi setempat",
        sentenceWithBlank = "派出所 (________)",
        targetHanzi = "派出所",
        targetPinyin = "pàichūsuǒ",
        correctAnswer = "paichusuo",
        keyboardKeys = listOf("p", "a", "i", "c", "h", "u", "s", "o", "e", "n", "g", "j"),
        audioToSpeak = "派出所"
    ),

    Exercise(
        id = "u168_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu kebetulan",
        sentenceWithBlank = "碰见 (________)",
        targetHanzi = "碰见",
        targetPinyin = "pèngjiàn",
        correctAnswer = "pengjian",
        keyboardKeys = listOf("p", "e", "n", "g", "j", "i", "a", "c", "h", "u", "s", "o"),
        audioToSpeak = "碰见"
    ),

    Exercise(
        id = "u168_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "丢失 身份证 后 ， 必须 尽快 去 派出所 补办 。",
        targetPinyin = "Diūshī shēnfènzhèng hòu , bìxū jǐnkuài qù pàichūsuǒ bǔbàn .",
        targetTranslation = "Setelah kehilangan kartu identitas, harus segera pergi ke kantor polisi setempat untuk mengurus penggantinya.",
        correctAnswer = "Setelah kehilangan kartu identitas, harus segera pergi ke kantor polisi setempat untuk mengurus penggantinya.",
        audioToSpeak = "丢失身份证后，必须尽快去派出所补办。",
        options = listOf(
            "Setelah kehilangan kartu identitas, harus segera pergi ke kantor polisi setempat untuk mengurus penggantinya.",
            "Sore tadi saya kebetulan bertemu guru bahasa Mandarin di taman.",
            "Semua bukti yang diajukan di persidangan harus diperoleh secara sah.",
            "Karena listrik padam, kami tidak ada cara untuk mencetak laporan."
        )
    ),

    Exercise(
        id = "u168_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "真 巧 ， 我 在 书店 门口 碰见 了 大学 同学 。",
        targetPinyin = "Zhēn qiǎo , wǒ zài shūdiàn ménkǒu pèngjiàn le dàxué tóngxué .",
        targetTranslation = "Sungguh kebetulan, saya bertemu teman kuliah di depan pintu toko buku.",
        correctAnswer = "Sungguh kebetulan, saya bertemu teman kuliah di depan pintu toko buku.",
        illustrationRes = 0,
        audioToSpeak = "真巧，我在书店门口碰见了大学同学。",
        options = listOf(
            "Sungguh kebetulan, saya bertemu teman kuliah di depan pintu toko buku.",
            "Petugas di kantor polisi setempat membantu warga dengan ramah.",
            "Pendapatan tersebut berasal dari pekerjaan yang sah.",
            "Kereta terakhir sudah berangkat, kita tidak ada cara lain selain naik taksi."
        )
    ),

    Exercise(
        id = "u168_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Polisi dari kantor polisi setempat rutin berpatroli menjaga keamanan komunitas.",
        targetHanzi = "派出所 的 民警 每天 巡逻 ， 守护 社区 安全 。",
        targetPinyin = "Pàichūsuǒ de mínjǐng měitiān xúnluó , shǒuhù shèqū ānquán .",
        wordChips = listOf("派出所:Pàichūsuǒ", "的:de", "民警:mínjǐng", "每天:měitiān", "巡逻:xúnluó", "，:,", "守护:shǒuhù", "社区:shèqū", "安全:ānquán", "。:."),
        correctAnswer = "派出所,的,民警,每天,巡逻,，,守护,社区,安全,。",
        illustrationRes = 0,
        audioToSpeak = "派出所的民警每天巡逻，守护社区安全。"
    ),

    Exercise(
        id = "u168_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam perjalanan pulang kerja, saya kebetulan bertemu tetangga yang baru pindah.",
        targetHanzi = "下班 路上 ， 我 碰见 了 新 搬来 的 邻居 。",
        targetPinyin = "Xiàbān lùshang , wǒ pèngjiàn le xīn bānlái de línjū .",
        wordChips = listOf("下班:Xiàbān", "路上:lùshang", "，:,", "我:wǒ", "碰见:pèngjiàn", "了:le", "新:xīn", "搬来:bānlái", "的:de", "邻居:línjū", "。:."),
        correctAnswer = "下班,路上,，,我,碰见,了,新,搬来,的,邻居,。",
        audioToSpeak = "下班路上，我碰见了新搬来的邻居。"
    ),

    Exercise(
        id = "u168_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Warga menyerahkan tas yang ditemukannya di jalan kepada kantor polisi setempat.",
        targetHanzi = "市民 把 捡到 的 背包 交给 了 附近 派出所 。",
        targetPinyin = "Shìmín bǎ jiǎndào de bēibāo jiāogěi le fùjìn pàichūsuǒ .",
        wordChips = listOf("市民:Shìmín", "把:bǎ", "捡到:jiǎndào", "的:de", "背包:bēibāo", "交给:jiāogěi", "了:le", "附近:fùjìn", "派出所:pàichūsuǒ", "。:."),
        correctAnswer = "市民,把,捡到,的,背包,交给,了,附近,派出所,。",
        audioToSpeak = "市民把捡到的背包交给了附近派出所。"
    )
)
