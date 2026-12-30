package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 270 - Stage 5: Melipat, Membuka Mata & Menampung
 * Kosakata: 折 (zhé), 睁 (zhēng), 盛 (chéng)
 */

val bab270Stage5Part1Exercises = listOf(
    Exercise(
        id = "u270_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹灵巧地用彩纸折了一只千纸鹤",
        targetPinyin = "Mèimei língqiǎode yòng cǎizhǐ zhé le yìzhī qiānzhǐhè",
        targetTranslation = "Adik dengan terampil melipat kertas warna menjadi bangau kertas.",
        dialogueSpeakerText = "早上闹钟一响我立刻睁开眼睛起床",
        dialogueSpeakerPinyin = "Zǎoshang nàozhōng yìxiǎng wǒ lìkè zhēngkāi yǎnjing qǐchuáng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一只:yìzhī", "彩纸:cǎizhǐ", "千纸鹤:qiānzhǐhè", "灵巧地:língqiǎode", "了:le", "折:zhé", "妹妹:Mèimei", "用:yòng"),
        correctAnswer = "妹妹,灵巧地,用,彩纸,折,了,一只,千纸鹤",
        audioToSpeak = "妹妹灵巧地用彩纸折了一只千纸鹤。"
    ),
    Exercise(
        id = "u270_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早上闹钟一响我立刻睁开眼睛起床",
        targetPinyin = "Zǎoshang nàozhōng yìxiǎng wǒ lìkè zhēngkāi yǎnjing qǐchuáng",
        targetTranslation = "Begitu alarm pagi berbunyi, saya langsung membuka mata dan bangun.",
        dialogueSpeakerText = "妹妹灵巧地用彩纸折了一只千纸鹤",
        dialogueSpeakerPinyin = "Mèimei língqiǎode yòng cǎizhǐ zhé le yìzhī qiānzhǐhè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("眼睛:yǎnjing", "起床:qǐchuáng", "早上:Zǎoshang", "一响:yìxiǎng", "闹钟:nàozhōng", "睁开:zhēngkāi", "我:wǒ", "立刻:lìkè"),
        correctAnswer = "早上,闹钟,一响,我,立刻,睁开,眼睛,起床",
        audioToSpeak = "早上闹钟一响我立刻睁开眼睛起床。"
    ),
    Exercise(
        id = "u270_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹灵巧地用彩纸折了一只千纸鹤",
        targetPinyin = "Mèimei língqiǎode yòng cǎizhǐ zhé le yìzhī qiānzhǐhè",
        targetTranslation = "Adik dengan terampil melipat kertas warna menjadi bangau kertas.",
        sentenceWithBlank = "____ 灵巧地 用 彩纸 折 了 一只 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "千纸鹤:qiānzhǐhè", "一只:yìzhī", "彩纸:cǎizhǐ"),
        correctAnswer = "妹妹,千纸鹤",
        audioToSpeak = "妹妹灵巧地用彩纸折了一只千纸鹤。"
    ),
    Exercise(
        id = "u270_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早上闹钟一响我立刻睁开眼睛起床",
        targetPinyin = "Zǎoshang nàozhōng yìxiǎng wǒ lìkè zhēngkāi yǎnjing qǐchuáng",
        targetTranslation = "Begitu alarm pagi berbunyi, saya langsung membuka mata dan bangun.",
        sentenceWithBlank = "____ 闹钟 一响 我 立刻 睁开 眼睛 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早上:Zǎoshang", "起床:qǐchuáng", "眼睛:yǎnjing", "一响:yìxiǎng"),
        correctAnswer = "早上,起床",
        audioToSpeak = "早上闹钟一响我立刻睁开眼睛起床。"
    ),
    Exercise(
        id = "u270_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "折",
        targetPinyin = "zhé",
        targetTranslation = "melipat / diskon",
        correctAnswer = "melipat / diskon",
        audioToSpeak = "折",
        pictureOptions = listOf(
            PictureOption("u270_s5_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u270_s5_p1_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u270_s5_p1_p1_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u270_s5_p1_p1_1", "melipat / diskon", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u270_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "睁",
        targetPinyin = "zhēng",
        targetTranslation = "membuka mata",
        correctAnswer = "membuka mata",
        audioToSpeak = "睁",
        pictureOptions = listOf(
            PictureOption("u270_s5_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u270_s5_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u270_s5_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u270_s5_p1_p2_1", "membuka mata", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u270_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s5_p1_q3_pc1_opt1", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s5_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u270_s5_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u270_s5_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u270_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s5_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u270_s5_p1_q3_pc2_opt3", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true),
            PictureOption("u270_s5_p1_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u270_s5_p1_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u270_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s5_p1_q3_1", "折", "zhé", "melipat / diskon"),
            MatchPairItem("u270_s5_p1_q3_2", "睁", "zhēng", "membuka mata"),
            MatchPairItem("u270_s5_p1_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s5_p1_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melipat / diskon",
        sentenceWithBlank = "折 (________)",
        targetHanzi = "折",
        targetPinyin = "zhé",
        correctAnswer = "zhe",
        keyboardKeys = listOf("z", "h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "折"
    ),
    Exercise(
        id = "u270_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuka mata",
        sentenceWithBlank = "睁 (________)",
        targetHanzi = "睁",
        targetPinyin = "zhēng",
        correctAnswer = "zheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "睁"
    ),
    Exercise(
        id = "u270_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 灵巧地 用 彩纸 折 了 一只 千纸鹤",
        targetPinyin = "Mèimei língqiǎode yòng cǎizhǐ zhé le yìzhī qiānzhǐhè",
        targetTranslation = "Adik dengan terampil melipat kertas warna menjadi bangau kertas.",
        options = listOf(
            "Adik dengan terampil melipat kertas warna menjadi bangau kertas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik dengan terampil melipat kertas warna menjadi bangau kertas.",
        audioToSpeak = "妹妹灵巧地用彩纸折了一只千纸鹤。"
    ),
    Exercise(
        id = "u270_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 闹钟 一响 我 立刻 睁开 眼睛 起床",
        targetPinyin = "Zǎoshang nàozhōng yìxiǎng wǒ lìkè zhēngkāi yǎnjing qǐchuáng",
        targetTranslation = "Begitu alarm pagi berbunyi, saya langsung membuka mata dan bangun.",
        options = listOf(
            "Begitu alarm pagi berbunyi, saya langsung membuka mata dan bangun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Begitu alarm pagi berbunyi, saya langsung membuka mata dan bangun.",
        audioToSpeak = "早上闹钟一响我立刻睁开眼睛起床。"
    ),
    Exercise(
        id = "u270_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妹妹 灵巧地 用 彩纸 折 了 一只 千纸鹤",
        targetPinyin = "Mèimei língqiǎode yòng cǎizhǐ zhé le yìzhī qiānzhǐhè",
        targetTranslation = "Adik dengan terampil melipat kertas warna menjadi bangau kertas.",
        sentenceWithBlank = "Adik dengan terampil ________ kertas warna menjadi bangau kertas.",
        options = listOf("sangat besar", "evolusi", "mengoptimalkan", "melipat"),
        correctAnswer = "melipat",
        audioToSpeak = "妹妹灵巧地用彩纸折了一只千纸鹤。"
    ),
    Exercise(
        id = "u270_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik dengan terampil melipat kertas warna menjadi bangau kertas.",
        targetHanzi = "妹妹 灵巧地 用 彩纸 折 了 一只 千纸鹤",
        targetPinyin = "Mèimei língqiǎode yòng cǎizhǐ zhé le yìzhī qiānzhǐhè",
        wordChips = listOf("一只:yìzhī", "彩纸:cǎizhǐ", "千纸鹤:qiānzhǐhè", "灵巧地:língqiǎode", "了:le", "折:zhé", "妹妹:Mèimei", "用:yòng"),
        correctAnswer = "妹妹,灵巧地,用,彩纸,折,了,一只,千纸鹤",
        illustrationRes = 0,
        audioToSpeak = "妹妹灵巧地用彩纸折了一只千纸鹤。"
    ),
    Exercise(
        id = "u270_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Begitu alarm pagi berbunyi, saya langsung membuka mata dan bangun.",
        targetHanzi = "早上 闹钟 一响 我 立刻 睁开 眼睛 起床",
        targetPinyin = "Zǎoshang nàozhōng yìxiǎng wǒ lìkè zhēngkāi yǎnjing qǐchuáng",
        wordChips = listOf("眼睛:yǎnjing", "起床:qǐchuáng", "早上:Zǎoshang", "一响:yìxiǎng", "闹钟:nàozhōng", "睁开:zhēngkāi", "我:wǒ", "立刻:lìkè"),
        correctAnswer = "早上,闹钟,一响,我,立刻,睁开,眼睛,起床",
        audioToSpeak = "早上闹钟一响我立刻睁开眼睛起床。"
    )
)

val bab270Stage5Part2Exercises = listOf(
    Exercise(
        id = "u270_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "睁",
        targetPinyin = "zhēng",
        targetTranslation = "membuka mata",
        correctAnswer = "membuka mata",
        audioToSpeak = "睁",
        pictureOptions = listOf(
            PictureOption("u270_s5_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u270_s5_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u270_s5_p2_p1_1", "membuka mata", "", R.drawable.art_gram_future, true),
            PictureOption("u270_s5_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u270_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盛",
        targetPinyin = "chéng",
        targetTranslation = "menyendok / menampung",
        correctAnswer = "menyendok / menampung",
        audioToSpeak = "盛",
        pictureOptions = listOf(
            PictureOption("u270_s5_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u270_s5_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u270_s5_p2_p2_1", "menyendok / menampung", "", R.drawable.art_edu_study, true),
            PictureOption("u270_s5_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u270_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s5_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u270_s5_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u270_s5_p2_q3_pc1_opt1", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s5_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u270_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s5_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u270_s5_p2_q3_pc2_opt1", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true),
            PictureOption("u270_s5_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u270_s5_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u270_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s5_p2_q3_1", "睁", "zhēng", "membuka mata"),
            MatchPairItem("u270_s5_p2_q3_2", "盛", "chéng", "menyendok / menampung"),
            MatchPairItem("u270_s5_p2_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s5_p2_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuka mata",
        sentenceWithBlank = "睁 (________)",
        targetHanzi = "睁",
        targetPinyin = "zhēng",
        correctAnswer = "zheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "睁"
    ),
    Exercise(
        id = "u270_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyendok / menampung",
        sentenceWithBlank = "盛 (________)",
        targetHanzi = "盛",
        targetPinyin = "chéng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "盛"
    ),
    Exercise(
        id = "u270_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 给我 盛 了 一大碗 热乎乎 的 鸡汤",
        targetPinyin = "Māma gěiwǒ chéng le yídàwǎn rèhūhū de jītāng",
        targetTranslation = "Ibu menyendokkan saya semangkuk besar sup ayam hangat.",
        options = listOf(
            "Ibu menyendokkan saya semangkuk besar sup ayam hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu menyendokkan saya semangkuk besar sup ayam hangat.",
        audioToSpeak = "妈妈给我盛了一大碗热乎乎的鸡汤。"
    ),
    Exercise(
        id = "u270_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 再 盛 半碗 米饭 谢谢",
        targetPinyin = "Qǐng bāng wǒ zài chéng bànwǎn mǐfàn xièxie",
        targetTranslation = "Tolong bantu ambilkan saya setengah mangkuk nasi lagi, terima kasih.",
        options = listOf(
            "Tolong bantu ambilkan saya setengah mangkuk nasi lagi, terima kasih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong bantu ambilkan saya setengah mangkuk nasi lagi, terima kasih.",
        audioToSpeak = "请帮我再盛半碗米饭谢谢。"
    ),
    Exercise(
        id = "u270_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 给我 盛 了 一大碗 热乎乎 的 鸡汤",
        targetPinyin = "Māma gěiwǒ chéng le yídàwǎn rèhūhū de jītāng",
        targetTranslation = "Ibu menyendokkan saya semangkuk besar sup ayam hangat.",
        sentenceWithBlank = "Arti dari 「睁」 adalah ________.",
        options = listOf("mengoptimalkan", "membuka mata", "evolusi", "sangat besar"),
        correctAnswer = "membuka mata",
        audioToSpeak = "妈妈给我盛了一大碗热乎乎的鸡汤。"
    ),
    Exercise(
        id = "u270_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu menyendokkan saya semangkuk besar sup ayam hangat.",
        targetHanzi = "妈妈 给我 盛 了 一大碗 热乎乎 的 鸡汤",
        targetPinyin = "Māma gěiwǒ chéng le yídàwǎn rèhūhū de jītāng",
        wordChips = listOf("给我:gěiwǒ", "热乎乎:rèhūhū", "盛:chéng", "鸡汤:jītāng", "妈妈:Māma", "一大碗:yídàwǎn", "的:de", "了:le"),
        correctAnswer = "妈妈,给我,盛,了,一大碗,热乎乎,的,鸡汤",
        illustrationRes = 0,
        audioToSpeak = "妈妈给我盛了一大碗热乎乎的鸡汤。"
    ),
    Exercise(
        id = "u270_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong bantu ambilkan saya setengah mangkuk nasi lagi, terima kasih.",
        targetHanzi = "请 帮 我 再 盛 半碗 米饭 谢谢",
        targetPinyin = "Qǐng bāng wǒ zài chéng bànwǎn mǐfàn xièxie",
        wordChips = listOf("请:Qǐng", "盛:chéng", "半碗:bànwǎn", "帮:bāng", "谢谢:xièxie", "再:zài", "米饭:mǐfàn", "我:wǒ"),
        correctAnswer = "请,帮,我,再,盛,半碗,米饭,谢谢",
        audioToSpeak = "请帮我再盛半碗米饭谢谢。"
    )
)
