package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab201Stage1Part1Exercises = listOf(
    Exercise(
        id = "u201_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她周末经常参加社区公益活动",
        targetPinyin = "Tā zhōumò jīngcháng cānjiā shèqū gōngyì huódòng",
        targetTranslation = "Dia akhir pekan sering ikut kegiatan sosial komunitas.",
        dialogueSpeakerText = "许多爱心人士为灾区积极捐款",
        dialogueSpeakerPinyin = "Xǔduō àixīn rénshì wèi zāiqū jījí juānkuǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("周末:zhōumò", "社区:shèqū", "参加:cānjiā", "公益:gōngyì", "她:Tā", "活动:huódòng", "经常:jīngcháng"),
        correctAnswer = "她,周末,经常,参加,社区,公益,活动",
        audioToSpeak = "她周末经常参加社区公益活动"
    ),
    Exercise(
        id = "u201_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "许多爱心人士为灾区积极捐款",
        targetPinyin = "Xǔduō àixīn rénshì wèi zāiqū jījí juānkuǎn",
        targetTranslation = "Banyak dermawan aktif menyumbang dana untuk daerah bencana.",
        dialogueSpeakerText = "她周末经常参加社区公益活动",
        dialogueSpeakerPinyin = "Tā zhōumò jīngcháng cānjiā shèqū gōngyì huódòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("为:wèi", "捐款:juānkuǎn", "积极:jījí", "灾区:zāiqū", "许多:Xǔduō", "人士:rénshì", "爱心:àixīn"),
        correctAnswer = "许多,爱心,人士,为,灾区,积极,捐款",
        audioToSpeak = "许多爱心人士为灾区积极捐款"
    ),
    Exercise(
        id = "u201_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她周末经常参加社区公益活动",
        targetPinyin = "Tā zhōumò jīngcháng cānjiā shèqū gōngyì huódòng",
        targetTranslation = "Dia akhir pekan sering ikut kegiatan sosial komunitas.",
        sentenceWithBlank = "____ 周末 经常 参加 社区 公益 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "活动:huódòng", "周末:zhōumò", "社区:shèqū"),
        correctAnswer = "她,活动",
        audioToSpeak = "她周末经常参加社区公益活动"
    ),
    Exercise(
        id = "u201_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "许多爱心人士为灾区积极捐款",
        targetPinyin = "Xǔduō àixīn rénshì wèi zāiqū jījí juānkuǎn",
        targetTranslation = "Banyak dermawan aktif menyumbang dana untuk daerah bencana.",
        sentenceWithBlank = "____ 爱心 人士 为 灾区 积极 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("许多:Xǔduō", "捐款:juānkuǎn", "为:wèi", "积极:jījí"),
        correctAnswer = "许多,捐款",
        audioToSpeak = "许多爱心人士为灾区积极捐款"
    ),
    Exercise(
        id = "u201_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公益",
        targetPinyin = "gōngyì",
        targetTranslation = "kegiatan sosial",
        correctAnswer = "kegiatan sosial",
        audioToSpeak = "公益",
        pictureOptions = listOf(
            PictureOption("u201_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u201_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u201_s1_p1_opt1_1", "kegiatan sosial", "", R.drawable.art_rel_care, true),
            PictureOption("u201_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u201_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捐款",
        targetPinyin = "juānkuǎn",
        targetTranslation = "menyumbang uang / donasi",
        correctAnswer = "menyumbang uang / donasi",
        audioToSpeak = "捐款",
        pictureOptions = listOf(
            PictureOption("u201_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u201_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u201_s1_p1_opt2_1", "menyumbang uang / donasi", "", R.drawable.art_yuan_currency, true),
            PictureOption("u201_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u201_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捐赠",
        targetPinyin = "juānzèng",
        targetTranslation = "mendonasikan / menghibahkan",
        correctAnswer = "mendonasikan / menghibahkan",
        audioToSpeak = "捐赠",
        pictureOptions = listOf(
            PictureOption("u201_s1_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u201_s1_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u201_s1_p1_q3_pc1_opt2", "mendonasikan / menghibahkan", "", R.drawable.art_rel_care, true),
            PictureOption("u201_s1_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u201_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s1_p1_m3_1", "公益", "gōngyì", "kegiatan sosial"),
            MatchPairItem("u201_s1_p1_m3_2", "捐款", "juānkuǎn", "menyumbang uang / donasi"),
            MatchPairItem("u201_s1_p1_m3_3", "捐赠", "juānzèng", "mendonasikan / menghibahkan")
        )
    ),

    Exercise(
        id = "u201_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kegiatan sosial",
        sentenceWithBlank = "公益 (________)",
        targetHanzi = "公益",
        targetPinyin = "gōngyì",
        correctAnswer = "gongyi",
        keyboardKeys = listOf("g", "o", "n", "y", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "公益"
    ),

    Exercise(
        id = "u201_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyumbang uang / donasi",
        sentenceWithBlank = "捐款 (________)",
        targetHanzi = "捐款",
        targetPinyin = "juānkuǎn",
        correctAnswer = "juankuan",
        keyboardKeys = listOf("j", "u", "a", "n", "k", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "捐款"
    ),

    Exercise(
        id = "u201_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 周末 经常 参加 社区 公益 活动",
        targetPinyin = "Tā zhōumò jīngcháng cānjiā shèqū gōngyì huódòng",
        targetTranslation = "Dia akhir pekan sering ikut kegiatan sosial komunitas.",
        correctAnswer = "Dia akhir pekan sering ikut kegiatan sosial komunitas.",
        audioToSpeak = "她周末经常参加社区公益活动",
        options = listOf(
            "Dia akhir pekan sering ikut kegiatan sosial komunitas.",
            "Tunjangan kesejahteraan karyawan perusahaan ini sangat baik.",
            "Pemerintah memberi subsidi untuk pembelian mobil energi baru.",
            "Bantuan pendidikan menolong banyak keluarga miskin memperbaiki hidup."
        )
    ),

    Exercise(
        id = "u201_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "许多 爱心 人士 为 灾区 积极 捐款",
        targetPinyin = "Xǔduō àixīn rénshì wèi zāiqū jījí juānkuǎn",
        targetTranslation = "Banyak dermawan aktif menyumbang dana untuk daerah bencana.",
        correctAnswer = "Banyak dermawan aktif menyumbang dana untuk daerah bencana.",
        illustrationRes = 0,
        audioToSpeak = "许多爱心人士为灾区积极捐款",
        options = listOf(
            "Banyak dermawan aktif menyumbang dana untuk daerah bencana.",
            "Bantuan pendidikan menolong banyak keluarga miskin memperbaiki hidup.",
            "Perusahaan setiap bulan memberi tunjangan transport dan makan.",
            "Gotong royong antartetangga membuat komunitas lebih hangat."
        )
    ),

    Exercise(
        id = "u201_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia akhir pekan sering ikut kegiatan sosial komunitas.",
        targetHanzi = "她 周末 经常 参加 社区 公益 活动",
        targetPinyin = "Tā zhōumò jīngcháng cānjiā shèqū gōngyì huódòng",
        wordChips = listOf("周末:zhōumò", "社区:shèqū", "参加:cānjiā", "公益:gōngyì", "她:Tā", "活动:huódòng", "经常:jīngcháng"),
        correctAnswer = "她,周末,经常,参加,社区,公益,活动",
        illustrationRes = 0,
        audioToSpeak = "她周末经常参加社区公益活动"
    ),

    Exercise(
        id = "u201_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak dermawan aktif menyumbang dana untuk daerah bencana.",
        targetHanzi = "许多 爱心 人士 为 灾区 积极 捐款",
        targetPinyin = "Xǔduō àixīn rénshì wèi zāiqū jījí juānkuǎn",
        wordChips = listOf("为:wèi", "捐款:juānkuǎn", "积极:jījí", "灾区:zāiqū", "许多:Xǔduō", "人士:rénshì", "爱心:àixīn"),
        correctAnswer = "许多,爱心,人士,为,灾区,积极,捐款",
        audioToSpeak = "许多爱心人士为灾区积极捐款"
    )
)

val bab201Stage1Part2Exercises = listOf(
    Exercise(
        id = "u201_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捐款",
        targetPinyin = "juānkuǎn",
        targetTranslation = "menyumbang uang / donasi",
        correctAnswer = "menyumbang uang / donasi",
        audioToSpeak = "捐款",
        pictureOptions = listOf(
            PictureOption("u201_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u201_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u201_s1_p2_opt1_1", "menyumbang uang / donasi", "", R.drawable.art_yuan_currency, true),
            PictureOption("u201_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u201_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捐赠",
        targetPinyin = "juānzèng",
        targetTranslation = "mendonasikan / menghibahkan",
        correctAnswer = "mendonasikan / menghibahkan",
        audioToSpeak = "捐赠",
        pictureOptions = listOf(
            PictureOption("u201_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u201_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u201_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u201_s1_p2_opt2_1", "mendonasikan / menghibahkan", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u201_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公益",
        targetPinyin = "gōngyì",
        targetTranslation = "kegiatan sosial",
        correctAnswer = "kegiatan sosial",
        audioToSpeak = "公益",
        pictureOptions = listOf(
            PictureOption("u201_s1_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u201_s1_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u201_s1_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u201_s1_p2_q3_pc1_opt4", "kegiatan sosial", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u201_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s1_p2_m3_1", "公益", "gōngyì", "kegiatan sosial"),
            MatchPairItem("u201_s1_p2_m3_2", "捐款", "juānkuǎn", "menyumbang uang / donasi"),
            MatchPairItem("u201_s1_p2_m3_3", "捐赠", "juānzèng", "mendonasikan / menghibahkan")
        )
    ),

    Exercise(
        id = "u201_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyumbang uang / donasi",
        sentenceWithBlank = "捐款 (________)",
        targetHanzi = "捐款",
        targetPinyin = "juānkuǎn",
        correctAnswer = "juankuan",
        keyboardKeys = listOf("j", "u", "a", "n", "k", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "捐款"
    ),

    Exercise(
        id = "u201_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendonasikan / menghibahkan",
        sentenceWithBlank = "捐赠 (________)",
        targetHanzi = "捐赠",
        targetPinyin = "juānzèng",
        correctAnswer = "juanzeng",
        keyboardKeys = listOf("j", "u", "a", "n", "z", "e", "g", "i", "o", "h", "s", "t"),
        audioToSpeak = "捐赠"
    ),

    Exercise(
        id = "u201_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 把 闲置 的 图书 捐赠 给 了 乡村 学校",
        targetPinyin = "Wǒmen bǎ xiánzhì de túshū juānzèng gěi le xiāngcūn xuéxiào",
        targetTranslation = "Kami mendonasikan buku tak terpakai ke sekolah desa.",
        correctAnswer = "Kami mendonasikan buku tak terpakai ke sekolah desa.",
        audioToSpeak = "我们把闲置的图书捐赠给了乡村学校",
        options = listOf(
            "Kami mendonasikan buku tak terpakai ke sekolah desa.",
            "Pemerintah memberi subsidi untuk pembelian mobil energi baru.",
            "Bantuan pendidikan menolong banyak keluarga miskin memperbaiki hidup.",
            "Perusahaan setiap bulan memberi tunjangan transport dan makan."
        )
    ),

    Exercise(
        id = "u201_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 企业 长期 支持 环保 公益 事业",
        targetPinyin = "Zhè jiā qǐyè chángqī zhīchí huánbǎo gōngyì shìyè",
        targetTranslation = "Perusahaan ini lama mendukung kegiatan sosial lingkungan.",
        correctAnswer = "Perusahaan ini lama mendukung kegiatan sosial lingkungan.",
        illustrationRes = 0,
        audioToSpeak = "这家企业长期支持环保公益事业",
        options = listOf(
            "Perusahaan ini lama mendukung kegiatan sosial lingkungan.",
            "Perusahaan setiap bulan memberi tunjangan transport dan makan.",
            "Gotong royong antartetangga membuat komunitas lebih hangat.",
            "Relawan menolong seekor kucing liar yang terluka."
        )
    ),

    Exercise(
        id = "u201_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami mendonasikan buku tak terpakai ke sekolah desa.",
        targetHanzi = "我们 把 闲置 的 图书 捐赠 给 了 乡村 学校",
        targetPinyin = "Wǒmen bǎ xiánzhì de túshū juānzèng gěi le xiāngcūn xuéxiào",
        wordChips = listOf("捐赠:juānzèng", "了:le", "闲置:xiánzhì", "把:bǎ", "我们:Wǒmen", "图书:túshū", "学校:xuéxiào", "的:de", "给:gěi", "乡村:xiāngcūn"),
        correctAnswer = "我们,把,闲置,的,图书,捐赠,给,了,乡村,学校",
        illustrationRes = 0,
        audioToSpeak = "我们把闲置的图书捐赠给了乡村学校"
    ),

    Exercise(
        id = "u201_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan ini lama mendukung kegiatan sosial lingkungan.",
        targetHanzi = "这 家 企业 长期 支持 环保 公益 事业",
        targetPinyin = "Zhè jiā qǐyè chángqī zhīchí huánbǎo gōngyì shìyè",
        wordChips = listOf("事业:shìyè", "企业:qǐyè", "家:jiā", "长期:chángqī", "环保:huánbǎo", "这:Zhè", "支持:zhīchí", "公益:gōngyì"),
        correctAnswer = "这,家,企业,长期,支持,环保,公益,事业",
        audioToSpeak = "这家企业长期支持环保公益事业"
    )
)
