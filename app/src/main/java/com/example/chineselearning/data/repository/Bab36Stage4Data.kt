package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab36Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (公园 -> taman kota)
    Exercise(
        id = "u36_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公园",
        targetPinyin = "gōngyuán",
        targetTranslation = "taman kota",
        correctAnswer = "taman kota",
        audioToSpeak = "公园",
        pictureOptions = listOf(
            PictureOption("u36_s4_p1_opt1", "taman kota", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s4_p1_opt2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u36_s4_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s4_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Orang tua bawa anak ke taman.)
    Exercise(
        id = "u36_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan orang tua membawa anak ke taman bermain.",
        targetHanzi = "周末 父母 带 孩子 去 公园 玩耍 。",
        targetPinyin = "Zhōumò fùmǔ dài háizi qù gōngyuán wánshuǎ .",
        wordChips = listOf("周末:zhōumò", "父母:fùmǔ", "带:dài", "孩子:háizi", "去:qù", "公园:gōngyuán", "玩耍:wánshuǎ", "。:."),
        correctAnswer = "周末,父母,带,孩子,去,公园,玩耍,。",
        audioToSpeak = "周末有很多父母带着孩子在公园里玩耍。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Taman & Rumput)
    Exercise(
        id = "u36_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s4_p1_m1", "公园", "gōngyuán", "taman kota"),
            MatchPairItem("u36_s4_p1_m2", "草", "cǎo", "rumput"),
            MatchPairItem("u36_s4_p1_m3", "绿色", "lǜsè", "warna hijau"),
            MatchPairItem("u36_s4_p1_m4", "玩耍", "wánshuǎ", "bermain")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (taman -> gōngyuán)
    Exercise(
        id = "u36_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman kota",
        sentenceWithBlank = "公园 (________)",
        targetHanzi = "公园",
        targetPinyin = "gōngyuán",
        correctAnswer = "gongyuan",
        keyboardKeys = listOf("g", "o", "n", "y", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "公园"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi tiba, rumput hijau tumbuh keluar.",
        targetHanzi = "春天 刚刚 到了 ， 绿 草 长 出来 了 。",
        targetPinyin = "Chūntiān gānggāng dàole , lǜ cǎo zhǎng chūlái le .",
        wordChips = listOf("春天:chūntiān", "刚刚:gānggāng", "到了:dàole", "，:,", "绿:lǜ", "草:cǎo", "长:zhǎng", "出来:chūlái", "了:le", "。:."),
        correctAnswer = "春天,刚刚,到了,，,绿,草,长,出来,了,。",
        illustrationRes = 0,
        audioToSpeak = "春天刚刚到来，嫩绿的细草钻出了地面。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我家 附近 的 公园 又 大 又 美 。",
        targetPinyin = "Wǒjiā fùjìn de gōngyuán yòu dà yòu měi .",
        targetTranslation = "Taman di dekat rumah kami luas dan indah.",
        correctAnswer = "Wǒjiā fùjìn de gōngyuán yòu dà yòu měi .\n我家 附近 的 公园 又 大 又 美 。",
        options = listOf(
            "Wǒjiā fùjìn de gōngyuán yòu dà yòu měi .\n我家 附近 的 公园 又 大 又 美 。",
            "Xuéxiào pángbiān de huāyuán yòu lǜ yòu jìng .\n学校 旁边 的 花园 又 绿 又 净 。",
            "Xiǎoqū lǐmiàn de cǎopíng yòu ruǎn yòu mì .\n小区 里面 的 草坪 又 软 又 密 。"
        ),
        audioToSpeak = "我家附近的花园公园又大又美。"
    ),

    // 7. Soal 7: Pilihan Gambar (草 -> rumput)
    Exercise(
        id = "u36_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "草",
        targetPinyin = "cǎo",
        targetTranslation = "rumput",
        correctAnswer = "rumput",
        audioToSpeak = "草",
        pictureOptions = listOf(
            PictureOption("u36_s4_p1_opt7_1", "rumput", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s4_p1_opt7_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s4_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s4_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (rumput -> cǎo)
    Exercise(
        id = "u36_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumput",
        sentenceWithBlank = "草 (________)",
        targetHanzi = "草",
        targetPinyin = "cǎo",
        correctAnswer = "cao",
        keyboardKeys = listOf("c", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "草"
    ),

    // 9. Soal 9: Susun Kalimat (Jangan menginjak rumput kecil tepi jalan.)
    Exercise(
        id = "u36_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong jangan menginjak rumput kecil di pinggir jalan.",
        targetHanzi = "请 大家 不要 踩 踏 路边 的 小 草 。",
        targetPinyin = "Qǐng dàjiā búyào cǎi tà lùbiān de xiǎo cǎo .",
        wordChips = listOf("请:qǐng", "大家:dàjiā", "不要:búyào", "踩:cǎi", "踏:tà", "路边:lùbiān", "的:de", "小:xiǎo", "草:cǎo", "。:."),
        correctAnswer = "请,大家,不要,踩,踏,路边,的,小,草,。",
        audioToSpeak = "请大家不要踩踏路边的小草。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Taman & Rumput)
    Exercise(
        id = "u36_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s4_p1_m10_1", "公园", "gōngyuán", "taman umum"),
            MatchPairItem("u36_s4_p1_m10_2", "草", "cǎo", "rumput"),
            MatchPairItem("u36_s4_p1_m3", "长出来", "zhǎng chūlái", "tumbuh keluar"),
            MatchPairItem("u36_s4_p1_m4", "路边", "lùbiān", "pinggir jalan")
        )
    )
)

val bab36Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (草地 -> padang rumput)
    Exercise(
        id = "u36_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "草地",
        targetPinyin = "cǎodì",
        targetTranslation = "padang rumput",
        correctAnswer = "padang rumput",
        audioToSpeak = "草地",
        pictureOptions = listOf(
            PictureOption("u36_s4_p2_opt1", "padang rumput", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s4_p2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u36_s4_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Anak-anak berlari di padang rumput.)
    Exercise(
        id = "u36_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak-anak berlari gembira di atas padang rumput.",
        targetHanzi = "孩子 们 在 草地 上 快乐 奔跑 。",
        targetPinyin = "Háizi men zài cǎodì shang kuàilè bēnpǎo .",
        wordChips = listOf("孩子:háizi", "们:men", "在:zài", "草地:cǎodì", "上:shang", "快乐:kuàilè", "奔跑:bēnpǎo", "。:."),
        correctAnswer = "孩子,们,在,草地,上,快乐,奔跑,。",
        audioToSpeak = "孩子们在开阔平坦的草地上欢快地奔跑。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Padang Rumput & Pohon)
    Exercise(
        id = "u36_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s4_p2_m1", "草地", "cǎodì", "padang rumput"),
            MatchPairItem("u36_s4_p2_m2", "树", "shù", "pohon"),
            MatchPairItem("u36_s4_p2_m3", "高大", "gāodà", "tinggi besar"),
            MatchPairItem("u36_s4_p2_m4", "奔跑", "bēnpǎo", "berlari kencang")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (padang rumput -> cǎodì)
    Exercise(
        id = "u36_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "padang rumput",
        sentenceWithBlank = "草地 (________)",
        targetHanzi = "草地",
        targetPinyin = "cǎodì",
        correctAnswer = "caodi",
        keyboardKeys = listOf("c", "a", "o", "d", "i", "e", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "草地"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua sisi jalan ditanami pohon yang tinggi besar.",
        targetHanzi = "马路 两边 种 满 了 高大 的 树 。",
        targetPinyin = "Mǎlù liǎngbiān zhòng mǎn le gāodà de shù .",
        wordChips = listOf("马路:mǎlù", "两边:liǎngbiān", "种:zhòng", "满:mǎn", "了:le", "高大:gāodà", "的:de", "树:shù", "。:."),
        correctAnswer = "马路,两边,种,满,了,高大,的,树,。",
        illustrationRes = 0,
        audioToSpeak = "马路两旁种满了高大葱绿的树木。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 鸟 在 绿 树 上 欢快 唱歌 。",
        targetPinyin = "Xiǎo niǎo zài lǜ shù shang huānkuài chànggē .",
        targetTranslation = "Burung berkicau gembira di atas pohon hijau.",
        correctAnswer = "Xiǎo niǎo zài lǜ shù shang huānkuài chànggē .\n小 鸟 在 绿 树 上 欢快 唱歌 。",
        options = listOf(
            "Xiǎo niǎo zài lǜ shù shang huānkuài chànggē .\n小 鸟 在 绿 树 上 欢快 唱歌 。",
            "Sōng shǔ zài dà shù jiān zìyóu tiàoyuè .\n松 鼠 在 大 树 间 自由 跳跃 。",
            "Hóu zi zài shù zhī tóu huānkuài wánnào .\n猴 子 在 树 枝 头 欢快 玩闹 。"
        ),
        audioToSpeak = "小鸟在绿树上欢快唱歌。"
    ),

    // 7. Soal 7: Pilihan Gambar (树 -> pohon)
    Exercise(
        id = "u36_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "树",
        targetPinyin = "shù",
        targetTranslation = "pohon",
        correctAnswer = "pohon",
        audioToSpeak = "树",
        pictureOptions = listOf(
            PictureOption("u36_s4_p2_opt7_1", "pohon", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s4_p2_opt7_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u36_s4_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (pohon -> shù)
    Exercise(
        id = "u36_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pohon",
        sentenceWithBlank = "树 (________)",
        targetHanzi = "树",
        targetPinyin = "shù",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "树"
    ),

    // 9. Soal 9: Susun Kalimat (Musim panas duduk di bawah pohon sejuk.)
    Exercise(
        id = "u36_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim panas duduk di bawah pohon besar sangat sejuk.",
        targetHanzi = "夏天 坐 在 大 树 下 很 凉快 。",
        targetPinyin = "Xiàtiān zuò zài dà shù xià hěn liángkuai .",
        wordChips = listOf("夏天:xiàtiān", "坐:zuò", "在:zài", "大:dà", "树:shù", "下:xià", "很:hěn", "凉快:liángkuai", "。:."),
        correctAnswer = "夏天,坐,在,大,树,下,很,凉快,。",
        audioToSpeak = "夏天坐在大树下很凉快。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Padang Rumput & Pohon)
    Exercise(
        id = "u36_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s4_p2_m10_1", "草地", "cǎodì", "padang rumput"),
            MatchPairItem("u36_s4_p2_m10_2", "树", "shù", "pohon"),
            MatchPairItem("u36_s4_p2_m3", "凉快", "liángkuai", "sejuk / adem"),
            MatchPairItem("u36_s4_p2_m4", "马路", "mǎlù", "jalan raya")
        )
    )
)
