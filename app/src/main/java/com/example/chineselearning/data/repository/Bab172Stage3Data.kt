package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage3Part1Exercises = listOf(
    Exercise(
        id = "u172_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲话",
        targetPinyin = "jiǎnghuà",
        targetTranslation = "berbicara / berpidato",
        correctAnswer = "berbicara / berpidato",
        audioToSpeak = "讲话",
        pictureOptions = listOf(
            PictureOption("u172_s3_p1_opt1_1", "berbicara / berpidato", "", R.drawable.art_body_mouth, true),
            PictureOption("u172_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u172_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u172_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u172_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接触",
        targetPinyin = "jiēchù",
        targetTranslation = "bersentuhan / mengenal",
        correctAnswer = "bersentuhan / mengenal",
        audioToSpeak = "接触",
        pictureOptions = listOf(
            PictureOption("u172_s3_p1_opt2_1", "bersentuhan / mengenal", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u172_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u172_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u172_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u172_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s3_p1_m3_1", "讲话", "jiǎnghuà", "berbicara / berpidato"),
            MatchPairItem("u172_s3_p1_m3_2", "接触", "jiēchù", "bersentuhan / mengenal"),
            MatchPairItem("u172_s3_p1_m3_3", "近代", "jìndài", "zaman modern awal"),
            MatchPairItem("u172_s3_p1_m3_4", "联合", "liánhé", "bergabung / bekerja sama")
        )
    ),

    Exercise(
        id = "u172_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara / berpidato",
        sentenceWithBlank = "讲话 (________)",
        targetHanzi = "讲话",
        targetPinyin = "jiǎnghuà",
        correctAnswer = "jianghua",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "h", "u", "e", "o", "s", "t", "l"),
        audioToSpeak = "讲话"
    ),

    Exercise(
        id = "u172_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersentuhan / mengenal",
        sentenceWithBlank = "接触 (________)",
        targetHanzi = "接触",
        targetPinyin = "jiēchù",
        correctAnswer = "jiechu",
        keyboardKeys = listOf("j", "i", "e", "c", "h", "u", "a", "o", "n", "g", "s", "t"),
        audioToSpeak = "接触"
    ),

    Exercise(
        id = "u172_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "校长 在 开学 典礼 上 发表 了 热情 的 讲话 。",
        targetPinyin = "Xiàozhǎng zài kāixué diǎnlǐ shàng fābiǎo le rèqíng de jiǎnghuà .",
        targetTranslation = "Kepala sekolah menyampaikan pidato yang penuh semangat pada upacara pembukaan.",
        correctAnswer = "Kepala sekolah menyampaikan pidato yang penuh semangat pada upacara pembukaan.",
        audioToSpeak = "校长在开学典礼上发表了热情的讲话。",
        options = listOf(
            "Kepala sekolah menyampaikan pidato yang penuh semangat pada upacara pembukaan.",
            "Anak-anak sebaiknya jangan terlalu dini mengenal ponsel.",
            "Museum ini menyimpan banyak arsip sejarah zaman modern awal.",
            "Dua universitas itu bekerja sama mengadakan seminar internasional."
        )
    ),

    Exercise(
        id = "u172_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "通过 这 份 工作 ， 我 接触 到 了 各行各业 的 人 。",
        targetPinyin = "Tōngguò zhè fèn gōngzuò , wǒ jiēchù dào le gèhánggèyè de rén .",
        targetTranslation = "Melalui pekerjaan ini, saya mengenal orang-orang dari berbagai profesi.",
        correctAnswer = "Melalui pekerjaan ini, saya mengenal orang-orang dari berbagai profesi.",
        illustrationRes = 0,
        audioToSpeak = "通过这份工作，我接触到了各行各业的人。",
        options = listOf(
            "Melalui pekerjaan ini, saya mengenal orang-orang dari berbagai profesi.",
            "Ia berbicara dengan sangat sopan dan jelas.",
            "Buku ini membahas perkembangan sastra zaman modern awal.",
            "Beberapa organisasi bergabung membantu korban bencana."
        )
    ),

    Exercise(
        id = "u172_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia berbicara dengan sangat humoris, semua orang suka mendengarkannya.",
        targetHanzi = "他 讲话 非常 幽默 ， 大家 都 爱 听 。",
        targetPinyin = "Tā jiǎnghuà fēicháng yōumò , dàjiā dōu ài tīng .",
        wordChips = listOf("他:Tā", "讲话:jiǎnghuà", "非常:fēicháng", "幽默:yōumò", "，:,", "大家:dàjiā", "都:dōu", "爱:ài", "听:tīng", "。:."),
        correctAnswer = "他,讲话,非常,幽默,，,大家,都,爱,听,。",
        illustrationRes = 0,
        audioToSpeak = "他讲话非常幽默，大家都爱听。"
    ),

    Exercise(
        id = "u172_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya baru mulai mengenal fotografi setelah masuk kuliah.",
        targetHanzi = "我 是 上 大学 后 才 开始 接触 摄影 的 。",
        targetPinyin = "Wǒ shì shàng dàxué hòu cái kāishǐ jiēchù shèyǐng de .",
        wordChips = listOf("我:Wǒ", "是:shì", "上:shàng", "大学:dàxué", "后:hòu", "才:cái", "开始:kāishǐ", "接触:jiēchù", "摄影:shèyǐng", "的:de", "。:."),
        correctAnswer = "我,是,上,大学,后,才,开始,接触,摄影,的,。",
        audioToSpeak = "我是上大学后才开始接触摄影的。"
    ),

    Exercise(
        id = "u172_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mohon semuanya tenang, rapat segera dimulai dengan sambutan.",
        targetHanzi = "请 大家 安静 ， 会议 马上 开始 讲话 。",
        targetPinyin = "Qǐng dàjiā ānjìng , huìyì mǎshàng kāishǐ jiǎnghuà .",
        wordChips = listOf("请:Qǐng", "大家:dàjiā", "安静:ānjìng", "，:,", "会议:huìyì", "马上:mǎshàng", "开始:kāishǐ", "讲话:jiǎnghuà", "。:."),
        correctAnswer = "请,大家,安静,，,会议,马上,开始,讲话,。",
        audioToSpeak = "请大家安静，会议马上开始讲话。"
    )
)

val bab172Stage3Part2Exercises = listOf(
    Exercise(
        id = "u172_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近代",
        targetPinyin = "jìndài",
        targetTranslation = "zaman modern awal",
        correctAnswer = "zaman modern awal",
        audioToSpeak = "近代",
        pictureOptions = listOf(
            PictureOption("u172_s3_p2_opt1_1", "zaman modern awal", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u172_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u172_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u172_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u172_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "联合",
        targetPinyin = "liánhé",
        targetTranslation = "bergabung / bekerja sama",
        correctAnswer = "bergabung / bekerja sama",
        audioToSpeak = "联合",
        pictureOptions = listOf(
            PictureOption("u172_s3_p2_opt2_1", "bergabung / bekerja sama", "", R.drawable.art_rel_care, true),
            PictureOption("u172_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u172_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u172_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u172_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s3_p2_m3_1", "讲话", "jiǎnghuà", "berbicara / berpidato"),
            MatchPairItem("u172_s3_p2_m3_2", "接触", "jiēchù", "bersentuhan / mengenal"),
            MatchPairItem("u172_s3_p2_m3_3", "近代", "jìndài", "zaman modern awal"),
            MatchPairItem("u172_s3_p2_m3_4", "联合", "liánhé", "bergabung / bekerja sama")
        )
    ),

    Exercise(
        id = "u172_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "zaman modern awal",
        sentenceWithBlank = "近代 (________)",
        targetHanzi = "近代",
        targetPinyin = "jìndài",
        correctAnswer = "jindai",
        keyboardKeys = listOf("j", "i", "n", "d", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "近代"
    ),

    Exercise(
        id = "u172_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergabung / bekerja sama",
        sentenceWithBlank = "联合 (________)",
        targetHanzi = "联合",
        targetPinyin = "liánhé",
        correctAnswer = "lianhe",
        keyboardKeys = listOf("l", "i", "a", "n", "h", "e", "o", "u", "g", "s", "t", "m"),
        audioToSpeak = "联合"
    ),

    Exercise(
        id = "u172_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 对 中国 近代 历史 非常 感 兴趣 。",
        targetPinyin = "Tā duì Zhōngguó jìndài lìshǐ fēicháng gǎn xìngqù .",
        targetTranslation = "Ia sangat tertarik pada sejarah zaman modern awal Tiongkok.",
        correctAnswer = "Ia sangat tertarik pada sejarah zaman modern awal Tiongkok.",
        audioToSpeak = "他对中国近代历史非常感兴趣。",
        options = listOf(
            "Ia sangat tertarik pada sejarah zaman modern awal Tiongkok.",
            "Kedua perusahaan bekerja sama meluncurkan layanan baru.",
            "Ia jarang berbicara di depan umum.",
            "Pekerjaan ini membuat saya sering berhubungan dengan pelanggan."
        )
    ),

    Exercise(
        id = "u172_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "两 家 机构 联合 举办 了 这 次 科技 展 。",
        targetPinyin = "Liǎng jiā jīgòu liánhé jǔbàn le zhè cì kējì zhǎn .",
        targetTranslation = "Dua lembaga bekerja sama menyelenggarakan pameran teknologi ini.",
        correctAnswer = "Dua lembaga bekerja sama menyelenggarakan pameran teknologi ini.",
        illustrationRes = 0,
        audioToSpeak = "两家机构联合举办了这次科技展。",
        options = listOf(
            "Dua lembaga bekerja sama menyelenggarakan pameran teknologi ini.",
            "Gedung tua ini dibangun pada zaman modern awal.",
            "Suara pembicara itu terdengar sangat jelas.",
            "Saya ingin mengenal lebih banyak budaya lokal."
        )
    ),

    Exercise(
        id = "u172_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bangunan ini mempertahankan gaya zaman modern awal.",
        targetHanzi = "这 座 建筑 保留 了 近代 的 风格 。",
        targetPinyin = "Zhè zuò jiànzhù bǎoliú le jìndài de fēnggé .",
        wordChips = listOf("这:Zhè", "座:zuò", "建筑:jiànzhù", "保留:bǎoliú", "了:le", "近代:jìndài", "的:de", "风格:fēnggé", "。:."),
        correctAnswer = "这,座,建筑,保留,了,近代,的,风格,。",
        illustrationRes = 0,
        audioToSpeak = "这座建筑保留了近代的风格。"
    ),

    Exercise(
        id = "u172_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami memutuskan menggabungkan beberapa komunitas untuk melakukan kegiatan sosial bersama.",
        targetHanzi = "我们 决定 联合 几 个 社区 一起 做 公益 。",
        targetPinyin = "Wǒmen juédìng liánhé jǐ ge shèqū yìqǐ zuò gōngyì .",
        wordChips = listOf("我们:Wǒmen", "决定:juédìng", "联合:liánhé", "几:jǐ", "个:ge", "社区:shèqū", "一起:yìqǐ", "做:zuò", "公益:gōngyì", "。:."),
        correctAnswer = "我们,决定,联合,几,个,社区,一起,做,公益,。",
        audioToSpeak = "我们决定联合几个社区一起做公益。"
    ),

    Exercise(
        id = "u172_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika berbagai pihak bersatu, masalah jadi mudah diselesaikan.",
        targetHanzi = "多 方 联合 起来 ， 问题 就 容易 解决 了 。",
        targetPinyin = "Duō fāng liánhé qǐlái , wèntí jiù róngyì jiějué le .",
        wordChips = listOf("多:Duō", "方:fāng", "联合:liánhé", "起来:qǐlái", "，:,", "问题:wèntí", "就:jiù", "容易:róngyì", "解决:jiějué", "了:le", "。:."),
        correctAnswer = "多,方,联合,起来,，,问题,就,容易,解决,了,。",
        audioToSpeak = "多方联合起来，问题就容易解决了。"
    )
)
