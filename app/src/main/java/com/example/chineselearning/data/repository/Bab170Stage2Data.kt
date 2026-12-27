package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage2Part1Exercises = listOf(
    Exercise(
        id = "u170_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传",
        targetPinyin = "chuán",
        targetTranslation = "menyampaikan / meneruskan",
        correctAnswer = "menyampaikan / meneruskan",
        audioToSpeak = "传",
        pictureOptions = listOf(
            PictureOption("u170_s2_p1_opt1_1", "menyampaikan / meneruskan", "", R.drawable.art_digi_internet, true),
            PictureOption("u170_s2_p1_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u170_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u170_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u170_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传播",
        targetPinyin = "chuánbō",
        targetTranslation = "menyebarkan",
        correctAnswer = "menyebarkan",
        audioToSpeak = "传播",
        pictureOptions = listOf(
            PictureOption("u170_s2_p1_opt2_1", "menyebarkan", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u170_s2_p1_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u170_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u170_s2_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u170_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s2_p1_m3_1", "传", "chuán", "menyampaikan / meneruskan"),
            MatchPairItem("u170_s2_p1_m3_2", "传播", "chuánbō", "menyebarkan"),
            MatchPairItem("u170_s2_p1_m3_3", "付出", "fùchū", "mencurahkan / berkorban"),
            MatchPairItem("u170_s2_p1_m3_4", "广", "guǎng", "luas")
        )
    ),

    Exercise(
        id = "u170_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyampaikan / meneruskan",
        sentenceWithBlank = "传 (________)",
        targetHanzi = "传",
        targetPinyin = "chuán",
        correctAnswer = "chuan",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "传"
    ),

    Exercise(
        id = "u170_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyebarkan",
        sentenceWithBlank = "传播 (________)",
        targetHanzi = "传播",
        targetPinyin = "chuánbō",
        correctAnswer = "chuanbo",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "b", "o", "e", "i", "g", "s", "t"),
        audioToSpeak = "传播"
    ),

    Exercise(
        id = "u170_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 把 这 份 资料 传 给 编辑 。",
        targetPinyin = "Qǐng bāng wǒ bǎ zhè fèn zīliào chuán gěi biānjí .",
        targetTranslation = "Tolong bantu saya kirimkan berkas ini ke editor.",
        correctAnswer = "Tolong bantu saya kirimkan berkas ini ke editor.",
        audioToSpeak = "请帮我把这份资料传给编辑。",
        options = listOf(
            "Tolong bantu saya kirimkan berkas ini ke editor.",
            "Berita di internet menyebar sangat cepat akhir-akhir ini.",
            "Ia mencurahkan banyak tenaga demi laporan investigasi ini.",
            "Wawasan wartawan senior itu sangat luas."
        )
    ),

    Exercise(
        id = "u170_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "好 消息 很快 就 在 社区 里 传播 开 了 。",
        targetPinyin = "Hǎo xiāoxi hěnkuài jiù zài shèqū lǐ chuánbō kāi le .",
        targetTranslation = "Kabar baik itu dengan cepat menyebar di lingkungan warga.",
        correctAnswer = "Kabar baik itu dengan cepat menyebar di lingkungan warga.",
        illustrationRes = 0,
        audioToSpeak = "好消息很快就在社区里传播开了。",
        options = listOf(
            "Kabar baik itu dengan cepat menyebar di lingkungan warga.",
            "Tolong oper buku itu ke teman di sebelahmu.",
            "Setiap keberhasilan membutuhkan usaha yang besar.",
            "Jaringan pertemanannya sangat luas di kota ini."
        )
    ),

    Exercise(
        id = "u170_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Boleh minta tolong kirimkan foto yang barusan diambil ke saya?",
        targetHanzi = "麻烦 你 把 刚才 拍 的 照片 传 给 我 。",
        targetPinyin = "Máfan nǐ bǎ gāngcái pāi de zhàopiàn chuán gěi wǒ .",
        wordChips = listOf("麻烦:Máfan", "你:nǐ", "把:bǎ", "刚才:gāngcái", "拍:pāi", "的:de", "照片:zhàopiàn", "传:chuán", "给:gěi", "我:wǒ", "。:."),
        correctAnswer = "麻烦,你,把,刚才,拍,的,照片,传,给,我,。",
        illustrationRes = 0,
        audioToSpeak = "麻烦你把刚才拍的照片传给我。"
    ),

    Exercise(
        id = "u170_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Internet membuat informasi menyebar semakin cepat.",
        targetHanzi = "网络 让 信息 传播 得 越来越 快 。",
        targetPinyin = "Wǎngluò ràng xìnxī chuánbō de yuèláiyuè kuài .",
        wordChips = listOf("网络:Wǎngluò", "让:ràng", "信息:xìnxī", "传播:chuánbō", "得:de", "越来越:yuèláiyuè", "快:kuài", "。:."),
        correctAnswer = "网络,让,信息,传播,得,越来越,快,。",
        audioToSpeak = "网络让信息传播得越来越快。"
    ),

    Exercise(
        id = "u170_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mohon semuanya jangan sembarangan menyebarkan berita yang belum terbukti.",
        targetHanzi = "请 大家 不要 随便 传播 没有 证实 的 消息 。",
        targetPinyin = "Qǐng dàjiā búyào suíbiàn chuánbō méiyǒu zhèngshí de xiāoxi .",
        wordChips = listOf("请:Qǐng", "大家:dàjiā", "不要:búyào", "随便:suíbiàn", "传播:chuánbō", "没有:méiyǒu", "证实:zhèngshí", "的:de", "消息:xiāoxi", "。:."),
        correctAnswer = "请,大家,不要,随便,传播,没有,证实,的,消息,。",
        audioToSpeak = "请大家不要随便传播没有证实的消息。"
    )
)

val bab170Stage2Part2Exercises = listOf(
    Exercise(
        id = "u170_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "付出",
        targetPinyin = "fùchū",
        targetTranslation = "mencurahkan / berkorban",
        correctAnswer = "mencurahkan / berkorban",
        audioToSpeak = "付出",
        pictureOptions = listOf(
            PictureOption("u170_s2_p2_opt1_1", "mencurahkan / berkorban", "", R.drawable.art_rel_care, true),
            PictureOption("u170_s2_p2_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u170_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u170_s2_p2_opt1_4", "jam", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u170_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广",
        targetPinyin = "guǎng",
        targetTranslation = "luas",
        correctAnswer = "luas",
        audioToSpeak = "广",
        pictureOptions = listOf(
            PictureOption("u170_s2_p2_opt2_1", "luas", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u170_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u170_s2_p2_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u170_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s2_p2_m3_1", "传", "chuán", "menyampaikan / meneruskan"),
            MatchPairItem("u170_s2_p2_m3_2", "传播", "chuánbō", "menyebarkan"),
            MatchPairItem("u170_s2_p2_m3_3", "付出", "fùchū", "mencurahkan / berkorban"),
            MatchPairItem("u170_s2_p2_m3_4", "广", "guǎng", "luas")
        )
    ),

    Exercise(
        id = "u170_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencurahkan / berkorban",
        sentenceWithBlank = "付出 (________)",
        targetHanzi = "付出",
        targetPinyin = "fùchū",
        correctAnswer = "fuchu",
        keyboardKeys = listOf("f", "u", "c", "h", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "付出"
    ),

    Exercise(
        id = "u170_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luas",
        sentenceWithBlank = "广 (________)",
        targetHanzi = "广",
        targetPinyin = "guǎng",
        correctAnswer = "guang",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "广"
    ),

    Exercise(
        id = "u170_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 写 好 这 篇 报道 ， 她 付出 了 很多 心血 。",
        targetPinyin = "Wèile xiě hǎo zhè piān bàodào , tā fùchū le hěnduō xīnxuè .",
        targetTranslation = "Demi menulis liputan ini dengan baik, ia mencurahkan banyak tenaga dan pikiran.",
        correctAnswer = "Demi menulis liputan ini dengan baik, ia mencurahkan banyak tenaga dan pikiran.",
        audioToSpeak = "为了写好这篇报道，她付出了很多心血。",
        options = listOf(
            "Demi menulis liputan ini dengan baik, ia mencurahkan banyak tenaga dan pikiran.",
            "Topik yang dibahas dalam seminar ini sangat luas.",
            "Tolong teruskan pesan ini kepada seluruh anggota tim.",
            "Budaya membaca perlu disebarkan sejak usia dini."
        )
    ),

    Exercise(
        id = "u170_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 平时 爱 看 书 ， 知识面 非常 广 。",
        targetPinyin = "Tā píngshí ài kàn shū , zhīshimiàn fēicháng guǎng .",
        targetTranslation = "Ia biasanya suka membaca buku, wawasannya sangat luas.",
        correctAnswer = "Ia biasanya suka membaca buku, wawasannya sangat luas.",
        illustrationRes = 0,
        audioToSpeak = "他平时爱看书，知识面非常广。",
        options = listOf(
            "Ia biasanya suka membaca buku, wawasannya sangat luas.",
            "Semua usaha kerasnya akhirnya membuahkan hasil.",
            "Kabar itu sudah diteruskan ke kantor pusat.",
            "Media massa berperan besar dalam menyebarkan informasi."
        )
    ),

    Exercise(
        id = "u170_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asal mau mencurahkan usaha, pasti akan ada hasilnya.",
        targetHanzi = "只要 肯 付出 努力 ， 就 一定 会 有 收获 。",
        targetPinyin = "Zhǐyào kěn fùchū nǔlì , jiù yídìng huì yǒu shōuhuò .",
        wordChips = listOf("只要:Zhǐyào", "肯:kěn", "付出:fùchū", "努力:nǔlì", "，:,", "就:jiù", "一定:yídìng", "会:huì", "有:yǒu", "收获:shōuhuò", "。:."),
        correctAnswer = "只要,肯,付出,努力,，,就,一定,会,有,收获,。",
        illustrationRes = 0,
        audioToSpeak = "只要肯付出努力，就一定会有收获。"
    ),

    Exercise(
        id = "u170_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kegunaan bahan ramah lingkungan ini sangat luas.",
        targetHanzi = "这 种 环保 材料 的 用途 很 广 。",
        targetPinyin = "Zhè zhǒng huánbǎo cáiliào de yòngtú hěn guǎng .",
        wordChips = listOf("这:Zhè", "种:zhǒng", "环保:huánbǎo", "材料:cáiliào", "的:de", "用途:yòngtú", "很:hěn", "广:guǎng", "。:."),
        correctAnswer = "这,种,环保,材料,的,用途,很,广,。",
        audioToSpeak = "这种环保材料的用途很广。"
    ),

    Exercise(
        id = "u170_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang tua telah berkorban banyak demi tumbuh kembang anak.",
        targetHanzi = "父母 为 孩子 的 成长 付出 了 很多 。",
        targetPinyin = "Fùmǔ wèi háizi de chéngzhǎng fùchū le hěnduō .",
        wordChips = listOf("父母:Fùmǔ", "为:wèi", "孩子:háizi", "的:de", "成长:chéngzhǎng", "付出:fùchū", "了:le", "很多:hěnduō", "。:."),
        correctAnswer = "父母,为,孩子,的,成长,付出,了,很多,。",
        audioToSpeak = "父母为孩子的成长付出了很多。"
    )
)
