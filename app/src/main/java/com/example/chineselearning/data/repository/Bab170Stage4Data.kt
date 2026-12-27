package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage4Part1Exercises = listOf(
    Exercise(
        id = "u170_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书架",
        targetPinyin = "shūjià",
        targetTranslation = "rak buku",
        correctAnswer = "rak buku",
        audioToSpeak = "书架",
        pictureOptions = listOf(
            PictureOption("u170_s4_p1_opt1_1", "rak buku", "", R.drawable.art_edu_classroom, true),
            PictureOption("u170_s4_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u170_s4_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u170_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u170_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "突出",
        targetPinyin = "tūchū",
        targetTranslation = "menonjol",
        correctAnswer = "menonjol",
        audioToSpeak = "突出",
        pictureOptions = listOf(
            PictureOption("u170_s4_p1_opt2_1", "menonjol", "", R.drawable.art_eval_trophy, true),
            PictureOption("u170_s4_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u170_s4_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u170_s4_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u170_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s4_p1_m3_1", "书架", "shūjià", "rak buku"),
            MatchPairItem("u170_s4_p1_m3_2", "突出", "tūchū", "menonjol"),
            MatchPairItem("u170_s4_p1_m3_3", "图书", "túshū", "buku / pustaka"),
            MatchPairItem("u170_s4_p1_m3_4", "退出", "tuìchū", "keluar / mundur")
        )
    ),

    Exercise(
        id = "u170_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rak buku",
        sentenceWithBlank = "书架 (________)",
        targetHanzi = "书架",
        targetPinyin = "shūjià",
        correctAnswer = "shujia",
        keyboardKeys = listOf("s", "h", "u", "j", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "书架"
    ),

    Exercise(
        id = "u170_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menonjol",
        sentenceWithBlank = "突出 (________)",
        targetHanzi = "突出",
        targetPinyin = "tūchū",
        correctAnswer = "tuchu",
        keyboardKeys = listOf("t", "u", "c", "h", "a", "e", "i", "o", "n", "g", "s", "l"),
        audioToSpeak = "突出"
    ),

    Exercise(
        id = "u170_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 的 书架 上 摆 满 了 各种 杂志 和 小说 。",
        targetPinyin = "Kètīng de shūjià shàng bǎi mǎn le gèzhǒng zázhì hé xiǎoshuō .",
        targetTranslation = "Rak buku di ruang tamu penuh dengan berbagai majalah dan novel.",
        correctAnswer = "Rak buku di ruang tamu penuh dengan berbagai majalah dan novel.",
        audioToSpeak = "客厅的书架上摆满了各种杂志和小说。",
        options = listOf(
            "Rak buku di ruang tamu penuh dengan berbagai majalah dan novel.",
            "Prestasinya di bidang jurnalistik sangat menonjol.",
            "Perpustakaan kota baru saja menambah ribuan koleksi buku.",
            "Ia memutuskan mundur dari perlombaan karena cedera."
        )
    ),

    Exercise(
        id = "u170_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 在 这 次 新闻 评选 中 表现 非常 突出 。",
        targetPinyin = "Tā zài zhè cì xīnwén píngxuǎn zhōng biǎoxiàn fēicháng tūchū .",
        targetTranslation = "Penampilannya dalam ajang penghargaan berita ini sangat menonjol.",
        correctAnswer = "Penampilannya dalam ajang penghargaan berita ini sangat menonjol.",
        illustrationRes = 0,
        audioToSpeak = "她在这次新闻评选中表现非常突出。",
        options = listOf(
            "Penampilannya dalam ajang penghargaan berita ini sangat menonjol.",
            "Tolong kembalikan kamus itu ke rak buku.",
            "Pameran buku tahunan akan digelar akhir pekan ini.",
            "Jangan lupa keluar dari akun sebelum menutup komputer."
        )
    ),

    Exercise(
        id = "u170_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamus itu diletakkan di tingkat paling atas rak buku.",
        targetHanzi = "那 本 词典 就 放 在 书架 最 上面 一 层 。",
        targetPinyin = "Nà běn cídiǎn jiù fàng zài shūjià zuì shàngmiàn yì céng .",
        wordChips = listOf("那:Nà", "本:běn", "词典:cídiǎn", "就:jiù", "放:fàng", "在:zài", "书架:shūjià", "最:zuì", "上面:shàngmiàn", "一:yì", "层:céng", "。:."),
        correctAnswer = "那,本,词典,就,放,在,书架,最,上面,一,层,。",
        illustrationRes = 0,
        audioToSpeak = "那本词典就放在书架最上面一层。"
    ),

    Exercise(
        id = "u170_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tema artikel ini sangat menonjol.",
        targetHanzi = "这 篇 文章 的 主题 非常 突出 。",
        targetPinyin = "Zhè piān wénzhāng de zhǔtí fēicháng tūchū .",
        wordChips = listOf("这:Zhè", "篇:piān", "文章:wénzhāng", "的:de", "主题:zhǔtí", "非常:fēicháng", "突出:tūchū", "。:."),
        correctAnswer = "这,篇,文章,的,主题,非常,突出,。",
        audioToSpeak = "这篇文章的主题非常突出。"
    ),

    Exercise(
        id = "u170_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini saya ingin merapikan rak buku di kamar.",
        targetHanzi = "周末 我 想 整理 一下 房间 里 的 书架 。",
        targetPinyin = "Zhōumò wǒ xiǎng zhěnglǐ yíxià fángjiān lǐ de shūjià .",
        wordChips = listOf("周末:Zhōumò", "我:wǒ", "想:xiǎng", "整理:zhěnglǐ", "一下:yíxià", "房间:fángjiān", "里:lǐ", "的:de", "书架:shūjià", "。:."),
        correctAnswer = "周末,我,想,整理,一下,房间,里,的,书架,。",
        audioToSpeak = "周末我想整理一下房间里的书架。"
    )
)

val bab170Stage4Part2Exercises = listOf(
    Exercise(
        id = "u170_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图书",
        targetPinyin = "túshū",
        targetTranslation = "buku / pustaka",
        correctAnswer = "buku / pustaka",
        audioToSpeak = "图书",
        pictureOptions = listOf(
            PictureOption("u170_s4_p2_opt1_1", "buku / pustaka", "", R.drawable.art_edu_study, true),
            PictureOption("u170_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u170_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u170_s4_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u170_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退出",
        targetPinyin = "tuìchū",
        targetTranslation = "keluar / mundur",
        correctAnswer = "keluar / mundur",
        audioToSpeak = "退出",
        pictureOptions = listOf(
            PictureOption("u170_s4_p2_opt2_1", "keluar / mundur", "", R.drawable.art_pos_left, true),
            PictureOption("u170_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u170_s4_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u170_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u170_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s4_p2_m3_1", "书架", "shūjià", "rak buku"),
            MatchPairItem("u170_s4_p2_m3_2", "突出", "tūchū", "menonjol"),
            MatchPairItem("u170_s4_p2_m3_3", "图书", "túshū", "buku / pustaka"),
            MatchPairItem("u170_s4_p2_m3_4", "退出", "tuìchū", "keluar / mundur")
        )
    ),

    Exercise(
        id = "u170_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku / pustaka",
        sentenceWithBlank = "图书 (________)",
        targetHanzi = "图书",
        targetPinyin = "túshū",
        correctAnswer = "tushu",
        keyboardKeys = listOf("t", "u", "s", "h", "a", "e", "i", "o", "n", "g", "l", "m"),
        audioToSpeak = "图书"
    ),

    Exercise(
        id = "u170_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar / mundur",
        sentenceWithBlank = "退出 (________)",
        targetHanzi = "退出",
        targetPinyin = "tuìchū",
        correctAnswer = "tuichu",
        keyboardKeys = listOf("t", "u", "i", "c", "h", "a", "e", "o", "n", "g", "s", "l"),
        audioToSpeak = "退出"
    ),

    Exercise(
        id = "u170_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 每年 都 会 购买 大量 新 图书 。",
        targetPinyin = "Xuéxiào měinián dōu huì gòumǎi dàliàng xīn túshū .",
        targetTranslation = "Sekolah setiap tahun membeli banyak buku baru.",
        correctAnswer = "Sekolah setiap tahun membeli banyak buku baru.",
        audioToSpeak = "学校每年都会购买大量新图书。",
        options = listOf(
            "Sekolah setiap tahun membeli banyak buku baru.",
            "Ia terpaksa keluar dari grup karena jadwal yang padat.",
            "Rak buku kayu ini terlihat sangat rapi dan bersih.",
            "Keunggulan desain sampul buku ini sangat menonjol."
        )
    ),

    Exercise(
        id = "u170_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "因为 身体 原因 ， 他 不得不 退出 了 这 次 比赛 。",
        targetPinyin = "Yīnwèi shēntǐ yuányīn , tā bùdébù tuìchū le zhè cì bǐsài .",
        targetTranslation = "Karena alasan kesehatan, ia terpaksa mundur dari kompetisi ini.",
        correctAnswer = "Karena alasan kesehatan, ia terpaksa mundur dari kompetisi ini.",
        illustrationRes = 0,
        audioToSpeak = "因为身体原因，他不得不退出了这次比赛。",
        options = listOf(
            "Karena alasan kesehatan, ia terpaksa mundur dari kompetisi ini.",
            "Anak-anak suka membaca di ruang baca perpustakaan.",
            "Saya menaruh buku favorit di rak dekat jendela.",
            "Kontribusinya bagi tim redaksi sangat menonjol."
        )
    ),

    Exercise(
        id = "u170_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komunitas kami baru membuka sebuah ruang baca sosial.",
        targetHanzi = "我们 社区 新 开 了 一 家 公益 图书 室 。",
        targetPinyin = "Wǒmen shèqū xīn kāi le yì jiā gōngyì túshū shì .",
        wordChips = listOf("我们:Wǒmen", "社区:shèqū", "新:xīn", "开:kāi", "了:le", "一:yì", "家:jiā", "公益:gōngyì", "图书:túshū", "室:shì", "。:."),
        correctAnswer = "我们,社区,新,开,了,一,家,公益,图书,室,。",
        illustrationRes = 0,
        audioToSpeak = "我们社区新开了一家公益图书室。"
    ),

    Exercise(
        id = "u170_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum meninggalkan komputer, ingat untuk keluar dari akunmu.",
        targetHanzi = "离开 电脑 前 ， 记得 退出 你 的 账号 。",
        targetPinyin = "Líkāi diànnǎo qián , jìde tuìchū nǐ de zhànghào .",
        wordChips = listOf("离开:Líkāi", "电脑:diànnǎo", "前:qián", "，:,", "记得:jìde", "退出:tuìchū", "你:nǐ", "的:de", "账号:zhànghào", "。:."),
        correctAnswer = "离开,电脑,前,，,记得,退出,你,的,账号,。",
        audioToSpeak = "离开电脑前，记得退出你的账号。"
    ),

    Exercise(
        id = "u170_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pameran buku kali ini menarik banyak pecinta buku.",
        targetHanzi = "这 次 图书 展 吸引 了 许多 爱 读书 的 人 。",
        targetPinyin = "Zhè cì túshū zhǎn xīyǐn le xǔduō ài dúshū de rén .",
        wordChips = listOf("这:Zhè", "次:cì", "图书:túshū", "展:zhǎn", "吸引:xīyǐn", "了:le", "许多:xǔduō", "爱:ài", "读书:dúshū", "的:de", "人:rén", "。:."),
        correctAnswer = "这,次,图书,展,吸引,了,许多,爱,读书,的,人,。",
        audioToSpeak = "这次图书展吸引了许多爱读书的人。"
    )
)
