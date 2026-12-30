package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 23 - Stage 6: Merayakan Tahun Baru & Persiapan
 * Kosakata: 过年 (guònián), 准备 (zhǔnbèi)
 */

val bab23Stage6Part1Exercises = listOf(
    Exercise(
        id = "u23_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "过年全家一起团圆",
        targetPinyin = "Guònián quánjiā yìqǐ tuányuán",
        targetTranslation = "Saat Imlek seluruh keluarga berkumpul bersama.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("团圆:tuányuán", "过年:Guònián", "全家:quánjiā", "一起:yìqǐ"),
        correctAnswer = "过年,全家,一起,团圆",
        audioToSpeak = "过年全家一起团圆。"
    ),
    Exercise(
        id = "u23_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我已经准备好了",
        targetPinyin = "Wǒ yǐjīng zhǔnbèi hǎo le",
        targetTranslation = "Saya sudah siap.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("准备:zhǔnbèi", "了:le", "已经:yǐjīng", "我:Wǒ", "好:hǎo"),
        correctAnswer = "我,已经,准备,好,了",
        audioToSpeak = "我已经准备好了。"
    ),
    Exercise(
        id = "u23_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "过年全家一起团圆",
        targetPinyin = "Guònián quánjiā yìqǐ tuányuán",
        targetTranslation = "Saat Imlek seluruh keluarga berkumpul bersama.",
        sentenceWithBlank = "____ 全家 一起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("过年:Guònián", "团圆:tuányuán", "全家:quánjiā", "一起:yìqǐ"),
        correctAnswer = "过年,团圆",
        audioToSpeak = "过年全家一起团圆。"
    ),
    Exercise(
        id = "u23_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我已经准备好了",
        targetPinyin = "Wǒ yǐjīng zhǔnbèi hǎo le",
        targetTranslation = "Saya sudah siap.",
        sentenceWithBlank = "____ 已经 准备 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了:le", "准备:zhǔnbèi", "已经:yǐjīng"),
        correctAnswer = "我,了",
        audioToSpeak = "我已经准备好了。"
    ),
    Exercise(
        id = "u23_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过年",
        targetPinyin = "guònián",
        targetTranslation = "merayakan Tahun Baru Imlek",
        correctAnswer = "merayakan Tahun Baru Imlek",
        audioToSpeak = "过年",
        pictureOptions = listOf(
            PictureOption("u23_s6_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u23_s6_p1_p1_1", "merayakan Tahun Baru Imlek", "", R.drawable.art_social_party, true),
            PictureOption("u23_s6_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u23_s6_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u23_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "准备",
        targetPinyin = "zhǔnbèi",
        targetTranslation = "mempersiapkan / bersiap",
        correctAnswer = "mempersiapkan / bersiap",
        audioToSpeak = "准备",
        pictureOptions = listOf(
            PictureOption("u23_s6_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u23_s6_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u23_s6_p1_p2_1", "mempersiapkan / bersiap", "", R.drawable.art_work_clipboard, true),
            PictureOption("u23_s6_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u23_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s6_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u23_s6_p1_q3_pc1_opt2", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u23_s6_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u23_s6_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u23_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s6_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u23_s6_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u23_s6_p1_q3_pc2_opt1", "luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s6_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u23_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s6_p1_q3_1", "过年", "guònián", "merayakan Tahun Baru Imlek"),
            MatchPairItem("u23_s6_p1_q3_2", "准备", "zhǔnbèi", "mempersiapkan / bersiap"),
            MatchPairItem("u23_s6_p1_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s6_p1_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merayakan Tahun Baru Imlek",
        sentenceWithBlank = "过年 (________)",
        targetHanzi = "过年",
        targetPinyin = "guònián",
        correctAnswer = "guonian",
        keyboardKeys = listOf("g", "u", "o", "n", "i", "a", "e", "b", "d", "h", "j", "l"),
        audioToSpeak = "过年"
    ),
    Exercise(
        id = "u23_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempersiapkan / bersiap",
        sentenceWithBlank = "准备 (________)",
        targetHanzi = "准备",
        targetPinyin = "zhǔnbèi",
        correctAnswer = "zhunbei",
        keyboardKeys = listOf("z", "h", "u", "n", "b", "e", "i", "a", "o", "d", "g", "j"),
        audioToSpeak = "准备"
    ),
    Exercise(
        id = "u23_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过年 全家 一起 团圆",
        targetPinyin = "Guònián quánjiā yìqǐ tuányuán",
        targetTranslation = "Saat Imlek seluruh keluarga berkumpul bersama.",
        options = listOf(
            "Saat Imlek seluruh keluarga berkumpul bersama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat Imlek seluruh keluarga berkumpul bersama.",
        audioToSpeak = "过年全家一起团圆。"
    ),
    Exercise(
        id = "u23_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 已经 准备 好 了",
        targetPinyin = "Wǒ yǐjīng zhǔnbèi hǎo le",
        targetTranslation = "Saya sudah siap.",
        options = listOf(
            "Saya sudah siap.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah siap.",
        audioToSpeak = "我已经准备好了。"
    ),
    Exercise(
        id = "u23_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "过年 全家 一起 团圆",
        targetPinyin = "Guònián quánjiā yìqǐ tuányuán",
        targetTranslation = "Saat Imlek seluruh keluarga berkumpul bersama.",
        sentenceWithBlank = "Arti dari 「过年」 adalah ________.",
        options = listOf("berwisata", "luar negeri", "pergi ke luar negeri", "merayakan Tahun Baru Imlek"),
        correctAnswer = "merayakan Tahun Baru Imlek",
        audioToSpeak = "过年全家一起团圆。"
    ),
    Exercise(
        id = "u23_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat Imlek seluruh keluarga berkumpul bersama.",
        targetHanzi = "过年 全家 一起 团圆",
        targetPinyin = "Guònián quánjiā yìqǐ tuányuán",
        wordChips = listOf("团圆:tuányuán", "过年:Guònián", "全家:quánjiā", "一起:yìqǐ"),
        correctAnswer = "过年,全家,一起,团圆",
        illustrationRes = 0,
        audioToSpeak = "过年全家一起团圆。"
    ),
    Exercise(
        id = "u23_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sudah siap.",
        targetHanzi = "我 已经 准备 好 了",
        targetPinyin = "Wǒ yǐjīng zhǔnbèi hǎo le",
        wordChips = listOf("准备:zhǔnbèi", "了:le", "已经:yǐjīng", "我:Wǒ", "好:hǎo"),
        correctAnswer = "我,已经,准备,好,了",
        audioToSpeak = "我已经准备好了。"
    )
)

val bab23Stage6Part2Exercises = listOf(
    Exercise(
        id = "u23_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过年",
        targetPinyin = "guònián",
        targetTranslation = "merayakan Tahun Baru Imlek",
        correctAnswer = "merayakan Tahun Baru Imlek",
        audioToSpeak = "过年",
        pictureOptions = listOf(
            PictureOption("u23_s6_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u23_s6_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u23_s6_p2_p1_1", "merayakan Tahun Baru Imlek", "", R.drawable.art_social_party, true),
            PictureOption("u23_s6_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u23_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "准备",
        targetPinyin = "zhǔnbèi",
        targetTranslation = "mempersiapkan / bersiap",
        correctAnswer = "mempersiapkan / bersiap",
        audioToSpeak = "准备",
        pictureOptions = listOf(
            PictureOption("u23_s6_p2_p2_1", "mempersiapkan / bersiap", "", R.drawable.art_work_clipboard, true),
            PictureOption("u23_s6_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u23_s6_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u23_s6_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u23_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s6_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u23_s6_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u23_s6_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u23_s6_p2_q3_pc1_opt1", "berwisata", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u23_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s6_p2_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u23_s6_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u23_s6_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u23_s6_p2_q3_pc2_opt4", "luar negeri", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u23_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s6_p2_q3_1", "过年", "guònián", "merayakan Tahun Baru Imlek"),
            MatchPairItem("u23_s6_p2_q3_2", "准备", "zhǔnbèi", "mempersiapkan / bersiap"),
            MatchPairItem("u23_s6_p2_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s6_p2_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merayakan Tahun Baru Imlek",
        sentenceWithBlank = "过年 (________)",
        targetHanzi = "过年",
        targetPinyin = "guònián",
        correctAnswer = "guonian",
        keyboardKeys = listOf("g", "u", "o", "n", "i", "a", "e", "b", "d", "h", "j", "l"),
        audioToSpeak = "过年"
    ),
    Exercise(
        id = "u23_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempersiapkan / bersiap",
        sentenceWithBlank = "准备 (________)",
        targetHanzi = "准备",
        targetPinyin = "zhǔnbèi",
        correctAnswer = "zhunbei",
        keyboardKeys = listOf("z", "h", "u", "n", "b", "e", "i", "a", "o", "d", "g", "j"),
        audioToSpeak = "准备"
    ),
    Exercise(
        id = "u23_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快过年 了 街上 到处 挂着 红灯笼",
        targetPinyin = "Kuàiguònián le jiēshàng dàochù guàzhe hóngdēnglong",
        targetTranslation = "Sebentar lagi Imlek, di jalanan terpasang banyak lampion merah.",
        options = listOf(
            "Sebentar lagi Imlek, di jalanan terpasang banyak lampion merah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebentar lagi Imlek, di jalanan terpasang banyak lampion merah.",
        audioToSpeak = "快过年了街上到处挂着红灯笼。"
    ),
    Exercise(
        id = "u23_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出发 前请 准备好 雨伞 和 充电宝",
        targetPinyin = "Chūfā qiánqǐng zhǔnbèihǎo yǔsǎn hé chōngdiànbǎo",
        targetTranslation = "Sebelum berangkat harap siapkan payung dan powerbank.",
        options = listOf(
            "Sebelum berangkat harap siapkan payung dan powerbank.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum berangkat harap siapkan payung dan powerbank.",
        audioToSpeak = "出发前请准备好雨伞和充电宝。"
    ),
    Exercise(
        id = "u23_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "快过年 了 街上 到处 挂着 红灯笼",
        targetPinyin = "Kuàiguònián le jiēshàng dàochù guàzhe hóngdēnglong",
        targetTranslation = "Sebentar lagi Imlek, di jalanan terpasang banyak lampion merah.",
        sentenceWithBlank = "Arti dari 「过年」 adalah ________.",
        options = listOf("pergi ke luar negeri", "merayakan Tahun Baru Imlek", "berwisata", "luar negeri"),
        correctAnswer = "merayakan Tahun Baru Imlek",
        audioToSpeak = "快过年了街上到处挂着红灯笼。"
    ),
    Exercise(
        id = "u23_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebentar lagi Imlek, di jalanan terpasang banyak lampion merah.",
        targetHanzi = "快过年 了 街上 到处 挂着 红灯笼",
        targetPinyin = "Kuàiguònián le jiēshàng dàochù guàzhe hóngdēnglong",
        wordChips = listOf("到处:dàochù", "了:le", "街上:jiēshàng", "红灯笼:hóngdēnglong", "挂着:guàzhe", "快过年:Kuàiguònián"),
        correctAnswer = "快过年,了,街上,到处,挂着,红灯笼",
        illustrationRes = 0,
        audioToSpeak = "快过年了街上到处挂着红灯笼。"
    ),
    Exercise(
        id = "u23_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum berangkat harap siapkan payung dan powerbank.",
        targetHanzi = "出发 前请 准备好 雨伞 和 充电宝",
        targetPinyin = "Chūfā qiánqǐng zhǔnbèihǎo yǔsǎn hé chōngdiànbǎo",
        wordChips = listOf("充电宝:chōngdiànbǎo", "雨伞:yǔsǎn", "出发:Chūfā", "前请:qiánqǐng", "准备好:zhǔnbèihǎo", "和:hé"),
        correctAnswer = "出发,前请,准备好,雨伞,和,充电宝",
        audioToSpeak = "出发前请准备好雨伞和充电宝。"
    )
)
