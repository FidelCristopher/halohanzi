package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab38Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (站 -> stasiun / halte)
    Exercise(
        id = "u38_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        targetTranslation = "stasiun / halte",
        correctAnswer = "stasiun / halte",
        audioToSpeak = "站",
        pictureOptions = listOf(
            PictureOption("u38_s2_p1_opt1", "stasiun / halte", "", R.drawable.art_trans_train_station, true),
            PictureOption("u38_s2_p1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s2_p1_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u38_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pemberhentian stasiun berikutnya adalah pusat kota.)
    Exercise(
        id = "u38_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemberhentian berikutnya adalah stasiun MRT pusat kota.",
        targetHanzi = "下 一 站 是 市中心 地铁 站 。",
        targetPinyin = "Xià yí zhàn shì shìzhōngxīn dìtiě zhàn .",
        wordChips = listOf("下:xià", "一:yí", "站:zhàn", "是:shì", "市中心:shìzhōngxīn", "地铁:dìtiě", "站:zhàn", "。:."),
        correctAnswer = "下,一,站,是,市中心,地铁,站,。",
        audioToSpeak = "下一站就是市中心最大的换乘地铁站。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Stasiun & Melewati)
    Exercise(
        id = "u38_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s2_p1_m1", "站", "zhàn", "stasiun / halte"),
            MatchPairItem("u38_s2_p1_m2", "经过", "jīngguò", "melewati"),
            MatchPairItem("u38_s2_p1_m3", "地铁", "dìtiě", "kereta bawah tanah"),
            MatchPairItem("u38_s2_p1_m4", "城市", "chéngshì", "kota")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (stasiun -> zhàn)
    Exercise(
        id = "u38_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stasiun / halte",
        sentenceWithBlank = "站 (________)",
        targetHanzi = "站",
        targetPinyin = "zhàn",
        correctAnswer = "zhan",
        keyboardKeys = listOf("z", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "站"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kereta ini akan melewati dua buah kota.",
        targetHanzi = "这 趟 车 会 经过 两 座 城市 。",
        targetPinyin = "Zhè tàng chē huì jīngguò liǎng zuò chéngshì .",
        wordChips = listOf("这:zhè", "趟:tàng", "车:chē", "会:huì", "经过:jīngguò", "两:liǎng", "座:zuò", "城市:chéngshì", "。:."),
        correctAnswer = "这,趟,车,会,经过,两,座,城市,。",
        illustrationRes = 0,
        audioToSpeak = "这趟高铁中途会经过两座城市。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公交车 停 在 学校 车站 门前 。",
        targetPinyin = "Gōngjiāochē tíng zài xuéxiào chēzhàn ménqián .",
        targetTranslation = "Bus umum berhenti di depan halte sekolah.",
        correctAnswer = "Gōngjiāochē tíng zài xuéxiào chēzhàn ménqián .\n公交车 停 在 学校 车站 门前 。",
        options = listOf(
            "Gōngjiāochē tíng zài xuéxiào chēzhàn ménqián .\n公交车 停 在 学校 车站 门前 。",
            "Chūzūchē tíng zài yīyuàn ménkǒu yòucè .\n出租车 停 在 医院 门口 右侧 。",
            "Xiǎo jiàochē tíng zài bīnguǎn tíngchēchǎng lǐ .\n小 轿车 停 在 宾馆 停车场 里 。"
        ),
        audioToSpeak = "公交车停在学校车站门前。"
    ),

    // 7. Soal 7: Pilihan Gambar (经过 -> melewati)
    Exercise(
        id = "u38_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经过",
        targetPinyin = "jīngguò",
        targetTranslation = "melewati",
        correctAnswer = "melewati",
        audioToSpeak = "经过",
        pictureOptions = listOf(
            PictureOption("u38_s2_p1_opt7_1", "melewati", "", R.drawable.ic_trans_bus, true),
            PictureOption("u38_s2_p1_opt7_2", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u38_s2_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u38_s2_p1_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (melewati -> jīngguò)
    Exercise(
        id = "u38_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melewati",
        sentenceWithBlank = "经过 (________)",
        targetHanzi = "经过",
        targetPinyin = "jīngguò",
        correctAnswer = "jingguo",
        keyboardKeys = listOf("j", "i", "n", "g", "u", "o", "a", "e", "b", "d", "h", "l"),
        audioToSpeak = "经过"
    ),

    // 9. Soal 9: Susun Kalimat (Kami berjalan kaki melewati taman kecil itu.)
    Exercise(
        id = "u38_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berjalan kaki melewati taman kecil itu.",
        targetHanzi = "我们 走路 经过 了 那个 小 花园 。",
        targetPinyin = "Wǒmen zǒulù jīngguò le nàge xiǎo huāyuán .",
        wordChips = listOf("我们:wǒmen", "走路:zǒulù", "经过:jīngguò", "了:le", "那个:nàge", "小:xiǎo", "花园:huāyuán", "。:."),
        correctAnswer = "我们,走路,经过,了,那个,小,花园,。",
        audioToSpeak = "我们走路经过了那个小花园。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Stasiun & Melewati)
    Exercise(
        id = "u38_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s2_p1_m10_1", "站", "zhàn", "stasiun"),
            MatchPairItem("u38_s2_p1_m2", "经过", "jīngguò", "melewati"),
            MatchPairItem("u38_s2_p1_m3", "公交车", "gōngjiāochē", "bus umum"),
            MatchPairItem("u38_s2_p1_m4", "花园", "huāyuán", "taman bunga")
        )
    )
)

val bab38Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (骑 -> mengendarai)
    Exercise(
        id = "u38_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骑",
        targetPinyin = "qí",
        targetTranslation = "mengendarai",
        correctAnswer = "mengendarai",
        audioToSpeak = "骑",
        pictureOptions = listOf(
            PictureOption("u38_s2_p2_opt1", "mengendarai", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s2_p2_opt2", "menjemput", "", R.drawable.art_two_friends, false),
            PictureOption("u38_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u38_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dia setiap hari bersepeda ke sekolah.)
    Exercise(
        id = "u38_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia setiap hari mengendarai sepeda ke sekolah.",
        targetHanzi = "他 每天 骑车 去 学校 上课 。",
        targetPinyin = "Tā měitiān qíchē qù xuéxiào shàngkè .",
        wordChips = listOf("他:tā", "每天:měitiān", "骑车:qíchē", "去:qù", "学校:xuéxiào", "上课:shàngkè", "。:."),
        correctAnswer = "他,每天,骑车,去,学校,上课,。",
        audioToSpeak = "他每天骑车去学校上课。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mengendarai & Menjemput)
    Exercise(
        id = "u38_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s2_p2_m1", "骑", "qí", "mengendarai"),
            MatchPairItem("u38_s2_p2_m2", "接", "jiē", "menjemput"),
            MatchPairItem("u38_s2_p2_m3", "机场", "jīchǎng", "bandara"),
            MatchPairItem("u38_s2_p2_m4", "姑姑", "gūgu", "bibi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mengendarai -> qí)
    Exercise(
        id = "u38_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengendarai",
        sentenceWithBlank = "骑 (________)",
        targetHanzi = "骑",
        targetPinyin = "qí",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "骑"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah menyetir ke bandara menjemput bibi yang pulang.",
        targetHanzi = "爸爸 开车 去 机场 接 回来 的 姑姑 。",
        targetPinyin = "Bàba kāichē qù jīchǎng jiē huílái de gūgu .",
        wordChips = listOf("爸爸:bàba", "开车:kāichē", "去:qù", "机场:jīchǎng", "接:jiē", "回来:huílái", "的:de", "姑姑:gūgu", "。:."),
        correctAnswer = "爸爸,开车,去,机场,接,回来,的,姑姑,。",
        illustrationRes = 0,
        audioToSpeak = "爸爸开车去首都机场接从国外回来的姑姑。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 下午 我 去 火车站 接 朋友 。",
        targetPinyin = "Jīntiān xiàwǔ wǒ qù huǒchēzhàn jiē péngyou .",
        targetTranslation = "Sore ini saya pergi ke stasiun kereta menjemput teman.",
        correctAnswer = "Jīntiān xiàwǔ wǒ qù huǒchēzhàn jiē péngyou .\n今天 下午 我 去 火车站 接 朋友 。",
        options = listOf(
            "Jīntiān xiàwǔ wǒ qù huǒchēzhàn jiē péngyou .\n今天 下午 我 去 火车站 接 朋友 。",
            "Míngtiān shàngwǔ tā qù qìchēzhàn sòng tóngxué .\n明天 上午 他 去 汽车站 送 同学 。",
            "Hòutiān bàngwǎn wǒmen qù jīchǎng yíng kèrén .\n后天 傍晚 我们 去 机场 迎 客人 。"
        ),
        audioToSpeak = "今天下午我去火车站接朋友。"
    ),

    // 7. Soal 7: Pilihan Gambar (接 -> menjemput)
    Exercise(
        id = "u38_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接",
        targetPinyin = "jiē",
        targetTranslation = "menjemput",
        correctAnswer = "menjemput",
        audioToSpeak = "接",
        pictureOptions = listOf(
            PictureOption("u38_s2_p2_opt7_1", "menjemput", "", R.drawable.art_two_friends, true),
            PictureOption("u38_s2_p2_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u38_s2_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menjemput -> jiē)
    Exercise(
        id = "u38_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjemput",
        sentenceWithBlank = "接 (________)",
        targetHanzi = "接",
        targetPinyin = "jiē",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "接"
    ),

    // 9. Soal 9: Susun Kalimat (Kakek mengendarai sepeda ke pasar sayur.)
    Exercise(
        id = "u38_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek bersepeda ke pasar membeli sayur.",
        targetHanzi = "爷爷 骑 自行车 去 菜市场 买 菜 。",
        targetPinyin = "Yéye qí zìxíngchē qù càishìchǎng mǎi cài .",
        wordChips = listOf("爷爷:yéye", "骑:qí", "自行车:zìxíngchē", "去:qù", "菜市场:càishìchǎng", "买:mǎi", "菜:cài", "。:."),
        correctAnswer = "爷爷,骑,自行车,去,菜市场,买,菜,。",
        audioToSpeak = "爷爷骑自行车去菜市场买菜。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mengendarai & Menjemput)
    Exercise(
        id = "u38_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s2_p2_m10_1", "骑", "qí", "mengendarai"),
            MatchPairItem("u38_s2_p2_m10_2", "接", "jiē", "menjemput"),
            MatchPairItem("u38_s2_p2_m3", "火车站", "huǒchēzhàn", "stasiun kereta"),
            MatchPairItem("u38_s2_p2_m4", "买菜", "mǎicài", "beli sayur")
        )
    )
)
