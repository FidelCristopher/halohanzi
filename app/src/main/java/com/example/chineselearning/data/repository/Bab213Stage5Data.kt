package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab213Stage5Part1Exercises = listOf(
    Exercise(
        id = "u213_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司年会上最激动人心的就是抽奖环节",
        targetPinyin = "Gōngsī niánhuì shàng zuì jīdòngrénxīn de jiùshì chōujiǎng huánjié",
        targetTranslation = "Di acara tahunan kantor sesi paling seru adalah undian berhadiah.",
        dialogueSpeakerText = "真幸运我今天抽奖居然中奖了",
        dialogueSpeakerPinyin = "Zhēn xìngyùn wǒ jīntiān chōujiǎng jūrán zhòngjiǎng le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公司:Gōngsī", "最:zuì", "就是:jiùshì", "环节:huánjié", "激动人心:jīdòngrénxīn", "年会:niánhuì", "上:shàng", "抽奖:chōujiǎng", "的:de"),
        correctAnswer = "公司,年会,上,最,激动人心,的,就是,抽奖,环节",
        audioToSpeak = "公司年会上最激动人心的就是抽奖环节"
    ),
    Exercise(
        id = "u213_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "真幸运我今天抽奖居然中奖了",
        targetPinyin = "Zhēn xìngyùn wǒ jīntiān chōujiǎng jūrán zhòngjiǎng le",
        targetTranslation = "Sungguh beruntung hari ini saya ikut undian ternyata menang.",
        dialogueSpeakerText = "公司年会上最激动人心的就是抽奖环节",
        dialogueSpeakerPinyin = "Gōngsī niánhuì shàng zuì jīdòngrénxīn de jiùshì chōujiǎng huánjié",
        dialogueBlankIsFirst = false,
        wordChips = listOf("幸运:xìngyùn", "今天:jīntiān", "中奖:zhòngjiǎng", "了:le", "居然:jūrán", "抽奖:chōujiǎng", "我:wǒ", "真:Zhēn"),
        correctAnswer = "真,幸运,我,今天,抽奖,居然,中奖,了",
        audioToSpeak = "真幸运我今天抽奖居然中奖了"
    ),
    Exercise(
        id = "u213_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司年会上最激动人心的就是抽奖环节",
        targetPinyin = "Gōngsī niánhuì shàng zuì jīdòngrénxīn de jiùshì chōujiǎng huánjié",
        targetTranslation = "Di acara tahunan kantor sesi paling seru adalah undian berhadiah.",
        sentenceWithBlank = "____ 年会 上 最 激动人心 的 就是 抽奖 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "环节:huánjié", "最:zuì", "就是:jiùshì"),
        correctAnswer = "公司,环节",
        audioToSpeak = "公司年会上最激动人心的就是抽奖环节"
    ),
    Exercise(
        id = "u213_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "真幸运我今天抽奖居然中奖了",
        targetPinyin = "Zhēn xìngyùn wǒ jīntiān chōujiǎng jūrán zhòngjiǎng le",
        targetTranslation = "Sungguh beruntung hari ini saya ikut undian ternyata menang.",
        sentenceWithBlank = "____ 幸运 我 今天 抽奖 居然 中奖 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("真:Zhēn", "了:le", "幸运:xìngyùn", "今天:jīntiān"),
        correctAnswer = "真,了",
        audioToSpeak = "真幸运我今天抽奖居然中奖了"
    ),
    Exercise(
        id = "u213_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抽奖",
        targetPinyin = "chōujiǎng",
        targetTranslation = "undian berhadiah",
        correctAnswer = "undian berhadiah",
        audioToSpeak = "抽奖",
        pictureOptions = listOf(
            PictureOption("u213_s5_p1_opt1_1", "undian berhadiah", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u213_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u213_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u213_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u213_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中奖",
        targetPinyin = "zhòngjiǎng",
        targetTranslation = "menang undian",
        correctAnswer = "menang undian",
        audioToSpeak = "中奖",
        pictureOptions = listOf(
            PictureOption("u213_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u213_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u213_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u213_s5_p1_opt2_1", "menang undian", "", R.drawable.art_tour_flight_ticket, true)
        )
    ),

    Exercise(
        id = "u213_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夸奖",
        targetPinyin = "kuājiǎng",
        targetTranslation = "memuji",
        correctAnswer = "memuji",
        audioToSpeak = "夸奖",
        pictureOptions = listOf(
            PictureOption("u213_s5_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u213_s5_p1_q3_pc1_opt2", "memuji", "", R.drawable.art_body_mouth, true),
            PictureOption("u213_s5_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u213_s5_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u213_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s5_p1_m3_1", "抽奖", "chōujiǎng", "undian berhadiah"),
            MatchPairItem("u213_s5_p1_m3_2", "中奖", "zhòngjiǎng", "menang undian"),
            MatchPairItem("u213_s5_p1_m3_3", "夸奖", "kuājiǎng", "memuji")
        )
    ),

    Exercise(
        id = "u213_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "undian berhadiah",
        sentenceWithBlank = "抽奖 (________)",
        targetHanzi = "抽奖",
        targetPinyin = "chōujiǎng",
        correctAnswer = "choujiang",
        keyboardKeys = listOf("c", "h", "o", "u", "j", "i", "a", "n", "g", "e", "s", "t"),
        audioToSpeak = "抽奖"
    ),

    Exercise(
        id = "u213_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menang undian",
        sentenceWithBlank = "中奖 (________)",
        targetHanzi = "中奖",
        targetPinyin = "zhòngjiǎng",
        correctAnswer = "zhongjiang",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "j", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "中奖"
    ),

    Exercise(
        id = "u213_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 年会 上 最 激动人心 的 就是 抽奖 环节",
        targetPinyin = "Gōngsī niánhuì shàng zuì jīdòngrénxīn de jiùshì chōujiǎng huánjié",
        targetTranslation = "Di acara tahunan kantor sesi paling seru adalah undian berhadiah.",
        correctAnswer = "Di acara tahunan kantor sesi paling seru adalah undian berhadiah.",
        audioToSpeak = "公司年会上最激动人心的就是抽奖环节",
        options = listOf(
            "Di acara tahunan kantor sesi paling seru adalah undian berhadiah.",
            "Akhir pekan gedung olahraga sekitar buka gratis untuk warga.",
            "Pelatih menyesuaikan strategi pertandingan saat jeda babak.",
            "Saat pemain tuan rumah masuk arena seluruh stadion bertepuk tangan meriah."
        )
    ),

    Exercise(
        id = "u213_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "真 幸运 我 今天 抽奖 居然 中奖 了",
        targetPinyin = "Zhēn xìngyùn wǒ jīntiān chōujiǎng jūrán zhòngjiǎng le",
        targetTranslation = "Sungguh beruntung hari ini saya ikut undian ternyata menang.",
        correctAnswer = "Sungguh beruntung hari ini saya ikut undian ternyata menang.",
        illustrationRes = 0,
        audioToSpeak = "真幸运我今天抽奖居然中奖了",
        options = listOf(
            "Sungguh beruntung hari ini saya ikut undian ternyata menang.",
            "Mendapat pujian guru Xiao Ming tersenyum gembira.",
            "Semua orang memuji daging semur buatannya sangat lezat.",
            "Setelah pertandingan para pemain bersama menonton ulang rekaman video."
        )
    ),

    Exercise(
        id = "u213_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di acara tahunan kantor sesi paling seru adalah undian berhadiah.",
        targetHanzi = "公司 年会 上 最 激动人心 的 就是 抽奖 环节",
        targetPinyin = "Gōngsī niánhuì shàng zuì jīdòngrénxīn de jiùshì chōujiǎng huánjié",
        wordChips = listOf("公司:Gōngsī", "最:zuì", "就是:jiùshì", "环节:huánjié", "激动人心:jīdòngrénxīn", "年会:niánhuì", "上:shàng", "抽奖:chōujiǎng", "的:de"),
        correctAnswer = "公司,年会,上,最,激动人心,的,就是,抽奖,环节",
        illustrationRes = 0,
        audioToSpeak = "公司年会上最激动人心的就是抽奖环节"
    ),

    Exercise(
        id = "u213_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sungguh beruntung hari ini saya ikut undian ternyata menang.",
        targetHanzi = "真 幸运 我 今天 抽奖 居然 中奖 了",
        targetPinyin = "Zhēn xìngyùn wǒ jīntiān chōujiǎng jūrán zhòngjiǎng le",
        wordChips = listOf("幸运:xìngyùn", "今天:jīntiān", "中奖:zhòngjiǎng", "了:le", "居然:jūrán", "抽奖:chōujiǎng", "我:wǒ", "真:Zhēn"),
        correctAnswer = "真,幸运,我,今天,抽奖,居然,中奖,了",
        audioToSpeak = "真幸运我今天抽奖居然中奖了"
    )
)

val bab213Stage5Part2Exercises = listOf(
    Exercise(
        id = "u213_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中奖",
        targetPinyin = "zhòngjiǎng",
        targetTranslation = "menang undian",
        correctAnswer = "menang undian",
        audioToSpeak = "中奖",
        pictureOptions = listOf(
            PictureOption("u213_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u213_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u213_s5_p2_opt1_1", "menang undian", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u213_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u213_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夸奖",
        targetPinyin = "kuājiǎng",
        targetTranslation = "memuji",
        correctAnswer = "memuji",
        audioToSpeak = "夸奖",
        pictureOptions = listOf(
            PictureOption("u213_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u213_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u213_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u213_s5_p2_opt2_1", "memuji", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u213_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抽奖",
        targetPinyin = "chōujiǎng",
        targetTranslation = "undian berhadiah",
        correctAnswer = "undian berhadiah",
        audioToSpeak = "抽奖",
        pictureOptions = listOf(
            PictureOption("u213_s5_p2_q3_pc1_opt4", "undian berhadiah", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u213_s5_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u213_s5_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u213_s5_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u213_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s5_p2_m3_1", "抽奖", "chōujiǎng", "undian berhadiah"),
            MatchPairItem("u213_s5_p2_m3_2", "中奖", "zhòngjiǎng", "menang undian"),
            MatchPairItem("u213_s5_p2_m3_3", "夸奖", "kuājiǎng", "memuji")
        )
    ),

    Exercise(
        id = "u213_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menang undian",
        sentenceWithBlank = "中奖 (________)",
        targetHanzi = "中奖",
        targetPinyin = "zhòngjiǎng",
        correctAnswer = "zhongjiang",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "j", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "中奖"
    ),

    Exercise(
        id = "u213_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memuji",
        sentenceWithBlank = "夸奖 (________)",
        targetHanzi = "夸奖",
        targetPinyin = "kuājiǎng",
        correctAnswer = "kuajiang",
        keyboardKeys = listOf("k", "u", "a", "j", "i", "n", "g", "e", "o", "h", "s", "t"),
        audioToSpeak = "夸奖"
    ),

    Exercise(
        id = "u213_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "受到 老师 的 夸奖 小明 开心 得 笑 起来",
        targetPinyin = "Shòudào lǎoshī de kuājiǎng Xiǎomíng kāixīn de xiào qǐlái",
        targetTranslation = "Mendapat pujian guru Xiao Ming tersenyum gembira.",
        correctAnswer = "Mendapat pujian guru Xiao Ming tersenyum gembira.",
        audioToSpeak = "受到老师的夸奖小明开心得笑起来",
        options = listOf(
            "Mendapat pujian guru Xiao Ming tersenyum gembira.",
            "Pelatih menyesuaikan strategi pertandingan saat jeda babak.",
            "Saat pemain tuan rumah masuk arena seluruh stadion bertepuk tangan meriah.",
            "Menghadiri acara resmi sebaiknya memakai busana yang rapi."
        )
    ),

    Exercise(
        id = "u213_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 夸奖 她 做 的 红烧肉 太 好吃 了",
        targetPinyin = "Dàjiā dōu kuājiǎng tā zuò de hóngshāoròu tài hǎochī le",
        targetTranslation = "Semua orang memuji daging semur buatannya sangat lezat.",
        correctAnswer = "Semua orang memuji daging semur buatannya sangat lezat.",
        illustrationRes = 0,
        audioToSpeak = "大家都夸奖她做的红烧肉太好吃了",
        options = listOf(
            "Semua orang memuji daging semur buatannya sangat lezat.",
            "Mendapat pujian guru Xiao Ming tersenyum gembira.",
            "Setelah pertandingan para pemain bersama menonton ulang rekaman video.",
            "Kami merekam lagu paduan suara ini di studio rekaman."
        )
    ),

    Exercise(
        id = "u213_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendapat pujian guru Xiao Ming tersenyum gembira.",
        targetHanzi = "受到 老师 的 夸奖 小明 开心 得 笑 起来",
        targetPinyin = "Shòudào lǎoshī de kuājiǎng Xiǎomíng kāixīn de xiào qǐlái",
        wordChips = listOf("开心:kāixīn", "老师:lǎoshī", "夸奖:kuājiǎng", "小明:Xiǎomíng", "受到:Shòudào", "笑:xiào", "的:de", "得:de", "起来:qǐlái"),
        correctAnswer = "受到,老师,的,夸奖,小明,开心,得,笑,起来",
        illustrationRes = 0,
        audioToSpeak = "受到老师的夸奖小明开心得笑起来"
    ),

    Exercise(
        id = "u213_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang memuji daging semur buatannya sangat lezat.",
        targetHanzi = "大家 都 夸奖 她 做 的 红烧肉 太 好吃 了",
        targetPinyin = "Dàjiā dōu kuājiǎng tā zuò de hóngshāoròu tài hǎochī le",
        wordChips = listOf("太:tài", "夸奖:kuājiǎng", "好吃:hǎochī", "都:dōu", "红烧肉:hóngshāoròu", "她:tā", "了:le", "的:de", "大家:Dàjiā", "做:zuò"),
        correctAnswer = "大家,都,夸奖,她,做,的,红烧肉,太,好吃,了",
        audioToSpeak = "大家都夸奖她做的红烧肉太好吃了"
    )
)
