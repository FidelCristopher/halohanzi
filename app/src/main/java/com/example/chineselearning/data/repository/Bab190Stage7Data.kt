package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab190Stage7Part1Exercises = listOf(
    Exercise(
        id = "u190_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把这份合同发传真给客户",
        targetPinyin = "Qǐng bǎ zhè fèn hétong fā chuánzhēn gěi kèhù",
        targetTranslation = "Tolong kirimkan kontrak ini lewat faks ke klien.",
        dialogueSpeakerText = "请在备注栏里填写电话号码",
        dialogueSpeakerPinyin = "Qǐng zài bèizhù lán lǐ tiánxiě diànhuà hàomǎ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("客户:kèhù", "份:fèn", "这:zhè", "发:fā", "请:Qǐng", "传真:chuánzhēn", "给:gěi", "把:bǎ", "合同:hétong"),
        correctAnswer = "请,把,这,份,合同,发,传真,给,客户",
        audioToSpeak = "请把这份合同发传真给客户"
    ),
    Exercise(
        id = "u190_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请在备注栏里填写电话号码",
        targetPinyin = "Qǐng zài bèizhù lán lǐ tiánxiě diànhuà hàomǎ",
        targetTranslation = "Tolong isi nomor telepon di kolom catatan.",
        dialogueSpeakerText = "请把这份合同发传真给客户",
        dialogueSpeakerPinyin = "Qǐng bǎ zhè fèn hétong fā chuánzhēn gěi kèhù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "号码:hàomǎ", "填写:tiánxiě", "备注:bèizhù", "电话:diànhuà", "栏:lán", "请:Qǐng", "在:zài"),
        correctAnswer = "请,在,备注,栏,里,填写,电话,号码",
        audioToSpeak = "请在备注栏里填写电话号码"
    ),
    Exercise(
        id = "u190_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把这份合同发传真给客户",
        targetPinyin = "Qǐng bǎ zhè fèn hétong fā chuánzhēn gěi kèhù",
        targetTranslation = "Tolong kirimkan kontrak ini lewat faks ke klien.",
        sentenceWithBlank = "____ 把 这 份 合同 发 传真 给 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "客户:kèhù", "份:fèn", "这:zhè"),
        correctAnswer = "请,客户",
        audioToSpeak = "请把这份合同发传真给客户"
    ),
    Exercise(
        id = "u190_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请在备注栏里填写电话号码",
        targetPinyin = "Qǐng zài bèizhù lán lǐ tiánxiě diànhuà hàomǎ",
        targetTranslation = "Tolong isi nomor telepon di kolom catatan.",
        sentenceWithBlank = "____ 在 备注 栏 里 填写 电话 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "号码:hàomǎ", "里:lǐ", "填写:tiánxiě"),
        correctAnswer = "请,号码",
        audioToSpeak = "请在备注栏里填写电话号码"
    ),
    Exercise(
        id = "u190_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传真",
        targetPinyin = "chuánzhēn",
        targetTranslation = "faks / faksimile",
        correctAnswer = "faks / faksimile",
        audioToSpeak = "传真",
        pictureOptions = listOf(
            PictureOption("u190_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u190_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u190_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u190_s7_p1_opt1_1", "faks / faksimile", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u190_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "栏",
        targetPinyin = "lán",
        targetTranslation = "kolom / pagar pembatas",
        correctAnswer = "kolom / pagar pembatas",
        audioToSpeak = "栏",
        pictureOptions = listOf(
            PictureOption("u190_s7_p1_opt2_1", "kolom / pagar pembatas", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u190_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u190_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u190_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u190_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s7_p1_m3_1", "传真", "chuánzhēn", "faks / faksimile"),
            MatchPairItem("u190_s7_p1_m3_2", "栏", "lán", "kolom / pagar pembatas")
        )
    ),

    Exercise(
        id = "u190_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "faks / faksimile",
        sentenceWithBlank = "传真 (________)",
        targetHanzi = "传真",
        targetPinyin = "chuánzhēn",
        correctAnswer = "chuanzhen",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "z", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "传真"
    ),

    Exercise(
        id = "u190_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kolom / pagar pembatas",
        sentenceWithBlank = "栏 (________)",
        targetHanzi = "栏",
        targetPinyin = "lán",
        correctAnswer = "lan",
        keyboardKeys = listOf("l", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "m"),
        audioToSpeak = "栏"
    ),

    Exercise(
        id = "u190_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这 份 合同 发 传真 给 客户",
        targetPinyin = "Qǐng bǎ zhè fèn hétong fā chuánzhēn gěi kèhù",
        targetTranslation = "Tolong kirimkan kontrak ini lewat faks ke klien.",
        correctAnswer = "Tolong kirimkan kontrak ini lewat faks ke klien.",
        audioToSpeak = "请把这份合同发传真给客户",
        options = listOf(
            "Tolong kirimkan kontrak ini lewat faks ke klien.",
            "Dia meminjamkan buku kesayangannya kepadaku.",
            "Ini tidak diragukan lagi adalah keputusan yang tepat.",
            "Saya sama sekali tidak punya ingatan tentang hal ini."
        )
    ),

    Exercise(
        id = "u190_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 在 备注 栏 里 填写 电话 号码",
        targetPinyin = "Qǐng zài bèizhù lán lǐ tiánxiě diànhuà hàomǎ",
        targetTranslation = "Tolong isi nomor telepon di kolom catatan.",
        correctAnswer = "Tolong isi nomor telepon di kolom catatan.",
        illustrationRes = 0,
        audioToSpeak = "请在备注栏里填写电话号码",
        options = listOf(
            "Tolong isi nomor telepon di kolom catatan.",
            "Tarik napas dalam lalu tutup mata perlahan.",
            "Tolong kirimkan kontrak ini lewat faks ke klien.",
            "Mesin faks kantor sudah diperbaiki."
        )
    ),

    Exercise(
        id = "u190_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong kirimkan kontrak ini lewat faks ke klien.",
        targetHanzi = "请 把 这 份 合同 发 传真 给 客户",
        targetPinyin = "Qǐng bǎ zhè fèn hétong fā chuánzhēn gěi kèhù",
        wordChips = listOf("客户:kèhù", "份:fèn", "这:zhè", "发:fā", "请:Qǐng", "传真:chuánzhēn", "给:gěi", "把:bǎ", "合同:hétong"),
        correctAnswer = "请,把,这,份,合同,发,传真,给,客户",
        illustrationRes = 0,
        audioToSpeak = "请把这份合同发传真给客户"
    ),

    Exercise(
        id = "u190_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong isi nomor telepon di kolom catatan.",
        targetHanzi = "请 在 备注 栏 里 填写 电话 号码",
        targetPinyin = "Qǐng zài bèizhù lán lǐ tiánxiě diànhuà hàomǎ",
        wordChips = listOf("里:lǐ", "号码:hàomǎ", "填写:tiánxiě", "备注:bèizhù", "电话:diànhuà", "栏:lán", "请:Qǐng", "在:zài"),
        correctAnswer = "请,在,备注,栏,里,填写,电话,号码",
        audioToSpeak = "请在备注栏里填写电话号码"
    )
)

val bab190Stage7Part2Exercises = listOf(
    Exercise(
        id = "u190_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "栏",
        targetPinyin = "lán",
        targetTranslation = "kolom / pagar pembatas",
        correctAnswer = "kolom / pagar pembatas",
        audioToSpeak = "栏",
        pictureOptions = listOf(
            PictureOption("u190_s7_p2_opt1_1", "kolom / pagar pembatas", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u190_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u190_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u190_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u190_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传真",
        targetPinyin = "chuánzhēn",
        targetTranslation = "faks / faksimile",
        correctAnswer = "faks / faksimile",
        audioToSpeak = "传真",
        pictureOptions = listOf(
            PictureOption("u190_s7_p2_q2_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u190_s7_p2_q2_pc1_opt2", "faks / faksimile", "", R.drawable.art_digi_internet, true),
            PictureOption("u190_s7_p2_q2_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u190_s7_p2_q2_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u190_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s7_p2_m2_1", "传真", "chuánzhēn", "faks / faksimile"),
            MatchPairItem("u190_s7_p2_m2_2", "栏", "lán", "kolom / pagar pembatas")
        )
    ),

    Exercise(
        id = "u190_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kolom / pagar pembatas",
        sentenceWithBlank = "栏 (________)",
        targetHanzi = "栏",
        targetPinyin = "lán",
        correctAnswer = "lan",
        keyboardKeys = listOf("l", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "m"),
        audioToSpeak = "栏"
    ),

    Exercise(
        id = "u190_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办公室 的 传真 机 已经 修好 了",
        targetPinyin = "Bàngōngshì de chuánzhēn jī yǐjīng xiūhǎo le",
        targetTranslation = "Mesin faks kantor sudah diperbaiki.",
        correctAnswer = "Mesin faks kantor sudah diperbaiki.",
        audioToSpeak = "办公室的传真机已经修好了",
        options = listOf(
            "Mesin faks kantor sudah diperbaiki.",
            "Ini tidak diragukan lagi adalah keputusan yang tepat.",
            "Saya sama sekali tidak punya ingatan tentang hal ini.",
            "Makan mie atau nasi buatku tidak masalah."
        )
    ),

    Exercise(
        id = "u190_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 每天 都 看 报纸 的 体育 栏",
        targetPinyin = "Wǒ měitiān dōu kàn bàozhǐ de tǐyù lán",
        targetTranslation = "Saya setiap hari membaca kolom olahraga di koran.",
        correctAnswer = "Saya setiap hari membaca kolom olahraga di koran.",
        illustrationRes = 0,
        audioToSpeak = "我每天都看报纸的体育栏",
        options = listOf(
            "Saya setiap hari membaca kolom olahraga di koran.",
            "Tolong kirimkan kontrak ini lewat faks ke klien.",
            "Tolong isi nomor telepon di kolom catatan.",
            "Mesin faks kantor sudah diperbaiki."
        )
    ),

    Exercise(
        id = "u190_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mesin faks kantor sudah diperbaiki.",
        targetHanzi = "办公室 的 传真 机 已经 修好 了",
        targetPinyin = "Bàngōngshì de chuánzhēn jī yǐjīng xiūhǎo le",
        wordChips = listOf("机:jī", "已经:yǐjīng", "办公室:Bàngōngshì", "传真:chuánzhēn", "了:le", "修好:xiūhǎo", "的:de"),
        correctAnswer = "办公室,的,传真,机,已经,修好,了",
        illustrationRes = 0,
        audioToSpeak = "办公室的传真机已经修好了"
    ),

    Exercise(
        id = "u190_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya setiap hari membaca kolom olahraga di koran.",
        targetHanzi = "我 每天 都 看 报纸 的 体育 栏",
        targetPinyin = "Wǒ měitiān dōu kàn bàozhǐ de tǐyù lán",
        wordChips = listOf("都:dōu", "体育:tǐyù", "报纸:bàozhǐ", "的:de", "我:Wǒ", "每天:měitiān", "看:kàn", "栏:lán"),
        correctAnswer = "我,每天,都,看,报纸,的,体育,栏",
        audioToSpeak = "我每天都看报纸的体育栏"
    )
)
