package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 256 - Stage 6: Guru/Suhu, Desain Gaya & Larut Malam
 * Kosakata: 师父 (shīfu), 造型 (zàoxíng), 深夜 (shēnyè)
 */

val bab256Stage6Part1Exercises = listOf(
    Exercise(
        id = "u256_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他跟着师父学了五年传统木雕手艺",
        targetPinyin = "Tā gēnzhe shīfu xuéle wǔnián chuántǒng mùdiāo shǒuyì",
        targetTranslation = "Dia belajar kerajinan ukir kayu tradisional lima tahun dari gurunya.",
        dialogueSpeakerText = "这座新博物馆的建筑造型非常独特",
        dialogueSpeakerPinyin = "Zhèzuò xīn bówùguǎn de jiànzhù zàoxíng fēicháng dútè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("手艺:shǒuyì", "师父:shīfu", "跟着:gēnzhe", "木雕:mùdiāo", "传统:chuántǒng", "五年:wǔnián", "学了:xuéle", "他:Tā"),
        correctAnswer = "他,跟着,师父,学了,五年,传统,木雕,手艺",
        audioToSpeak = "他跟着师父学了五年传统木雕手艺。"
    ),
    Exercise(
        id = "u256_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座新博物馆的建筑造型非常独特",
        targetPinyin = "Zhèzuò xīn bówùguǎn de jiànzhù zàoxíng fēicháng dútè",
        targetTranslation = "Desain bentuk arsitektur museum baru ini sangat unik.",
        dialogueSpeakerText = "他跟着师父学了五年传统木雕手艺",
        dialogueSpeakerPinyin = "Tā gēnzhe shīfu xuéle wǔnián chuántǒng mùdiāo shǒuyì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("新:xīn", "博物馆:bówùguǎn", "造型:zàoxíng", "独特:dútè", "建筑:jiànzhù", "的:de", "这座:Zhèzuò", "非常:fēicháng"),
        correctAnswer = "这座,新,博物馆,的,建筑,造型,非常,独特",
        audioToSpeak = "这座新博物馆的建筑造型非常独特。"
    ),
    Exercise(
        id = "u256_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他跟着师父学了五年传统木雕手艺",
        targetPinyin = "Tā gēnzhe shīfu xuéle wǔnián chuántǒng mùdiāo shǒuyì",
        targetTranslation = "Dia belajar kerajinan ukir kayu tradisional lima tahun dari gurunya.",
        sentenceWithBlank = "____ 跟着 师父 学了 五年 传统 木雕 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "手艺:shǒuyì", "师父:shīfu", "跟着:gēnzhe"),
        correctAnswer = "他,手艺",
        audioToSpeak = "他跟着师父学了五年传统木雕手艺。"
    ),
    Exercise(
        id = "u256_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座新博物馆的建筑造型非常独特",
        targetPinyin = "Zhèzuò xīn bówùguǎn de jiànzhù zàoxíng fēicháng dútè",
        targetTranslation = "Desain bentuk arsitektur museum baru ini sangat unik.",
        sentenceWithBlank = "____ 新 博物馆 的 建筑 造型 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "独特:dútè", "新:xīn", "博物馆:bówùguǎn"),
        correctAnswer = "这座,独特",
        audioToSpeak = "这座新博物馆的建筑造型非常独特。"
    ),
    Exercise(
        id = "u256_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "师父",
        targetPinyin = "shīfu",
        targetTranslation = "guru seni/bela diri / suhu",
        correctAnswer = "guru seni/bela diri / suhu",
        audioToSpeak = "师父",
        pictureOptions = listOf(
            PictureOption("u256_s6_p1_p1_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u256_s6_p1_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u256_s6_p1_p1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u256_s6_p1_p1_1", "guru seni/bela diri / suhu", "", R.drawable.art_person_guru, true)
        )
    ),
    Exercise(
        id = "u256_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "造型",
        targetPinyin = "zàoxíng",
        targetTranslation = "desain bentuk / gaya",
        correctAnswer = "desain bentuk / gaya",
        audioToSpeak = "造型",
        pictureOptions = listOf(
            PictureOption("u256_s6_p1_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u256_s6_p1_p2_4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u256_s6_p1_p2_1", "desain bentuk / gaya", "", R.drawable.art_hobby_painting, true),
            PictureOption("u256_s6_p1_p2_3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u256_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s6_p1_q3_pc1_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u256_s6_p1_q3_pc1_opt2", "gelar akademik", "", R.drawable.art_edu_school, true),
            PictureOption("u256_s6_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u256_s6_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u256_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s6_p1_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u256_s6_p1_q3_pc2_opt2", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s6_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u256_s6_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u256_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s6_p1_q3_1", "师父", "shīfu", "guru seni/bela diri / suhu"),
            MatchPairItem("u256_s6_p1_q3_2", "造型", "zàoxíng", "desain bentuk / gaya"),
            MatchPairItem("u256_s6_p1_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s6_p1_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "guru seni/bela diri / suhu",
        sentenceWithBlank = "师父 (________)",
        targetHanzi = "师父",
        targetPinyin = "shīfu",
        correctAnswer = "shifu",
        keyboardKeys = listOf("s", "h", "i", "f", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "师父"
    ),
    Exercise(
        id = "u256_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "desain bentuk / gaya",
        sentenceWithBlank = "造型 (________)",
        targetHanzi = "造型",
        targetPinyin = "zàoxíng",
        correctAnswer = "zaoxing",
        keyboardKeys = listOf("z", "a", "o", "x", "i", "n", "g", "e", "u", "b", "d", "h"),
        audioToSpeak = "造型"
    ),
    Exercise(
        id = "u256_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 跟着 师父 学了 五年 传统 木雕 手艺",
        targetPinyin = "Tā gēnzhe shīfu xuéle wǔnián chuántǒng mùdiāo shǒuyì",
        targetTranslation = "Dia belajar kerajinan ukir kayu tradisional lima tahun dari gurunya.",
        options = listOf(
            "Dia belajar kerajinan ukir kayu tradisional lima tahun dari gurunya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia belajar kerajinan ukir kayu tradisional lima tahun dari gurunya.",
        audioToSpeak = "他跟着师父学了五年传统木雕手艺。"
    ),
    Exercise(
        id = "u256_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 新 博物馆 的 建筑 造型 非常 独特",
        targetPinyin = "Zhèzuò xīn bówùguǎn de jiànzhù zàoxíng fēicháng dútè",
        targetTranslation = "Desain bentuk arsitektur museum baru ini sangat unik.",
        options = listOf(
            "Desain bentuk arsitektur museum baru ini sangat unik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Desain bentuk arsitektur museum baru ini sangat unik.",
        audioToSpeak = "这座新博物馆的建筑造型非常独特。"
    ),
    Exercise(
        id = "u256_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 跟着 师父 学了 五年 传统 木雕 手艺",
        targetPinyin = "Tā gēnzhe shīfu xuéle wǔnián chuántǒng mùdiāo shǒuyì",
        targetTranslation = "Dia belajar kerajinan ukir kayu tradisional lima tahun dari gurunya.",
        sentenceWithBlank = "Arti dari 「师父」 adalah ________.",
        options = listOf("guru seni", "gelar akademik", "melanjutkan studi", "dosen pembimbing"),
        correctAnswer = "guru seni",
        audioToSpeak = "他跟着师父学了五年传统木雕手艺。"
    ),
    Exercise(
        id = "u256_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia belajar kerajinan ukir kayu tradisional lima tahun dari gurunya.",
        targetHanzi = "他 跟着 师父 学了 五年 传统 木雕 手艺",
        targetPinyin = "Tā gēnzhe shīfu xuéle wǔnián chuántǒng mùdiāo shǒuyì",
        wordChips = listOf("手艺:shǒuyì", "师父:shīfu", "跟着:gēnzhe", "木雕:mùdiāo", "传统:chuántǒng", "五年:wǔnián", "学了:xuéle", "他:Tā"),
        correctAnswer = "他,跟着,师父,学了,五年,传统,木雕,手艺",
        illustrationRes = 0,
        audioToSpeak = "他跟着师父学了五年传统木雕手艺。"
    ),
    Exercise(
        id = "u256_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Desain bentuk arsitektur museum baru ini sangat unik.",
        targetHanzi = "这座 新 博物馆 的 建筑 造型 非常 独特",
        targetPinyin = "Zhèzuò xīn bówùguǎn de jiànzhù zàoxíng fēicháng dútè",
        wordChips = listOf("新:xīn", "博物馆:bówùguǎn", "造型:zàoxíng", "独特:dútè", "建筑:jiànzhù", "的:de", "这座:Zhèzuò", "非常:fēicháng"),
        correctAnswer = "这座,新,博物馆,的,建筑,造型,非常,独特",
        audioToSpeak = "这座新博物馆的建筑造型非常独特。"
    )
)

val bab256Stage6Part2Exercises = listOf(
    Exercise(
        id = "u256_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "造型",
        targetPinyin = "zàoxíng",
        targetTranslation = "desain bentuk / gaya",
        correctAnswer = "desain bentuk / gaya",
        audioToSpeak = "造型",
        pictureOptions = listOf(
            PictureOption("u256_s6_p2_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u256_s6_p2_p1_4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u256_s6_p2_p1_1", "desain bentuk / gaya", "", R.drawable.art_hobby_painting, true),
            PictureOption("u256_s6_p2_p1_3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u256_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深夜",
        targetPinyin = "shēnyè",
        targetTranslation = "larut malam",
        correctAnswer = "larut malam",
        audioToSpeak = "深夜",
        pictureOptions = listOf(
            PictureOption("u256_s6_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u256_s6_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u256_s6_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u256_s6_p2_p2_1", "larut malam", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u256_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s6_p2_q3_pc1_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u256_s6_p2_q3_pc1_opt2", "gelar akademik", "", R.drawable.art_edu_school, true),
            PictureOption("u256_s6_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u256_s6_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u256_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s6_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u256_s6_p2_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u256_s6_p2_q3_pc2_opt1", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s6_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u256_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s6_p2_q3_1", "造型", "zàoxíng", "desain bentuk / gaya"),
            MatchPairItem("u256_s6_p2_q3_2", "深夜", "shēnyè", "larut malam"),
            MatchPairItem("u256_s6_p2_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s6_p2_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "desain bentuk / gaya",
        sentenceWithBlank = "造型 (________)",
        targetHanzi = "造型",
        targetPinyin = "zàoxíng",
        correctAnswer = "zaoxing",
        keyboardKeys = listOf("z", "a", "o", "x", "i", "n", "g", "e", "u", "b", "d", "h"),
        audioToSpeak = "造型"
    ),
    Exercise(
        id = "u256_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "larut malam",
        sentenceWithBlank = "深夜 (________)",
        targetHanzi = "深夜",
        targetPinyin = "shēnyè",
        correctAnswer = "shenye",
        keyboardKeys = listOf("s", "h", "e", "n", "y", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "深夜"
    ),
    Exercise(
        id = "u256_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "已经 深夜 了 大家 都 早点 休息 吧",
        targetPinyin = "Yǐjīng shēnyè le dàjiā dōu zǎodiǎn xiūxi ba",
        targetTranslation = "Sudah larut malam, ayo semua segera beristirahat.",
        options = listOf(
            "Sudah larut malam, ayo semua segera beristirahat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudah larut malam, ayo semua segera beristirahat.",
        audioToSpeak = "已经深夜了大家都早点休息吧。"
    ),
    Exercise(
        id = "u256_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "甜品店 的 小熊 造型 蛋糕 特别 可爱",
        targetPinyin = "Tiánpǐndiàn de xiǎoxióng zàoxíng dàngāo tèbié kě'ài",
        targetTranslation = "Kue berbentuk beruang kecil di toko kue itu sangat lucu.",
        options = listOf(
            "Kue berbentuk beruang kecil di toko kue itu sangat lucu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kue berbentuk beruang kecil di toko kue itu sangat lucu.",
        audioToSpeak = "甜品店的小熊造型蛋糕特别可爱。"
    ),
    Exercise(
        id = "u256_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "已经 深夜 了 大家 都 早点 休息 吧",
        targetPinyin = "Yǐjīng shēnyè le dàjiā dōu zǎodiǎn xiūxi ba",
        targetTranslation = "Sudah larut malam, ayo semua segera beristirahat.",
        sentenceWithBlank = "Arti dari 「造型」 adalah ________.",
        options = listOf("dosen pembimbing", "melanjutkan studi", "desain bentuk", "gelar akademik"),
        correctAnswer = "desain bentuk",
        audioToSpeak = "已经深夜了大家都早点休息吧。"
    ),
    Exercise(
        id = "u256_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudah larut malam, ayo semua segera beristirahat.",
        targetHanzi = "已经 深夜 了 大家 都 早点 休息 吧",
        targetPinyin = "Yǐjīng shēnyè le dàjiā dōu zǎodiǎn xiūxi ba",
        wordChips = listOf("早点:zǎodiǎn", "已经:Yǐjīng", "休息:xiūxi", "大家:dàjiā", "了:le", "深夜:shēnyè", "吧:ba", "都:dōu"),
        correctAnswer = "已经,深夜,了,大家,都,早点,休息,吧",
        illustrationRes = 0,
        audioToSpeak = "已经深夜了大家都早点休息吧。"
    ),
    Exercise(
        id = "u256_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kue berbentuk beruang kecil di toko kue itu sangat lucu.",
        targetHanzi = "甜品店 的 小熊 造型 蛋糕 特别 可爱",
        targetPinyin = "Tiánpǐndiàn de xiǎoxióng zàoxíng dàngāo tèbié kě'ài",
        wordChips = listOf("小熊:xiǎoxióng", "特别:tèbié", "的:de", "可爱:kě'ài", "蛋糕:dàngāo", "造型:zàoxíng", "甜品店:Tiánpǐndiàn"),
        correctAnswer = "甜品店,的,小熊,造型,蛋糕,特别,可爱",
        audioToSpeak = "甜品店的小熊造型蛋糕特别可爱。"
    )
)
