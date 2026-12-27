package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage3Part1Exercises = listOf(
    Exercise(
        id = "u170_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广大",
        targetPinyin = "guǎngdà",
        targetTranslation = "luas / khalayak ramai",
        correctAnswer = "luas / khalayak ramai",
        audioToSpeak = "广大",
        pictureOptions = listOf(
            PictureOption("u170_s3_p1_opt1_1", "luas / khalayak ramai", "", R.drawable.art_edu_school, true),
            PictureOption("u170_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u170_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u170_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u170_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "立即",
        targetPinyin = "lìjí",
        targetTranslation = "segera / langsung",
        correctAnswer = "segera / langsung",
        audioToSpeak = "立即",
        pictureOptions = listOf(
            PictureOption("u170_s3_p1_opt2_1", "segera / langsung", "", R.drawable.art_cal_today, true),
            PictureOption("u170_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u170_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u170_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u170_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s3_p1_m3_1", "广大", "guǎngdà", "luas / khalayak ramai"),
            MatchPairItem("u170_s3_p1_m3_2", "立即", "lìjí", "segera / langsung"),
            MatchPairItem("u170_s3_p1_m3_3", "媒体", "méitǐ", "media massa"),
            MatchPairItem("u170_s3_p1_m3_4", "上传", "shàngchuán", "mengunggah")
        )
    ),

    Exercise(
        id = "u170_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luas / khalayak ramai",
        sentenceWithBlank = "广大 (________)",
        targetHanzi = "广大",
        targetPinyin = "guǎngdà",
        correctAnswer = "guangda",
        keyboardKeys = listOf("g", "u", "a", "n", "d", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "广大"
    ),

    Exercise(
        id = "u170_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segera / langsung",
        sentenceWithBlank = "立即 (________)",
        targetHanzi = "立即",
        targetPinyin = "lìjí",
        correctAnswer = "liji",
        keyboardKeys = listOf("l", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "立即"
    ),

    Exercise(
        id = "u170_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 档 节目 深受 广大 观众 的 喜爱 。",
        targetPinyin = "Zhè dàng jiémù shēnshòu guǎngdà guānzhòng de xǐ'ài .",
        targetTranslation = "Acara ini sangat disukai oleh khalayak penonton luas.",
        correctAnswer = "Acara ini sangat disukai oleh khalayak penonton luas.",
        audioToSpeak = "这档节目深受广大观众的喜爱。",
        options = listOf(
            "Acara ini sangat disukai oleh khalayak penonton luas.",
            "Begitu mendengar kabar itu, ia segera berangkat ke lokasi.",
            "Banyak media meliput festival budaya tahun ini.",
            "Saya sudah mengunggah video wawancara ke situs web."
        )
    ),

    Exercise(
        id = "u170_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "收到 通知 后 ， 请 立即 回复 邮件 。",
        targetPinyin = "Shōudào tōngzhī hòu , qǐng lìjí huífù yóujiàn .",
        targetTranslation = "Setelah menerima pemberitahuan, harap segera membalas email.",
        correctAnswer = "Setelah menerima pemberitahuan, harap segera membalas email.",
        illustrationRes = 0,
        audioToSpeak = "收到通知后，请立即回复邮件。",
        options = listOf(
            "Setelah menerima pemberitahuan, harap segera membalas email.",
            "Kebijakan baru ini mendapat dukungan masyarakat luas.",
            "Media sosial mengubah cara orang membaca berita.",
            "File laporan ini gagal diunggah karena sinyal lemah."
        )
    ),

    Exercise(
        id = "u170_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami berharap dapat mendengar masukan berharga dari para pembaca luas.",
        targetHanzi = "我们 希望 听取 广大 读者 的 宝贵 意见 。",
        targetPinyin = "Wǒmen xīwàng tīngqǔ guǎngdà dúzhě de bǎoguì yìjiàn .",
        wordChips = listOf("我们:Wǒmen", "希望:xīwàng", "听取:tīngqǔ", "广大:guǎngdà", "读者:dúzhě", "的:de", "宝贵:bǎoguì", "意见:yìjiàn", "。:."),
        correctAnswer = "我们,希望,听取,广大,读者,的,宝贵,意见,。",
        illustrationRes = 0,
        audioToSpeak = "我们希望听取广大读者的宝贵意见。"
    ),

    Exercise(
        id = "u170_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah menemukan kesalahan, editor segera melakukan perbaikan.",
        targetHanzi = "发现 错误 后 ， 编辑 立即 做 了 修改 。",
        targetPinyin = "Fāxiàn cuòwù hòu , biānjí lìjí zuò le xiūgǎi .",
        wordChips = listOf("发现:Fāxiàn", "错误:cuòwù", "后:hòu", "，:,", "编辑:biānjí", "立即:lìjí", "做:zuò", "了:le", "修改:xiūgǎi", "。:."),
        correctAnswer = "发现,错误,后,，,编辑,立即,做,了,修改,。",
        audioToSpeak = "发现错误后，编辑立即做了修改。"
    ),

    Exercise(
        id = "u170_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong kamu segera hubungi wartawan di lokasi.",
        targetHanzi = "请 你 立即 联系 现场 的 记者 。",
        targetPinyin = "Qǐng nǐ lìjí liánxì xiànchǎng de jìzhě .",
        wordChips = listOf("请:Qǐng", "你:nǐ", "立即:lìjí", "联系:liánxì", "现场:xiànchǎng", "的:de", "记者:jìzhě", "。:."),
        correctAnswer = "请,你,立即,联系,现场,的,记者,。",
        audioToSpeak = "请你立即联系现场的记者。"
    )
)

val bab170Stage3Part2Exercises = listOf(
    Exercise(
        id = "u170_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "媒体",
        targetPinyin = "méitǐ",
        targetTranslation = "media massa",
        correctAnswer = "media massa",
        audioToSpeak = "媒体",
        pictureOptions = listOf(
            PictureOption("u170_s3_p2_opt1_1", "media massa", "", R.drawable.art_digi_camera, true),
            PictureOption("u170_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u170_s3_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u170_s3_p2_opt1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u170_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上传",
        targetPinyin = "shàngchuán",
        targetTranslation = "mengunggah",
        correctAnswer = "mengunggah",
        audioToSpeak = "上传",
        pictureOptions = listOf(
            PictureOption("u170_s3_p2_opt2_1", "mengunggah", "", R.drawable.art_pos_up, true),
            PictureOption("u170_s3_p2_opt2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u170_s3_p2_opt2_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u170_s3_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u170_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s3_p2_m3_1", "广大", "guǎngdà", "luas / khalayak ramai"),
            MatchPairItem("u170_s3_p2_m3_2", "立即", "lìjí", "segera / langsung"),
            MatchPairItem("u170_s3_p2_m3_3", "媒体", "méitǐ", "media massa"),
            MatchPairItem("u170_s3_p2_m3_4", "上传", "shàngchuán", "mengunggah")
        )
    ),

    Exercise(
        id = "u170_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "media massa",
        sentenceWithBlank = "媒体 (________)",
        targetHanzi = "媒体",
        targetPinyin = "méitǐ",
        correctAnswer = "meiti",
        keyboardKeys = listOf("m", "e", "i", "t", "a", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "媒体"
    ),

    Exercise(
        id = "u170_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengunggah",
        sentenceWithBlank = "上传 (________)",
        targetHanzi = "上传",
        targetPinyin = "shàngchuán",
        correctAnswer = "shangchuan",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "c", "u", "e", "i", "o", "t", "l"),
        audioToSpeak = "上传"
    ),

    Exercise(
        id = "u170_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多家 媒体 对 这 次 公益 活动 进行 了 报道 。",
        targetPinyin = "Duōjiā méitǐ duì zhè cì gōngyì huódòng jìnxíng le bàodào .",
        targetTranslation = "Banyak media meliput kegiatan sosial ini.",
        correctAnswer = "Banyak media meliput kegiatan sosial ini.",
        audioToSpeak = "多家媒体对这次公益活动进行了报道。",
        options = listOf(
            "Banyak media meliput kegiatan sosial ini.",
            "Saya baru saja mengunggah foto kegiatan ke grup.",
            "Layanan ini terbuka bagi seluruh masyarakat luas.",
            "Harap segera konfirmasi kehadiran Anda hari ini."
        )
    ),

    Exercise(
        id = "u170_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 已经 把 演讲 视频 上传 到 网上 了 。",
        targetPinyin = "Wǒ yǐjīng bǎ yǎnjiǎng shìpín shàngchuán dào wǎngshàng le .",
        targetTranslation = "Saya sudah mengunggah video pidato ke internet.",
        correctAnswer = "Saya sudah mengunggah video pidato ke internet.",
        illustrationRes = 0,
        audioToSpeak = "我已经把演讲视频上传到网上了。",
        options = listOf(
            "Saya sudah mengunggah video pidato ke internet.",
            "Media cetak sekarang bersaing ketat dengan media digital.",
            "Program ini ditujukan bagi para pelajar luas.",
            "Mereka langsung menuju kantor berita setelah rapat selesai."
        )
    ),

    Exercise(
        id = "u170_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang banyak anak muda membaca berita melalui media sosial.",
        targetHanzi = "现在 很 多 年轻人 通过 社交 媒体 看 新闻 。",
        targetPinyin = "Xiànzài hěn duō niánqīngrén tōngguò shèjiāo méitǐ kàn xīnwén .",
        wordChips = listOf("现在:Xiànzài", "很:hěn", "多:duō", "年轻人:niánqīngrén", "通过:tōngguò", "社交:shèjiāo", "媒体:méitǐ", "看:kàn", "新闻:xīnwén", "。:."),
        correctAnswer = "现在,很,多,年轻人,通过,社交,媒体,看,新闻,。",
        illustrationRes = 0,
        audioToSpeak = "现在很多年轻人通过社交媒体看新闻。"
    ),

    Exercise(
        id = "u170_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong unggah karyamu sebelum malam ini.",
        targetHanzi = "请 在 今晚 之前 上传 你 的 作品 。",
        targetPinyin = "Qǐng zài jīnwǎn zhīqián shàngchuán nǐ de zuòpǐn .",
        wordChips = listOf("请:Qǐng", "在:zài", "今晚:jīnwǎn", "之前:zhīqián", "上传:shàngchuán", "你:nǐ", "的:de", "作品:zuòpǐn", "。:."),
        correctAnswer = "请,在,今晚,之前,上传,你,的,作品,。",
        audioToSpeak = "请在今晚之前上传你的作品。"
    ),

    Exercise(
        id = "u170_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Internetnya terlalu lambat, gambar ini diunggah lama sekali.",
        targetHanzi = "网速 太 慢 了 ， 这 张 图片 上传 了 半天 。",
        targetPinyin = "Wǎngsù tài màn le , zhè zhāng túpiàn shàngchuán le bàntiān .",
        wordChips = listOf("网速:Wǎngsù", "太:tài", "慢:màn", "了:le", "，:,", "这:zhè", "张:zhāng", "图片:túpiàn", "上传:shàngchuán", "了:le", "半天:bàntiān", "。:."),
        correctAnswer = "网速,太,慢,了,，,这,张,图片,上传,了,半天,。",
        audioToSpeak = "网速太慢了，这张图片上传了半天。"
    )
)
