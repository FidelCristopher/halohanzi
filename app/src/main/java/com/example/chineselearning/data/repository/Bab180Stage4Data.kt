package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage4Part1Exercises = listOf(
    Exercise(
        id = "u180_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批",
        targetPinyin = "pī",
        targetTranslation = "gelombang / kloter / batch",
        correctAnswer = "gelombang / kloter / batch",
        audioToSpeak = "批",
        pictureOptions = listOf(
            PictureOption("u180_s4_p1_opt1_1", "gelombang / kloter / batch", "", R.drawable.art_etq_gift, true),
            PictureOption("u180_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u180_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u180_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u180_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全体",
        targetPinyin = "quántǐ",
        targetTranslation = "seluruh / segenap",
        correctAnswer = "seluruh / segenap",
        audioToSpeak = "全体",
        pictureOptions = listOf(
            PictureOption("u180_s4_p1_opt2_1", "seluruh / segenap", "", R.drawable.art_edu_school, true),
            PictureOption("u180_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u180_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u180_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u180_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s4_p1_m3_1", "批", "pī", "gelombang / kloter / batch"),
            MatchPairItem("u180_s4_p1_m3_2", "全体", "quántǐ", "seluruh / segenap"),
            MatchPairItem("u180_s4_p1_m3_3", "群", "qún", "kawanan / grup / gerombolan"),
            MatchPairItem("u180_s4_p1_m3_4", "套", "tào", "set / stel / unit rumah")
        )
    ),

    Exercise(
        id = "u180_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelombang / kloter / batch",
        sentenceWithBlank = "批 (________)",
        targetHanzi = "批",
        targetPinyin = "pī",
        correctAnswer = "pi",
        keyboardKeys = listOf("p", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "批"
    ),

    Exercise(
        id = "u180_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seluruh / segenap",
        sentenceWithBlank = "全体 (________)",
        targetHanzi = "全体",
        targetPinyin = "quántǐ",
        correctAnswer = "quanti",
        keyboardKeys = listOf("q", "u", "a", "n", "t", "i", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "全体"
    ),

    Exercise(
        id = "u180_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 到 的 这 批 水果 非常 新鲜 甜美 。",
        targetPinyin = "Xīn dào de zhè pī shuǐguǒ fēicháng xīnxiān tiánměi .",
        targetTranslation = "Kloter buah yang baru datang ini sangat segar dan manis.",
        correctAnswer = "Kloter buah yang baru datang ini sangat segar dan manis.",
        audioToSpeak = "新到的这批水果非常新鲜甜美。",
        options = listOf(
            "Kloter buah yang baru datang ini sangat segar dan manis.",
            "Seluruh karyawan menghadiri rapat tahunan di aula.",
            "Sekawanan burung terbang melintasi danau saat senja.",
            "Ia membeli satu stel jas baru untuk wawancara kerja."
        )
    ),

    Exercise(
        id = "u180_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 全体 成员 明天 上午 九点 准时 集合 。",
        targetPinyin = "Qǐng quántǐ chéngyuán míngtiān shàngwǔ jiǔdiǎn zhǔnshí jíhé .",
        targetTranslation = "Mohon seluruh anggota berkumpul tepat waktu besok pukul sembilan pagi.",
        correctAnswer = "Mohon seluruh anggota berkumpul tepat waktu besok pukul sembilan pagi.",
        illustrationRes = 0,
        audioToSpeak = "请全体成员明天上午九点准时集合。",
        options = listOf(
            "Mohon seluruh anggota berkumpul tepat waktu besok pukul sembilan pagi.",
            "Gelombang pertama barang pesanan sudah dikirim pagi ini.",
            "Grup obrolan kelas kami selalu ramai saat menjelang ujian.",
            "Mereka baru saja pindah ke satu unit apartemen baru."
        )
    ),

    Exercise(
        id = "u180_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gelombang pertama sukarelawan sudah tiba di lokasi.",
        targetHanzi = "第一 批 志愿者 已经 到达 现场 了 。",
        targetPinyin = "Dìyī pī zhìyuànzhě yǐjīng dàodá xiànchǎng le .",
        wordChips = listOf("第一:Dìyī", "批:pī", "志愿者:zhìyuànzhě", "已经:yǐjīng", "到达:dàodá", "现场:xiànchǎng", "了:le", "。:."),
        correctAnswer = "第一,批,志愿者,已经,到达,现场,了,。",
        illustrationRes = 0,
        audioToSpeak = "第一批志愿者已经到达现场了。"
    ),

    Exercise(
        id = "u180_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih atas kerja keras seluruh staf!",
        targetHanzi = "感谢 全体 工作 人员 的 辛勤 付出 ！",
        targetPinyin = "Gǎnxiè quántǐ gōngzuò rényuán de xīnqín fùchū !",
        wordChips = listOf("感谢:Gǎnxiè", "全体:quántǐ", "工作:gōngzuò", "人员:rényuán", "的:de", "辛勤:xīnqín", "付出:fùchū", "！:!"),
        correctAnswer = "感谢,全体,工作,人员,的,辛勤,付出,！",
        audioToSpeak = "感谢全体工作人员的辛勤付出！"
    ),

    Exercise(
        id = "u180_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Batch barang ini diperkirakan tiba besok sore.",
        targetHanzi = "这 批 货物 预计 明天 下午 送达 。",
        targetPinyin = "Zhè pī huòwù yùjì míngtiān xiàwǔ sòngdá .",
        wordChips = listOf("这:Zhè", "批:pī", "货物:huòwù", "预计:yùjì", "明天:míngtiān", "下午:xiàwǔ", "送达:sòngdá", "。:."),
        correctAnswer = "这,批,货物,预计,明天,下午,送达,。",
        audioToSpeak = "这批货物预计明天下午送达。"
    )
)

val bab180Stage4Part2Exercises = listOf(
    Exercise(
        id = "u180_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "群",
        targetPinyin = "qún",
        targetTranslation = "kawanan / grup / gerombolan",
        correctAnswer = "kawanan / grup / gerombolan",
        audioToSpeak = "群",
        pictureOptions = listOf(
            PictureOption("u180_s4_p2_opt1_1", "kawanan / grup / gerombolan", "", R.drawable.art_nature_bird, true),
            PictureOption("u180_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u180_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u180_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u180_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "套",
        targetPinyin = "tào",
        targetTranslation = "set / stel / unit rumah",
        correctAnswer = "set / stel / unit rumah",
        audioToSpeak = "套",
        pictureOptions = listOf(
            PictureOption("u180_s4_p2_opt2_1", "set / stel / unit rumah", "", R.drawable.art_cloth_coat, true),
            PictureOption("u180_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u180_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u180_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u180_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s4_p2_m3_1", "批", "pī", "gelombang / kloter / batch"),
            MatchPairItem("u180_s4_p2_m3_2", "全体", "quántǐ", "seluruh / segenap"),
            MatchPairItem("u180_s4_p2_m3_3", "群", "qún", "kawanan / grup / gerombolan"),
            MatchPairItem("u180_s4_p2_m3_4", "套", "tào", "set / stel / unit rumah")
        )
    ),

    Exercise(
        id = "u180_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kawanan / grup / gerombolan",
        sentenceWithBlank = "群 (________)",
        targetHanzi = "群",
        targetPinyin = "qún",
        correctAnswer = "qun",
        keyboardKeys = listOf("q", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "群"
    ),

    Exercise(
        id = "u180_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "set / stel / unit rumah",
        sentenceWithBlank = "套 (________)",
        targetHanzi = "套",
        targetPinyin = "tào",
        correctAnswer = "tao",
        keyboardKeys = listOf("t", "a", "o", "e", "i", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "套"
    ),

    Exercise(
        id = "u180_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 湖面 上 游 来 了 一 群 可爱 的 小鸭子 。",
        targetPinyin = "Gōngyuán húmiàn shàng yóu lái le yì qún kě'ài de xiǎoyāzi .",
        targetTranslation = "Di permukaan danau taman berenang sekawanan bebek kecil yang lucu.",
        correctAnswer = "Di permukaan danau taman berenang sekawanan bebek kecil yang lucu.",
        audioToSpeak = "公园湖面上游来了一群可爱的小鸭子。",
        options = listOf(
            "Di permukaan danau taman berenang sekawanan bebek kecil yang lucu.",
            "Satu set cangkir teh keramik ini cocok untuk hadiah.",
            "Gelombang kedua peserta akan berangkat pukul sepuluh.",
            "Seluruh siswa berdiri memberi salam kepada guru."
        )
    ),

    Exercise(
        id = "u180_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 打算 给 家里 买 一 套 新 的 餐具 。",
        targetPinyin = "Wǒ dǎsuàn gěi jiālǐ mǎi yí tào xīn de cānjù .",
        targetTranslation = "Saya berencana membeli satu set peralatan makan baru untuk rumah.",
        correctAnswer = "Saya berencana membeli satu set peralatan makan baru untuk rumah.",
        illustrationRes = 0,
        audioToSpeak = "我打算给家里买一套新的餐具。",
        options = listOf(
            "Saya berencana membeli satu set peralatan makan baru untuk rumah.",
            "Saya sudah mengirim jadwal rapat di grup kantor.",
            "Batch produk ini sudah lolos pemeriksaan kualitas.",
            "Seluruh penonton bertepuk tangan meriah."
        )
    ),

    Exercise(
        id = "u180_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong kirimkan pengumuman itu ke dalam grup kerja kita.",
        targetHanzi = "请 把 通知 发 到 我们 的 工作 群 里 。",
        targetPinyin = "Qǐng bǎ tōngzhī fā dào wǒmen de gōngzuò qún lǐ .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "通知:tōngzhī", "发:fā", "到:dào", "我们:wǒmen", "的:de", "工作:gōngzuò", "群:qún", "里:lǐ", "。:."),
        correctAnswer = "请,把,通知,发,到,我们,的,工作,群,里,。",
        illustrationRes = 0,
        audioToSpeak = "请把通知发到我们的工作群里。"
    ),

    Exercise(
        id = "u180_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia menyewa satu unit apartemen dua kamar tidur di pusat kota.",
        targetHanzi = "他 在 市中心 租 了 一 套 两居室 公寓 。",
        targetPinyin = "Tā zài shìzhōngxīn zū le yí tào liǎngjūshì gōngyù .",
        wordChips = listOf("他:Tā", "在:zài", "市中心:shìzhōngxīn", "租:zū", "了:le", "一:yí", "套:tào", "两居室:liǎngjūshì", "公寓:gōngyù", "。:."),
        correctAnswer = "他,在,市中心,租,了,一,套,两居室,公寓,。",
        audioToSpeak = "他在市中心租了一套两居室公寓。"
    ),

    Exercise(
        id = "u180_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di alun-alun berkumpul sekelompok besar warga yang berolahraga pagi.",
        targetHanzi = "广场 上 聚集 了 一 大 群 晨练 的 市民 。",
        targetPinyin = "Guǎngchǎng shàng jùjí le yí dà qún chénliàn de shìmín .",
        wordChips = listOf("广场:Guǎngchǎng", "上:shàng", "聚集:jùjí", "了:le", "一:yí", "大:dà", "群:qún", "晨练:chénliàn", "的:de", "市民:shìmín", "。:."),
        correctAnswer = "广场,上,聚集,了,一,大,群,晨练,的,市民,。",
        audioToSpeak = "广场上聚集了一大群晨练的市民。"
    )
)
