package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 260 - Stage 4: Panjang Pendek, Panjang Umur & Sangat Lama
 * Kosakata: 长短 (chángduǎn), 长寿 (chángshòu), 漫长 (màncháng)
 */

val bab260Stage4Part1Exercises = listOf(
    Exercise(
        id = "u260_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条裤子的长短刚好不需要修改",
        targetPinyin = "Zhètiáo kùzi de chángduǎn gānghǎo bùxūyào xiūgǎi",
        targetTranslation = "Panjang celana ini pas sekali, tidak perlu dipotong.",
        dialogueSpeakerText = "保持乐观心态和规律饮食有助于长寿",
        dialogueSpeakerPinyin = "Bǎochí lèguān xīntài hé guīlǜ yǐnshí yǒuzhùyú chángshòu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这条:Zhètiáo", "不需要:bùxūyào", "修改:xiūgǎi", "的:de", "裤子:kùzi", "刚好:gānghǎo", "长短:chángduǎn"),
        correctAnswer = "这条,裤子,的,长短,刚好,不需要,修改",
        audioToSpeak = "这条裤子的长短刚好不需要修改。"
    ),
    Exercise(
        id = "u260_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "保持乐观心态和规律饮食有助于长寿",
        targetPinyin = "Bǎochí lèguān xīntài hé guīlǜ yǐnshí yǒuzhùyú chángshòu",
        targetTranslation = "Menjaga pikiran optimis dan makan teratur membantu panjang umur.",
        dialogueSpeakerText = "这条裤子的长短刚好不需要修改",
        dialogueSpeakerPinyin = "Zhètiáo kùzi de chángduǎn gānghǎo bùxūyào xiūgǎi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("和:hé", "长寿:chángshòu", "心态:xīntài", "有助于:yǒuzhùyú", "规律:guīlǜ", "保持:Bǎochí", "饮食:yǐnshí", "乐观:lèguān"),
        correctAnswer = "保持,乐观,心态,和,规律,饮食,有助于,长寿",
        audioToSpeak = "保持乐观心态和规律饮食有助于长寿。"
    ),
    Exercise(
        id = "u260_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条裤子的长短刚好不需要修改",
        targetPinyin = "Zhètiáo kùzi de chángduǎn gānghǎo bùxūyào xiūgǎi",
        targetTranslation = "Panjang celana ini pas sekali, tidak perlu dipotong.",
        sentenceWithBlank = "____ 裤子 的 长短 刚好 不需要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "修改:xiūgǎi", "不需要:bùxūyào", "的:de"),
        correctAnswer = "这条,修改",
        audioToSpeak = "这条裤子的长短刚好不需要修改。"
    ),
    Exercise(
        id = "u260_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "保持乐观心态和规律饮食有助于长寿",
        targetPinyin = "Bǎochí lèguān xīntài hé guīlǜ yǐnshí yǒuzhùyú chángshòu",
        targetTranslation = "Menjaga pikiran optimis dan makan teratur membantu panjang umur.",
        sentenceWithBlank = "____ 乐观 心态 和 规律 饮食 有助于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("保持:Bǎochí", "长寿:chángshòu", "和:hé", "心态:xīntài"),
        correctAnswer = "保持,长寿",
        audioToSpeak = "保持乐观心态和规律饮食有助于长寿。"
    ),
    Exercise(
        id = "u260_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长短",
        targetPinyin = "chángduǎn",
        targetTranslation = "panjang pendeknya",
        correctAnswer = "panjang pendeknya",
        audioToSpeak = "长短",
        pictureOptions = listOf(
            PictureOption("u260_s4_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u260_s4_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u260_s4_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u260_s4_p1_p1_1", "panjang pendeknya", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u260_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长寿",
        targetPinyin = "chángshòu",
        targetTranslation = "panjang umur",
        correctAnswer = "panjang umur",
        audioToSpeak = "长寿",
        pictureOptions = listOf(
            PictureOption("u260_s4_p1_p2_1", "panjang umur", "", R.drawable.art_med_healthy, true),
            PictureOption("u260_s4_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u260_s4_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u260_s4_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u260_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s4_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u260_s4_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u260_s4_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u260_s4_p1_q3_pc1_opt1", "peradaban / beradab", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u260_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s4_p1_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u260_s4_p1_q3_pc2_opt1", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s4_p1_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u260_s4_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u260_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s4_p1_q3_1", "长短", "chángduǎn", "panjang pendeknya"),
            MatchPairItem("u260_s4_p1_q3_2", "长寿", "chángshòu", "panjang umur"),
            MatchPairItem("u260_s4_p1_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s4_p1_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panjang pendeknya",
        sentenceWithBlank = "长短 (________)",
        targetHanzi = "长短",
        targetPinyin = "chángduǎn",
        correctAnswer = "changduan",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "d", "u", "e", "i", "o", "b", "j"),
        audioToSpeak = "长短"
    ),
    Exercise(
        id = "u260_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panjang umur",
        sentenceWithBlank = "长寿 (________)",
        targetHanzi = "长寿",
        targetPinyin = "chángshòu",
        correctAnswer = "changshou",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "s", "o", "u", "e", "i", "b", "d"),
        audioToSpeak = "长寿"
    ),
    Exercise(
        id = "u260_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 裤子 的 长短 刚好 不需要 修改",
        targetPinyin = "Zhètiáo kùzi de chángduǎn gānghǎo bùxūyào xiūgǎi",
        targetTranslation = "Panjang celana ini pas sekali, tidak perlu dipotong.",
        options = listOf(
            "Panjang celana ini pas sekali, tidak perlu dipotong.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Panjang celana ini pas sekali, tidak perlu dipotong.",
        audioToSpeak = "这条裤子的长短刚好不需要修改。"
    ),
    Exercise(
        id = "u260_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 乐观 心态 和 规律 饮食 有助于 长寿",
        targetPinyin = "Bǎochí lèguān xīntài hé guīlǜ yǐnshí yǒuzhùyú chángshòu",
        targetTranslation = "Menjaga pikiran optimis dan makan teratur membantu panjang umur.",
        options = listOf(
            "Menjaga pikiran optimis dan makan teratur membantu panjang umur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjaga pikiran optimis dan makan teratur membantu panjang umur.",
        audioToSpeak = "保持乐观心态和规律饮食有助于长寿。"
    ),
    Exercise(
        id = "u260_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这条 裤子 的 长短 刚好 不需要 修改",
        targetPinyin = "Zhètiáo kùzi de chángduǎn gānghǎo bùxūyào xiūgǎi",
        targetTranslation = "Panjang celana ini pas sekali, tidak perlu dipotong.",
        sentenceWithBlank = "Arti dari 「长短」 adalah ________.",
        options = listOf("peradaban", "benda cagar budaya", "panjang pendeknya", "situs bersejarah"),
        correctAnswer = "panjang pendeknya",
        audioToSpeak = "这条裤子的长短刚好不需要修改。"
    ),
    Exercise(
        id = "u260_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Panjang celana ini pas sekali, tidak perlu dipotong.",
        targetHanzi = "这条 裤子 的 长短 刚好 不需要 修改",
        targetPinyin = "Zhètiáo kùzi de chángduǎn gānghǎo bùxūyào xiūgǎi",
        wordChips = listOf("这条:Zhètiáo", "不需要:bùxūyào", "修改:xiūgǎi", "的:de", "裤子:kùzi", "刚好:gānghǎo", "长短:chángduǎn"),
        correctAnswer = "这条,裤子,的,长短,刚好,不需要,修改",
        illustrationRes = 0,
        audioToSpeak = "这条裤子的长短刚好不需要修改。"
    ),
    Exercise(
        id = "u260_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menjaga pikiran optimis dan makan teratur membantu panjang umur.",
        targetHanzi = "保持 乐观 心态 和 规律 饮食 有助于 长寿",
        targetPinyin = "Bǎochí lèguān xīntài hé guīlǜ yǐnshí yǒuzhùyú chángshòu",
        wordChips = listOf("和:hé", "长寿:chángshòu", "心态:xīntài", "有助于:yǒuzhùyú", "规律:guīlǜ", "保持:Bǎochí", "饮食:yǐnshí", "乐观:lèguān"),
        correctAnswer = "保持,乐观,心态,和,规律,饮食,有助于,长寿",
        audioToSpeak = "保持乐观心态和规律饮食有助于长寿。"
    )
)

val bab260Stage4Part2Exercises = listOf(
    Exercise(
        id = "u260_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长寿",
        targetPinyin = "chángshòu",
        targetTranslation = "panjang umur",
        correctAnswer = "panjang umur",
        audioToSpeak = "长寿",
        pictureOptions = listOf(
            PictureOption("u260_s4_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u260_s4_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u260_s4_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u260_s4_p2_p1_1", "panjang umur", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u260_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫长",
        targetPinyin = "màncháng",
        targetTranslation = "sangat panjang / lama",
        correctAnswer = "sangat panjang / lama",
        audioToSpeak = "漫长",
        pictureOptions = listOf(
            PictureOption("u260_s4_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u260_s4_p2_p2_1", "sangat panjang / lama", "", R.drawable.art_time_clock, true),
            PictureOption("u260_s4_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u260_s4_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u260_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s4_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u260_s4_p2_q3_pc1_opt4", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s4_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u260_s4_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u260_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s4_p2_q3_pc2_opt3", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s4_p2_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u260_s4_p2_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u260_s4_p2_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u260_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s4_p2_q3_1", "长寿", "chángshòu", "panjang umur"),
            MatchPairItem("u260_s4_p2_q3_2", "漫长", "màncháng", "sangat panjang / lama"),
            MatchPairItem("u260_s4_p2_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s4_p2_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panjang umur",
        sentenceWithBlank = "长寿 (________)",
        targetHanzi = "长寿",
        targetPinyin = "chángshòu",
        correctAnswer = "changshou",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "s", "o", "u", "e", "i", "b", "d"),
        audioToSpeak = "长寿"
    ),
    Exercise(
        id = "u260_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat panjang / lama",
        sentenceWithBlank = "漫长 (________)",
        targetHanzi = "漫长",
        targetPinyin = "màncháng",
        correctAnswer = "manchang",
        keyboardKeys = listOf("m", "a", "n", "c", "h", "g", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "漫长"
    ),
    Exercise(
        id = "u260_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 漫长 的 冬天 春天 终于 来了",
        targetPinyin = "Jīngguò màncháng de dōngtiān chūntiān zhōngyú láile",
        targetTranslation = "Setelah musim dingin yang panjang, musim semi akhirnya tiba.",
        options = listOf(
            "Setelah musim dingin yang panjang, musim semi akhirnya tiba.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah musim dingin yang panjang, musim semi akhirnya tiba.",
        audioToSpeak = "经过漫长的冬天春天终于来了。"
    ),
    Exercise(
        id = "u260_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "生日 吃 一碗 长寿面 是 传统 习俗",
        targetPinyin = "Shēngrì chī yìwǎn chángshòumiàn shì chuántǒng xísú",
        targetTranslation = "Makan semangkuk mi panjang umur saat ulang tahun adalah tradisi.",
        options = listOf(
            "Makan semangkuk mi panjang umur saat ulang tahun adalah tradisi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Makan semangkuk mi panjang umur saat ulang tahun adalah tradisi.",
        audioToSpeak = "生日吃一碗长寿面是传统习俗。"
    ),
    Exercise(
        id = "u260_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 漫长 的 冬天 春天 终于 来了",
        targetPinyin = "Jīngguò màncháng de dōngtiān chūntiān zhōngyú láile",
        targetTranslation = "Setelah musim dingin yang panjang, musim semi akhirnya tiba.",
        sentenceWithBlank = "Arti dari 「长寿」 adalah ________.",
        options = listOf("peradaban", "benda cagar budaya", "panjang umur", "situs bersejarah"),
        correctAnswer = "panjang umur",
        audioToSpeak = "经过漫长的冬天春天终于来了。"
    ),
    Exercise(
        id = "u260_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah musim dingin yang panjang, musim semi akhirnya tiba.",
        targetHanzi = "经过 漫长 的 冬天 春天 终于 来了",
        targetPinyin = "Jīngguò màncháng de dōngtiān chūntiān zhōngyú láile",
        wordChips = listOf("来了:láile", "经过:Jīngguò", "冬天:dōngtiān", "漫长:màncháng", "春天:chūntiān", "终于:zhōngyú", "的:de"),
        correctAnswer = "经过,漫长,的,冬天,春天,终于,来了",
        illustrationRes = 0,
        audioToSpeak = "经过漫长的冬天春天终于来了。"
    ),
    Exercise(
        id = "u260_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Makan semangkuk mi panjang umur saat ulang tahun adalah tradisi.",
        targetHanzi = "生日 吃 一碗 长寿面 是 传统 习俗",
        targetPinyin = "Shēngrì chī yìwǎn chángshòumiàn shì chuántǒng xísú",
        wordChips = listOf("一碗:yìwǎn", "长寿面:chángshòumiàn", "习俗:xísú", "是:shì", "传统:chuántǒng", "吃:chī", "生日:Shēngrì"),
        correctAnswer = "生日,吃,一碗,长寿面,是,传统,习俗",
        audioToSpeak = "生日吃一碗长寿面是传统习俗。"
    )
)
