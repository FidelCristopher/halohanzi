package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab219Stage4Part1Exercises = listOf(
    Exercise(
        id = "u219_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "虽然工作繁忙但他每周坚持锻炼三次",
        targetPinyin = "Suīrán gōngzuò fánmáng dàn tā měizhōu jiānchí duànliàn sān cì",
        targetTranslation = "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu.",
        dialogueSpeakerText = "近年来两国之间的文化交流非常频繁",
        dialogueSpeakerPinyin = "Jìn nián lái liǎng guó zhījiān de wénhuà jiāoliú fēicháng pínfán",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:tā", "三:sān", "坚持:jiānchí", "虽然:Suīrán", "工作:gōngzuò", "繁忙:fánmáng", "每周:měizhōu", "但:dàn", "锻炼:duànliàn", "次:cì"),
        correctAnswer = "虽然,工作,繁忙,但,他,每周,坚持,锻炼,三,次",
        audioToSpeak = "虽然工作繁忙但他每周坚持锻炼三次"
    ),
    Exercise(
        id = "u219_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "近年来两国之间的文化交流非常频繁",
        targetPinyin = "Jìn nián lái liǎng guó zhījiān de wénhuà jiāoliú fēicháng pínfán",
        targetTranslation = "Beberapa tahun ini pertukaran budaya kedua negara sangat intens.",
        dialogueSpeakerText = "虽然工作繁忙但他每周坚持锻炼三次",
        dialogueSpeakerPinyin = "Suīrán gōngzuò fánmáng dàn tā měizhōu jiānchí duànliàn sān cì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("文化:wénhuà", "频繁:pínfán", "的:de", "国:guó", "之间:zhījiān", "近:Jìn", "年:nián", "交流:jiāoliú", "两:liǎng", "来:lái", "非常:fēicháng"),
        correctAnswer = "近,年,来,两,国,之间,的,文化,交流,非常,频繁",
        audioToSpeak = "近年来两国之间的文化交流非常频繁"
    ),
    Exercise(
        id = "u219_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "虽然工作繁忙但他每周坚持锻炼三次",
        targetPinyin = "Suīrán gōngzuò fánmáng dàn tā měizhōu jiānchí duànliàn sān cì",
        targetTranslation = "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu.",
        sentenceWithBlank = "____ 工作 繁忙 但 他 每周 坚持 锻炼 三 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("虽然:Suīrán", "次:cì", "他:tā", "三:sān"),
        correctAnswer = "虽然,次",
        audioToSpeak = "虽然工作繁忙但他每周坚持锻炼三次"
    ),
    Exercise(
        id = "u219_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "近年来两国之间的文化交流非常频繁",
        targetPinyin = "Jìn nián lái liǎng guó zhījiān de wénhuà jiāoliú fēicháng pínfán",
        targetTranslation = "Beberapa tahun ini pertukaran budaya kedua negara sangat intens.",
        sentenceWithBlank = "____ 年 来 两 国 之间 的 文化 交流 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("近:Jìn", "频繁:pínfán", "文化:wénhuà", "的:de"),
        correctAnswer = "近,频繁",
        audioToSpeak = "近年来两国之间的文化交流非常频繁"
    ),
    Exercise(
        id = "u219_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "繁忙",
        targetPinyin = "fánmáng",
        targetTranslation = "sangat sibuk",
        correctAnswer = "sangat sibuk",
        audioToSpeak = "繁忙",
        pictureOptions = listOf(
            PictureOption("u219_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u219_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u219_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u219_s4_p1_opt1_1", "sangat sibuk", "", R.drawable.art_rel_aunt, true)
        )
    ),

    Exercise(
        id = "u219_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "频繁",
        targetPinyin = "pínfán",
        targetTranslation = "sering / kerap sekali",
        correctAnswer = "sering / kerap sekali",
        audioToSpeak = "频繁",
        pictureOptions = listOf(
            PictureOption("u219_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u219_s4_p1_opt2_1", "sering / kerap sekali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u219_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u219_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u219_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仍旧",
        targetPinyin = "réngjiù",
        targetTranslation = "masih tetap seperti dulu",
        correctAnswer = "masih tetap seperti dulu",
        audioToSpeak = "仍旧",
        pictureOptions = listOf(
            PictureOption("u219_s4_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u219_s4_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u219_s4_p1_q3_pc1_opt1", "masih tetap seperti dulu", "", R.drawable.art_etq_gift, true),
            PictureOption("u219_s4_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u219_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s4_p1_m3_1", "繁忙", "fánmáng", "sangat sibuk"),
            MatchPairItem("u219_s4_p1_m3_2", "频繁", "pínfán", "sering / kerap sekali"),
            MatchPairItem("u219_s4_p1_m3_3", "仍旧", "réngjiù", "masih tetap seperti dulu")
        )
    ),

    Exercise(
        id = "u219_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat sibuk",
        sentenceWithBlank = "繁忙 (________)",
        targetHanzi = "繁忙",
        targetPinyin = "fánmáng",
        correctAnswer = "fanmang",
        keyboardKeys = listOf("f", "a", "n", "m", "g", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "繁忙"
    ),

    Exercise(
        id = "u219_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering / kerap sekali",
        sentenceWithBlank = "频繁 (________)",
        targetHanzi = "频繁",
        targetPinyin = "pínfán",
        correctAnswer = "pinfan",
        keyboardKeys = listOf("p", "i", "n", "f", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "频繁"
    ),

    Exercise(
        id = "u219_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 工作 繁忙 但 他 每周 坚持 锻炼 三 次",
        targetPinyin = "Suīrán gōngzuò fánmáng dàn tā měizhōu jiānchí duànliàn sān cì",
        targetTranslation = "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu.",
        correctAnswer = "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu.",
        audioToSpeak = "虽然工作繁忙但他每周坚持锻炼三次",
        options = listOf(
            "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu.",
            "Sekarang banyak desa sudah memakai mesin membantu bertani.",
            "Akhir pekan ayah suka memancing tenang di tepi danau pinggiran kota.",
            "Memancing selain merilekskan hati juga melatih kesabaran."
        )
    ),

    Exercise(
        id = "u219_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "近 年 来 两 国 之间 的 文化 交流 非常 频繁",
        targetPinyin = "Jìn nián lái liǎng guó zhījiān de wénhuà jiāoliú fēicháng pínfán",
        targetTranslation = "Beberapa tahun ini pertukaran budaya kedua negara sangat intens.",
        correctAnswer = "Beberapa tahun ini pertukaran budaya kedua negara sangat intens.",
        illustrationRes = 0,
        audioToSpeak = "近年来两国之间的文化交流非常频繁",
        options = listOf(
            "Beberapa tahun ini pertukaran budaya kedua negara sangat intens.",
            "Di landasan bandara pesawat lepas landas dan mendarat sangat kerap.",
            "Kakak rajin belajar, dia panutan baik di mata saya.",
            "Belajar harus aktif berpikir, jangan selalu pasif menerima."
        )
    ),

    Exercise(
        id = "u219_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu.",
        targetHanzi = "虽然 工作 繁忙 但 他 每周 坚持 锻炼 三 次",
        targetPinyin = "Suīrán gōngzuò fánmáng dàn tā měizhōu jiānchí duànliàn sān cì",
        wordChips = listOf("他:tā", "三:sān", "坚持:jiānchí", "虽然:Suīrán", "工作:gōngzuò", "繁忙:fánmáng", "每周:měizhōu", "但:dàn", "锻炼:duànliàn", "次:cì"),
        correctAnswer = "虽然,工作,繁忙,但,他,每周,坚持,锻炼,三,次",
        illustrationRes = 0,
        audioToSpeak = "虽然工作繁忙但他每周坚持锻炼三次"
    ),

    Exercise(
        id = "u219_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beberapa tahun ini pertukaran budaya kedua negara sangat intens.",
        targetHanzi = "近 年 来 两 国 之间 的 文化 交流 非常 频繁",
        targetPinyin = "Jìn nián lái liǎng guó zhījiān de wénhuà jiāoliú fēicháng pínfán",
        wordChips = listOf("文化:wénhuà", "频繁:pínfán", "的:de", "国:guó", "之间:zhījiān", "近:Jìn", "年:nián", "交流:jiāoliú", "两:liǎng", "来:lái", "非常:fēicháng"),
        correctAnswer = "近,年,来,两,国,之间,的,文化,交流,非常,频繁",
        audioToSpeak = "近年来两国之间的文化交流非常频繁"
    )
)

val bab219Stage4Part2Exercises = listOf(
    Exercise(
        id = "u219_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "频繁",
        targetPinyin = "pínfán",
        targetTranslation = "sering / kerap sekali",
        correctAnswer = "sering / kerap sekali",
        audioToSpeak = "频繁",
        pictureOptions = listOf(
            PictureOption("u219_s4_p2_opt1_1", "sering / kerap sekali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u219_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u219_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u219_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u219_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仍旧",
        targetPinyin = "réngjiù",
        targetTranslation = "masih tetap seperti dulu",
        correctAnswer = "masih tetap seperti dulu",
        audioToSpeak = "仍旧",
        pictureOptions = listOf(
            PictureOption("u219_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u219_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u219_s4_p2_opt2_1", "masih tetap seperti dulu", "", R.drawable.art_etq_gift, true),
            PictureOption("u219_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u219_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "繁忙",
        targetPinyin = "fánmáng",
        targetTranslation = "sangat sibuk",
        correctAnswer = "sangat sibuk",
        audioToSpeak = "繁忙",
        pictureOptions = listOf(
            PictureOption("u219_s4_p2_q3_pc1_opt3", "sangat sibuk", "", R.drawable.art_rel_aunt, true),
            PictureOption("u219_s4_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u219_s4_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u219_s4_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u219_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s4_p2_m3_1", "繁忙", "fánmáng", "sangat sibuk"),
            MatchPairItem("u219_s4_p2_m3_2", "频繁", "pínfán", "sering / kerap sekali"),
            MatchPairItem("u219_s4_p2_m3_3", "仍旧", "réngjiù", "masih tetap seperti dulu")
        )
    ),

    Exercise(
        id = "u219_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sering / kerap sekali",
        sentenceWithBlank = "频繁 (________)",
        targetHanzi = "频繁",
        targetPinyin = "pínfán",
        correctAnswer = "pinfan",
        keyboardKeys = listOf("p", "i", "n", "f", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "频繁"
    ),

    Exercise(
        id = "u219_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masih tetap seperti dulu",
        sentenceWithBlank = "仍旧 (________)",
        targetHanzi = "仍旧",
        targetPinyin = "réngjiù",
        correctAnswer = "rengjiu",
        keyboardKeys = listOf("r", "e", "n", "g", "j", "i", "u", "a", "o", "h", "s", "t"),
        audioToSpeak = "仍旧"
    ),

    Exercise(
        id = "u219_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多年 没 见 他 仍旧 保持 着 当年 的 热情",
        targetPinyin = "Duōnián méi jiàn tā réngjiù bǎochí zhe dāngnián de rèqíng",
        targetTranslation = "Bertahun-tahun tak jumpa dia masih tetap menjaga semangat dulunya.",
        correctAnswer = "Bertahun-tahun tak jumpa dia masih tetap menjaga semangat dulunya.",
        audioToSpeak = "多年没见他仍旧保持着当年的热情",
        options = listOf(
            "Bertahun-tahun tak jumpa dia masih tetap menjaga semangat dulunya.",
            "Akhir pekan ayah suka memancing tenang di tepi danau pinggiran kota.",
            "Memancing selain merilekskan hati juga melatih kesabaran.",
            "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu."
        )
    ),

    Exercise(
        id = "u219_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "机场 跑道 上 飞机 起降 十分 频繁",
        targetPinyin = "Jīchǎng pǎodào shàng fēijī qǐjiàng shífēn pínfán",
        targetTranslation = "Di landasan bandara pesawat lepas landas dan mendarat sangat kerap.",
        correctAnswer = "Di landasan bandara pesawat lepas landas dan mendarat sangat kerap.",
        illustrationRes = 0,
        audioToSpeak = "机场跑道上飞机起降十分频繁",
        options = listOf(
            "Di landasan bandara pesawat lepas landas dan mendarat sangat kerap.",
            "Kakak rajin belajar, dia panutan baik di mata saya.",
            "Belajar harus aktif berpikir, jangan selalu pasif menerima.",
            "Saat berbelanja harus rasional, jangan belanja impulsif."
        )
    ),

    Exercise(
        id = "u219_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bertahun-tahun tak jumpa dia masih tetap menjaga semangat dulunya.",
        targetHanzi = "多年 没 见 他 仍旧 保持 着 当年 的 热情",
        targetPinyin = "Duōnián méi jiàn tā réngjiù bǎochí zhe dāngnián de rèqíng",
        wordChips = listOf("多年:Duōnián", "的:de", "当年:dāngnián", "见:jiàn", "保持:bǎochí", "仍旧:réngjiù", "着:zhe", "热情:rèqíng", "他:tā", "没:méi"),
        correctAnswer = "多年,没,见,他,仍旧,保持,着,当年,的,热情",
        illustrationRes = 0,
        audioToSpeak = "多年没见他仍旧保持着当年的热情"
    ),

    Exercise(
        id = "u219_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di landasan bandara pesawat lepas landas dan mendarat sangat kerap.",
        targetHanzi = "机场 跑道 上 飞机 起降 十分 频繁",
        targetPinyin = "Jīchǎng pǎodào shàng fēijī qǐjiàng shífēn pínfán",
        wordChips = listOf("上:shàng", "飞机:fēijī", "机场:Jīchǎng", "起降:qǐjiàng", "十分:shífēn", "跑道:pǎodào", "频繁:pínfán"),
        correctAnswer = "机场,跑道,上,飞机,起降,十分,频繁",
        audioToSpeak = "机场跑道上飞机起降十分频繁"
    )
)
