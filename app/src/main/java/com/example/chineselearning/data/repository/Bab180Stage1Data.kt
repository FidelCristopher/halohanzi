package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage1Part1Exercises = listOf(
    Exercise(
        id = "u180_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "册",
        targetPinyin = "cè",
        targetTranslation = "jilid / buku",
        correctAnswer = "jilid / buku",
        audioToSpeak = "册",
        pictureOptions = listOf(
            PictureOption("u180_s1_p1_opt1_1", "jilid / buku", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u180_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u180_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u180_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u180_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单",
        targetPinyin = "dān",
        targetTranslation = "tunggal / daftar",
        correctAnswer = "tunggal / daftar",
        audioToSpeak = "单",
        pictureOptions = listOf(
            PictureOption("u180_s1_p1_opt2_1", "tunggal / daftar", "", R.drawable.art_edu_notebook, true),
            PictureOption("u180_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u180_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u180_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u180_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s1_p1_m3_1", "册", "cè", "jilid / buku"),
            MatchPairItem("u180_s1_p1_m3_2", "单", "dān", "tunggal / daftar"),
            MatchPairItem("u180_s1_p1_m3_3", "堵", "dǔ", "macet / tersumbat"),
            MatchPairItem("u180_s1_p1_m3_4", "堆", "duī", "tumpukan")
        )
    ),

    Exercise(
        id = "u180_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jilid / buku",
        sentenceWithBlank = "册 (________)",
        targetHanzi = "册",
        targetPinyin = "cè",
        correctAnswer = "ce",
        keyboardKeys = listOf("c", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "册"
    ),

    Exercise(
        id = "u180_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tunggal / daftar",
        sentenceWithBlank = "单 (________)",
        targetHanzi = "单",
        targetPinyin = "dān",
        correctAnswer = "dan",
        keyboardKeys = listOf("d", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "单"
    ),

    Exercise(
        id = "u180_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 套 历史 丛书 一共 有 五 册 。",
        targetPinyin = "Zhè tào lìshǐ cóngshū yígòng yǒu wǔ cè .",
        targetTranslation = "Seri buku sejarah ini seluruhnya terdiri dari lima jilid.",
        correctAnswer = "Seri buku sejarah ini seluruhnya terdiri dari lima jilid.",
        audioToSpeak = "这套历史丛书一共有五册。",
        options = listOf(
            "Seri buku sejarah ini seluruhnya terdiri dari lima jilid.",
            "Saya sudah menulis daftar belanja sebelum ke supermarket.",
            "Jam pulang kerja jalan tol sering macet sekali.",
            "Di atas meja ada setumpuk berkas yang belum diperiksa."
        )
    ),

    Exercise(
        id = "u180_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "去 超市 前 我 先 列 了 一 张 购物 单 。",
        targetPinyin = "Qù chāoshì qián wǒ xiān liè le yì zhāng gòuwù dān .",
        targetTranslation = "Sebelum ke supermarket saya membuat satu daftar belanja dulu.",
        correctAnswer = "Sebelum ke supermarket saya membuat satu daftar belanja dulu.",
        illustrationRes = 0,
        audioToSpeak = "去超市前我先列了一张购物单。",
        options = listOf(
            "Sebelum ke supermarket saya membuat satu daftar belanja dulu.",
            "Buku panduan ini dibagi menjadi dua jilid.",
            "Saluran air di dapur agak tersumbat hari ini.",
            "Anak-anak bermain di dekat tumpukan pasir pantai."
        )
    ),

    Exercise(
        id = "u180_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Yang kami pelajari semester ini adalah buku Mandarin jilid tiga.",
        targetHanzi = "我们 这 学期 学 的 是 汉语 第三 册 。",
        targetPinyin = "Wǒmen zhè xuéqī xué de shì Hànyǔ dìsān cè .",
        wordChips = listOf("我们:Wǒmen", "这:zhè", "学期:xuéqī", "学:xué", "的:de", "是:shì", "汉语:Hànyǔ", "第三:dìsān", "册:cè", "。:."),
        correctAnswer = "我们,这,学期,学,的,是,汉语,第三,册,。",
        illustrationRes = 0,
        audioToSpeak = "我们这学期学的是汉语第三册。"
    ),

    Exercise(
        id = "u180_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan periksa kembali tagihan dan uang kembalian Anda.",
        targetHanzi = "请 核对 一下 您 的 账 单 和 找零 。",
        targetPinyin = "Qǐng héduì yíxià nín de zhàng dān hé zhǎolíng .",
        wordChips = listOf("请:Qǐng", "核对:héduì", "一下:yíxià", "您:nín", "的:de", "账:zhàng", "单:dān", "和:hé", "找零:zhǎolíng", "。:."),
        correctAnswer = "请,核对,一下,您,的,账,单,和,找零,。",
        audioToSpeak = "请核对一下您的账单和找零。"
    ),

    Exercise(
        id = "u180_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Album gambar ini mengumpulkan banyak foto lama.",
        targetHanzi = "这 本 图画 册 收集 了 很多 老 照片 。",
        targetPinyin = "Zhè běn túhuà cè shōují le hěnduō lǎo zhàopiàn .",
        wordChips = listOf("这:Zhè", "本:běn", "图画:túhuà", "册:cè", "收集:shōují", "了:le", "很多:hěnduō", "老:lǎo", "照片:zhàopiàn", "。:."),
        correctAnswer = "这,本,图画,册,收集,了,很多,老,照片,。",
        audioToSpeak = "这本图画册收集了很多老照片。"
    )
)

val bab180Stage1Part2Exercises = listOf(
    Exercise(
        id = "u180_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "堵",
        targetPinyin = "dǔ",
        targetTranslation = "macet / tersumbat",
        correctAnswer = "macet / tersumbat",
        audioToSpeak = "堵",
        pictureOptions = listOf(
            PictureOption("u180_s1_p2_opt1_1", "macet / tersumbat", "", R.drawable.art_mod_wrong, true),
            PictureOption("u180_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u180_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u180_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u180_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "堆",
        targetPinyin = "duī",
        targetTranslation = "tumpukan",
        correctAnswer = "tumpukan",
        audioToSpeak = "堆",
        pictureOptions = listOf(
            PictureOption("u180_s1_p2_opt2_1", "tumpukan", "", R.drawable.art_fam_table, true),
            PictureOption("u180_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u180_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u180_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u180_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s1_p2_m3_1", "册", "cè", "jilid / buku"),
            MatchPairItem("u180_s1_p2_m3_2", "单", "dān", "tunggal / daftar"),
            MatchPairItem("u180_s1_p2_m3_3", "堵", "dǔ", "macet / tersumbat"),
            MatchPairItem("u180_s1_p2_m3_4", "堆", "duī", "tumpukan")
        )
    ),

    Exercise(
        id = "u180_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "macet / tersumbat",
        sentenceWithBlank = "堵 (________)",
        targetHanzi = "堵",
        targetPinyin = "dǔ",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "堵"
    ),

    Exercise(
        id = "u180_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumpukan",
        sentenceWithBlank = "堆 (________)",
        targetHanzi = "堆",
        targetPinyin = "duī",
        correctAnswer = "dui",
        keyboardKeys = listOf("d", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "堆"
    ),

    Exercise(
        id = "u180_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早 高峰 路上 太 堵 了 ， 坐 地铁 更 快 。",
        targetPinyin = "Zǎo gāofēng lùshàng tài dǔ le , zuò dìtiě gèng kuài .",
        targetTranslation = "Jam sibuk pagi jalanan terlalu macet, naik kereta bawah tanah lebih cepat.",
        correctAnswer = "Jam sibuk pagi jalanan terlalu macet, naik kereta bawah tanah lebih cepat.",
        audioToSpeak = "早高峰路上太堵了，坐地铁更快。",
        options = listOf(
            "Jam sibuk pagi jalanan terlalu macet, naik kereta bawah tanah lebih cepat.",
            "Di sudut kamar ada setumpuk buku majalah lama.",
            "Ia memesan kamar tunggal untuk perjalanan dinas ini.",
            "Perpustakaan baru saja membeli sepuluh jilid ensiklopedia."
        )
    ),

    Exercise(
        id = "u180_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "书桌 上 摆 着 一 大 堆 等待 整理 的 文件 。",
        targetPinyin = "Shūzhuō shàng bǎi zhe yí dà duī děngdài zhěnglǐ de wénjiàn .",
        targetTranslation = "Di atas meja kerja terdapat setumpuk besar dokumen yang menunggu dirapikan.",
        correctAnswer = "Di atas meja kerja terdapat setumpuk besar dokumen yang menunggu dirapikan.",
        illustrationRes = 0,
        audioToSpeak = "书桌上摆着一大堆等待整理的文件。",
        options = listOf(
            "Di atas meja kerja terdapat setumpuk besar dokumen yang menunggu dirapikan.",
            "Jalan menuju bandara tidak macet pagi ini.",
            "Tolong isi formulir pendaftaran ini dengan pena hitam.",
            "Jilid pertama novel ini sangat seru untuk dibaca."
        )
    ),

    Exercise(
        id = "u180_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan terjadi kecelakaan, mobil macet sampai beberapa kilometer.",
        targetHanzi = "前面 发生 了 事故 ， 车 堵 了 好 几 公里 。",
        targetPinyin = "Qiánmiàn fāshēng le shìgù , chē dǔ le hǎo jǐ gōnglǐ .",
        wordChips = listOf("前面:Qiánmiàn", "发生:fāshēng", "了:le", "事故:shìgù", "，:,", "车:chē", "堵:dǔ", "了:le", "好:hǎo", "几:jǐ", "公里:gōnglǐ", "。:."),
        correctAnswer = "前面,发生,了,事故,，,车,堵,了,好,几,公里,。",
        illustrationRes = 0,
        audioToSpeak = "前面发生了事故，车堵了好几公里。"
    ),

    Exercise(
        id = "u180_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya punya setumpuk pekerjaan rumah yang harus dikerjakan.",
        targetHanzi = "周末 我 有 一 堆 家务活 要 做 。",
        targetPinyin = "Zhōumò wǒ yǒu yì duī jiāwùhuó yào zuò .",
        wordChips = listOf("周末:Zhōumò", "我:wǒ", "有:yǒu", "一:yì", "堆:duī", "家务活:jiāwùhuó", "要:yào", "做:zuò", "。:."),
        correctAnswer = "周末,我,有,一,堆,家务活,要,做,。",
        audioToSpeak = "周末我有一堆家务活要做。"
    ),

    Exercise(
        id = "u180_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saluran pembuangan wastafel sepertinya tersumbat.",
        targetHanzi = "洗手池 的 下水道 好像 堵 住 了 。",
        targetPinyin = "Xǐshǒuchí de xiàshuǐdào hǎoxiàng dǔ zhù le .",
        wordChips = listOf("洗手池:Xǐshǒuchí", "的:de", "下水道:xiàshuǐdào", "好像:hǎoxiàng", "堵:dǔ", "住:zhù", "了:le", "。:."),
        correctAnswer = "洗手池,的,下水道,好像,堵,住,了,。",
        audioToSpeak = "洗手池的下水道好像堵住了。"
    )
)
