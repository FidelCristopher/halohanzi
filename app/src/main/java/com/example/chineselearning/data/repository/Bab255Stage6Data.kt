package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 255 - Stage 6: Imbalan, Patuh & Campur Aduk
 * Kosakata: 回报 (huíbào), 听话 (tīnghuà), 杂 (zá)
 */

val bab255Stage6Part1Exercises = listOf(
    Exercise(
        id = "u255_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "只要踏实付出努力总会有回报的",
        targetPinyin = "Zhǐyào tāshi fùchū nǔlì zǒnghuì yǒu huíbào de",
        targetTranslation = "Asal berusaha dengan tekun, pasti akan ada hasilnya.",
        dialogueSpeakerText = "这只小狗非常听话叫它坐下就坐下",
        dialogueSpeakerPinyin = "Zhèzhī xiǎogǒu fēicháng tīnghuà jiàotā zuòxià jiù zuòxià",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "只要:Zhǐyào", "努力:nǔlì", "回报:huíbào", "总会:zǒnghuì", "有:yǒu", "付出:fùchū", "踏实:tāshi"),
        correctAnswer = "只要,踏实,付出,努力,总会,有,回报,的",
        audioToSpeak = "只要踏实付出努力总会有回报的。"
    ),
    Exercise(
        id = "u255_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这只小狗非常听话叫它坐下就坐下",
        targetPinyin = "Zhèzhī xiǎogǒu fēicháng tīnghuà jiàotā zuòxià jiù zuòxià",
        targetTranslation = "Anak anjing ini sangat patuh, disuruh duduk langsung duduk.",
        dialogueSpeakerText = "只要踏实付出努力总会有回报的",
        dialogueSpeakerPinyin = "Zhǐyào tāshi fùchū nǔlì zǒnghuì yǒu huíbào de",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坐下:zuòxià", "小狗:xiǎogǒu", "这只:Zhèzhī", "叫它:jiàotā", "坐下:zuòxià", "就:jiù", "非常:fēicháng", "听话:tīnghuà"),
        correctAnswer = "这只,小狗,非常,听话,叫它,坐下,就,坐下",
        audioToSpeak = "这只小狗非常听话叫它坐下就坐下。"
    ),
    Exercise(
        id = "u255_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "只要踏实付出努力总会有回报的",
        targetPinyin = "Zhǐyào tāshi fùchū nǔlì zǒnghuì yǒu huíbào de",
        targetTranslation = "Asal berusaha dengan tekun, pasti akan ada hasilnya.",
        sentenceWithBlank = "____ 踏实 付出 努力 总会 有 回报 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("只要:Zhǐyào", "的:de", "努力:nǔlì", "回报:huíbào"),
        correctAnswer = "只要,的",
        audioToSpeak = "只要踏实付出努力总会有回报的。"
    ),
    Exercise(
        id = "u255_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这只小狗非常听话叫它坐下就坐下",
        targetPinyin = "Zhèzhī xiǎogǒu fēicháng tīnghuà jiàotā zuòxià jiù zuòxià",
        targetTranslation = "Anak anjing ini sangat patuh, disuruh duduk langsung duduk.",
        sentenceWithBlank = "____ 小狗 非常 听话 叫它 坐下 就 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这只:Zhèzhī", "坐下:zuòxià", "小狗:xiǎogǒu", "叫它:jiàotā"),
        correctAnswer = "这只,坐下",
        audioToSpeak = "这只小狗非常听话叫它坐下就坐下。"
    ),
    Exercise(
        id = "u255_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回报",
        targetPinyin = "huíbào",
        targetTranslation = "balasan / imbalan",
        correctAnswer = "balasan / imbalan",
        audioToSpeak = "回报",
        pictureOptions = listOf(
            PictureOption("u255_s6_p1_p1_1", "balasan / imbalan", "", R.drawable.art_fam_home, true),
            PictureOption("u255_s6_p1_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u255_s6_p1_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u255_s6_p1_p1_2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u255_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听话",
        targetPinyin = "tīnghuà",
        targetTranslation = "patuh / penurut",
        correctAnswer = "patuh / penurut",
        audioToSpeak = "听话",
        pictureOptions = listOf(
            PictureOption("u255_s6_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u255_s6_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u255_s6_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u255_s6_p1_p2_1", "patuh / penurut", "", R.drawable.art_etq_bow, true)
        )
    ),
    Exercise(
        id = "u255_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s6_p1_q3_pc1_opt3", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s6_p1_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u255_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u255_s6_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u255_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s6_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u255_s6_p1_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u255_s6_p1_q3_pc2_opt4", "multimedia", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s6_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u255_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s6_p1_q3_1", "回报", "huíbào", "balasan / imbalan"),
            MatchPairItem("u255_s6_p1_q3_2", "听话", "tīnghuà", "patuh / penurut"),
            MatchPairItem("u255_s6_p1_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s6_p1_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "balasan / imbalan",
        sentenceWithBlank = "回报 (________)",
        targetHanzi = "回报",
        targetPinyin = "huíbào",
        correctAnswer = "huibao",
        keyboardKeys = listOf("h", "u", "i", "b", "a", "o", "e", "d", "g", "j", "l", "m"),
        audioToSpeak = "回报"
    ),
    Exercise(
        id = "u255_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "patuh / penurut",
        sentenceWithBlank = "听话 (________)",
        targetHanzi = "听话",
        targetPinyin = "tīnghuà",
        correctAnswer = "tinghua",
        keyboardKeys = listOf("t", "i", "n", "g", "h", "u", "a", "e", "o", "b", "d", "j"),
        audioToSpeak = "听话"
    ),
    Exercise(
        id = "u255_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 踏实 付出 努力 总会 有 回报 的",
        targetPinyin = "Zhǐyào tāshi fùchū nǔlì zǒnghuì yǒu huíbào de",
        targetTranslation = "Asal berusaha dengan tekun, pasti akan ada hasilnya.",
        options = listOf(
            "Asal berusaha dengan tekun, pasti akan ada hasilnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Asal berusaha dengan tekun, pasti akan ada hasilnya.",
        audioToSpeak = "只要踏实付出努力总会有回报的。"
    ),
    Exercise(
        id = "u255_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这只 小狗 非常 听话 叫它 坐下 就 坐下",
        targetPinyin = "Zhèzhī xiǎogǒu fēicháng tīnghuà jiàotā zuòxià jiù zuòxià",
        targetTranslation = "Anak anjing ini sangat patuh, disuruh duduk langsung duduk.",
        options = listOf(
            "Anak anjing ini sangat patuh, disuruh duduk langsung duduk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak anjing ini sangat patuh, disuruh duduk langsung duduk.",
        audioToSpeak = "这只小狗非常听话叫它坐下就坐下。"
    ),
    Exercise(
        id = "u255_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "只要 踏实 付出 努力 总会 有 回报 的",
        targetPinyin = "Zhǐyào tāshi fùchū nǔlì zǒnghuì yǒu huíbào de",
        targetTranslation = "Asal berusaha dengan tekun, pasti akan ada hasilnya.",
        sentenceWithBlank = "Arti dari 「回报」 adalah ________.",
        options = listOf("media baru", "balasan", "multimedia", "penyiar"),
        correctAnswer = "balasan",
        audioToSpeak = "只要踏实付出努力总会有回报的。"
    ),
    Exercise(
        id = "u255_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asal berusaha dengan tekun, pasti akan ada hasilnya.",
        targetHanzi = "只要 踏实 付出 努力 总会 有 回报 的",
        targetPinyin = "Zhǐyào tāshi fùchū nǔlì zǒnghuì yǒu huíbào de",
        wordChips = listOf("的:de", "只要:Zhǐyào", "努力:nǔlì", "回报:huíbào", "总会:zǒnghuì", "有:yǒu", "付出:fùchū", "踏实:tāshi"),
        correctAnswer = "只要,踏实,付出,努力,总会,有,回报,的",
        illustrationRes = 0,
        audioToSpeak = "只要踏实付出努力总会有回报的。"
    ),
    Exercise(
        id = "u255_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak anjing ini sangat patuh, disuruh duduk langsung duduk.",
        targetHanzi = "这只 小狗 非常 听话 叫它 坐下 就 坐下",
        targetPinyin = "Zhèzhī xiǎogǒu fēicháng tīnghuà jiàotā zuòxià jiù zuòxià",
        wordChips = listOf("坐下:zuòxià", "小狗:xiǎogǒu", "这只:Zhèzhī", "叫它:jiàotā", "坐下:zuòxià", "就:jiù", "非常:fēicháng", "听话:tīnghuà"),
        correctAnswer = "这只,小狗,非常,听话,叫它,坐下,就,坐下",
        audioToSpeak = "这只小狗非常听话叫它坐下就坐下。"
    )
)

val bab255Stage6Part2Exercises = listOf(
    Exercise(
        id = "u255_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听话",
        targetPinyin = "tīnghuà",
        targetTranslation = "patuh / penurut",
        correctAnswer = "patuh / penurut",
        audioToSpeak = "听话",
        pictureOptions = listOf(
            PictureOption("u255_s6_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u255_s6_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u255_s6_p2_p1_1", "patuh / penurut", "", R.drawable.art_etq_bow, true),
            PictureOption("u255_s6_p2_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u255_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "杂",
        targetPinyin = "zá",
        targetTranslation = "bercampur / beragam",
        correctAnswer = "bercampur / beragam",
        audioToSpeak = "杂",
        pictureOptions = listOf(
            PictureOption("u255_s6_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u255_s6_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u255_s6_p2_p2_1", "bercampur / beragam", "", R.drawable.art_two_friends, true),
            PictureOption("u255_s6_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u255_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s6_p2_q3_pc1_opt4", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s6_p2_q3_pc1_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u255_s6_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u255_s6_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u255_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s6_p2_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u255_s6_p2_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u255_s6_p2_q3_pc2_opt3", "multimedia", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s6_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u255_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s6_p2_q3_1", "听话", "tīnghuà", "patuh / penurut"),
            MatchPairItem("u255_s6_p2_q3_2", "杂", "zá", "bercampur / beragam"),
            MatchPairItem("u255_s6_p2_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s6_p2_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "patuh / penurut",
        sentenceWithBlank = "听话 (________)",
        targetHanzi = "听话",
        targetPinyin = "tīnghuà",
        correctAnswer = "tinghua",
        keyboardKeys = listOf("t", "i", "n", "g", "h", "u", "a", "e", "o", "b", "d", "j"),
        audioToSpeak = "听话"
    ),
    Exercise(
        id = "u255_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bercampur / beragam",
        sentenceWithBlank = "杂 (________)",
        targetHanzi = "杂",
        targetPinyin = "zá",
        correctAnswer = "za",
        keyboardKeys = listOf("z", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "杂"
    ),
    Exercise(
        id = "u255_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书房 里的 杂物 太多 周末 得 整理 一下",
        targetPinyin = "Shūfáng lǐde záwù tàiduō zhōumò děi zhěnglǐ yíxià",
        targetTranslation = "Barang campur aduk di ruang belajar terlalu banyak, akhir pekan harus dirapikan.",
        options = listOf(
            "Barang campur aduk di ruang belajar terlalu banyak, akhir pekan harus dirapikan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Barang campur aduk di ruang belajar terlalu banyak, akhir pekan harus dirapikan.",
        audioToSpeak = "书房里的杂物太多周末得整理一下。"
    ),
    Exercise(
        id = "u255_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长大了 我 要 好好 回报 父母 的 养育之恩",
        targetPinyin = "Zhǎngdàle wǒ yào hǎohāo huíbào fùmǔ de yǎngyùzhī'ēn",
        targetTranslation = "Setelah dewasa saya ingin membalas jasa orang tua dengan baik.",
        options = listOf(
            "Setelah dewasa saya ingin membalas jasa orang tua dengan baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah dewasa saya ingin membalas jasa orang tua dengan baik.",
        audioToSpeak = "长大了我要好好回报父母的养育之恩。"
    ),
    Exercise(
        id = "u255_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "书房 里的 杂物 太多 周末 得 整理 一下",
        targetPinyin = "Shūfáng lǐde záwù tàiduō zhōumò děi zhěnglǐ yíxià",
        targetTranslation = "Barang campur aduk di ruang belajar terlalu banyak, akhir pekan harus dirapikan.",
        sentenceWithBlank = "Arti dari 「听话」 adalah ________.",
        options = listOf("penyiar", "patuh", "multimedia", "media baru"),
        correctAnswer = "patuh",
        audioToSpeak = "书房里的杂物太多周末得整理一下。"
    ),
    Exercise(
        id = "u255_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Barang campur aduk di ruang belajar terlalu banyak, akhir pekan harus dirapikan.",
        targetHanzi = "书房 里的 杂物 太多 周末 得 整理 一下",
        targetPinyin = "Shūfáng lǐde záwù tàiduō zhōumò děi zhěnglǐ yíxià",
        wordChips = listOf("杂物:záwù", "书房:Shūfáng", "里的:lǐde", "太多:tàiduō", "整理:zhěnglǐ", "得:děi", "周末:zhōumò", "一下:yíxià"),
        correctAnswer = "书房,里的,杂物,太多,周末,得,整理,一下",
        illustrationRes = 0,
        audioToSpeak = "书房里的杂物太多周末得整理一下。"
    ),
    Exercise(
        id = "u255_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah dewasa saya ingin membalas jasa orang tua dengan baik.",
        targetHanzi = "长大了 我 要 好好 回报 父母 的 养育之恩",
        targetPinyin = "Zhǎngdàle wǒ yào hǎohāo huíbào fùmǔ de yǎngyùzhī'ēn",
        wordChips = listOf("养育之恩:yǎngyùzhī'ēn", "长大了:Zhǎngdàle", "父母:fùmǔ", "好好:hǎohāo", "的:de", "我:wǒ", "要:yào", "回报:huíbào"),
        correctAnswer = "长大了,我,要,好好,回报,父母,的,养育之恩",
        audioToSpeak = "长大了我要好好回报父母的养育之恩。"
    )
)
