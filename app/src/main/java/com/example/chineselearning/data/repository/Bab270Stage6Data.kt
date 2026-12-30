package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 270 - Stage 6: Memainkan Musik, Menempuh Studi & Paman
 * Kosakata: 演奏 (yǎnzòu), 就读 (jiùdú), 舅舅 (jiùjiu)
 */

val bab270Stage6Part1Exercises = listOf(
    Exercise(
        id = "u270_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小提琴家在音乐厅精彩演奏了经典名曲",
        targetPinyin = "Xiǎotíqínjiā zài yīnyuètīng jīngcǎi yǎnzòu le jīngdiǎn míngqǔ",
        targetTranslation = "Pemain biola memainkan karya klasik dengan memukau di gedung konser.",
        dialogueSpeakerText = "表弟目前就读于北京的一所重点大学",
        dialogueSpeakerPinyin = "Biǎodì mùqián jiùdúyú Běijīng de yìsuǒ zhòngdiǎn dàxué",
        dialogueBlankIsFirst = true,
        wordChips = listOf("名曲:míngqǔ", "小提琴家:Xiǎotíqínjiā", "演奏:yǎnzòu", "音乐厅:yīnyuètīng", "了:le", "经典:jīngdiǎn", "在:zài", "精彩:jīngcǎi"),
        correctAnswer = "小提琴家,在,音乐厅,精彩,演奏,了,经典,名曲",
        audioToSpeak = "小提琴家在音乐厅精彩演奏了经典名曲。"
    ),
    Exercise(
        id = "u270_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "表弟目前就读于北京的一所重点大学",
        targetPinyin = "Biǎodì mùqián jiùdúyú Běijīng de yìsuǒ zhòngdiǎn dàxué",
        targetTranslation = "Sepupu laki-laki saat ini menempuh kuliah di universitas ternama Beijing.",
        dialogueSpeakerText = "小提琴家在音乐厅精彩演奏了经典名曲",
        dialogueSpeakerPinyin = "Xiǎotíqínjiā zài yīnyuètīng jīngcǎi yǎnzòu le jīngdiǎn míngqǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "北京:Běijīng", "一所:yìsuǒ", "就读于:jiùdúyú", "大学:dàxué", "目前:mùqián", "表弟:Biǎodì", "重点:zhòngdiǎn"),
        correctAnswer = "表弟,目前,就读于,北京,的,一所,重点,大学",
        audioToSpeak = "表弟目前就读于北京的一所重点大学。"
    ),
    Exercise(
        id = "u270_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小提琴家在音乐厅精彩演奏了经典名曲",
        targetPinyin = "Xiǎotíqínjiā zài yīnyuètīng jīngcǎi yǎnzòu le jīngdiǎn míngqǔ",
        targetTranslation = "Pemain biola memainkan karya klasik dengan memukau di gedung konser.",
        sentenceWithBlank = "____ 在 音乐厅 精彩 演奏 了 经典 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小提琴家:Xiǎotíqínjiā", "名曲:míngqǔ", "演奏:yǎnzòu", "音乐厅:yīnyuètīng"),
        correctAnswer = "小提琴家,名曲",
        audioToSpeak = "小提琴家在音乐厅精彩演奏了经典名曲。"
    ),
    Exercise(
        id = "u270_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "表弟目前就读于北京的一所重点大学",
        targetPinyin = "Biǎodì mùqián jiùdúyú Běijīng de yìsuǒ zhòngdiǎn dàxué",
        targetTranslation = "Sepupu laki-laki saat ini menempuh kuliah di universitas ternama Beijing.",
        sentenceWithBlank = "____ 目前 就读于 北京 的 一所 重点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("表弟:Biǎodì", "大学:dàxué", "的:de", "北京:Běijīng"),
        correctAnswer = "表弟,大学",
        audioToSpeak = "表弟目前就读于北京的一所重点大学。"
    ),
    Exercise(
        id = "u270_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演奏",
        targetPinyin = "yǎnzòu",
        targetTranslation = "memainkan alat musik",
        correctAnswer = "memainkan alat musik",
        audioToSpeak = "演奏",
        pictureOptions = listOf(
            PictureOption("u270_s6_p1_p1_1", "memainkan alat musik", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u270_s6_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u270_s6_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u270_s6_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u270_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就读",
        targetPinyin = "jiùdú",
        targetTranslation = "menempuh pendidikan di",
        correctAnswer = "menempuh pendidikan di",
        audioToSpeak = "就读",
        pictureOptions = listOf(
            PictureOption("u270_s6_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u270_s6_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u270_s6_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u270_s6_p1_p2_1", "menempuh pendidikan di", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u270_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s6_p1_q3_pc1_opt4", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s6_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u270_s6_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u270_s6_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u270_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s6_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u270_s6_p1_q3_pc2_opt2", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true),
            PictureOption("u270_s6_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u270_s6_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u270_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s6_p1_q3_1", "演奏", "yǎnzòu", "memainkan alat musik"),
            MatchPairItem("u270_s6_p1_q3_2", "就读", "jiùdú", "menempuh pendidikan di"),
            MatchPairItem("u270_s6_p1_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s6_p1_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memainkan alat musik",
        sentenceWithBlank = "演奏 (________)",
        targetHanzi = "演奏",
        targetPinyin = "yǎnzòu",
        correctAnswer = "yanzou",
        keyboardKeys = listOf("y", "a", "n", "z", "o", "u", "e", "i", "b", "d", "g", "h"),
        audioToSpeak = "演奏"
    ),
    Exercise(
        id = "u270_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menempuh pendidikan di",
        sentenceWithBlank = "就读 (________)",
        targetHanzi = "就读",
        targetPinyin = "jiùdú",
        correctAnswer = "jiudu",
        keyboardKeys = listOf("j", "i", "u", "d", "a", "e", "o", "b", "g", "h", "l", "m"),
        audioToSpeak = "就读"
    ),
    Exercise(
        id = "u270_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小提琴家 在 音乐厅 精彩 演奏 了 经典 名曲",
        targetPinyin = "Xiǎotíqínjiā zài yīnyuètīng jīngcǎi yǎnzòu le jīngdiǎn míngqǔ",
        targetTranslation = "Pemain biola memainkan karya klasik dengan memukau di gedung konser.",
        options = listOf(
            "Pemain biola memainkan karya klasik dengan memukau di gedung konser.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pemain biola memainkan karya klasik dengan memukau di gedung konser.",
        audioToSpeak = "小提琴家在音乐厅精彩演奏了经典名曲。"
    ),
    Exercise(
        id = "u270_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "表弟 目前 就读于 北京 的 一所 重点 大学",
        targetPinyin = "Biǎodì mùqián jiùdúyú Běijīng de yìsuǒ zhòngdiǎn dàxué",
        targetTranslation = "Sepupu laki-laki saat ini menempuh kuliah di universitas ternama Beijing.",
        options = listOf(
            "Sepupu laki-laki saat ini menempuh kuliah di universitas ternama Beijing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepupu laki-laki saat ini menempuh kuliah di universitas ternama Beijing.",
        audioToSpeak = "表弟目前就读于北京的一所重点大学。"
    ),
    Exercise(
        id = "u270_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小提琴家 在 音乐厅 精彩 演奏 了 经典 名曲",
        targetPinyin = "Xiǎotíqínjiā zài yīnyuètīng jīngcǎi yǎnzòu le jīngdiǎn míngqǔ",
        targetTranslation = "Pemain biola memainkan karya klasik dengan memukau di gedung konser.",
        sentenceWithBlank = "Arti dari 「演奏」 adalah ________.",
        options = listOf("sangat besar", "evolusi", "memainkan alat musik", "mengoptimalkan"),
        correctAnswer = "memainkan alat musik",
        audioToSpeak = "小提琴家在音乐厅精彩演奏了经典名曲。"
    ),
    Exercise(
        id = "u270_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemain biola memainkan karya klasik dengan memukau di gedung konser.",
        targetHanzi = "小提琴家 在 音乐厅 精彩 演奏 了 经典 名曲",
        targetPinyin = "Xiǎotíqínjiā zài yīnyuètīng jīngcǎi yǎnzòu le jīngdiǎn míngqǔ",
        wordChips = listOf("名曲:míngqǔ", "小提琴家:Xiǎotíqínjiā", "演奏:yǎnzòu", "音乐厅:yīnyuètīng", "了:le", "经典:jīngdiǎn", "在:zài", "精彩:jīngcǎi"),
        correctAnswer = "小提琴家,在,音乐厅,精彩,演奏,了,经典,名曲",
        illustrationRes = 0,
        audioToSpeak = "小提琴家在音乐厅精彩演奏了经典名曲。"
    ),
    Exercise(
        id = "u270_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sepupu laki-laki saat ini menempuh kuliah di universitas ternama Beijing.",
        targetHanzi = "表弟 目前 就读于 北京 的 一所 重点 大学",
        targetPinyin = "Biǎodì mùqián jiùdúyú Běijīng de yìsuǒ zhòngdiǎn dàxué",
        wordChips = listOf("的:de", "北京:Běijīng", "一所:yìsuǒ", "就读于:jiùdúyú", "大学:dàxué", "目前:mùqián", "表弟:Biǎodì", "重点:zhòngdiǎn"),
        correctAnswer = "表弟,目前,就读于,北京,的,一所,重点,大学",
        audioToSpeak = "表弟目前就读于北京的一所重点大学。"
    )
)

val bab270Stage6Part2Exercises = listOf(
    Exercise(
        id = "u270_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就读",
        targetPinyin = "jiùdú",
        targetTranslation = "menempuh pendidikan di",
        correctAnswer = "menempuh pendidikan di",
        audioToSpeak = "就读",
        pictureOptions = listOf(
            PictureOption("u270_s6_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u270_s6_p2_p1_1", "menempuh pendidikan di", "", R.drawable.art_edu_school, true),
            PictureOption("u270_s6_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u270_s6_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u270_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舅舅",
        targetPinyin = "jiùjiu",
        targetTranslation = "paman (kakak/adik ibu)",
        correctAnswer = "paman (kakak/adik ibu)",
        audioToSpeak = "舅舅",
        pictureOptions = listOf(
            PictureOption("u270_s6_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u270_s6_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u270_s6_p2_p2_1", "paman (kakak/adik ibu)", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u270_s6_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u270_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s6_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u270_s6_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u270_s6_p2_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u270_s6_p2_q3_pc1_opt1", "mengoptimalkan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u270_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s6_p2_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u270_s6_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u270_s6_p2_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u270_s6_p2_q3_pc2_opt3", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u270_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s6_p2_q3_1", "就读", "jiùdú", "menempuh pendidikan di"),
            MatchPairItem("u270_s6_p2_q3_2", "舅舅", "jiùjiu", "paman (kakak/adik ibu)"),
            MatchPairItem("u270_s6_p2_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s6_p2_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menempuh pendidikan di",
        sentenceWithBlank = "就读 (________)",
        targetHanzi = "就读",
        targetPinyin = "jiùdú",
        correctAnswer = "jiudu",
        keyboardKeys = listOf("j", "i", "u", "d", "a", "e", "o", "b", "g", "h", "l", "m"),
        audioToSpeak = "就读"
    ),
    Exercise(
        id = "u270_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paman (kakak/adik ibu)",
        sentenceWithBlank = "舅舅 (________)",
        targetHanzi = "舅舅",
        targetPinyin = "jiùjiu",
        correctAnswer = "jiujiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "舅舅"
    ),
    Exercise(
        id = "u270_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 舅舅 开车带 我们 去 郊外 摘 草莓",
        targetPinyin = "Zhōumò jiùjiu kāichēdài wǒmen qù jiāowài zhāi cǎoméi",
        targetTranslation = "Akhir pekan Paman menyetir mengajak kami memetik stroberi di pinggiran kota.",
        options = listOf(
            "Akhir pekan Paman menyetir mengajak kami memetik stroberi di pinggiran kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan Paman menyetir mengajak kami memetik stroberi di pinggiran kota.",
        audioToSpeak = "周末舅舅开车带我们去郊外摘草莓。"
    ),
    Exercise(
        id = "u270_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她演奏 钢琴 时 专注 的 神情 非常 迷人",
        targetPinyin = "Tāyǎnzòu gāngqín shí zhuānzhù de shénqíng fēicháng mírén",
        targetTranslation = "Ekspresi fokusnya saat memainkan piano sangat memukau.",
        options = listOf(
            "Ekspresi fokusnya saat memainkan piano sangat memukau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ekspresi fokusnya saat memainkan piano sangat memukau.",
        audioToSpeak = "她演奏钢琴时专注的神情非常迷人。"
    ),
    Exercise(
        id = "u270_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 舅舅 开车带 我们 去 郊外 摘 草莓",
        targetPinyin = "Zhōumò jiùjiu kāichēdài wǒmen qù jiāowài zhāi cǎoméi",
        targetTranslation = "Akhir pekan Paman menyetir mengajak kami memetik stroberi di pinggiran kota.",
        sentenceWithBlank = "Arti dari 「就读」 adalah ________.",
        options = listOf("evolusi", "menempuh pendidikan di", "sangat besar", "mengoptimalkan"),
        correctAnswer = "menempuh pendidikan di",
        audioToSpeak = "周末舅舅开车带我们去郊外摘草莓。"
    ),
    Exercise(
        id = "u270_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan Paman menyetir mengajak kami memetik stroberi di pinggiran kota.",
        targetHanzi = "周末 舅舅 开车带 我们 去 郊外 摘 草莓",
        targetPinyin = "Zhōumò jiùjiu kāichēdài wǒmen qù jiāowài zhāi cǎoméi",
        wordChips = listOf("摘:zhāi", "舅舅:jiùjiu", "草莓:cǎoméi", "郊外:jiāowài", "我们:wǒmen", "开车带:kāichēdài", "去:qù", "周末:Zhōumò"),
        correctAnswer = "周末,舅舅,开车带,我们,去,郊外,摘,草莓",
        illustrationRes = 0,
        audioToSpeak = "周末舅舅开车带我们去郊外摘草莓。"
    ),
    Exercise(
        id = "u270_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ekspresi fokusnya saat memainkan piano sangat memukau.",
        targetHanzi = "她演奏 钢琴 时 专注 的 神情 非常 迷人",
        targetPinyin = "Tāyǎnzòu gāngqín shí zhuānzhù de shénqíng fēicháng mírén",
        wordChips = listOf("专注:zhuānzhù", "迷人:mírén", "她演奏:Tāyǎnzòu", "钢琴:gāngqín", "非常:fēicháng", "时:shí", "的:de", "神情:shénqíng"),
        correctAnswer = "她演奏,钢琴,时,专注,的,神情,非常,迷人",
        audioToSpeak = "她演奏钢琴时专注的神情非常迷人。"
    )
)
