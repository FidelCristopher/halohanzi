package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab176Stage2Part1Exercises = listOf(
    Exercise(
        id = "u176_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此后",
        targetPinyin = "cǐhòu",
        targetTranslation = "setelah itu",
        correctAnswer = "setelah itu",
        audioToSpeak = "此后",
        pictureOptions = listOf(
            PictureOption("u176_s2_p1_opt1_1", "setelah itu", "", R.drawable.art_pos_right, true),
            PictureOption("u176_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u176_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u176_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u176_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此时",
        targetPinyin = "cǐshí",
        targetTranslation = "saat ini / ketika itu",
        correctAnswer = "saat ini / ketika itu",
        audioToSpeak = "此时",
        pictureOptions = listOf(
            PictureOption("u176_s2_p1_opt2_1", "saat ini / ketika itu", "", R.drawable.art_cal_today, true),
            PictureOption("u176_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u176_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u176_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u176_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s2_p1_m3_1", "此后", "cǐhòu", "setelah itu"),
            MatchPairItem("u176_s2_p1_m3_2", "此时", "cǐshí", "saat ini / ketika itu"),
            MatchPairItem("u176_s2_p1_m3_3", "近期", "jìnqī", "baru-baru ini / waktu dekat"),
            MatchPairItem("u176_s2_p1_m3_4", "临时", "línshí", "sementara / mendadak")
        )
    ),

    Exercise(
        id = "u176_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setelah itu",
        sentenceWithBlank = "此后 (________)",
        targetHanzi = "此后",
        targetPinyin = "cǐhòu",
        correctAnswer = "cihou",
        keyboardKeys = listOf("c", "i", "h", "o", "u", "a", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "此后"
    ),

    Exercise(
        id = "u176_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saat ini / ketika itu",
        sentenceWithBlank = "此时 (________)",
        targetHanzi = "此时",
        targetPinyin = "cǐshí",
        correctAnswer = "cishi",
        keyboardKeys = listOf("c", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "此时"
    ),

    Exercise(
        id = "u176_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 毕业 后 他 去 了 上海 ， 此后 一直 在 那里 工作 。",
        targetPinyin = "Dàxué bìyè hòu tā qù le Shànghǎi , cǐhòu yìzhí zài nàlǐ gōngzuò .",
        targetTranslation = "Setelah lulus kuliah ia pergi ke Shanghai, setelah itu terus bekerja di sana.",
        correctAnswer = "Setelah lulus kuliah ia pergi ke Shanghai, setelah itu terus bekerja di sana.",
        audioToSpeak = "大学毕业后他去了上海，此后一直在那里工作。",
        options = listOf(
            "Setelah lulus kuliah ia pergi ke Shanghai, setelah itu terus bekerja di sana.",
            "Saat ini hujan di luar sudah mulai reda.",
            "Dalam waktu dekat cuaca akan sering berubah.",
            "Karena ada urusan mendadak, rapat hari ini ditunda."
        )
    ),

    Exercise(
        id = "u176_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "此时 正值 春节 ， 街上 到处 都 是 喜庆 的 气氛 。",
        targetPinyin = "Cǐshí zhèngzhí Chūnjié , jiēshàng dàochù dōu shì xǐqìng de qìfēn .",
        targetTranslation = "Saat ini bertepatan dengan Imlek, di jalanan penuh suasana meriah.",
        correctAnswer = "Saat ini bertepatan dengan Imlek, di jalanan penuh suasana meriah.",
        illustrationRes = 0,
        audioToSpeak = "此时正值春节，街上到处都是喜庆的气氛。",
        options = listOf(
            "Saat ini bertepatan dengan Imlek, di jalanan penuh suasana meriah.",
            "Setelah itu mereka jarang bertemu lagi.",
            "Baru-baru ini banyak film bagus tayang di bioskop.",
            "Ini hanya kantor sementara selama renovasi."
        )
    ),

    Exercise(
        id = "u176_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sejak kejadian itu, setelah itu ia tidak pernah terlambat lagi.",
        targetHanzi = "从 那 次 以后 ， 此后 他 再 也 没 迟到 过 。",
        targetPinyin = "Cóng nà cì yǐhòu , cǐhòu tā zài yě méi chídào guo .",
        wordChips = listOf("从:Cóng", "那:nà", "次:cì", "以后:yǐhòu", "，:,", "此后:cǐhòu", "他:tā", "再:zài", "也:yě", "没:méi", "迟到:chídào", "过:guo", "。:."),
        correctAnswer = "从,那,次,以后,，,此后,他,再,也,没,迟到,过,。",
        illustrationRes = 0,
        audioToSpeak = "从那次以后，此后他再也没迟到过。"
    ),

    Exercise(
        id = "u176_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat ini perasaan saya bersemangat sekaligus gugup.",
        targetHanzi = "此时 我 的 心情 既 激动 又 紧张 。",
        targetPinyin = "Cǐshí wǒ de xīnqíng jì jīdòng yòu jǐnzhāng .",
        wordChips = listOf("此时:Cǐshí", "我:wǒ", "的:de", "心情:xīnqíng", "既:jì", "激动:jīdòng", "又:yòu", "紧张:jǐnzhāng", "。:."),
        correctAnswer = "此时,我,的,心情,既,激动,又,紧张,。",
        audioToSpeak = "此时我的心情既激动又紧张。"
    ),

    Exercise(
        id = "u176_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia memutuskan pindah rumah, setelah itu hidupnya jadi jauh lebih praktis.",
        targetHanzi = "他 决定 搬家 ， 此后 生活 变得 方便 多 了 。",
        targetPinyin = "Tā juédìng bānjiā , cǐhòu shēnghuó biànde fāngbiàn duō le .",
        wordChips = listOf("他:Tā", "决定:juédìng", "搬家:bānjiā", "，:,", "此后:cǐhòu", "生活:shēnghuó", "变得:biànde", "方便:fāngbiàn", "多:duō", "了:le", "。:."),
        correctAnswer = "他,决定,搬家,，,此后,生活,变得,方便,多,了,。",
        audioToSpeak = "他决定搬家，此后生活变得方便多了。"
    )
)

val bab176Stage2Part2Exercises = listOf(
    Exercise(
        id = "u176_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近期",
        targetPinyin = "jìnqī",
        targetTranslation = "baru-baru ini / waktu dekat",
        correctAnswer = "baru-baru ini / waktu dekat",
        audioToSpeak = "近期",
        pictureOptions = listOf(
            PictureOption("u176_s2_p2_opt1_1", "baru-baru ini / waktu dekat", "", R.drawable.art_gram_future, true),
            PictureOption("u176_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u176_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u176_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u176_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "临时",
        targetPinyin = "línshí",
        targetTranslation = "sementara / mendadak",
        correctAnswer = "sementara / mendadak",
        audioToSpeak = "临时",
        pictureOptions = listOf(
            PictureOption("u176_s2_p2_opt2_1", "sementara / mendadak", "", R.drawable.art_log_question, true),
            PictureOption("u176_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u176_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u176_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u176_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s2_p2_m3_1", "此后", "cǐhòu", "setelah itu"),
            MatchPairItem("u176_s2_p2_m3_2", "此时", "cǐshí", "saat ini / ketika itu"),
            MatchPairItem("u176_s2_p2_m3_3", "近期", "jìnqī", "baru-baru ini / waktu dekat"),
            MatchPairItem("u176_s2_p2_m3_4", "临时", "línshí", "sementara / mendadak")
        )
    ),

    Exercise(
        id = "u176_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru-baru ini / waktu dekat",
        sentenceWithBlank = "近期 (________)",
        targetHanzi = "近期",
        targetPinyin = "jìnqī",
        correctAnswer = "jinqi",
        keyboardKeys = listOf("j", "i", "n", "q", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "近期"
    ),

    Exercise(
        id = "u176_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sementara / mendadak",
        sentenceWithBlank = "临时 (________)",
        targetHanzi = "临时",
        targetPinyin = "línshí",
        correctAnswer = "linshi",
        keyboardKeys = listOf("l", "i", "n", "s", "h", "a", "e", "o", "u", "g", "t", "m"),
        audioToSpeak = "临时"
    ),

    Exercise(
        id = "u176_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "近期 天气 变化 很 大 ， 出门 记得 多 带 件 衣服 。",
        targetPinyin = "Jìnqī tiānqì biànhuà hěn dà , chūmén jìde duō dài jiàn yīfu .",
        targetTranslation = "Akhir-akhir ini cuaca banyak berubah, ingat bawa baju tambahan saat keluar.",
        correctAnswer = "Akhir-akhir ini cuaca banyak berubah, ingat bawa baju tambahan saat keluar.",
        audioToSpeak = "近期天气变化很大，出门记得多带件衣服。",
        options = listOf(
            "Akhir-akhir ini cuaca banyak berubah, ingat bawa baju tambahan saat keluar.",
            "Saya ada urusan mendadak sehingga tidak bisa ikut makan malam.",
            "Saat itu ruangan langsung menjadi hening.",
            "Setelah itu mereka menjadi sahabat karib."
        )
    ),

    Exercise(
        id = "u176_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不好意思 ， 我 临时 有点 急事 需要 处理 。",
        targetPinyin = "Bùhǎoyìsi , wǒ línshí yǒudiǎn jíshì xūyào chǔlǐ .",
        targetTranslation = "Maaf, saya mendadak ada urusan penting yang harus diselesaikan.",
        correctAnswer = "Maaf, saya mendadak ada urusan penting yang harus diselesaikan.",
        illustrationRes = 0,
        audioToSpeak = "不好意思，我临时有点急事需要处理。",
        options = listOf(
            "Maaf, saya mendadak ada urusan penting yang harus diselesaikan.",
            "Dalam waktu dekat kami berencana mengadakan pameran.",
            "Saat ini waktu sudah menunjukkan pukul sepuluh malam.",
            "Setelah itu ia lebih rajin berolahraga."
        )
    ),

    Exercise(
        id = "u176_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah dalam waktu dekat kamu ada rencana berwisata ke luar negeri?",
        targetHanzi = "你 近期 有 没有 出国 旅游 的 打算 ？",
        targetPinyin = "Nǐ jìnqī yǒu méiyǒu chūguó lǚyóu de dǎsuàn ?",
        wordChips = listOf("你:Nǐ", "近期:jìnqī", "有:yǒu", "没有:méiyǒu", "出国:chūguó", "旅游:lǚyóu", "的:de", "打算:dǎsuàn", "？:?"),
        correctAnswer = "你,近期,有,没有,出国,旅游,的,打算,？",
        illustrationRes = 0,
        audioToSpeak = "你近期有没有出国旅游的打算？"
    ),

    Exercise(
        id = "u176_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena hujan, acara mendadak dipindahkan ke dalam ruangan.",
        targetHanzi = "因为 下雨 ， 活动 临时 改 到 室内 举行 。",
        targetPinyin = "Yīnwèi xiàyǔ , huódòng línshí gǎi dào shìnèi jǔxíng .",
        wordChips = listOf("因为:Yīnwèi", "下雨:xiàyǔ", "，:,", "活动:huódòng", "临时:línshí", "改:gǎi", "到:dào", "室内:shìnèi", "举行:jǔxíng", "。:."),
        correctAnswer = "因为,下雨,，,活动,临时,改,到,室内,举行,。",
        audioToSpeak = "因为下雨，活动临时改到室内举行。"
    ),

    Exercise(
        id = "u176_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia mencari pekerjaan sementara dulu untuk mengumpulkan pengalaman.",
        targetHanzi = "他 先 找 了 一 份 临时 工作 积累 经验 。",
        targetPinyin = "Tā xiān zhǎo le yí fèn línshí gōngzuò jīlěi jīngyàn .",
        wordChips = listOf("他:Tā", "先:xiān", "找:zhǎo", "了:le", "一:yí", "份:fèn", "临时:línshí", "工作:gōngzuò", "积累:jīlěi", "经验:jīngyàn", "。:."),
        correctAnswer = "他,先,找,了,一,份,临时,工作,积累,经验,。",
        audioToSpeak = "他先找了一份临时工作积累经验。"
    )
)
