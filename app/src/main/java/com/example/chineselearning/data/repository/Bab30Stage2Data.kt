package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 30 - Stage 2: Pekan, Cerah & Mendung
 * Kosakata: 周 (zhōu), 晴 (qíng), 阴 (yīn)
 */

val bab30Stage2Part1Exercises = listOf(
    Exercise(
        id = "u30_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下周我有空",
        targetPinyin = "Xià zhōu wǒ yǒu kòng",
        targetTranslation = "Pekan depan saya ada waktu luang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("空:kòng", "下:Xià", "我:wǒ", "周:zhōu", "有:yǒu"),
        correctAnswer = "下,周,我,有,空",
        audioToSpeak = "下周我有空。"
    ),
    Exercise(
        id = "u30_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天晴天很暖和",
        targetPinyin = "Jīntiān qíng tiān hěn nuǎnhuo",
        targetTranslation = "Hari ini cerah dan sangat hangat.",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:Jīntiān", "天:tiān", "很:hěn", "暖和:nuǎnhuo", "晴:qíng"),
        correctAnswer = "今天,晴,天,很,暖和",
        audioToSpeak = "今天晴天很暖和。"
    ),
    Exercise(
        id = "u30_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下周我有空",
        targetPinyin = "Xià zhōu wǒ yǒu kòng",
        targetTranslation = "Pekan depan saya ada waktu luang.",
        sentenceWithBlank = "____ 周 我 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下:Xià", "空:kòng", "我:wǒ", "周:zhōu"),
        correctAnswer = "下,空",
        audioToSpeak = "下周我有空。"
    ),
    Exercise(
        id = "u30_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天晴天很暖和",
        targetPinyin = "Jīntiān qíng tiān hěn nuǎnhuo",
        targetTranslation = "Hari ini cerah dan sangat hangat.",
        sentenceWithBlank = "____ 晴 天 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "暖和:nuǎnhuo", "天:tiān", "很:hěn"),
        correctAnswer = "今天,暖和",
        audioToSpeak = "今天晴天很暖和。"
    ),
    Exercise(
        id = "u30_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周",
        targetPinyin = "zhōu",
        targetTranslation = "pekan / minggu",
        correctAnswer = "pekan / minggu",
        audioToSpeak = "周",
        pictureOptions = listOf(
            PictureOption("u30_s2_p1_p1_1", "pekan / minggu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u30_s2_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u30_s2_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u30_s2_p1_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u30_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晴",
        targetPinyin = "qíng",
        targetTranslation = "cerah",
        correctAnswer = "cerah",
        audioToSpeak = "晴",
        pictureOptions = listOf(
            PictureOption("u30_s2_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u30_s2_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u30_s2_p1_p2_1", "cerah", "", R.drawable.art_weather_sunny, true),
            PictureOption("u30_s2_p1_p2_3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u30_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s2_p1_q3_pc1_opt2", "sepuluh ribu", "", R.drawable.art_num_digits, true),
            PictureOption("u30_s2_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u30_s2_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u30_s2_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u30_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s2_p1_q3_pc2_opt1", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true),
            PictureOption("u30_s2_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u30_s2_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u30_s2_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u30_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s2_p1_q3_1", "周", "zhōu", "pekan / minggu"),
            MatchPairItem("u30_s2_p1_q3_2", "晴", "qíng", "cerah"),
            MatchPairItem("u30_s2_p1_q3_3", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s2_p1_q3_4", "商场", "shāngchǎng", "mal / pusat perbelanjaan")
        )
    ),
    Exercise(
        id = "u30_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pekan / minggu",
        sentenceWithBlank = "周 (________)",
        targetHanzi = "周",
        targetPinyin = "zhōu",
        correctAnswer = "zhou",
        keyboardKeys = listOf("z", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "周"
    ),
    Exercise(
        id = "u30_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerah",
        sentenceWithBlank = "晴 (________)",
        targetHanzi = "晴",
        targetPinyin = "qíng",
        correctAnswer = "qing",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "晴"
    ),
    Exercise(
        id = "u30_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下 周 我 有 空",
        targetPinyin = "Xià zhōu wǒ yǒu kòng",
        targetTranslation = "Pekan depan saya ada waktu luang.",
        options = listOf(
            "Pekan depan saya ada waktu luang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pekan depan saya ada waktu luang.",
        audioToSpeak = "下周我有空。"
    ),
    Exercise(
        id = "u30_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 晴 天 很 暖和",
        targetPinyin = "Jīntiān qíng tiān hěn nuǎnhuo",
        targetTranslation = "Hari ini cerah dan sangat hangat.",
        options = listOf(
            "Hari ini cerah dan sangat hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini cerah dan sangat hangat.",
        audioToSpeak = "今天晴天很暖和。"
    ),
    Exercise(
        id = "u30_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下 周 我 有 空",
        targetPinyin = "Xià zhōu wǒ yǒu kòng",
        targetTranslation = "Pekan depan saya ada waktu luang.",
        sentenceWithBlank = "________ depan saya ada waktu luang.",
        options = listOf("cerah", "sepuluh ribu", "pekan", "mal"),
        correctAnswer = "pekan",
        audioToSpeak = "下周我有空。"
    ),
    Exercise(
        id = "u30_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekan depan saya ada waktu luang.",
        targetHanzi = "下 周 我 有 空",
        targetPinyin = "Xià zhōu wǒ yǒu kòng",
        wordChips = listOf("空:kòng", "下:Xià", "我:wǒ", "周:zhōu", "有:yǒu"),
        correctAnswer = "下,周,我,有,空",
        illustrationRes = 0,
        audioToSpeak = "下周我有空。"
    ),
    Exercise(
        id = "u30_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari ini cerah dan sangat hangat.",
        targetHanzi = "今天 晴 天 很 暖和",
        targetPinyin = "Jīntiān qíng tiān hěn nuǎnhuo",
        wordChips = listOf("今天:Jīntiān", "天:tiān", "很:hěn", "暖和:nuǎnhuo", "晴:qíng"),
        correctAnswer = "今天,晴,天,很,暖和",
        audioToSpeak = "今天晴天很暖和。"
    )
)

val bab30Stage2Part2Exercises = listOf(
    Exercise(
        id = "u30_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晴",
        targetPinyin = "qíng",
        targetTranslation = "cerah",
        correctAnswer = "cerah",
        audioToSpeak = "晴",
        pictureOptions = listOf(
            PictureOption("u30_s2_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u30_s2_p2_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u30_s2_p2_p1_1", "cerah", "", R.drawable.art_weather_sunny, true),
            PictureOption("u30_s2_p2_p1_3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u30_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阴",
        targetPinyin = "yīn",
        targetTranslation = "mendung",
        correctAnswer = "mendung",
        audioToSpeak = "阴",
        pictureOptions = listOf(
            PictureOption("u30_s2_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u30_s2_p2_p2_1", "mendung", "", R.drawable.art_weather_rain, true),
            PictureOption("u30_s2_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u30_s2_p2_p2_4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u30_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s2_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u30_s2_p2_q3_pc1_opt1", "sepuluh ribu", "", R.drawable.art_num_digits, true),
            PictureOption("u30_s2_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u30_s2_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u30_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s2_p2_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u30_s2_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u30_s2_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u30_s2_p2_q3_pc2_opt1", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u30_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s2_p2_q3_1", "晴", "qíng", "cerah"),
            MatchPairItem("u30_s2_p2_q3_2", "阴", "yīn", "mendung"),
            MatchPairItem("u30_s2_p2_q3_3", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s2_p2_q3_4", "商场", "shāngchǎng", "mal / pusat perbelanjaan")
        )
    ),
    Exercise(
        id = "u30_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerah",
        sentenceWithBlank = "晴 (________)",
        targetHanzi = "晴",
        targetPinyin = "qíng",
        correctAnswer = "qing",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "晴"
    ),
    Exercise(
        id = "u30_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendung",
        sentenceWithBlank = "阴 (________)",
        targetHanzi = "阴",
        targetPinyin = "yīn",
        correctAnswer = "yin",
        keyboardKeys = listOf("y", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "阴"
    ),
    Exercise(
        id = "u30_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 有点儿 阴可能 晚上会 下雨",
        targetPinyin = "Jīntiān tiānqì yǒudiǎnr yīnkěnéng wǎnshanghuì xiàyǔ",
        targetTranslation = "Cuaca hari ini agak mendung, mungkin malam turun hujan.",
        options = listOf(
            "Cuaca hari ini agak mendung, mungkin malam turun hujan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca hari ini agak mendung, mungkin malam turun hujan.",
        audioToSpeak = "今天天气有点儿阴可能晚上会下雨。"
    ),
    Exercise(
        id = "u30_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我每周 坚持 去 健身房 锻炼 三次",
        targetPinyin = "Wǒměizhōu jiānchí qù jiànshēnfáng duànliàn sāncì",
        targetTranslation = "Setiap pekan saya rutin olahraga ke gym tiga kali.",
        options = listOf(
            "Setiap pekan saya rutin olahraga ke gym tiga kali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap pekan saya rutin olahraga ke gym tiga kali.",
        audioToSpeak = "我每周坚持去健身房锻炼三次。"
    ),
    Exercise(
        id = "u30_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 天气 有点儿 阴可能 晚上会 下雨",
        targetPinyin = "Jīntiān tiānqì yǒudiǎnr yīnkěnéng wǎnshanghuì xiàyǔ",
        targetTranslation = "Cuaca hari ini agak mendung, mungkin malam turun hujan.",
        sentenceWithBlank = "Arti dari 「晴」 adalah ________.",
        options = listOf("cerah", "sepuluh ribu", "pekan", "mal"),
        correctAnswer = "cerah",
        audioToSpeak = "今天天气有点儿阴可能晚上会下雨。"
    ),
    Exercise(
        id = "u30_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini agak mendung, mungkin malam turun hujan.",
        targetHanzi = "今天 天气 有点儿 阴可能 晚上会 下雨",
        targetPinyin = "Jīntiān tiānqì yǒudiǎnr yīnkěnéng wǎnshanghuì xiàyǔ",
        wordChips = listOf("阴可能:yīnkěnéng", "晚上会:wǎnshanghuì", "有点儿:yǒudiǎnr", "天气:tiānqì", "下雨:xiàyǔ", "今天:Jīntiān"),
        correctAnswer = "今天,天气,有点儿,阴可能,晚上会,下雨",
        illustrationRes = 0,
        audioToSpeak = "今天天气有点儿阴可能晚上会下雨。"
    ),
    Exercise(
        id = "u30_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap pekan saya rutin olahraga ke gym tiga kali.",
        targetHanzi = "我每周 坚持 去 健身房 锻炼 三次",
        targetPinyin = "Wǒměizhōu jiānchí qù jiànshēnfáng duànliàn sāncì",
        wordChips = listOf("去:qù", "锻炼:duànliàn", "健身房:jiànshēnfáng", "我每周:Wǒměizhōu", "坚持:jiānchí", "三次:sāncì"),
        correctAnswer = "我每周,坚持,去,健身房,锻炼,三次",
        audioToSpeak = "我每周坚持去健身房锻炼三次。"
    )
)
