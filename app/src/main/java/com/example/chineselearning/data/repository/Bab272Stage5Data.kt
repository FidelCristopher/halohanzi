package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 272 - Stage 5: Menggerakkan, Meluncurkan & Berkontribusi
 * Kosakata: 调动 (diàodòng), 发动 (fādòng), 出力 (chūlì)
 */

val bab272Stage5Part1Exercises = listOf(
    Exercise(
        id = "u272_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有趣的课堂游戏充分调动了学生积极性",
        targetPinyin = "Yǒuqùde kètáng yóuxì chōngfèn diàodòng le xuésheng jījíxìng",
        targetTranslation = "Permainan kelas yang seru membangkitkan semangat belajar siswa.",
        dialogueSpeakerText = "冬天早上汽车发动后声音很平稳",
        dialogueSpeakerPinyin = "Dōngtiān zǎoshang qìchē fādòng hòu shēngyīn hěn píngwěn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("调动:diàodòng", "课堂:kètáng", "了:le", "学生:xuésheng", "充分:chōngfèn", "有趣的:Yǒuqùde", "游戏:yóuxì", "积极性:jījíxìng"),
        correctAnswer = "有趣的,课堂,游戏,充分,调动,了,学生,积极性",
        audioToSpeak = "有趣的课堂游戏充分调动了学生积极性。"
    ),
    Exercise(
        id = "u272_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "冬天早上汽车发动后声音很平稳",
        targetPinyin = "Dōngtiān zǎoshang qìchē fādòng hòu shēngyīn hěn píngwěn",
        targetTranslation = "Pagi musim dingin setelah mobil dinyalakan, suaranya sangat halus.",
        dialogueSpeakerText = "有趣的课堂游戏充分调动了学生积极性",
        dialogueSpeakerPinyin = "Yǒuqùde kètáng yóuxì chōngfèn diàodòng le xuésheng jījíxìng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("冬天:Dōngtiān", "平稳:píngwěn", "发动:fādòng", "声音:shēngyīn", "很:hěn", "早上:zǎoshang", "汽车:qìchē", "后:hòu"),
        correctAnswer = "冬天,早上,汽车,发动,后,声音,很,平稳",
        audioToSpeak = "冬天早上汽车发动后声音很平稳。"
    ),
    Exercise(
        id = "u272_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有趣的课堂游戏充分调动了学生积极性",
        targetPinyin = "Yǒuqùde kètáng yóuxì chōngfèn diàodòng le xuésheng jījíxìng",
        targetTranslation = "Permainan kelas yang seru membangkitkan semangat belajar siswa.",
        sentenceWithBlank = "____ 课堂 游戏 充分 调动 了 学生 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有趣的:Yǒuqùde", "积极性:jījíxìng", "调动:diàodòng", "课堂:kètáng"),
        correctAnswer = "有趣的,积极性",
        audioToSpeak = "有趣的课堂游戏充分调动了学生积极性。"
    ),
    Exercise(
        id = "u272_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "冬天早上汽车发动后声音很平稳",
        targetPinyin = "Dōngtiān zǎoshang qìchē fādòng hòu shēngyīn hěn píngwěn",
        targetTranslation = "Pagi musim dingin setelah mobil dinyalakan, suaranya sangat halus.",
        sentenceWithBlank = "____ 早上 汽车 发动 后 声音 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("冬天:Dōngtiān", "平稳:píngwěn", "发动:fādòng", "声音:shēngyīn"),
        correctAnswer = "冬天,平稳",
        audioToSpeak = "冬天早上汽车发动后声音很平稳。"
    ),
    Exercise(
        id = "u272_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调动",
        targetPinyin = "diàodòng",
        targetTranslation = "membangkitkan / memindah tugas",
        correctAnswer = "membangkitkan / memindah tugas",
        audioToSpeak = "调动",
        pictureOptions = listOf(
            PictureOption("u272_s5_p1_p1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u272_s5_p1_p1_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u272_s5_p1_p1_1", "membangkitkan / memindah tugas", "", R.drawable.art_work_clipboard, true),
            PictureOption("u272_s5_p1_p1_2", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u272_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发动",
        targetPinyin = "fādòng",
        targetTranslation = "menyalakan mesin / menggerakkan",
        correctAnswer = "menyalakan mesin / menggerakkan",
        audioToSpeak = "发动",
        pictureOptions = listOf(
            PictureOption("u272_s5_p1_p2_1", "menyalakan mesin / menggerakkan", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u272_s5_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u272_s5_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u272_s5_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u272_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s5_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u272_s5_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u272_s5_p1_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u272_s5_p1_q3_pc1_opt3", "memulai / meluncurkan", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u272_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s5_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u272_s5_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u272_s5_p1_q3_pc2_opt3", "membuka babak baru", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s5_p1_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u272_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s5_p1_q3_1", "调动", "diàodòng", "membangkitkan / memindah tugas"),
            MatchPairItem("u272_s5_p1_q3_2", "发动", "fādòng", "menyalakan mesin / menggerakkan"),
            MatchPairItem("u272_s5_p1_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s5_p1_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangkitkan / memindah tugas",
        sentenceWithBlank = "调动 (________)",
        targetHanzi = "调动",
        targetPinyin = "diàodòng",
        correctAnswer = "diaodong",
        keyboardKeys = listOf("d", "i", "a", "o", "n", "g", "e", "u", "b", "h", "j", "l"),
        audioToSpeak = "调动"
    ),
    Exercise(
        id = "u272_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalakan mesin / menggerakkan",
        sentenceWithBlank = "发动 (________)",
        targetHanzi = "发动",
        targetPinyin = "fādòng",
        correctAnswer = "fadong",
        keyboardKeys = listOf("f", "a", "d", "o", "n", "g", "e", "i", "u", "b", "h", "j"),
        audioToSpeak = "发动"
    ),
    Exercise(
        id = "u272_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有趣的 课堂 游戏 充分 调动 了 学生 积极性",
        targetPinyin = "Yǒuqùde kètáng yóuxì chōngfèn diàodòng le xuésheng jījíxìng",
        targetTranslation = "Permainan kelas yang seru membangkitkan semangat belajar siswa.",
        options = listOf(
            "Permainan kelas yang seru membangkitkan semangat belajar siswa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permainan kelas yang seru membangkitkan semangat belajar siswa.",
        audioToSpeak = "有趣的课堂游戏充分调动了学生积极性。"
    ),
    Exercise(
        id = "u272_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 早上 汽车 发动 后 声音 很 平稳",
        targetPinyin = "Dōngtiān zǎoshang qìchē fādòng hòu shēngyīn hěn píngwěn",
        targetTranslation = "Pagi musim dingin setelah mobil dinyalakan, suaranya sangat halus.",
        options = listOf(
            "Pagi musim dingin setelah mobil dinyalakan, suaranya sangat halus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi musim dingin setelah mobil dinyalakan, suaranya sangat halus.",
        audioToSpeak = "冬天早上汽车发动后声音很平稳。"
    ),
    Exercise(
        id = "u272_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "有趣的 课堂 游戏 充分 调动 了 学生 积极性",
        targetPinyin = "Yǒuqùde kètáng yóuxì chōngfèn diàodòng le xuésheng jījíxìng",
        targetTranslation = "Permainan kelas yang seru membangkitkan semangat belajar siswa.",
        sentenceWithBlank = "Permainan kelas yang seru ________ semangat belajar siswa.",
        options = listOf("merintis", "memulai", "membuka babak baru", "membangkitkan"),
        correctAnswer = "membangkitkan",
        audioToSpeak = "有趣的课堂游戏充分调动了学生积极性。"
    ),
    Exercise(
        id = "u272_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permainan kelas yang seru membangkitkan semangat belajar siswa.",
        targetHanzi = "有趣的 课堂 游戏 充分 调动 了 学生 积极性",
        targetPinyin = "Yǒuqùde kètáng yóuxì chōngfèn diàodòng le xuésheng jījíxìng",
        wordChips = listOf("调动:diàodòng", "课堂:kètáng", "了:le", "学生:xuésheng", "充分:chōngfèn", "有趣的:Yǒuqùde", "游戏:yóuxì", "积极性:jījíxìng"),
        correctAnswer = "有趣的,课堂,游戏,充分,调动,了,学生,积极性",
        illustrationRes = 0,
        audioToSpeak = "有趣的课堂游戏充分调动了学生积极性。"
    ),
    Exercise(
        id = "u272_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pagi musim dingin setelah mobil dinyalakan, suaranya sangat halus.",
        targetHanzi = "冬天 早上 汽车 发动 后 声音 很 平稳",
        targetPinyin = "Dōngtiān zǎoshang qìchē fādòng hòu shēngyīn hěn píngwěn",
        wordChips = listOf("冬天:Dōngtiān", "平稳:píngwěn", "发动:fādòng", "声音:shēngyīn", "很:hěn", "早上:zǎoshang", "汽车:qìchē", "后:hòu"),
        correctAnswer = "冬天,早上,汽车,发动,后,声音,很,平稳",
        audioToSpeak = "冬天早上汽车发动后声音很平稳。"
    )
)

val bab272Stage5Part2Exercises = listOf(
    Exercise(
        id = "u272_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发动",
        targetPinyin = "fādòng",
        targetTranslation = "menyalakan mesin / menggerakkan",
        correctAnswer = "menyalakan mesin / menggerakkan",
        audioToSpeak = "发动",
        pictureOptions = listOf(
            PictureOption("u272_s5_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u272_s5_p2_p1_1", "menyalakan mesin / menggerakkan", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u272_s5_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u272_s5_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u272_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出力",
        targetPinyin = "chūlì",
        targetTranslation = "turut membantu tenaga",
        correctAnswer = "turut membantu tenaga",
        audioToSpeak = "出力",
        pictureOptions = listOf(
            PictureOption("u272_s5_p2_p2_1", "turut membantu tenaga", "", R.drawable.art_rel_care, true),
            PictureOption("u272_s5_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u272_s5_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u272_s5_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u272_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s5_p2_q3_pc1_opt1", "memulai / meluncurkan", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s5_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u272_s5_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u272_s5_p2_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u272_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s5_p2_q3_pc2_opt2", "membuka babak baru", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s5_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u272_s5_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u272_s5_p2_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u272_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s5_p2_q3_1", "发动", "fādòng", "menyalakan mesin / menggerakkan"),
            MatchPairItem("u272_s5_p2_q3_2", "出力", "chūlì", "turut membantu tenaga"),
            MatchPairItem("u272_s5_p2_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s5_p2_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalakan mesin / menggerakkan",
        sentenceWithBlank = "发动 (________)",
        targetHanzi = "发动",
        targetPinyin = "fādòng",
        correctAnswer = "fadong",
        keyboardKeys = listOf("f", "a", "d", "o", "n", "g", "e", "i", "u", "b", "h", "j"),
        audioToSpeak = "发动"
    ),
    Exercise(
        id = "u272_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "turut membantu tenaga",
        sentenceWithBlank = "出力 (________)",
        targetHanzi = "出力",
        targetPinyin = "chūlì",
        correctAnswer = "chuli",
        keyboardKeys = listOf("c", "h", "u", "l", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "出力"
    ),
    Exercise(
        id = "u272_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护 家乡 环境 需要 每个 人 一起 出力",
        targetPinyin = "Bǎohù jiāxiāng huánjìng xūyào měigè rén yìqǐ chūlì",
        targetTranslation = "Menjaga lingkungan kampung halaman butuh kontribusi tenaga semua orang.",
        options = listOf(
            "Menjaga lingkungan kampung halaman butuh kontribusi tenaga semua orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjaga lingkungan kampung halaman butuh kontribusi tenaga semua orang.",
        audioToSpeak = "保护家乡环境需要每个人一起出力。"
    ),
    Exercise(
        id = "u272_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 工作 需要 他被 调动 到 深圳 分公司",
        targetPinyin = "Yīnwèi gōngzuò xūyào tābèi diàodòng dào Shēnzhèn fēngōngsī",
        targetTranslation = "Karena kebutuhan kerja, dia dipindah tugaskan ke cabang Shenzhen.",
        options = listOf(
            "Karena kebutuhan kerja, dia dipindah tugaskan ke cabang Shenzhen.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karena kebutuhan kerja, dia dipindah tugaskan ke cabang Shenzhen.",
        audioToSpeak = "因为工作需要他被调动到深圳分公司。"
    ),
    Exercise(
        id = "u272_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "保护 家乡 环境 需要 每个 人 一起 出力",
        targetPinyin = "Bǎohù jiāxiāng huánjìng xūyào měigè rén yìqǐ chūlì",
        targetTranslation = "Menjaga lingkungan kampung halaman butuh kontribusi tenaga semua orang.",
        sentenceWithBlank = "Arti dari 「发动」 adalah ________.",
        options = listOf("menyalakan mesin", "membuka babak baru", "memulai", "merintis"),
        correctAnswer = "menyalakan mesin",
        audioToSpeak = "保护家乡环境需要每个人一起出力。"
    ),
    Exercise(
        id = "u272_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjaga lingkungan kampung halaman butuh kontribusi tenaga semua orang.",
        targetHanzi = "保护 家乡 环境 需要 每个 人 一起 出力",
        targetPinyin = "Bǎohù jiāxiāng huánjìng xūyào měigè rén yìqǐ chūlì",
        wordChips = listOf("环境:huánjìng", "人:rén", "保护:Bǎohù", "家乡:jiāxiāng", "出力:chūlì", "需要:xūyào", "一起:yìqǐ", "每个:měigè"),
        correctAnswer = "保护,家乡,环境,需要,每个,人,一起,出力",
        illustrationRes = 0,
        audioToSpeak = "保护家乡环境需要每个人一起出力。"
    ),
    Exercise(
        id = "u272_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Karena kebutuhan kerja, dia dipindah tugaskan ke cabang Shenzhen.",
        targetHanzi = "因为 工作 需要 他被 调动 到 深圳 分公司",
        targetPinyin = "Yīnwèi gōngzuò xūyào tābèi diàodòng dào Shēnzhèn fēngōngsī",
        wordChips = listOf("需要:xūyào", "因为:Yīnwèi", "到:dào", "深圳:Shēnzhèn", "分公司:fēngōngsī", "他被:tābèi", "调动:diàodòng", "工作:gōngzuò"),
        correctAnswer = "因为,工作,需要,他被,调动,到,深圳,分公司",
        audioToSpeak = "因为工作需要他被调动到深圳分公司。"
    )
)
