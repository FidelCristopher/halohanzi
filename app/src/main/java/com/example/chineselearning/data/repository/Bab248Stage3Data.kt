package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 248 - Stage 3: Merancang, Merenovasi & Memperkirakan
 * Kosakata: 策划 (cèhuà), 改造 (gǎizào), 推测 (tuīcè)
 */

val bab248Stage3Part1Exercises = listOf(
    Exercise(
        id = "u248_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们正在为公司周年庆策划精彩节目",
        targetPinyin = "Wǒmen zhèngzài wèi gōngsī zhōuniánqìng cèhuà jīngcǎi jiémù",
        targetTranslation = "Kami sedang merencanakan acara seru untuk ulang tahun perusahaan.",
        dialogueSpeakerText = "这片老厂房经过改造变成了艺术区",
        dialogueSpeakerPinyin = "Zhèpiàn lǎo chǎngfáng jīngguò gǎizào biànchéngle yìshùqū",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公司:gōngsī", "周年庆:zhōuniánqìng", "节目:jiémù", "为:wèi", "精彩:jīngcǎi", "我们:Wǒmen", "策划:cèhuà", "正在:zhèngzài"),
        correctAnswer = "我们,正在,为,公司,周年庆,策划,精彩,节目",
        audioToSpeak = "我们正在为公司周年庆策划精彩节目。"
    ),
    Exercise(
        id = "u248_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这片老厂房经过改造变成了艺术区",
        targetPinyin = "Zhèpiàn lǎo chǎngfáng jīngguò gǎizào biànchéngle yìshùqū",
        targetTranslation = "Kawasan pabrik tua ini setelah direnovasi berubah menjadi distrik seni.",
        dialogueSpeakerText = "我们正在为公司周年庆策划精彩节目",
        dialogueSpeakerPinyin = "Wǒmen zhèngzài wèi gōngsī zhōuniánqìng cèhuà jīngcǎi jiémù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("改造:gǎizào", "经过:jīngguò", "厂房:chǎngfáng", "老:lǎo", "艺术区:yìshùqū", "变成了:biànchéngle", "这片:Zhèpiàn"),
        correctAnswer = "这片,老,厂房,经过,改造,变成了,艺术区",
        audioToSpeak = "这片老厂房经过改造变成了艺术区。"
    ),
    Exercise(
        id = "u248_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们正在为公司周年庆策划精彩节目",
        targetPinyin = "Wǒmen zhèngzài wèi gōngsī zhōuniánqìng cèhuà jīngcǎi jiémù",
        targetTranslation = "Kami sedang merencanakan acara seru untuk ulang tahun perusahaan.",
        sentenceWithBlank = "____ 正在 为 公司 周年庆 策划 精彩 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "节目:jiémù", "公司:gōngsī", "周年庆:zhōuniánqìng"),
        correctAnswer = "我们,节目",
        audioToSpeak = "我们正在为公司周年庆策划精彩节目。"
    ),
    Exercise(
        id = "u248_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这片老厂房经过改造变成了艺术区",
        targetPinyin = "Zhèpiàn lǎo chǎngfáng jīngguò gǎizào biànchéngle yìshùqū",
        targetTranslation = "Kawasan pabrik tua ini setelah direnovasi berubah menjadi distrik seni.",
        sentenceWithBlank = "____ 老 厂房 经过 改造 变成了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这片:Zhèpiàn", "艺术区:yìshùqū", "改造:gǎizào", "经过:jīngguò"),
        correctAnswer = "这片,艺术区",
        audioToSpeak = "这片老厂房经过改造变成了艺术区。"
    ),
    Exercise(
        id = "u248_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "策划",
        targetPinyin = "cèhuà",
        targetTranslation = "merencanakan acara",
        correctAnswer = "merencanakan acara",
        audioToSpeak = "策划",
        pictureOptions = listOf(
            PictureOption("u248_s3_p1_p1_1", "merencanakan acara", "", R.drawable.art_gram_future, true),
            PictureOption("u248_s3_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u248_s3_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u248_s3_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u248_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改造",
        targetPinyin = "gǎizào",
        targetTranslation = "merenovasi / mengubah",
        correctAnswer = "merenovasi / mengubah",
        audioToSpeak = "改造",
        pictureOptions = listOf(
            PictureOption("u248_s3_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u248_s3_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u248_s3_p1_p2_1", "merenovasi / mengubah", "", R.drawable.art_edu_study, true),
            PictureOption("u248_s3_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u248_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s3_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u248_s3_p1_q3_pc1_opt2", "kebijakan", "", R.drawable.art_law_court, true),
            PictureOption("u248_s3_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u248_s3_p1_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u248_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s3_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u248_s3_p1_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u248_s3_p1_q3_pc2_opt4", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true),
            PictureOption("u248_s3_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u248_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s3_p1_q3_1", "策划", "cèhuà", "merencanakan acara"),
            MatchPairItem("u248_s3_p1_q3_2", "改造", "gǎizào", "merenovasi / mengubah"),
            MatchPairItem("u248_s3_p1_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s3_p1_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merencanakan acara",
        sentenceWithBlank = "策划 (________)",
        targetHanzi = "策划",
        targetPinyin = "cèhuà",
        correctAnswer = "cehua",
        keyboardKeys = listOf("c", "e", "h", "u", "a", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "策划"
    ),
    Exercise(
        id = "u248_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merenovasi / mengubah",
        sentenceWithBlank = "改造 (________)",
        targetHanzi = "改造",
        targetPinyin = "gǎizào",
        correctAnswer = "gaizao",
        keyboardKeys = listOf("g", "a", "i", "z", "o", "e", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "改造"
    ),
    Exercise(
        id = "u248_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 正在 为 公司 周年庆 策划 精彩 节目",
        targetPinyin = "Wǒmen zhèngzài wèi gōngsī zhōuniánqìng cèhuà jīngcǎi jiémù",
        targetTranslation = "Kami sedang merencanakan acara seru untuk ulang tahun perusahaan.",
        options = listOf(
            "Kami sedang merencanakan acara seru untuk ulang tahun perusahaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami sedang merencanakan acara seru untuk ulang tahun perusahaan.",
        audioToSpeak = "我们正在为公司周年庆策划精彩节目。"
    ),
    Exercise(
        id = "u248_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这片 老 厂房 经过 改造 变成了 艺术区",
        targetPinyin = "Zhèpiàn lǎo chǎngfáng jīngguò gǎizào biànchéngle yìshùqū",
        targetTranslation = "Kawasan pabrik tua ini setelah direnovasi berubah menjadi distrik seni.",
        options = listOf(
            "Kawasan pabrik tua ini setelah direnovasi berubah menjadi distrik seni.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kawasan pabrik tua ini setelah direnovasi berubah menjadi distrik seni.",
        audioToSpeak = "这片老厂房经过改造变成了艺术区。"
    ),
    Exercise(
        id = "u248_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 正在 为 公司 周年庆 策划 精彩 节目",
        targetPinyin = "Wǒmen zhèngzài wèi gōngsī zhōuniánqìng cèhuà jīngcǎi jiémù",
        targetTranslation = "Kami sedang merencanakan acara seru untuk ulang tahun perusahaan.",
        sentenceWithBlank = "Kami sedang ________ seru untuk ulang tahun perusahaan.",
        options = listOf("resmi (pemerintah", "merencanakan acara", "kebijakan", "mekanisme"),
        correctAnswer = "merencanakan acara",
        audioToSpeak = "我们正在为公司周年庆策划精彩节目。"
    ),
    Exercise(
        id = "u248_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sedang merencanakan acara seru untuk ulang tahun perusahaan.",
        targetHanzi = "我们 正在 为 公司 周年庆 策划 精彩 节目",
        targetPinyin = "Wǒmen zhèngzài wèi gōngsī zhōuniánqìng cèhuà jīngcǎi jiémù",
        wordChips = listOf("公司:gōngsī", "周年庆:zhōuniánqìng", "节目:jiémù", "为:wèi", "精彩:jīngcǎi", "我们:Wǒmen", "策划:cèhuà", "正在:zhèngzài"),
        correctAnswer = "我们,正在,为,公司,周年庆,策划,精彩,节目",
        illustrationRes = 0,
        audioToSpeak = "我们正在为公司周年庆策划精彩节目。"
    ),
    Exercise(
        id = "u248_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kawasan pabrik tua ini setelah direnovasi berubah menjadi distrik seni.",
        targetHanzi = "这片 老 厂房 经过 改造 变成了 艺术区",
        targetPinyin = "Zhèpiàn lǎo chǎngfáng jīngguò gǎizào biànchéngle yìshùqū",
        wordChips = listOf("改造:gǎizào", "经过:jīngguò", "厂房:chǎngfáng", "老:lǎo", "艺术区:yìshùqū", "变成了:biànchéngle", "这片:Zhèpiàn"),
        correctAnswer = "这片,老,厂房,经过,改造,变成了,艺术区",
        audioToSpeak = "这片老厂房经过改造变成了艺术区。"
    )
)

val bab248Stage3Part2Exercises = listOf(
    Exercise(
        id = "u248_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改造",
        targetPinyin = "gǎizào",
        targetTranslation = "merenovasi / mengubah",
        correctAnswer = "merenovasi / mengubah",
        audioToSpeak = "改造",
        pictureOptions = listOf(
            PictureOption("u248_s3_p2_p1_1", "merenovasi / mengubah", "", R.drawable.art_tour_travel, true),
            PictureOption("u248_s3_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u248_s3_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u248_s3_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u248_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推测",
        targetPinyin = "tuīcè",
        targetTranslation = "memperkirakan / menduga",
        correctAnswer = "memperkirakan / menduga",
        audioToSpeak = "推测",
        pictureOptions = listOf(
            PictureOption("u248_s3_p2_p2_1", "memperkirakan / menduga", "", R.drawable.art_two_friends, true),
            PictureOption("u248_s3_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u248_s3_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u248_s3_p2_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u248_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s3_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u248_s3_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u248_s3_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u248_s3_p2_q3_pc1_opt3", "kebijakan", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u248_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s3_p2_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u248_s3_p2_q3_pc2_opt1", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true),
            PictureOption("u248_s3_p2_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u248_s3_p2_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u248_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s3_p2_q3_1", "改造", "gǎizào", "merenovasi / mengubah"),
            MatchPairItem("u248_s3_p2_q3_2", "推测", "tuīcè", "memperkirakan / menduga"),
            MatchPairItem("u248_s3_p2_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s3_p2_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merenovasi / mengubah",
        sentenceWithBlank = "改造 (________)",
        targetHanzi = "改造",
        targetPinyin = "gǎizào",
        correctAnswer = "gaizao",
        keyboardKeys = listOf("g", "a", "i", "z", "o", "e", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "改造"
    ),
    Exercise(
        id = "u248_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkirakan / menduga",
        sentenceWithBlank = "推测 (________)",
        targetHanzi = "推测",
        targetPinyin = "tuīcè",
        correctAnswer = "tuice",
        keyboardKeys = listOf("t", "u", "i", "c", "e", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "推测"
    ),
    Exercise(
        id = "u248_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看天上 的 乌云 我 推测 下午 会 下雨",
        targetPinyin = "Kàntiānshàng de wūyún wǒ tuīcè xiàwǔ huì xiàyǔ",
        targetTranslation = "Melihat awan gelap di langit, saya perkirakan sore akan hujan.",
        options = listOf(
            "Melihat awan gelap di langit, saya perkirakan sore akan hujan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Melihat awan gelap di langit, saya perkirakan sore akan hujan.",
        audioToSpeak = "看天上的乌云我推测下午会下雨。"
    ),
    Exercise(
        id = "u248_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她策划 的 生日 派对 让 朋友 非常 惊喜",
        targetPinyin = "Tācèhuà de shēngrì pàiduì ràng péngyou fēicháng jīngxǐ",
        targetTranslation = "Pesta ulang tahun yang dia rancang membuat temannya sangat terkejut senang.",
        options = listOf(
            "Pesta ulang tahun yang dia rancang membuat temannya sangat terkejut senang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pesta ulang tahun yang dia rancang membuat temannya sangat terkejut senang.",
        audioToSpeak = "她策划的生日派对让朋友非常惊喜。"
    ),
    Exercise(
        id = "u248_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "看天上 的 乌云 我 推测 下午 会 下雨",
        targetPinyin = "Kàntiānshàng de wūyún wǒ tuīcè xiàwǔ huì xiàyǔ",
        targetTranslation = "Melihat awan gelap di langit, saya perkirakan sore akan hujan.",
        sentenceWithBlank = "Arti dari 「改造」 adalah ________.",
        options = listOf("merenovasi", "mekanisme", "kebijakan", "resmi (pemerintah"),
        correctAnswer = "merenovasi",
        audioToSpeak = "看天上的乌云我推测下午会下雨。"
    ),
    Exercise(
        id = "u248_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melihat awan gelap di langit, saya perkirakan sore akan hujan.",
        targetHanzi = "看天上 的 乌云 我 推测 下午 会 下雨",
        targetPinyin = "Kàntiānshàng de wūyún wǒ tuīcè xiàwǔ huì xiàyǔ",
        wordChips = listOf("看天上:Kàntiānshàng", "乌云:wūyún", "推测:tuīcè", "下午:xiàwǔ", "我:wǒ", "的:de", "会:huì", "下雨:xiàyǔ"),
        correctAnswer = "看天上,的,乌云,我,推测,下午,会,下雨",
        illustrationRes = 0,
        audioToSpeak = "看天上的乌云我推测下午会下雨。"
    ),
    Exercise(
        id = "u248_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pesta ulang tahun yang dia rancang membuat temannya sangat terkejut senang.",
        targetHanzi = "她策划 的 生日 派对 让 朋友 非常 惊喜",
        targetPinyin = "Tācèhuà de shēngrì pàiduì ràng péngyou fēicháng jīngxǐ",
        wordChips = listOf("惊喜:jīngxǐ", "派对:pàiduì", "她策划:Tācèhuà", "生日:shēngrì", "的:de", "让:ràng", "朋友:péngyou", "非常:fēicháng"),
        correctAnswer = "她策划,的,生日,派对,让,朋友,非常,惊喜",
        audioToSpeak = "她策划的生日派对让朋友非常惊喜。"
    )
)
