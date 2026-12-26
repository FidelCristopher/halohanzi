package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage2Part1Exercises = listOf(
    Exercise(
        id = "u169_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改进",
        targetPinyin = "gǎijìn",
        targetTranslation = "menyempurnakan",
        correctAnswer = "menyempurnakan",
        audioToSpeak = "改进",
        pictureOptions = listOf(
            PictureOption("u169_s2_p1_opt1_1", "menyempurnakan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u169_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u169_s2_p1_opt1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u169_s2_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u169_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改善",
        targetPinyin = "gǎishàn",
        targetTranslation = "memperbaiki kondisi",
        correctAnswer = "memperbaiki kondisi",
        audioToSpeak = "改善",
        pictureOptions = listOf(
            PictureOption("u169_s2_p1_opt2_1", "memperbaiki kondisi", "", R.drawable.art_med_healthy, true),
            PictureOption("u169_s2_p1_opt2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u169_s2_p1_opt2_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u169_s2_p1_opt2_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u169_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s2_p1_m3_1", "改进", "gǎijìn", "menyempurnakan"),
            MatchPairItem("u169_s2_p1_m3_2", "改善", "gǎishàn", "memperbaiki kondisi"),
            MatchPairItem("u169_s2_p1_m3_3", "改正", "gǎizhèng", "mengoreksi / membetulkan"),
            MatchPairItem("u169_s2_p1_m3_4", "盖", "gài", "tutup / membangun")
        )
    ),

    Exercise(
        id = "u169_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyempurnakan",
        sentenceWithBlank = "改进 (________)",
        targetHanzi = "改进",
        targetPinyin = "gǎijìn",
        correctAnswer = "gaijin",
        keyboardKeys = listOf("g", "a", "i", "j", "n", "s", "h", "z", "e", "o", "u", "c"),
        audioToSpeak = "改进"
    ),

    Exercise(
        id = "u169_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperbaiki kondisi",
        sentenceWithBlank = "改善 (________)",
        targetHanzi = "改善",
        targetPinyin = "gǎishàn",
        correctAnswer = "gaishan",
        keyboardKeys = listOf("g", "a", "i", "s", "h", "n", "j", "z", "e", "o", "u", "c"),
        audioToSpeak = "改善"
    ),

    Exercise(
        id = "u169_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 根据 市民 的 建议 不断 改进 工作 方法 。",
        targetPinyin = "Wǒmen gēnjù shìmín de jiànyì búduàn gǎijìn gōngzuò fāngfǎ .",
        targetTranslation = "Kami terus menyempurnakan metode kerja berdasarkan saran para warga.",
        correctAnswer = "Kami terus menyempurnakan metode kerja berdasarkan saran para warga.",
        audioToSpeak = "我们根据市民的建议不断改进工作方法。",
        options = listOf(
            "Kami terus menyempurnakan metode kerja berdasarkan saran para warga.",
            "Kualitas udara di kota ini telah membaik secara nyata.",
            "Mengakui dan mengoreksi kesalahan adalah tanda kedewasaan.",
            "Pemerintah membangun gedung sekolah baru di dekat perumahan."
        )
    ),

    Exercise(
        id = "u169_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 项 工程 显著 改善 了 当地 的 饮水 条件 。",
        targetPinyin = "Zhè xiàng gōngchéng xiǎnzhù gǎishàn le dāngdì de yǐnshuǐ tiáojiàn .",
        targetTranslation = "Proyek ini secara signifikan memperbaiki kondisi air minum setempat.",
        correctAnswer = "Proyek ini secara signifikan memperbaiki kondisi air minum setempat.",
        illustrationRes = 0,
        audioToSpeak = "这项工程显著改善了当地的饮水条件。",
        options = listOf(
            "Proyek ini secara signifikan memperbaiki kondisi air minum setempat.",
            "Tim teknis sedang menyempurnakan desain aplikasi layanan publik.",
            "Guru membimbing siswa mengoreksi kesalahan penulisan aksara.",
            "Tolong tutup panci dengan rapat agar kuahnya cepat mendidih."
        )
    ),

    Exercise(
        id = "u169_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah menyempurnakan alur layanan, waktu antre warga berkurang setengahnya.",
        targetHanzi = "改进 服务 流程 后 ， 群众 排队 时间 减少 了 一半 。",
        targetPinyin = "Gǎijìn fúwù liúchéng hòu , qúnzhòng páiduì shíjiān jiǎnshǎo le yíbàn .",
        wordChips = listOf("改进:Gǎijìn", "服务:fúwù", "流程:liúchéng", "后:hòu", "，:,", "群众:qúnzhòng", "排队:páiduì", "时间:shíjiān", "减少:jiǎnshǎo", "了:le", "一半:yíbàn", "。:."),
        correctAnswer = "改进,服务,流程,后,，,群众,排队,时间,减少,了,一半,。",
        illustrationRes = 0,
        audioToSpeak = "改进服务流程后，群众排队时间减少了一半。"
    ),

    Exercise(
        id = "u169_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penanaman pohon secara luas turut memperbaiki lingkungan ekologis kota.",
        targetHanzi = "植树 造林 有效 改善 了 城市 的 生态 环境 。",
        targetPinyin = "Zhíshù zàolín yǒuxiào gǎishàn le chéngshì de shēngtài huánjìng .",
        wordChips = listOf("植树:Zhíshù", "造林:zàolín", "有效:yǒuxiào", "改善:gǎishàn", "了:le", "城市:chéngshì", "的:de", "生态:shēngtài", "环境:huánjìng", "。:."),
        correctAnswer = "植树,造林,有效,改善,了,城市,的,生态,环境,。",
        audioToSpeak = "植树造林有效改善了城市的生态环境。"
    ),

    Exercise(
        id = "u169_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap departemen wajib mendengarkan masukan demi menyempurnakan mutu pelayanan.",
        targetHanzi = "各 部门 应 听取 意见 ， 持续 改进 服务 质量 。",
        targetPinyin = "Gè bùmén yīng tīngqǔ yìjiàn , chíxù gǎijìn fúwù zhìliàng .",
        wordChips = listOf("各:Gè", "部门:bùmén", "应:yīng", "听取:tīngqǔ", "意见:yìjiàn", "，:,", "持续:chíxù", "改进:gǎijìn", "服务:fúwù", "质量:zhìliàng", "。:."),
        correctAnswer = "各,部门,应,听取,意见,，,持续,改进,服务,质量,。",
        audioToSpeak = "各部门应听取意见，持续改进服务质量。"
    )
)

val bab169Stage2Part2Exercises = listOf(
    Exercise(
        id = "u169_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改正",
        targetPinyin = "gǎizhèng",
        targetTranslation = "mengoreksi / membetulkan",
        correctAnswer = "mengoreksi / membetulkan",
        audioToSpeak = "改正",
        pictureOptions = listOf(
            PictureOption("u169_s2_p2_opt1_1", "mengoreksi / membetulkan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u169_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u169_s2_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u169_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u169_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盖",
        targetPinyin = "gài",
        targetTranslation = "tutup / membangun",
        correctAnswer = "tutup / membangun",
        audioToSpeak = "盖",
        pictureOptions = listOf(
            PictureOption("u169_s2_p2_opt2_1", "tutup / membangun", "", R.drawable.art_fam_home, true),
            PictureOption("u169_s2_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u169_s2_p2_opt2_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u169_s2_p2_opt2_4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),

    Exercise(
        id = "u169_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s2_p2_m3_1", "改正", "gǎizhèng", "mengoreksi / membetulkan"),
            MatchPairItem("u169_s2_p2_m3_2", "盖", "gài", "tutup / membangun"),
            MatchPairItem("u169_s2_p2_m3_3", "改进", "gǎijìn", "menyempurnakan"),
            MatchPairItem("u169_s2_p2_m3_4", "改善", "gǎishàn", "memperbaiki kondisi")
        )
    ),

    Exercise(
        id = "u169_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengoreksi / membetulkan",
        sentenceWithBlank = "改正 (________)",
        targetHanzi = "改正",
        targetPinyin = "gǎizhèng",
        correctAnswer = "gaizheng",
        keyboardKeys = listOf("g", "a", "i", "z", "h", "e", "n", "s", "j", "o", "u", "c"),
        audioToSpeak = "改正"
    ),

    Exercise(
        id = "u169_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tutup / membangun",
        sentenceWithBlank = "盖 (________)",
        targetHanzi = "盖",
        targetPinyin = "gài",
        correctAnswer = "gai",
        keyboardKeys = listOf("g", "a", "i", "z", "h", "e", "n", "s", "j", "o", "u", "c"),
        audioToSpeak = "盖"
    ),

    Exercise(
        id = "u169_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "发现 错误 并 及时 改正 ， 才能 不断 进步 。",
        targetPinyin = "Fāxiàn cuòwù bìng jíshí gǎizhèng , cáinéng búduàn jìnbù .",
        targetTranslation = "Menyadari kesalahan dan segera mengoreksinya baru bisa terus berkembang.",
        correctAnswer = "Menyadari kesalahan dan segera mengoreksinya baru bisa terus berkembang.",
        audioToSpeak = "发现错误并及时改正，才能不断进步。",
        options = listOf(
            "Menyadari kesalahan dan segera mengoreksinya baru bisa terus berkembang.",
            "Warga desa bergotong royong membangun balai pertemuan baru.",
            "Standar hidup masyarakat pedesaan semakin membaik tiap tahun.",
            "Pabrik itu menyempurnakan teknologi penghematan energi."
        )
    ),

    Exercise(
        id = "u169_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 份 申请表 需要 盖 部门 公章 才 有效 。",
        targetPinyin = "Zhè fèn shēnqǐngbiǎo xūyào gài bùmén gōngzhāng cái yǒuxiào .",
        targetTranslation = "Formulir permohonan ini harus dibubuhi cap resmi departemen baru berlaku.",
        correctAnswer = "Formulir permohonan ini harus dibubuhi cap resmi departemen baru berlaku.",
        illustrationRes = 0,
        audioToSpeak = "这份申请表需要盖部门公章才有效。",
        options = listOf(
            "Formulir permohonan ini harus dibubuhi cap resmi departemen baru berlaku.",
            "Ia berjanji akan mengoreksi kebiasaan datang terlambat.",
            "Kami terus menyempurnakan sistem pelaporan masalah warga.",
            "Fasilitas taman baru memperbaiki kualitas rekreasi keluarga."
        )
    ),

    Exercise(
        id = "u169_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia dengan rendah hati menerima kritik dan segera mengoreksi kekurangannya.",
        targetHanzi = "他 虚心 接受 批评 ， 很快 改正 了 缺点 。",
        targetPinyin = "Tā xūxīn jiēshòu pīpíng , hěnkuài gǎizhèng le quēdiǎn .",
        wordChips = listOf("他:Tā", "虚心:xūxīn", "接受:jiēshòu", "批评:pīpíng", "，:,", "很快:hěnkuài", "改正:gǎizhèng", "了:le", "缺点:quēdiǎn", "。:."),
        correctAnswer = "他,虚心,接受,批评,，,很快,改正,了,缺点,。",
        illustrationRes = 0,
        audioToSpeak = "他虚心接受批评，很快改正了缺点。"
    ),

    Exercise(
        id = "u169_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemerintah daerah berencana membangun sebuah perpustakaan umum baru di sini.",
        targetHanzi = "当地 政府 计划 在 这里 盖 一 座 新 图书馆 。",
        targetPinyin = "Dāngdì zhèngfǔ jìhuà zài zhèlǐ gài yí zuò xīn túshūguǎn .",
        wordChips = listOf("当地:Dāngdì", "政府:zhèngfǔ", "计划:jìhuà", "在:zài", "这里:zhèlǐ", "盖:gài", "一:yí", "座:zuò", "新:xīn", "图书馆:túshūguǎn", "。:."),
        correctAnswer = "当地,政府,计划,在,这里,盖,一,座,新,图书馆,。",
        audioToSpeak = "当地政府计划在这里盖一座新图书馆。"
    ),

    Exercise(
        id = "u169_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari udara agak dingin, ingatlah untuk menutupi anak dengan selimut.",
        targetHanzi = "夜里 有点 凉 ， 记得 给 孩子 盖 好 被子 。",
        targetPinyin = "Yèlǐ yǒudiǎn liáng , jìde gěi háizi gài hǎo bèizi .",
        wordChips = listOf("夜里:Yèlǐ", "有点:yǒudiǎn", "凉:liáng", "，:,", "记得:jìde", "给:gěi", "孩子:háizi", "盖:gài", "好:hǎo", "被子:bèizi", "。:."),
        correctAnswer = "夜里,有点,凉,，,记得,给,孩子,盖,好,被子,。",
        audioToSpeak = "夜里有点凉，记得给孩子盖好被子。"
    )
)
