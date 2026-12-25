package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 120 (New HSK 5) — Stage 4: 面积, 说服, 搜, 调皮
val bab120Stage4Part1Exercises = listOf(
    Exercise(
        id = "u120_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面积",
        targetPinyin = "miànjī",
        targetTranslation = "luas wilayah",
        correctAnswer = "luas wilayah",
        audioToSpeak = "面积",
        pictureOptions = listOf(
            PictureOption("u120_s4_p1_q1_o_1", "luas wilayah", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u120_s4_p1_q1_o_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u120_s4_p1_q1_o_3", "kalender pekan", "", R.drawable.art_cal_week_cycle, false),
            PictureOption("u120_s4_p1_q1_o_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u120_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说服",
        targetPinyin = "shuōfú",
        targetTranslation = "membujuk / meyakinkan",
        correctAnswer = "membujuk / meyakinkan",
        audioToSpeak = "说服",
        pictureOptions = listOf(
            PictureOption("u120_s4_p1_q2_o_1", "membujuk / meyakinkan", "", R.drawable.art_two_friends, true),
            PictureOption("u120_s4_p1_q2_o_2", "cuaca hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u120_s4_p1_q2_o_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u120_s4_p1_q2_o_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u120_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s4_p1_q3_1", "面积", "miànjī", "luas wilayah"),
            MatchPairItem("u120_s4_p1_q3_2", "说服", "shuōfú", "membujuk / meyakinkan"),
            MatchPairItem("u120_s4_p1_q3_3", "平方米", "píngfāngmǐ", "meter persegi"),
            MatchPairItem("u120_s4_p1_q3_4", "理由", "lǐyóu", "alasan")
        )
    ),

    Exercise(
        id = "u120_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luas wilayah",
        sentenceWithBlank = "面积 (________)",
        targetHanzi = "面积",
        targetPinyin = "miànjī",
        correctAnswer = "mianji",
        keyboardKeys = listOf("m", "i", "a", "n", "j", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "面积"
    ),

    Exercise(
        id = "u120_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membujuk / meyakinkan",
        sentenceWithBlank = "说服 (________)",
        targetHanzi = "说服",
        targetPinyin = "shuōfú",
        correctAnswer = "shuofu",
        keyboardKeys = listOf("s", "h", "u", "o", "f", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "说服"
    ),

    Exercise(
        id = "u120_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 新建 城市 公园 的 绿化 面积 非常 广阔",
        targetPinyin = "Zhè zuò xīnjiàn chéngshì gōngyuán de lǜhuà miànjī fēicháng guǎngkuò",
        targetTranslation = "Luas area hijau taman kota yang baru dibangun ini sangat lapang.",
        options = listOf(
            "Luas area hijau taman kota yang baru dibangun ini sangat lapang.",
            "Jumlah koleksi buku perpustakaan universitas ini sangat banyak.",
            "Kualitas layanan transportasi bandara ini sangat memuaskan.",
            "Pemandangan matahari terbenam di pantai barat ini sangat menawan."
        ),
        correctAnswer = "Luas area hijau taman kota yang baru dibangun ini sangat lapang.",
        audioToSpeak = "这座新建城市公园的绿化面积非常广阔。"
    ),

    Exercise(
        id = "u120_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 用 充分 的 数据 终于 说服 了 投资 团队",
        targetPinyin = "Tā yòng chōngfèn de shùjù zhōngyú shuōfú le tóuzī tuánduì",
        targetTranslation = "Dengan data yang kuat, ia akhirnya berhasil meyakinkan tim investor.",
        options = listOf(
            "Dengan data yang kuat, ia akhirnya berhasil meyakinkan tim investor.",
            "Dengan latihan rutin, ia akhirnya berhasil menyelesaikan lomba maraton.",
            "Dengan bantuan peta digital, ia akhirnya menemukan restoran tersembunyi itu.",
            "Dengan kesabaran tinggi, ia akhirnya memperbaiki jam dinding antik itu."
        ),
        correctAnswer = "Dengan data yang kuat, ia akhirnya berhasil meyakinkan tim investor.",
        audioToSpeak = "他用充分的数据终于说服了投资团队。"
    ),

    Exercise(
        id = "u120_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 套 三居室 公寓 的 实用 面积 超过 一百 平方米",
        targetPinyin = "Zhè tào sānjūshì gōngyù de shíyòng miànjī chāoguò yìbǎi píngfāngmǐ",
        targetTranslation = "Luas efektif apartemen tiga kamar ini melebihi seratus meter persegi.",
        sentenceWithBlank = "________ efektif apartemen tiga kamar ini melebihi seratus meter persegi.",
        options = listOf("Luas", "Gaya", "Warna", "Harga"),
        correctAnswer = "Luas",
        audioToSpeak = "这套三居室公寓的实用面积超过一百平方米。"
    ),

    Exercise(
        id = "u120_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya akhirnya berhasil membujuk ayah untuk rutin periksa kesehatan.",
        targetHanzi = "我 终于 说服 爸爸 去 体检",
        targetPinyin = "Wǒ zhōngyú shuōfú bàba qù tǐjiǎn",
        wordChips = listOf("我:Wǒ", "终于:zhōngyú", "说服:shuōfú", "爸爸:bàba", "去:qù", "体检:tǐjiǎn"),
        correctAnswer = "我,终于,说服,爸爸,去,体检",
        illustrationRes = 0,
        audioToSpeak = "我终于说服爸爸去体检。"
    ),

    Exercise(
        id = "u120_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Luas ruangan pameran busana ini cukup menampung ribuan pengunjung.",
        targetHanzi = "这 间 展厅 的 面积 非常 大",
        targetPinyin = "Zhè jiān zhǎntīng de miànjī fēicháng dà",
        wordChips = listOf("这:Zhè", "间:jiān", "展厅:zhǎntīng", "的:de", "面积:miànjī", "非常:fēicháng", "大:dà"),
        correctAnswer = "这,间,展厅,的,面积,非常,大",
        audioToSpeak = "这间展厅的面积非常大。"
    )
)

val bab120Stage4Part2Exercises = listOf(
    Exercise(
        id = "u120_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搜",
        targetPinyin = "sōu",
        targetTranslation = "mencari / menelusuri",
        correctAnswer = "mencari / menelusuri",
        audioToSpeak = "搜",
        pictureOptions = listOf(
            PictureOption("u120_s4_p2_q1_o_1", "mencari / menelusuri", "", R.drawable.art_digi_internet, true),
            PictureOption("u120_s4_p2_q1_o_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u120_s4_p2_q1_o_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u120_s4_p2_q1_o_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u120_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调皮",
        targetPinyin = "tiáopí",
        targetTranslation = "nakal / usil",
        correctAnswer = "nakal / usil",
        audioToSpeak = "调皮",
        pictureOptions = listOf(
            PictureOption("u120_s4_p2_q2_o_1", "nakal / usil", "", R.drawable.art_child_boy, true),
            PictureOption("u120_s4_p2_q2_o_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u120_s4_p2_q2_o_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u120_s4_p2_q2_o_4", "nenek", "", R.drawable.art_fam_grandmother, false)
        )
    ),

    Exercise(
        id = "u120_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s4_p2_q3_1", "搜", "sōu", "mencari / menelusuri"),
            MatchPairItem("u120_s4_p2_q3_2", "调皮", "tiáopí", "nakal / usil"),
            MatchPairItem("u120_s4_p2_q3_3", "网上", "wǎngshàng", "daring / internet"),
            MatchPairItem("u120_s4_p2_q3_4", "可爱", "kě'ài", "lucu")
        )
    ),

    Exercise(
        id = "u120_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencari / menelusuri",
        sentenceWithBlank = "搜 (________)",
        targetHanzi = "搜",
        targetPinyin = "sōu",
        correctAnswer = "sou",
        keyboardKeys = listOf("s", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "搜"
    ),

    Exercise(
        id = "u120_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nakal / usil",
        sentenceWithBlank = "调皮 (________)",
        targetHanzi = "调皮",
        targetPinyin = "tiáopí",
        correctAnswer = "tiaopi",
        keyboardKeys = listOf("t", "i", "a", "o", "p", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "调皮"
    ),

    Exercise(
        id = "u120_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 不懂 的 词语 可以 在 手机 上 搜 一下",
        targetPinyin = "Yùdào bùdǒng de cíyǔ kěyǐ zài shǒujī shang sōu yíxià",
        targetTranslation = "Saat menemui kata yang tidak dipahami, kamu bisa menelusurinya di ponsel.",
        options = listOf(
            "Saat menemui kata yang tidak dipahami, kamu bisa menelusurinya di ponsel.",
            "Saat merasa lelah belajar, kamu bisa beristirahat sepuluh menit di balkon.",
            "Saat cuaca mulai mendung, kamu sebaiknya membawa payung lipat di tas.",
            "Saat makan bersama teman, kamu bisa memesan beberapa hidangan untuk berbagi."
        ),
        correctAnswer = "Saat menemui kata yang tidak dipahami, kamu bisa menelusurinya di ponsel.",
        audioToSpeak = "遇到不懂的词语可以在手机上搜一下。"
    ),

    Exercise(
        id = "u120_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 只 调皮 的 小猫 总是 喜欢 追着 毛线球 跑",
        targetPinyin = "Zhè zhī tiáopí de xiǎomāo zǒngshì xǐhuan zhuīzhe máoxiànqiú pǎo",
        targetTranslation = "Anak kucing yang usil ini selalu suka berlari mengejar bola benang wol.",
        options = listOf(
            "Anak kucing yang usil ini selalu suka berlari mengejar bola benang wol.",
            "Burung kecil yang ceria ini selalu berkicau merdu di pagi hari.",
            "Kelinci putih yang jinak ini selalu makan wortel segar di halaman.",
            "Anak anjing yang setia ini selalu menunggu pemiliknya di depan pintu."
        ),
        correctAnswer = "Anak kucing yang usil ini selalu suka berlari mengejar bola benang wol.",
        audioToSpeak = "这只调皮的小猫总是喜欢追着毛线球跑。"
    ),

    Exercise(
        id = "u120_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小 弟弟 虽然 有点 调皮 但 非常 聪明 善良",
        targetPinyin = "Xiǎo dìdi suīrán yǒudiǎn tiáopí dàn fēicháng cōngming shànliáng",
        targetTranslation = "Adik kecil meskipun agak usil, tetapi sangat cerdas dan baik hati.",
        sentenceWithBlank = "Adik kecil meskipun agak ________, tetapi sangat cerdas dan baik hati.",
        options = listOf("usil", "sibuk", "formal", "luas"),
        correctAnswer = "usil",
        audioToSpeak = "小弟弟虽然有点调皮但非常聪明善良。"
    ),

    Exercise(
        id = "u120_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita cari resep masakan sehat di internet bersama-sama.",
        targetHanzi = "我们 在 网上 搜 一下 菜谱",
        targetPinyin = "Wǒmen zài wǎngshàng sōu yíxià càipǔ",
        wordChips = listOf("我们:Wǒmen", "在:zài", "网上:wǎngshàng", "搜:sōu", "一下:yíxià", "菜谱:càipǔ"),
        correctAnswer = "我们,在,网上,搜,一下,菜谱",
        illustrationRes = 0,
        audioToSpeak = "我们在网上搜一下菜谱。"
    ),

    Exercise(
        id = "u120_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak laki-laki yang usil itu membuat seluruh ruangan tertawa.",
        targetHanzi = "那个 调皮 的 孩子 非常 可爱",
        targetPinyin = "Nàgè tiáopí de háizi fēicháng kě'ài",
        wordChips = listOf("那个:Nàgè", "调皮:tiáopí", "的:de", "孩子:háizi", "非常:fēicháng", "可爱:kě'ài"),
        correctAnswer = "那个,调皮,的,孩子,非常,可爱",
        audioToSpeak = "那个调皮的孩子非常可爱。"
    )
)
