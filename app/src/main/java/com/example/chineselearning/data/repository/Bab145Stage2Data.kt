package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 145 (New HSK 5) — Stage 2: 灯光, 躲, 光明, 光线
val bab145Stage2Part1Exercises = listOf(
    Exercise(
        id = "u145_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灯光",
        targetPinyin = "dēngguāng",
        targetTranslation = "cahaya lampu",
        correctAnswer = "cahaya lampu",
        audioToSpeak = "灯光",
        pictureOptions = listOf(
            PictureOption("u145_s2_p1_q1_o_1", "cahaya lampu", "", R.drawable.art_sun_morning, true),
            PictureOption("u145_s2_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u145_s2_p1_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u145_s2_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u145_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "躲",
        targetPinyin = "duǒ",
        targetTranslation = "bersembunyi / berlindung / menghindar",
        correctAnswer = "bersembunyi / berlindung / menghindar",
        audioToSpeak = "躲",
        pictureOptions = listOf(
            PictureOption("u145_s2_p1_q2_o_1", "bersembunyi / berlindung / menghindar", "", R.drawable.art_cloth_umbrella, true),
            PictureOption("u145_s2_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u145_s2_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u145_s2_p1_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u145_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s2_p1_q3_1", "灯光", "dēngguāng", "cahaya lampu"),
            MatchPairItem("u145_s2_p1_q3_2", "躲", "duǒ", "berlindung / menghindar"),
            MatchPairItem("u145_s2_p1_q3_3", "柔和", "róuhé", "lembut"),
            MatchPairItem("u145_s2_p1_q3_4", "躲雨", "duǒyǔ", "berteduh dari hujan")
        )
    ),

    Exercise(
        id = "u145_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cahaya lampu",
        sentenceWithBlank = "灯光 (________)",
        targetHanzi = "灯光",
        targetPinyin = "dēngguāng",
        correctAnswer = "dengguang",
        keyboardKeys = listOf("d", "e", "n", "g", "u", "a", "i", "o", "b", "h", "j", "l"),
        audioToSpeak = "灯光"
    ),

    Exercise(
        id = "u145_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersembunyi / berlindung / menghindar",
        sentenceWithBlank = "躲 (________)",
        targetHanzi = "躲",
        targetPinyin = "duǒ",
        correctAnswer = "duo",
        keyboardKeys = listOf("d", "u", "o", "a", "e", "i", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "躲"
    ),

    Exercise(
        id = "u145_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夜晚 河畔 柔和 的 灯光 倒映 在 水面 上 格外 迷人",
        targetPinyin = "Yèwǎn hépàn róuhé de dēngguāng dàoyìng zài shuǐmiàn shàng géwài mírén",
        targetTranslation = "Di malam hari, cahaya lampu tepi sungai yang lembut memantul di permukaan air, sangat mempesona.",
        options = listOf(
            "Di malam hari, cahaya lampu tepi sungai yang lembut memantul di permukaan air, sangat mempesona.",
            "Di pagi hari, pasar tradisional di ujung jalan sudah ramai oleh warga yang berbelanja.",
            "Di siang hari, perpustakaan kota menyediakan pendingin ruangan yang sejuk dan nyaman.",
            "Di sore hari, anak-anak bermain bola dengan riang di lapangan rumput dekat sekolah."
        ),
        correctAnswer = "Di malam hari, cahaya lampu tepi sungai yang lembut memantul di permukaan air, sangat mempesona.",
        audioToSpeak = "夜晚河畔柔和的灯光倒映在水面上格外迷人。"
    ),

    Exercise(
        id = "u145_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "突然 下起 了 阵雨 行人 们 纷纷 跑 进 走廊 里 躲 雨",
        targetPinyin = "Tūrán xiàqǐ le zhènyǔ xíngrén men fēnfēn pǎo jìn zǒuláng lǐ duǒ yǔ",
        targetTranslation = "Hujan rintik turun mendadak, para pejalan kaki bergegas berlari ke koridor untuk berteduh.",
        options = listOf(
            "Hujan rintik turun mendadak, para pejalan kaki bergegas berlari ke koridor untuk berteduh.",
            "Matahari terbit perlahan, para pendaki segera mengeluarkan kamera untuk mengambil foto.",
            "Bel istirahat berbunyi, para siswa segera menuju kantin untuk membeli makan siang.",
            "Kereta cepat tiba di peron, para penumpang turun dengan tertib membawa koper masing-masing."
        ),
        correctAnswer = "Hujan rintik turun mendadak, para pejalan kaki bergegas berlari ke koridor untuk berteduh.",
        audioToSpeak = "突然下起了阵雨行人们纷纷跑进走廊里躲雨。"
    ),

    Exercise(
        id = "u145_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "书房 里 温暖 的 灯光 让 人 晚上 看书 时 感到 非常 安心",
        targetPinyin = "Shūfáng lǐ wēnnuǎn de dēngguāng ràng rén wǎnshang kànshū shí gǎndào fēicháng ānxīn",
        targetTranslation = "Cahaya lampu hangat di ruang baca membuat orang merasa sangat tenang saat membaca malam hari.",
        sentenceWithBlank = "________ hangat di ruang baca membuat orang merasa sangat tenang saat membaca malam hari.",
        options = listOf("Cahaya lampu", "Volume", "Mentimun", "Rona wajah"),
        correctAnswer = "Cahaya lampu",
        audioToSpeak = "书房里温暖的灯光让人晚上看书时感到非常安心。"
    ),

    Exercise(
        id = "u145_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak kucing itu bersembunyi di bawah sofa saat mendengar suara petir.",
        targetHanzi = "小猫 害怕 雷声 躲 到 沙发 下面 了",
        targetPinyin = "Xiǎomāo hàipà léishēng duǒ dào shāfā xiàmiàn le",
        wordChips = listOf("小猫:Xiǎomāo", "害怕:hàipà", "雷声:léishēng", "躲:duǒ", "到:dào", "沙发:shāfā", "下面:xiàmiàn", "了:le"),
        correctAnswer = "小猫,害怕,雷声,躲,到,沙发,下面,了",
        illustrationRes = 0,
        audioToSpeak = "小猫害怕雷声躲到沙发下面了。"
    ),

    Exercise(
        id = "u145_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cahaya lampu di panggung konser malam ini sangat indah.",
        targetHanzi = "今晚 舞台 上 的 灯光 非常 绚丽",
        targetPinyin = "Jīnwǎn wǔtái shàng de dēngguāng fēicháng xuànlì",
        wordChips = listOf("今晚:Jīnwǎn", "舞台:wǔtái", "上:shàng", "的:de", "灯光:dēngguāng", "非常:fēicháng", "绚丽:xuànlì"),
        correctAnswer = "今晚,舞台,上,的,灯光,非常,绚丽",
        audioToSpeak = "今晚舞台上的灯光非常绚丽。"
    )
)

val bab145Stage2Part2Exercises = listOf(
    Exercise(
        id = "u145_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光明",
        targetPinyin = "guāngmíng",
        targetTranslation = "terang benderang / cerah (masa depan)",
        correctAnswer = "terang benderang / cerah (masa depan)",
        audioToSpeak = "光明",
        pictureOptions = listOf(
            PictureOption("u145_s2_p2_q1_o_1", "terang benderang / cerah (masa depan)", "", R.drawable.art_weather_sunny, true),
            PictureOption("u145_s2_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u145_s2_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u145_s2_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u145_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光线",
        targetPinyin = "guāngxiàn",
        targetTranslation = "cahaya / sinar",
        correctAnswer = "cahaya / sinar",
        audioToSpeak = "光线",
        pictureOptions = listOf(
            PictureOption("u145_s2_p2_q2_o_1", "cahaya / sinar", "", R.drawable.art_sun_morning, true),
            PictureOption("u145_s2_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u145_s2_p2_q2_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u145_s2_p2_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u145_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s2_p2_q3_1", "光明", "guāngmíng", "cerah / terang"),
            MatchPairItem("u145_s2_p2_q3_2", "光线", "guāngxiàn", "cahaya / sinar"),
            MatchPairItem("u145_s2_p2_q3_3", "前途", "qiántú", "masa depan"),
            MatchPairItem("u145_s2_p2_q3_4", "充足", "chōngzú", "cukup / melimpah")
        )
    ),

    Exercise(
        id = "u145_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terang benderang / cerah (masa depan)",
        sentenceWithBlank = "光明 (________)",
        targetHanzi = "光明",
        targetPinyin = "guāngmíng",
        correctAnswer = "guangming",
        keyboardKeys = listOf("g", "u", "a", "n", "m", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "光明"
    ),

    Exercise(
        id = "u145_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cahaya / sinar",
        sentenceWithBlank = "光线 (________)",
        targetHanzi = "光线",
        targetPinyin = "guāngxiàn",
        correctAnswer = "guangxian",
        keyboardKeys = listOf("g", "u", "a", "n", "x", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "光线"
    ),

    Exercise(
        id = "u145_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "绿色 环保 产业 符合 时代 趋势 前景 非常 光明",
        targetPinyin = "Lǜsè huánbǎo chǎnyè fúhé shídài qūshì qiánjǐng fēicháng guāngmíng",
        targetTranslation = "Industri hijau ramah lingkungan sesuai dengan tren zaman dan prospeknya sangat cerah.",
        options = listOf(
            "Industri hijau ramah lingkungan sesuai dengan tren zaman dan prospeknya sangat cerah.",
            "Jalur kereta cepat baru menghubungkan dua kota pelabuhan hanya dalam satu jam.",
            "Restoran keluarga di sudut jalan selalu menyajikan sayuran segar setiap hari.",
            "Perpustakaan umum di pusat kota membuka kelas bercerita untuk anak-anak setiap Minggu."
        ),
        correctAnswer = "Industri hijau ramah lingkungan sesuai dengan tren zaman dan prospeknya sangat cerah.",
        audioToSpeak = "绿色环保产业符合时代趋势前景非常光明。"
    ),

    Exercise(
        id = "u145_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 柔和 的 光线 透过 树叶 的 缝隙 洒 在 林间 小路 上",
        targetPinyin = "Qīngchén róuhé de guāngxiàn tòuguò shùyè de fèngxì sǎ zài línjiān xiǎolù shàng",
        targetTranslation = "Cahaya pagi yang lembut menembus celah dedaunan dan menyinari jalan setapak di hutan.",
        options = listOf(
            "Cahaya pagi yang lembut menembus celah dedaunan dan menyinari jalan setapak di hutan.",
            "Angin laut yang segar bertiup pelan menemani para nelayan merapikan jaring ikan.",
            "Aroma roti panggang yang hangat tercium dari dapur saat ibu menyiapkan sarapan.",
            "Suara air mengalir di sungai kecil terdengar sangat menenangkan di sore hari."
        ),
        correctAnswer = "Cahaya pagi yang lembut menembus celah dedaunan dan menyinari jalan setapak di hutan.",
        audioToSpeak = "清晨柔和的光线透过树叶的缝隙洒在林间小路上。"
    ),

    Exercise(
        id = "u145_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 间 朝南 的 画室 采光 极好 白天 光线 非常 充足",
        targetPinyin = "Zhè jiān cháonán de huàshì cǎiguāng jíhǎo báitiān guāngxiàn fēicháng chōngzú",
        targetTranslation = "Studio lukis menghadap selatan ini pencahayaannya sangat baik, siang hari cahayanya melimpah.",
        sentenceWithBlank = "Studio lukis menghadap selatan ini pencahayaannya sangat baik, siang hari ________ melimpah.",
        options = listOf("cahayanya", "volumenya", "warnanya", "suaranya"),
        correctAnswer = "cahayanya",
        audioToSpeak = "这间朝南的画室采光极好白天光线非常充足。"
    ),

    Exercise(
        id = "u145_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan pernah menyerah, di balik kesulitan selalu ada harapan cerah.",
        targetHanzi = "坚持 下去 未来 一定 一片 光明",
        targetPinyin = "Jiānchí xiàqù wèilái yídìng yípiàn guāngmíng",
        wordChips = listOf("坚持:Jiānchí", "下去:xiàqù", "未来:wèilái", "一定:yídìng", "一片:yípiàn", "光明:guāngmíng"),
        correctAnswer = "坚持,下去,未来,一定,一片,光明",
        illustrationRes = 0,
        audioToSpeak = "坚持下去未来一定一片光明。"
    ),

    Exercise(
        id = "u145_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cahaya matahari pagi di ruang tamu ini sangat terang dan hangat.",
        targetHanzi = "客厅 早晨 的 光线 明亮 又 温暖",
        targetPinyin = "Kètīng zǎochen de guāngxiàn míngliàng yòu wēnnuǎn",
        wordChips = listOf("客厅:Kètīng", "早晨:zǎochen", "的:de", "光线:guāngxiàn", "明亮:míngliàng", "又:yòu", "温暖:wēnnuǎn"),
        correctAnswer = "客厅,早晨,的,光线,明亮,又,温暖",
        audioToSpeak = "客厅早晨的光线明亮又温暖。"
    )
)
