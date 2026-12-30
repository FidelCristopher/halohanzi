package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 246 - Stage 7: Menantu Perempuan & Bibi
 * Kosakata: 媳妇 (xífu), 姨 (yí)
 */

val bab246Stage7Part1Exercises = listOf(
    Exercise(
        id = "u246_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "婆婆逢人就夸自己的媳妇勤快",
        targetPinyin = "Pópo féngrén jiù kuā zìjǐ de xífu qínkuài",
        targetTranslation = "Ibu mertua selalu memuji menantu perempuannya yang rajin.",
        dialogueSpeakerText = "周末我去姨家吃了丰盛的午饭",
        dialogueSpeakerPinyin = "Zhōumò wǒqù yí jiā chī le fēngshèngde wǔfàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("就:jiù", "夸:kuā", "婆婆:Pópo", "的:de", "勤快:qínkuài", "媳妇:xífu", "自己:zìjǐ", "逢人:féngrén"),
        correctAnswer = "婆婆,逢人,就,夸,自己,的,媳妇,勤快",
        audioToSpeak = "婆婆逢人就夸自己的媳妇勤快。"
    ),
    Exercise(
        id = "u246_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我去姨家吃了丰盛的午饭",
        targetPinyin = "Zhōumò wǒqù yí jiā chī le fēngshèngde wǔfàn",
        targetTranslation = "Akhir pekan saya pergi ke rumah tante untuk makan siang yang lezat.",
        dialogueSpeakerText = "婆婆逢人就夸自己的媳妇勤快",
        dialogueSpeakerPinyin = "Pópo féngrén jiù kuā zìjǐ de xífu qínkuài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "姨:yí", "周末:Zhōumò", "吃:chī", "丰盛的:fēngshèngde", "家:jiā", "我去:wǒqù", "午饭:wǔfàn"),
        correctAnswer = "周末,我去,姨,家,吃,了,丰盛的,午饭",
        audioToSpeak = "周末我去姨家吃了丰盛的午饭。"
    ),
    Exercise(
        id = "u246_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "婆婆逢人就夸自己的媳妇勤快",
        targetPinyin = "Pópo féngrén jiù kuā zìjǐ de xífu qínkuài",
        targetTranslation = "Ibu mertua selalu memuji menantu perempuannya yang rajin.",
        sentenceWithBlank = "____ 逢人 就 夸 自己 的 媳妇 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("婆婆:Pópo", "勤快:qínkuài", "就:jiù", "夸:kuā"),
        correctAnswer = "婆婆,勤快",
        audioToSpeak = "婆婆逢人就夸自己的媳妇勤快。"
    ),
    Exercise(
        id = "u246_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我去姨家吃了丰盛的午饭",
        targetPinyin = "Zhōumò wǒqù yí jiā chī le fēngshèngde wǔfàn",
        targetTranslation = "Akhir pekan saya pergi ke rumah tante untuk makan siang yang lezat.",
        sentenceWithBlank = "____ 我去 姨 家 吃 了 丰盛的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "午饭:wǔfàn", "了:le", "姨:yí"),
        correctAnswer = "周末,午饭",
        audioToSpeak = "周末我去姨家吃了丰盛的午饭。"
    ),
    Exercise(
        id = "u246_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "媳妇",
        targetPinyin = "xífu",
        targetTranslation = "menantu perempuan / istri",
        correctAnswer = "menantu perempuan / istri",
        audioToSpeak = "媳妇",
        pictureOptions = listOf(
            PictureOption("u246_s7_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u246_s7_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u246_s7_p1_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u246_s7_p1_p1_1", "menantu perempuan / istri", "", R.drawable.art_fam_grandmother, true)
        )
    ),
    Exercise(
        id = "u246_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姨",
        targetPinyin = "yí",
        targetTranslation = "bibi / tante",
        correctAnswer = "bibi / tante",
        audioToSpeak = "姨",
        pictureOptions = listOf(
            PictureOption("u246_s7_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u246_s7_p1_p2_1", "bibi / tante", "", R.drawable.art_rel_aunt, true),
            PictureOption("u246_s7_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u246_s7_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u246_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s7_p1_q3_pc1_opt2", "resmi menurut hukum", "", R.drawable.art_law_court, true),
            PictureOption("u246_s7_p1_q3_pc1_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u246_s7_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u246_s7_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u246_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s7_p1_q3_pc2_opt1", "peraturan perundang-undangan", "", R.drawable.art_law_court, true),
            PictureOption("u246_s7_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u246_s7_p1_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u246_s7_p1_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u246_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s7_p1_q3_1", "媳妇", "xífu", "menantu perempuan / istri"),
            MatchPairItem("u246_s7_p1_q3_2", "姨", "yí", "bibi / tante"),
            MatchPairItem("u246_s7_p1_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s7_p1_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menantu perempuan / istri",
        sentenceWithBlank = "媳妇 (________)",
        targetHanzi = "媳妇",
        targetPinyin = "xífu",
        correctAnswer = "xifu",
        keyboardKeys = listOf("x", "i", "f", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "媳妇"
    ),
    Exercise(
        id = "u246_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bibi / tante",
        sentenceWithBlank = "姨 (________)",
        targetHanzi = "姨",
        targetPinyin = "yí",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "姨"
    ),
    Exercise(
        id = "u246_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "婆婆 逢人 就 夸 自己 的 媳妇 勤快",
        targetPinyin = "Pópo féngrén jiù kuā zìjǐ de xífu qínkuài",
        targetTranslation = "Ibu mertua selalu memuji menantu perempuannya yang rajin.",
        options = listOf(
            "Ibu mertua selalu memuji menantu perempuannya yang rajin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu mertua selalu memuji menantu perempuannya yang rajin.",
        audioToSpeak = "婆婆逢人就夸自己的媳妇勤快。"
    ),
    Exercise(
        id = "u246_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我去 姨 家 吃 了 丰盛的 午饭",
        targetPinyin = "Zhōumò wǒqù yí jiā chī le fēngshèngde wǔfàn",
        targetTranslation = "Akhir pekan saya pergi ke rumah tante untuk makan siang yang lezat.",
        options = listOf(
            "Akhir pekan saya pergi ke rumah tante untuk makan siang yang lezat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya pergi ke rumah tante untuk makan siang yang lezat.",
        audioToSpeak = "周末我去姨家吃了丰盛的午饭。"
    ),
    Exercise(
        id = "u246_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "婆婆 逢人 就 夸 自己 的 媳妇 勤快",
        targetPinyin = "Pópo féngrén jiù kuā zìjǐ de xífu qínkuài",
        targetTranslation = "Ibu mertua selalu memuji menantu perempuannya yang rajin.",
        sentenceWithBlank = "Ibu mertua selalu memuji ________nya yang rajin.",
        options = listOf("peraturan perundang-undangan", "standar", "menantu perempuan", "resmi menurut hukum"),
        correctAnswer = "menantu perempuan",
        audioToSpeak = "婆婆逢人就夸自己的媳妇勤快。"
    ),
    Exercise(
        id = "u246_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu mertua selalu memuji menantu perempuannya yang rajin.",
        targetHanzi = "婆婆 逢人 就 夸 自己 的 媳妇 勤快",
        targetPinyin = "Pópo féngrén jiù kuā zìjǐ de xífu qínkuài",
        wordChips = listOf("就:jiù", "夸:kuā", "婆婆:Pópo", "的:de", "勤快:qínkuài", "媳妇:xífu", "自己:zìjǐ", "逢人:féngrén"),
        correctAnswer = "婆婆,逢人,就,夸,自己,的,媳妇,勤快",
        illustrationRes = 0,
        audioToSpeak = "婆婆逢人就夸自己的媳妇勤快。"
    ),
    Exercise(
        id = "u246_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan saya pergi ke rumah tante untuk makan siang yang lezat.",
        targetHanzi = "周末 我去 姨 家 吃 了 丰盛的 午饭",
        targetPinyin = "Zhōumò wǒqù yí jiā chī le fēngshèngde wǔfàn",
        wordChips = listOf("了:le", "姨:yí", "周末:Zhōumò", "吃:chī", "丰盛的:fēngshèngde", "家:jiā", "我去:wǒqù", "午饭:wǔfàn"),
        correctAnswer = "周末,我去,姨,家,吃,了,丰盛的,午饭",
        audioToSpeak = "周末我去姨家吃了丰盛的午饭。"
    )
)

val bab246Stage7Part2Exercises = listOf(
    Exercise(
        id = "u246_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "媳妇",
        targetPinyin = "xífu",
        targetTranslation = "menantu perempuan / istri",
        correctAnswer = "menantu perempuan / istri",
        audioToSpeak = "媳妇",
        pictureOptions = listOf(
            PictureOption("u246_s7_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u246_s7_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u246_s7_p2_p1_1", "menantu perempuan / istri", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u246_s7_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u246_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姨",
        targetPinyin = "yí",
        targetTranslation = "bibi / tante",
        correctAnswer = "bibi / tante",
        audioToSpeak = "姨",
        pictureOptions = listOf(
            PictureOption("u246_s7_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u246_s7_p2_p2_1", "bibi / tante", "", R.drawable.art_rel_aunt, true),
            PictureOption("u246_s7_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u246_s7_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u246_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s7_p2_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u246_s7_p2_q3_pc1_opt4", "resmi menurut hukum", "", R.drawable.art_law_court, true),
            PictureOption("u246_s7_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u246_s7_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u246_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s7_p2_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u246_s7_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u246_s7_p2_q3_pc2_opt2", "peraturan perundang-undangan", "", R.drawable.art_law_court, true),
            PictureOption("u246_s7_p2_q3_pc2_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u246_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s7_p2_q3_1", "媳妇", "xífu", "menantu perempuan / istri"),
            MatchPairItem("u246_s7_p2_q3_2", "姨", "yí", "bibi / tante"),
            MatchPairItem("u246_s7_p2_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s7_p2_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menantu perempuan / istri",
        sentenceWithBlank = "媳妇 (________)",
        targetHanzi = "媳妇",
        targetPinyin = "xífu",
        correctAnswer = "xifu",
        keyboardKeys = listOf("x", "i", "f", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "媳妇"
    ),
    Exercise(
        id = "u246_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bibi / tante",
        sentenceWithBlank = "姨 (________)",
        targetHanzi = "姨",
        targetPinyin = "yí",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "姨"
    ),
    Exercise(
        id = "u246_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小姨 每次 来看 我都 会 带 好吃的 点心",
        targetPinyin = "Xiǎoyí měicì láikàn wǒdōu huì dài hǎochīde diǎnxin",
        targetTranslation = "Tante setiap kali menjenguk saya selalu membawa camilan enak.",
        options = listOf(
            "Tante setiap kali menjenguk saya selalu membawa camilan enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tante setiap kali menjenguk saya selalu membawa camilan enak.",
        audioToSpeak = "小姨每次来看我都会带好吃的点心。"
    ),
    Exercise(
        id = "u246_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 结婚 后新 媳妇 和 家人 相处 融洽",
        targetPinyin = "Gēge jiéhūn hòuxīn xífu hé jiārén xiāngchǔ róngqià",
        targetTranslation = "Setelah kakak menikah, menantu baru akrab sekali dengan keluarga.",
        options = listOf(
            "Setelah kakak menikah, menantu baru akrab sekali dengan keluarga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah kakak menikah, menantu baru akrab sekali dengan keluarga.",
        audioToSpeak = "哥哥结婚后新媳妇和家人相处融洽。"
    ),
    Exercise(
        id = "u246_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小姨 每次 来看 我都 会 带 好吃的 点心",
        targetPinyin = "Xiǎoyí měicì láikàn wǒdōu huì dài hǎochīde diǎnxin",
        targetTranslation = "Tante setiap kali menjenguk saya selalu membawa camilan enak.",
        sentenceWithBlank = "Arti dari 「媳妇」 adalah ________.",
        options = listOf("menantu perempuan", "standar", "resmi menurut hukum", "peraturan perundang-undangan"),
        correctAnswer = "menantu perempuan",
        audioToSpeak = "小姨每次来看我都会带好吃的点心。"
    ),
    Exercise(
        id = "u246_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tante setiap kali menjenguk saya selalu membawa camilan enak.",
        targetHanzi = "小姨 每次 来看 我都 会 带 好吃的 点心",
        targetPinyin = "Xiǎoyí měicì láikàn wǒdōu huì dài hǎochīde diǎnxin",
        wordChips = listOf("小姨:Xiǎoyí", "点心:diǎnxin", "会:huì", "来看:láikàn", "好吃的:hǎochīde", "每次:měicì", "我都:wǒdōu", "带:dài"),
        correctAnswer = "小姨,每次,来看,我都,会,带,好吃的,点心",
        illustrationRes = 0,
        audioToSpeak = "小姨每次来看我都会带好吃的点心。"
    ),
    Exercise(
        id = "u246_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah kakak menikah, menantu baru akrab sekali dengan keluarga.",
        targetHanzi = "哥哥 结婚 后新 媳妇 和 家人 相处 融洽",
        targetPinyin = "Gēge jiéhūn hòuxīn xífu hé jiārén xiāngchǔ róngqià",
        wordChips = listOf("家人:jiārén", "哥哥:Gēge", "融洽:róngqià", "后新:hòuxīn", "相处:xiāngchǔ", "结婚:jiéhūn", "媳妇:xífu", "和:hé"),
        correctAnswer = "哥哥,结婚,后新,媳妇,和,家人,相处,融洽",
        audioToSpeak = "哥哥结婚后新媳妇和家人相处融洽。"
    )
)
