package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 40 - Stage 2: Lingkungan Sekolah, Kepala Sekolah & Buku Pelajaran
 * Kosakata: 校园 (xiàoyuán), 校长 (xiàozhǎng), 课本 (kèběn)
 */

val bab40Stage2Part1Exercises = listOf(
    Exercise(
        id = "u40_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "清晨的校园很安静",
        targetPinyin = "Qīngchén de xiàoyuán hěn ānjìng",
        targetTranslation = "Lingkungan sekolah di pagi hari sangat tenang.",
        dialogueSpeakerText = "请打开汉语课本",
        dialogueSpeakerPinyin = "Qǐng dǎkāi Hànyǔ kèběn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "清晨:Qīngchén", "校园:xiàoyuán", "很:hěn", "安静:ānjìng"),
        correctAnswer = "清晨,的,校园,很,安静",
        audioToSpeak = "清晨的校园很安静。"
    ),
    Exercise(
        id = "u40_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请打开汉语课本",
        targetPinyin = "Qǐng dǎkāi Hànyǔ kèběn",
        targetTranslation = "Silakan buka buku pelajaran bahasa Mandarin.",
        dialogueSpeakerText = "清晨的校园很安静",
        dialogueSpeakerPinyin = "Qīngchén de xiàoyuán hěn ānjìng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "打开:dǎkāi", "课本:kèběn", "汉语:Hànyǔ"),
        correctAnswer = "请,打开,汉语,课本",
        audioToSpeak = "请打开汉语课本。"
    ),
    Exercise(
        id = "u40_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "清晨的校园很安静",
        targetPinyin = "Qīngchén de xiàoyuán hěn ānjìng",
        targetTranslation = "Lingkungan sekolah di pagi hari sangat tenang.",
        sentenceWithBlank = "____ 的 校园 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("清晨:Qīngchén", "安静:ānjìng", "的:de", "校园:xiàoyuán"),
        correctAnswer = "清晨,安静",
        audioToSpeak = "清晨的校园很安静。"
    ),
    Exercise(
        id = "u40_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请打开汉语课本",
        targetPinyin = "Qǐng dǎkāi Hànyǔ kèběn",
        targetTranslation = "Silakan buka buku pelajaran bahasa Mandarin.",
        sentenceWithBlank = "____ 打开 汉语 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "课本:kèběn", "打开:dǎkāi", "汉语:Hànyǔ"),
        correctAnswer = "请,课本",
        audioToSpeak = "请打开汉语课本。"
    ),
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
            PictureOption("u40_s2_p1_p1_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u40_s2_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u40_s2_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u40_s2_p1_p1_1", "lingkungan sekolah", "", R.drawable.art_city_village, true)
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
            PictureOption("u40_s2_p1_p2_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u40_s2_p1_p2_1", "kepala sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u40_s2_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u40_s2_p1_p2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u40_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s2_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u40_s2_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u40_s2_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u40_s2_p1_q3_pc1_opt4", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u40_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s2_p1_q3_pc2_opt3", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s2_p1_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u40_s2_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u40_s2_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false)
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
        sentenceWithBlank = "________ di pagi hari sangat tenang.",
        options = listOf("tingkat kelas", "SMP", "rombongan belajar", "lingkungan sekolah"),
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
        wordChips = listOf("的:de", "清晨:Qīngchén", "校园:xiàoyuán", "很:hěn", "安静:ānjìng"),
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
        wordChips = listOf("请:Qǐng", "打开:dǎkāi", "课本:kèběn", "汉语:Hànyǔ"),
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
            PictureOption("u40_s2_p2_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u40_s2_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u40_s2_p2_p1_1", "kepala sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u40_s2_p2_p1_2", "meja", "", R.drawable.art_fam_table, false)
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
            PictureOption("u40_s2_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u40_s2_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u40_s2_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u40_s2_p2_p2_1", "buku pelajaran", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u40_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s2_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u40_s2_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u40_s2_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u40_s2_p2_q3_pc1_opt4", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u40_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s2_p2_q3_pc2_opt3", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s2_p2_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u40_s2_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u40_s2_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false)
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
        sentenceWithBlank = "Pada upacara pembukaan sekolah, ________ menyemangati siswa mengejar mimpi.",
        options = listOf("rombongan belajar", "kepala sekolah", "tingkat kelas", "SMP"),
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
        wordChips = listOf("典礼上:diǎnlǐshàng", "校长鼓励:xiàozhǎnggǔlì", "同学们:tóngxuémen", "开学:Kāixué", "梦想:mèngxiǎng", "勇敢追求:yǒnggǎnzhuīqiú"),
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
        wordChips = listOf("校园里:xiàoyuánlǐ", "读书的:dúshūde", "绿树成荫:lǜshùchéngyīn", "学生:xuésheng", "春天的:Chūntiānde", "随处可见:suíchùkějiàn"),
        correctAnswer = "春天的,校园里,绿树成荫,随处可见,读书的,学生",
        audioToSpeak = "春天的校园里绿树成荫随处可见读书的学生。"
    )
)
