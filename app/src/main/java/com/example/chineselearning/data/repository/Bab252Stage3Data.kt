package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 252 - Stage 3: Akuntan, Tahunan & Rentang
 * Kosakata: 会计 (kuàijì), 年度 (niándù), 幅度 (fúdù)
 */

val bab252Stage3Part1Exercises = listOf(
    Exercise(
        id = "u252_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "表姐大学毕业后考取了会计证书",
        targetPinyin = "Biǎojiě dàxué bìyè hòu kǎoqǔ le kuàijì zhèngshū",
        targetTranslation = "Sepupu perempuan setelah lulus kuliah mendapat sertifikat akuntan.",
        dialogueSpeakerText = "公司下周召开年度工作总结大会",
        dialogueSpeakerPinyin = "Gōngsī xiàzhōu zhàokāi niándù gōngzuò zǒngjié dàhuì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("毕业:bìyè", "证书:zhèngshū", "考取:kǎoqǔ", "了:le", "表姐:Biǎojiě", "大学:dàxué", "会计:kuàijì", "后:hòu"),
        correctAnswer = "表姐,大学,毕业,后,考取,了,会计,证书",
        audioToSpeak = "表姐大学毕业后考取了会计证书。"
    ),
    Exercise(
        id = "u252_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司下周召开年度工作总结大会",
        targetPinyin = "Gōngsī xiàzhōu zhàokāi niándù gōngzuò zǒngjié dàhuì",
        targetTranslation = "Perusahaan minggu depan mengadakan rapat evaluasi kerja tahunan.",
        dialogueSpeakerText = "表姐大学毕业后考取了会计证书",
        dialogueSpeakerPinyin = "Biǎojiě dàxué bìyè hòu kǎoqǔ le kuàijì zhèngshū",
        dialogueBlankIsFirst = false,
        wordChips = listOf("年度:niándù", "下周:xiàzhōu", "总结:zǒngjié", "大会:dàhuì", "公司:Gōngsī", "工作:gōngzuò", "召开:zhàokāi"),
        correctAnswer = "公司,下周,召开,年度,工作,总结,大会",
        audioToSpeak = "公司下周召开年度工作总结大会。"
    ),
    Exercise(
        id = "u252_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "表姐大学毕业后考取了会计证书",
        targetPinyin = "Biǎojiě dàxué bìyè hòu kǎoqǔ le kuàijì zhèngshū",
        targetTranslation = "Sepupu perempuan setelah lulus kuliah mendapat sertifikat akuntan.",
        sentenceWithBlank = "____ 大学 毕业 后 考取 了 会计 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("表姐:Biǎojiě", "证书:zhèngshū", "毕业:bìyè", "考取:kǎoqǔ"),
        correctAnswer = "表姐,证书",
        audioToSpeak = "表姐大学毕业后考取了会计证书。"
    ),
    Exercise(
        id = "u252_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司下周召开年度工作总结大会",
        targetPinyin = "Gōngsī xiàzhōu zhàokāi niándù gōngzuò zǒngjié dàhuì",
        targetTranslation = "Perusahaan minggu depan mengadakan rapat evaluasi kerja tahunan.",
        sentenceWithBlank = "____ 下周 召开 年度 工作 总结 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "大会:dàhuì", "年度:niándù", "下周:xiàzhōu"),
        correctAnswer = "公司,大会",
        audioToSpeak = "公司下周召开年度工作总结大会。"
    ),
    Exercise(
        id = "u252_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会计",
        targetPinyin = "kuàijì",
        targetTranslation = "akuntan",
        correctAnswer = "akuntan",
        audioToSpeak = "会计",
        pictureOptions = listOf(
            PictureOption("u252_s3_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u252_s3_p1_p1_1", "akuntan", "", R.drawable.art_two_friends, true),
            PictureOption("u252_s3_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u252_s3_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u252_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年度",
        targetPinyin = "niándù",
        targetTranslation = "tahunan / periode tahun",
        correctAnswer = "tahunan / periode tahun",
        audioToSpeak = "年度",
        pictureOptions = listOf(
            PictureOption("u252_s3_p1_p2_1", "tahunan / periode tahun", "", R.drawable.art_time_clock, true),
            PictureOption("u252_s3_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u252_s3_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u252_s3_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u252_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s3_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u252_s3_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u252_s3_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u252_s3_p1_q3_pc1_opt4", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u252_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s3_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u252_s3_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u252_s3_p1_q3_pc2_opt4", "mengawasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u252_s3_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u252_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s3_p1_q3_1", "会计", "kuàijì", "akuntan"),
            MatchPairItem("u252_s3_p1_q3_2", "年度", "niándù", "tahunan / periode tahun"),
            MatchPairItem("u252_s3_p1_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s3_p1_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akuntan",
        sentenceWithBlank = "会计 (________)",
        targetHanzi = "会计",
        targetPinyin = "kuàijì",
        correctAnswer = "kuaiji",
        keyboardKeys = listOf("k", "u", "a", "i", "j", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "会计"
    ),
    Exercise(
        id = "u252_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahunan / periode tahun",
        sentenceWithBlank = "年度 (________)",
        targetHanzi = "年度",
        targetPinyin = "niándù",
        correctAnswer = "niandu",
        keyboardKeys = listOf("n", "i", "a", "d", "u", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "年度"
    ),
    Exercise(
        id = "u252_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "表姐 大学 毕业 后 考取 了 会计 证书",
        targetPinyin = "Biǎojiě dàxué bìyè hòu kǎoqǔ le kuàijì zhèngshū",
        targetTranslation = "Sepupu perempuan setelah lulus kuliah mendapat sertifikat akuntan.",
        options = listOf(
            "Sepupu perempuan setelah lulus kuliah mendapat sertifikat akuntan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepupu perempuan setelah lulus kuliah mendapat sertifikat akuntan.",
        audioToSpeak = "表姐大学毕业后考取了会计证书。"
    ),
    Exercise(
        id = "u252_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 下周 召开 年度 工作 总结 大会",
        targetPinyin = "Gōngsī xiàzhōu zhàokāi niándù gōngzuò zǒngjié dàhuì",
        targetTranslation = "Perusahaan minggu depan mengadakan rapat evaluasi kerja tahunan.",
        options = listOf(
            "Perusahaan minggu depan mengadakan rapat evaluasi kerja tahunan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perusahaan minggu depan mengadakan rapat evaluasi kerja tahunan.",
        audioToSpeak = "公司下周召开年度工作总结大会。"
    ),
    Exercise(
        id = "u252_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "表姐 大学 毕业 后 考取 了 会计 证书",
        targetPinyin = "Biǎojiě dàxué bìyè hòu kǎoqǔ le kuàijì zhèngshū",
        targetTranslation = "Sepupu perempuan setelah lulus kuliah mendapat sertifikat akuntan.",
        sentenceWithBlank = "Sepupu perempuan setelah lulus kuliah mendapat sertifikat ________.",
        options = listOf("memantau", "transparan", "mengawasi", "akuntan"),
        correctAnswer = "akuntan",
        audioToSpeak = "表姐大学毕业后考取了会计证书。"
    ),
    Exercise(
        id = "u252_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepupu perempuan setelah lulus kuliah mendapat sertifikat akuntan.",
        targetHanzi = "表姐 大学 毕业 后 考取 了 会计 证书",
        targetPinyin = "Biǎojiě dàxué bìyè hòu kǎoqǔ le kuàijì zhèngshū",
        wordChips = listOf("毕业:bìyè", "证书:zhèngshū", "考取:kǎoqǔ", "了:le", "表姐:Biǎojiě", "大学:dàxué", "会计:kuàijì", "后:hòu"),
        correctAnswer = "表姐,大学,毕业,后,考取,了,会计,证书",
        illustrationRes = 0,
        audioToSpeak = "表姐大学毕业后考取了会计证书。"
    ),
    Exercise(
        id = "u252_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Perusahaan minggu depan mengadakan rapat evaluasi kerja tahunan.",
        targetHanzi = "公司 下周 召开 年度 工作 总结 大会",
        targetPinyin = "Gōngsī xiàzhōu zhàokāi niándù gōngzuò zǒngjié dàhuì",
        wordChips = listOf("年度:niándù", "下周:xiàzhōu", "总结:zǒngjié", "大会:dàhuì", "公司:Gōngsī", "工作:gōngzuò", "召开:zhàokāi"),
        correctAnswer = "公司,下周,召开,年度,工作,总结,大会",
        audioToSpeak = "公司下周召开年度工作总结大会。"
    )
)

val bab252Stage3Part2Exercises = listOf(
    Exercise(
        id = "u252_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年度",
        targetPinyin = "niándù",
        targetTranslation = "tahunan / periode tahun",
        correctAnswer = "tahunan / periode tahun",
        audioToSpeak = "年度",
        pictureOptions = listOf(
            PictureOption("u252_s3_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u252_s3_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u252_s3_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u252_s3_p2_p1_1", "tahunan / periode tahun", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u252_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幅度",
        targetPinyin = "fúdù",
        targetTranslation = "jangkauan / besaran",
        correctAnswer = "jangkauan / besaran",
        audioToSpeak = "幅度",
        pictureOptions = listOf(
            PictureOption("u252_s3_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u252_s3_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u252_s3_p2_p2_1", "jangkauan / besaran", "", R.drawable.art_edu_study, true),
            PictureOption("u252_s3_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u252_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s3_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u252_s3_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u252_s3_p2_q3_pc1_opt3", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u252_s3_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u252_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s3_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u252_s3_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u252_s3_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u252_s3_p2_q3_pc2_opt4", "mengawasi", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u252_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s3_p2_q3_1", "年度", "niándù", "tahunan / periode tahun"),
            MatchPairItem("u252_s3_p2_q3_2", "幅度", "fúdù", "jangkauan / besaran"),
            MatchPairItem("u252_s3_p2_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s3_p2_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahunan / periode tahun",
        sentenceWithBlank = "年度 (________)",
        targetHanzi = "年度",
        targetPinyin = "niándù",
        correctAnswer = "niandu",
        keyboardKeys = listOf("n", "i", "a", "d", "u", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "年度"
    ),
    Exercise(
        id = "u252_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jangkauan / besaran",
        sentenceWithBlank = "幅度 (________)",
        targetHanzi = "幅度",
        targetPinyin = "fúdù",
        correctAnswer = "fudu",
        keyboardKeys = listOf("f", "u", "d", "a", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "幅度"
    ),
    Exercise(
        id = "u252_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 降温 幅度 很大 出门 多穿 衣服",
        targetPinyin = "Jīntiān jiàngwēn fúdù hěndà chūmén duōchuān yīfu",
        targetTranslation = "Penurunan suhu hari ini besar sekali, pakai baju lebih tebal.",
        options = listOf(
            "Penurunan suhu hari ini besar sekali, pakai baju lebih tebal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penurunan suhu hari ini besar sekali, pakai baju lebih tebal.",
        audioToSpeak = "今天降温幅度很大出门多穿衣服。"
    ),
    Exercise(
        id = "u252_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 书店 公布了 年度 最 受欢迎 书单",
        targetPinyin = "Zhèjiā shūdiàn gōngbùle niándù zuì shòuhuānyíng shūdān",
        targetTranslation = "Toko buku ini mengumumkan daftar buku terpopuler tahunan.",
        options = listOf(
            "Toko buku ini mengumumkan daftar buku terpopuler tahunan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toko buku ini mengumumkan daftar buku terpopuler tahunan.",
        audioToSpeak = "这家书店公布了年度最受欢迎书单。"
    ),
    Exercise(
        id = "u252_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 降温 幅度 很大 出门 多穿 衣服",
        targetPinyin = "Jīntiān jiàngwēn fúdù hěndà chūmén duōchuān yīfu",
        targetTranslation = "Penurunan suhu hari ini besar sekali, pakai baju lebih tebal.",
        sentenceWithBlank = "Arti dari 「年度」 adalah ________.",
        options = listOf("memantau", "tahunan", "transparan", "mengawasi"),
        correctAnswer = "tahunan",
        audioToSpeak = "今天降温幅度很大出门多穿衣服。"
    ),
    Exercise(
        id = "u252_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penurunan suhu hari ini besar sekali, pakai baju lebih tebal.",
        targetHanzi = "今天 降温 幅度 很大 出门 多穿 衣服",
        targetPinyin = "Jīntiān jiàngwēn fúdù hěndà chūmén duōchuān yīfu",
        wordChips = listOf("出门:chūmén", "多穿:duōchuān", "衣服:yīfu", "降温:jiàngwēn", "今天:Jīntiān", "很大:hěndà", "幅度:fúdù"),
        correctAnswer = "今天,降温,幅度,很大,出门,多穿,衣服",
        illustrationRes = 0,
        audioToSpeak = "今天降温幅度很大出门多穿衣服。"
    ),
    Exercise(
        id = "u252_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Toko buku ini mengumumkan daftar buku terpopuler tahunan.",
        targetHanzi = "这家 书店 公布了 年度 最 受欢迎 书单",
        targetPinyin = "Zhèjiā shūdiàn gōngbùle niándù zuì shòuhuānyíng shūdān",
        wordChips = listOf("最:zuì", "这家:Zhèjiā", "公布了:gōngbùle", "书店:shūdiàn", "受欢迎:shòuhuānyíng", "年度:niándù", "书单:shūdān"),
        correctAnswer = "这家,书店,公布了,年度,最,受欢迎,书单",
        audioToSpeak = "这家书店公布了年度最受欢迎书单。"
    )
)
