package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 244 - Stage 7: Darah & Tangkai
 * Kosakata: 血液 (xuèyè), 枝 (zhī)
 */

val bab244Stage7Part1Exercises = listOf(
    Exercise(
        id = "u244_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坚持锻炼可以促进全身血液循环",
        targetPinyin = "Jiānchí duànliàn kěyǐ cùjìn quánshēn xuèyè xúnhuán",
        targetTranslation = "Rutin berolahraga dapat melancarkan peredaran darah seluruh tubuh.",
        dialogueSpeakerText = "花瓶里插着一枝新鲜的红玫瑰",
        dialogueSpeakerPinyin = "Huāpíng lǐ chāzhe yì zhī xīnxiānde hóngméiguī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("促进:cùjìn", "可以:kěyǐ", "坚持:Jiānchí", "锻炼:duànliàn", "循环:xúnhuán", "血液:xuèyè", "全身:quánshēn"),
        correctAnswer = "坚持,锻炼,可以,促进,全身,血液,循环",
        audioToSpeak = "坚持锻炼可以促进全身血液循环。"
    ),
    Exercise(
        id = "u244_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "花瓶里插着一枝新鲜的红玫瑰",
        targetPinyin = "Huāpíng lǐ chāzhe yì zhī xīnxiānde hóngméiguī",
        targetTranslation = "Di dalam vas bunga tertancap setangkai mawar merah segar.",
        dialogueSpeakerText = "坚持锻炼可以促进全身血液循环",
        dialogueSpeakerPinyin = "Jiānchí duànliàn kěyǐ cùjìn quánshēn xuèyè xúnhuán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一:yì", "花瓶:Huāpíng", "里:lǐ", "插着:chāzhe", "红玫瑰:hóngméiguī", "枝:zhī", "新鲜的:xīnxiānde"),
        correctAnswer = "花瓶,里,插着,一,枝,新鲜的,红玫瑰",
        audioToSpeak = "花瓶里插着一枝新鲜的红玫瑰。"
    ),
    Exercise(
        id = "u244_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坚持锻炼可以促进全身血液循环",
        targetPinyin = "Jiānchí duànliàn kěyǐ cùjìn quánshēn xuèyè xúnhuán",
        targetTranslation = "Rutin berolahraga dapat melancarkan peredaran darah seluruh tubuh.",
        sentenceWithBlank = "____ 锻炼 可以 促进 全身 血液 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坚持:Jiānchí", "循环:xúnhuán", "促进:cùjìn", "可以:kěyǐ"),
        correctAnswer = "坚持,循环",
        audioToSpeak = "坚持锻炼可以促进全身血液循环。"
    ),
    Exercise(
        id = "u244_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "花瓶里插着一枝新鲜的红玫瑰",
        targetPinyin = "Huāpíng lǐ chāzhe yì zhī xīnxiānde hóngméiguī",
        targetTranslation = "Di dalam vas bunga tertancap setangkai mawar merah segar.",
        sentenceWithBlank = "____ 里 插着 一 枝 新鲜的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("花瓶:Huāpíng", "红玫瑰:hóngméiguī", "一:yì", "里:lǐ"),
        correctAnswer = "花瓶,红玫瑰",
        audioToSpeak = "花瓶里插着一枝新鲜的红玫瑰。"
    ),
    Exercise(
        id = "u244_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "血液",
        targetPinyin = "xuèyè",
        targetTranslation = "darah",
        correctAnswer = "darah",
        audioToSpeak = "血液",
        pictureOptions = listOf(
            PictureOption("u244_s7_p1_p1_1", "darah", "", R.drawable.art_med_emergency, true),
            PictureOption("u244_s7_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u244_s7_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u244_s7_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u244_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "枝",
        targetPinyin = "zhī",
        targetTranslation = "tangkai / batang",
        correctAnswer = "tangkai / batang",
        audioToSpeak = "枝",
        pictureOptions = listOf(
            PictureOption("u244_s7_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u244_s7_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u244_s7_p1_p2_1", "tangkai / batang", "", R.drawable.art_edu_study, true),
            PictureOption("u244_s7_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u244_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s7_p1_q3_pc1_opt4", "pabrikan / produsen", "", R.drawable.art_city_construction, true),
            PictureOption("u244_s7_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u244_s7_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u244_s7_p1_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u244_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s7_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u244_s7_p1_q3_pc2_opt4", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s7_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u244_s7_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u244_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s7_p1_q3_1", "血液", "xuèyè", "darah"),
            MatchPairItem("u244_s7_p1_q3_2", "枝", "zhī", "tangkai / batang"),
            MatchPairItem("u244_s7_p1_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s7_p1_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "darah",
        sentenceWithBlank = "血液 (________)",
        targetHanzi = "血液",
        targetPinyin = "xuèyè",
        correctAnswer = "xueye",
        keyboardKeys = listOf("x", "u", "e", "y", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "血液"
    ),
    Exercise(
        id = "u244_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tangkai / batang",
        sentenceWithBlank = "枝 (________)",
        targetHanzi = "枝",
        targetPinyin = "zhī",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "枝"
    ),
    Exercise(
        id = "u244_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 锻炼 可以 促进 全身 血液 循环",
        targetPinyin = "Jiānchí duànliàn kěyǐ cùjìn quánshēn xuèyè xúnhuán",
        targetTranslation = "Rutin berolahraga dapat melancarkan peredaran darah seluruh tubuh.",
        options = listOf(
            "Rutin berolahraga dapat melancarkan peredaran darah seluruh tubuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rutin berolahraga dapat melancarkan peredaran darah seluruh tubuh.",
        audioToSpeak = "坚持锻炼可以促进全身血液循环。"
    ),
    Exercise(
        id = "u244_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "花瓶 里 插着 一 枝 新鲜的 红玫瑰",
        targetPinyin = "Huāpíng lǐ chāzhe yì zhī xīnxiānde hóngméiguī",
        targetTranslation = "Di dalam vas bunga tertancap setangkai mawar merah segar.",
        options = listOf(
            "Di dalam vas bunga tertancap setangkai mawar merah segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam vas bunga tertancap setangkai mawar merah segar.",
        audioToSpeak = "花瓶里插着一枝新鲜的红玫瑰。"
    ),
    Exercise(
        id = "u244_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坚持 锻炼 可以 促进 全身 血液 循环",
        targetPinyin = "Jiānchí duànliàn kěyǐ cùjìn quánshēn xuèyè xúnhuán",
        targetTranslation = "Rutin berolahraga dapat melancarkan peredaran darah seluruh tubuh.",
        sentenceWithBlank = "Rutin berolahraga dapat melancarkan peredaran ________ seluruh tubuh.",
        options = listOf("pabrikan", "darah", "mendirikan usaha", "memperluas"),
        correctAnswer = "darah",
        audioToSpeak = "坚持锻炼可以促进全身血液循环。"
    ),
    Exercise(
        id = "u244_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rutin berolahraga dapat melancarkan peredaran darah seluruh tubuh.",
        targetHanzi = "坚持 锻炼 可以 促进 全身 血液 循环",
        targetPinyin = "Jiānchí duànliàn kěyǐ cùjìn quánshēn xuèyè xúnhuán",
        wordChips = listOf("促进:cùjìn", "可以:kěyǐ", "坚持:Jiānchí", "锻炼:duànliàn", "循环:xúnhuán", "血液:xuèyè", "全身:quánshēn"),
        correctAnswer = "坚持,锻炼,可以,促进,全身,血液,循环",
        illustrationRes = 0,
        audioToSpeak = "坚持锻炼可以促进全身血液循环。"
    ),
    Exercise(
        id = "u244_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di dalam vas bunga tertancap setangkai mawar merah segar.",
        targetHanzi = "花瓶 里 插着 一 枝 新鲜的 红玫瑰",
        targetPinyin = "Huāpíng lǐ chāzhe yì zhī xīnxiānde hóngméiguī",
        wordChips = listOf("一:yì", "花瓶:Huāpíng", "里:lǐ", "插着:chāzhe", "红玫瑰:hóngméiguī", "枝:zhī", "新鲜的:xīnxiānde"),
        correctAnswer = "花瓶,里,插着,一,枝,新鲜的,红玫瑰",
        audioToSpeak = "花瓶里插着一枝新鲜的红玫瑰。"
    )
)

val bab244Stage7Part2Exercises = listOf(
    Exercise(
        id = "u244_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "血液",
        targetPinyin = "xuèyè",
        targetTranslation = "darah",
        correctAnswer = "darah",
        audioToSpeak = "血液",
        pictureOptions = listOf(
            PictureOption("u244_s7_p2_p1_1", "darah", "", R.drawable.art_med_emergency, true),
            PictureOption("u244_s7_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u244_s7_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u244_s7_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u244_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "枝",
        targetPinyin = "zhī",
        targetTranslation = "tangkai / batang",
        correctAnswer = "tangkai / batang",
        audioToSpeak = "枝",
        pictureOptions = listOf(
            PictureOption("u244_s7_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u244_s7_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u244_s7_p2_p2_1", "tangkai / batang", "", R.drawable.art_two_friends, true),
            PictureOption("u244_s7_p2_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u244_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s7_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u244_s7_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u244_s7_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u244_s7_p2_q3_pc1_opt1", "pabrikan / produsen", "", R.drawable.art_city_construction, true)
        )
    ),
    Exercise(
        id = "u244_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s7_p2_q3_pc2_opt1", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s7_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u244_s7_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u244_s7_p2_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u244_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s7_p2_q3_1", "血液", "xuèyè", "darah"),
            MatchPairItem("u244_s7_p2_q3_2", "枝", "zhī", "tangkai / batang"),
            MatchPairItem("u244_s7_p2_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s7_p2_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "darah",
        sentenceWithBlank = "血液 (________)",
        targetHanzi = "血液",
        targetPinyin = "xuèyè",
        correctAnswer = "xueye",
        keyboardKeys = listOf("x", "u", "e", "y", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "血液"
    ),
    Exercise(
        id = "u244_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tangkai / batang",
        sentenceWithBlank = "枝 (________)",
        targetHanzi = "枝",
        targetPinyin = "zhī",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "枝"
    ),
    Exercise(
        id = "u244_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "树 枝 上 停着 两只 唱歌 的 小鸟",
        targetPinyin = "Shù zhī shàng tíngzhe liǎngzhī chànggē de xiǎoniǎo",
        targetTranslation = "Di atas dahan pohon bertengger dua ekor burung kecil yang berkicau.",
        options = listOf(
            "Di atas dahan pohon bertengger dua ekor burung kecil yang berkicau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas dahan pohon bertengger dua ekor burung kecil yang berkicau.",
        audioToSpeak = "树枝上停着两只唱歌的小鸟。"
    ),
    Exercise(
        id = "u244_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无偿献血 能 为 急需 血液 的 病人 带来希望",
        targetPinyin = "Wúchángxiànxuè néng wèi jíxū xuèyè de bìngrén dàiláixīwàng",
        targetTranslation = "Donor darah sukarela memberi harapan bagi pasien yang membutuhkan darah.",
        options = listOf(
            "Donor darah sukarela memberi harapan bagi pasien yang membutuhkan darah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Donor darah sukarela memberi harapan bagi pasien yang membutuhkan darah.",
        audioToSpeak = "无偿献血能为急需血液的病人带来希望。"
    ),
    Exercise(
        id = "u244_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "树 枝 上 停着 两只 唱歌 的 小鸟",
        targetPinyin = "Shù zhī shàng tíngzhe liǎngzhī chànggē de xiǎoniǎo",
        targetTranslation = "Di atas dahan pohon bertengger dua ekor burung kecil yang berkicau.",
        sentenceWithBlank = "Arti dari 「血液」 adalah ________.",
        options = listOf("pabrikan", "memperluas", "darah", "mendirikan usaha"),
        correctAnswer = "darah",
        audioToSpeak = "树枝上停着两只唱歌的小鸟。"
    ),
    Exercise(
        id = "u244_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas dahan pohon bertengger dua ekor burung kecil yang berkicau.",
        targetHanzi = "树 枝 上 停着 两只 唱歌 的 小鸟",
        targetPinyin = "Shù zhī shàng tíngzhe liǎngzhī chànggē de xiǎoniǎo",
        wordChips = listOf("的:de", "唱歌:chànggē", "上:shàng", "树:Shù", "两只:liǎngzhī", "枝:zhī", "停着:tíngzhe", "小鸟:xiǎoniǎo"),
        correctAnswer = "树,枝,上,停着,两只,唱歌,的,小鸟",
        illustrationRes = 0,
        audioToSpeak = "树枝上停着两只唱歌的小鸟。"
    ),
    Exercise(
        id = "u244_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Donor darah sukarela memberi harapan bagi pasien yang membutuhkan darah.",
        targetHanzi = "无偿献血 能 为 急需 血液 的 病人 带来希望",
        targetPinyin = "Wúchángxiànxuè néng wèi jíxū xuèyè de bìngrén dàiláixīwàng",
        wordChips = listOf("病人:bìngrén", "能:néng", "血液:xuèyè", "急需:jíxū", "为:wèi", "无偿献血:Wúchángxiànxuè", "带来希望:dàiláixīwàng", "的:de"),
        correctAnswer = "无偿献血,能,为,急需,血液,的,病人,带来希望",
        audioToSpeak = "无偿献血能为急需血液的病人带来希望。"
    )
)
