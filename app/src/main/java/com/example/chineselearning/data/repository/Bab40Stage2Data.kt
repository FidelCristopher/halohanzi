package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 40 - Stage 2: Lingkungan Sekolah, Kepala Sekolah & Buku Pelajaran
 * Kosakata: 校园 (xiàoyuán), 校长 (xiàozhǎng), 课本 (kèběn)
 */

val bab40Stage2Part1Exercises = listOf(
    Exercise(
        id = "u40_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "校园",
        targetPinyin = "xiàoyuán",
        targetTranslation = "lingkungan sekolah",
        correctAnswer = "lingkungan sekolah",
        audioToSpeak = "校园",
        pictureOptions = listOf(
            PictureOption("u40_s2_p1_p1_1", "lingkungan sekolah", "", R.drawable.art_city_village, true),
            PictureOption("u40_s2_p1_p1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u40_s2_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u40_s2_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u40_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "校长",
        targetPinyin = "xiàozhǎng",
        targetTranslation = "kepala sekolah",
        correctAnswer = "kepala sekolah",
        audioToSpeak = "校长",
        pictureOptions = listOf(
            PictureOption("u40_s2_p1_p2_1", "kepala sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u40_s2_p1_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u40_s2_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u40_s2_p1_p2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u40_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s2_p1_q3_1", "校园", "xiàoyuán", "lingkungan sekolah"),
            MatchPairItem("u40_s2_p1_q3_2", "校长", "xiàozhǎng", "kepala sekolah"),
            MatchPairItem("u40_s2_p1_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s2_p1_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lingkungan sekolah",
        sentenceWithBlank = "校园 (________)",
        targetHanzi = "校园",
        targetPinyin = "xiàoyuán",
        correctAnswer = "xiaoyuan",
        keyboardKeys = listOf("x", "i", "a", "o", "y", "u", "n", "e", "b", "d", "g", "h"),
        audioToSpeak = "校园"
    ),
    Exercise(
        id = "u40_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepala sekolah",
        sentenceWithBlank = "校长 (________)",
        targetHanzi = "校长",
        targetPinyin = "xiàozhǎng",
        correctAnswer = "xiaozhang",
        keyboardKeys = listOf("x", "i", "a", "o", "z", "h", "n", "g", "e", "u", "b", "d"),
        audioToSpeak = "校长"
    ),
    Exercise(
        id = "u40_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 的 校园 很 安静",
        targetPinyin = "Qīngchén de xiàoyuán hěn ānjìng",
        targetTranslation = "Lingkungan sekolah di pagi hari sangat tenang.",
        options = listOf(
            "Lingkungan sekolah di pagi hari sangat tenang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lingkungan sekolah di pagi hari sangat tenang.",
        audioToSpeak = "清晨的校园很安静。"
    ),
    Exercise(
        id = "u40_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 打开 汉语 课本",
        targetPinyin = "Qǐng dǎkāi Hànyǔ kèběn",
        targetTranslation = "Silakan buka buku pelajaran bahasa Mandarin.",
        options = listOf(
            "Silakan buka buku pelajaran bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan buka buku pelajaran bahasa Mandarin.",
        audioToSpeak = "请打开汉语课本。"
    ),
    Exercise(
        id = "u40_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "清晨 的 校园 很 安静",
        targetPinyin = "Qīngchén de xiàoyuán hěn ānjìng",
        targetTranslation = "Lingkungan sekolah di pagi hari sangat tenang.",
        sentenceWithBlank = "Lingkungan sekolah di pagi hari sangat tenang. (arti 校园 = ________)",
        options = listOf("lingkungan sekolah", "rombongan belajar", "tingkat kelas", "SMP"),
        correctAnswer = "lingkungan sekolah",
        audioToSpeak = "清晨的校园很安静。"
    ),
    Exercise(
        id = "u40_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lingkungan sekolah di pagi hari sangat tenang.",
        targetHanzi = "清晨 的 校园 很 安静",
        targetPinyin = "Qīngchén de xiàoyuán hěn ānjìng",
        wordChips = listOf("清晨:Qīngchén", "的:de", "校园:xiàoyuán", "很:hěn", "安静:ānjìng"),
        correctAnswer = "清晨,的,校园,很,安静",
        illustrationRes = 0,
        audioToSpeak = "清晨的校园很安静。"
    ),
    Exercise(
        id = "u40_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan buka buku pelajaran bahasa Mandarin.",
        targetHanzi = "请 打开 汉语 课本",
        targetPinyin = "Qǐng dǎkāi Hànyǔ kèběn",
        wordChips = listOf("请:Qǐng", "打开:dǎkāi", "汉语:Hànyǔ", "课本:kèběn"),
        correctAnswer = "请,打开,汉语,课本",
        audioToSpeak = "请打开汉语课本。"
    )
)

val bab40Stage2Part2Exercises = listOf(
    Exercise(
        id = "u40_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "校长",
        targetPinyin = "xiàozhǎng",
        targetTranslation = "kepala sekolah",
        correctAnswer = "kepala sekolah",
        audioToSpeak = "校长",
        pictureOptions = listOf(
            PictureOption("u40_s2_p2_p1_1", "kepala sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u40_s2_p2_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u40_s2_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u40_s2_p2_p1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u40_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课本",
        targetPinyin = "kèběn",
        targetTranslation = "buku pelajaran",
        correctAnswer = "buku pelajaran",
        audioToSpeak = "课本",
        pictureOptions = listOf(
            PictureOption("u40_s2_p2_p2_1", "buku pelajaran", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u40_s2_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u40_s2_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u40_s2_p2_p2_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u40_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s2_p2_q3_1", "校长", "xiàozhǎng", "kepala sekolah"),
            MatchPairItem("u40_s2_p2_q3_2", "课本", "kèběn", "buku pelajaran"),
            MatchPairItem("u40_s2_p2_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s2_p2_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepala sekolah",
        sentenceWithBlank = "校长 (________)",
        targetHanzi = "校长",
        targetPinyin = "xiàozhǎng",
        correctAnswer = "xiaozhang",
        keyboardKeys = listOf("x", "i", "a", "o", "z", "h", "n", "g", "e", "u", "b", "d"),
        audioToSpeak = "校长"
    ),
    Exercise(
        id = "u40_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku pelajaran",
        sentenceWithBlank = "课本 (________)",
        targetHanzi = "课本",
        targetPinyin = "kèběn",
        correctAnswer = "keben",
        keyboardKeys = listOf("k", "e", "b", "n", "a", "i", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "课本"
    ),
    Exercise(
        id = "u40_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开学 典礼上 校长鼓励 同学们 勇敢追求 梦想",
        targetPinyin = "Kāixué diǎnlǐshàng xiàozhǎnggǔlì tóngxuémen yǒnggǎnzhuīqiú mèngxiǎng",
        targetTranslation = "Pada upacara pembukaan sekolah, kepala sekolah menyemangati siswa mengejar mimpi.",
        options = listOf(
            "Pada upacara pembukaan sekolah, kepala sekolah menyemangati siswa mengejar mimpi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pada upacara pembukaan sekolah, kepala sekolah menyemangati siswa mengejar mimpi.",
        audioToSpeak = "开学典礼上校长鼓励同学们勇敢追求梦想。"
    ),
    Exercise(
        id = "u40_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天的 校园里 绿树成荫 随处可见 读书的 学生",
        targetPinyin = "Chūntiānde xiàoyuánlǐ lǜshùchéngyīn suíchùkějiàn dúshūde xuésheng",
        targetTranslation = "Di lingkungan sekolah musim semi pepohonan rindang, banyak siswa membaca.",
        options = listOf(
            "Di lingkungan sekolah musim semi pepohonan rindang, banyak siswa membaca.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di lingkungan sekolah musim semi pepohonan rindang, banyak siswa membaca.",
        audioToSpeak = "春天的校园里绿树成荫随处可见读书的学生。"
    ),
    Exercise(
        id = "u40_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "开学 典礼上 校长鼓励 同学们 勇敢追求 梦想",
        targetPinyin = "Kāixué diǎnlǐshàng xiàozhǎnggǔlì tóngxuémen yǒnggǎnzhuīqiú mèngxiǎng",
        targetTranslation = "Pada upacara pembukaan sekolah, kepala sekolah menyemangati siswa mengejar mimpi.",
        sentenceWithBlank = "Pada upacara pembukaan sekolah, kepala sekolah menyemangati siswa mengejar mimpi. (arti 校长 = ________)",
        options = listOf("kepala sekolah", "rombongan belajar", "tingkat kelas", "SMP"),
        correctAnswer = "kepala sekolah",
        audioToSpeak = "开学典礼上校长鼓励同学们勇敢追求梦想。"
    ),
    Exercise(
        id = "u40_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada upacara pembukaan sekolah, kepala sekolah menyemangati siswa mengejar mimpi.",
        targetHanzi = "开学 典礼上 校长鼓励 同学们 勇敢追求 梦想",
        targetPinyin = "Kāixué diǎnlǐshàng xiàozhǎnggǔlì tóngxuémen yǒnggǎnzhuīqiú mèngxiǎng",
        wordChips = listOf("开学:Kāixué", "典礼上:diǎnlǐshàng", "校长鼓励:xiàozhǎnggǔlì", "同学们:tóngxuémen", "勇敢追求:yǒnggǎnzhuīqiú", "梦想:mèngxiǎng"),
        correctAnswer = "开学,典礼上,校长鼓励,同学们,勇敢追求,梦想",
        illustrationRes = 0,
        audioToSpeak = "开学典礼上校长鼓励同学们勇敢追求梦想。"
    ),
    Exercise(
        id = "u40_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di lingkungan sekolah musim semi pepohonan rindang, banyak siswa membaca.",
        targetHanzi = "春天的 校园里 绿树成荫 随处可见 读书的 学生",
        targetPinyin = "Chūntiānde xiàoyuánlǐ lǜshùchéngyīn suíchùkějiàn dúshūde xuésheng",
        wordChips = listOf("春天的:Chūntiānde", "校园里:xiàoyuánlǐ", "绿树成荫:lǜshùchéngyīn", "随处可见:suíchùkějiàn", "读书的:dúshūde", "学生:xuésheng"),
        correctAnswer = "春天的,校园里,绿树成荫,随处可见,读书的,学生",
        audioToSpeak = "春天的校园里绿树成荫随处可见读书的学生。"
    )
)
