package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 126 (New HSK 5) — Stage 1: 背, 背后, 大脑, 低头
val bab126Stage1Part1Exercises = listOf(
    Exercise(
        id = "u126_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背",
        targetPinyin = "bèi",
        targetTranslation = "punggung / menghafal",
        correctAnswer = "punggung / menghafal",
        audioToSpeak = "背",
        pictureOptions = listOf(
            PictureOption("u126_s1_p1_q1_o_1", "punggung / menghafal", "", R.drawable.art_body_height, true),
            PictureOption("u126_s1_p1_q1_o_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u126_s1_p1_q1_o_3", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u126_s1_p1_q1_o_4", "telinga", "", R.drawable.art_body_ear, false)
        )
    ),

    Exercise(
        id = "u126_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背后",
        targetPinyin = "bèihòu",
        targetTranslation = "di belakang",
        correctAnswer = "di belakang",
        audioToSpeak = "背后",
        pictureOptions = listOf(
            PictureOption("u126_s1_p1_q2_o_1", "di belakang", "", R.drawable.art_pos_front, true),
            PictureOption("u126_s1_p1_q2_o_2", "di dalam", "", R.drawable.art_pos_in, false),
            PictureOption("u126_s1_p1_q2_o_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u126_s1_p1_q2_o_4", "ke atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u126_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s1_p1_q3_1", "背", "bèi", "punggung / menghafal"),
            MatchPairItem("u126_s1_p1_q3_2", "背后", "bèihòu", "di belakang"),
            MatchPairItem("u126_s1_p1_q3_3", "书包", "shūbāo", "tas sekolah"),
            MatchPairItem("u126_s1_p1_q3_4", "支持", "zhīchí", "dukungan")
        )
    ),

    Exercise(
        id = "u126_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "punggung / menghafal",
        sentenceWithBlank = "背 (________)",
        targetHanzi = "背",
        targetPinyin = "bèi",
        correctAnswer = "bei",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "背"
    ),

    Exercise(
        id = "u126_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di belakang",
        sentenceWithBlank = "背后 (________)",
        targetHanzi = "背后",
        targetPinyin = "bèihòu",
        correctAnswer = "beihou",
        keyboardKeys = listOf("b", "e", "i", "h", "o", "u", "a", "d", "g", "j", "l", "m"),
        audioToSpeak = "背后"
    ),

    Exercise(
        id = "u126_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长期 伏案 工作 容易 引起 肩膀 和 后 背 酸痛",
        targetPinyin = "Chángqī fú'àn gōngzuò róngyì yǐnqǐ jiānbǎng hé hòu bèi suāntòng",
        targetTranslation = "Bekerja membungkuk di meja dalam waktu lama mudah menyebabkan bahu dan punggung pegal.",
        options = listOf(
            "Bekerja membungkuk di meja dalam waktu lama mudah menyebabkan bahu dan punggung pegal.",
            "Berlari santai di pagi hari membantu meningkatkan kebugaran jantung dan paru-paru.",
            "Minum air putih yang cukup setiap hari menjaga tubuh tetap segar dan bertenaga.",
            "Membaca buku di ruangan terang membantu menjaga kesehatan penglihatan mata."
        ),
        correctAnswer = "Bekerja membungkuk di meja dalam waktu lama mudah menyebabkan bahu dan punggung pegal.",
        audioToSpeak = "长期伏案工作容易引起肩膀和后背酸痛。"
    ),

    Exercise(
        id = "u126_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 一 份 耀眼 成绩 的 背后 都 凝聚 着 辛勤 汗水",
        targetPinyin = "Měi yí fèn yàoyǎn chéngjì de bèihòu dōu níngjù zhe xīnqín hànshuǐ",
        targetTranslation = "Di belakang setiap prestasi gemilang tersimpan tetesan keringat kerja keras.",
        options = listOf(
            "Di belakang setiap prestasi gemilang tersimpan tetesan keringat kerja keras.",
            "Di depan gedung perpustakaan terdapat taman bunga yang sangat asri.",
            "Di dalam ruang rapat tersedia layar lebar untuk presentasi kelompok.",
            "Di samping meja kerja tersusun rapi koleksi kamus bahasa Mandarin."
        ),
        correctAnswer = "Di belakang setiap prestasi gemilang tersimpan tetesan keringat kerja keras.",
        audioToSpeak = "每一份耀眼成绩的背后都凝聚着辛勤汗水。"
    ),

    Exercise(
        id = "u126_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "家人 默默 的 支持 始终 是 她 背后 最 强 的 力量",
        targetPinyin = "Jiārén mòmò de zhīchí shǐzhōng shì tā bèihòu zuì qiáng de lìliàng",
        targetTranslation = "Dukungan tulus keluarga selalu menjadi kekuatan terbesar di belakangnya.",
        sentenceWithBlank = "Dukungan tulus keluarga selalu menjadi kekuatan terbesar ________.",
        options = listOf("di belakangnya", "di dalam otak", "di ujung jari", "di pinggang"),
        correctAnswer = "di belakangnya",
        audioToSpeak = "家人默默的支持始终是她背后最强的力量。"
    ),

    Exercise(
        id = "u126_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik menggendong tas sekolah barunya dan berangkat dengan ceria.",
        targetHanzi = "弟弟 背 着 新 书包 去 上学",
        targetPinyin = "Dìdi bèi zhe xīn shūbāo qù shàngxué",
        wordChips = listOf("弟弟:Dìdi", "背:bèi", "着:zhe", "新:xīn", "书包:shūbāo", "去:qù", "上学:shàngxué"),
        correctAnswer = "弟弟,背,着,新,书包,去,上学",
        illustrationRes = 0,
        audioToSpeak = "弟弟背着新书包去上学。"
    ),

    Exercise(
        id = "u126_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap kesuksesan memiliki cerita perjuangan panjang di belakangnya.",
        targetHanzi = "成功 的 背后 是 长期 努力",
        targetPinyin = "Chénggōng de bèihòu shì chángqī nǔlì",
        wordChips = listOf("成功:Chénggōng", "的:de", "背后:bèihòu", "是:shì", "长期:chángqī", "努力:nǔlì"),
        correctAnswer = "成功,的,背后,是,长期,努力",
        audioToSpeak = "成功的背后是长期努力。"
    )
)

val bab126Stage1Part2Exercises = listOf(
    Exercise(
        id = "u126_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大脑",
        targetPinyin = "dànǎo",
        targetTranslation = "otak",
        correctAnswer = "otak",
        audioToSpeak = "大脑",
        pictureOptions = listOf(
            PictureOption("u126_s1_p2_q1_o_1", "otak", "", R.drawable.art_edu_study, true),
            PictureOption("u126_s1_p2_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u126_s1_p2_q1_o_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u126_s1_p2_q1_o_4", "minum", "", R.drawable.art_action_drink, false)
        )
    ),

    Exercise(
        id = "u126_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低头",
        targetPinyin = "dītóu",
        targetTranslation = "menundukkan kepala",
        correctAnswer = "menundukkan kepala",
        audioToSpeak = "低头",
        pictureOptions = listOf(
            PictureOption("u126_s1_p2_q2_o_1", "menundukkan kepala", "", R.drawable.art_pos_down, true),
            PictureOption("u126_s1_p2_q2_o_2", "ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u126_s1_p2_q2_o_3", "ke kiri", "", R.drawable.art_pos_left, false),
            PictureOption("u126_s1_p2_q2_o_4", "ke kanan", "", R.drawable.art_pos_right, false)
        )
    ),

    Exercise(
        id = "u126_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s1_p2_q3_1", "大脑", "dànǎo", "otak"),
            MatchPairItem("u126_s1_p2_q3_2", "低头", "dītóu", "menundukkan kepala"),
            MatchPairItem("u126_s1_p2_q3_3", "思考", "sīkǎo", "berpikir"),
            MatchPairItem("u126_s1_p2_q3_4", "颈椎", "jǐngzhuī", "tulang leher")
        )
    ),

    Exercise(
        id = "u126_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "otak",
        sentenceWithBlank = "大脑 (________)",
        targetHanzi = "大脑",
        targetPinyin = "dànǎo",
        correctAnswer = "danao",
        keyboardKeys = listOf("d", "a", "n", "o", "e", "i", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "大脑"
    ),

    Exercise(
        id = "u126_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menundukkan kepala",
        sentenceWithBlank = "低头 (________)",
        targetHanzi = "低头",
        targetPinyin = "dītóu",
        correctAnswer = "ditou",
        keyboardKeys = listOf("d", "i", "t", "o", "u", "a", "e", "b", "g", "h", "j", "l"),
        audioToSpeak = "低头"
    ),

    Exercise(
        id = "u126_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "充足 的 睡眠 能 让 大脑 保持 清醒 和 高效 运转",
        targetPinyin = "Chōngzú de shuìmián néng ràng dànǎo bǎochí qīngxǐng hé gāoxiào yùnzhuǎn",
        targetTranslation = "Tidur yang cukup dapat menjaga otak tetap jernih dan bekerja efisien.",
        options = listOf(
            "Tidur yang cukup dapat menjaga otak tetap jernih dan bekerja efisien.",
            "Sarapan bergizi dapat memberi energi yang stabil sepanjang pagi.",
            "Olahraga peregangan dapat mengurangi rasa kaku pada bahu dan leher.",
            "Musik instrumental lembut dapat membantu meredakan ketegangan pikiran."
        ),
        correctAnswer = "Tidur yang cukup dapat menjaga otak tetap jernih dan bekerja efisien.",
        audioToSpeak = "充足的睡眠能让大脑保持清醒和高效运转。"
    ),

    Exercise(
        id = "u126_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长时间 低头 看 手机 对 视力 和 颈椎 都 不 好",
        targetPinyin = "Chángshíjiān dītóu kàn shǒujī duì shìlì hé jǐngzhuī dōu bù hǎo",
        targetTranslation = "Menundukkan kepala melihat ponsel terlalu lama tidak baik bagi mata dan leher.",
        options = listOf(
            "Menundukkan kepala melihat ponsel terlalu lama tidak baik bagi mata dan leher.",
            "Berjalan kaki di taman pagi hari sangat baik bagi suasana hati dan jantung.",
            "Minum teh hangat setelah makan sangat nyaman bagi pencernaan tubuh.",
            "Membuka jendela kamar di pagi hari membuat sirkulasi udara lebih segar."
        ),
        correctAnswer = "Menundukkan kepala melihat ponsel terlalu lama tidak baik bagi mata dan leher.",
        audioToSpeak = "长时间低头看手机对视力和颈椎都不好。"
    ),

    Exercise(
        id = "u126_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坚持 学习 新 技能 可以 有效 锻炼 我们 的 大脑",
        targetPinyin = "Jiānchí xuéxí xīn jìnéng kěyǐ yǒuxiào duànliàn wǒmen de dànǎo",
        targetTranslation = "Tekun mempelajari keterampilan baru dapat melatih otak kita secara efektif.",
        sentenceWithBlank = "Tekun mempelajari keterampilan baru dapat melatih ________ kita secara efektif.",
        options = listOf("otak", "batu", "gigi", "robot"),
        correctAnswer = "otak",
        audioToSpeak = "坚持学习新技能可以有效锻炼我们的大脑。"
    ),

    Exercise(
        id = "u126_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia menundukkan kepala memikirkan jawaban soal matematika yang rumit.",
        targetHanzi = "他 低头 认真 思考 这 道 题",
        targetPinyin = "Tā dītóu rènzhēn sīkǎo zhè dào tí",
        wordChips = listOf("他:Tā", "低头:dītóu", "认真:rènzhēn", "思考:sīkǎo", "这:zhè", "道:dào", "题:tí"),
        correctAnswer = "他,低头,认真,思考,这,道,题",
        illustrationRes = 0,
        audioToSpeak = "他低头认真思考这道题。"
    ),

    Exercise(
        id = "u126_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Otak manusia adalah organ paling menakjubkan dalam tubuh kita.",
        targetHanzi = "人类 的 大脑 非常 神奇 复杂",
        targetPinyin = "Rénlèi de dànǎo fēicháng shénqí fùzá",
        wordChips = listOf("人类:Rénlèi", "的:de", "大脑:dànǎo", "非常:fēicháng", "神奇:shénqí", "复杂:fùzá"),
        correctAnswer = "人类,的,大脑,非常,神奇,复杂",
        audioToSpeak = "人类的大脑非常神奇复杂。"
    )
)
