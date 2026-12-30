package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 272 - Stage 1: Memulai, Membuka & Merintis
 * Kosakata: 启动 (qǐdòng), 开启 (kāiqǐ), 开创 (kāichuàng)
 */

val bab272Stage1Part1Exercises = listOf(
    Exercise(
        id = "u272_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新地铁线路建设项目下月正式启动",
        targetPinyin = "Xīn dìtiě xiànlù jiànshè xiàngmù xiàyuè zhèngshì qǐdòng",
        targetTranslation = "Proyek pembangunan jalur MRT baru resmi dimulai bulan depan.",
        dialogueSpeakerText = "大学毕业后她开启了全新的职场旅程",
        dialogueSpeakerPinyin = "Dàxué bìyè hòutā kāiqǐle quánxīn de zhíchǎng lǚchéng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("下月:xiàyuè", "项目:xiàngmù", "新:Xīn", "启动:qǐdòng", "正式:zhèngshì", "地铁:dìtiě", "建设:jiànshè", "线路:xiànlù"),
        correctAnswer = "新,地铁,线路,建设,项目,下月,正式,启动",
        audioToSpeak = "新地铁线路建设项目下月正式启动。"
    ),
    Exercise(
        id = "u272_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大学毕业后她开启了全新的职场旅程",
        targetPinyin = "Dàxué bìyè hòutā kāiqǐle quánxīn de zhíchǎng lǚchéng",
        targetTranslation = "Setelah lulus kuliah, dia memulai babak baru perjalanan kariernya.",
        dialogueSpeakerText = "新地铁线路建设项目下月正式启动",
        dialogueSpeakerPinyin = "Xīn dìtiě xiànlù jiànshè xiàngmù xiàyuè zhèngshì qǐdòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("后她:hòutā", "职场:zhíchǎng", "毕业:bìyè", "旅程:lǚchéng", "全新:quánxīn", "的:de", "开启了:kāiqǐle", "大学:Dàxué"),
        correctAnswer = "大学,毕业,后她,开启了,全新,的,职场,旅程",
        audioToSpeak = "大学毕业后她开启了全新的职场旅程。"
    ),
    Exercise(
        id = "u272_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新地铁线路建设项目下月正式启动",
        targetPinyin = "Xīn dìtiě xiànlù jiànshè xiàngmù xiàyuè zhèngshì qǐdòng",
        targetTranslation = "Proyek pembangunan jalur MRT baru resmi dimulai bulan depan.",
        sentenceWithBlank = "____ 地铁 线路 建设 项目 下月 正式 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新:Xīn", "启动:qǐdòng", "下月:xiàyuè", "项目:xiàngmù"),
        correctAnswer = "新,启动",
        audioToSpeak = "新地铁线路建设项目下月正式启动。"
    ),
    Exercise(
        id = "u272_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大学毕业后她开启了全新的职场旅程",
        targetPinyin = "Dàxué bìyè hòutā kāiqǐle quánxīn de zhíchǎng lǚchéng",
        targetTranslation = "Setelah lulus kuliah, dia memulai babak baru perjalanan kariernya.",
        sentenceWithBlank = "____ 毕业 后她 开启了 全新 的 职场 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大学:Dàxué", "旅程:lǚchéng", "后她:hòutā", "职场:zhíchǎng"),
        correctAnswer = "大学,旅程",
        audioToSpeak = "大学毕业后她开启了全新的职场旅程。"
    ),
    Exercise(
        id = "u272_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s1_p1_p1_1", "memulai / meluncurkan", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s1_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u272_s1_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u272_s1_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u272_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s1_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u272_s1_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u272_s1_p1_p2_1", "membuka babak baru", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s1_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u272_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开创",
        targetPinyin = "kāichuàng",
        targetTranslation = "merintis / mempelopori",
        correctAnswer = "merintis / mempelopori",
        audioToSpeak = "开创",
        pictureOptions = listOf(
            PictureOption("u272_s1_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u272_s1_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u272_s1_p1_q3_pc1_opt1", "merintis / mempelopori", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s1_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u272_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "筹备",
        targetPinyin = "chóubèi",
        targetTranslation = "mempersiapkan acara",
        correctAnswer = "mempersiapkan acara",
        audioToSpeak = "筹备",
        pictureOptions = listOf(
            PictureOption("u272_s1_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u272_s1_p1_q3_pc2_opt3", "mempersiapkan acara", "", R.drawable.art_work_clipboard, true),
            PictureOption("u272_s1_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u272_s1_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u272_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s1_p1_q3_1", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s1_p1_q3_2", "开启", "kāiqǐ", "membuka babak baru"),
            MatchPairItem("u272_s1_p1_q3_3", "开创", "kāichuàng", "merintis / mempelopori"),
            MatchPairItem("u272_s1_p1_q3_4", "筹备", "chóubèi", "mempersiapkan acara")
        )
    ),
    Exercise(
        id = "u272_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memulai / meluncurkan",
        sentenceWithBlank = "启动 (________)",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        correctAnswer = "qidong",
        keyboardKeys = listOf("q", "i", "d", "o", "n", "g", "a", "e", "u", "b", "h", "j"),
        audioToSpeak = "启动"
    ),
    Exercise(
        id = "u272_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuka babak baru",
        sentenceWithBlank = "开启 (________)",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        correctAnswer = "kaiqi",
        keyboardKeys = listOf("k", "a", "i", "q", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "开启"
    ),
    Exercise(
        id = "u272_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 地铁 线路 建设 项目 下月 正式 启动",
        targetPinyin = "Xīn dìtiě xiànlù jiànshè xiàngmù xiàyuè zhèngshì qǐdòng",
        targetTranslation = "Proyek pembangunan jalur MRT baru resmi dimulai bulan depan.",
        options = listOf(
            "Proyek pembangunan jalur MRT baru resmi dimulai bulan depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Proyek pembangunan jalur MRT baru resmi dimulai bulan depan.",
        audioToSpeak = "新地铁线路建设项目下月正式启动。"
    ),
    Exercise(
        id = "u272_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 毕业 后她 开启了 全新 的 职场 旅程",
        targetPinyin = "Dàxué bìyè hòutā kāiqǐle quánxīn de zhíchǎng lǚchéng",
        targetTranslation = "Setelah lulus kuliah, dia memulai babak baru perjalanan kariernya.",
        options = listOf(
            "Setelah lulus kuliah, dia memulai babak baru perjalanan kariernya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah lulus kuliah, dia memulai babak baru perjalanan kariernya.",
        audioToSpeak = "大学毕业后她开启了全新的职场旅程。"
    ),
    Exercise(
        id = "u272_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "新 地铁 线路 建设 项目 下月 正式 启动",
        targetPinyin = "Xīn dìtiě xiànlù jiànshè xiàngmù xiàyuè zhèngshì qǐdòng",
        targetTranslation = "Proyek pembangunan jalur MRT baru resmi dimulai bulan depan.",
        sentenceWithBlank = "Arti dari 「启动」 adalah ________.",
        options = listOf("merintis", "memulai", "membuka babak baru", "mempersiapkan acara"),
        correctAnswer = "memulai",
        audioToSpeak = "新地铁线路建设项目下月正式启动。"
    ),
    Exercise(
        id = "u272_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proyek pembangunan jalur MRT baru resmi dimulai bulan depan.",
        targetHanzi = "新 地铁 线路 建设 项目 下月 正式 启动",
        targetPinyin = "Xīn dìtiě xiànlù jiànshè xiàngmù xiàyuè zhèngshì qǐdòng",
        wordChips = listOf("下月:xiàyuè", "项目:xiàngmù", "新:Xīn", "启动:qǐdòng", "正式:zhèngshì", "地铁:dìtiě", "建设:jiànshè", "线路:xiànlù"),
        correctAnswer = "新,地铁,线路,建设,项目,下月,正式,启动",
        illustrationRes = 0,
        audioToSpeak = "新地铁线路建设项目下月正式启动。"
    ),
    Exercise(
        id = "u272_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah lulus kuliah, dia memulai babak baru perjalanan kariernya.",
        targetHanzi = "大学 毕业 后她 开启了 全新 的 职场 旅程",
        targetPinyin = "Dàxué bìyè hòutā kāiqǐle quánxīn de zhíchǎng lǚchéng",
        wordChips = listOf("后她:hòutā", "职场:zhíchǎng", "毕业:bìyè", "旅程:lǚchéng", "全新:quánxīn", "的:de", "开启了:kāiqǐle", "大学:Dàxué"),
        correctAnswer = "大学,毕业,后她,开启了,全新,的,职场,旅程",
        audioToSpeak = "大学毕业后她开启了全新的职场旅程。"
    )
)

val bab272Stage1Part2Exercises = listOf(
    Exercise(
        id = "u272_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s1_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u272_s1_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u272_s1_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u272_s1_p2_p1_1", "membuka babak baru", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u272_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开创",
        targetPinyin = "kāichuàng",
        targetTranslation = "merintis / mempelopori",
        correctAnswer = "merintis / mempelopori",
        audioToSpeak = "开创",
        pictureOptions = listOf(
            PictureOption("u272_s1_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u272_s1_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u272_s1_p2_p2_1", "merintis / mempelopori", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s1_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u272_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s1_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u272_s1_p2_q3_pc1_opt1", "memulai / meluncurkan", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s1_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u272_s1_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u272_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "筹备",
        targetPinyin = "chóubèi",
        targetTranslation = "mempersiapkan acara",
        correctAnswer = "mempersiapkan acara",
        audioToSpeak = "筹备",
        pictureOptions = listOf(
            PictureOption("u272_s1_p2_q3_pc2_opt3", "mempersiapkan acara", "", R.drawable.art_work_clipboard, true),
            PictureOption("u272_s1_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u272_s1_p2_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u272_s1_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u272_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s1_p2_q3_1", "开启", "kāiqǐ", "membuka babak baru"),
            MatchPairItem("u272_s1_p2_q3_2", "开创", "kāichuàng", "merintis / mempelopori"),
            MatchPairItem("u272_s1_p2_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s1_p2_q3_4", "筹备", "chóubèi", "mempersiapkan acara")
        )
    ),
    Exercise(
        id = "u272_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuka babak baru",
        sentenceWithBlank = "开启 (________)",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        correctAnswer = "kaiqi",
        keyboardKeys = listOf("k", "a", "i", "q", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "开启"
    ),
    Exercise(
        id = "u272_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merintis / mempelopori",
        sentenceWithBlank = "开创 (________)",
        targetHanzi = "开创",
        targetPinyin = "kāichuàng",
        correctAnswer = "kaichuang",
        keyboardKeys = listOf("k", "a", "i", "c", "h", "u", "n", "g", "e", "o", "b", "d"),
        audioToSpeak = "开创"
    ),
    Exercise(
        id = "u272_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这群 年轻人 凭着 热爱 开创 了 自己的 品牌",
        targetPinyin = "Zhèqún niánqīngrén píngzhe rè'ài kāichuàng le zìjǐde pǐnpái",
        targetTranslation = "Anak-anak muda ini merintis merek sendiri berbekal kecintaan mereka.",
        options = listOf(
            "Anak-anak muda ini merintis merek sendiri berbekal kecintaan mereka.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak-anak muda ini merintis merek sendiri berbekal kecintaan mereka.",
        audioToSpeak = "这群年轻人凭着热爱开创了自己的品牌。"
    ),
    Exercise(
        id = "u272_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 开车 前让 汽车 稍微 启动 预热 一下",
        targetPinyin = "Dōngtiān kāichē qiánràng qìchē shāowēi qǐdòng yùrè yíxià",
        targetTranslation = "Saat musim dingin, nyalakan mesin mobil sebentar sebelum jalan.",
        options = listOf(
            "Saat musim dingin, nyalakan mesin mobil sebentar sebelum jalan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat musim dingin, nyalakan mesin mobil sebentar sebelum jalan.",
        audioToSpeak = "冬天开车前让汽车稍微启动预热一下。"
    ),
    Exercise(
        id = "u272_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这群 年轻人 凭着 热爱 开创 了 自己的 品牌",
        targetPinyin = "Zhèqún niánqīngrén píngzhe rè'ài kāichuàng le zìjǐde pǐnpái",
        targetTranslation = "Anak-anak muda ini merintis merek sendiri berbekal kecintaan mereka.",
        sentenceWithBlank = "Arti dari 「开启」 adalah ________.",
        options = listOf("memulai", "membuka babak baru", "merintis", "mempersiapkan acara"),
        correctAnswer = "membuka babak baru",
        audioToSpeak = "这群年轻人凭着热爱开创了自己的品牌。"
    ),
    Exercise(
        id = "u272_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak muda ini merintis merek sendiri berbekal kecintaan mereka.",
        targetHanzi = "这群 年轻人 凭着 热爱 开创 了 自己的 品牌",
        targetPinyin = "Zhèqún niánqīngrén píngzhe rè'ài kāichuàng le zìjǐde pǐnpái",
        wordChips = listOf("了:le", "品牌:pǐnpái", "凭着:píngzhe", "年轻人:niánqīngrén", "热爱:rè'ài", "开创:kāichuàng", "自己的:zìjǐde", "这群:Zhèqún"),
        correctAnswer = "这群,年轻人,凭着,热爱,开创,了,自己的,品牌",
        illustrationRes = 0,
        audioToSpeak = "这群年轻人凭着热爱开创了自己的品牌。"
    ),
    Exercise(
        id = "u272_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat musim dingin, nyalakan mesin mobil sebentar sebelum jalan.",
        targetHanzi = "冬天 开车 前让 汽车 稍微 启动 预热 一下",
        targetPinyin = "Dōngtiān kāichē qiánràng qìchē shāowēi qǐdòng yùrè yíxià",
        wordChips = listOf("一下:yíxià", "开车:kāichē", "稍微:shāowēi", "启动:qǐdòng", "汽车:qìchē", "冬天:Dōngtiān", "前让:qiánràng", "预热:yùrè"),
        correctAnswer = "冬天,开车,前让,汽车,稍微,启动,预热,一下",
        audioToSpeak = "冬天开车前让汽车稍微启动预热一下。"
    )
)
