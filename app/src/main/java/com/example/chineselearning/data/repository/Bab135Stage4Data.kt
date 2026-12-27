package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 135 (New HSK 5) — Stage 4: 失眠, 睡眠, 体力, 尾巴
val bab135Stage4Part1Exercises = listOf(
    Exercise(
        id = "u135_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失眠",
        targetPinyin = "shīmián",
        targetTranslation = "insomnia / susah tidur",
        correctAnswer = "insomnia / susah tidur",
        audioToSpeak = "失眠",
        pictureOptions = listOf(
            PictureOption("u135_s4_p1_q1_o_1", "insomnia / susah tidur", "", R.drawable.art_med_headache, true),
            PictureOption("u135_s4_p1_q1_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u135_s4_p1_q1_o_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u135_s4_p1_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u135_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "睡眠",
        targetPinyin = "shuìmián",
        targetTranslation = "tidur / kualitas tidur",
        correctAnswer = "tidur / kualitas tidur",
        audioToSpeak = "睡眠",
        pictureOptions = listOf(
            PictureOption("u135_s4_p1_q2_o_1", "tidur / kualitas tidur", "", R.drawable.art_action_sleep, true),
            PictureOption("u135_s4_p1_q2_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u135_s4_p1_q2_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u135_s4_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u135_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s4_p1_q3_1", "失眠", "shīmián", "insomnia / susah tidur"),
            MatchPairItem("u135_s4_p1_q3_2", "睡眠", "shuìmián", "tidur"),
            MatchPairItem("u135_s4_p1_q3_3", "压力", "yālì", "stres / tekanan"),
            MatchPairItem("u135_s4_p1_q3_4", "质量", "zhìliàng", "kualitas")
        )
    ),

    Exercise(
        id = "u135_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "insomnia / susah tidur",
        sentenceWithBlank = "失眠 (________)",
        targetHanzi = "失眠",
        targetPinyin = "shīmián",
        correctAnswer = "shimian",
        keyboardKeys = listOf("s", "h", "i", "m", "a", "n", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "失眠"
    ),

    Exercise(
        id = "u135_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidur / kualitas tidur",
        sentenceWithBlank = "睡眠 (________)",
        targetHanzi = "睡眠",
        targetPinyin = "shuìmián",
        correctAnswer = "shuimian",
        keyboardKeys = listOf("s", "h", "u", "i", "m", "a", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "睡眠"
    ),

    Exercise(
        id = "u135_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 工作 压力 太 大 他 已经 连续 好 几 晚 失眠 了",
        targetPinyin = "Zuìjìn gōngzuò yālì tài dà tā yǐjīng liánxù hǎo jǐ wǎn shīmián le",
        targetTranslation = "Belakangan ini tekanan kerja terlalu besar, ia sudah beberapa malam berturut-turut mengalami insomnia.",
        options = listOf(
            "Belakangan ini tekanan kerja terlalu besar, ia sudah beberapa malam berturut-turut mengalami insomnia.",
            "Belakangan ini cuaca pagi sangat cerah, banyak warga pergi bersepeda di tepi sungai.",
            "Belakangan ini harga buah lokal turun, ibu membeli banyak jeruk manis di pasar.",
            "Belakangan ini kafe baru itu sangat populer, setiap sore kursinya selalu penuh."
        ),
        correctAnswer = "Belakangan ini tekanan kerja terlalu besar, ia sudah beberapa malam berturut-turut mengalami insomnia.",
        audioToSpeak = "最近工作压力太大他已经连续好几晚失眠了。"
    ),

    Exercise(
        id = "u135_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "睡前 少 看 手机 听 些 轻音乐 有助于 提高 睡眠 质量",
        targetPinyin = "Shuìqián shǎo kàn shǒujī tīng xiē qīngyīnyuè yǒuzhùyú tígāo shuìmián zhìliàng",
        targetTranslation = "Mengurangi melihat ponsel dan mendengarkan musik lembut sebelum tidur membantu meningkatkan kualitas tidur.",
        options = listOf(
            "Mengurangi melihat ponsel dan mendengarkan musik lembut sebelum tidur membantu meningkatkan kualitas tidur.",
            "Membawa tas belanja kain sendiri saat ke pasar membantu mengurangi sampah plastik.",
            "Menyusun daftar prioritas kerja setiap pagi membantu menyelesaikan tugas lebih cepat.",
            "Berlatih berbicara bahasa asing setiap hari membantu melancarkan pelafalan dengan cepat."
        ),
        correctAnswer = "Mengurangi melihat ponsel dan mendengarkan musik lembut sebelum tidur membantu meningkatkan kualitas tidur.",
        audioToSpeak = "睡前少看手机听些轻音乐有助于提高睡眠质量。"
    ),

    Exercise(
        id = "u135_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚上 喝 太 浓 的 咖啡 很 容易 引起 夜间 失眠",
        targetPinyin = "Wǎnshang hē tài nóng de kāfēi hěn róngyì yǐnqǐ yèjiān shīmián",
        targetTranslation = "Minum kopi terlalu kental di malam hari sangat mudah menyebabkan insomnia.",
        sentenceWithBlank = "Minum kopi terlalu kental di malam hari sangat mudah menyebabkan ________.",
        options = listOf("insomnia", "mitologi", "ekor", "stamina"),
        correctAnswer = "insomnia",
        audioToSpeak = "晚上喝太浓的咖啡很容易引起夜间失眠。"
    ),

    Exercise(
        id = "u135_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang dewasa umumnya membutuhkan tujuh hingga delapan jam tidur setiap malam.",
        targetHanzi = "成年人 每晚 需要 充足 的 睡眠",
        targetPinyin = "Chéngniánrén měiwǎn xūyào chōngzú de shuìmián",
        wordChips = listOf("成年人:Chéngniánrén", "每晚:měiwǎn", "需要:xūyào", "充足:chōngzú", "的:de", "睡眠:shuìmián"),
        correctAnswer = "成年人,每晚,需要,充足,的,睡眠",
        illustrationRes = 0,
        audioToSpeak = "成年人每晚需要充足的睡眠。"
    ),

    Exercise(
        id = "u135_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minum segelas susu hangat sebelum tidur dapat membantu mengatasi insomnia.",
        targetHanzi = "睡前 喝 杯 热 牛奶 能 缓解 失眠",
        targetPinyin = "Shuìqián hē bēi rè niúnǎi néng huǎnjiě shīmián",
        wordChips = listOf("睡前:Shuìqián", "喝:hē", "杯:bēi", "热:rè", "牛奶:niúnǎi", "能:néng", "缓解:huǎnjiě", "失眠:shīmián"),
        correctAnswer = "睡前,喝,杯,热,牛奶,能,缓解,失眠",
        audioToSpeak = "睡前喝杯热牛奶能缓解失眠。"
    )
)

val bab135Stage4Part2Exercises = listOf(
    Exercise(
        id = "u135_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体力",
        targetPinyin = "tǐlì",
        targetTranslation = "stamina / tenaga fisik",
        correctAnswer = "stamina / tenaga fisik",
        audioToSpeak = "体力",
        pictureOptions = listOf(
            PictureOption("u135_s4_p2_q1_o_1", "stamina / tenaga fisik", "", R.drawable.art_sport_running, true),
            PictureOption("u135_s4_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u135_s4_p2_q1_o_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u135_s4_p2_q1_o_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u135_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尾巴",
        targetPinyin = "wěiba",
        targetTranslation = "ekor",
        correctAnswer = "ekor",
        audioToSpeak = "尾巴",
        pictureOptions = listOf(
            PictureOption("u135_s4_p2_q2_o_1", "ekor", "", R.drawable.art_nature_bird, true),
            PictureOption("u135_s4_p2_q2_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u135_s4_p2_q2_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u135_s4_p2_q2_o_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u135_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s4_p2_q3_1", "体力", "tǐlì", "stamina / tenaga fisik"),
            MatchPairItem("u135_s4_p2_q3_2", "尾巴", "wěiba", "ekor"),
            MatchPairItem("u135_s4_p2_q3_3", "爬山", "páshān", "mendaki gunung"),
            MatchPairItem("u135_s4_p2_q3_4", "小狗", "xiǎogǒu", "anak anjing")
        )
    ),

    Exercise(
        id = "u135_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stamina / tenaga fisik",
        sentenceWithBlank = "体力 (________)",
        targetHanzi = "体力",
        targetPinyin = "tǐlì",
        correctAnswer = "tili",
        keyboardKeys = listOf("t", "i", "l", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "体力"
    ),

    Exercise(
        id = "u135_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ekor",
        sentenceWithBlank = "尾巴 (________)",
        targetHanzi = "尾巴",
        targetPinyin = "wěiba",
        correctAnswer = "weiba",
        keyboardKeys = listOf("w", "e", "i", "b", "a", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "尾巴"
    ),

    Exercise(
        id = "u135_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爬山 是 一 项 非常 消耗 体力 的 户外 运动 要 带 足 饮用水",
        targetPinyin = "Páshān shì yí xiàng fēicháng xiāohào tǐlì de hùwài yùndòng yào dài zú yǐnyòngshuǐ",
        targetTranslation = "Mendaki gunung adalah olahraga luar ruang yang sangat menguras stamina, harus membawa cukup air minum.",
        options = listOf(
            "Mendaki gunung adalah olahraga luar ruang yang sangat menguras stamina, harus membawa cukup air minum.",
            "Membaca novel adalah hobi santai yang sangat menyenangkan dilakukan saat hari hujan.",
            "Memasak sup hangat adalah cara sederhana untuk menyambut keluarga pulang kerja.",
            "Mengunjungi museum adalah kegiatan edukatif yang cocok untuk akhir pekan bersama anak."
        ),
        correctAnswer = "Mendaki gunung adalah olahraga luar ruang yang sangat menguras stamina, harus membawa cukup air minum.",
        audioToSpeak = "爬山是一项非常消耗体力的户外运动要带足饮用水。"
    ),

    Exercise(
        id = "u135_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小狗 见到 主人 回家 高兴 得 不停 地 摇 着 尾巴",
        targetPinyin = "Xiǎogǒu jiàndào zhǔrén huíjiā gāoxìng de bùtíng de yáo zhe wěiba",
        targetTranslation = "Anak anjing itu melihat pemiliknya pulang dan dengan gembira terus mengibaskan ekornya.",
        options = listOf(
            "Anak anjing itu melihat pemiliknya pulang dan dengan gembira terus mengibaskan ekornya.",
            "Burung kecil itu hinggap di dahan pohon sambil berkicau merdu di pagi hari.",
            "Adik kecil itu tersenyum lebar saat menerima hadiah buku gambar dari kakek.",
            "Koki muda itu menata potongan buah segar dengan rapi di atas kue tart."
        ),
        correctAnswer = "Anak anjing itu melihat pemiliknya pulang dan dengan gembira terus mengibaskan ekornya.",
        audioToSpeak = "小狗见到主人回家高兴得不停地摇着尾巴。"
    ),

    Exercise(
        id = "u135_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坚持 长跑 锻炼 半年 后 我 的 体力 比 以前 好 多 了",
        targetPinyin = "Jiānchí chángpǎo duànliàn bànnián hòu wǒ de tǐlì bǐ yǐqián hǎo duō le",
        targetTranslation = "Setelah rutin berlatih lari jarak jauh setengah tahun, staminaku jauh lebih baik dari sebelumnya.",
        sentenceWithBlank = "Setelah rutin berlatih lari jarak jauh setengah tahun, ________ jauh lebih baik dari sebelumnya.",
        options = listOf("staminaku", "insomniaku", "mitologiku", "ekorku"),
        correctAnswer = "staminaku",
        audioToSpeak = "坚持长跑锻炼半年后我的体力比以前好多了。"
    ),

    Exercise(
        id = "u135_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kucing putih kecil itu memiliki ekor yang panjang dan berbulu lembut.",
        targetHanzi = "那 只 小白猫 的 尾巴 又 长 又 软",
        targetPinyin = "Nà zhī xiǎobáimāo de wěiba yòu cháng yòu ruǎn",
        wordChips = listOf("那:Nà", "只:zhī", "小白猫:xiǎobáimāo", "的:de", "尾巴:wěiba", "又:yòu", "长:cháng", "又:yòu", "软:ruǎn"),
        correctAnswer = "那,只,小白猫,的,尾巴,又,长,又,软",
        illustrationRes = 0,
        audioToSpeak = "那只小白猫的尾巴又长又软。"
    ),

    Exercise(
        id = "u135_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Istirahat cukup setelah berolahraga penting untuk memulihkan stamina.",
        targetHanzi = "运动 后 适当 休息 能 快速 恢复 体力",
        targetPinyin = "Yùndòng hòu shìdàng xiūxi néng kuàisù huīfù tǐlì",
        wordChips = listOf("运动:Yùndòng", "后:hòu", "适当:shìdàng", "休息:xiūxi", "能:néng", "快速:kuàisù", "恢复:huīfù", "体力:tǐlì"),
        correctAnswer = "运动,后,适当,休息,能,快速,恢复,体力",
        audioToSpeak = "运动后适当休息能快速恢复体力。"
    )
)
