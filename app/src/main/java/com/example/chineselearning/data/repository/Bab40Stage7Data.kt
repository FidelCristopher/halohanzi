package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 40 - Stage 7: Nilai Prestasi & Pulang Sekolah
 * Kosakata: 成绩 (chéngjì), 放学 (fàngxué)
 */

val bab40Stage7Part1Exercises = listOf(
    Exercise(
        id = "u40_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次考试成绩进步了",
        targetPinyin = "Zhècì kǎoshì chéngjì jìnbù le",
        targetTranslation = "Nilai ujian kali ini mengalami kemajuan.",
        dialogueSpeakerText = "下午四点半准时放学",
        dialogueSpeakerPinyin = "Xiàwǔ sìdiǎnbàn zhǔnshí fàngxué",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这次:Zhècì", "进步:jìnbù", "了:le", "考试:kǎoshì", "成绩:chéngjì"),
        correctAnswer = "这次,考试,成绩,进步,了",
        audioToSpeak = "这次考试成绩进步了。"
    ),
    Exercise(
        id = "u40_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下午四点半准时放学",
        targetPinyin = "Xiàwǔ sìdiǎnbàn zhǔnshí fàngxué",
        targetTranslation = "Sore pukul setengah lima tepat pulang sekolah.",
        dialogueSpeakerText = "这次考试成绩进步了",
        dialogueSpeakerPinyin = "Zhècì kǎoshì chéngjì jìnbù le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("下午:Xiàwǔ", "放学:fàngxué", "准时:zhǔnshí", "四点半:sìdiǎnbàn"),
        correctAnswer = "下午,四点半,准时,放学",
        audioToSpeak = "下午四点半准时放学。"
    ),
    Exercise(
        id = "u40_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次考试成绩进步了",
        targetPinyin = "Zhècì kǎoshì chéngjì jìnbù le",
        targetTranslation = "Nilai ujian kali ini mengalami kemajuan.",
        sentenceWithBlank = "____ 考试 成绩 进步 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "了:le", "进步:jìnbù", "考试:kǎoshì"),
        correctAnswer = "这次,了",
        audioToSpeak = "这次考试成绩进步了。"
    ),
    Exercise(
        id = "u40_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下午四点半准时放学",
        targetPinyin = "Xiàwǔ sìdiǎnbàn zhǔnshí fàngxué",
        targetTranslation = "Sore pukul setengah lima tepat pulang sekolah.",
        sentenceWithBlank = "____ 四点半 准时 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下午:Xiàwǔ", "放学:fàngxué", "准时:zhǔnshí", "四点半:sìdiǎnbàn"),
        correctAnswer = "下午,放学",
        audioToSpeak = "下午四点半准时放学。"
    ),
    Exercise(
        id = "u40_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成绩",
        targetPinyin = "chéngjì",
        targetTranslation = "nilai prestasi",
        correctAnswer = "nilai prestasi",
        audioToSpeak = "成绩",
        pictureOptions = listOf(
            PictureOption("u40_s7_p1_p1_1", "nilai prestasi", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u40_s7_p1_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s7_p1_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u40_s7_p1_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u40_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放学",
        targetPinyin = "fàngxué",
        targetTranslation = "pulang sekolah",
        correctAnswer = "pulang sekolah",
        audioToSpeak = "放学",
        pictureOptions = listOf(
            PictureOption("u40_s7_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u40_s7_p1_p2_1", "pulang sekolah", "", R.drawable.art_fam_home, true),
            PictureOption("u40_s7_p1_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u40_s7_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u40_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s7_p1_q3_pc1_opt4", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s7_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u40_s7_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s7_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u40_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s7_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u40_s7_p1_q3_pc2_opt3", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s7_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u40_s7_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u40_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s7_p1_q3_1", "成绩", "chéngjì", "nilai prestasi"),
            MatchPairItem("u40_s7_p1_q3_2", "放学", "fàngxué", "pulang sekolah"),
            MatchPairItem("u40_s7_p1_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s7_p1_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nilai prestasi",
        sentenceWithBlank = "成绩 (________)",
        targetHanzi = "成绩",
        targetPinyin = "chéngjì",
        correctAnswer = "chengji",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "j", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "成绩"
    ),
    Exercise(
        id = "u40_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulang sekolah",
        sentenceWithBlank = "放学 (________)",
        targetHanzi = "放学",
        targetPinyin = "fàngxué",
        correctAnswer = "fangxue",
        keyboardKeys = listOf("f", "a", "n", "g", "x", "u", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "放学"
    ),
    Exercise(
        id = "u40_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 考试 成绩 进步 了",
        targetPinyin = "Zhècì kǎoshì chéngjì jìnbù le",
        targetTranslation = "Nilai ujian kali ini mengalami kemajuan.",
        options = listOf(
            "Nilai ujian kali ini mengalami kemajuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Nilai ujian kali ini mengalami kemajuan.",
        audioToSpeak = "这次考试成绩进步了。"
    ),
    Exercise(
        id = "u40_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 四点半 准时 放学",
        targetPinyin = "Xiàwǔ sìdiǎnbàn zhǔnshí fàngxué",
        targetTranslation = "Sore pukul setengah lima tepat pulang sekolah.",
        options = listOf(
            "Sore pukul setengah lima tepat pulang sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sore pukul setengah lima tepat pulang sekolah.",
        audioToSpeak = "下午四点半准时放学。"
    ),
    Exercise(
        id = "u40_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这次 考试 成绩 进步 了",
        targetPinyin = "Zhècì kǎoshì chéngjì jìnbù le",
        targetTranslation = "Nilai ujian kali ini mengalami kemajuan.",
        sentenceWithBlank = "Arti dari 「成绩」 adalah ________.",
        options = listOf("SMP", "rombongan belajar", "tingkat kelas", "nilai prestasi"),
        correctAnswer = "nilai prestasi",
        audioToSpeak = "这次考试成绩进步了。"
    ),
    Exercise(
        id = "u40_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nilai ujian kali ini mengalami kemajuan.",
        targetHanzi = "这次 考试 成绩 进步 了",
        targetPinyin = "Zhècì kǎoshì chéngjì jìnbù le",
        wordChips = listOf("这次:Zhècì", "进步:jìnbù", "了:le", "考试:kǎoshì", "成绩:chéngjì"),
        correctAnswer = "这次,考试,成绩,进步,了",
        illustrationRes = 0,
        audioToSpeak = "这次考试成绩进步了。"
    ),
    Exercise(
        id = "u40_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sore pukul setengah lima tepat pulang sekolah.",
        targetHanzi = "下午 四点半 准时 放学",
        targetPinyin = "Xiàwǔ sìdiǎnbàn zhǔnshí fàngxué",
        wordChips = listOf("下午:Xiàwǔ", "放学:fàngxué", "准时:zhǔnshí", "四点半:sìdiǎnbàn"),
        correctAnswer = "下午,四点半,准时,放学",
        audioToSpeak = "下午四点半准时放学。"
    )
)

val bab40Stage7Part2Exercises = listOf(
    Exercise(
        id = "u40_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成绩",
        targetPinyin = "chéngjì",
        targetTranslation = "nilai prestasi",
        correctAnswer = "nilai prestasi",
        audioToSpeak = "成绩",
        pictureOptions = listOf(
            PictureOption("u40_s7_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u40_s7_p2_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u40_s7_p2_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u40_s7_p2_p1_1", "nilai prestasi", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u40_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放学",
        targetPinyin = "fàngxué",
        targetTranslation = "pulang sekolah",
        correctAnswer = "pulang sekolah",
        audioToSpeak = "放学",
        pictureOptions = listOf(
            PictureOption("u40_s7_p2_p2_1", "pulang sekolah", "", R.drawable.art_fam_home, true),
            PictureOption("u40_s7_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u40_s7_p2_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u40_s7_p2_p2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u40_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s7_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u40_s7_p2_q3_pc1_opt4", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s7_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u40_s7_p2_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u40_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s7_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u40_s7_p2_q3_pc2_opt1", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s7_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u40_s7_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u40_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s7_p2_q3_1", "成绩", "chéngjì", "nilai prestasi"),
            MatchPairItem("u40_s7_p2_q3_2", "放学", "fàngxué", "pulang sekolah"),
            MatchPairItem("u40_s7_p2_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s7_p2_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nilai prestasi",
        sentenceWithBlank = "成绩 (________)",
        targetHanzi = "成绩",
        targetPinyin = "chéngjì",
        correctAnswer = "chengji",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "j", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "成绩"
    ),
    Exercise(
        id = "u40_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulang sekolah",
        sentenceWithBlank = "放学 (________)",
        targetHanzi = "放学",
        targetPinyin = "fàngxué",
        correctAnswer = "fangxue",
        keyboardKeys = listOf("f", "a", "n", "g", "x", "u", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "放学"
    ),
    Exercise(
        id = "u40_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要平时 踏实努力 期末成绩 一定不会 让你 失望",
        targetPinyin = "Zhǐyàopíngshí tāshínǔlì qīmòchéngjì yídìngbúhuì ràngnǐ shīwàng",
        targetTranslation = "Asalkan sehari-hari tekun berusaha, nilai akhir semester pasti tidak mengecewakan.",
        options = listOf(
            "Asalkan sehari-hari tekun berusaha, nilai akhir semester pasti tidak mengecewakan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Asalkan sehari-hari tekun berusaha, nilai akhir semester pasti tidak mengecewakan.",
        audioToSpeak = "只要平时踏实努力期末成绩一定不会让你失望。"
    ),
    Exercise(
        id = "u40_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "放学后 很多同学 留在操场 上踢 足球打 篮球",
        targetPinyin = "Fàngxuéhòu hěnduōtóngxué liúzàicāochǎng shàngtī zúqiúdǎ lánqiú",
        targetTranslation = "Setelah pulang sekolah banyak siswa tetap di lapangan main bola dan basket.",
        options = listOf(
            "Setelah pulang sekolah banyak siswa tetap di lapangan main bola dan basket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah pulang sekolah banyak siswa tetap di lapangan main bola dan basket.",
        audioToSpeak = "放学后很多同学留在操场上踢足球打篮球。"
    ),
    Exercise(
        id = "u40_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "只要平时 踏实努力 期末成绩 一定不会 让你 失望",
        targetPinyin = "Zhǐyàopíngshí tāshínǔlì qīmòchéngjì yídìngbúhuì ràngnǐ shīwàng",
        targetTranslation = "Asalkan sehari-hari tekun berusaha, nilai akhir semester pasti tidak mengecewakan.",
        sentenceWithBlank = "Arti dari 「成绩」 adalah ________.",
        options = listOf("nilai prestasi", "tingkat kelas", "rombongan belajar", "SMP"),
        correctAnswer = "nilai prestasi",
        audioToSpeak = "只要平时踏实努力期末成绩一定不会让你失望。"
    ),
    Exercise(
        id = "u40_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asalkan sehari-hari tekun berusaha, nilai akhir semester pasti tidak mengecewakan.",
        targetHanzi = "只要平时 踏实努力 期末成绩 一定不会 让你 失望",
        targetPinyin = "Zhǐyàopíngshí tāshínǔlì qīmòchéngjì yídìngbúhuì ràngnǐ shīwàng",
        wordChips = listOf("失望:shīwàng", "只要平时:Zhǐyàopíngshí", "踏实努力:tāshínǔlì", "让你:ràngnǐ", "一定不会:yídìngbúhuì", "期末成绩:qīmòchéngjì"),
        correctAnswer = "只要平时,踏实努力,期末成绩,一定不会,让你,失望",
        illustrationRes = 0,
        audioToSpeak = "只要平时踏实努力期末成绩一定不会让你失望。"
    ),
    Exercise(
        id = "u40_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah pulang sekolah banyak siswa tetap di lapangan main bola dan basket.",
        targetHanzi = "放学后 很多同学 留在操场 上踢 足球打 篮球",
        targetPinyin = "Fàngxuéhòu hěnduōtóngxué liúzàicāochǎng shàngtī zúqiúdǎ lánqiú",
        wordChips = listOf("篮球:lánqiú", "很多同学:hěnduōtóngxué", "留在操场:liúzàicāochǎng", "足球打:zúqiúdǎ", "上踢:shàngtī", "放学后:Fàngxuéhòu"),
        correctAnswer = "放学后,很多同学,留在操场,上踢,足球打,篮球",
        audioToSpeak = "放学后很多同学留在操场上踢足球打篮球。"
    )
)
