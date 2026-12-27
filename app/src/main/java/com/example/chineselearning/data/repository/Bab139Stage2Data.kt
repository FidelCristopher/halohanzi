package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 139 (New HSK 5) — Stage 2: 大象, 猴子, 蝴蝶, 宽
val bab139Stage2Part1Exercises = listOf(
    Exercise(
        id = "u139_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大象",
        targetPinyin = "dàxiàng",
        targetTranslation = "gajah",
        correctAnswer = "gajah",
        audioToSpeak = "大象",
        pictureOptions = listOf(
            PictureOption("u139_s2_p1_q1_o_1", "gajah", "", R.drawable.art_tour_travel, true),
            PictureOption("u139_s2_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u139_s2_p1_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u139_s2_p1_q1_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u139_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "猴子",
        targetPinyin = "hóuzi",
        targetTranslation = "monyet",
        correctAnswer = "monyet",
        audioToSpeak = "猴子",
        pictureOptions = listOf(
            PictureOption("u139_s2_p1_q2_o_1", "monyet", "", R.drawable.art_nature_bird, true),
            PictureOption("u139_s2_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u139_s2_p1_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u139_s2_p1_q2_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u139_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s2_p1_q3_1", "大象", "dàxiàng", "gajah"),
            MatchPairItem("u139_s2_p1_q3_2", "猴子", "hóuzi", "monyet"),
            MatchPairItem("u139_s2_p1_q3_3", "鼻子", "bízi", "belalai / hidung"),
            MatchPairItem("u139_s2_p1_q3_4", "聪明", "cōngming", "cerdas")
        )
    ),

    Exercise(
        id = "u139_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gajah",
        sentenceWithBlank = "大象 (________)",
        targetHanzi = "大象",
        targetPinyin = "dàxiàng",
        correctAnswer = "daxiang",
        keyboardKeys = listOf("d", "a", "x", "i", "n", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "大象"
    ),

    Exercise(
        id = "u139_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "monyet",
        sentenceWithBlank = "猴子 (________)",
        targetHanzi = "猴子",
        targetPinyin = "hóuzi",
        correctAnswer = "houzi",
        keyboardKeys = listOf("h", "o", "u", "z", "i", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "猴子"
    ),

    Exercise(
        id = "u139_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大象 不仅 体型 庞大 记忆力 也 非常 惊人 还 很 温和",
        targetPinyin = "Dàxiàng bùjǐn tǐxíng pángdà jìyìlì yě fēicháng jīngrén hái hěn wēnhé",
        targetTranslation = "Gajah tidak hanya bertubuh besar, daya ingatnya juga luar biasa dan sifatnya lembut.",
        options = listOf(
            "Gajah tidak hanya bertubuh besar, daya ingatnya juga luar biasa dan sifatnya lembut.",
            "Kereta cepat tidak hanya melaju kencang, kursinya juga sangat empuk dan nyaman.",
            "Perpustakaan baru tidak hanya berarsitektur indah, koleksi bukunya juga sangat lengkap.",
            "Restoran keluarga tidak hanya berharga ramah, pelayanannya juga cepat dan sopan."
        ),
        correctAnswer = "Gajah tidak hanya bertubuh besar, daya ingatnya juga luar biasa dan sifatnya lembut.",
        audioToSpeak = "大象不仅体型庞大记忆力也非常惊人还很温和。"
    ),

    Exercise(
        id = "u139_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "几 只 活泼 的 猴子 在 树枝 间 灵活 地 跳 来 跳 去",
        targetPinyin = "Jǐ zhī huópō de hóuzi zài shùzhī jiān línghuó de tiào lái tiào qù",
        targetTranslation = "Beberapa ekor monyet yang lincah melompat-lompat dengan gesit di antara dahan pohon.",
        options = listOf(
            "Beberapa ekor monyet yang lincah melompat-lompat dengan gesit di antara dahan pohon.",
            "Beberapa pelajar yang rajin berdiskusi dengan tenang di sudut ruang baca kampus.",
            "Beberapa perahu nelayan berlayar perlahan kembali ke pelabuhan menjelang senja.",
            "Beberapa warga kompleks berjalan santai mengelilingi taman sambil berbincang hangat."
        ),
        correctAnswer = "Beberapa ekor monyet yang lincah melompat-lompat dengan gesit di antara dahan pohon.",
        audioToSpeak = "几只活泼的猴子在树枝间灵活地跳来跳去。"
    ),

    Exercise(
        id = "u139_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大象 用 长长 的 鼻子 轻轻 卷起 香蕉 放 进 嘴里",
        targetPinyin = "Dàxiàng yòng chángcháng de bízi qīngqīng juǎnqǐ xiāngjiāo fàng jìn zuǐlǐ",
        targetTranslation = "Gajah menggunakan belalainya yang panjang untuk menggulung pisang dengan lembut ke mulutnya.",
        sentenceWithBlank = "________ menggunakan belalainya yang panjang untuk menggulung pisang dengan lembut ke mulutnya.",
        options = listOf("Gajah", "Monyet", "Ular", "Babi"),
        correctAnswer = "Gajah",
        audioToSpeak = "大象用长长的鼻子轻轻卷起香蕉放进嘴里。"
    ),

    Exercise(
        id = "u139_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak sangat senang melihat monyet pintar di kebun binatang.",
        targetHanzi = "孩子 们 很 喜欢 看 聪明 的 猴子",
        targetPinyin = "Háizi men hěn xǐhuan kàn cōngming de hóuzi",
        wordChips = listOf("孩子:Háizi", "们:men", "很:hěn", "喜欢:xǐhuan", "看:kàn", "聪明:cōngming", "的:de", "猴子:hóuzi"),
        correctAnswer = "孩子,们,很,喜欢,看,聪明,的,猴子",
        illustrationRes = 0,
        audioToSpeak = "孩子们很喜欢看聪明的猴子。"
    ),

    Exercise(
        id = "u139_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gajah adalah mamalia darat terbesar yang hidup di bumi.",
        targetHanzi = "大象 是 陆地 上 最大 的 哺乳 动物",
        targetPinyin = "Dàxiàng shì lùdì shàng zuìdà de bǔrǔ dòngwù",
        wordChips = listOf("大象:Dàxiàng", "是:shì", "陆地:lùdì", "上:shàng", "最大:zuìdà", "的:de", "哺乳:bǔrǔ", "动物:dòngwù"),
        correctAnswer = "大象,是,陆地,上,最大,的,哺乳,动物",
        audioToSpeak = "大象是陆地上最大的哺乳动物。"
    )
)

val bab139Stage2Part2Exercises = listOf(
    Exercise(
        id = "u139_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蝴蝶",
        targetPinyin = "húdié",
        targetTranslation = "kupu-kupu",
        correctAnswer = "kupu-kupu",
        audioToSpeak = "蝴蝶",
        pictureOptions = listOf(
            PictureOption("u139_s2_p2_q1_o_1", "kupu-kupu", "", R.drawable.art_nature_flower, true),
            PictureOption("u139_s2_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u139_s2_p2_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u139_s2_p2_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u139_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宽",
        targetPinyin = "kuān",
        targetTranslation = "lebar / luas",
        correctAnswer = "lebar / luas",
        audioToSpeak = "宽",
        pictureOptions = listOf(
            PictureOption("u139_s2_p2_q2_o_1", "lebar / luas", "", R.drawable.art_pos_right, true),
            PictureOption("u139_s2_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u139_s2_p2_q2_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u139_s2_p2_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u139_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s2_p2_q3_1", "蝴蝶", "húdié", "kupu-kupu"),
            MatchPairItem("u139_s2_p2_q3_2", "宽", "kuān", "lebar / luas"),
            MatchPairItem("u139_s2_p2_q3_3", "翅膀", "chìbǎng", "sayap"),
            MatchPairItem("u139_s2_p2_q3_4", "马路", "mǎlù", "jalan raya")
        )
    ),

    Exercise(
        id = "u139_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kupu-kupu",
        sentenceWithBlank = "蝴蝶 (________)",
        targetHanzi = "蝴蝶",
        targetPinyin = "húdié",
        correctAnswer = "hudie",
        keyboardKeys = listOf("h", "u", "d", "i", "e", "a", "o", "b", "g", "j", "l", "m"),
        audioToSpeak = "蝴蝶"
    ),

    Exercise(
        id = "u139_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lebar / luas",
        sentenceWithBlank = "宽 (________)",
        targetHanzi = "宽",
        targetPinyin = "kuān",
        correctAnswer = "kuan",
        keyboardKeys = listOf("k", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "宽"
    ),

    Exercise(
        id = "u139_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "五颜六色 的 蝴蝶 在 盛开 的 花丛 中 翩翩 起舞",
        targetPinyin = "Wǔyánliùsè de húdié zài shèngkāi de huācóng zhōng piānpiān qǐwǔ",
        targetTranslation = "Kupu-kupu berwarna-warni menari-nari dengan indah di antara rumpun bunga yang mekar.",
        options = listOf(
            "Kupu-kupu berwarna-warni menari-nari dengan indah di antara rumpun bunga yang mekar.",
            "Lampu-lampu hias menyala terang di sepanjang jalan utama menjelang malam tahun baru.",
            "Anak-anak bermain bola dengan riang di lapangan rumput hijau pada sore hari.",
            "Mahasiswa berkumpul di aula universitas untuk mendengarkan seminar lingkungan hidup."
        ),
        correctAnswer = "Kupu-kupu berwarna-warni menari-nari dengan indah di antara rumpun bunga yang mekar.",
        audioToSpeak = "五颜六色的蝴蝶在盛开的花丛中翩翩起舞。"
    ),

    Exercise(
        id = "u139_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "拓宽 之后 的 这 条 滨河 步道 又 宽 又 整洁 特别 适合 慢跑",
        targetPinyin = "Tuòkuān zhīhòu de zhè tiáo bīnhé bùdào yòu kuān yòu zhěngjié tèbié shìhé mànpǎo",
        targetTranslation = "Setelah diperlebar, jalur pejalan kaki tepi sungai ini lebar dan rapi, sangat cocok untuk joging.",
        options = listOf(
            "Setelah diperlebar, jalur pejalan kaki tepi sungai ini lebar dan rapi, sangat cocok untuk joging.",
            "Setelah direnovasi, dapur rumah ini terang dan rapi, sangat nyaman untuk memasak.",
            "Setelah dicuci bersih, buah persik ini harum dan manis, sangat segar untuk camilan.",
            "Setelah diperiksa dokter, kondisi tubuhnya sudah membaik dan boleh beristirahat di rumah."
        ),
        correctAnswer = "Setelah diperlebar, jalur pejalan kaki tepi sungai ini lebar dan rapi, sangat cocok untuk joging.",
        audioToSpeak = "拓宽之后的这条滨河步道又宽又整洁特别适合慢跑。"
    ),

    Exercise(
        id = "u139_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 条 河 的 河面 非常 宽 两岸 之间 修 了 一 座 大桥",
        targetPinyin = "Zhè tiáo hé de hémiàn fēicháng kuān liǎngàn zhījiān xiū le yí zuò dàqiáo",
        targetTranslation = "Permukaan sungai ini sangat lebar, dibangun sebuah jembatan besar di antara kedua tepinya.",
        sentenceWithBlank = "Permukaan sungai ini sangat ________, dibangun sebuah jembatan besar di antara kedua tepinya.",
        options = listOf("lebar", "lincah", "hidup", "asing"),
        correctAnswer = "lebar",
        audioToSpeak = "这条河的河面非常宽两岸之间修了一座大桥。"
    ),

    Exercise(
        id = "u139_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seekor kupu-kupu cantik hinggap pelan di atas kelopak bunga.",
        targetHanzi = "一 只 漂亮 的 蝴蝶 停 在 花瓣 上",
        targetPinyin = "Yì zhī piàoliang de húdié tíng zài huābàn shàng",
        wordChips = listOf("一:Yì", "只:zhī", "漂亮:piàoliang", "的:de", "蝴蝶:húdié", "停:tíng", "在:zài", "花瓣:huābàn", "上:shàng"),
        correctAnswer = "一,只,漂亮,的,蝴蝶,停,在,花瓣,上",
        illustrationRes = 0,
        audioToSpeak = "一只漂亮的蝴蝶停在花瓣上。"
    ),

    Exercise(
        id = "u139_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan raya baru di depan taman ini sangat lebar dan nyaman.",
        targetHanzi = "公园 门口 的 新 马路 又 宽 又 平",
        targetPinyin = "Gōngyuán ménkǒu de xīn mǎlù yòu kuān yòu píng",
        wordChips = listOf("公园:Gōngyuán", "门口:ménkǒu", "的:de", "新:xīn", "马路:mǎlù", "又:yòu", "宽:kuān", "又:yòu", "平:píng"),
        correctAnswer = "公园,门口,的,新,马路,又,宽,又,平",
        audioToSpeak = "公园门口的新马路又宽又平。"
    )
)
