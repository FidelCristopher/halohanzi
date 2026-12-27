package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 134 (New HSK 5) — Stage 4: 命运, 年代, 年纪, 擅长
val bab134Stage4Part1Exercises = listOf(
    Exercise(
        id = "u134_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "命运",
        targetPinyin = "mìngyùn",
        targetTranslation = "nasib / takdir",
        correctAnswer = "nasib / takdir",
        audioToSpeak = "命运",
        pictureOptions = listOf(
            PictureOption("u134_s4_p1_q1_o_1", "nasib / takdir", "", R.drawable.art_gram_future, true),
            PictureOption("u134_s4_p1_q1_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u134_s4_p1_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s4_p1_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u134_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年代",
        targetPinyin = "niándài",
        targetTranslation = "era / dekade",
        correctAnswer = "era / dekade",
        audioToSpeak = "年代",
        pictureOptions = listOf(
            PictureOption("u134_s4_p1_q2_o_1", "era / dekade", "", R.drawable.art_time_clock, true),
            PictureOption("u134_s4_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u134_s4_p1_q2_o_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u134_s4_p1_q2_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u134_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s4_p1_q3_1", "命运", "mìngyùn", "nasib / takdir"),
            MatchPairItem("u134_s4_p1_q3_2", "年代", "niándài", "era / dekade"),
            MatchPairItem("u134_s4_p1_q3_3", "掌握", "zhǎngwò", "menguasai"),
            MatchPairItem("u134_s4_p1_q3_4", "历史", "lìshǐ", "sejarah")
        )
    ),

    Exercise(
        id = "u134_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nasib / takdir",
        sentenceWithBlank = "命运 (________)",
        targetHanzi = "命运",
        targetPinyin = "mìngyùn",
        correctAnswer = "mingyun",
        keyboardKeys = listOf("m", "i", "n", "g", "y", "u", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "命运"
    ),

    Exercise(
        id = "u134_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "era / dekade",
        sentenceWithBlank = "年代 (________)",
        targetHanzi = "年代",
        targetPinyin = "niándài",
        correctAnswer = "niandai",
        keyboardKeys = listOf("n", "i", "a", "d", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "年代"
    ),

    Exercise(
        id = "u134_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 始终 相信 命运 掌握 在 自己 勤劳 的 双手 里",
        targetPinyin = "Wǒ shǐzhōng xiāngxìn mìngyùn zhǎngwò zài zìjǐ qínláo de shuāngshǒu lǐ",
        targetTranslation = "Saya selalu percaya bahwa nasib berada di genggaman tangan kita sendiri yang tekun.",
        options = listOf(
            "Saya selalu percaya bahwa nasib berada di genggaman tangan kita sendiri yang tekun.",
            "Saya selalu membawa botol air minum sendiri setiap kali pergi berolahraga pagi.",
            "Saya selalu menyempatkan diri menelepon orang tua di kampung setiap akhir pekan.",
            "Saya selalu memeriksa prakiraan cuaca di ponsel sebelum berangkat ke kantor."
        ),
        correctAnswer = "Saya selalu percaya bahwa nasib berada di genggaman tangan kita sendiri yang tekun.",
        audioToSpeak = "我始终相信命运掌握在自己勤劳的双手里。"
    ),

    Exercise(
        id = "u134_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 首 经典 老歌 是 上 世纪 八十 年代 非常 流行 的",
        targetPinyin = "Zhè shǒu jīngdiǎn lǎogē shì shàng shìjì bāshí niándài fēicháng liúxíng de",
        targetTranslation = "Lagu lama klasik ini sangat populer pada era tahun delapan puluhan abad lalu.",
        options = listOf(
            "Lagu lama klasik ini sangat populer pada era tahun delapan puluhan abad lalu.",
            "Kedai bakmi kecil ini sudah berdiri di sudut jalan sejak musim semi lalu.",
            "Taman bermain baru ini ramai dikunjungi anak-anak setiap hari libur nasional.",
            "Kamus saku ini sangat praktis dibawa bepergian ke luar negeri untuk belajar."
        ),
        correctAnswer = "Lagu lama klasik ini sangat populer pada era tahun delapan puluhan abad lalu.",
        audioToSpeak = "这首经典老歌是上世纪八十年代非常流行的。"
    ),

    Exercise(
        id = "u134_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "通过 刻苦 学习 他 凭 自己 的 努力 改变 了 命运",
        targetPinyin = "Tōngguò kèkǔ xuéxí tā píng zìjǐ de nǔlì gǎibiàn le mìngyùn",
        targetTranslation = "Melalui belajar giat, ia mengubah nasibnya berkat usahanya sendiri.",
        sentenceWithBlank = "Melalui belajar giat, ia mengubah ________ berkat usahanya sendiri.",
        options = listOf("nasibnya", "usianya", "eranya", "tahapnya"),
        correctAnswer = "nasibnya",
        audioToSpeak = "通过刻苦学习他凭自己的努力改变了命运。"
    ),

    Exercise(
        id = "u134_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bangunan bersejarah itu dibangun pada era tahun lima puluhan.",
        targetHanzi = "那 座 建筑 建 于 五十 年代",
        targetPinyin = "Nà zuò jiànzhù jiàn yú wǔshí niándài",
        wordChips = listOf("那:Nà", "座:zuò", "建筑:jiànzhù", "建:jiàn", "于:yú", "五十:wǔshí", "年代:niándài"),
        correctAnswer = "那,座,建筑,建,于,五十,年代",
        illustrationRes = 0,
        audioToSpeak = "那座建筑建于五十年代。"
    ),

    Exercise(
        id = "u134_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus berani menentukan nasib masa depan kita sendiri.",
        targetHanzi = "我们 要 用 行动 掌握 自己 的 命运",
        targetPinyin = "Wǒmen yào yòng xíngdòng zhǎngwò zìjǐ de mìngyùn",
        wordChips = listOf("我们:Wǒmen", "要:yào", "用:yòng", "行动:xíngdòng", "掌握:zhǎngwò", "自己:zìjǐ", "的:de", "命运:mìngyùn"),
        correctAnswer = "我们,要,用,行动,掌握,自己,的,命运",
        audioToSpeak = "我们要用行动掌握自己的命运。"
    )
)

val bab134Stage4Part2Exercises = listOf(
    Exercise(
        id = "u134_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年纪",
        targetPinyin = "niánjì",
        targetTranslation = "usia / umur",
        correctAnswer = "usia / umur",
        audioToSpeak = "年纪",
        pictureOptions = listOf(
            PictureOption("u134_s4_p2_q1_o_1", "usia / umur", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u134_s4_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u134_s4_p2_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u134_s4_p2_q1_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u134_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "擅长",
        targetPinyin = "shàncháng",
        targetTranslation = "mahir / pandai dalam",
        correctAnswer = "mahir / pandai dalam",
        audioToSpeak = "擅长",
        pictureOptions = listOf(
            PictureOption("u134_s4_p2_q2_o_1", "mahir / pandai dalam", "", R.drawable.art_hobby_painting, true),
            PictureOption("u134_s4_p2_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u134_s4_p2_q2_o_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u134_s4_p2_q2_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u134_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s4_p2_q3_1", "年纪", "niánjì", "usia / umur"),
            MatchPairItem("u134_s4_p2_q3_2", "擅长", "shàncháng", "mahir dalam"),
            MatchPairItem("u134_s4_p2_q3_3", "老人", "lǎorén", "lansia"),
            MatchPairItem("u134_s4_p2_q3_4", "画画", "huàhuà", "melukis")
        )
    ),

    Exercise(
        id = "u134_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "usia / umur",
        sentenceWithBlank = "年纪 (________)",
        targetHanzi = "年纪",
        targetPinyin = "niánjì",
        correctAnswer = "nianji",
        keyboardKeys = listOf("n", "i", "a", "j", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "年纪"
    ),

    Exercise(
        id = "u134_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mahir / pandai dalam",
        sentenceWithBlank = "擅长 (________)",
        targetHanzi = "擅长",
        targetPinyin = "shàncháng",
        correctAnswer = "shanchang",
        keyboardKeys = listOf("s", "h", "a", "n", "c", "g", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "擅长"
    ),

    Exercise(
        id = "u134_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 虽然 上 了 年纪 但 每天 依然 坚持 打 太极拳",
        targetPinyin = "Yéye suīrán shàng le niánjì dàn měitiān yīrán jiānchí dǎ tàijíquán",
        targetTranslation = "Meskipun kakek sudah lanjut usia, beliau tetap rutin berlatih taichi setiap hari.",
        options = listOf(
            "Meskipun kakek sudah lanjut usia, beliau tetap rutin berlatih taichi setiap hari.",
            "Meskipun cuaca hari ini agak mendung, kami tetap jadi pergi piknik ke taman.",
            "Meskipun jaraknya cukup jauh, ia tetap memilih bersepeda menuju tempat kerja.",
            "Meskipun jadwalnya sangat padat, ia tetap menyempatkan diri membaca buku malam ini."
        ),
        correctAnswer = "Meskipun kakek sudah lanjut usia, beliau tetap rutin berlatih taichi setiap hari.",
        audioToSpeak = "爷爷虽然上了年纪但每天依然坚持打太极拳。"
    ),

    Exercise(
        id = "u134_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 特别 擅长 烹饪 各种 家常菜 朋友 们 都 爱 去 她 家 吃饭",
        targetPinyin = "Tā tèbié shàncháng pēngrèn gèzhǒng jiāchángcài péngyou men dōu ài qù tā jiā chīfàn",
        targetTranslation = "Ia sangat mahir memasak aneka masakan rumahan, teman-teman suka makan di rumahnya.",
        options = listOf(
            "Ia sangat mahir memasak aneka masakan rumahan, teman-teman suka makan di rumahnya.",
            "Ia sangat rajin menata koleksi buku di rak ruang baca setiap akhir pekan.",
            "Ia sangat senang berjalan-jalan di tepi pantai sambil menikmati angin sore.",
            "Ia sangat teliti memeriksa setiap angka dalam laporan keuangan bulanan kantor."
        ),
        correctAnswer = "Ia sangat mahir memasak aneka masakan rumahan, teman-teman suka makan di rumahnya.",
        audioToSpeak = "她特别擅长烹饪各种家常菜朋友们都爱去她家吃饭。"
    ),

    Exercise(
        id = "u134_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每 个 人 都 有 自己 擅长 的 领域 不必 盲目 攀比",
        targetPinyin = "Měi gè rén dōu yǒu zìjǐ shàncháng de lǐngyù búbì mángmù pānbǐ",
        targetTranslation = "Setiap orang memiliki bidang yang dikuasainya, tidak perlu membanding-bandingkan secara buta.",
        sentenceWithBlank = "Setiap orang memiliki bidang yang ________, tidak perlu membanding-bandingkan secara buta.",
        options = listOf("dikuasainya", "diperpanjang", "disiram", "berusia"),
        correctAnswer = "dikuasainya",
        audioToSpeak = "每个人都有自己擅长的领域不必盲目攀比。"
    ),

    Exercise(
        id = "u134_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek sudah lanjut usia, jadi berjalan harus lebih pelan dan hati-hati.",
        targetHanzi = "老人 年纪 大 了 走路 要 慢 一点",
        targetPinyin = "Lǎorén niánjì dà le zǒulù yào màn yìdiǎn",
        wordChips = listOf("老人:Lǎorén", "年纪:niánjì", "大:dà", "了:le", "走路:zǒulù", "要:yào", "慢:màn", "一点:yìdiǎn"),
        correctAnswer = "老人,年纪,大,了,走路,要,慢,一点",
        illustrationRes = 0,
        audioToSpeak = "老人年纪大了走路要慢一点。"
    ),

    Exercise(
        id = "u134_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuanku sangat mahir bermain piano dan melukis.",
        targetHanzi = "我 妹妹 很 擅长 弹 钢琴 和 画画",
        targetPinyin = "Wǒ mèimei hěn shàncháng tán gāngqín hé huàhuà",
        wordChips = listOf("我:Wǒ", "妹妹:mèimei", "很:hěn", "擅长:shàncháng", "弹:tán", "钢琴:gāngqín", "和:hé", "画画:huàhuà"),
        correctAnswer = "我,妹妹,很,擅长,弹,钢琴,和,画画",
        audioToSpeak = "我妹妹很擅长弹钢琴和画画。"
    )
)
