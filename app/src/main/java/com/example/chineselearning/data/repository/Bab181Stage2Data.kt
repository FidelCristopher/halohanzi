package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage2Part1Exercises = listOf(
    Exercise(
        id = "u181_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定期",
        targetPinyin = "dìngqī",
        targetTranslation = "berkala / rutin",
        correctAnswer = "berkala / rutin",
        audioToSpeak = "定期",
        pictureOptions = listOf(
            PictureOption("u181_s2_p1_opt1_1", "berkala / rutin", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u181_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u181_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u181_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u181_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "否定",
        targetPinyin = "fǒudìng",
        targetTranslation = "menolak / menyangkal",
        correctAnswer = "menolak / menyangkal",
        audioToSpeak = "否定",
        pictureOptions = listOf(
            PictureOption("u181_s2_p1_opt2_1", "menolak / menyangkal", "", R.drawable.art_mod_wrong, true),
            PictureOption("u181_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u181_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u181_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u181_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s2_p1_m3_1", "定期", "dìngqī", "berkala / rutin"),
            MatchPairItem("u181_s2_p1_m3_2", "否定", "fǒudìng", "menolak / menyangkal"),
            MatchPairItem("u181_s2_p1_m3_3", "固定", "gùdìng", "tetap / terpaku"),
            MatchPairItem("u181_s2_p1_m3_4", "或许", "huòxǔ", "mungkin / barangkali")
        )
    ),

    Exercise(
        id = "u181_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkala / rutin",
        sentenceWithBlank = "定期 (________)",
        targetHanzi = "定期",
        targetPinyin = "dìngqī",
        correctAnswer = "dingqi",
        keyboardKeys = listOf("d", "i", "n", "g", "q", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "定期"
    ),

    Exercise(
        id = "u181_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menolak / menyangkal",
        sentenceWithBlank = "否定 (________)",
        targetHanzi = "否定",
        targetPinyin = "fǒudìng",
        correctAnswer = "fouding",
        keyboardKeys = listOf("f", "o", "u", "d", "i", "n", "g", "a", "e", "h", "s", "t"),
        audioToSpeak = "否定"
    ),

    Exercise(
        id = "u181_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 健康 ， 成年人 最好 每年 定期 体检 。",
        targetPinyin = "Wèile jiànkāng , chéngniánrén zuìhǎo měinián dìngqī tǐjiǎn .",
        targetTranslation = "Demi kesehatan, orang dewasa sebaiknya cek kesehatan rutin setiap tahun.",
        correctAnswer = "Demi kesehatan, orang dewasa sebaiknya cek kesehatan rutin setiap tahun.",
        audioToSpeak = "为了健康，成年人最好每年定期体检。",
        options = listOf(
            "Demi kesehatan, orang dewasa sebaiknya cek kesehatan rutin setiap tahun.",
            "Jangan langsung menolak pendapat orang lain sebelum mendengarkan.",
            "Jam kerja saya cukup tetap, dari pukul sembilan sampai lima.",
            "Barangkali besok cuaca akan lebih cerah dari hari ini."
        )
    ),

    Exercise(
        id = "u181_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 因为 一 次 失败 就 否定 自己 的 能力 。",
        targetPinyin = "Búyào yīnwèi yí cì shībài jiù fǒudìng zìjǐ de nénglì .",
        targetTranslation = "Jangan karena sekali gagal lalu menyangkal kemampuan dirimu sendiri.",
        correctAnswer = "Jangan karena sekali gagal lalu menyangkal kemampuan dirimu sendiri.",
        illustrationRes = 0,
        audioToSpeak = "不要因为一次失败就否定自己的能力。",
        options = listOf(
            "Jangan karena sekali gagal lalu menyangkal kemampuan dirimu sendiri.",
            "Kami rutin membersihkan ruangan setiap hari Minggu.",
            "Tempat duduk di kereta ini sudah ditetapkan sesuai nomor tiket.",
            "Mungkin ia sedang di jalan menuju ke sini."
        )
    ),

    Exercise(
        id = "u181_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya terbiasa mencadangkan berkas penting di komputer secara berkala.",
        targetHanzi = "我 习惯 定期 备份 电脑 里 的 重要 资料 。",
        targetPinyin = "Wǒ xíguàn dìngqī bèifèn diànnǎo lǐ de zhòngyào zīliào .",
        wordChips = listOf("我:Wǒ", "习惯:xíguàn", "定期:dìngqī", "备份:bèifèn", "电脑:diànnǎo", "里:lǐ", "的:de", "重要:zhòngyào", "资料:zīliào", "。:."),
        correctAnswer = "我,习惯,定期,备份,电脑,里,的,重要,资料,。",
        illustrationRes = 0,
        audioToSpeak = "我习惯定期备份电脑里的重要资料。"
    ),

    Exercise(
        id = "u181_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berdiskusi semua orang menolak rencana yang belum matang ini.",
        targetHanzi = "大家 讨论 后 否定 了 这 个 不 成熟 的 方案 。",
        targetPinyin = "Dàjiā tǎolùn hòu fǒudìng le zhè ge bù chéngshú de fāng'àn .",
        wordChips = listOf("大家:Dàjiā", "讨论:tǎolùn", "后:hòu", "否定:fǒudìng", "了:le", "这:zhè", "个:ge", "不:bù", "成熟:chéngshú", "的:de", "方案:fāng'àn", "。:."),
        correctAnswer = "大家,讨论,后,否定,了,这,个,不,成熟,的,方案,。",
        audioToSpeak = "大家讨论后否定了这个不成熟的方案。"
    ),

    Exercise(
        id = "u181_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim kami rutin mengadakan rapat evaluasi secara berkala.",
        targetHanzi = "我们 团队 会 定期 召开 总结 会议 。",
        targetPinyin = "Wǒmen tuánduì huì dìngqī zhàokāi zǒngjié huìyì .",
        wordChips = listOf("我们:Wǒmen", "团队:tuánduì", "会:huì", "定期:dìngqī", "召开:zhàokāi", "总结:zǒngjié", "会议:huìyì", "。:."),
        correctAnswer = "我们,团队,会,定期,召开,总结,会议,。",
        audioToSpeak = "我们团队会定期召开总结会议。"
    )
)

val bab181Stage2Part2Exercises = listOf(
    Exercise(
        id = "u181_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "固定",
        targetPinyin = "gùdìng",
        targetTranslation = "tetap / terpaku",
        correctAnswer = "tetap / terpaku",
        audioToSpeak = "固定",
        pictureOptions = listOf(
            PictureOption("u181_s2_p2_opt1_1", "tetap / terpaku", "", R.drawable.art_fam_chair, true),
            PictureOption("u181_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u181_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u181_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u181_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或许",
        targetPinyin = "huòxǔ",
        targetTranslation = "mungkin / barangkali",
        correctAnswer = "mungkin / barangkali",
        audioToSpeak = "或许",
        pictureOptions = listOf(
            PictureOption("u181_s2_p2_opt2_1", "mungkin / barangkali", "", R.drawable.art_log_question, true),
            PictureOption("u181_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u181_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u181_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u181_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s2_p2_m3_1", "定期", "dìngqī", "berkala / rutin"),
            MatchPairItem("u181_s2_p2_m3_2", "否定", "fǒudìng", "menolak / menyangkal"),
            MatchPairItem("u181_s2_p2_m3_3", "固定", "gùdìng", "tetap / terpaku"),
            MatchPairItem("u181_s2_p2_m3_4", "或许", "huòxǔ", "mungkin / barangkali")
        )
    ),

    Exercise(
        id = "u181_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetap / terpaku",
        sentenceWithBlank = "固定 (________)",
        targetHanzi = "固定",
        targetPinyin = "gùdìng",
        correctAnswer = "guding",
        keyboardKeys = listOf("g", "u", "d", "i", "n", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "固定"
    ),

    Exercise(
        id = "u181_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mungkin / barangkali",
        sentenceWithBlank = "或许 (________)",
        targetHanzi = "或许",
        targetPinyin = "huòxǔ",
        correctAnswer = "huoxu",
        keyboardKeys = listOf("h", "u", "o", "x", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "或许"
    ),

    Exercise(
        id = "u181_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 咖啡馆 每天 都 有 固定 的 营业 时间 。",
        targetPinyin = "Zhèjiā kāfēiguǎn měitiān dōu yǒu gùdìng de yíngyè shíjiān .",
        targetTranslation = "Kafe ini setiap hari memiliki jam buka yang tetap.",
        correctAnswer = "Kafe ini setiap hari memiliki jam buka yang tetap.",
        audioToSpeak = "这家咖啡馆每天都有固定的营业时间。",
        options = listOf(
            "Kafe ini setiap hari memiliki jam buka yang tetap.",
            "Mungkin cara lain bisa membuat pekerjaan lebih cepat selesai.",
            "Ia rutin berolahraga tiga kali seminggu.",
            "Jangan terburu-buru menolak ide baru dari tim."
        )
    ),

    Exercise(
        id = "u181_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "换 一 个 角度 思考 ， 或许 会 有 新 的 发现 。",
        targetPinyin = "Huàn yí ge jiǎodù sīkǎo , huòxǔ huì yǒu xīn de fāxiàn .",
        targetTranslation = "Berpikir dari sudut pandang lain, barangkali akan ada temuan baru.",
        correctAnswer = "Berpikir dari sudut pandang lain, barangkali akan ada temuan baru.",
        illustrationRes = 0,
        audioToSpeak = "换一个角度思考，或许会有新的发现。",
        options = listOf(
            "Berpikir dari sudut pandang lain, barangkali akan ada temuan baru.",
            "Tolong pasang rak dinding ini dengan kuat agar tetap kokoh.",
            "Perpustakaan rutin menambah buku baru setiap bulan.",
            "Saran itu tidak ditolak, hanya perlu disempurnakan."
        )
    ),

    Exercise(
        id = "u181_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tidak punya tempat duduk tetap, duduk di mana saja boleh.",
        targetHanzi = "我 没有 固定 的 座位 ， 坐 哪儿 都 行 。",
        targetPinyin = "Wǒ méiyǒu gùdìng de zuòwèi , zuò nǎr dōu xíng .",
        wordChips = listOf("我:Wǒ", "没有:méiyǒu", "固定:gùdìng", "的:de", "座位:zuòwèi", "，:,", "坐:zuò", "哪儿:nǎr", "都:dōu", "行:xíng", "。:."),
        correctAnswer = "我,没有,固定,的,座位,，,坐,哪儿,都,行,。",
        illustrationRes = 0,
        audioToSpeak = "我没有固定的座位，坐哪儿都行。"
    ),

    Exercise(
        id = "u181_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia belum tiba, mungkin di jalan sedang macet.",
        targetHanzi = "他 还没 到 ， 或许 是 路上 堵车 了 。",
        targetPinyin = "Tā háiméi dào , huòxǔ shì lùshàng dǔchē le .",
        wordChips = listOf("他:Tā", "还没:háiméi", "到:dào", "，:,", "或许:huòxǔ", "是:shì", "路上:lùshàng", "堵车:dǔchē", "了:le", "。:."),
        correctAnswer = "他,还没,到,，,或许,是,路上,堵车,了,。",
        audioToSpeak = "他还没到，或许是路上堵车了。"
    ),

    Exercise(
        id = "u181_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Barangkali besok kita bisa pergi mendaki gunung bersama.",
        targetHanzi = "或许 明天 我们 可以 一起 去 爬山 。",
        targetPinyin = "Huòxǔ míngtiān wǒmen kěyǐ yìqǐ qù páshān .",
        wordChips = listOf("或许:Huòxǔ", "明天:míngtiān", "我们:wǒmen", "可以:kěyǐ", "一起:yìqǐ", "去:qù", "爬山:páshān", "。:."),
        correctAnswer = "或许,明天,我们,可以,一起,去,爬山,。",
        audioToSpeak = "或许明天我们可以一起去爬山。"
    )
)
