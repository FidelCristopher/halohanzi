package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 270 - Stage 4: Berlari, Berbelok & Berputar
 * Kosakata: 奔跑 (bēnpǎo), 拐 (guǎi), 转 (zhuàn)
 */

val bab270Stage4Part1Exercises = listOf(
    Exercise(
        id = "u270_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小狗在绿油油的草坪上欢快地奔跑",
        targetPinyin = "Xiǎogǒu zài lǜyóuyóu de cǎopíng shàng huānkuàide bēnpǎo",
        targetTranslation = "Anak anjing berlari riang di atas rumput yang hijau segar.",
        dialogueSpeakerText = "往前走两百米向左拐就能看到书店",
        dialogueSpeakerPinyin = "Wǎngqián zǒu liǎngbǎimǐ xiàngzuǒ guǎi jiùnéng kàndào shūdiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "绿油油:lǜyóuyóu", "的:de", "小狗:Xiǎogǒu", "奔跑:bēnpǎo", "欢快地:huānkuàide", "草坪:cǎopíng", "上:shàng"),
        correctAnswer = "小狗,在,绿油油,的,草坪,上,欢快地,奔跑",
        audioToSpeak = "小狗在绿油油的草坪上欢快地奔跑。"
    ),
    Exercise(
        id = "u270_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "往前走两百米向左拐就能看到书店",
        targetPinyin = "Wǎngqián zǒu liǎngbǎimǐ xiàngzuǒ guǎi jiùnéng kàndào shūdiàn",
        targetTranslation = "Jalan lurus dua ratus meter lalu belok kiri, toko buku langsung terlihat.",
        dialogueSpeakerText = "小狗在绿油油的草坪上欢快地奔跑",
        dialogueSpeakerPinyin = "Xiǎogǒu zài lǜyóuyóu de cǎopíng shàng huānkuàide bēnpǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("拐:guǎi", "向左:xiàngzuǒ", "两百米:liǎngbǎimǐ", "走:zǒu", "往前:Wǎngqián", "就能:jiùnéng", "看到:kàndào", "书店:shūdiàn"),
        correctAnswer = "往前,走,两百米,向左,拐,就能,看到,书店",
        audioToSpeak = "往前走两百米向左拐就能看到书店。"
    ),
    Exercise(
        id = "u270_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小狗在绿油油的草坪上欢快地奔跑",
        targetPinyin = "Xiǎogǒu zài lǜyóuyóu de cǎopíng shàng huānkuàide bēnpǎo",
        targetTranslation = "Anak anjing berlari riang di atas rumput yang hijau segar.",
        sentenceWithBlank = "____ 在 绿油油 的 草坪 上 欢快地 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小狗:Xiǎogǒu", "奔跑:bēnpǎo", "在:zài", "绿油油:lǜyóuyóu"),
        correctAnswer = "小狗,奔跑",
        audioToSpeak = "小狗在绿油油的草坪上欢快地奔跑。"
    ),
    Exercise(
        id = "u270_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "往前走两百米向左拐就能看到书店",
        targetPinyin = "Wǎngqián zǒu liǎngbǎimǐ xiàngzuǒ guǎi jiùnéng kàndào shūdiàn",
        targetTranslation = "Jalan lurus dua ratus meter lalu belok kiri, toko buku langsung terlihat.",
        sentenceWithBlank = "____ 走 两百米 向左 拐 就能 看到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("往前:Wǎngqián", "书店:shūdiàn", "拐:guǎi", "向左:xiàngzuǒ"),
        correctAnswer = "往前,书店",
        audioToSpeak = "往前走两百米向左拐就能看到书店。"
    ),
    Exercise(
        id = "u270_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奔跑",
        targetPinyin = "bēnpǎo",
        targetTranslation = "berlari kencang",
        correctAnswer = "berlari kencang",
        audioToSpeak = "奔跑",
        pictureOptions = listOf(
            PictureOption("u270_s4_p1_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u270_s4_p1_p1_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u270_s4_p1_p1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u270_s4_p1_p1_1", "berlari kencang", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u270_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拐",
        targetPinyin = "guǎi",
        targetTranslation = "berbelok",
        correctAnswer = "berbelok",
        audioToSpeak = "拐",
        pictureOptions = listOf(
            PictureOption("u270_s4_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u270_s4_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u270_s4_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u270_s4_p1_p2_1", "berbelok", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u270_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s4_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u270_s4_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u270_s4_p1_q3_pc1_opt4", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s4_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u270_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s4_p1_q3_pc2_opt2", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true),
            PictureOption("u270_s4_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u270_s4_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u270_s4_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u270_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s4_p1_q3_1", "奔跑", "bēnpǎo", "berlari kencang"),
            MatchPairItem("u270_s4_p1_q3_2", "拐", "guǎi", "berbelok"),
            MatchPairItem("u270_s4_p1_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s4_p1_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlari kencang",
        sentenceWithBlank = "奔跑 (________)",
        targetHanzi = "奔跑",
        targetPinyin = "bēnpǎo",
        correctAnswer = "benpao",
        keyboardKeys = listOf("b", "e", "n", "p", "a", "o", "i", "u", "d", "g", "h", "j"),
        audioToSpeak = "奔跑"
    ),
    Exercise(
        id = "u270_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbelok",
        sentenceWithBlank = "拐 (________)",
        targetHanzi = "拐",
        targetPinyin = "guǎi",
        correctAnswer = "guai",
        keyboardKeys = listOf("g", "u", "a", "i", "e", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "拐"
    ),
    Exercise(
        id = "u270_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小狗 在 绿油油 的 草坪 上 欢快地 奔跑",
        targetPinyin = "Xiǎogǒu zài lǜyóuyóu de cǎopíng shàng huānkuàide bēnpǎo",
        targetTranslation = "Anak anjing berlari riang di atas rumput yang hijau segar.",
        options = listOf(
            "Anak anjing berlari riang di atas rumput yang hijau segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak anjing berlari riang di atas rumput yang hijau segar.",
        audioToSpeak = "小狗在绿油油的草坪上欢快地奔跑。"
    ),
    Exercise(
        id = "u270_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "往前 走 两百米 向左 拐 就能 看到 书店",
        targetPinyin = "Wǎngqián zǒu liǎngbǎimǐ xiàngzuǒ guǎi jiùnéng kàndào shūdiàn",
        targetTranslation = "Jalan lurus dua ratus meter lalu belok kiri, toko buku langsung terlihat.",
        options = listOf(
            "Jalan lurus dua ratus meter lalu belok kiri, toko buku langsung terlihat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jalan lurus dua ratus meter lalu belok kiri, toko buku langsung terlihat.",
        audioToSpeak = "往前走两百米向左拐就能看到书店。"
    ),
    Exercise(
        id = "u270_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小狗 在 绿油油 的 草坪 上 欢快地 奔跑",
        targetPinyin = "Xiǎogǒu zài lǜyóuyóu de cǎopíng shàng huānkuàide bēnpǎo",
        targetTranslation = "Anak anjing berlari riang di atas rumput yang hijau segar.",
        sentenceWithBlank = "Arti dari 「奔跑」 adalah ________.",
        options = listOf("evolusi", "sangat besar", "mengoptimalkan", "berlari kencang"),
        correctAnswer = "berlari kencang",
        audioToSpeak = "小狗在绿油油的草坪上欢快地奔跑。"
    ),
    Exercise(
        id = "u270_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak anjing berlari riang di atas rumput yang hijau segar.",
        targetHanzi = "小狗 在 绿油油 的 草坪 上 欢快地 奔跑",
        targetPinyin = "Xiǎogǒu zài lǜyóuyóu de cǎopíng shàng huānkuàide bēnpǎo",
        wordChips = listOf("在:zài", "绿油油:lǜyóuyóu", "的:de", "小狗:Xiǎogǒu", "奔跑:bēnpǎo", "欢快地:huānkuàide", "草坪:cǎopíng", "上:shàng"),
        correctAnswer = "小狗,在,绿油油,的,草坪,上,欢快地,奔跑",
        illustrationRes = 0,
        audioToSpeak = "小狗在绿油油的草坪上欢快地奔跑。"
    ),
    Exercise(
        id = "u270_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jalan lurus dua ratus meter lalu belok kiri, toko buku langsung terlihat.",
        targetHanzi = "往前 走 两百米 向左 拐 就能 看到 书店",
        targetPinyin = "Wǎngqián zǒu liǎngbǎimǐ xiàngzuǒ guǎi jiùnéng kàndào shūdiàn",
        wordChips = listOf("拐:guǎi", "向左:xiàngzuǒ", "两百米:liǎngbǎimǐ", "走:zǒu", "往前:Wǎngqián", "就能:jiùnéng", "看到:kàndào", "书店:shūdiàn"),
        correctAnswer = "往前,走,两百米,向左,拐,就能,看到,书店",
        audioToSpeak = "往前走两百米向左拐就能看到书店。"
    )
)

val bab270Stage4Part2Exercises = listOf(
    Exercise(
        id = "u270_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拐",
        targetPinyin = "guǎi",
        targetTranslation = "berbelok",
        correctAnswer = "berbelok",
        audioToSpeak = "拐",
        pictureOptions = listOf(
            PictureOption("u270_s4_p2_p1_1", "berbelok", "", R.drawable.art_two_friends, true),
            PictureOption("u270_s4_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u270_s4_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u270_s4_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u270_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转",
        targetPinyin = "zhuàn",
        targetTranslation = "berputar / jalan-jalan",
        correctAnswer = "berputar / jalan-jalan",
        audioToSpeak = "转",
        pictureOptions = listOf(
            PictureOption("u270_s4_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u270_s4_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u270_s4_p2_p2_1", "berputar / jalan-jalan", "", R.drawable.art_city_plaza, true),
            PictureOption("u270_s4_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u270_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s4_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u270_s4_p2_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u270_s4_p2_q3_pc1_opt2", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s4_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u270_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s4_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u270_s4_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u270_s4_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u270_s4_p2_q3_pc2_opt3", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u270_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s4_p2_q3_1", "拐", "guǎi", "berbelok"),
            MatchPairItem("u270_s4_p2_q3_2", "转", "zhuàn", "berputar / jalan-jalan"),
            MatchPairItem("u270_s4_p2_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s4_p2_q3_4", "进化", "jìnhuà", "evolusi / berkembang maju")
        )
    ),
    Exercise(
        id = "u270_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbelok",
        sentenceWithBlank = "拐 (________)",
        targetHanzi = "拐",
        targetPinyin = "guǎi",
        correctAnswer = "guai",
        keyboardKeys = listOf("g", "u", "a", "i", "e", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "拐"
    ),
    Exercise(
        id = "u270_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berputar / jalan-jalan",
        sentenceWithBlank = "转 (________)",
        targetHanzi = "转",
        targetPinyin = "zhuàn",
        correctAnswer = "zhuan",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "转"
    ),
    Exercise(
        id = "u270_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚饭 后我 喜欢 去 附近 商场 随便 转转",
        targetPinyin = "Wǎnfàn hòuwǒ xǐhuan qù fùjìn shāngchǎng suíbiàn zhuànzhuàn",
        targetTranslation = "Setelah makan malam saya suka jalan-jalan santai di mal dekat sini.",
        options = listOf(
            "Setelah makan malam saya suka jalan-jalan santai di mal dekat sini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah makan malam saya suka jalan-jalan santai di mal dekat sini.",
        audioToSpeak = "晚饭后我喜欢去附近商场随便转转。"
    ),
    Exercise(
        id = "u270_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子们 在 海滩 上 迎着 海风 自由 奔跑",
        targetPinyin = "Háizimen zài hǎitān shàng yíngzhe hǎifēng zìyóu bēnpǎo",
        targetTranslation = "Anak-anak berlari bebas di pantai menyambut angin laut.",
        options = listOf(
            "Anak-anak berlari bebas di pantai menyambut angin laut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak-anak berlari bebas di pantai menyambut angin laut.",
        audioToSpeak = "孩子们在海滩上迎着海风自由奔跑。"
    ),
    Exercise(
        id = "u270_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚饭 后我 喜欢 去 附近 商场 随便 转转",
        targetPinyin = "Wǎnfàn hòuwǒ xǐhuan qù fùjìn shāngchǎng suíbiàn zhuànzhuàn",
        targetTranslation = "Setelah makan malam saya suka jalan-jalan santai di mal dekat sini.",
        sentenceWithBlank = "Arti dari 「拐」 adalah ________.",
        options = listOf("evolusi", "berbelok", "sangat besar", "mengoptimalkan"),
        correctAnswer = "berbelok",
        audioToSpeak = "晚饭后我喜欢去附近商场随便转转。"
    ),
    Exercise(
        id = "u270_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah makan malam saya suka jalan-jalan santai di mal dekat sini.",
        targetHanzi = "晚饭 后我 喜欢 去 附近 商场 随便 转转",
        targetPinyin = "Wǎnfàn hòuwǒ xǐhuan qù fùjìn shāngchǎng suíbiàn zhuànzhuàn",
        wordChips = listOf("去:qù", "附近:fùjìn", "商场:shāngchǎng", "喜欢:xǐhuan", "转转:zhuànzhuàn", "后我:hòuwǒ", "随便:suíbiàn", "晚饭:Wǎnfàn"),
        correctAnswer = "晚饭,后我,喜欢,去,附近,商场,随便,转转",
        illustrationRes = 0,
        audioToSpeak = "晚饭后我喜欢去附近商场随便转转。"
    ),
    Exercise(
        id = "u270_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak-anak berlari bebas di pantai menyambut angin laut.",
        targetHanzi = "孩子们 在 海滩 上 迎着 海风 自由 奔跑",
        targetPinyin = "Háizimen zài hǎitān shàng yíngzhe hǎifēng zìyóu bēnpǎo",
        wordChips = listOf("上:shàng", "迎着:yíngzhe", "在:zài", "奔跑:bēnpǎo", "海滩:hǎitān", "海风:hǎifēng", "自由:zìyóu", "孩子们:Háizimen"),
        correctAnswer = "孩子们,在,海滩,上,迎着,海风,自由,奔跑",
        audioToSpeak = "孩子们在海滩上迎着海风自由奔跑。"
    )
)
