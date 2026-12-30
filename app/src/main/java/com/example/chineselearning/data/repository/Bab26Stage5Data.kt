package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 26 - Stage 5: Menunggu, Memberitahu & Berharap
 * Kosakata: 等 (děng), 告诉 (gàosu), 希望 (xīwàng)
 */

val bab26Stage5Part1Exercises = listOf(
    Exercise(
        id = "u26_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请稍微等我一下",
        targetPinyin = "Qǐng shāowēi děng wǒ yíxià",
        targetTranslation = "Tolong tunggu saya sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "一下:yíxià", "等:děng", "请:Qǐng", "稍微:shāowēi"),
        correctAnswer = "请,稍微,等,我,一下",
        audioToSpeak = "请稍微等我一下。"
    ),
    Exercise(
        id = "u26_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "希望你早日康复",
        targetPinyin = "Xīwàng nǐ zǎorì kāngfù",
        targetTranslation = "Semoga kamu lekas sembuh.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("早日:zǎorì", "你:nǐ", "康复:kāngfù", "希望:Xīwàng"),
        correctAnswer = "希望,你,早日,康复",
        audioToSpeak = "希望你早日康复。"
    ),
    Exercise(
        id = "u26_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请稍微等我一下",
        targetPinyin = "Qǐng shāowēi děng wǒ yíxià",
        targetTranslation = "Tolong tunggu saya sebentar.",
        sentenceWithBlank = "____ 稍微 等 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "一下:yíxià", "我:wǒ", "等:děng"),
        correctAnswer = "请,一下",
        audioToSpeak = "请稍微等我一下。"
    ),
    Exercise(
        id = "u26_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "希望你早日康复",
        targetPinyin = "Xīwàng nǐ zǎorì kāngfù",
        targetTranslation = "Semoga kamu lekas sembuh.",
        sentenceWithBlank = "____ 你 早日 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("希望:Xīwàng", "康复:kāngfù", "早日:zǎorì", "你:nǐ"),
        correctAnswer = "希望,康复",
        audioToSpeak = "希望你早日康复。"
    ),
    Exercise(
        id = "u26_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等",
        targetPinyin = "děng",
        targetTranslation = "menunggu",
        correctAnswer = "menunggu",
        audioToSpeak = "等",
        pictureOptions = listOf(
            PictureOption("u26_s5_p1_p1_1", "menunggu", "", R.drawable.art_food_restaurant, true),
            PictureOption("u26_s5_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u26_s5_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u26_s5_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u26_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "告诉",
        targetPinyin = "gàosu",
        targetTranslation = "memberitahu",
        correctAnswer = "memberitahu",
        audioToSpeak = "告诉",
        pictureOptions = listOf(
            PictureOption("u26_s5_p1_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u26_s5_p1_p2_1", "memberitahu", "", R.drawable.art_etq_gift, true),
            PictureOption("u26_s5_p1_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u26_s5_p1_p2_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u26_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tóu",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u26_s5_p1_q3_pc1_opt2", "kepala", "", R.drawable.art_body_mouth, true),
            PictureOption("u26_s5_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u26_s5_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u26_s5_p1_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u26_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼",
        targetPinyin = "téng",
        targetTranslation = "sakit / nyeri",
        correctAnswer = "sakit / nyeri",
        audioToSpeak = "疼",
        pictureOptions = listOf(
            PictureOption("u26_s5_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u26_s5_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u26_s5_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u26_s5_p1_q3_pc2_opt1", "sakit / nyeri", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u26_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u26_s5_p1_q3_1", "等", "děng", "menunggu"),
            MatchPairItem("u26_s5_p1_q3_2", "告诉", "gàosu", "memberitahu"),
            MatchPairItem("u26_s5_p1_q3_3", "头", "tóu", "kepala"),
            MatchPairItem("u26_s5_p1_q3_4", "疼", "téng", "sakit / nyeri")
        )
    ),
    Exercise(
        id = "u26_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunggu",
        sentenceWithBlank = "等 (________)",
        targetHanzi = "等",
        targetPinyin = "děng",
        correctAnswer = "deng",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "i", "o", "u", "b", "h", "j", "l"),
        audioToSpeak = "等"
    ),
    Exercise(
        id = "u26_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberitahu",
        sentenceWithBlank = "告诉 (________)",
        targetHanzi = "告诉",
        targetPinyin = "gàosu",
        correctAnswer = "gaosu",
        keyboardKeys = listOf("g", "a", "o", "s", "u", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "告诉"
    ),
    Exercise(
        id = "u26_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 稍微 等 我 一下",
        targetPinyin = "Qǐng shāowēi děng wǒ yíxià",
        targetTranslation = "Tolong tunggu saya sebentar.",
        options = listOf(
            "Tolong tunggu saya sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong tunggu saya sebentar.",
        audioToSpeak = "请稍微等我一下。"
    ),
    Exercise(
        id = "u26_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "希望 你 早日 康复",
        targetPinyin = "Xīwàng nǐ zǎorì kāngfù",
        targetTranslation = "Semoga kamu lekas sembuh.",
        options = listOf(
            "Semoga kamu lekas sembuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semoga kamu lekas sembuh.",
        audioToSpeak = "希望你早日康复。"
    ),
    Exercise(
        id = "u26_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 稍微 等 我 一下",
        targetPinyin = "Qǐng shāowēi děng wǒ yíxià",
        targetTranslation = "Tolong tunggu saya sebentar.",
        sentenceWithBlank = "Arti dari 「等」 adalah ________.",
        options = listOf("nyaman", "sakit", "kepala", "menunggu"),
        correctAnswer = "menunggu",
        audioToSpeak = "请稍微等我一下。"
    ),
    Exercise(
        id = "u26_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tunggu saya sebentar.",
        targetHanzi = "请 稍微 等 我 一下",
        targetPinyin = "Qǐng shāowēi děng wǒ yíxià",
        wordChips = listOf("我:wǒ", "一下:yíxià", "等:děng", "请:Qǐng", "稍微:shāowēi"),
        correctAnswer = "请,稍微,等,我,一下",
        illustrationRes = 0,
        audioToSpeak = "请稍微等我一下。"
    ),
    Exercise(
        id = "u26_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semoga kamu lekas sembuh.",
        targetHanzi = "希望 你 早日 康复",
        targetPinyin = "Xīwàng nǐ zǎorì kāngfù",
        wordChips = listOf("早日:zǎorì", "你:nǐ", "康复:kāngfù", "希望:Xīwàng"),
        correctAnswer = "希望,你,早日,康复",
        audioToSpeak = "希望你早日康复。"
    )
)

val bab26Stage5Part2Exercises = listOf(
    Exercise(
        id = "u26_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "告诉",
        targetPinyin = "gàosu",
        targetTranslation = "memberitahu",
        correctAnswer = "memberitahu",
        audioToSpeak = "告诉",
        pictureOptions = listOf(
            PictureOption("u26_s5_p2_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u26_s5_p2_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u26_s5_p2_p1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u26_s5_p2_p1_1", "memberitahu", "", R.drawable.art_etq_gift, true)
        )
    ),
    Exercise(
        id = "u26_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "希望",
        targetPinyin = "xīwàng",
        targetTranslation = "berharap / harapan",
        correctAnswer = "berharap / harapan",
        audioToSpeak = "希望",
        pictureOptions = listOf(
            PictureOption("u26_s5_p2_p2_1", "berharap / harapan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u26_s5_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u26_s5_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u26_s5_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u26_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tóu",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u26_s5_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u26_s5_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u26_s5_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u26_s5_p2_q3_pc1_opt4", "kepala", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u26_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼",
        targetPinyin = "téng",
        targetTranslation = "sakit / nyeri",
        correctAnswer = "sakit / nyeri",
        audioToSpeak = "疼",
        pictureOptions = listOf(
            PictureOption("u26_s5_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u26_s5_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u26_s5_p2_q3_pc2_opt4", "sakit / nyeri", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u26_s5_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u26_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u26_s5_p2_q3_1", "告诉", "gàosu", "memberitahu"),
            MatchPairItem("u26_s5_p2_q3_2", "希望", "xīwàng", "berharap / harapan"),
            MatchPairItem("u26_s5_p2_q3_3", "头", "tóu", "kepala"),
            MatchPairItem("u26_s5_p2_q3_4", "疼", "téng", "sakit / nyeri")
        )
    ),
    Exercise(
        id = "u26_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberitahu",
        sentenceWithBlank = "告诉 (________)",
        targetHanzi = "告诉",
        targetPinyin = "gàosu",
        correctAnswer = "gaosu",
        keyboardKeys = listOf("g", "a", "o", "s", "u", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "告诉"
    ),
    Exercise(
        id = "u26_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berharap / harapan",
        sentenceWithBlank = "希望 (________)",
        targetHanzi = "希望",
        targetPinyin = "xīwàng",
        correctAnswer = "xiwang",
        keyboardKeys = listOf("x", "i", "w", "a", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "希望"
    ),
    Exercise(
        id = "u26_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "身体 不舒服 一定要 马上 告诉 家人",
        targetPinyin = "Shēntǐ bùshūfu yídìngyào mǎshàng gàosu jiārén",
        targetTranslation = "Kalau badan tidak enak wajib segera beritahu keluarga.",
        options = listOf(
            "Kalau badan tidak enak wajib segera beritahu keluarga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau badan tidak enak wajib segera beritahu keluarga.",
        audioToSpeak = "身体不舒服一定要马上告诉家人。"
    ),
    Exercise(
        id = "u26_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我希望 全家 每天 都 平平安安 健健康康",
        targetPinyin = "Wǒxīwàng quánjiā měitiān dōu píngpíngānān jiànjiànkāngkāng",
        targetTranslation = "Saya berharap sekeluarga setiap hari selalu sehat dan selamat.",
        options = listOf(
            "Saya berharap sekeluarga setiap hari selalu sehat dan selamat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya berharap sekeluarga setiap hari selalu sehat dan selamat.",
        audioToSpeak = "我希望全家每天都平平安安健健康康。"
    ),
    Exercise(
        id = "u26_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "身体 不舒服 一定要 马上 告诉 家人",
        targetPinyin = "Shēntǐ bùshūfu yídìngyào mǎshàng gàosu jiārén",
        targetTranslation = "Kalau badan tidak enak wajib segera beritahu keluarga.",
        sentenceWithBlank = "Arti dari 「告诉」 adalah ________.",
        options = listOf("sakit", "memberitahu", "kepala", "nyaman"),
        correctAnswer = "memberitahu",
        audioToSpeak = "身体不舒服一定要马上告诉家人。"
    ),
    Exercise(
        id = "u26_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau badan tidak enak wajib segera beritahu keluarga.",
        targetHanzi = "身体 不舒服 一定要 马上 告诉 家人",
        targetPinyin = "Shēntǐ bùshūfu yídìngyào mǎshàng gàosu jiārén",
        wordChips = listOf("告诉:gàosu", "身体:Shēntǐ", "不舒服:bùshūfu", "马上:mǎshàng", "一定要:yídìngyào", "家人:jiārén"),
        correctAnswer = "身体,不舒服,一定要,马上,告诉,家人",
        illustrationRes = 0,
        audioToSpeak = "身体不舒服一定要马上告诉家人。"
    ),
    Exercise(
        id = "u26_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya berharap sekeluarga setiap hari selalu sehat dan selamat.",
        targetHanzi = "我希望 全家 每天 都 平平安安 健健康康",
        targetPinyin = "Wǒxīwàng quánjiā měitiān dōu píngpíngānān jiànjiànkāngkāng",
        wordChips = listOf("全家:quánjiā", "都:dōu", "健健康康:jiànjiànkāngkāng", "平平安安:píngpíngānān", "我希望:Wǒxīwàng", "每天:měitiān"),
        correctAnswer = "我希望,全家,每天,都,平平安安,健健康康",
        audioToSpeak = "我希望全家每天都平平安安健健康康。"
    )
)
