package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 40 - Stage 6: Mengulang Pelajaran, Soal Sulit & Matematika
 * Kosakata: 复习 (fùxí), 难题 (nántí), 数学 (shùxué)
 */

val bab40Stage6Part1Exercises = listOf(
    Exercise(
        id = "u40_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "考前要认真复习",
        targetPinyin = "Kǎoqián yào rènzhēn fùxí",
        targetTranslation = "Sebelum ujian harus tekun mengulang pelajaran.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("考前:Kǎoqián", "复习:fùxí", "要:yào", "认真:rènzhēn"),
        correctAnswer = "考前,要,认真,复习",
        audioToSpeak = "考前要认真复习。"
    ),
    Exercise(
        id = "u40_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他特别擅长学数学",
        targetPinyin = "Tā tèbié shàncháng xué shùxué",
        targetTranslation = "Ia sangat mahir belajar matematika.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("擅长:shàncháng", "他:Tā", "数学:shùxué", "特别:tèbié", "学:xué"),
        correctAnswer = "他,特别,擅长,学,数学",
        audioToSpeak = "他特别擅长学数学。"
    ),
    Exercise(
        id = "u40_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "考前要认真复习",
        targetPinyin = "Kǎoqián yào rènzhēn fùxí",
        targetTranslation = "Sebelum ujian harus tekun mengulang pelajaran.",
        sentenceWithBlank = "____ 要 认真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("考前:Kǎoqián", "复习:fùxí", "要:yào", "认真:rènzhēn"),
        correctAnswer = "考前,复习",
        audioToSpeak = "考前要认真复习。"
    ),
    Exercise(
        id = "u40_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他特别擅长学数学",
        targetPinyin = "Tā tèbié shàncháng xué shùxué",
        targetTranslation = "Ia sangat mahir belajar matematika.",
        sentenceWithBlank = "____ 特别 擅长 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "数学:shùxué", "擅长:shàncháng", "特别:tèbié"),
        correctAnswer = "他,数学",
        audioToSpeak = "他特别擅长学数学。"
    ),
    Exercise(
        id = "u40_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复习",
        targetPinyin = "fùxí",
        targetTranslation = "mengulang pelajaran",
        correctAnswer = "mengulang pelajaran",
        audioToSpeak = "复习",
        pictureOptions = listOf(
            PictureOption("u40_s6_p1_p1_1", "mengulang pelajaran", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s6_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u40_s6_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u40_s6_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u40_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难题",
        targetPinyin = "nántí",
        targetTranslation = "soal sulit",
        correctAnswer = "soal sulit",
        audioToSpeak = "难题",
        pictureOptions = listOf(
            PictureOption("u40_s6_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u40_s6_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u40_s6_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u40_s6_p1_p2_1", "soal sulit", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u40_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s6_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s6_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u40_s6_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u40_s6_p1_q3_pc1_opt2", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u40_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s6_p1_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u40_s6_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s6_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u40_s6_p1_q3_pc2_opt1", "tingkat kelas", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u40_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s6_p1_q3_1", "复习", "fùxí", "mengulang pelajaran"),
            MatchPairItem("u40_s6_p1_q3_2", "难题", "nántí", "soal sulit"),
            MatchPairItem("u40_s6_p1_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s6_p1_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengulang pelajaran",
        sentenceWithBlank = "复习 (________)",
        targetHanzi = "复习",
        targetPinyin = "fùxí",
        correctAnswer = "fuxi",
        keyboardKeys = listOf("f", "u", "x", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "复习"
    ),
    Exercise(
        id = "u40_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "soal sulit",
        sentenceWithBlank = "难题 (________)",
        targetHanzi = "难题",
        targetPinyin = "nántí",
        correctAnswer = "nanti",
        keyboardKeys = listOf("n", "a", "t", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "难题"
    ),
    Exercise(
        id = "u40_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "考前 要 认真 复习",
        targetPinyin = "Kǎoqián yào rènzhēn fùxí",
        targetTranslation = "Sebelum ujian harus tekun mengulang pelajaran.",
        options = listOf(
            "Sebelum ujian harus tekun mengulang pelajaran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum ujian harus tekun mengulang pelajaran.",
        audioToSpeak = "考前要认真复习。"
    ),
    Exercise(
        id = "u40_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 特别 擅长 学 数学",
        targetPinyin = "Tā tèbié shàncháng xué shùxué",
        targetTranslation = "Ia sangat mahir belajar matematika.",
        options = listOf(
            "Ia sangat mahir belajar matematika.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia sangat mahir belajar matematika.",
        audioToSpeak = "他特别擅长学数学。"
    ),
    Exercise(
        id = "u40_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "考前 要 认真 复习",
        targetPinyin = "Kǎoqián yào rènzhēn fùxí",
        targetTranslation = "Sebelum ujian harus tekun mengulang pelajaran.",
        sentenceWithBlank = "Sebelum ujian harus tekun ________.",
        options = listOf("tingkat kelas", "rombongan belajar", "mengulang pelajaran", "SMP"),
        correctAnswer = "mengulang pelajaran",
        audioToSpeak = "考前要认真复习。"
    ),
    Exercise(
        id = "u40_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum ujian harus tekun mengulang pelajaran.",
        targetHanzi = "考前 要 认真 复习",
        targetPinyin = "Kǎoqián yào rènzhēn fùxí",
        wordChips = listOf("考前:Kǎoqián", "复习:fùxí", "要:yào", "认真:rènzhēn"),
        correctAnswer = "考前,要,认真,复习",
        illustrationRes = 0,
        audioToSpeak = "考前要认真复习。"
    ),
    Exercise(
        id = "u40_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ia sangat mahir belajar matematika.",
        targetHanzi = "他 特别 擅长 学 数学",
        targetPinyin = "Tā tèbié shàncháng xué shùxué",
        wordChips = listOf("擅长:shàncháng", "他:Tā", "数学:shùxué", "特别:tèbié", "学:xué"),
        correctAnswer = "他,特别,擅长,学,数学",
        audioToSpeak = "他特别擅长学数学。"
    )
)

val bab40Stage6Part2Exercises = listOf(
    Exercise(
        id = "u40_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难题",
        targetPinyin = "nántí",
        targetTranslation = "soal sulit",
        correctAnswer = "soal sulit",
        audioToSpeak = "难题",
        pictureOptions = listOf(
            PictureOption("u40_s6_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u40_s6_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u40_s6_p2_p1_1", "soal sulit", "", R.drawable.art_mod_wrong, true),
            PictureOption("u40_s6_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u40_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数学",
        targetPinyin = "shùxué",
        targetTranslation = "matematika",
        correctAnswer = "matematika",
        audioToSpeak = "数学",
        pictureOptions = listOf(
            PictureOption("u40_s6_p2_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u40_s6_p2_p2_1", "matematika", "", R.drawable.art_num_digits, true),
            PictureOption("u40_s6_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u40_s6_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u40_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "rombongan belajar / kelas",
        correctAnswer = "rombongan belajar / kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s6_p2_q3_pc1_opt4", "rombongan belajar / kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s6_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u40_s6_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s6_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u40_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s6_p2_q3_pc2_opt1", "tingkat kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s6_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u40_s6_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u40_s6_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u40_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s6_p2_q3_1", "难题", "nántí", "soal sulit"),
            MatchPairItem("u40_s6_p2_q3_2", "数学", "shùxué", "matematika"),
            MatchPairItem("u40_s6_p2_q3_3", "班级", "bānjí", "rombongan belajar / kelas"),
            MatchPairItem("u40_s6_p2_q3_4", "年级", "niánjí", "tingkat kelas")
        )
    ),
    Exercise(
        id = "u40_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "soal sulit",
        sentenceWithBlank = "难题 (________)",
        targetHanzi = "难题",
        targetPinyin = "nántí",
        correctAnswer = "nanti",
        keyboardKeys = listOf("n", "a", "t", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "难题"
    ),
    Exercise(
        id = "u40_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "matematika",
        sentenceWithBlank = "数学 (________)",
        targetHanzi = "数学",
        targetPinyin = "shùxué",
        correctAnswer = "shuxue",
        keyboardKeys = listOf("s", "h", "u", "x", "e", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "数学"
    ),
    Exercise(
        id = "u40_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到数学 难题别 急着放弃 多和同学 讨论 一下",
        targetPinyin = "Yùdàoshùxué nántíbié jízhefàngqì duōhétóngxué tǎolùn yíxià",
        targetTranslation = "Menemui soal matematika sulit jangan cepat menyerah, diskusikan dengan teman.",
        options = listOf(
            "Menemui soal matematika sulit jangan cepat menyerah, diskusikan dengan teman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menemui soal matematika sulit jangan cepat menyerah, diskusikan dengan teman.",
        audioToSpeak = "遇到数学难题别急着放弃多和同学讨论一下。"
    ),
    Exercise(
        id = "u40_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天睡前花 十分钟 复习当天 学过的 生词效果 很好",
        targetPinyin = "Měitiānshuìqiánhuā shífēnzhōng fùxídāngtiān xuéguòde shēngcíxiàoguǒ hěnhǎo",
        targetTranslation = "Setiap malam sebelum tidur luangkan sepuluh menit mengulang kosakata baru.",
        options = listOf(
            "Setiap malam sebelum tidur luangkan sepuluh menit mengulang kosakata baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap malam sebelum tidur luangkan sepuluh menit mengulang kosakata baru.",
        audioToSpeak = "每天睡前花十分钟复习当天学过的生词效果很好。"
    ),
    Exercise(
        id = "u40_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "遇到数学 难题别 急着放弃 多和同学 讨论 一下",
        targetPinyin = "Yùdàoshùxué nántíbié jízhefàngqì duōhétóngxué tǎolùn yíxià",
        targetTranslation = "Menemui soal matematika sulit jangan cepat menyerah, diskusikan dengan teman.",
        sentenceWithBlank = "Arti dari 「难题」 adalah ________.",
        options = listOf("SMP", "tingkat kelas", "soal sulit", "rombongan belajar"),
        correctAnswer = "soal sulit",
        audioToSpeak = "遇到数学难题别急着放弃多和同学讨论一下。"
    ),
    Exercise(
        id = "u40_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menemui soal matematika sulit jangan cepat menyerah, diskusikan dengan teman.",
        targetHanzi = "遇到数学 难题别 急着放弃 多和同学 讨论 一下",
        targetPinyin = "Yùdàoshùxué nántíbié jízhefàngqì duōhétóngxué tǎolùn yíxià",
        wordChips = listOf("讨论:tǎolùn", "难题别:nántíbié", "一下:yíxià", "急着放弃:jízhefàngqì", "遇到数学:Yùdàoshùxué", "多和同学:duōhétóngxué"),
        correctAnswer = "遇到数学,难题别,急着放弃,多和同学,讨论,一下",
        illustrationRes = 0,
        audioToSpeak = "遇到数学难题别急着放弃多和同学讨论一下。"
    ),
    Exercise(
        id = "u40_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap malam sebelum tidur luangkan sepuluh menit mengulang kosakata baru.",
        targetHanzi = "每天睡前花 十分钟 复习当天 学过的 生词效果 很好",
        targetPinyin = "Měitiānshuìqiánhuā shífēnzhōng fùxídāngtiān xuéguòde shēngcíxiàoguǒ hěnhǎo",
        wordChips = listOf("每天睡前花:Měitiānshuìqiánhuā", "十分钟:shífēnzhōng", "生词效果:shēngcíxiàoguǒ", "很好:hěnhǎo", "复习当天:fùxídāngtiān", "学过的:xuéguòde"),
        correctAnswer = "每天睡前花,十分钟,复习当天,学过的,生词效果,很好",
        audioToSpeak = "每天睡前花十分钟复习当天学过的生词效果很好。"
    )
)
