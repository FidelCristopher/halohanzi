package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage5Part1Exercises = listOf(
    Exercise(
        id = "u184_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完美",
        targetPinyin = "wánměi",
        targetTranslation = "sempurna",
        correctAnswer = "sempurna",
        audioToSpeak = "完美",
        pictureOptions = listOf(
            PictureOption("u184_s5_p1_opt1_1", "sempurna", "", R.drawable.art_eval_trophy, true),
            PictureOption("u184_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u184_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u184_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u184_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优美",
        targetPinyin = "yōuměi",
        targetTranslation = "indah / anggun / merdu",
        correctAnswer = "indah / anggun / merdu",
        audioToSpeak = "优美",
        pictureOptions = listOf(
            PictureOption("u184_s5_p1_opt2_1", "indah / anggun / merdu", "", R.drawable.art_hobby_painting, true),
            PictureOption("u184_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u184_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u184_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u184_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s5_p1_m3_1", "完美", "wánměi", "sempurna"),
            MatchPairItem("u184_s5_p1_m3_2", "优美", "yōuměi", "indah / anggun / merdu"),
            MatchPairItem("u184_s5_p1_m3_3", "众多", "zhòngduō", "sangat banyak"),
            MatchPairItem("u184_s5_p1_m3_4", "逐渐", "zhújiàn", "berangsur-angsur / perlahan")
        )
    ),

    Exercise(
        id = "u184_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sempurna",
        sentenceWithBlank = "完美 (________)",
        targetHanzi = "完美",
        targetPinyin = "wánměi",
        correctAnswer = "wanmei",
        keyboardKeys = listOf("w", "a", "n", "m", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "完美"
    ),

    Exercise(
        id = "u184_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "indah / anggun / merdu",
        sentenceWithBlank = "优美 (________)",
        targetHanzi = "优美",
        targetPinyin = "yōuměi",
        correctAnswer = "youmei",
        keyboardKeys = listOf("y", "o", "u", "m", "e", "i", "a", "n", "g", "h", "s", "t"),
        audioToSpeak = "优美"
    ),

    Exercise(
        id = "u184_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 场 演出 配合 默契 ， 几乎 找不到 任何 瑕疵 ， 非常 完美 。",
        targetPinyin = "Zhè chǎng yǎnchū pèihé mòqì , jīhū zhǎobudào rènhé xiácī , fēicháng wánměi .",
        targetTranslation = "Pertunjukan ini sangat kompak, hampir tanpa cela, sungguh sempurna.",
        correctAnswer = "Pertunjukan ini sangat kompak, hampir tanpa cela, sungguh sempurna.",
        audioToSpeak = "这场演出配合默契，几乎找不到任何瑕疵，非常完美。",
        options = listOf(
            "Pertunjukan ini sangat kompak, hampir tanpa cela, sungguh sempurna.",
            "Pemandangan danau di pagi hari sangat indah dan tenang.",
            "Pameran ini diikuti oleh sangat banyak perusahaan kreatif.",
            "Setelah berlatih rutin, pelafalannya perlahan semakin alami."
        )
    ),

    Exercise(
        id = "u184_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 首 钢琴曲 的 旋律 优美 动听 ， 让 人 放松 。",
        targetPinyin = "Zhè shǒu gāngqínqǔ de xuánlǜ yōuměi dòngtīng , ràng rén fàngsōng .",
        targetTranslation = "Melodi lagu piano ini indah dan merdu, membuat orang merasa rileks.",
        correctAnswer = "Melodi lagu piano ini indah dan merdu, membuat orang merasa rileks.",
        illustrationRes = 0,
        audioToSpeak = "这首钢琴曲的旋律优美动听，让人放松。",
        options = listOf(
            "Melodi lagu piano ini indah dan merdu, membuat orang merasa rileks.",
            "Liburan akhir pekan ini berakhir dengan sempurna.",
            "Sangat banyak penonton mengantre di depan gedung bioskop.",
            "Cuaca musim semi perlahan mulai menghangat."
        )
    ),

    Exercise(
        id = "u184_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca dan pemandangan hari ini berpadu dengan sangat sempurna!",
        targetHanzi = "今天 的 天气 和 风景 搭配 得 太 完美 了 ！",
        targetPinyin = "Jīntiān de tiānqì hé fēngjǐng dāpèi de tài wánměi le !",
        wordChips = listOf("今天:Jīntiān", "的:de", "天气:tiānqì", "和:hé", "风景:fēngjǐng", "搭配:dāpèi", "得:de", "太:tài", "完美:wánměi", "了:le", "！:!"),
        correctAnswer = "今天,的,天气,和,风景,搭配,得,太,完美,了,！",
        illustrationRes = 0,
        audioToSpeak = "今天的天气和风景搭配得太完美了！"
    ),

    Exercise(
        id = "u184_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lingkungan di kampus sangat indah, di mana-mana ada pohon hijau dan bunga segar.",
        targetHanzi = "校园 里 环境 优美 ， 到处 是 绿树 和 鲜花 。",
        targetPinyin = "Xiàoyuán lǐ huánjìng yōuměi , dàochù shì lǜshù hé xiānhuā .",
        wordChips = listOf("校园:Xiàoyuán", "里:lǐ", "环境:huánjìng", "优美:yōuměi", "，:,", "到处:dàochù", "是:shì", "绿树:lǜshù", "和:hé", "鲜花:xiānhuā", "。:."),
        correctAnswer = "校园,里,环境,优美,，,到处,是,绿树,和,鲜花,。",
        audioToSpeak = "校园里环境优美，到处是绿树和鲜花。"
    ),

    Exercise(
        id = "u184_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tak ada manusia yang sempurna, tak perlu mengejar kesempurnaan secara berlebihan.",
        targetHanzi = "人无完人 ， 不必 过度 追求 完美 。",
        targetPinyin = "Rénwúwánrén , búbì guòdù zhuīqiú wánměi .",
        wordChips = listOf("人无完人:Rénwúwánrén", "，:,", "不必:búbì", "过度:guòdù", "追求:zhuīqiú", "完美:wánměi", "。:."),
        correctAnswer = "人无完人,，,不必,过度,追求,完美,。",
        audioToSpeak = "人无完人，不必过度追求完美。"
    )
)

val bab184Stage5Part2Exercises = listOf(
    Exercise(
        id = "u184_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众多",
        targetPinyin = "zhòngduō",
        targetTranslation = "sangat banyak",
        correctAnswer = "sangat banyak",
        audioToSpeak = "众多",
        pictureOptions = listOf(
            PictureOption("u184_s5_p2_opt1_1", "sangat banyak", "", R.drawable.art_edu_school, true),
            PictureOption("u184_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u184_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u184_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u184_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逐渐",
        targetPinyin = "zhújiàn",
        targetTranslation = "berangsur-angsur / perlahan",
        correctAnswer = "berangsur-angsur / perlahan",
        audioToSpeak = "逐渐",
        pictureOptions = listOf(
            PictureOption("u184_s5_p2_opt2_1", "berangsur-angsur / perlahan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u184_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u184_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u184_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u184_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s5_p2_m3_1", "完美", "wánměi", "sempurna"),
            MatchPairItem("u184_s5_p2_m3_2", "优美", "yōuměi", "indah / anggun / merdu"),
            MatchPairItem("u184_s5_p2_m3_3", "众多", "zhòngduō", "sangat banyak"),
            MatchPairItem("u184_s5_p2_m3_4", "逐渐", "zhújiàn", "berangsur-angsur / perlahan")
        )
    ),

    Exercise(
        id = "u184_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat banyak",
        sentenceWithBlank = "众多 (________)",
        targetHanzi = "众多",
        targetPinyin = "zhòngduō",
        correctAnswer = "zhongduo",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "u", "a", "e", "i", "s", "t"),
        audioToSpeak = "众多"
    ),

    Exercise(
        id = "u184_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berangsur-angsur / perlahan",
        sentenceWithBlank = "逐渐 (________)",
        targetHanzi = "逐渐",
        targetPinyin = "zhújiàn",
        correctAnswer = "zhujian",
        keyboardKeys = listOf("z", "h", "u", "j", "i", "a", "n", "e", "o", "g", "s", "t"),
        audioToSpeak = "逐渐"
    ),

    Exercise(
        id = "u184_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 历史 名城 拥有 众多 著名 的 名胜古迹 。",
        targetPinyin = "Zhè zuò lìshǐ míngchéng yōngyǒu zhòngduō zhùmíng de míngshènggǔjì .",
        targetTranslation = "Kota bersejarah ini memiliki sangat banyak situs wisata terkenal.",
        correctAnswer = "Kota bersejarah ini memiliki sangat banyak situs wisata terkenal.",
        audioToSpeak = "这座历史名城拥有众多著名的名胜古迹。",
        options = listOf(
            "Kota bersejarah ini memiliki sangat banyak situs wisata terkenal.",
            "Dengan kesabaran, ia perlahan menguasai keterampilan baru.",
            "Hasil akhir proyek ini sungguh sempurna.",
            "Gerakan tarian klasik itu sangat anggun dan indah."
        )
    ),

    Exercise(
        id = "u184_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 几 个 月 的 适应 ， 我 逐渐 习惯 了 这里 的 生活 。",
        targetPinyin = "Jīngguò jǐ ge yuè de shìyìng , wǒ zhújiàn xíguàn le zhèlǐ de shēnghuó .",
        targetTranslation = "Setelah beberapa bulan beradaptasi, saya berangsur-angsur terbiasa dengan hidup di sini.",
        correctAnswer = "Setelah beberapa bulan beradaptasi, saya berangsur-angsur terbiasa dengan hidup di sini.",
        illustrationRes = 0,
        audioToSpeak = "经过几个月的适应，我逐渐习惯了这里的生活。",
        options = listOf(
            "Setelah beberapa bulan beradaptasi, saya berangsur-angsur terbiasa dengan hidup di sini.",
            "Banyak sekali peserta mendaftar lomba maraton tahun ini.",
            "Rencana perjalanan ini disusun dengan sempurna.",
            "Taman bunga ini pemandangannya sangat indah."
        )
    ),

    Exercise(
        id = "u184_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena jumlah pendaftar sangat banyak, acara menambah sesi kedua.",
        targetHanzi = "由于 报名 人数 众多 ， 活动 增设 了 第二 场 。",
        targetPinyin = "Yóuyú bàomíng rénshù zhòngduō , huódòng zēngshè le dì'èr chǎng .",
        wordChips = listOf("由于:Yóuyú", "报名:bàomíng", "人数:rénshù", "众多:zhòngduō", "，:,", "活动:huódòng", "增设:zēngshè", "了:le", "第二:dì'èr", "场:chǎng", "。:."),
        correctAnswer = "由于,报名,人数,众多,，,活动,增设,了,第二,场,。",
        illustrationRes = 0,
        audioToSpeak = "由于报名人数众多，活动增设了第二场。"
    ),

    Exercise(
        id = "u184_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim semi telah tiba, suhu udara sedang berangsur-angsur naik kembali.",
        targetHanzi = "春天 来 了 ， 气温 正在 逐渐 回升 。",
        targetPinyin = "Chūntiān lái le , qìwēn zhèngzài zhújiàn huíshēng .",
        wordChips = listOf("春天:Chūntiān", "来:lái", "了:le", "，:,", "气温:qìwēn", "正在:zhèngzài", "逐渐:zhújiàn", "回升:huíshēng", "。:."),
        correctAnswer = "春天,来,了,，,气温,正在,逐渐,回升,。",
        audioToSpeak = "春天来了，气温正在逐渐回升。"
    ),

    Exercise(
        id = "u184_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seiring bertambahnya interaksi, semua orang perlahan menjadi teman baik.",
        targetHanzi = "随着 交流 增多 ， 大家 逐渐 成为 了 好 朋友 。",
        targetPinyin = "Suízhe jiāoliú zēngduō , dàjiā zhújiàn chéngwéi le hǎo péngyou .",
        wordChips = listOf("随着:Suízhe", "交流:jiāoliú", "增多:zēngduō", "，:,", "大家:dàjiā", "逐渐:zhújiàn", "成为:chéngwéi", "了:le", "好:hǎo", "朋友:péngyou", "。:."),
        correctAnswer = "随着,交流,增多,，,大家,逐渐,成为,了,好,朋友,。",
        audioToSpeak = "随着交流增多，大家逐渐成为了好朋友。"
    )
)
