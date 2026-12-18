package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab38Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (起飞 -> lepas landas)
    Exercise(
        id = "u38_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起飞",
        targetPinyin = "qǐfēi",
        targetTranslation = "lepas landas",
        correctAnswer = "lepas landas",
        audioToSpeak = "起飞",
        pictureOptions = listOf(
            PictureOption("u38_s3_p1_opt1", "lepas landas", "", R.drawable.ic_tour_airplane_fly, true),
            PictureOption("u38_s3_p1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s3_p1_opt3", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u38_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pesawat lepas landas 20 menit lagi.)
    Exercise(
        id = "u38_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pesawat akan tepat waktu lepas landas 20 menit lagi.",
        targetHanzi = "飞机 二十 分钟 后 准时 起飞 。",
        targetPinyin = "Fēijī èrshí fēnzhōng hòu zhǔnshí qǐfēi .",
        wordChips = listOf("飞机:fēijī", "二十:èrshí", "分钟:fēnzhōng", "后:hòu", "准时:zhǔnshí", "起飞:qǐfēi", "。:."),
        correctAnswer = "飞机,二十,分钟,后,准时,起飞,。",
        audioToSpeak = "飞机将在二十分钟后准时起飞。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lepas Landas & Meninggalkan)
    Exercise(
        id = "u38_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s3_p1_m1", "起飞", "qǐfēi", "lepas landas"),
            MatchPairItem("u38_s3_p1_m2", "离开", "líkāi", "meninggalkan"),
            MatchPairItem("u38_s3_p1_m3", "毕业", "bìyè", "lulus"),
            MatchPairItem("u38_s3_p1_m4", "母校", "mǔxiào", "almamater")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (lepas landas -> qǐfēi)
    Exercise(
        id = "u38_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lepas landas",
        sentenceWithBlank = "起飞 (________)",
        targetHanzi = "起飞",
        targetPinyin = "qǐfēi",
        correctAnswer = "qifei",
        keyboardKeys = listOf("q", "i", "f", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "起飞"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah lulus kuliah dia meninggalkan almamaternya.",
        targetHanzi = "大学 毕业 后 ， 他 离开 了 母校 。",
        targetPinyin = "Dàxué bìyè hòu , tā líkāi le mǔxiào .",
        wordChips = listOf("大学:dàxué", "毕业:bìyè", "后:hòu", "，:,", "他:tā", "离开:líkāi", "了:le", "母校:mǔxiào", "。:."),
        correctAnswer = "大学,毕业,后,，,他,离开,了,母校,。",
        illustrationRes = 0,
        audioToSpeak = "大学毕业后，他依依不舍地离开了母校。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "飞 往 北京 的 航班 准时 起飞 了 。",
        targetPinyin = "Fēi wǎng Běijīng de hángbān zhǔnshí qǐfēi le .",
        targetTranslation = "Penerbangan ke Beijing sudah lepas landas tepat waktu.",
        correctAnswer = "Fēi wǎng Běijīng de hángbān zhǔnshí qǐfēi le .\n飞 往 北京 的 航班 准时 起飞 了 。",
        options = listOf(
            "Fēi wǎng Běijīng de hángbān zhǔnshí qǐfēi le .\n飞 往 北京 的 航班 准时 起飞 了 。",
            "Kāi wǎng Shànghǎi de lièchē zhǔnshí chūfā le .\n开 往 上海 的 列车 准时 出发 了 。",
            "Shǐ wǎng Guǎngzhōu de lúnchuán zhǔnshí lígǎng le .\n驶 往 广州 的 轮船 准时 离港 了 。"
        ),
        audioToSpeak = "飞往北京的航班准时起飞了。"
    ),

    // 7. Soal 7: Pilihan Gambar (离开 -> meninggalkan)
    Exercise(
        id = "u38_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "离开",
        targetPinyin = "líkāi",
        targetTranslation = "meninggalkan",
        correctAnswer = "meninggalkan",
        audioToSpeak = "离开",
        pictureOptions = listOf(
            PictureOption("u38_s3_p1_opt7_1", "meninggalkan", "", R.drawable.art_two_friends, true),
            PictureOption("u38_s3_p1_opt7_2", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u38_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u38_s3_p1_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (meninggalkan -> líkāi)
    Exercise(
        id = "u38_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meninggalkan",
        sentenceWithBlank = "离开 (________)",
        targetHanzi = "离开",
        targetPinyin = "líkāi",
        correctAnswer = "likai",
        keyboardKeys = listOf("l", "i", "k", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "离开"
    ),

    // 9. Soal 9: Susun Kalimat (Kereta api perlahan meninggalkan peron.)
    Exercise(
        id = "u38_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kereta api perlahan meninggalkan peron.",
        targetHanzi = "火车 慢慢 离开 了 站台 。",
        targetPinyin = "Huǒchē mànmàn líkāi le zhàntái .",
        wordChips = listOf("火车:huǒchē", "慢慢:mànmàn", "离开:líkāi", "了:le", "站台:zhàntái", "。:."),
        correctAnswer = "火车,慢慢,离开,了,站台,。",
        audioToSpeak = "火车慢慢离开了站台。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lepas Landas & Pergi)
    Exercise(
        id = "u38_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s3_p1_m10_1", "起飞", "qǐfēi", "lepas landas"),
            MatchPairItem("u38_s3_p1_m2", "离开", "líkāi", "meninggalkan"),
            MatchPairItem("u38_s3_p1_m3", "航班", "hángbān", "penerbangan"),
            MatchPairItem("u38_s3_p1_m4", "准时", "zhǔnshí", "tepat waktu")
        )
    )
)

val bab38Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (出发 -> berangkat)
    Exercise(
        id = "u38_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出发",
        targetPinyin = "chūfā",
        targetTranslation = "berangkat",
        correctAnswer = "berangkat",
        audioToSpeak = "出发",
        pictureOptions = listOf(
            PictureOption("u38_s3_p2_opt1", "berangkat", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s3_p2_opt2", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u38_s3_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u38_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pagi jam enam mereka berangkat.)
    Exercise(
        id = "u38_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi jam enam mereka berkumpul dan berangkat.",
        targetHanzi = "清晨 六 点 他们 集合 出发 。",
        targetPinyin = "Qīngchén liù diǎn tāmen jíhé chūfā .",
        wordChips = listOf("清晨:qīngchén", "六:liù", "点:diǎn", "他们:tāmen", "集合:jíhé", "出发:chūfā", "。:."),
        correctAnswer = "清晨,六,点,他们,集合,出发,。",
        audioToSpeak = "登山队员们清晨六点准时在山脚集合出发。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Berangkat & Terlambat)
    Exercise(
        id = "u38_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s3_p2_m1", "出发", "chūfā", "berangkat"),
            MatchPairItem("u38_s2_p2_m2", "迟到", "chídào", "terlambat"),
            MatchPairItem("u38_s3_p2_m3", "堵车", "dǔchē", "macet"),
            MatchPairItem("u38_s3_p2_m4", "上班", "shàngbān", "masuk kerja")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (berangkat -> chūfā)
    Exercise(
        id = "u38_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berangkat",
        sentenceWithBlank = "出发 (________)",
        targetHanzi = "出发",
        targetPinyin = "chūfā",
        correctAnswer = "chufa",
        keyboardKeys = listOf("c", "h", "u", "f", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "出发"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u38_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Macet parah menyebabkan dia terlambat kerja.",
        targetHanzi = "路上 严重 堵车 导致 他 上班 迟到 了 。",
        targetPinyin = "Lùshang yánzhòng dǔchē dǎozhì tā shàngbān chídào le .",
        wordChips = listOf("路上:lùshang", "严重:yánzhòng", "堵车:dǔchē", "导致:dǎozhì", "他:tā", "上班:shàngbān", "迟到:chídào", "了:le", "。:."),
        correctAnswer = "路上,严重,堵车,导致,他,上班,迟到,了,。",
        illustrationRes = 0,
        audioToSpeak = "今天早晨马路上严重堵车，导致他上班迟到了。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u38_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快点 出发 吧 ， 上课 别 迟到 了 。",
        targetPinyin = "Kuàidiǎn chūfā ba , shàngkè bié chídào le .",
        targetTranslation = "Cepat berangkat, masuk kelas jangan terlambat.",
        correctAnswer = "Kuàidiǎn chūfā ba , shàngkè bié chídào le .\n快点 出发 吧 ， 上课 别 迟到 了 。",
        options = listOf(
            "Kuàidiǎn chūfā ba , shàngkè bié chídào le .\n快点 出发 吧 ， 上课 别 迟到 了 。",
            "Kuàidiǎn zhěnglǐ ba , kāihuì bié dānwù le .\n快点 整理 吧 ， 开会 别 耽误 了 。",
            "Kuàidiǎn pǎodòng ba , bǐwǔ bié luòhòu le .\n快点 跑动 吧 ， 比武 别 落后 了 。"
        ),
        audioToSpeak = "快点出发吧，上课别迟到了。"
    ),

    // 7. Soal 7: Pilihan Gambar (迟到 -> terlambat)
    Exercise(
        id = "u38_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迟到",
        targetPinyin = "chídào",
        targetTranslation = "terlambat",
        correctAnswer = "terlambat",
        audioToSpeak = "迟到",
        pictureOptions = listOf(
            PictureOption("u38_s3_p2_opt7_1", "terlambat", "", R.drawable.art_child_boy, true),
            PictureOption("u38_s3_p2_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u38_s3_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u38_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (terlambat -> chídào)
    Exercise(
        id = "u38_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlambat",
        sentenceWithBlank = "迟到 (________)",
        targetHanzi = "迟到",
        targetPinyin = "chídào",
        correctAnswer = "chidao",
        keyboardKeys = listOf("c", "h", "i", "d", "a", "o", "e", "u", "b", "g", "j", "l"),
        audioToSpeak = "迟到"
    ),

    // 9. Soal 9: Susun Kalimat (Semua siap, kita segera berangkat.)
    Exercise(
        id = "u38_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang sudah siap, kita segera berangkat.",
        targetHanzi = "大家 准备 好 了 ， 马上 出发 。",
        targetPinyin = "Dàjiā zhǔnbèi hǎo le , mǎshàng chūfā .",
        wordChips = listOf("大家:dàjiā", "准备:zhǔnbèi", "好:hǎo", "了:le", "，:,", "马上:mǎshàng", "出发:chūfā", "。:."),
        correctAnswer = "大家,准备,好,了,，,马上,出发,。",
        audioToSpeak = "大家准备好了，马上出发。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Berangkat & Telat)
    Exercise(
        id = "u38_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s3_p2_m10_1", "出发", "chūfā", "berangkat"),
            MatchPairItem("u38_s3_p2_m10_2", "迟到", "chídào", "terlambat"),
            MatchPairItem("u38_s3_p2_m3", "马上", "mǎshàng", "segera"),
            MatchPairItem("u38_s3_p2_m4", "上课", "shàngkè", "masuk kelas")
        )
    )
)
