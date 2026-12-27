package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage3Part1Exercises = listOf(
    Exercise(
        id = "u169_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公布",
        targetPinyin = "gōngbù",
        targetTranslation = "mengumumkan resmi",
        correctAnswer = "mengumumkan resmi",
        audioToSpeak = "公布",
        pictureOptions = listOf(
            PictureOption("u169_s3_p1_opt1_1", "mengumumkan resmi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u169_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u169_s3_p1_opt1_3", "baju", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u169_s3_p1_opt1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u169_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公务员",
        targetPinyin = "gōngwùyuán",
        targetTranslation = "pegawai negeri sipil",
        correctAnswer = "pegawai negeri sipil",
        audioToSpeak = "公务员",
        pictureOptions = listOf(
            PictureOption("u169_s3_p1_opt2_1", "pegawai negeri sipil", "", R.drawable.art_work_gentleman, true),
            PictureOption("u169_s3_p1_opt2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u169_s3_p1_opt2_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u169_s3_p1_opt2_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u169_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s3_p1_m3_1", "公布", "gōngbù", "mengumumkan resmi"),
            MatchPairItem("u169_s3_p1_m3_2", "公务员", "gōngwùyuán", "pegawai negeri sipil"),
            MatchPairItem("u169_s3_p1_m3_3", "公寓", "gōngyù", "apartemen"),
            MatchPairItem("u169_s3_p1_m3_4", "共享", "gòngxiǎng", "berbagi bersama")
        )
    ),

    Exercise(
        id = "u169_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengumumkan resmi",
        sentenceWithBlank = "公布 (________)",
        targetHanzi = "公布",
        targetPinyin = "gōngbù",
        correctAnswer = "gongbu",
        keyboardKeys = listOf("g", "o", "n", "b", "u", "w", "y", "a", "x", "i", "e", "s"),
        audioToSpeak = "公布"
    ),

    Exercise(
        id = "u169_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pegawai negeri sipil",
        sentenceWithBlank = "公务员 (________)",
        targetHanzi = "公务员",
        targetPinyin = "gōngwùyuán",
        correctAnswer = "gongwuyuan",
        keyboardKeys = listOf("g", "o", "n", "w", "u", "y", "a", "b", "x", "i", "e", "s"),
        audioToSpeak = "公务员"
    ),

    Exercise(
        id = "u169_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "官方 网站 已经 公布 了 今年 的 考试 成绩 。",
        targetPinyin = "Guānfāng wǎngzhàn yǐjīng gōngbù le jīnnián de kǎoshì chéngjì .",
        targetTranslation = "Situs web resmi telah mengumumkan hasil ujian tahun ini.",
        correctAnswer = "Situs web resmi telah mengumumkan hasil ujian tahun ini.",
        audioToSpeak = "官方网站已经公布了今年的考试成绩。",
        options = listOf(
            "Situs web resmi telah mengumumkan hasil ujian tahun ini.",
            "Kakak saya bekerja keras mempersiapkan ujian pegawai negeri sipil.",
            "Apartemen di dekat stasiun kereta sangat diminati kaum muda.",
            "Sepeda berbagi memudahkan warga menempuh jarak pendek di kota."
        )
    ),

    Exercise(
        id = "u169_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "作为 一 名 公务员 ， 应当 诚心诚意 为 群众 服务 。",
        targetPinyin = "Zuòwéi yì míng gōngwùyuán , yīngdāng chéngxīnchéngyì wèi qúnzhòng fúwù .",
        targetTranslation = "Sebagai seorang pegawai negeri sipil, seharusnya melayani masyarakat dengan sepenuh hati.",
        correctAnswer = "Sebagai seorang pegawai negeri sipil, seharusnya melayani masyarakat dengan sepenuh hati.",
        illustrationRes = 0,
        audioToSpeak = "作为一名公务员，应当诚心诚意为群众服务。",
        options = listOf(
            "Sebagai seorang pegawai negeri sipil, seharusnya melayani masyarakat dengan sepenuh hati.",
            "Daftar penerima beasiswa akan diumumkan secara resmi besok pagi.",
            "Kami menyewa apartemen dua kamar di dekat pusat kota.",
            "Sumber daya pendidikan daring kini dapat dibagi bersama secara luas."
        )
    ),

    Exercise(
        id = "u169_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemerintah kota mengumumkan jadwal libur resmi melalui media massa.",
        targetHanzi = "市政府 通过 媒体 公布 了 法定 节假日 安排 。",
        targetPinyin = "Shìzhèngfǔ tōngguò méitǐ gōngbù le fǎdìng jiéjiàrì ānpái .",
        wordChips = listOf("市政府:Shìzhèngfǔ", "通过:tōngguò", "媒体:méitǐ", "公布:gōngbù", "了:le", "法定:fǎdìng", "节假日:jiéjiàrì", "安排:ānpái", "。:."),
        correctAnswer = "市政府,通过,媒体,公布,了,法定,节假日,安排,。",
        illustrationRes = 0,
        audioToSpeak = "市政府通过媒体公布了法定节假日安排。"
    ),

    Exercise(
        id = "u169_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap tahun banyak lulusan universitas mendaftar seleksi pegawai negeri sipil.",
        targetHanzi = "每年 都 有 许多 毕业生 参加 公务员 考试 。",
        targetPinyin = "Měinián dōu yǒu xǔduō bìyèshēng cānjiā gōngwùyuán kǎoshì .",
        wordChips = listOf("每年:Měinián", "都:dōu", "有:yǒu", "许多:xǔduō", "毕业生:bìyèshēng", "参加:cānjiā", "公务员:gōngwùyuán", "考试:kǎoshì", "。:."),
        correctAnswer = "每年,都,有,许多,毕业生,参加,公务员,考试,。",
        audioToSpeak = "每年都有许多毕业生参加公务员考试。"
    ),

    Exercise(
        id = "u169_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kementerian telah mengumumkan rincian kebijakan subsidi baru secara terbuka.",
        targetHanzi = "相关 部门 已 向 社会 公布 了 新 补贴 细则 。",
        targetPinyin = "Xiāngguān bùmén yǐ xiàng shèhuì gōngbù le xīn bǔtiē xìzé .",
        wordChips = listOf("相关:Xiāngguān", "部门:bùmén", "已:yǐ", "向:xiàng", "社会:shèhuì", "公布:gōngbù", "了:le", "新:xīn", "补贴:bǔtiē", "细则:xìzé", "。:."),
        correctAnswer = "相关,部门,已,向,社会,公布,了,新,补贴,细则,。",
        audioToSpeak = "相关部门已向社会公布了新补贴细则。"
    )
)

val bab169Stage3Part2Exercises = listOf(
    Exercise(
        id = "u169_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公寓",
        targetPinyin = "gōngyù",
        targetTranslation = "apartemen",
        correctAnswer = "apartemen",
        audioToSpeak = "公寓",
        pictureOptions = listOf(
            PictureOption("u169_s3_p2_opt1_1", "apartemen", "", R.drawable.art_tour_hotel, true),
            PictureOption("u169_s3_p2_opt1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u169_s3_p2_opt1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u169_s3_p2_opt1_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u169_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共享",
        targetPinyin = "gòngxiǎng",
        targetTranslation = "berbagi bersama",
        correctAnswer = "berbagi bersama",
        audioToSpeak = "共享",
        pictureOptions = listOf(
            PictureOption("u169_s3_p2_opt2_1", "berbagi bersama", "", R.drawable.art_rel_care, true),
            PictureOption("u169_s3_p2_opt2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u169_s3_p2_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u169_s3_p2_opt2_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u169_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s3_p2_m3_1", "公寓", "gōngyù", "apartemen"),
            MatchPairItem("u169_s3_p2_m3_2", "共享", "gòngxiǎng", "berbagi bersama"),
            MatchPairItem("u169_s3_p2_m3_3", "公布", "gōngbù", "mengumumkan resmi"),
            MatchPairItem("u169_s3_p2_m3_4", "公务员", "gōngwùyuán", "pegawai negeri sipil")
        )
    ),

    Exercise(
        id = "u169_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "apartemen",
        sentenceWithBlank = "公寓 (________)",
        targetHanzi = "公寓",
        targetPinyin = "gōngyù",
        correctAnswer = "gongyu",
        keyboardKeys = listOf("g", "o", "n", "y", "u", "x", "i", "a", "b", "w", "e", "s"),
        audioToSpeak = "公寓"
    ),

    Exercise(
        id = "u169_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbagi bersama",
        sentenceWithBlank = "共享 (________)",
        targetHanzi = "共享",
        targetPinyin = "gòngxiǎng",
        correctAnswer = "gongxiang",
        keyboardKeys = listOf("g", "o", "n", "x", "i", "a", "y", "u", "b", "w", "e", "s"),
        audioToSpeak = "共享"
    ),

    Exercise(
        id = "u169_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 栋 青年 公寓 配备 了 完善 的 生活 设施 。",
        targetPinyin = "Zhè dòng qīngnián gōngyù pèibèi le wánshàn de shēnghuó shèshī .",
        targetTranslation = "Gedung apartemen pemuda ini dilengkapi fasilitas hidup yang memadai.",
        correctAnswer = "Gedung apartemen pemuda ini dilengkapi fasilitas hidup yang memadai.",
        audioToSpeak = "这栋青年公寓配备了完善的生活设施。",
        options = listOf(
            "Gedung apartemen pemuda ini dilengkapi fasilitas hidup yang memadai.",
            "Ekonomi berbagi membantu pemanfaatan sumber daya kota lebih efisien.",
            "Hasil penelitian terbaru akan segera diumumkan kepada publik.",
            "Para pegawai negeri mengikuti pelatihan peningkatan layanan digital."
        )
    ),

    Exercise(
        id = "u169_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "共享 单车 方便 了 市民 最后 一 公里 的 出行 。",
        targetPinyin = "Gòngxiǎng dānchē fāngbiàn le shìmín zuìhòu yì gōnglǐ de chūxíng .",
        targetTranslation = "Sepeda berbagi memudahkan perjalanan satu kilometer terakhir warga kota.",
        correctAnswer = "Sepeda berbagi memudahkan perjalanan satu kilometer terakhir warga kota.",
        illustrationRes = 0,
        audioToSpeak = "共享单车方便了市民最后一公里的出行。",
        options = listOf(
            "Sepeda berbagi memudahkan perjalanan satu kilometer terakhir warga kota.",
            "Ia tinggal di sebuah apartemen yang tenang tidak jauh dari kantornya.",
            "Panitia telah mengumumkan daftar pemenang lomba desain kota.",
            "Pelayanan loket pegawai negeri kini jauh lebih cepat dan transparan."
        )
    ),

    Exercise(
        id = "u169_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemerintah menyediakan apartemen sewa terjangkau bagi para pekerja baru.",
        targetHanzi = "政府 为 新 职工 提供 了 实惠 的 公租 公寓 。",
        targetPinyin = "Zhèngfǔ wèi xīn zhígōng tígōng le shíhuì de gōngzū gōngyù .",
        wordChips = listOf("政府:Zhèngfǔ", "为:wèi", "新:xīn", "职工:zhígōng", "提供:tígōng", "了:le", "实惠:shíhuì", "的:de", "公租:gōngzū", "公寓:gōngyù", "。:."),
        correctAnswer = "政府,为,新,职工,提供,了,实惠,的,公租,公寓,。",
        illustrationRes = 0,
        audioToSpeak = "政府为新职工提供了实惠的公租公寓。"
    ),

    Exercise(
        id = "u169_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perpustakaan di berbagai distrik kini berbagi bersama seluruh koleksi buku digital.",
        targetHanzi = "各区 图书馆 现 已 共享 全部 数字 图书 资源 。",
        targetPinyin = "Gèqū túshūguǎn xiàn yǐ gòngxiǎng quánbù shùzì túshū zīyuán .",
        wordChips = listOf("各区:Gèqū", "图书馆:túshūguǎn", "现:xiàn", "已:yǐ", "共享:gòngxiǎng", "全部:quánbù", "数字:shùzì", "图书:túshū", "资源:zīyuán", "。:."),
        correctAnswer = "各区,图书馆,现,已,共享,全部,数字,图书,资源,。",
        audioToSpeak = "各区图书馆现已共享全部数字图书资源。"
    ),

    Exercise(
        id = "u169_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pembangunan kota bertujuan agar seluruh warga dapat berbagi bersama hasil kemajuan.",
        targetHanzi = "城市 发展 旨在 让 全体 居民 共享 发展 成果 。",
        targetPinyin = "Chéngshì fāzhǎn zhǐzài ràng quántǐ jūmín gòngxiǎng fāzhǎn chéngguǒ .",
        wordChips = listOf("城市:Chéngshì", "发展:fāzhǎn", "旨在:zhǐzài", "让:ràng", "全体:quántǐ", "居民:jūmín", "共享:gòngxiǎng", "发展:fāzhǎn", "成果:chéngguǒ", "。:."),
        correctAnswer = "城市,发展,旨在,让,全体,居民,共享,发展,成果,。",
        audioToSpeak = "城市发展旨在让全体居民共享发展成果。"
    )
)
