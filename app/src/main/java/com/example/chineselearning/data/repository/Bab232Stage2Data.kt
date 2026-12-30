package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 232 - Stage 2: Prosedur, Alur & Sistem
 * Kosakata: 工序 (gōngxù), 流程 (liúchéng), 体系 (tǐxì)
 */

val bab232Stage2Part1Exercises = listOf(
    Exercise(
        id = "u232_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每一道工序都要严格检查",
        targetPinyin = "Měi yí dào gōngxù dōu yào yángé jiǎnchá",
        targetTranslation = "Setiap tahap pengerjaan harus diperiksa dengan ketat.",
        dialogueSpeakerText = "简化流程后工作效率提高了",
        dialogueSpeakerPinyin = "Jiǎnhuà liúchéng hòu gōngzuò xiàolǜ tígāo le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一:yí", "都:dōu", "要:yào", "检查:jiǎnchá", "每:Měi", "严格:yángé", "工序:gōngxù", "道:dào"),
        correctAnswer = "每,一,道,工序,都,要,严格,检查",
        audioToSpeak = "每一道工序都要严格检查。"
    ),
    Exercise(
        id = "u232_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "简化流程后工作效率提高了",
        targetPinyin = "Jiǎnhuà liúchéng hòu gōngzuò xiàolǜ tígāo le",
        targetTranslation = "Setelah alur kerja disederhanakan, efisiensi kerja meningkat.",
        dialogueSpeakerText = "每一道工序都要严格检查",
        dialogueSpeakerPinyin = "Měi yí dào gōngxù dōu yào yángé jiǎnchá",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "提高:tígāo", "简化:Jiǎnhuà", "效率:xiàolǜ", "后:hòu", "流程:liúchéng", "工作:gōngzuò"),
        correctAnswer = "简化,流程,后,工作,效率,提高,了",
        audioToSpeak = "简化流程后工作效率提高了。"
    ),
    Exercise(
        id = "u232_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每一道工序都要严格检查",
        targetPinyin = "Měi yí dào gōngxù dōu yào yángé jiǎnchá",
        targetTranslation = "Setiap tahap pengerjaan harus diperiksa dengan ketat.",
        sentenceWithBlank = "____ 一 道 工序 都 要 严格 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每:Měi", "检查:jiǎnchá", "一:yí", "都:dōu"),
        correctAnswer = "每,检查",
        audioToSpeak = "每一道工序都要严格检查。"
    ),
    Exercise(
        id = "u232_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "简化流程后工作效率提高了",
        targetPinyin = "Jiǎnhuà liúchéng hòu gōngzuò xiàolǜ tígāo le",
        targetTranslation = "Setelah alur kerja disederhanakan, efisiensi kerja meningkat.",
        sentenceWithBlank = "____ 流程 后 工作 效率 提高 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("简化:Jiǎnhuà", "了:le", "提高:tígāo", "效率:xiàolǜ"),
        correctAnswer = "简化,了",
        audioToSpeak = "简化流程后工作效率提高了。"
    ),
    Exercise(
        id = "u232_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工序",
        targetPinyin = "gōngxù",
        targetTranslation = "tahap pengerjaan",
        correctAnswer = "tahap pengerjaan",
        audioToSpeak = "工序",
        pictureOptions = listOf(
            PictureOption("u232_s2_p1_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u232_s2_p1_p1_1", "tahap pengerjaan", "", R.drawable.art_edu_study, true),
            PictureOption("u232_s2_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u232_s2_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u232_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流程",
        targetPinyin = "liúchéng",
        targetTranslation = "alur kerja",
        correctAnswer = "alur kerja",
        audioToSpeak = "流程",
        pictureOptions = listOf(
            PictureOption("u232_s2_p1_p2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u232_s2_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u232_s2_p1_p2_1", "alur kerja", "", R.drawable.art_work_office, true),
            PictureOption("u232_s2_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u232_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s2_p1_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u232_s2_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u232_s2_p1_q3_pc1_opt2", "bahan dan tekstur", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s2_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u232_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s2_p1_q3_pc2_opt2", "bahan mentah", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s2_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u232_s2_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u232_s2_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u232_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s2_p1_q3_1", "工序", "gōngxù", "tahap pengerjaan"),
            MatchPairItem("u232_s2_p1_q3_2", "流程", "liúchéng", "alur kerja"),
            MatchPairItem("u232_s2_p1_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s2_p1_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahap pengerjaan",
        sentenceWithBlank = "工序 (________)",
        targetHanzi = "工序",
        targetPinyin = "gōngxù",
        correctAnswer = "gongxu",
        keyboardKeys = listOf("g", "o", "n", "x", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "工序"
    ),
    Exercise(
        id = "u232_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alur kerja",
        sentenceWithBlank = "流程 (________)",
        targetHanzi = "流程",
        targetPinyin = "liúchéng",
        correctAnswer = "liucheng",
        keyboardKeys = listOf("l", "i", "u", "c", "h", "e", "n", "g", "a", "o", "b", "d"),
        audioToSpeak = "流程"
    ),
    Exercise(
        id = "u232_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 一 道 工序 都 要 严格 检查",
        targetPinyin = "Měi yí dào gōngxù dōu yào yángé jiǎnchá",
        targetTranslation = "Setiap tahap pengerjaan harus diperiksa dengan ketat.",
        options = listOf(
            "Setiap tahap pengerjaan harus diperiksa dengan ketat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap tahap pengerjaan harus diperiksa dengan ketat.",
        audioToSpeak = "每一道工序都要严格检查。"
    ),
    Exercise(
        id = "u232_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "简化 流程 后 工作 效率 提高 了",
        targetPinyin = "Jiǎnhuà liúchéng hòu gōngzuò xiàolǜ tígāo le",
        targetTranslation = "Setelah alur kerja disederhanakan, efisiensi kerja meningkat.",
        options = listOf(
            "Setelah alur kerja disederhanakan, efisiensi kerja meningkat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah alur kerja disederhanakan, efisiensi kerja meningkat.",
        audioToSpeak = "简化流程后工作效率提高了。"
    ),
    Exercise(
        id = "u232_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每 一 道 工序 都 要 严格 检查",
        targetPinyin = "Měi yí dào gōngxù dōu yào yángé jiǎnchá",
        targetTranslation = "Setiap tahap pengerjaan harus diperiksa dengan ketat.",
        sentenceWithBlank = "Setiap ________ harus diperiksa dengan ketat.",
        options = listOf("bahan dan tekstur", "tahap pengerjaan", "bahan mentah", "bahan baku"),
        correctAnswer = "tahap pengerjaan",
        audioToSpeak = "每一道工序都要严格检查。"
    ),
    Exercise(
        id = "u232_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap tahap pengerjaan harus diperiksa dengan ketat.",
        targetHanzi = "每 一 道 工序 都 要 严格 检查",
        targetPinyin = "Měi yí dào gōngxù dōu yào yángé jiǎnchá",
        wordChips = listOf("一:yí", "都:dōu", "要:yào", "检查:jiǎnchá", "每:Měi", "严格:yángé", "工序:gōngxù", "道:dào"),
        correctAnswer = "每,一,道,工序,都,要,严格,检查",
        illustrationRes = 0,
        audioToSpeak = "每一道工序都要严格检查。"
    ),
    Exercise(
        id = "u232_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah alur kerja disederhanakan, efisiensi kerja meningkat.",
        targetHanzi = "简化 流程 后 工作 效率 提高 了",
        targetPinyin = "Jiǎnhuà liúchéng hòu gōngzuò xiàolǜ tígāo le",
        wordChips = listOf("了:le", "提高:tígāo", "简化:Jiǎnhuà", "效率:xiàolǜ", "后:hòu", "流程:liúchéng", "工作:gōngzuò"),
        correctAnswer = "简化,流程,后,工作,效率,提高,了",
        audioToSpeak = "简化流程后工作效率提高了。"
    )
)

val bab232Stage2Part2Exercises = listOf(
    Exercise(
        id = "u232_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流程",
        targetPinyin = "liúchéng",
        targetTranslation = "alur kerja",
        correctAnswer = "alur kerja",
        audioToSpeak = "流程",
        pictureOptions = listOf(
            PictureOption("u232_s2_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u232_s2_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u232_s2_p2_p1_1", "alur kerja", "", R.drawable.art_work_office, true),
            PictureOption("u232_s2_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u232_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体系",
        targetPinyin = "tǐxì",
        targetTranslation = "sistem",
        correctAnswer = "sistem",
        audioToSpeak = "体系",
        pictureOptions = listOf(
            PictureOption("u232_s2_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u232_s2_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u232_s2_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u232_s2_p2_p2_1", "sistem", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u232_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s2_p2_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u232_s2_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u232_s2_p2_q3_pc1_opt3", "bahan dan tekstur", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s2_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u232_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s2_p2_q3_pc2_opt4", "bahan mentah", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s2_p2_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u232_s2_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u232_s2_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u232_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s2_p2_q3_1", "流程", "liúchéng", "alur kerja"),
            MatchPairItem("u232_s2_p2_q3_2", "体系", "tǐxì", "sistem"),
            MatchPairItem("u232_s2_p2_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s2_p2_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alur kerja",
        sentenceWithBlank = "流程 (________)",
        targetHanzi = "流程",
        targetPinyin = "liúchéng",
        correctAnswer = "liucheng",
        keyboardKeys = listOf("l", "i", "u", "c", "h", "e", "n", "g", "a", "o", "b", "d"),
        audioToSpeak = "流程"
    ),
    Exercise(
        id = "u232_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sistem",
        sentenceWithBlank = "体系 (________)",
        targetHanzi = "体系",
        targetPinyin = "tǐxì",
        correctAnswer = "tixi",
        keyboardKeys = listOf("t", "i", "x", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "体系"
    ),
    Exercise(
        id = "u232_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 建立 了 完善 的 质量 体系",
        targetPinyin = "Gōngsī jiànlì le wánshàn de zhìliàng tǐxì",
        targetTranslation = "Perusahaan membangun sistem kualitas yang lengkap.",
        options = listOf(
            "Perusahaan membangun sistem kualitas yang lengkap.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perusahaan membangun sistem kualitas yang lengkap.",
        audioToSpeak = "公司建立了完善的质量体系。"
    ),
    Exercise(
        id = "u232_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 按照 流程 提交 你 的 申请",
        targetPinyin = "Qǐng ànzhào liúchéng tíjiāo nǐ de shēnqǐng",
        targetTranslation = "Silakan ajukan permohonan Anda sesuai alur kerja.",
        options = listOf(
            "Silakan ajukan permohonan Anda sesuai alur kerja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan ajukan permohonan Anda sesuai alur kerja.",
        audioToSpeak = "请按照流程提交你的申请。"
    ),
    Exercise(
        id = "u232_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "公司 建立 了 完善 的 质量 体系",
        targetPinyin = "Gōngsī jiànlì le wánshàn de zhìliàng tǐxì",
        targetTranslation = "Perusahaan membangun sistem kualitas yang lengkap.",
        sentenceWithBlank = "Arti dari 「流程」 adalah ________.",
        options = listOf("alur kerja", "bahan baku", "bahan mentah", "bahan dan tekstur"),
        correctAnswer = "alur kerja",
        audioToSpeak = "公司建立了完善的质量体系。"
    ),
    Exercise(
        id = "u232_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan membangun sistem kualitas yang lengkap.",
        targetHanzi = "公司 建立 了 完善 的 质量 体系",
        targetPinyin = "Gōngsī jiànlì le wánshàn de zhìliàng tǐxì",
        wordChips = listOf("建立:jiànlì", "质量:zhìliàng", "公司:Gōngsī", "了:le", "体系:tǐxì", "的:de", "完善:wánshàn"),
        correctAnswer = "公司,建立,了,完善,的,质量,体系",
        illustrationRes = 0,
        audioToSpeak = "公司建立了完善的质量体系。"
    ),
    Exercise(
        id = "u232_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan ajukan permohonan Anda sesuai alur kerja.",
        targetHanzi = "请 按照 流程 提交 你 的 申请",
        targetPinyin = "Qǐng ànzhào liúchéng tíjiāo nǐ de shēnqǐng",
        wordChips = listOf("请:Qǐng", "的:de", "流程:liúchéng", "你:nǐ", "按照:ànzhào", "提交:tíjiāo", "申请:shēnqǐng"),
        correctAnswer = "请,按照,流程,提交,你,的,申请",
        audioToSpeak = "请按照流程提交你的申请。"
    )
)
