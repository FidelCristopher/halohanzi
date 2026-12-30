package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab223Stage5Part1Exercises = listOf(
    Exercise(
        id = "u223_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "多做思考题可以让脑子保持灵活",
        targetPinyin = "Duō zuò sīkǎotí kěyǐ ràng nǎozi bǎochí línghuó",
        targetTranslation = "Sering mengerjakan soal logika membuat otak tetap gesit.",
        dialogueSpeakerText = "爱护公共环境体现了市民的文明素质",
        dialogueSpeakerPinyin = "Àihù gōnggòng huánjìng tǐxiàn le shìmín de wénmíng sùzhì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("灵活:línghuó", "保持:bǎochí", "做:zuò", "思考题:sīkǎotí", "让:ràng", "多:Duō", "可以:kěyǐ", "脑子:nǎozi"),
        correctAnswer = "多,做,思考题,可以,让,脑子,保持,灵活",
        audioToSpeak = "多做思考题可以让脑子保持灵活"
    ),
    Exercise(
        id = "u223_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爱护公共环境体现了市民的文明素质",
        targetPinyin = "Àihù gōnggòng huánjìng tǐxiàn le shìmín de wénmíng sùzhì",
        targetTranslation = "Menjaga lingkungan umum mencerminkan kualitas budi warga.",
        dialogueSpeakerText = "多做思考题可以让脑子保持灵活",
        dialogueSpeakerPinyin = "Duō zuò sīkǎotí kěyǐ ràng nǎozi bǎochí línghuó",
        dialogueBlankIsFirst = false,
        wordChips = listOf("素质:sùzhì", "爱护:Àihù", "的:de", "公共:gōnggòng", "环境:huánjìng", "体现:tǐxiàn", "了:le", "市民:shìmín", "文明:wénmíng"),
        correctAnswer = "爱护,公共,环境,体现,了,市民,的,文明,素质",
        audioToSpeak = "爱护公共环境体现了市民的文明素质"
    ),
    Exercise(
        id = "u223_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "多做思考题可以让脑子保持灵活",
        targetPinyin = "Duō zuò sīkǎotí kěyǐ ràng nǎozi bǎochí línghuó",
        targetTranslation = "Sering mengerjakan soal logika membuat otak tetap gesit.",
        sentenceWithBlank = "____ 做 思考题 可以 让 脑子 保持 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("多:Duō", "灵活:línghuó", "保持:bǎochí", "做:zuò"),
        correctAnswer = "多,灵活",
        audioToSpeak = "多做思考题可以让脑子保持灵活"
    ),
    Exercise(
        id = "u223_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爱护公共环境体现了市民的文明素质",
        targetPinyin = "Àihù gōnggòng huánjìng tǐxiàn le shìmín de wénmíng sùzhì",
        targetTranslation = "Menjaga lingkungan umum mencerminkan kualitas budi warga.",
        sentenceWithBlank = "____ 公共 环境 体现 了 市民 的 文明 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爱护:Àihù", "素质:sùzhì", "的:de", "公共:gōnggòng"),
        correctAnswer = "爱护,素质",
        audioToSpeak = "爱护公共环境体现了市民的文明素质"
    ),
    Exercise(
        id = "u223_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脑子",
        targetPinyin = "nǎozi",
        targetTranslation = "otak / pikiran",
        correctAnswer = "otak / pikiran",
        audioToSpeak = "脑子",
        pictureOptions = listOf(
            PictureOption("u223_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u223_s5_p1_opt1_1", "otak / pikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u223_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u223_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u223_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "素质",
        targetPinyin = "sùzhì",
        targetTranslation = "kualitas diri / karakter",
        correctAnswer = "kualitas diri / karakter",
        audioToSpeak = "素质",
        pictureOptions = listOf(
            PictureOption("u223_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u223_s5_p1_opt2_1", "kualitas diri / karakter", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u223_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u223_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u223_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朴素",
        targetPinyin = "pǔsù",
        targetTranslation = "sederhana / bersahaja",
        correctAnswer = "sederhana / bersahaja",
        audioToSpeak = "朴素",
        pictureOptions = listOf(
            PictureOption("u223_s5_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u223_s5_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u223_s5_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u223_s5_p1_q3_pc1_opt1", "sederhana / bersahaja", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u223_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s5_p1_m3_1", "脑子", "nǎozi", "otak / pikiran"),
            MatchPairItem("u223_s5_p1_m3_2", "素质", "sùzhì", "kualitas diri / karakter"),
            MatchPairItem("u223_s5_p1_m3_3", "朴素", "pǔsù", "sederhana / bersahaja")
        )
    ),

    Exercise(
        id = "u223_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "otak / pikiran",
        sentenceWithBlank = "脑子 (________)",
        targetHanzi = "脑子",
        targetPinyin = "nǎozi",
        correctAnswer = "naozi",
        keyboardKeys = listOf("n", "a", "o", "z", "i", "e", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "脑子"
    ),

    Exercise(
        id = "u223_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kualitas diri / karakter",
        sentenceWithBlank = "素质 (________)",
        targetHanzi = "素质",
        targetPinyin = "sùzhì",
        correctAnswer = "suzhi",
        keyboardKeys = listOf("s", "u", "z", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "素质"
    ),

    Exercise(
        id = "u223_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 做 思考题 可以 让 脑子 保持 灵活",
        targetPinyin = "Duō zuò sīkǎotí kěyǐ ràng nǎozi bǎochí línghuó",
        targetTranslation = "Sering mengerjakan soal logika membuat otak tetap gesit.",
        correctAnswer = "Sering mengerjakan soal logika membuat otak tetap gesit.",
        audioToSpeak = "多做思考题可以让脑子保持灵活",
        options = listOf(
            "Sering mengerjakan soal logika membuat otak tetap gesit.",
            "Ganti sudut pandang dan ubah pola pikir, masalah jadi sederhana.",
            "Eksperimen seru membangkitkan kecintaan anak-anak pada sains.",
            "Ucapanmu barusan memberi saya inspirasi yang sangat besar."
        )
    ),

    Exercise(
        id = "u223_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爱护 公共 环境 体现 了 市民 的 文明 素质",
        targetPinyin = "Àihù gōnggòng huánjìng tǐxiàn le shìmín de wénmíng sùzhì",
        targetTranslation = "Menjaga lingkungan umum mencerminkan kualitas budi warga.",
        correctAnswer = "Menjaga lingkungan umum mencerminkan kualitas budi warga.",
        illustrationRes = 0,
        audioToSpeak = "爱护公共环境体现了市民的文明素质",
        options = listOf(
            "Menjaga lingkungan umum mencerminkan kualitas budi warga.",
            "Profesor senior itu hidup sangat sederhana tidak mengejar kemewahan.",
            "Otakmu berputar sangat cepat, secepat ini sudah ketemu caranya.",
            "Saat mengisi kontak darurat bisa tulis kerabat dekat."
        )
    ),

    Exercise(
        id = "u223_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sering mengerjakan soal logika membuat otak tetap gesit.",
        targetHanzi = "多 做 思考题 可以 让 脑子 保持 灵活",
        targetPinyin = "Duō zuò sīkǎotí kěyǐ ràng nǎozi bǎochí línghuó",
        wordChips = listOf("灵活:línghuó", "保持:bǎochí", "做:zuò", "思考题:sīkǎotí", "让:ràng", "多:Duō", "可以:kěyǐ", "脑子:nǎozi"),
        correctAnswer = "多,做,思考题,可以,让,脑子,保持,灵活",
        illustrationRes = 0,
        audioToSpeak = "多做思考题可以让脑子保持灵活"
    ),

    Exercise(
        id = "u223_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga lingkungan umum mencerminkan kualitas budi warga.",
        targetHanzi = "爱护 公共 环境 体现 了 市民 的 文明 素质",
        targetPinyin = "Àihù gōnggòng huánjìng tǐxiàn le shìmín de wénmíng sùzhì",
        wordChips = listOf("素质:sùzhì", "爱护:Àihù", "的:de", "公共:gōnggòng", "环境:huánjìng", "体现:tǐxiàn", "了:le", "市民:shìmín", "文明:wénmíng"),
        correctAnswer = "爱护,公共,环境,体现,了,市民,的,文明,素质",
        audioToSpeak = "爱护公共环境体现了市民的文明素质"
    )
)

val bab223Stage5Part2Exercises = listOf(
    Exercise(
        id = "u223_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "素质",
        targetPinyin = "sùzhì",
        targetTranslation = "kualitas diri / karakter",
        correctAnswer = "kualitas diri / karakter",
        audioToSpeak = "素质",
        pictureOptions = listOf(
            PictureOption("u223_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u223_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u223_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u223_s5_p2_opt1_1", "kualitas diri / karakter", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u223_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朴素",
        targetPinyin = "pǔsù",
        targetTranslation = "sederhana / bersahaja",
        correctAnswer = "sederhana / bersahaja",
        audioToSpeak = "朴素",
        pictureOptions = listOf(
            PictureOption("u223_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u223_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u223_s5_p2_opt2_1", "sederhana / bersahaja", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u223_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u223_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脑子",
        targetPinyin = "nǎozi",
        targetTranslation = "otak / pikiran",
        correctAnswer = "otak / pikiran",
        audioToSpeak = "脑子",
        pictureOptions = listOf(
            PictureOption("u223_s5_p2_q3_pc1_opt4", "otak / pikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u223_s5_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u223_s5_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u223_s5_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u223_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s5_p2_m3_1", "脑子", "nǎozi", "otak / pikiran"),
            MatchPairItem("u223_s5_p2_m3_2", "素质", "sùzhì", "kualitas diri / karakter"),
            MatchPairItem("u223_s5_p2_m3_3", "朴素", "pǔsù", "sederhana / bersahaja")
        )
    ),

    Exercise(
        id = "u223_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kualitas diri / karakter",
        sentenceWithBlank = "素质 (________)",
        targetHanzi = "素质",
        targetPinyin = "sùzhì",
        correctAnswer = "suzhi",
        keyboardKeys = listOf("s", "u", "z", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "素质"
    ),

    Exercise(
        id = "u223_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sederhana / bersahaja",
        sentenceWithBlank = "朴素 (________)",
        targetHanzi = "朴素",
        targetPinyin = "pǔsù",
        correctAnswer = "pusu",
        keyboardKeys = listOf("p", "u", "s", "a", "e", "i", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "朴素"
    ),

    Exercise(
        id = "u223_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老 教授 生活 非常 朴素 从 不 追求 奢华",
        targetPinyin = "Lǎo jiàoshòu shēnghuó fēicháng pǔsù cóng bù zhuīqiú shēhuá",
        targetTranslation = "Profesor senior itu hidup sangat sederhana tidak mengejar kemewahan.",
        correctAnswer = "Profesor senior itu hidup sangat sederhana tidak mengejar kemewahan.",
        audioToSpeak = "老教授生活非常朴素从不追求奢华",
        options = listOf(
            "Profesor senior itu hidup sangat sederhana tidak mengejar kemewahan.",
            "Eksperimen seru membangkitkan kecintaan anak-anak pada sains.",
            "Ucapanmu barusan memberi saya inspirasi yang sangat besar.",
            "Menghadapi promo diskon kita harus tetap berbelanja rasional."
        )
    ),

    Exercise(
        id = "u223_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 脑子 转 得 真 快 这么 快 就 想到 办法 了",
        targetPinyin = "Nǐ nǎozi zhuàn de zhēn kuài zhème kuài jiù xiǎngdào bànfǎ le",
        targetTranslation = "Otakmu berputar sangat cepat, secepat ini sudah ketemu caranya.",
        correctAnswer = "Otakmu berputar sangat cepat, secepat ini sudah ketemu caranya.",
        illustrationRes = 0,
        audioToSpeak = "你脑子转得真快这么快就想到办法了",
        options = listOf(
            "Otakmu berputar sangat cepat, secepat ini sudah ketemu caranya.",
            "Profesor senior itu hidup sangat sederhana tidak mengejar kemewahan.",
            "Saat mengisi kontak darurat bisa tulis kerabat dekat.",
            "Permisi shio kamu apa? Saya bershio naga."
        )
    ),

    Exercise(
        id = "u223_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Profesor senior itu hidup sangat sederhana tidak mengejar kemewahan.",
        targetHanzi = "老 教授 生活 非常 朴素 从 不 追求 奢华",
        targetPinyin = "Lǎo jiàoshòu shēnghuó fēicháng pǔsù cóng bù zhuīqiú shēhuá",
        wordChips = listOf("教授:jiàoshòu", "朴素:pǔsù", "追求:zhuīqiú", "奢华:shēhuá", "从:cóng", "生活:shēnghuó", "老:Lǎo", "不:bù", "非常:fēicháng"),
        correctAnswer = "老,教授,生活,非常,朴素,从,不,追求,奢华",
        illustrationRes = 0,
        audioToSpeak = "老教授生活非常朴素从不追求奢华"
    ),

    Exercise(
        id = "u223_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Otakmu berputar sangat cepat, secepat ini sudah ketemu caranya.",
        targetHanzi = "你 脑子 转 得 真 快 这么 快 就 想到 办法 了",
        targetPinyin = "Nǐ nǎozi zhuàn de zhēn kuài zhème kuài jiù xiǎngdào bànfǎ le",
        wordChips = listOf("了:le", "你:Nǐ", "就:jiù", "想到:xiǎngdào", "快:kuài", "真:zhēn", "快:kuài", "这么:zhème", "得:de", "转:zhuàn", "办法:bànfǎ", "脑子:nǎozi"),
        correctAnswer = "你,脑子,转,得,真,快,这么,快,就,想到,办法,了",
        audioToSpeak = "你脑子转得真快这么快就想到办法了"
    )
)
