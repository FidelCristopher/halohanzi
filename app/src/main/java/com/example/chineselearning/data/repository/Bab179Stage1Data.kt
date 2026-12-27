package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage1Part1Exercises = listOf(
    Exercise(
        id = "u179_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比喻",
        targetPinyin = "bǐyù",
        targetTranslation = "perumpamaan / metafora",
        correctAnswer = "perumpamaan / metafora",
        audioToSpeak = "比喻",
        pictureOptions = listOf(
            PictureOption("u179_s1_p1_opt1_1", "perumpamaan / metafora", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u179_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u179_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u179_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u179_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差别",
        targetPinyin = "chābié",
        targetTranslation = "perbedaan",
        correctAnswer = "perbedaan",
        audioToSpeak = "差别",
        pictureOptions = listOf(
            PictureOption("u179_s1_p1_opt2_1", "perbedaan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u179_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u179_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u179_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s1_p1_m3_1", "比喻", "bǐyù", "perumpamaan / metafora"),
            MatchPairItem("u179_s1_p1_m3_2", "差别", "chābié", "perbedaan"),
            MatchPairItem("u179_s1_p1_m3_3", "程度", "chéngdù", "tingkat / taraf"),
            MatchPairItem("u179_s1_p1_m3_4", "度", "dù", "derajat / melewati")
        )
    ),

    Exercise(
        id = "u179_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perumpamaan / metafora",
        sentenceWithBlank = "比喻 (________)",
        targetHanzi = "比喻",
        targetPinyin = "bǐyù",
        correctAnswer = "biyu",
        keyboardKeys = listOf("b", "i", "y", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "比喻"
    ),

    Exercise(
        id = "u179_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perbedaan",
        sentenceWithBlank = "差别 (________)",
        targetHanzi = "差别",
        targetPinyin = "chābié",
        correctAnswer = "chabie",
        keyboardKeys = listOf("c", "h", "a", "b", "i", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "差别"
    ),

    Exercise(
        id = "u179_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 用 一 个 生动 的 比喻 解释 了 这 个 道理 。",
        targetPinyin = "Lǎoshī yòng yí ge shēngdòng de bǐyù jiěshì le zhè ge dàolǐ .",
        targetTranslation = "Guru memakai sebuah perumpamaan yang hidup untuk menjelaskan prinsip ini.",
        correctAnswer = "Guru memakai sebuah perumpamaan yang hidup untuk menjelaskan prinsip ini.",
        audioToSpeak = "老师用一个生动的比喻解释了这个道理。",
        options = listOf(
            "Guru memakai sebuah perumpamaan yang hidup untuk menjelaskan prinsip ini.",
            "Perbedaan kedua ponsel ini terutama ada pada kameranya.",
            "Tingkat kemahiran bahasa Mandarinnya sudah sangat tinggi.",
            "Suhu udara hari ini mencapai tiga puluh derajat."
        )
    ),

    Exercise(
        id = "u179_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这两 款 咖啡 的 口味 差别 非常 明显 。",
        targetPinyin = "Zhèliǎng kuǎn kāfēi de kǒuwèi chābié fēicháng míngxiǎn .",
        targetTranslation = "Perbedaan rasa kedua jenis kopi ini sangat jelas.",
        correctAnswer = "Perbedaan rasa kedua jenis kopi ini sangat jelas.",
        illustrationRes = 0,
        audioToSpeak = "这两款咖啡的口味差别非常明显。",
        options = listOf(
            "Perbedaan rasa kedua jenis kopi ini sangat jelas.",
            "Perumpamaan dalam puisi itu sangat menyentuh.",
            "Kami puas pada tingkat tertentu dengan hasilnya.",
            "Kami menghabiskan akhir pekan yang santai di pantai."
        )
    ),

    Exercise(
        id = "u179_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang sering mengumpamakan guru sebagai tukang kebun yang tekun.",
        targetHanzi = "人们 常 把 老师 比喻 成 辛勤 的 园丁 。",
        targetPinyin = "Rénmen cháng bǎ lǎoshī bǐyù chéng xīnqín de yuándīng .",
        wordChips = listOf("人们:Rénmen", "常:cháng", "把:bǎ", "老师:lǎoshī", "比喻:bǐyù", "成:chéng", "辛勤:xīnqín", "的:de", "园丁:yuándīng", "。:."),
        correctAnswer = "人们,常,把,老师,比喻,成,辛勤,的,园丁,。",
        illustrationRes = 0,
        audioToSpeak = "人们常把老师比喻成辛勤的园丁。"
    ),

    Exercise(
        id = "u179_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebiasaan makan wilayah utara dan selatan memiliki perbedaan besar.",
        targetHanzi = "南北方 的 饮食 习惯 存在 很 大 差别 。",
        targetPinyin = "Nánběifāng de yǐnshí xíguàn cúnzài hěn dà chābié .",
        wordChips = listOf("南北方:Nánběifāng", "的:de", "饮食:yǐnshí", "习惯:xíguàn", "存在:cúnzài", "很:hěn", "大:dà", "差别:chābié", "。:."),
        correctAnswer = "南北方,的,饮食,习惯,存在,很,大,差别,。",
        audioToSpeak = "南北方的饮食习惯存在很大差别。"
    ),

    Exercise(
        id = "u179_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua rencana ini kelihatannya tidak ada perbedaan terlalu besar.",
        targetHanzi = "这 两 份 方案 看 起来 没 什么 太 大 差别 。",
        targetPinyin = "Zhè liǎng fèn fāng'àn kàn qǐlái méi shénme tài dà chābié .",
        wordChips = listOf("这:Zhè", "两:liǎng", "份:fèn", "方案:fāng'àn", "看:kàn", "起来:qǐlái", "没:méi", "什么:shénme", "太:tài", "大:dà", "差别:chābié", "。:."),
        correctAnswer = "这,两,份,方案,看,起来,没,什么,太,大,差别,。",
        audioToSpeak = "这两份方案看起来没什么太大差别。"
    )
)

val bab179Stage1Part2Exercises = listOf(
    Exercise(
        id = "u179_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "程度",
        targetPinyin = "chéngdù",
        targetTranslation = "tingkat / taraf",
        correctAnswer = "tingkat / taraf",
        audioToSpeak = "程度",
        pictureOptions = listOf(
            PictureOption("u179_s1_p2_opt1_1", "tingkat / taraf", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u179_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u179_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u179_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u179_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "度",
        targetPinyin = "dù",
        targetTranslation = "derajat / melewati",
        correctAnswer = "derajat / melewati",
        audioToSpeak = "度",
        pictureOptions = listOf(
            PictureOption("u179_s1_p2_opt2_1", "derajat / melewati", "", R.drawable.art_cal_today, true),
            PictureOption("u179_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u179_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u179_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u179_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s1_p2_m3_1", "比喻", "bǐyù", "perumpamaan / metafora"),
            MatchPairItem("u179_s1_p2_m3_2", "差别", "chābié", "perbedaan"),
            MatchPairItem("u179_s1_p2_m3_3", "程度", "chéngdù", "tingkat / taraf"),
            MatchPairItem("u179_s1_p2_m3_4", "度", "dù", "derajat / melewati")
        )
    ),

    Exercise(
        id = "u179_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat / taraf",
        sentenceWithBlank = "程度 (________)",
        targetHanzi = "程度",
        targetPinyin = "chéngdù",
        correctAnswer = "chengdu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "d", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "程度"
    ),

    Exercise(
        id = "u179_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "derajat / melewati",
        sentenceWithBlank = "度 (________)",
        targetHanzi = "度",
        targetPinyin = "dù",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "度"
    ),

    Exercise(
        id = "u179_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 汉语 已经 达到 可以 自由 交流 的 程度 。",
        targetPinyin = "Tā de Hànyǔ yǐjīng dádào kěyǐ zìyóu jiāoliú de chéngdù .",
        targetTranslation = "Bahasa Mandarinnya sudah mencapai tingkat bisa berkomunikasi dengan bebas.",
        correctAnswer = "Bahasa Mandarinnya sudah mencapai tingkat bisa berkomunikasi dengan bebas.",
        audioToSpeak = "她的汉语已经达到可以自由交流的程度。",
        options = listOf(
            "Bahasa Mandarinnya sudah mencapai tingkat bisa berkomunikasi dengan bebas.",
            "Hari ini suhunya sekitar dua puluh lima derajat, sangat nyaman.",
            "Perumpamaan yang ia pakai membuat semua orang langsung paham.",
            "Perbedaan harga keduanya tidak sampai sepuluh yuan."
        )
    ),

    Exercise(
        id = "u179_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 室外 温度 只有 零下 五 度 ， 非常 冷 。",
        targetPinyin = "Jīntiān shìwài wēndù zhǐyǒu língxià wǔ dù , fēicháng lěng .",
        targetTranslation = "Hari ini suhu di luar ruangan hanya minus lima derajat, sangat dingin.",
        correctAnswer = "Hari ini suhu di luar ruangan hanya minus lima derajat, sangat dingin.",
        illustrationRes = 0,
        audioToSpeak = "今天室外温度只有零下五度，非常冷。",
        options = listOf(
            "Hari ini suhu di luar ruangan hanya minus lima derajat, sangat dingin.",
            "Kerusakan jalan tidak sampai pada tingkat yang parah.",
            "Perumpamaan ini sangat tepat menggambarkan situasi kita.",
            "Ada perbedaan tipis antara kedua kata tersebut."
        )
    ),

    Exercise(
        id = "u179_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada taraf yang besar, keberhasilan berasal dari kebiasaan sehari-hari.",
        targetHanzi = "在 很 大 程度 上 ， 成功 来自 平时 的 积累 。",
        targetPinyin = "Zài hěn dà chéngdù shàng , chénggōng láizì píngshí de jīlěi .",
        wordChips = listOf("在:Zài", "很:hěn", "大:dà", "程度:chéngdù", "上:shàng", "，:,", "成功:chénggōng", "来自:láizì", "平时:píngshí", "的:de", "积累:jīlěi", "。:."),
        correctAnswer = "在,很,大,程度,上,，,成功,来自,平时,的,积累,。",
        illustrationRes = 0,
        audioToSpeak = "在很大程度上，成功来自平时的积累。"
    ),

    Exercise(
        id = "u179_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong atur AC ke suhu dua puluh enam derajat ya.",
        targetHanzi = "请 把 空调 调 到 二十六 度 吧 。",
        targetPinyin = "Qǐng bǎ kōngtiáo tiáo dào èrshíliù dù ba .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "空调:kōngtiáo", "调:tiáo", "到:dào", "二十六:èrshíliù", "度:dù", "吧:ba", "。:."),
        correctAnswer = "请,把,空调,调,到,二十六,度,吧,。",
        audioToSpeak = "请把空调调到二十六度吧。"
    ),

    Exercise(
        id = "u179_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga semuanya melewati liburan yang menyenangkan di sini!",
        targetHanzi = "祝 大家 在 这里 度 过 一 个 愉快 的 假期 ！",
        targetPinyin = "Zhù dàjiā zài zhèlǐ dù guò yí ge yúkuài de jiàqī !",
        wordChips = listOf("祝:Zhù", "大家:dàjiā", "在:zài", "这里:zhèlǐ", "度:dù", "过:guò", "一:yí", "个:ge", "愉快:yúkuài", "的:de", "假期:jiàqī", "！:!"),
        correctAnswer = "祝,大家,在,这里,度,过,一,个,愉快,的,假期,！",
        audioToSpeak = "祝大家在这里度过一个愉快的假期！"
    )
)
