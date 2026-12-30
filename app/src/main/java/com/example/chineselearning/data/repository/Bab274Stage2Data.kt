package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 274 - Stage 2: Kaget Bukan Main, Lautan Manusia & Gumam Sendiri
 * Kosakata: 大吃一惊 (dàchīyījīng), 人山人海 (rénshānrénhǎi), 自言自语 (zìyánzìyǔ)
 */

val bab274Stage2Part1Exercises = listOf(
    Exercise(
        id = "u274_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "看到老朋友突然出现我真是大吃一惊",
        targetPinyin = "Kàndào lǎopéngyou tūrán chūxiàn wǒ zhēnshì dàchīyījīng",
        targetTranslation = "Melihat teman lama tiba-tiba muncul, saya sungguh sangat terkejut.",
        dialogueSpeakerText = "国庆假期热门景区简直是人山人海",
        dialogueSpeakerPinyin = "Guóqìng jiàqī rèmén jǐngqū jiǎnzhí shì rénshānrénhǎi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("老朋友:lǎopéngyou", "我:wǒ", "真是:zhēnshì", "出现:chūxiàn", "突然:tūrán", "大吃一惊:dàchīyījīng", "看到:Kàndào"),
        correctAnswer = "看到,老朋友,突然,出现,我,真是,大吃一惊",
        audioToSpeak = "看到老朋友突然出现我真是大吃一惊。"
    ),
    Exercise(
        id = "u274_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "国庆假期热门景区简直是人山人海",
        targetPinyin = "Guóqìng jiàqī rèmén jǐngqū jiǎnzhí shì rénshānrénhǎi",
        targetTranslation = "Saat libur nasional, tempat wisata populer benar-benar lautan manusia.",
        dialogueSpeakerText = "看到老朋友突然出现我真是大吃一惊",
        dialogueSpeakerPinyin = "Kàndào lǎopéngyou tūrán chūxiàn wǒ zhēnshì dàchīyījīng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("人山人海:rénshānrénhǎi", "假期:jiàqī", "是:shì", "景区:jǐngqū", "国庆:Guóqìng", "热门:rèmén", "简直:jiǎnzhí"),
        correctAnswer = "国庆,假期,热门,景区,简直,是,人山人海",
        audioToSpeak = "国庆假期热门景区简直是人山人海。"
    ),
    Exercise(
        id = "u274_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "看到老朋友突然出现我真是大吃一惊",
        targetPinyin = "Kàndào lǎopéngyou tūrán chūxiàn wǒ zhēnshì dàchīyījīng",
        targetTranslation = "Melihat teman lama tiba-tiba muncul, saya sungguh sangat terkejut.",
        sentenceWithBlank = "____ 老朋友 突然 出现 我 真是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("看到:Kàndào", "大吃一惊:dàchīyījīng", "老朋友:lǎopéngyou", "我:wǒ"),
        correctAnswer = "看到,大吃一惊",
        audioToSpeak = "看到老朋友突然出现我真是大吃一惊。"
    ),
    Exercise(
        id = "u274_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "国庆假期热门景区简直是人山人海",
        targetPinyin = "Guóqìng jiàqī rèmén jǐngqū jiǎnzhí shì rénshānrénhǎi",
        targetTranslation = "Saat libur nasional, tempat wisata populer benar-benar lautan manusia.",
        sentenceWithBlank = "____ 假期 热门 景区 简直 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("国庆:Guóqìng", "人山人海:rénshānrénhǎi", "假期:jiàqī", "是:shì"),
        correctAnswer = "国庆,人山人海",
        audioToSpeak = "国庆假期热门景区简直是人山人海。"
    ),
    Exercise(
        id = "u274_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大吃一惊",
        targetPinyin = "dàchīyījīng",
        targetTranslation = "sangat terkejut",
        correctAnswer = "sangat terkejut",
        audioToSpeak = "大吃一惊",
        pictureOptions = listOf(
            PictureOption("u274_s2_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u274_s2_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u274_s2_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u274_s2_p1_p1_1", "sangat terkejut", "", R.drawable.art_emotion_surprise, true)
        )
    ),
    Exercise(
        id = "u274_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人山人海",
        targetPinyin = "rénshānrénhǎi",
        targetTranslation = "lautan manusia / ramai sekali",
        correctAnswer = "lautan manusia / ramai sekali",
        audioToSpeak = "人山人海",
        pictureOptions = listOf(
            PictureOption("u274_s2_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u274_s2_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u274_s2_p1_p2_1", "lautan manusia / ramai sekali", "", R.drawable.art_person_single, true),
            PictureOption("u274_s2_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u274_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s2_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u274_s2_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u274_s2_p1_q3_pc1_opt4", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u274_s2_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u274_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s2_p1_q3_pc2_opt4", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s2_p1_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u274_s2_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u274_s2_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u274_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s2_p1_q3_1", "大吃一惊", "dàchīyījīng", "sangat terkejut"),
            MatchPairItem("u274_s2_p1_q3_2", "人山人海", "rénshānrénhǎi", "lautan manusia / ramai sekali"),
            MatchPairItem("u274_s2_p1_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s2_p1_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat terkejut",
        sentenceWithBlank = "大吃一惊 (________)",
        targetHanzi = "大吃一惊",
        targetPinyin = "dàchīyījīng",
        correctAnswer = "dachiyijing",
        keyboardKeys = listOf("d", "a", "c", "h", "i", "y", "j", "n", "g", "e", "o", "u"),
        audioToSpeak = "大吃一惊"
    ),
    Exercise(
        id = "u274_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lautan manusia / ramai sekali",
        sentenceWithBlank = "人山人海 (________)",
        targetHanzi = "人山人海",
        targetPinyin = "rénshānrénhǎi",
        correctAnswer = "renshanrenhai",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "人山人海"
    ),
    Exercise(
        id = "u274_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看到 老朋友 突然 出现 我 真是 大吃一惊",
        targetPinyin = "Kàndào lǎopéngyou tūrán chūxiàn wǒ zhēnshì dàchīyījīng",
        targetTranslation = "Melihat teman lama tiba-tiba muncul, saya sungguh sangat terkejut.",
        options = listOf(
            "Melihat teman lama tiba-tiba muncul, saya sungguh sangat terkejut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Melihat teman lama tiba-tiba muncul, saya sungguh sangat terkejut.",
        audioToSpeak = "看到老朋友突然出现我真是大吃一惊。"
    ),
    Exercise(
        id = "u274_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "国庆 假期 热门 景区 简直 是 人山人海",
        targetPinyin = "Guóqìng jiàqī rèmén jǐngqū jiǎnzhí shì rénshānrénhǎi",
        targetTranslation = "Saat libur nasional, tempat wisata populer benar-benar lautan manusia.",
        options = listOf(
            "Saat libur nasional, tempat wisata populer benar-benar lautan manusia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat libur nasional, tempat wisata populer benar-benar lautan manusia.",
        audioToSpeak = "国庆假期热门景区简直是人山人海。"
    ),
    Exercise(
        id = "u274_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "看到 老朋友 突然 出现 我 真是 大吃一惊",
        targetPinyin = "Kàndào lǎopéngyou tūrán chūxiàn wǒ zhēnshì dàchīyījīng",
        targetTranslation = "Melihat teman lama tiba-tiba muncul, saya sungguh sangat terkejut.",
        sentenceWithBlank = "Melihat teman lama tiba-tiba muncul, saya sungguh ________.",
        options = listOf("sangat terkejut", "sebagaimana diketahui umum", "segala aspek", "sangat krusial"),
        correctAnswer = "sangat terkejut",
        audioToSpeak = "看到老朋友突然出现我真是大吃一惊。"
    ),
    Exercise(
        id = "u274_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melihat teman lama tiba-tiba muncul, saya sungguh sangat terkejut.",
        targetHanzi = "看到 老朋友 突然 出现 我 真是 大吃一惊",
        targetPinyin = "Kàndào lǎopéngyou tūrán chūxiàn wǒ zhēnshì dàchīyījīng",
        wordChips = listOf("老朋友:lǎopéngyou", "我:wǒ", "真是:zhēnshì", "出现:chūxiàn", "突然:tūrán", "大吃一惊:dàchīyījīng", "看到:Kàndào"),
        correctAnswer = "看到,老朋友,突然,出现,我,真是,大吃一惊",
        illustrationRes = 0,
        audioToSpeak = "看到老朋友突然出现我真是大吃一惊。"
    ),
    Exercise(
        id = "u274_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat libur nasional, tempat wisata populer benar-benar lautan manusia.",
        targetHanzi = "国庆 假期 热门 景区 简直 是 人山人海",
        targetPinyin = "Guóqìng jiàqī rèmén jǐngqū jiǎnzhí shì rénshānrénhǎi",
        wordChips = listOf("人山人海:rénshānrénhǎi", "假期:jiàqī", "是:shì", "景区:jǐngqū", "国庆:Guóqìng", "热门:rèmén", "简直:jiǎnzhí"),
        correctAnswer = "国庆,假期,热门,景区,简直,是,人山人海",
        audioToSpeak = "国庆假期热门景区简直是人山人海。"
    )
)

val bab274Stage2Part2Exercises = listOf(
    Exercise(
        id = "u274_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人山人海",
        targetPinyin = "rénshānrénhǎi",
        targetTranslation = "lautan manusia / ramai sekali",
        correctAnswer = "lautan manusia / ramai sekali",
        audioToSpeak = "人山人海",
        pictureOptions = listOf(
            PictureOption("u274_s2_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u274_s2_p2_p1_1", "lautan manusia / ramai sekali", "", R.drawable.art_person_single, true),
            PictureOption("u274_s2_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u274_s2_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u274_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自言自语",
        targetPinyin = "zìyánzìyǔ",
        targetTranslation = "berbicara sendiri",
        correctAnswer = "berbicara sendiri",
        audioToSpeak = "自言自语",
        pictureOptions = listOf(
            PictureOption("u274_s2_p2_p2_1", "berbicara sendiri", "", R.drawable.art_person_single, true),
            PictureOption("u274_s2_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u274_s2_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u274_s2_p2_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u274_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至关重要",
        targetPinyin = "zhìguānzhòngyào",
        targetTranslation = "sangat krusial / amat penting",
        correctAnswer = "sangat krusial / amat penting",
        audioToSpeak = "至关重要",
        pictureOptions = listOf(
            PictureOption("u274_s2_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u274_s2_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u274_s2_p2_q3_pc1_opt2", "sangat krusial / amat penting", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u274_s2_p2_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u274_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "众所周知",
        targetPinyin = "zhòngsuǒzhōuzhī",
        targetTranslation = "sebagaimana diketahui umum",
        correctAnswer = "sebagaimana diketahui umum",
        audioToSpeak = "众所周知",
        pictureOptions = listOf(
            PictureOption("u274_s2_p2_q3_pc2_opt4", "sebagaimana diketahui umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u274_s2_p2_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u274_s2_p2_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u274_s2_p2_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u274_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u274_s2_p2_q3_1", "人山人海", "rénshānrénhǎi", "lautan manusia / ramai sekali"),
            MatchPairItem("u274_s2_p2_q3_2", "自言自语", "zìyánzìyǔ", "berbicara sendiri"),
            MatchPairItem("u274_s2_p2_q3_3", "至关重要", "zhìguānzhòngyào", "sangat krusial / amat penting"),
            MatchPairItem("u274_s2_p2_q3_4", "众所周知", "zhòngsuǒzhōuzhī", "sebagaimana diketahui umum")
        )
    ),
    Exercise(
        id = "u274_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lautan manusia / ramai sekali",
        sentenceWithBlank = "人山人海 (________)",
        targetHanzi = "人山人海",
        targetPinyin = "rénshānrénhǎi",
        correctAnswer = "renshanrenhai",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "人山人海"
    ),
    Exercise(
        id = "u274_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara sendiri",
        sentenceWithBlank = "自言自语 (________)",
        targetHanzi = "自言自语",
        targetPinyin = "zìyánzìyǔ",
        correctAnswer = "ziyanziyu",
        keyboardKeys = listOf("z", "i", "y", "a", "n", "u", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "自言自语"
    ),
    Exercise(
        id = "u274_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 看着 菜单 一边 思考 一边 自言自语",
        targetPinyin = "Tā kànzhe càidān yìbiān sīkǎo yìbiān zìyánzìyǔ",
        targetTranslation = "Dia melihat menu sambil berpikir dan bergumam sendiri.",
        options = listOf(
            "Dia melihat menu sambil berpikir dan bergumam sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia melihat menu sambil berpikir dan bergumam sendiri.",
        audioToSpeak = "他看着菜单一边思考一边自言自语。"
    ),
    Exercise(
        id = "u274_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夜市 开张 那天 街上 挤得 人山人海 非常 热闹",
        targetPinyin = "Yèshì kāizhāng nàtiān jiēshàng jǐde rénshānrénhǎi fēicháng rènao",
        targetTranslation = "Hari pembukaan pasar malam, jalanan padat lautan manusia sangat ramai.",
        options = listOf(
            "Hari pembukaan pasar malam, jalanan padat lautan manusia sangat ramai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari pembukaan pasar malam, jalanan padat lautan manusia sangat ramai.",
        audioToSpeak = "夜市开张那天街上挤得人山人海非常热闹。"
    ),
    Exercise(
        id = "u274_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 看着 菜单 一边 思考 一边 自言自语",
        targetPinyin = "Tā kànzhe càidān yìbiān sīkǎo yìbiān zìyánzìyǔ",
        targetTranslation = "Dia melihat menu sambil berpikir dan bergumam sendiri.",
        sentenceWithBlank = "Arti dari 「人山人海」 adalah ________.",
        options = listOf("sangat krusial", "lautan manusia", "sebagaimana diketahui umum", "segala aspek"),
        correctAnswer = "lautan manusia",
        audioToSpeak = "他看着菜单一边思考一边自言自语。"
    ),
    Exercise(
        id = "u274_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia melihat menu sambil berpikir dan bergumam sendiri.",
        targetHanzi = "他 看着 菜单 一边 思考 一边 自言自语",
        targetPinyin = "Tā kànzhe càidān yìbiān sīkǎo yìbiān zìyánzìyǔ",
        wordChips = listOf("思考:sīkǎo", "自言自语:zìyánzìyǔ", "菜单:càidān", "看着:kànzhe", "一边:yìbiān", "他:Tā", "一边:yìbiān"),
        correctAnswer = "他,看着,菜单,一边,思考,一边,自言自语",
        illustrationRes = 0,
        audioToSpeak = "他看着菜单一边思考一边自言自语。"
    ),
    Exercise(
        id = "u274_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari pembukaan pasar malam, jalanan padat lautan manusia sangat ramai.",
        targetHanzi = "夜市 开张 那天 街上 挤得 人山人海 非常 热闹",
        targetPinyin = "Yèshì kāizhāng nàtiān jiēshàng jǐde rénshānrénhǎi fēicháng rènao",
        wordChips = listOf("挤得:jǐde", "热闹:rènao", "夜市:Yèshì", "人山人海:rénshānrénhǎi", "那天:nàtiān", "街上:jiēshàng", "非常:fēicháng", "开张:kāizhāng"),
        correctAnswer = "夜市,开张,那天,街上,挤得,人山人海,非常,热闹",
        audioToSpeak = "夜市开张那天街上挤得人山人海非常热闹。"
    )
)
