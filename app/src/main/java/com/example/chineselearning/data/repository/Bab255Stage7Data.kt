package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 255 - Stage 7: Teko & Menjepit
 * Kosakata: 壶 (hú), 夹 (jiā)
 */

val bab255Stage7Part1Exercises = listOf(
    Exercise(
        id = "u255_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请帮我沏一壶热的乌龙茶吧",
        targetPinyin = "Qǐngbāng wǒ qī yì hú rède wūlóngchá ba",
        targetTranslation = "Tolong bantu seduhkan seteko teh oolong panas.",
        dialogueSpeakerText = "妈妈用筷子给我夹了一块红烧肉",
        dialogueSpeakerPinyin = "Māma yòng kuàizi gěiwǒ jiā le yíkuài hóngshāoròu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("沏:qī", "请帮:Qǐngbāng", "吧:ba", "一:yì", "壶:hú", "热的:rède", "我:wǒ", "乌龙茶:wūlóngchá"),
        correctAnswer = "请帮,我,沏,一,壶,热的,乌龙茶,吧",
        audioToSpeak = "请帮我沏一壶热的乌龙茶吧。"
    ),
    Exercise(
        id = "u255_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈用筷子给我夹了一块红烧肉",
        targetPinyin = "Māma yòng kuàizi gěiwǒ jiā le yíkuài hóngshāoròu",
        targetTranslation = "Ibu mengambilkan saya sepotong daging semur dengan sumpit.",
        dialogueSpeakerText = "请帮我沏一壶热的乌龙茶吧",
        dialogueSpeakerPinyin = "Qǐngbāng wǒ qī yì hú rède wūlóngchá ba",
        dialogueBlankIsFirst = false,
        wordChips = listOf("用:yòng", "筷子:kuàizi", "红烧肉:hóngshāoròu", "妈妈:Māma", "夹:jiā", "了:le", "给我:gěiwǒ", "一块:yíkuài"),
        correctAnswer = "妈妈,用,筷子,给我,夹,了,一块,红烧肉",
        audioToSpeak = "妈妈用筷子给我夹了一块红烧肉。"
    ),
    Exercise(
        id = "u255_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请帮我沏一壶热的乌龙茶吧",
        targetPinyin = "Qǐngbāng wǒ qī yì hú rède wūlóngchá ba",
        targetTranslation = "Tolong bantu seduhkan seteko teh oolong panas.",
        sentenceWithBlank = "____ 我 沏 一 壶 热的 乌龙茶 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请帮:Qǐngbāng", "吧:ba", "沏:qī", "一:yì"),
        correctAnswer = "请帮,吧",
        audioToSpeak = "请帮我沏一壶热的乌龙茶吧。"
    ),
    Exercise(
        id = "u255_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈用筷子给我夹了一块红烧肉",
        targetPinyin = "Māma yòng kuàizi gěiwǒ jiā le yíkuài hóngshāoròu",
        targetTranslation = "Ibu mengambilkan saya sepotong daging semur dengan sumpit.",
        sentenceWithBlank = "____ 用 筷子 给我 夹 了 一块 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "红烧肉:hóngshāoròu", "用:yòng", "筷子:kuàizi"),
        correctAnswer = "妈妈,红烧肉",
        audioToSpeak = "妈妈用筷子给我夹了一块红烧肉。"
    ),
    Exercise(
        id = "u255_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "壶",
        targetPinyin = "hú",
        targetTranslation = "teko / ketel",
        correctAnswer = "teko / ketel",
        audioToSpeak = "壶",
        pictureOptions = listOf(
            PictureOption("u255_s7_p1_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u255_s7_p1_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u255_s7_p1_p1_1", "teko / ketel", "", R.drawable.art_food_cup, true),
            PictureOption("u255_s7_p1_p1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u255_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夹",
        targetPinyin = "jiā",
        targetTranslation = "menjepit / mengambil dengan sumpit",
        correctAnswer = "menjepit / mengambil dengan sumpit",
        audioToSpeak = "夹",
        pictureOptions = listOf(
            PictureOption("u255_s7_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u255_s7_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u255_s7_p1_p2_1", "menjepit / mengambil dengan sumpit", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u255_s7_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u255_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s7_p1_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u255_s7_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u255_s7_p1_q3_pc1_opt2", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s7_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u255_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s7_p1_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u255_s7_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u255_s7_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u255_s7_p1_q3_pc2_opt2", "multimedia", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u255_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s7_p1_q3_1", "壶", "hú", "teko / ketel"),
            MatchPairItem("u255_s7_p1_q3_2", "夹", "jiā", "menjepit / mengambil dengan sumpit"),
            MatchPairItem("u255_s7_p1_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s7_p1_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teko / ketel",
        sentenceWithBlank = "壶 (________)",
        targetHanzi = "壶",
        targetPinyin = "hú",
        correctAnswer = "hu",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "壶"
    ),
    Exercise(
        id = "u255_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjepit / mengambil dengan sumpit",
        sentenceWithBlank = "夹 (________)",
        targetHanzi = "夹",
        targetPinyin = "jiā",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "夹"
    ),
    Exercise(
        id = "u255_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请帮 我 沏 一 壶 热的 乌龙茶 吧",
        targetPinyin = "Qǐngbāng wǒ qī yì hú rède wūlóngchá ba",
        targetTranslation = "Tolong bantu seduhkan seteko teh oolong panas.",
        options = listOf(
            "Tolong bantu seduhkan seteko teh oolong panas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong bantu seduhkan seteko teh oolong panas.",
        audioToSpeak = "请帮我沏一壶热的乌龙茶吧。"
    ),
    Exercise(
        id = "u255_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 用 筷子 给我 夹 了 一块 红烧肉",
        targetPinyin = "Māma yòng kuàizi gěiwǒ jiā le yíkuài hóngshāoròu",
        targetTranslation = "Ibu mengambilkan saya sepotong daging semur dengan sumpit.",
        options = listOf(
            "Ibu mengambilkan saya sepotong daging semur dengan sumpit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu mengambilkan saya sepotong daging semur dengan sumpit.",
        audioToSpeak = "妈妈用筷子给我夹了一块红烧肉。"
    ),
    Exercise(
        id = "u255_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请帮 我 沏 一 壶 热的 乌龙茶 吧",
        targetPinyin = "Qǐngbāng wǒ qī yì hú rède wūlóngchá ba",
        targetTranslation = "Tolong bantu seduhkan seteko teh oolong panas.",
        sentenceWithBlank = "Tolong bantu seduhkan se________ teh oolong panas.",
        options = listOf("multimedia", "media baru", "teko", "penyiar"),
        correctAnswer = "teko",
        audioToSpeak = "请帮我沏一壶热的乌龙茶吧。"
    ),
    Exercise(
        id = "u255_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu seduhkan seteko teh oolong panas.",
        targetHanzi = "请帮 我 沏 一 壶 热的 乌龙茶 吧",
        targetPinyin = "Qǐngbāng wǒ qī yì hú rède wūlóngchá ba",
        wordChips = listOf("沏:qī", "请帮:Qǐngbāng", "吧:ba", "一:yì", "壶:hú", "热的:rède", "我:wǒ", "乌龙茶:wūlóngchá"),
        correctAnswer = "请帮,我,沏,一,壶,热的,乌龙茶,吧",
        illustrationRes = 0,
        audioToSpeak = "请帮我沏一壶热的乌龙茶吧。"
    ),
    Exercise(
        id = "u255_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ibu mengambilkan saya sepotong daging semur dengan sumpit.",
        targetHanzi = "妈妈 用 筷子 给我 夹 了 一块 红烧肉",
        targetPinyin = "Māma yòng kuàizi gěiwǒ jiā le yíkuài hóngshāoròu",
        wordChips = listOf("用:yòng", "筷子:kuàizi", "红烧肉:hóngshāoròu", "妈妈:Māma", "夹:jiā", "了:le", "给我:gěiwǒ", "一块:yíkuài"),
        correctAnswer = "妈妈,用,筷子,给我,夹,了,一块,红烧肉",
        audioToSpeak = "妈妈用筷子给我夹了一块红烧肉。"
    )
)

val bab255Stage7Part2Exercises = listOf(
    Exercise(
        id = "u255_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "壶",
        targetPinyin = "hú",
        targetTranslation = "teko / ketel",
        correctAnswer = "teko / ketel",
        audioToSpeak = "壶",
        pictureOptions = listOf(
            PictureOption("u255_s7_p2_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u255_s7_p2_p1_1", "teko / ketel", "", R.drawable.art_food_cup, true),
            PictureOption("u255_s7_p2_p1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u255_s7_p2_p1_3", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u255_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夹",
        targetPinyin = "jiā",
        targetTranslation = "menjepit / mengambil dengan sumpit",
        correctAnswer = "menjepit / mengambil dengan sumpit",
        audioToSpeak = "夹",
        pictureOptions = listOf(
            PictureOption("u255_s7_p2_p2_1", "menjepit / mengambil dengan sumpit", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u255_s7_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u255_s7_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u255_s7_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u255_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s7_p2_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u255_s7_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u255_s7_p2_q3_pc1_opt1", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s7_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u255_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s7_p2_q3_pc2_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u255_s7_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u255_s7_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u255_s7_p2_q3_pc2_opt4", "multimedia", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u255_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s7_p2_q3_1", "壶", "hú", "teko / ketel"),
            MatchPairItem("u255_s7_p2_q3_2", "夹", "jiā", "menjepit / mengambil dengan sumpit"),
            MatchPairItem("u255_s7_p2_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s7_p2_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teko / ketel",
        sentenceWithBlank = "壶 (________)",
        targetHanzi = "壶",
        targetPinyin = "hú",
        correctAnswer = "hu",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "壶"
    ),
    Exercise(
        id = "u255_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjepit / mengambil dengan sumpit",
        sentenceWithBlank = "夹 (________)",
        targetHanzi = "夹",
        targetPinyin = "jiā",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "夹"
    ),
    Exercise(
        id = "u255_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请把 这张 书签 夹 在 刚才 读到的 那页",
        targetPinyin = "Qǐngbǎ zhèzhāng shūqiān jiā zài gāngcái dúdàode nàyè",
        targetTranslation = "Tolong selipkan pembatas buku ini di halaman yang barusan dibaca.",
        options = listOf(
            "Tolong selipkan pembatas buku ini di halaman yang barusan dibaca.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong selipkan pembatas buku ini di halaman yang barusan dibaca.",
        audioToSpeak = "请把这张书签夹在刚才读到的那页。"
    ),
    Exercise(
        id = "u255_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌上 这把 紫砂 茶 壶 造型 非常 典雅",
        targetPinyin = "Zhuōshàng zhèbǎ zǐshā chá hú zàoxíng fēicháng diǎnyǎ",
        targetTranslation = "Teko teh tanah liat di atas meja ini bentuknya sangat elegan.",
        options = listOf(
            "Teko teh tanah liat di atas meja ini bentuknya sangat elegan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teko teh tanah liat di atas meja ini bentuknya sangat elegan.",
        audioToSpeak = "桌上这把紫砂茶壶造型非常典雅。"
    ),
    Exercise(
        id = "u255_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请把 这张 书签 夹 在 刚才 读到的 那页",
        targetPinyin = "Qǐngbǎ zhèzhāng shūqiān jiā zài gāngcái dúdàode nàyè",
        targetTranslation = "Tolong selipkan pembatas buku ini di halaman yang barusan dibaca.",
        sentenceWithBlank = "Arti dari 「壶」 adalah ________.",
        options = listOf("multimedia", "penyiar", "media baru", "teko"),
        correctAnswer = "teko",
        audioToSpeak = "请把这张书签夹在刚才读到的那页。"
    ),
    Exercise(
        id = "u255_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong selipkan pembatas buku ini di halaman yang barusan dibaca.",
        targetHanzi = "请把 这张 书签 夹 在 刚才 读到的 那页",
        targetPinyin = "Qǐngbǎ zhèzhāng shūqiān jiā zài gāngcái dúdàode nàyè",
        wordChips = listOf("在:zài", "这张:zhèzhāng", "请把:Qǐngbǎ", "夹:jiā", "刚才:gāngcái", "那页:nàyè", "读到的:dúdàode", "书签:shūqiān"),
        correctAnswer = "请把,这张,书签,夹,在,刚才,读到的,那页",
        illustrationRes = 0,
        audioToSpeak = "请把这张书签夹在刚才读到的那页。"
    ),
    Exercise(
        id = "u255_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Teko teh tanah liat di atas meja ini bentuknya sangat elegan.",
        targetHanzi = "桌上 这把 紫砂 茶 壶 造型 非常 典雅",
        targetPinyin = "Zhuōshàng zhèbǎ zǐshā chá hú zàoxíng fēicháng diǎnyǎ",
        wordChips = listOf("造型:zàoxíng", "非常:fēicháng", "壶:hú", "这把:zhèbǎ", "桌上:Zhuōshàng", "典雅:diǎnyǎ", "紫砂:zǐshā", "茶:chá"),
        correctAnswer = "桌上,这把,紫砂,茶,壶,造型,非常,典雅",
        audioToSpeak = "桌上这把紫砂茶壶造型非常典雅。"
    )
)
