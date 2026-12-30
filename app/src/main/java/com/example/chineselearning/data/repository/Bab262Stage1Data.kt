package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 262 - Stage 1: Bahasa Ibu, Tertulis & Pengantar Singkat
 * Kosakata: 母语 (mǔyǔ), 书面 (shūmiàn), 简介 (jiǎnjiè)
 */

val bab262Stage1Part1Exercises = listOf(
    Exercise(
        id = "u262_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "除了母语之外她还能流利讲两种外语",
        targetPinyin = "Chúle mǔyǔ zhīwài tāháinéng liúlì jiǎng liǎngzhǒng wàiyǔ",
        targetTranslation = "Selain bahasa ibu, dia juga fasih berbicara dua bahasa asing.",
        dialogueSpeakerText = "正式场合的书面表达要尽量严谨规范",
        dialogueSpeakerPinyin = "Zhèngshì chǎnghéde shūmiàn biǎodá yào jǐnliàng yánjǐn guīfàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("两种:liǎngzhǒng", "母语:mǔyǔ", "外语:wàiyǔ", "流利:liúlì", "讲:jiǎng", "她还能:tāháinéng", "之外:zhīwài", "除了:Chúle"),
        correctAnswer = "除了,母语,之外,她还能,流利,讲,两种,外语",
        audioToSpeak = "除了母语之外她还能流利讲两种外语。"
    ),
    Exercise(
        id = "u262_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "正式场合的书面表达要尽量严谨规范",
        targetPinyin = "Zhèngshì chǎnghéde shūmiàn biǎodá yào jǐnliàng yánjǐn guīfàn",
        targetTranslation = "Ungkapan tertulis pada acara formal harus rapi dan baku.",
        dialogueSpeakerText = "除了母语之外她还能流利讲两种外语",
        dialogueSpeakerPinyin = "Chúle mǔyǔ zhīwài tāháinéng liúlì jiǎng liǎngzhǒng wàiyǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("严谨:yánjǐn", "场合的:chǎnghéde", "尽量:jǐnliàng", "规范:guīfàn", "书面:shūmiàn", "正式:Zhèngshì", "要:yào", "表达:biǎodá"),
        correctAnswer = "正式,场合的,书面,表达,要,尽量,严谨,规范",
        audioToSpeak = "正式场合的书面表达要尽量严谨规范。"
    ),
    Exercise(
        id = "u262_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "除了母语之外她还能流利讲两种外语",
        targetPinyin = "Chúle mǔyǔ zhīwài tāháinéng liúlì jiǎng liǎngzhǒng wàiyǔ",
        targetTranslation = "Selain bahasa ibu, dia juga fasih berbicara dua bahasa asing.",
        sentenceWithBlank = "____ 母语 之外 她还能 流利 讲 两种 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("除了:Chúle", "外语:wàiyǔ", "两种:liǎngzhǒng", "母语:mǔyǔ"),
        correctAnswer = "除了,外语",
        audioToSpeak = "除了母语之外她还能流利讲两种外语。"
    ),
    Exercise(
        id = "u262_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "正式场合的书面表达要尽量严谨规范",
        targetPinyin = "Zhèngshì chǎnghéde shūmiàn biǎodá yào jǐnliàng yánjǐn guīfàn",
        targetTranslation = "Ungkapan tertulis pada acara formal harus rapi dan baku.",
        sentenceWithBlank = "____ 场合的 书面 表达 要 尽量 严谨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("正式:Zhèngshì", "规范:guīfàn", "严谨:yánjǐn", "场合的:chǎnghéde"),
        correctAnswer = "正式,规范",
        audioToSpeak = "正式场合的书面表达要尽量严谨规范。"
    ),
    Exercise(
        id = "u262_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s1_p1_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u262_s1_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u262_s1_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u262_s1_p1_p1_1", "bahasa ibu", "", R.drawable.art_fam_grandmother, true)
        )
    ),
    Exercise(
        id = "u262_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s1_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u262_s1_p1_p2_1", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u262_s1_p1_p2_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u262_s1_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u262_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简介",
        targetPinyin = "jiǎnjiè",
        targetTranslation = "profil singkat / sinopsis",
        correctAnswer = "profil singkat / sinopsis",
        audioToSpeak = "简介",
        pictureOptions = listOf(
            PictureOption("u262_s1_p1_q3_pc1_opt3", "profil singkat / sinopsis", "", R.drawable.art_tour_travel, true),
            PictureOption("u262_s1_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u262_s1_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u262_s1_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u262_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当面",
        targetPinyin = "dāngmiàn",
        targetTranslation = "secara langsung / tatap muka",
        correctAnswer = "secara langsung / tatap muka",
        audioToSpeak = "当面",
        pictureOptions = listOf(
            PictureOption("u262_s1_p1_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u262_s1_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u262_s1_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u262_s1_p1_q3_pc2_opt3", "secara langsung / tatap muka", "", R.drawable.art_body_face, true)
        )
    ),
    Exercise(
        id = "u262_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s1_p1_q3_1", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s1_p1_q3_2", "书面", "shūmiàn", "tertulis / ragam tulisan"),
            MatchPairItem("u262_s1_p1_q3_3", "简介", "jiǎnjiè", "profil singkat / sinopsis"),
            MatchPairItem("u262_s1_p1_q3_4", "当面", "dāngmiàn", "secara langsung / tatap muka")
        )
    ),
    Exercise(
        id = "u262_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa ibu",
        sentenceWithBlank = "母语 (________)",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        correctAnswer = "muyu",
        keyboardKeys = listOf("m", "u", "y", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "母语"
    ),
    Exercise(
        id = "u262_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tertulis / ragam tulisan",
        sentenceWithBlank = "书面 (________)",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        correctAnswer = "shumian",
        keyboardKeys = listOf("s", "h", "u", "m", "i", "a", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "书面"
    ),
    Exercise(
        id = "u262_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "除了 母语 之外 她还能 流利 讲 两种 外语",
        targetPinyin = "Chúle mǔyǔ zhīwài tāháinéng liúlì jiǎng liǎngzhǒng wàiyǔ",
        targetTranslation = "Selain bahasa ibu, dia juga fasih berbicara dua bahasa asing.",
        options = listOf(
            "Selain bahasa ibu, dia juga fasih berbicara dua bahasa asing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selain bahasa ibu, dia juga fasih berbicara dua bahasa asing.",
        audioToSpeak = "除了母语之外她还能流利讲两种外语。"
    ),
    Exercise(
        id = "u262_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "正式 场合的 书面 表达 要 尽量 严谨 规范",
        targetPinyin = "Zhèngshì chǎnghéde shūmiàn biǎodá yào jǐnliàng yánjǐn guīfàn",
        targetTranslation = "Ungkapan tertulis pada acara formal harus rapi dan baku.",
        options = listOf(
            "Ungkapan tertulis pada acara formal harus rapi dan baku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ungkapan tertulis pada acara formal harus rapi dan baku.",
        audioToSpeak = "正式场合的书面表达要尽量严谨规范。"
    ),
    Exercise(
        id = "u262_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "除了 母语 之外 她还能 流利 讲 两种 外语",
        targetPinyin = "Chúle mǔyǔ zhīwài tāháinéng liúlì jiǎng liǎngzhǒng wàiyǔ",
        targetTranslation = "Selain bahasa ibu, dia juga fasih berbicara dua bahasa asing.",
        sentenceWithBlank = "Selain ________, dia juga fasih berbicara dua bahasa asing.",
        options = listOf("bahasa ibu", "profil singkat", "tertulis", "secara langsung"),
        correctAnswer = "bahasa ibu",
        audioToSpeak = "除了母语之外她还能流利讲两种外语。"
    ),
    Exercise(
        id = "u262_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selain bahasa ibu, dia juga fasih berbicara dua bahasa asing.",
        targetHanzi = "除了 母语 之外 她还能 流利 讲 两种 外语",
        targetPinyin = "Chúle mǔyǔ zhīwài tāháinéng liúlì jiǎng liǎngzhǒng wàiyǔ",
        wordChips = listOf("两种:liǎngzhǒng", "母语:mǔyǔ", "外语:wàiyǔ", "流利:liúlì", "讲:jiǎng", "她还能:tāháinéng", "之外:zhīwài", "除了:Chúle"),
        correctAnswer = "除了,母语,之外,她还能,流利,讲,两种,外语",
        illustrationRes = 0,
        audioToSpeak = "除了母语之外她还能流利讲两种外语。"
    ),
    Exercise(
        id = "u262_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ungkapan tertulis pada acara formal harus rapi dan baku.",
        targetHanzi = "正式 场合的 书面 表达 要 尽量 严谨 规范",
        targetPinyin = "Zhèngshì chǎnghéde shūmiàn biǎodá yào jǐnliàng yánjǐn guīfàn",
        wordChips = listOf("严谨:yánjǐn", "场合的:chǎnghéde", "尽量:jǐnliàng", "规范:guīfàn", "书面:shūmiàn", "正式:Zhèngshì", "要:yào", "表达:biǎodá"),
        correctAnswer = "正式,场合的,书面,表达,要,尽量,严谨,规范",
        audioToSpeak = "正式场合的书面表达要尽量严谨规范。"
    )
)

val bab262Stage1Part2Exercises = listOf(
    Exercise(
        id = "u262_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s1_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u262_s1_p2_p1_1", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u262_s1_p2_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u262_s1_p2_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u262_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简介",
        targetPinyin = "jiǎnjiè",
        targetTranslation = "profil singkat / sinopsis",
        correctAnswer = "profil singkat / sinopsis",
        audioToSpeak = "简介",
        pictureOptions = listOf(
            PictureOption("u262_s1_p2_p2_1", "profil singkat / sinopsis", "", R.drawable.art_tour_travel, true),
            PictureOption("u262_s1_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u262_s1_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u262_s1_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u262_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s1_p2_q3_pc1_opt2", "bahasa ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u262_s1_p2_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u262_s1_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u262_s1_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u262_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当面",
        targetPinyin = "dāngmiàn",
        targetTranslation = "secara langsung / tatap muka",
        correctAnswer = "secara langsung / tatap muka",
        audioToSpeak = "当面",
        pictureOptions = listOf(
            PictureOption("u262_s1_p2_q3_pc2_opt4", "secara langsung / tatap muka", "", R.drawable.art_body_face, true),
            PictureOption("u262_s1_p2_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u262_s1_p2_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u262_s1_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u262_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s1_p2_q3_1", "书面", "shūmiàn", "tertulis / ragam tulisan"),
            MatchPairItem("u262_s1_p2_q3_2", "简介", "jiǎnjiè", "profil singkat / sinopsis"),
            MatchPairItem("u262_s1_p2_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s1_p2_q3_4", "当面", "dāngmiàn", "secara langsung / tatap muka")
        )
    ),
    Exercise(
        id = "u262_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tertulis / ragam tulisan",
        sentenceWithBlank = "书面 (________)",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        correctAnswer = "shumian",
        keyboardKeys = listOf("s", "h", "u", "m", "i", "a", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "书面"
    ),
    Exercise(
        id = "u262_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "profil singkat / sinopsis",
        sentenceWithBlank = "简介 (________)",
        targetHanzi = "简介",
        targetPinyin = "jiǎnjiè",
        correctAnswer = "jianjie",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "简介"
    ),
    Exercise(
        id = "u262_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 书 封底 印着 作者 的 个人 简介",
        targetPinyin = "Zhèběn shū fēngdǐ yìnzhe zuòzhě de gèrén jiǎnjiè",
        targetTranslation = "Di sampul belakang buku ini tercetak profil singkat penulis.",
        options = listOf(
            "Di sampul belakang buku ini tercetak profil singkat penulis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di sampul belakang buku ini tercetak profil singkat penulis.",
        audioToSpeak = "这本书封底印着作者的个人简介。"
    ),
    Exercise(
        id = "u262_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 假条 需要 提交 一份 书面 申请",
        targetPinyin = "Qǐng jiàtiáo xūyào tíjiāo yífèn shūmiàn shēnqǐng",
        targetTranslation = "Izin cuti memerlukan pengajuan permohonan secara tertulis.",
        options = listOf(
            "Izin cuti memerlukan pengajuan permohonan secara tertulis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Izin cuti memerlukan pengajuan permohonan secara tertulis.",
        audioToSpeak = "请假条需要提交一份书面申请。"
    ),
    Exercise(
        id = "u262_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这本 书 封底 印着 作者 的 个人 简介",
        targetPinyin = "Zhèběn shū fēngdǐ yìnzhe zuòzhě de gèrén jiǎnjiè",
        targetTranslation = "Di sampul belakang buku ini tercetak profil singkat penulis.",
        sentenceWithBlank = "Arti dari 「书面」 adalah ________.",
        options = listOf("profil singkat", "bahasa ibu", "secara langsung", "tertulis"),
        correctAnswer = "tertulis",
        audioToSpeak = "这本书封底印着作者的个人简介。"
    ),
    Exercise(
        id = "u262_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sampul belakang buku ini tercetak profil singkat penulis.",
        targetHanzi = "这本 书 封底 印着 作者 的 个人 简介",
        targetPinyin = "Zhèběn shū fēngdǐ yìnzhe zuòzhě de gèrén jiǎnjiè",
        wordChips = listOf("简介:jiǎnjiè", "个人:gèrén", "书:shū", "这本:Zhèběn", "封底:fēngdǐ", "的:de", "印着:yìnzhe", "作者:zuòzhě"),
        correctAnswer = "这本,书,封底,印着,作者,的,个人,简介",
        illustrationRes = 0,
        audioToSpeak = "这本书封底印着作者的个人简介。"
    ),
    Exercise(
        id = "u262_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Izin cuti memerlukan pengajuan permohonan secara tertulis.",
        targetHanzi = "请 假条 需要 提交 一份 书面 申请",
        targetPinyin = "Qǐng jiàtiáo xūyào tíjiāo yífèn shūmiàn shēnqǐng",
        wordChips = listOf("假条:jiàtiáo", "申请:shēnqǐng", "一份:yífèn", "书面:shūmiàn", "请:Qǐng", "提交:tíjiāo", "需要:xūyào"),
        correctAnswer = "请,假条,需要,提交,一份,书面,申请",
        audioToSpeak = "请假条需要提交一份书面申请。"
    )
)
