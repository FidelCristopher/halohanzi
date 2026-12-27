package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 145 (New HSK 5) — Stage 5: 色彩, 响声, 音量, 紫
val bab145Stage5Part1Exercises = listOf(
    Exercise(
        id = "u145_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "色彩",
        targetPinyin = "sècǎi",
        targetTranslation = "warna / nuansa warna",
        correctAnswer = "warna / nuansa warna",
        audioToSpeak = "色彩",
        pictureOptions = listOf(
            PictureOption("u145_s5_p1_q1_o_1", "warna / nuansa warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u145_s5_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u145_s5_p1_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u145_s5_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u145_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "响声",
        targetPinyin = "xiǎngshēng",
        targetTranslation = "suara bunyi / gemuruh",
        correctAnswer = "suara bunyi / gemuruh",
        audioToSpeak = "响声",
        pictureOptions = listOf(
            PictureOption("u145_s5_p1_q2_o_1", "suara bunyi / gemuruh", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u145_s5_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u145_s5_p1_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u145_s5_p1_q2_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u145_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s5_p1_q3_1", "色彩", "sècǎi", "nuansa warna"),
            MatchPairItem("u145_s5_p1_q3_2", "响声", "xiǎngshēng", "bunyi / suara"),
            MatchPairItem("u145_s5_p1_q3_3", "鲜艳", "xiānyàn", "cerah / mencolok"),
            MatchPairItem("u145_s5_p1_q3_4", "清脆", "qīngcuì", "nyaring / jernih")
        )
    ),

    Exercise(
        id = "u145_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna / nuansa warna",
        sentenceWithBlank = "色彩 (________)",
        targetHanzi = "色彩",
        targetPinyin = "sècǎi",
        correctAnswer = "secai",
        keyboardKeys = listOf("s", "e", "c", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "色彩"
    ),

    Exercise(
        id = "u145_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suara bunyi / gemuruh",
        sentenceWithBlank = "响声 (________)",
        targetHanzi = "响声",
        targetPinyin = "xiǎngshēng",
        correctAnswer = "xiangsheng",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "s", "h", "e", "o", "u", "b", "d"),
        audioToSpeak = "响声"
    ),

    Exercise(
        id = "u145_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 的 山林 色彩 斑斓 金黄 火红 与 翠绿 交织 在一起",
        targetPinyin = "Qiūtiān de shānlín sècǎi bānlán jīnhuáng huǒhóng yǔ cuìlǜ jiāozhī zàiyìqǐ",
        targetTranslation = "Hutan pegunungan di musim gugur penuh nuansa warna: kuning emas, merah menyala, dan hijau berpadu.",
        options = listOf(
            "Hutan pegunungan di musim gugur penuh nuansa warna: kuning emas, merah menyala, dan hijau berpadu.",
            "Perpustakaan kota di akhir pekan sangat ramai oleh pelajar yang meminjam buku bacaan.",
            "Restoran lokal di dekat pelabuhan menyajikan sup ikan hangat yang sangat segar.",
            "Stasiun kereta cepat di pinggir kota dilengkapi ruang tunggu yang luas dan terang."
        ),
        correctAnswer = "Hutan pegunungan di musim gugur penuh nuansa warna: kuning emas, merah menyala, dan hijau berpadu.",
        audioToSpeak = "秋天的山林色彩斑斓金黄火红与翠绿交织在一起。"
    ),

    Exercise(
        id = "u145_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "微风 吹动 屋檐 下 的 风铃 发出 一 阵 清脆 悦耳 的 响声",
        targetPinyin = "Wēifēng chuīdòng wūyán xià de fēnglíng fāchū yí zhèn qīngcuì yuèěr de xiǎngshēng",
        targetTranslation = "Angin sepoi-sepoi menggerakkan lonceng angin di bawah atap, mengeluarkan bunyi nyaring yang merdu.",
        options = listOf(
            "Angin sepoi-sepoi menggerakkan lonceng angin di bawah atap, mengeluarkan bunyi nyaring yang merdu.",
            "Matahari pagi menyinari kebun sayur di belakang rumah, membuat embun pagi berkilauan.",
            "Petugas taman merapikan jalan setapak yang dipenuhi daun gugur sejak pukul enam pagi.",
            "Keluarga kami berkumpul di ruang tamu sambil menikmati buah segar dan teh hangat."
        ),
        correctAnswer = "Angin sepoi-sepoi menggerakkan lonceng angin di bawah atap, mengeluarkan bunyi nyaring yang merdu.",
        audioToSpeak = "微风吹动屋檐下的风铃发出一阵清脆悦耳的响声。"
    ),

    Exercise(
        id = "u145_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 幅 风景画 的 色彩 搭配 非常 柔和 令 人 赏心悦目",
        targetPinyin = "Zhè fú fēngjǐnghuà de sècǎi dāpèi fēicháng róuhé lìng rén shǎngxīnyuèmù",
        targetTranslation = "Perpaduan warna lukisan pemandangan ini sangat lembut dan menyejukkan mata.",
        sentenceWithBlank = "Perpaduan ________ lukisan pemandangan ini sangat lembut dan menyejukkan mata.",
        options = listOf("warna", "volume", "debu", "mentimun"),
        correctAnswer = "warna",
        audioToSpeak = "这幅风景画的色彩搭配非常柔和令人赏心悦目。"
    ),

    Exercise(
        id = "u145_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tiba-tiba terdengar suara bunyi ranting patah di luar jendela.",
        targetHanzi = "窗外 突然 传来 一 声 清脆 的 响声",
        targetPinyin = "Chuāngwài tūrán chuánlái yì shēng qīngcuì de xiǎngshēng",
        wordChips = listOf("窗外:Chuāngwài", "突然:tūrán", "传来:chuánlái", "一:yì", "声:shēng", "清脆:qīngcuì", "的:de", "响声:xiǎngshēng"),
        correctAnswer = "窗外,突然,传来,一,声,清脆,的,响声",
        illustrationRes = 0,
        audioToSpeak = "窗外突然传来一声清脆的响声。"
    ),

    Exercise(
        id = "u145_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bunga-bunga di kebun raya menambah nuansa warna yang indah.",
        targetHanzi = "鲜花 为 公园 增添 了 丰富 色彩",
        targetPinyin = "Xiānhuā wèi gōngyuán zēngtiān le fēngfù sècǎi",
        wordChips = listOf("鲜花:Xiānhuā", "为:wèi", "公园:gōngyuán", "增添:zēngtiān", "了:le", "丰富:fēngfù", "色彩:sècǎi"),
        correctAnswer = "鲜花,为,公园,增添,了,丰富,色彩",
        audioToSpeak = "鲜花为公园增添了丰富色彩。"
    )
)

val bab145Stage5Part2Exercises = listOf(
    Exercise(
        id = "u145_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音量",
        targetPinyin = "yīnliàng",
        targetTranslation = "volume suara",
        correctAnswer = "volume suara",
        audioToSpeak = "音量",
        pictureOptions = listOf(
            PictureOption("u145_s5_p2_q1_o_1", "volume suara", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u145_s5_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u145_s5_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u145_s5_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u145_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紫",
        targetPinyin = "zǐ",
        targetTranslation = "ungu",
        correctAnswer = "ungu",
        audioToSpeak = "紫",
        pictureOptions = listOf(
            PictureOption("u145_s5_p2_q2_o_1", "ungu", "", R.drawable.art_nature_flower, true),
            PictureOption("u145_s5_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u145_s5_p2_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u145_s5_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u145_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s5_p2_q3_1", "音量", "yīnliàng", "volume suara"),
            MatchPairItem("u145_s5_p2_q3_2", "紫", "zǐ", "ungu"),
            MatchPairItem("u145_s5_p2_q3_3", "调低", "tiáodī", "mengecilkan"),
            MatchPairItem("u145_s5_p2_q3_4", "葡萄", "pútao", "anggur")
        )
    ),

    Exercise(
        id = "u145_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "volume suara",
        sentenceWithBlank = "音量 (________)",
        targetHanzi = "音量",
        targetPinyin = "yīnliàng",
        correctAnswer = "yinliang",
        keyboardKeys = listOf("y", "i", "n", "l", "a", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "音量"
    ),

    Exercise(
        id = "u145_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ungu",
        sentenceWithBlank = "紫 (________)",
        targetHanzi = "紫",
        targetPinyin = "zǐ",
        correctAnswer = "zi",
        keyboardKeys = listOf("z", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "紫"
    ),

    Exercise(
        id = "u145_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 公共 交通 工具 上 听 音乐 请 戴 耳机 或 调低 音量",
        targetPinyin = "Zài gōnggòng jiāotōng gōngjù shàng tīng yīnyuè qǐng dài ěrjī huò tiáodī yīnliàng",
        targetTranslation = "Saat mendengarkan musik di transportasi umum, harap pakai earphone atau kecilkan volume.",
        options = listOf(
            "Saat mendengarkan musik di transportasi umum, harap pakai earphone atau kecilkan volume.",
            "Saat berolahraga di taman pagi hari, harap bawa botol air minum agar tidak dehidrasi.",
            "Saat berkunjung ke kebun raya kota, harap jaga kebersihan dan jangan memetik bunga.",
            "Saat memasak makan malam di rumah, harap periksa kembali api kompor setelah selesai."
        ),
        correctAnswer = "Saat mendengarkan musik di transportasi umum, harap pakai earphone atau kecilkan volume.",
        audioToSpeak = "在公共交通工具上听音乐请戴耳机或调低音量。"
    ),

    Exercise(
        id = "u145_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山谷 里 成片 的 紫 色 薰衣草 盛开 时 宛如 梦幻 的 花海",
        targetPinyin = "Shāngǔ lǐ chéngpiàn de zǐ sè xūnyīcǎo shèngkāi shí wǎnrú mènghuàn de huāhǎi",
        targetTranslation = "Hamparan bunga lavender warna ungu di lembah saat mekar bagaikan lautan bunga yang memukau.",
        options = listOf(
            "Hamparan bunga lavender warna ungu di lembah saat mekar bagaikan lautan bunga yang memukau.",
            "Deretan lampu jalan di jembatan kota saat malam hari tampak sangat terang dan rapi.",
            "Koleksi buku cerita anak di ruang baca perpustakaan sangat disukai para pelajar.",
            "Hidangan sup hangat di kedai sudut jalan sangat cocok dinikmati saat hujan sore."
        ),
        correctAnswer = "Hamparan bunga lavender warna ungu di lembah saat mekar bagaikan lautan bunga yang memukau.",
        audioToSpeak = "山谷里成片的紫色薰衣草盛开时宛如梦幻的花海。"
    ),

    Exercise(
        id = "u145_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "夜 深 了 请 把 电视 的 音量 调小 一点 别 吵着 邻居",
        targetPinyin = "Yè shēn le qǐng bǎ diànshì de yīnliàng tiáoxiǎo yìdiǎn bié chǎozhe línjū",
        targetTranslation = "Sudah larut malam, tolong kecilkan sedikit volume televisi agar tidak mengganggu tetangga.",
        sentenceWithBlank = "Sudah larut malam, tolong kecilkan sedikit ________ televisi agar tidak mengganggu tetangga.",
        options = listOf("volume", "cahaya", "warna", "debu"),
        correctAnswer = "volume",
        audioToSpeak = "夜深了请把电视的音量调小一点别吵着邻居。"
    ),

    Exercise(
        id = "u145_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anggur ungu di kebun buah ini rasanya manis dan berair.",
        targetHanzi = "果园 里 的 紫 葡萄 又 甜 又 多汁",
        targetPinyin = "Guǒyuán lǐ de zǐ pútao yòu tián yòu duōzhī",
        wordChips = listOf("果园:Guǒyuán", "里:lǐ", "的:de", "紫:zǐ", "葡萄:pútao", "又:yòu", "甜:tián", "又:yòu", "多汁:duōzhī"),
        correctAnswer = "果园,里,的,紫,葡萄,又,甜,又,多汁",
        illustrationRes = 0,
        audioToSpeak = "果园里的紫葡萄又甜又多汁。"
    ),

    Exercise(
        id = "u145_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong besarkan sedikit volume pengeras suara agar terdengar jelas.",
        targetHanzi = "请 把 音响 的 音量 调高 一点",
        targetPinyin = "Qǐng bǎ yīnxiǎng de yīnliàng tiáogāo yìdiǎn",
        wordChips = listOf("请:Qǐng", "把:bǎ", "音响:yīnxiǎng", "的:de", "音量:yīnliàng", "调高:tiáogāo", "一点:yìdiǎn"),
        correctAnswer = "请,把,音响,的,音量,调高,一点",
        audioToSpeak = "请把音响的音量调高一点。"
    )
)
