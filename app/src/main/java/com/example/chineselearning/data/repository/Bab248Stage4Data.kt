package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 248 - Stage 4: Tanah Air, Lagu Kebangsaan & Negara Bagian
 * Kosakata: 祖国 (zǔguó), 国歌 (guógē), 州 (zhōu)
 */

val bab248Stage4Part1Exercises = listOf(
    Exercise(
        id = "u248_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "升旗仪式上大家齐声高唱国歌",
        targetPinyin = "Shēngqí yíshì shàng dàjiā qíshēng gāochàng guógē",
        targetTranslation = "Pada upacara bendera, semua orang serentak menyanyikan lagu kebangsaan.",
        dialogueSpeakerText = "无论走到哪里我们都热爱自己的祖国",
        dialogueSpeakerPinyin = "Wúlùn zǒudào nǎlǐ wǒmendōu rè'ài zìjǐ de zǔguó",
        dialogueBlankIsFirst = true,
        wordChips = listOf("升旗:Shēngqí", "国歌:guógē", "大家:dàjiā", "上:shàng", "仪式:yíshì", "齐声:qíshēng", "高唱:gāochàng"),
        correctAnswer = "升旗,仪式,上,大家,齐声,高唱,国歌",
        audioToSpeak = "升旗仪式上大家齐声高唱国歌。"
    ),
    Exercise(
        id = "u248_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "无论走到哪里我们都热爱自己的祖国",
        targetPinyin = "Wúlùn zǒudào nǎlǐ wǒmendōu rè'ài zìjǐ de zǔguó",
        targetTranslation = "Ke mana pun melangkah, kita selalu mencintai tanah air sendiri.",
        dialogueSpeakerText = "升旗仪式上大家齐声高唱国歌",
        dialogueSpeakerPinyin = "Shēngqí yíshì shàng dàjiā qíshēng gāochàng guógē",
        dialogueBlankIsFirst = false,
        wordChips = listOf("走到:zǒudào", "无论:Wúlùn", "自己:zìjǐ", "祖国:zǔguó", "我们都:wǒmendōu", "的:de", "哪里:nǎlǐ", "热爱:rè'ài"),
        correctAnswer = "无论,走到,哪里,我们都,热爱,自己,的,祖国",
        audioToSpeak = "无论走到哪里我们都热爱自己的祖国。"
    ),
    Exercise(
        id = "u248_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "升旗仪式上大家齐声高唱国歌",
        targetPinyin = "Shēngqí yíshì shàng dàjiā qíshēng gāochàng guógē",
        targetTranslation = "Pada upacara bendera, semua orang serentak menyanyikan lagu kebangsaan.",
        sentenceWithBlank = "____ 仪式 上 大家 齐声 高唱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("升旗:Shēngqí", "国歌:guógē", "大家:dàjiā", "上:shàng"),
        correctAnswer = "升旗,国歌",
        audioToSpeak = "升旗仪式上大家齐声高唱国歌。"
    ),
    Exercise(
        id = "u248_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "无论走到哪里我们都热爱自己的祖国",
        targetPinyin = "Wúlùn zǒudào nǎlǐ wǒmendōu rè'ài zìjǐ de zǔguó",
        targetTranslation = "Ke mana pun melangkah, kita selalu mencintai tanah air sendiri.",
        sentenceWithBlank = "____ 走到 哪里 我们都 热爱 自己 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("无论:Wúlùn", "祖国:zǔguó", "走到:zǒudào", "自己:zìjǐ"),
        correctAnswer = "无论,祖国",
        audioToSpeak = "无论走到哪里我们都热爱自己的祖国。"
    ),
    Exercise(
        id = "u248_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祖国",
        targetPinyin = "zǔguó",
        targetTranslation = "tanah air",
        correctAnswer = "tanah air",
        audioToSpeak = "祖国",
        pictureOptions = listOf(
            PictureOption("u248_s4_p1_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u248_s4_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u248_s4_p1_p1_1", "tanah air", "", R.drawable.art_food_water, true),
            PictureOption("u248_s4_p1_p1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u248_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国歌",
        targetPinyin = "guógē",
        targetTranslation = "lagu kebangsaan",
        correctAnswer = "lagu kebangsaan",
        audioToSpeak = "国歌",
        pictureOptions = listOf(
            PictureOption("u248_s4_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u248_s4_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u248_s4_p1_p2_1", "lagu kebangsaan", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u248_s4_p1_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u248_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s4_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u248_s4_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u248_s4_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u248_s4_p1_q3_pc1_opt4", "kebijakan", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u248_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s4_p1_q3_pc2_opt1", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true),
            PictureOption("u248_s4_p1_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u248_s4_p1_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u248_s4_p1_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u248_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s4_p1_q3_1", "祖国", "zǔguó", "tanah air"),
            MatchPairItem("u248_s4_p1_q3_2", "国歌", "guógē", "lagu kebangsaan"),
            MatchPairItem("u248_s4_p1_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s4_p1_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanah air",
        sentenceWithBlank = "祖国 (________)",
        targetHanzi = "祖国",
        targetPinyin = "zǔguó",
        correctAnswer = "zuguo",
        keyboardKeys = listOf("z", "u", "g", "o", "a", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "祖国"
    ),
    Exercise(
        id = "u248_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagu kebangsaan",
        sentenceWithBlank = "国歌 (________)",
        targetHanzi = "国歌",
        targetPinyin = "guógē",
        correctAnswer = "guoge",
        keyboardKeys = listOf("g", "u", "o", "e", "a", "i", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "国歌"
    ),
    Exercise(
        id = "u248_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "升旗 仪式 上 大家 齐声 高唱 国歌",
        targetPinyin = "Shēngqí yíshì shàng dàjiā qíshēng gāochàng guógē",
        targetTranslation = "Pada upacara bendera, semua orang serentak menyanyikan lagu kebangsaan.",
        options = listOf(
            "Pada upacara bendera, semua orang serentak menyanyikan lagu kebangsaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pada upacara bendera, semua orang serentak menyanyikan lagu kebangsaan.",
        audioToSpeak = "升旗仪式上大家齐声高唱国歌。"
    ),
    Exercise(
        id = "u248_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无论 走到 哪里 我们都 热爱 自己 的 祖国",
        targetPinyin = "Wúlùn zǒudào nǎlǐ wǒmendōu rè'ài zìjǐ de zǔguó",
        targetTranslation = "Ke mana pun melangkah, kita selalu mencintai tanah air sendiri.",
        options = listOf(
            "Ke mana pun melangkah, kita selalu mencintai tanah air sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ke mana pun melangkah, kita selalu mencintai tanah air sendiri.",
        audioToSpeak = "无论走到哪里我们都热爱自己的祖国。"
    ),
    Exercise(
        id = "u248_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "升旗 仪式 上 大家 齐声 高唱 国歌",
        targetPinyin = "Shēngqí yíshì shàng dàjiā qíshēng gāochàng guógē",
        targetTranslation = "Pada upacara bendera, semua orang serentak menyanyikan lagu kebangsaan.",
        sentenceWithBlank = "Arti dari 「祖国」 adalah ________.",
        options = listOf("mekanisme", "kebijakan", "resmi (pemerintah", "tanah air"),
        correctAnswer = "tanah air",
        audioToSpeak = "升旗仪式上大家齐声高唱国歌。"
    ),
    Exercise(
        id = "u248_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada upacara bendera, semua orang serentak menyanyikan lagu kebangsaan.",
        targetHanzi = "升旗 仪式 上 大家 齐声 高唱 国歌",
        targetPinyin = "Shēngqí yíshì shàng dàjiā qíshēng gāochàng guógē",
        wordChips = listOf("升旗:Shēngqí", "国歌:guógē", "大家:dàjiā", "上:shàng", "仪式:yíshì", "齐声:qíshēng", "高唱:gāochàng"),
        correctAnswer = "升旗,仪式,上,大家,齐声,高唱,国歌",
        illustrationRes = 0,
        audioToSpeak = "升旗仪式上大家齐声高唱国歌。"
    ),
    Exercise(
        id = "u248_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ke mana pun melangkah, kita selalu mencintai tanah air sendiri.",
        targetHanzi = "无论 走到 哪里 我们都 热爱 自己 的 祖国",
        targetPinyin = "Wúlùn zǒudào nǎlǐ wǒmendōu rè'ài zìjǐ de zǔguó",
        wordChips = listOf("走到:zǒudào", "无论:Wúlùn", "自己:zìjǐ", "祖国:zǔguó", "我们都:wǒmendōu", "的:de", "哪里:nǎlǐ", "热爱:rè'ài"),
        correctAnswer = "无论,走到,哪里,我们都,热爱,自己,的,祖国",
        audioToSpeak = "无论走到哪里我们都热爱自己的祖国。"
    )
)

val bab248Stage4Part2Exercises = listOf(
    Exercise(
        id = "u248_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国歌",
        targetPinyin = "guógē",
        targetTranslation = "lagu kebangsaan",
        correctAnswer = "lagu kebangsaan",
        audioToSpeak = "国歌",
        pictureOptions = listOf(
            PictureOption("u248_s4_p2_p1_1", "lagu kebangsaan", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u248_s4_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u248_s4_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u248_s4_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u248_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "州",
        targetPinyin = "zhōu",
        targetTranslation = "negara bagian / prefektur",
        correctAnswer = "negara bagian / prefektur",
        audioToSpeak = "州",
        pictureOptions = listOf(
            PictureOption("u248_s4_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u248_s4_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u248_s4_p2_p2_1", "negara bagian / prefektur", "", R.drawable.art_law_court, true),
            PictureOption("u248_s4_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u248_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s4_p2_q3_pc1_opt4", "kebijakan", "", R.drawable.art_law_court, true),
            PictureOption("u248_s4_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u248_s4_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u248_s4_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u248_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s4_p2_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u248_s4_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u248_s4_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u248_s4_p2_q3_pc2_opt3", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u248_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s4_p2_q3_1", "国歌", "guógē", "lagu kebangsaan"),
            MatchPairItem("u248_s4_p2_q3_2", "州", "zhōu", "negara bagian / prefektur"),
            MatchPairItem("u248_s4_p2_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s4_p2_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagu kebangsaan",
        sentenceWithBlank = "国歌 (________)",
        targetHanzi = "国歌",
        targetPinyin = "guógē",
        correctAnswer = "guoge",
        keyboardKeys = listOf("g", "u", "o", "e", "a", "i", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "国歌"
    ),
    Exercise(
        id = "u248_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "negara bagian / prefektur",
        sentenceWithBlank = "州 (________)",
        targetHanzi = "州",
        targetPinyin = "zhōu",
        correctAnswer = "zhou",
        keyboardKeys = listOf("z", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "州"
    ),
    Exercise(
        id = "u248_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "暑假 我们 自驾 游览 了 几个 美丽的 州",
        targetPinyin = "Shǔjià wǒmen zìjià yóulǎn le jǐgè měilìde zhōu",
        targetTranslation = "Liburan musim panas kami berwisata menyetir melewati beberapa negara bagian indah.",
        options = listOf(
            "Liburan musim panas kami berwisata menyetir melewati beberapa negara bagian indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Liburan musim panas kami berwisata menyetir melewati beberapa negara bagian indah.",
        audioToSpeak = "暑假我们自驾游览了几个美丽的州。"
    ),
    Exercise(
        id = "u248_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每次 听到 国歌 响起 心里 都 感到 自豪",
        targetPinyin = "Měicì tīngdào guógē xiǎngqǐ xīnlǐ dōu gǎndào zìháo",
        targetTranslation = "Setiap kali mendengar lagu kebangsaan berkumandang, hati terasa bangga.",
        options = listOf(
            "Setiap kali mendengar lagu kebangsaan berkumandang, hati terasa bangga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap kali mendengar lagu kebangsaan berkumandang, hati terasa bangga.",
        audioToSpeak = "每次听到国歌响起心里都感到自豪。"
    ),
    Exercise(
        id = "u248_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "暑假 我们 自驾 游览 了 几个 美丽的 州",
        targetPinyin = "Shǔjià wǒmen zìjià yóulǎn le jǐgè měilìde zhōu",
        targetTranslation = "Liburan musim panas kami berwisata menyetir melewati beberapa negara bagian indah.",
        sentenceWithBlank = "Arti dari 「国歌」 adalah ________.",
        options = listOf("resmi (pemerintah", "lagu kebangsaan", "mekanisme", "kebijakan"),
        correctAnswer = "lagu kebangsaan",
        audioToSpeak = "暑假我们自驾游览了几个美丽的州。"
    ),
    Exercise(
        id = "u248_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Liburan musim panas kami berwisata menyetir melewati beberapa negara bagian indah.",
        targetHanzi = "暑假 我们 自驾 游览 了 几个 美丽的 州",
        targetPinyin = "Shǔjià wǒmen zìjià yóulǎn le jǐgè měilìde zhōu",
        wordChips = listOf("州:zhōu", "自驾:zìjià", "几个:jǐgè", "美丽的:měilìde", "我们:wǒmen", "了:le", "暑假:Shǔjià", "游览:yóulǎn"),
        correctAnswer = "暑假,我们,自驾,游览,了,几个,美丽的,州",
        illustrationRes = 0,
        audioToSpeak = "暑假我们自驾游览了几个美丽的州。"
    ),
    Exercise(
        id = "u248_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap kali mendengar lagu kebangsaan berkumandang, hati terasa bangga.",
        targetHanzi = "每次 听到 国歌 响起 心里 都 感到 自豪",
        targetPinyin = "Měicì tīngdào guógē xiǎngqǐ xīnlǐ dōu gǎndào zìháo",
        wordChips = listOf("响起:xiǎngqǐ", "每次:Měicì", "心里:xīnlǐ", "听到:tīngdào", "国歌:guógē", "自豪:zìháo", "都:dōu", "感到:gǎndào"),
        correctAnswer = "每次,听到,国歌,响起,心里,都,感到,自豪",
        audioToSpeak = "每次听到国歌响起心里都感到自豪。"
    )
)
