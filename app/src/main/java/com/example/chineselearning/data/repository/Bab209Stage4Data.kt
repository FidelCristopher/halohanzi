package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab209Stage4Part1Exercises = listOf(
    Exercise(
        id = "u209_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "收到申请后我们会在三天内给您答复",
        targetPinyin = "Shōudào shēnqǐng hòu wǒmen huì zài sān tiān nèi gěi nín dáfù",
        targetTranslation = "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari.",
        dialogueSpeakerText = "在大家的努力下问题终于得以解决",
        dialogueSpeakerPinyin = "Zài dàjiā de nǔlì xià wèntí zhōngyú déyǐ jiějué",
        dialogueBlankIsFirst = true,
        wordChips = listOf("收到:Shōudào", "给:gěi", "申请:shēnqǐng", "后:hòu", "天:tiān", "答复:dáfù", "我们:wǒmen", "您:nín", "在:zài", "会:huì", "三:sān", "内:nèi"),
        correctAnswer = "收到,申请,后,我们,会,在,三,天,内,给,您,答复",
        audioToSpeak = "收到申请后我们会在三天内给您答复"
    ),
    Exercise(
        id = "u209_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "在大家的努力下问题终于得以解决",
        targetPinyin = "Zài dàjiā de nǔlì xià wèntí zhōngyú déyǐ jiějué",
        targetTranslation = "Berkat usaha semua orang masalah akhirnya berhasil diselesaikan.",
        dialogueSpeakerText = "收到申请后我们会在三天内给您答复",
        dialogueSpeakerPinyin = "Shōudào shēnqǐng hòu wǒmen huì zài sān tiān nèi gěi nín dáfù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("得以:déyǐ", "下:xià", "的:de", "终于:zhōngyú", "努力:nǔlì", "问题:wèntí", "在:Zài", "解决:jiějué", "大家:dàjiā"),
        correctAnswer = "在,大家,的,努力,下,问题,终于,得以,解决",
        audioToSpeak = "在大家的努力下问题终于得以解决"
    ),
    Exercise(
        id = "u209_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "收到申请后我们会在三天内给您答复",
        targetPinyin = "Shōudào shēnqǐng hòu wǒmen huì zài sān tiān nèi gěi nín dáfù",
        targetTranslation = "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari.",
        sentenceWithBlank = "____ 申请 后 我们 会 在 三 天 内 给 您 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("收到:Shōudào", "答复:dáfù", "给:gěi", "申请:shēnqǐng"),
        correctAnswer = "收到,答复",
        audioToSpeak = "收到申请后我们会在三天内给您答复"
    ),
    Exercise(
        id = "u209_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "在大家的努力下问题终于得以解决",
        targetPinyin = "Zài dàjiā de nǔlì xià wèntí zhōngyú déyǐ jiějué",
        targetTranslation = "Berkat usaha semua orang masalah akhirnya berhasil diselesaikan.",
        sentenceWithBlank = "____ 大家 的 努力 下 问题 终于 得以 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("在:Zài", "解决:jiějué", "得以:déyǐ", "下:xià"),
        correctAnswer = "在,解决",
        audioToSpeak = "在大家的努力下问题终于得以解决"
    ),
    Exercise(
        id = "u209_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "答复",
        targetPinyin = "dáfù",
        targetTranslation = "jawaban / balasan resmi",
        correctAnswer = "jawaban / balasan resmi",
        audioToSpeak = "答复",
        pictureOptions = listOf(
            PictureOption("u209_s4_p1_opt1_1", "jawaban / balasan resmi", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u209_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u209_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u209_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u209_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得以",
        targetPinyin = "déyǐ",
        targetTranslation = "dapat / berhasil terlaksana",
        correctAnswer = "dapat / berhasil terlaksana",
        audioToSpeak = "得以",
        pictureOptions = listOf(
            PictureOption("u209_s4_p1_opt2_1", "dapat / berhasil terlaksana", "", R.drawable.art_eval_trophy, true),
            PictureOption("u209_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u209_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u209_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u209_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试图",
        targetPinyin = "shìtú",
        targetTranslation = "berusaha / mencoba",
        correctAnswer = "berusaha / mencoba",
        audioToSpeak = "试图",
        pictureOptions = listOf(
            PictureOption("u209_s4_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u209_s4_p1_q3_pc1_opt1", "berusaha / mencoba", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u209_s4_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u209_s4_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u209_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s4_p1_m3_1", "答复", "dáfù", "jawaban / balasan resmi"),
            MatchPairItem("u209_s4_p1_m3_2", "得以", "déyǐ", "dapat / berhasil terlaksana"),
            MatchPairItem("u209_s4_p1_m3_3", "试图", "shìtú", "berusaha / mencoba")
        )
    ),

    Exercise(
        id = "u209_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jawaban / balasan resmi",
        sentenceWithBlank = "答复 (________)",
        targetHanzi = "答复",
        targetPinyin = "dáfù",
        correctAnswer = "dafu",
        keyboardKeys = listOf("d", "a", "f", "u", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "答复"
    ),

    Exercise(
        id = "u209_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dapat / berhasil terlaksana",
        sentenceWithBlank = "得以 (________)",
        targetHanzi = "得以",
        targetPinyin = "déyǐ",
        correctAnswer = "deyi",
        keyboardKeys = listOf("d", "e", "y", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "得以"
    ),

    Exercise(
        id = "u209_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "收到 申请 后 我们 会 在 三 天 内 给 您 答复",
        targetPinyin = "Shōudào shēnqǐng hòu wǒmen huì zài sān tiān nèi gěi nín dáfù",
        targetTranslation = "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari.",
        correctAnswer = "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari.",
        audioToSpeak = "收到申请后我们会在三天内给您答复",
        options = listOf(
            "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari.",
            "Dia merogoh seikat kunci dari dalam saku.",
            "Melihat teman berjalan mendekat saya langsung melambaikan tangan sambil tersenyum.",
            "Akhir pekan ayo kita bersihkan balkon sampai tuntas."
        )
    ),

    Exercise(
        id = "u209_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在 大家 的 努力 下 问题 终于 得以 解决",
        targetPinyin = "Zài dàjiā de nǔlì xià wèntí zhōngyú déyǐ jiějué",
        targetTranslation = "Berkat usaha semua orang masalah akhirnya berhasil diselesaikan.",
        correctAnswer = "Berkat usaha semua orang masalah akhirnya berhasil diselesaikan.",
        illustrationRes = 0,
        audioToSpeak = "在大家的努力下问题终于得以解决",
        options = listOf(
            "Berkat usaha semua orang masalah akhirnya berhasil diselesaikan.",
            "Tolong segera berikan jawaban yang jelas kepada klien.",
            "Usulan yang tidak masuk akal ini mendapat penolakan semua orang.",
            "Kesempatan langka jangan sampai terlewat sia-sia."
        )
    ),

    Exercise(
        id = "u209_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari.",
        targetHanzi = "收到 申请 后 我们 会 在 三 天 内 给 您 答复",
        targetPinyin = "Shōudào shēnqǐng hòu wǒmen huì zài sān tiān nèi gěi nín dáfù",
        wordChips = listOf("收到:Shōudào", "给:gěi", "申请:shēnqǐng", "后:hòu", "天:tiān", "答复:dáfù", "我们:wǒmen", "您:nín", "在:zài", "会:huì", "三:sān", "内:nèi"),
        correctAnswer = "收到,申请,后,我们,会,在,三,天,内,给,您,答复",
        illustrationRes = 0,
        audioToSpeak = "收到申请后我们会在三天内给您答复"
    ),

    Exercise(
        id = "u209_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berkat usaha semua orang masalah akhirnya berhasil diselesaikan.",
        targetHanzi = "在 大家 的 努力 下 问题 终于 得以 解决",
        targetPinyin = "Zài dàjiā de nǔlì xià wèntí zhōngyú déyǐ jiějué",
        wordChips = listOf("得以:déyǐ", "下:xià", "的:de", "终于:zhōngyú", "努力:nǔlì", "问题:wèntí", "在:Zài", "解决:jiějué", "大家:dàjiā"),
        correctAnswer = "在,大家,的,努力,下,问题,终于,得以,解决",
        audioToSpeak = "在大家的努力下问题终于得以解决"
    )
)

val bab209Stage4Part2Exercises = listOf(
    Exercise(
        id = "u209_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得以",
        targetPinyin = "déyǐ",
        targetTranslation = "dapat / berhasil terlaksana",
        correctAnswer = "dapat / berhasil terlaksana",
        audioToSpeak = "得以",
        pictureOptions = listOf(
            PictureOption("u209_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u209_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u209_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u209_s4_p2_opt1_1", "dapat / berhasil terlaksana", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u209_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试图",
        targetPinyin = "shìtú",
        targetTranslation = "berusaha / mencoba",
        correctAnswer = "berusaha / mencoba",
        audioToSpeak = "试图",
        pictureOptions = listOf(
            PictureOption("u209_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u209_s4_p2_opt2_1", "berusaha / mencoba", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u209_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u209_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u209_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "答复",
        targetPinyin = "dáfù",
        targetTranslation = "jawaban / balasan resmi",
        correctAnswer = "jawaban / balasan resmi",
        audioToSpeak = "答复",
        pictureOptions = listOf(
            PictureOption("u209_s4_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u209_s4_p2_q3_pc1_opt4", "jawaban / balasan resmi", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u209_s4_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u209_s4_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u209_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s4_p2_m3_1", "答复", "dáfù", "jawaban / balasan resmi"),
            MatchPairItem("u209_s4_p2_m3_2", "得以", "déyǐ", "dapat / berhasil terlaksana"),
            MatchPairItem("u209_s4_p2_m3_3", "试图", "shìtú", "berusaha / mencoba")
        )
    ),

    Exercise(
        id = "u209_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dapat / berhasil terlaksana",
        sentenceWithBlank = "得以 (________)",
        targetHanzi = "得以",
        targetPinyin = "déyǐ",
        correctAnswer = "deyi",
        keyboardKeys = listOf("d", "e", "y", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "得以"
    ),

    Exercise(
        id = "u209_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berusaha / mencoba",
        sentenceWithBlank = "试图 (________)",
        targetHanzi = "试图",
        targetPinyin = "shìtú",
        correctAnswer = "shitu",
        keyboardKeys = listOf("s", "h", "i", "t", "u", "a", "e", "o", "n", "g", "l", "m"),
        audioToSpeak = "试图"
    ),

    Exercise(
        id = "u209_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 试图 用 幽默 的 方式 化解 尴尬",
        targetPinyin = "Tā shìtú yòng yōumò de fāngshì huàjiě gāngà",
        targetTranslation = "Dia berusaha mencairkan kecanggungan dengan cara humoris.",
        correctAnswer = "Dia berusaha mencairkan kecanggungan dengan cara humoris.",
        audioToSpeak = "他试图用幽默的方式化解尴尬",
        options = listOf(
            "Dia berusaha mencairkan kecanggungan dengan cara humoris.",
            "Melihat teman berjalan mendekat saya langsung melambaikan tangan sambil tersenyum.",
            "Akhir pekan ayo kita bersihkan balkon sampai tuntas.",
            "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari."
        )
    ),

    Exercise(
        id = "u209_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 尽快 给 客户 一个 明确 的 答复",
        targetPinyin = "Qǐng jǐnkuài gěi kèhù yígè míngquè de dáfù",
        targetTranslation = "Tolong segera berikan jawaban yang jelas kepada klien.",
        correctAnswer = "Tolong segera berikan jawaban yang jelas kepada klien.",
        illustrationRes = 0,
        audioToSpeak = "请尽快给客户一个明确的答复",
        options = listOf(
            "Tolong segera berikan jawaban yang jelas kepada klien.",
            "Usulan yang tidak masuk akal ini mendapat penolakan semua orang.",
            "Kesempatan langka jangan sampai terlewat sia-sia.",
            "Kamu memakai kemeja biru muda ini terlihat sangat awet muda."
        )
    ),

    Exercise(
        id = "u209_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berusaha mencairkan kecanggungan dengan cara humoris.",
        targetHanzi = "他 试图 用 幽默 的 方式 化解 尴尬",
        targetPinyin = "Tā shìtú yòng yōumò de fāngshì huàjiě gāngà",
        wordChips = listOf("幽默:yōumò", "用:yòng", "尴尬:gāngà", "的:de", "试图:shìtú", "方式:fāngshì", "化解:huàjiě", "他:Tā"),
        correctAnswer = "他,试图,用,幽默,的,方式,化解,尴尬",
        illustrationRes = 0,
        audioToSpeak = "他试图用幽默的方式化解尴尬"
    ),

    Exercise(
        id = "u209_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong segera berikan jawaban yang jelas kepada klien.",
        targetHanzi = "请 尽快 给 客户 一个 明确 的 答复",
        targetPinyin = "Qǐng jǐnkuài gěi kèhù yígè míngquè de dáfù",
        wordChips = listOf("尽快:jǐnkuài", "请:Qǐng", "明确:míngquè", "客户:kèhù", "答复:dáfù", "给:gěi", "的:de", "一个:yígè"),
        correctAnswer = "请,尽快,给,客户,一个,明确,的,答复",
        audioToSpeak = "请尽快给客户一个明确的答复"
    )
)
