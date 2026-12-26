package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 129 (New HSK 5) — Stage 4: 药品, 药物, 医疗, 医学
val bab129Stage4Part1Exercises = listOf(
    Exercise(
        id = "u129_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药品",
        targetPinyin = "yàopǐn",
        targetTranslation = "obat-obatan / farmasi",
        correctAnswer = "obat-obatan / farmasi",
        audioToSpeak = "药品",
        pictureOptions = listOf(
            PictureOption("u129_s4_p1_q1_o_1", "obat-obatan / farmasi", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u129_s4_p1_q1_o_2", "makanan", "", R.drawable.art_food_rice, false),
            PictureOption("u129_s4_p1_q1_o_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u129_s4_p1_q1_o_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u129_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "药物",
        targetPinyin = "yàowù",
        targetTranslation = "obat medis",
        correctAnswer = "obat medis",
        audioToSpeak = "药物",
        pictureOptions = listOf(
            PictureOption("u129_s4_p1_q2_o_1", "obat medis", "", R.drawable.art_med_healthy, true),
            PictureOption("u129_s4_p1_q2_o_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u129_s4_p1_q2_o_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u129_s4_p1_q2_o_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u129_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s4_p1_q3_1", "药品", "yàopǐn", "obat-obatan / farmasi"),
            MatchPairItem("u129_s4_p1_q3_2", "药物", "yàowù", "obat medis"),
            MatchPairItem("u129_s4_p1_q3_3", "药箱", "yàoxiāng", "kotak P3K"),
            MatchPairItem("u129_s4_p1_q3_4", "按时", "ànshí", "tepat waktu")
        )
    ),

    Exercise(
        id = "u129_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "obat-obatan / farmasi",
        sentenceWithBlank = "药品 (________)",
        targetHanzi = "药品",
        targetPinyin = "yàopǐn",
        correctAnswer = "yaopin",
        keyboardKeys = listOf("y", "a", "o", "p", "i", "n", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "药品"
    ),

    Exercise(
        id = "u129_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "obat medis",
        sentenceWithBlank = "药物 (________)",
        targetHanzi = "药物",
        targetPinyin = "yàowù",
        correctAnswer = "yaowu",
        keyboardKeys = listOf("y", "a", "o", "w", "u", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "药物"
    ),

    Exercise(
        id = "u129_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家庭 药箱 里 的 常用 药品 应 定期 检查 有效期",
        targetPinyin = "Jiātíng yàoxiāng lǐ de chángyòng yàopǐn yīng dìngqī jiǎnchá yǒuxiàoqī",
        targetTranslation = "Obat-obatan harian di kotak P3K rumah hendaknya diperiksa tanggal kedaluwarsanya secara rutin.",
        options = listOf(
            "Obat-obatan harian di kotak P3K rumah hendaknya diperiksa tanggal kedaluwarsanya secara rutin.",
            "Bahan makanan segar di lemari es hendaknya diolah segera agar gizinya tetap utuh.",
            "Peralatan olahraga di ruang tamu hendaknya dirapikan kembali setelah selesai dipakai.",
            "Catatan kuliah di komputer hendaknya dicadangkan rutin agar tidak hilang."
        ),
        correctAnswer = "Obat-obatan harian di kotak P3K rumah hendaknya diperiksa tanggal kedaluwarsanya secara rutin.",
        audioToSpeak = "家庭药箱里的常用药品应定期检查有效期。"
    ),

    Exercise(
        id = "u129_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 严格 遵照 医嘱 按时 服用 药物 切勿 自行 停药",
        targetPinyin = "Qǐng yángé zūnzhào yīzhǔ ànshí fúyòng yàowù qièwù zìxíng tíngyào",
        targetTranslation = "Harap patuhi petunjuk dokter minum obat medis tepat waktu, jangan berhenti sendiri.",
        options = listOf(
            "Harap patuhi petunjuk dokter minum obat medis tepat waktu, jangan berhenti sendiri.",
            "Harap periksa kembali daftar barang bawaan sebelum berangkat ke bandara.",
            "Harap matikan lampu ruang belajar sebelum meninggalkan perpustakaan malam ini.",
            "Harap simpan kuitansi pembayaran untuk keperluan garansi layanan purnajual."
        ),
        correctAnswer = "Harap patuhi petunjuk dokter minum obat medis tepat waktu, jangan berhenti sendiri.",
        audioToSpeak = "请严格遵照医嘱按时服用药物切勿自行停药。"
    ),

    Exercise(
        id = "u129_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "所有 药品 都 必须 放在 儿童 够 不 到 的 安全 位置",
        targetPinyin = "Suǒyǒu yàopǐn dōu bìxū fàngzài értóng gòu bú dào de ānquán wèizhi",
        targetTranslation = "Semua obat-obatan harus diletakkan di tempat aman yang tidak terjangkau anak-anak.",
        sentenceWithBlank = "Semua ________ harus diletakkan di tempat aman yang tidak terjangkau anak-anak.",
        options = listOf("obat-obatan", "sarung tangan", "atlet", "pameran"),
        correctAnswer = "obat-obatan",
        audioToSpeak = "所有药品都必须放在儿童够不到的安全位置。"
    ),

    Exercise(
        id = "u129_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengobatan menggunakan obat herbal tradisional ini sangat lembut bagi tubuh.",
        targetHanzi = "这种 药物 治疗 效果 非常 明显",
        targetPinyin = "Zhèzhǒng yàowù zhìliáo xiàoguǒ fēicháng míngxiǎn",
        wordChips = listOf("这种:Zhèzhǒng", "药物:yàowù", "治疗:zhìliáo", "效果:xiàoguǒ", "非常:fēicháng", "明显:míngxiǎn"),
        correctAnswer = "这种,药物,治疗,效果,非常,明显",
        illustrationRes = 0,
        audioToSpeak = "这种药物治疗效果非常明显。"
    ),

    Exercise(
        id = "u129_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apotek di depan rumah sakit menyediakan obat-obatan yang sangat lengkap.",
        targetHanzi = "药店 里 的 常用 药品 很 齐全",
        targetPinyin = "Yàodiàn lǐ de chángyòng yàopǐn hěn qíquán",
        wordChips = listOf("药店:Yàodiàn", "里:lǐ", "的:de", "常用:chángyòng", "药品:yàopǐn", "很:hěn", "齐全:qíquán"),
        correctAnswer = "药店,里,的,常用,药品,很,齐全",
        audioToSpeak = "药店里的常用药品很齐全。"
    )
)

val bab129Stage4Part2Exercises = listOf(
    Exercise(
        id = "u129_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医疗",
        targetPinyin = "yīliáo",
        targetTranslation = "layanan medis",
        correctAnswer = "layanan medis",
        audioToSpeak = "医疗",
        pictureOptions = listOf(
            PictureOption("u129_s4_p2_q1_o_1", "layanan medis", "", R.drawable.art_person_dokter, true),
            PictureOption("u129_s4_p2_q1_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u129_s4_p2_q1_o_3", "belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u129_s4_p2_q1_o_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u129_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医学",
        targetPinyin = "yīxué",
        targetTranslation = "ilmu kedokteran",
        correctAnswer = "ilmu kedokteran",
        audioToSpeak = "医学",
        pictureOptions = listOf(
            PictureOption("u129_s4_p2_q2_o_1", "ilmu kedokteran", "", R.drawable.art_edu_study, true),
            PictureOption("u129_s4_p2_q2_o_2", "bermain bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u129_s4_p2_q2_o_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u129_s4_p2_q2_o_4", "bernyanyi", "", R.drawable.art_digi_music_sing, false)
        )
    ),

    Exercise(
        id = "u129_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s4_p2_q3_1", "医疗", "yīliáo", "layanan medis"),
            MatchPairItem("u129_s4_p2_q3_2", "医学", "yīxué", "ilmu kedokteran"),
            MatchPairItem("u129_s4_p2_q3_3", "水平", "shuǐpíng", "tingkat / mutu"),
            MatchPairItem("u129_s4_p2_q3_4", "专家", "zhuānjiā", "pakar / spesialis")
        )
    ),

    Exercise(
        id = "u129_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "layanan medis",
        sentenceWithBlank = "医疗 (________)",
        targetHanzi = "医疗",
        targetPinyin = "yīliáo",
        correctAnswer = "yiliao",
        keyboardKeys = listOf("y", "i", "l", "a", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "医疗"
    ),

    Exercise(
        id = "u129_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ilmu kedokteran",
        sentenceWithBlank = "医学 (________)",
        targetHanzi = "医学",
        targetPinyin = "yīxué",
        correctAnswer = "yixue",
        keyboardKeys = listOf("y", "i", "x", "u", "e", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "医学"
    ),

    Exercise(
        id = "u129_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "随着 科技 发展 偏远 地区 的 医疗 条件 也 越来越 好",
        targetPinyin = "Suízhe kējì fāzhǎn piānyuǎn dìqū de yīliáo tiáojiàn yě yuèláiyuè hǎo",
        targetTranslation = "Seiring kemajuan teknologi, kondisi layanan medis di daerah terpencil pun makin baik.",
        options = listOf(
            "Seiring kemajuan teknologi, kondisi layanan medis di daerah terpencil pun makin baik.",
            "Seiring datangnya musim semi, pemandangan taman bunga di kota pun makin indah.",
            "Seiring meningkatnya minat baca, koleksi buku di perpustakaan desa pun makin lengkap.",
            "Seiring dibukanya jalur baru, perjalanan menuju kawasan wisata pun makin cepat."
        ),
        correctAnswer = "Seiring kemajuan teknologi, kondisi layanan medis di daerah terpencil pun makin baik.",
        audioToSpeak = "随着科技发展偏远地区的医疗条件也越来越好。"
    ),

    Exercise(
        id = "u129_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 从小 梦想 当 医生 考 上 了 著名 的 医学 院",
        targetPinyin = "Jiějie cóngxiǎo mèngxiǎng dāng yīshēng kǎo shang le zhùmíng de yīxué yuàn",
        targetTranslation = "Kakak sejak kecil bercita-cita menjadi dokter dan diterima di fakultas kedokteran ternama.",
        options = listOf(
            "Kakak sejak kecil bercita-cita menjadi dokter dan diterima di fakultas kedokteran ternama.",
            "Adik sejak kecil gemar menggambar dan menjuarai lomba desain poster tingkat kota.",
            "Ayah sejak muda hobi memasak dan membuka restoran masakan sehat di pusat kota.",
            "Ibu sejak lama mencintai sastra dan rutin menulis ulasan buku setiap bulan."
        ),
        correctAnswer = "Kakak sejak kecil bercita-cita menjadi dokter dan diterima di fakultas kedokteran ternama.",
        audioToSpeak = "姐姐从小梦想当医生考上了著名的医学院。"
    ),

    Exercise(
        id = "u129_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现代 医学 的 进步 显著 提高 了 人类 的 平均 寿命",
        targetPinyin = "Xiàndài yīxué de jìnbù xiǎnzhù tígāo le rénlèi de píngjūn shòumìng",
        targetTranslation = "Kemajuan ilmu kedokteran modern secara nyata meningkatkan harapan hidup manusia.",
        sentenceWithBlank = "Kemajuan ________ modern secara nyata meningkatkan harapan hidup manusia.",
        options = listOf("ilmu kedokteran", "sarung tangan", "jabatan tangan", "barang bekas"),
        correctAnswer = "ilmu kedokteran",
        audioToSpeak = "现代医学的进步显著提高了人类的平均寿命。"
    ),

    Exercise(
        id = "u129_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah sakit ini memiliki peralatan layanan medis yang canggih dan lengkap.",
        targetHanzi = "这家 医院 拥有 先进 医疗 设备",
        targetPinyin = "Zhèjiā yīyuàn yōngyǒu xiānjìn yīliáo shèbèi",
        wordChips = listOf("这家:Zhèjiā", "医院:yīyuàn", "拥有:yōngyǒu", "先进:xiānjìn", "医疗:yīliáo", "设备:shèbèi"),
        correctAnswer = "这家,医院,拥有,先进,医疗,设备",
        illustrationRes = 0,
        audioToSpeak = "这家医院拥有先进医疗设备。"
    ),

    Exercise(
        id = "u129_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia mengabdikan seluruh hidupnya bagi penelitian ilmu kedokteran.",
        targetHanzi = "他 一直 从事 医学 研究 工作",
        targetPinyin = "Tā yìzhí cóngshì yīxué yánjiū gōngzuò",
        wordChips = listOf("他:Tā", "一直:yìzhí", "从事:cóngshì", "医学:yīxué", "研究:yánjiū", "工作:gōngzuò"),
        correctAnswer = "他,一直,从事,医学,研究,工作",
        audioToSpeak = "他一直从事医学研究工作。"
    )
)
