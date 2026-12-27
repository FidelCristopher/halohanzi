package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 128 (New HSK 5) — Stage 4: 集体, 毛病, 燃烧, 弱
val bab128Stage4Part1Exercises = listOf(
    Exercise(
        id = "u128_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集体",
        targetPinyin = "jítǐ",
        targetTranslation = "kolektif / bersama",
        correctAnswer = "kolektif / bersama",
        audioToSpeak = "集体",
        pictureOptions = listOf(
            PictureOption("u128_s4_p1_q1_o_1", "kolektif / bersama", "", R.drawable.art_two_friends, true),
            PictureOption("u128_s4_p1_q1_o_2", "satu orang", "", R.drawable.art_person_single, false),
            PictureOption("u128_s4_p1_q1_o_3", "kamar tidur", "", R.drawable.art_fam_room, false),
            PictureOption("u128_s4_p1_q1_o_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u128_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛病",
        targetPinyin = "máobìng",
        targetTranslation = "gangguan / kebiasaan buruk",
        correctAnswer = "gangguan / kebiasaan buruk",
        audioToSpeak = "毛病",
        pictureOptions = listOf(
            PictureOption("u128_s4_p1_q2_o_1", "gangguan / kebiasaan buruk", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u128_s4_p1_q2_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u128_s4_p1_q2_o_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u128_s4_p1_q2_o_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u128_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s4_p1_q3_1", "集体", "jítǐ", "kolektif / bersama"),
            MatchPairItem("u128_s4_p1_q3_2", "毛病", "máobìng", "gangguan / kebiasaan buruk"),
            MatchPairItem("u128_s4_p1_q3_3", "荣誉", "róngyù", "kehormatan"),
            MatchPairItem("u128_s4_p1_q3_4", "改掉", "gǎidiào", "mengubah / menghilangkan")
        )
    ),

    Exercise(
        id = "u128_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kolektif / bersama",
        sentenceWithBlank = "集体 (________)",
        targetHanzi = "集体",
        targetPinyin = "jítǐ",
        correctAnswer = "jiti",
        keyboardKeys = listOf("j", "i", "t", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "集体"
    ),

    Exercise(
        id = "u128_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gangguan / kebiasaan buruk",
        sentenceWithBlank = "毛病 (________)",
        targetHanzi = "毛病",
        targetPinyin = "máobìng",
        correctAnswer = "maobing",
        keyboardKeys = listOf("m", "a", "o", "b", "i", "n", "g", "e", "u", "d", "h", "j"),
        audioToSpeak = "毛病"
    ),

    Exercise(
        id = "u128_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 每年 春天 都 会 组织 员工 进行 集体 体检",
        targetPinyin = "Gōngsī měinián chūntiān dōu huì zǔzhī yuángōng jìnxíng jítǐ tǐjiǎn",
        targetTranslation = "Setiap musim semi perusahaan mengorganisasi seluruh karyawan menjalani pemeriksaan kesehatan bersama.",
        options = listOf(
            "Setiap musim semi perusahaan mengorganisasi seluruh karyawan menjalani pemeriksaan kesehatan bersama.",
            "Setiap musim gugur sekolah mengajak para siswa berkunjung ke museum sejarah kota.",
            "Setiap akhir tahun keluarga besar berkumpul merayakan makan malam di kampung.",
            "Setiap awal bulan tim pemasaran meninjau capaian penjualan di seluruh cabang."
        ),
        correctAnswer = "Setiap musim semi perusahaan mengorganisasi seluruh karyawan menjalani pemeriksaan kesehatan bersama.",
        audioToSpeak = "公司每年春天都会组织员工进行集体体检。"
    ),

    Exercise(
        id = "u128_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 下定 决心 改掉 晚睡 晚起 的 坏 毛病",
        targetPinyin = "Tā xiàdìng juéxīn gǎidiào wǎnshuì wǎnqǐ de huài máobìng",
        targetTranslation = "Ia bertekad kuat menghilangkan kebiasaan buruk tidur larut dan bangun kesiangan.",
        options = listOf(
            "Ia bertekad kuat menghilangkan kebiasaan buruk tidur larut dan bangun kesiangan.",
            "Ia bersemangat mengikuti klub fotografi untuk mengabadikan keindahan alam.",
            "Ia rajin mencatat setiap resep masakan sehat yang dipelajari dari ibunya.",
            "Ia sabar membimbing adik mengerjakan latihan soal matematika setiap sore."
        ),
        correctAnswer = "Ia bertekad kuat menghilangkan kebiasaan buruk tidur larut dan bangun kesiangan.",
        audioToSpeak = "他下定决心改掉晚睡晚起的坏毛病。"
    ),

    Exercise(
        id = "u128_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 台 老 空调 最近 出了 点 小 毛病 需要 检修",
        targetPinyin = "Zhè tái lǎo kōngtiáo zuìjìn chūle diǎn xiǎo máobìng xūyào jiǎnxiū",
        targetTranslation = "Pendingin udara lama ini belakangan mengalami sedikit gangguan sehingga perlu diperiksa.",
        sentenceWithBlank = "Pendingin udara lama ini belakangan mengalami sedikit ________ sehingga perlu diperiksa.",
        options = listOf("gangguan", "kolektif", "nyala api", "reaksi"),
        correctAnswer = "gangguan",
        audioToSpeak = "这台老空调最近出了点小毛病需要检修。"
    ),

    Exercise(
        id = "u128_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemenangan pertandingan ini adalah hasil kerja keras kolektif seluruh tim.",
        targetHanzi = "荣誉 属于 我们 整个 集体",
        targetPinyin = "Róngyù shǔyú wǒmen zhěnggè jítǐ",
        wordChips = listOf("荣誉:Róngyù", "属于:shǔyú", "我们:wǒmen", "整个:zhěnggè", "集体:jítǐ"),
        correctAnswer = "荣誉,属于,我们,整个,集体",
        illustrationRes = 0,
        audioToSpeak = "荣誉属于我们整个集体。"
    ),

    Exercise(
        id = "u128_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan meremehkan gangguan kecil pada kesehatan, segera periksakan ke dokter.",
        targetHanzi = "身体 有 小 毛病 也 要 重视",
        targetPinyin = "Shēntǐ yǒu xiǎo máobìng yě yào zhòngshì",
        wordChips = listOf("身体:Shēntǐ", "有:yǒu", "小:xiǎo", "毛病:máobìng", "也:yě", "要:yào", "重视:zhòngshì"),
        correctAnswer = "身体,有,小,毛病,也,要,重视",
        audioToSpeak = "身体有小毛病也要重视。"
    )
)

val bab128Stage4Part2Exercises = listOf(
    Exercise(
        id = "u128_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "燃烧",
        targetPinyin = "ránshāo",
        targetTranslation = "terbakar / membakar",
        correctAnswer = "terbakar / membakar",
        audioToSpeak = "燃烧",
        pictureOptions = listOf(
            PictureOption("u128_s4_p2_q1_o_1", "terbakar / membakar", "", R.drawable.art_weather_hot, true),
            PictureOption("u128_s4_p2_q1_o_2", "cuaca dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u128_s4_p2_q1_o_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u128_s4_p2_q1_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u128_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弱",
        targetPinyin = "ruò",
        targetTranslation = "lemah",
        correctAnswer = "lemah",
        audioToSpeak = "弱",
        pictureOptions = listOf(
            PictureOption("u128_s4_p2_q2_o_1", "lemah", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u128_s4_p2_q2_o_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u128_s4_p2_q2_o_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u128_s4_p2_q2_o_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u128_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s4_p2_q3_1", "燃烧", "ránshāo", "terbakar / membakar"),
            MatchPairItem("u128_s4_p2_q3_2", "弱", "ruò", "lemah"),
            MatchPairItem("u128_s4_p2_q3_3", "热量", "rèliàng", "kalori / panas"),
            MatchPairItem("u128_s4_p2_q3_4", "体质", "tǐzhì", "daya tahan tubuh")
        )
    ),

    Exercise(
        id = "u128_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbakar / membakar",
        sentenceWithBlank = "燃烧 (________)",
        targetHanzi = "燃烧",
        targetPinyin = "ránshāo",
        correctAnswer = "ranshao",
        keyboardKeys = listOf("r", "a", "n", "s", "h", "o", "e", "i", "u", "b", "d", "g"),
        audioToSpeak = "燃烧"
    ),

    Exercise(
        id = "u128_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lemah",
        sentenceWithBlank = "弱 (________)",
        targetHanzi = "弱",
        targetPinyin = "ruò",
        correctAnswer = "ruo",
        keyboardKeys = listOf("r", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "弱"
    ),

    Exercise(
        id = "u128_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 有氧 运动 可以 帮助 身体 高效 燃烧 多余 脂肪",
        targetPinyin = "Jiānchí yǒuyǎng yùndòng kěyǐ bāngzhù shēntǐ gāoxiào ránshāo duōyú zhīfáng",
        targetTranslation = "Tekun berolahraga aerobik membantu tubuh membakar lemak berlebih secara efektif.",
        options = listOf(
            "Tekun berolahraga aerobik membantu tubuh membakar lemak berlebih secara efektif.",
            "Rajin minum teh hijau hangat membantu tubuh merasa segar di sore hari.",
            "Membaca buku sastra setiap malam membantu memperluas perbendaharaan kata.",
            "Menata meja belajar sebelum tidur membantu memulai pagi dengan lebih fokus."
        ),
        correctAnswer = "Tekun berolahraga aerobik membantu tubuh membakar lemak berlebih secara efektif.",
        audioToSpeak = "坚持有氧运动可以帮助身体高效燃烧多余脂肪。"
    ),

    Exercise(
        id = "u128_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大病 初愈 后 身体 还 比较 弱 切忌 立刻 剧烈 运动",
        targetPinyin = "Dàbìng chūyù hòu shēntǐ hái bǐjiào ruò qièjì lìkè jùliè yùndòng",
        targetTranslation = "Setelah baru sembuh dari sakit berat tubuh masih agak lemah, hindari langsung olahraga berat.",
        options = listOf(
            "Setelah baru sembuh dari sakit berat tubuh masih agak lemah, hindari langsung olahraga berat.",
            "Setelah menempuh perjalanan panjang dengan kereta, istirahatlah sejenak di hotel.",
            "Setelah hujan lebat semalaman, jalanan menuju pegunungan menjadi cukup licin.",
            "Setelah selesai menyantap makan malam, mari kita berjalan santai di taman depan."
        ),
        correctAnswer = "Setelah baru sembuh dari sakit berat tubuh masih agak lemah, hindari langsung olahraga berat.",
        audioToSpeak = "大病初愈后身体还比较弱切忌立刻剧烈运动。"
    ),

    Exercise(
        id = "u128_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 从小 体质 偏 弱 后来 通过 游泳 变得 强壮 起来",
        targetPinyin = "Tā cóngxiǎo tǐzhì piān ruò hòulái tōngguò yóuyǒng biànde qiángzhuàng qǐlái",
        targetTranslation = "Sejak kecil daya tahan tubuhnya agak lemah, kemudian lewat berenang menjadi kuat.",
        sentenceWithBlank = "Sejak kecil daya tahan tubuhnya agak ________, kemudian lewat berenang menjadi kuat.",
        options = listOf("lemah", "hambar", "miring", "kolektif"),
        correctAnswer = "lemah",
        audioToSpeak = "他从小体质偏弱后来通过游泳变得强壮起来。"
    ),

    Exercise(
        id = "u128_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Api unggun di perkemahan menyala hangat menerangi malam yang dingin.",
        targetHanzi = "营地 的 篝火 正 熊熊 燃烧",
        targetPinyin = "Yíngdì de gōuhuǒ zhèng xióngxióng ránshāo",
        wordChips = listOf("营地:Yíngdì", "的:de", "篝火:gōuhuǒ", "正:zhèng", "熊熊:xióngxióng", "燃烧:ránshāo"),
        correctAnswer = "营地,的,篝火,正,熊熊,燃烧",
        illustrationRes = 0,
        audioToSpeak = "营地的篝火正熊熊燃烧。"
    ),

    Exercise(
        id = "u128_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berjalan cepat tiga puluh menit dapat membakar banyak kalori.",
        targetHanzi = "快走 半 小时 能 燃烧 热量",
        targetPinyin = "Kuàizǒu bàn xiǎoshí néng ránshāo rèliàng",
        wordChips = listOf("快走:Kuàizǒu", "半:bàn", "小时:xiǎoshí", "能:néng", "燃烧:ránshāo", "热量:rèliàng"),
        correctAnswer = "快走,半,小时,能,燃烧,热量",
        audioToSpeak = "快走半小时能燃烧热量。"
    )
)
