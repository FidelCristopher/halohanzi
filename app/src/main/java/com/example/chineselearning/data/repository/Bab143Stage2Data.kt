package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 143 (New HSK 5) — Stage 2: 彻底, 处, 当中, 地理
val bab143Stage2Part1Exercises = listOf(
    Exercise(
        id = "u143_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "彻底",
        targetPinyin = "chèdǐ",
        targetTranslation = "tuntas / menyeluruh",
        correctAnswer = "tuntas / menyeluruh",
        audioToSpeak = "彻底",
        pictureOptions = listOf(
            PictureOption("u143_s2_p1_q1_o_1", "tuntas / menyeluruh", "", R.drawable.art_clean_bath, true),
            PictureOption("u143_s2_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u143_s2_p1_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u143_s2_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u143_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处",
        targetPinyin = "chù",
        targetTranslation = "tempat / lokasi / bagian",
        correctAnswer = "tempat / lokasi / bagian",
        audioToSpeak = "处",
        pictureOptions = listOf(
            PictureOption("u143_s2_p1_q2_o_1", "tempat / lokasi / bagian", "", R.drawable.art_pos_in, true),
            PictureOption("u143_s2_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u143_s2_p1_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u143_s2_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u143_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s2_p1_q3_1", "彻底", "chèdǐ", "tuntas / menyeluruh"),
            MatchPairItem("u143_s2_p1_q3_2", "处", "chù", "tempat / bagian"),
            MatchPairItem("u143_s2_p1_q3_3", "清理", "qīnglǐ", "membersihkan"),
            MatchPairItem("u143_s2_p1_q3_4", "远处", "yuǎnchù", "kejauhan")
        )
    ),

    Exercise(
        id = "u143_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tuntas / menyeluruh",
        sentenceWithBlank = "彻底 (________)",
        targetHanzi = "彻底",
        targetPinyin = "chèdǐ",
        correctAnswer = "chedi",
        keyboardKeys = listOf("c", "h", "e", "d", "i", "a", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "彻底"
    ),

    Exercise(
        id = "u143_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat / lokasi / bagian",
        sentenceWithBlank = "处 (________)",
        targetHanzi = "处",
        targetPinyin = "chù",
        correctAnswer = "chu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "处"
    ),

    Exercise(
        id = "u143_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 把 房间 的 每个 角落 都 彻底 打扫 了 一遍",
        targetPinyin = "Zhōumò wǒmen bǎ fángjiān de měigè jiǎoluò dōu chèdǐ dǎsǎo le yíbiàn",
        targetTranslation = "Akhir pekan kami membersihkan setiap sudut kamar secara menyeluruh.",
        options = listOf(
            "Akhir pekan kami membersihkan setiap sudut kamar secara menyeluruh.",
            "Pagi hari kami sarapan roti hangat sambil membaca berita di ruang tamu.",
            "Sore hari kami berjalan santai di tepi sungai menikmati angin sepoi-sepoi.",
            "Malam hari kami menonton film dokumenter tentang pegunungan bersalju."
        ),
        correctAnswer = "Akhir pekan kami membersihkan setiap sudut kamar secara menyeluruh.",
        audioToSpeak = "周末我们把房间的每个角落都彻底打扫了一遍。"
    ),

    Exercise(
        id = "u143_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "站 在 山顶 观景台 上 可以 将 远 处 的 城市 风光 尽收眼底",
        targetPinyin = "Zhàn zài shāndǐng guānjǐngtái shàng kěyǐ jiāng yuǎn chù de chéngshì fēngguāng jìnshōuyǎndǐ",
        targetTranslation = "Berdiri di gardu pandang puncak gunung, kita bisa melihat pemandangan kota di kejauhan secara utuh.",
        options = listOf(
            "Berdiri di gardu pandang puncak gunung, kita bisa melihat pemandangan kota di kejauhan secara utuh.",
            "Duduk di ruang baca perpustakaan, kita bisa meminjam berbagai buku geografi dunia.",
            "Berjalan di sepanjang pasar malam, kita bisa mencicipi aneka jajanan khas daerah.",
            "Menunggu di lobi stasiun utama, kita bisa melihat jadwal kereta di layar besar."
        ),
        correctAnswer = "Berdiri di gardu pandang puncak gunung, kita bisa melihat pemandangan kota di kejauhan secara utuh.",
        audioToSpeak = "站在山顶观景台上可以将远处的城市风光尽收眼底。"
    ),

    Exercise(
        id = "u143_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "新 建 的 地铁 线路 彻底 解决 了 城东 居民 出行 难 的 问题",
        targetPinyin = "Xīn jiàn de dìtiě xiànlù chèdǐ jiějué le chéngdōng jūmín chūxíng nán de wèntí",
        targetTranslation = "Jalur MRT yang baru dibangun menuntaskan secara menyeluruh masalah transportasi warga timur kota.",
        sentenceWithBlank = "Jalur MRT yang baru dibangun menuntaskan secara ________ masalah transportasi warga timur kota.",
        options = listOf("menyeluruh", "kuno", "jarak jauh", "melampaui"),
        correctAnswer = "menyeluruh",
        audioToSpeak = "新建的地铁线路彻底解决了城东居民出行难的问题。"
    ),

    Exercise(
        id = "u143_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tempat mana saja di peta ini yang ingin kamu kunjungi?",
        targetHanzi = "地图 上 这 几 处 景点 你 想 去 哪儿",
        targetPinyin = "Dìtú shàng zhè jǐ chù jǐngdiǎn nǐ xiǎng qù nǎr",
        wordChips = listOf("地图:Dìtú", "上:shàng", "这:zhè", "几:jǐ", "处:chù", "景点:jǐngdiǎn", "你:nǐ", "想:xiǎng", "去:qù", "哪儿:nǎr"),
        correctAnswer = "地图,上,这,几,处,景点,你,想,去,哪儿",
        illustrationRes = 0,
        audioToSpeak = "地图上这几处景点你想去哪儿。"
    ),

    Exercise(
        id = "u143_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masalah kemacetan di persimpangan itu akhirnya teratasi secara tuntas.",
        targetHanzi = "那个 路口 的 堵车 问题 彻底 解决 了",
        targetPinyin = "Nàge lùkǒu de dǔchē wèntí chèdǐ jiějué le",
        wordChips = listOf("那个:Nàge", "路口:lùkǒu", "的:de", "堵车:dǔchē", "问题:wèntí", "彻底:chèdǐ", "解决:jiějué", "了:le"),
        correctAnswer = "那个,路口,的,堵车,问题,彻底,解决,了",
        audioToSpeak = "那个路口的堵车问题彻底解决了。"
    )
)

val bab143Stage2Part2Exercises = listOf(
    Exercise(
        id = "u143_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当中",
        targetPinyin = "dāngzhōng",
        targetTranslation = "di tengah / di antara",
        correctAnswer = "di tengah / di antara",
        audioToSpeak = "当中",
        pictureOptions = listOf(
            PictureOption("u143_s2_p2_q1_o_1", "di tengah / di antara", "", R.drawable.art_pos_in, true),
            PictureOption("u143_s2_p2_q1_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u143_s2_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u143_s2_p2_q1_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u143_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地理",
        targetPinyin = "dìlǐ",
        targetTranslation = "geografi",
        correctAnswer = "geografi",
        audioToSpeak = "地理",
        pictureOptions = listOf(
            PictureOption("u143_s2_p2_q2_o_1", "geografi", "", R.drawable.art_tour_travel, true),
            PictureOption("u143_s2_p2_q2_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u143_s2_p2_q2_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u143_s2_p2_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u143_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s2_p2_q3_1", "当中", "dāngzhōng", "di tengah / di antara"),
            MatchPairItem("u143_s2_p2_q3_2", "地理", "dìlǐ", "geografi"),
            MatchPairItem("u143_s2_p2_q3_3", "位置", "wèizhì", "lokasi / posisi"),
            MatchPairItem("u143_s2_p2_q3_4", "地图", "dìtú", "peta")
        )
    ),

    Exercise(
        id = "u143_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di tengah / di antara",
        sentenceWithBlank = "当中 (________)",
        targetHanzi = "当中",
        targetPinyin = "dāngzhōng",
        correctAnswer = "dangzhong",
        keyboardKeys = listOf("d", "a", "n", "g", "z", "h", "o", "e", "i", "u", "b", "j"),
        audioToSpeak = "当中"
    ),

    Exercise(
        id = "u143_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "geografi",
        sentenceWithBlank = "地理 (________)",
        targetHanzi = "地理",
        targetPinyin = "dìlǐ",
        correctAnswer = "dili",
        keyboardKeys = listOf("d", "i", "l", "a", "e", "o", "u", "b", "g", "h", "j", "m"),
        audioToSpeak = "地理"
    ),

    Exercise(
        id = "u143_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 我们 参观 过 的 众多 古镇 当中 这 座 水乡 最 令 人 难忘",
        targetPinyin = "Zài wǒmen cānguān guò de zhòngduō gǔzhèn dāngzhōng zhè zuò shuǐxiāng zuì lìng rén nánwàng",
        targetTranslation = "Di antara banyak kota tua yang pernah kami kunjungi, desa air ini yang paling berkesan.",
        options = listOf(
            "Di antara banyak kota tua yang pernah kami kunjungi, desa air ini yang paling berkesan.",
            "Sepanjang jalan menuju pelabuhan utara, terdapat banyak kedai makanan laut segar.",
            "Menjelang musim semi tahun ini, taman bunga di pusat kota mulai menata tanaman baru.",
            "Setelah menyelesaikan tugas kelompok, para mahasiswa makan siang bersama di kantin."
        ),
        correctAnswer = "Di antara banyak kota tua yang pernah kami kunjungi, desa air ini yang paling berkesan.",
        audioToSpeak = "在我们参观过的众多古镇当中这座水乡最令人难忘。"
    ),

    Exercise(
        id = "u143_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 港口 城市 地理 位置 优越 自古 就是 贸易 枢纽",
        targetPinyin = "Zhè zuò gǎngkǒu chéngshì dìlǐ wèizhì yōuyuè zìgǔ jiùshì màoyì shūniǔ",
        targetTranslation = "Kota pelabuhan ini memiliki letak geografis yang strategis dan sejak dulu menjadi pusat perdagangan.",
        options = listOf(
            "Kota pelabuhan ini memiliki letak geografis yang strategis dan sejak dulu menjadi pusat perdagangan.",
            "Sekolah dasar di desa ini memiliki perpustakaan kecil yang penuh buku cerita bergambar.",
            "Restoran di pinggir danau ini memiliki teras kayu yang sangat nyaman untuk bersantai.",
            "Kereta listrik jalur selatan ini memiliki jadwal keberangkatan setiap lima belas menit."
        ),
        correctAnswer = "Kota pelabuhan ini memiliki letak geografis yang strategis dan sejak dulu menjadi pusat perdagangan.",
        audioToSpeak = "这座港口城市地理位置优越自古就是贸易枢纽。"
    ),

    Exercise(
        id = "u143_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 从小 就 对 世界 地理 和 各国 地图 充满 兴趣",
        targetPinyin = "Wǒ cóngxiǎo jiù duì shìjiè dìlǐ hé gèguó dìtú chōngmǎn xìngqù",
        targetTranslation = "Sejak kecil saya sudah sangat tertarik pada geografi dunia dan peta berbagai negara.",
        sentenceWithBlank = "Sejak kecil saya sudah sangat tertarik pada ________ dunia dan peta berbagai negara.",
        options = listOf("geografi", "permukaan", "ruang", "status"),
        correctAnswer = "geografi",
        audioToSpeak = "我从小就对世界地理和各国地图充满兴趣。"
    ),

    Exercise(
        id = "u143_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di tengah lapangan berdiri sebuah air mancur yang indah.",
        targetHanzi = "广场 当中 有 一 座 漂亮 的 喷泉",
        targetPinyin = "Guǎngchǎng dāngzhōng yǒu yí zuò piàoliang de pēnquán",
        wordChips = listOf("广场:Guǎngchǎng", "当中:dāngzhōng", "有:yǒu", "一:yí", "座:zuò", "漂亮:piàoliang", "的:de", "喷泉:pēnquán"),
        correctAnswer = "广场,当中,有,一,座,漂亮,的,喷泉",
        illustrationRes = 0,
        audioToSpeak = "广场当中有一座漂亮的喷泉。"
    ),

    Exercise(
        id = "u143_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelajaran geografi membantu kita mengenal gunung dan samudra di bumi.",
        targetHanzi = "地理 课 帮 我们 认识 地球 的 山川",
        targetPinyin = "Dìlǐ kè bāng wǒmen rènshi dìqiú de shānchuān",
        wordChips = listOf("地理:Dìlǐ", "课:kè", "帮:bāng", "我们:wǒmen", "认识:rènshi", "地球:dìqiú", "的:de", "山川:shānchuān"),
        correctAnswer = "地理,课,帮,我们,认识,地球,的,山川",
        audioToSpeak = "地理课帮我们认识地球的山川。"
    )
)
