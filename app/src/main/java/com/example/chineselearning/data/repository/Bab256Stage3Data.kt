package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 256 - Stage 3: Bimbingan, Diskusi Ilmiah & Maestro
 * Kosakata: 辅导 (fǔdǎo), 研讨 (yántǎo), 大师 (dàshī)
 */

val bab256Stage3Part1Exercises = listOf(
    Exercise(
        id = "u256_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "晚上爸爸经常耐心地辅导弟弟做作业",
        targetPinyin = "Wǎnshang bàba jīngcháng nàixīnde fǔdǎo dìdi zuò zuòyè",
        targetTranslation = "Malam hari Ayah sering sabar membimbing adik mengerjakan PR.",
        dialogueSpeakerText = "下周学校举办一场教育创新研讨会",
        dialogueSpeakerPinyin = "Xiàzhōu xuéxiào jǔbàn yìchǎng jiàoyù chuàngxīn yántǎohuì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("弟弟:dìdi", "做:zuò", "经常:jīngcháng", "辅导:fǔdǎo", "爸爸:bàba", "晚上:Wǎnshang", "作业:zuòyè", "耐心地:nàixīnde"),
        correctAnswer = "晚上,爸爸,经常,耐心地,辅导,弟弟,做,作业",
        audioToSpeak = "晚上爸爸经常耐心地辅导弟弟做作业。"
    ),
    Exercise(
        id = "u256_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下周学校举办一场教育创新研讨会",
        targetPinyin = "Xiàzhōu xuéxiào jǔbàn yìchǎng jiàoyù chuàngxīn yántǎohuì",
        targetTranslation = "Minggu depan sekolah mengadakan seminar inovasi pendidikan.",
        dialogueSpeakerText = "晚上爸爸经常耐心地辅导弟弟做作业",
        dialogueSpeakerPinyin = "Wǎnshang bàba jīngcháng nàixīnde fǔdǎo dìdi zuò zuòyè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("学校:xuéxiào", "教育:jiàoyù", "研讨会:yántǎohuì", "一场:yìchǎng", "下周:Xiàzhōu", "创新:chuàngxīn", "举办:jǔbàn"),
        correctAnswer = "下周,学校,举办,一场,教育,创新,研讨会",
        audioToSpeak = "下周学校举办一场教育创新研讨会。"
    ),
    Exercise(
        id = "u256_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "晚上爸爸经常耐心地辅导弟弟做作业",
        targetPinyin = "Wǎnshang bàba jīngcháng nàixīnde fǔdǎo dìdi zuò zuòyè",
        targetTranslation = "Malam hari Ayah sering sabar membimbing adik mengerjakan PR.",
        sentenceWithBlank = "____ 爸爸 经常 耐心地 辅导 弟弟 做 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("晚上:Wǎnshang", "作业:zuòyè", "弟弟:dìdi", "做:zuò"),
        correctAnswer = "晚上,作业",
        audioToSpeak = "晚上爸爸经常耐心地辅导弟弟做作业。"
    ),
    Exercise(
        id = "u256_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下周学校举办一场教育创新研讨会",
        targetPinyin = "Xiàzhōu xuéxiào jǔbàn yìchǎng jiàoyù chuàngxīn yántǎohuì",
        targetTranslation = "Minggu depan sekolah mengadakan seminar inovasi pendidikan.",
        sentenceWithBlank = "____ 学校 举办 一场 教育 创新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下周:Xiàzhōu", "研讨会:yántǎohuì", "学校:xuéxiào", "教育:jiàoyù"),
        correctAnswer = "下周,研讨会",
        audioToSpeak = "下周学校举办一场教育创新研讨会。"
    ),
    Exercise(
        id = "u256_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辅导",
        targetPinyin = "fǔdǎo",
        targetTranslation = "membimbing / les",
        correctAnswer = "membimbing / les",
        audioToSpeak = "辅导",
        pictureOptions = listOf(
            PictureOption("u256_s3_p1_p1_1", "membimbing / les", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s3_p1_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u256_s3_p1_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u256_s3_p1_p1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u256_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研讨",
        targetPinyin = "yántǎo",
        targetTranslation = "berdiskusi ilmiah / seminar",
        correctAnswer = "berdiskusi ilmiah / seminar",
        audioToSpeak = "研讨",
        pictureOptions = listOf(
            PictureOption("u256_s3_p1_p2_1", "berdiskusi ilmiah / seminar", "", R.drawable.art_social_discussion, true),
            PictureOption("u256_s3_p1_p2_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u256_s3_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u256_s3_p1_p2_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u256_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s3_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u256_s3_p1_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u256_s3_p1_q3_pc1_opt2", "gelar akademik", "", R.drawable.art_edu_school, true),
            PictureOption("u256_s3_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u256_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s3_p1_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u256_s3_p1_q3_pc2_opt2", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s3_p1_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u256_s3_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u256_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s3_p1_q3_1", "辅导", "fǔdǎo", "membimbing / les"),
            MatchPairItem("u256_s3_p1_q3_2", "研讨", "yántǎo", "berdiskusi ilmiah / seminar"),
            MatchPairItem("u256_s3_p1_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s3_p1_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membimbing / les",
        sentenceWithBlank = "辅导 (________)",
        targetHanzi = "辅导",
        targetPinyin = "fǔdǎo",
        correctAnswer = "fudao",
        keyboardKeys = listOf("f", "u", "d", "a", "o", "e", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "辅导"
    ),
    Exercise(
        id = "u256_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdiskusi ilmiah / seminar",
        sentenceWithBlank = "研讨 (________)",
        targetHanzi = "研讨",
        targetPinyin = "yántǎo",
        correctAnswer = "yantao",
        keyboardKeys = listOf("y", "a", "n", "t", "o", "e", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "研讨"
    ),
    Exercise(
        id = "u256_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 爸爸 经常 耐心地 辅导 弟弟 做 作业",
        targetPinyin = "Wǎnshang bàba jīngcháng nàixīnde fǔdǎo dìdi zuò zuòyè",
        targetTranslation = "Malam hari Ayah sering sabar membimbing adik mengerjakan PR.",
        options = listOf(
            "Malam hari Ayah sering sabar membimbing adik mengerjakan PR.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam hari Ayah sering sabar membimbing adik mengerjakan PR.",
        audioToSpeak = "晚上爸爸经常耐心地辅导弟弟做作业。"
    ),
    Exercise(
        id = "u256_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下周 学校 举办 一场 教育 创新 研讨会",
        targetPinyin = "Xiàzhōu xuéxiào jǔbàn yìchǎng jiàoyù chuàngxīn yántǎohuì",
        targetTranslation = "Minggu depan sekolah mengadakan seminar inovasi pendidikan.",
        options = listOf(
            "Minggu depan sekolah mengadakan seminar inovasi pendidikan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minggu depan sekolah mengadakan seminar inovasi pendidikan.",
        audioToSpeak = "下周学校举办一场教育创新研讨会。"
    ),
    Exercise(
        id = "u256_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚上 爸爸 经常 耐心地 辅导 弟弟 做 作业",
        targetPinyin = "Wǎnshang bàba jīngcháng nàixīnde fǔdǎo dìdi zuò zuòyè",
        targetTranslation = "Malam hari Ayah sering sabar membimbing adik mengerjakan PR.",
        sentenceWithBlank = "Malam hari Ayah sering sabar ________ adik mengerjakan PR.",
        options = listOf("gelar akademik", "membimbing", "dosen pembimbing", "melanjutkan studi"),
        correctAnswer = "membimbing",
        audioToSpeak = "晚上爸爸经常耐心地辅导弟弟做作业。"
    ),
    Exercise(
        id = "u256_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam hari Ayah sering sabar membimbing adik mengerjakan PR.",
        targetHanzi = "晚上 爸爸 经常 耐心地 辅导 弟弟 做 作业",
        targetPinyin = "Wǎnshang bàba jīngcháng nàixīnde fǔdǎo dìdi zuò zuòyè",
        wordChips = listOf("弟弟:dìdi", "做:zuò", "经常:jīngcháng", "辅导:fǔdǎo", "爸爸:bàba", "晚上:Wǎnshang", "作业:zuòyè", "耐心地:nàixīnde"),
        correctAnswer = "晚上,爸爸,经常,耐心地,辅导,弟弟,做,作业",
        illustrationRes = 0,
        audioToSpeak = "晚上爸爸经常耐心地辅导弟弟做作业。"
    ),
    Exercise(
        id = "u256_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Minggu depan sekolah mengadakan seminar inovasi pendidikan.",
        targetHanzi = "下周 学校 举办 一场 教育 创新 研讨会",
        targetPinyin = "Xiàzhōu xuéxiào jǔbàn yìchǎng jiàoyù chuàngxīn yántǎohuì",
        wordChips = listOf("学校:xuéxiào", "教育:jiàoyù", "研讨会:yántǎohuì", "一场:yìchǎng", "下周:Xiàzhōu", "创新:chuàngxīn", "举办:jǔbàn"),
        correctAnswer = "下周,学校,举办,一场,教育,创新,研讨会",
        audioToSpeak = "下周学校举办一场教育创新研讨会。"
    )
)

val bab256Stage3Part2Exercises = listOf(
    Exercise(
        id = "u256_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研讨",
        targetPinyin = "yántǎo",
        targetTranslation = "berdiskusi ilmiah / seminar",
        correctAnswer = "berdiskusi ilmiah / seminar",
        audioToSpeak = "研讨",
        pictureOptions = listOf(
            PictureOption("u256_s3_p2_p1_1", "berdiskusi ilmiah / seminar", "", R.drawable.art_social_discussion, true),
            PictureOption("u256_s3_p2_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u256_s3_p2_p1_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u256_s3_p2_p1_2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u256_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大师",
        targetPinyin = "dàshī",
        targetTranslation = "maestro / pakar besar",
        correctAnswer = "maestro / pakar besar",
        audioToSpeak = "大师",
        pictureOptions = listOf(
            PictureOption("u256_s3_p2_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u256_s3_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u256_s3_p2_p2_1", "maestro / pakar besar", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s3_p2_p2_2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u256_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s3_p2_q3_pc1_opt1", "gelar akademik", "", R.drawable.art_edu_school, true),
            PictureOption("u256_s3_p2_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u256_s3_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u256_s3_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u256_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s3_p2_q3_pc2_opt2", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s3_p2_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u256_s3_p2_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u256_s3_p2_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u256_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s3_p2_q3_1", "研讨", "yántǎo", "berdiskusi ilmiah / seminar"),
            MatchPairItem("u256_s3_p2_q3_2", "大师", "dàshī", "maestro / pakar besar"),
            MatchPairItem("u256_s3_p2_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s3_p2_q3_4", "导师", "dǎoshī", "dosen pembimbing")
        )
    ),
    Exercise(
        id = "u256_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdiskusi ilmiah / seminar",
        sentenceWithBlank = "研讨 (________)",
        targetHanzi = "研讨",
        targetPinyin = "yántǎo",
        correctAnswer = "yantao",
        keyboardKeys = listOf("y", "a", "n", "t", "o", "e", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "研讨"
    ),
    Exercise(
        id = "u256_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maestro / pakar besar",
        sentenceWithBlank = "大师 (________)",
        targetHanzi = "大师",
        targetPinyin = "dàshī",
        correctAnswer = "dashi",
        keyboardKeys = listOf("d", "a", "s", "h", "i", "e", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "大师"
    ),
    Exercise(
        id = "u256_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "美术馆 正在 展出 国画 大师 的 经典 作品",
        targetPinyin = "Měishùguǎn zhèngzài zhǎnchū guóhuà dàshī de jīngdiǎn zuòpǐn",
        targetTranslation = "Galeri seni sedang memamerkan karya klasik maestro lukisan Tiongkok.",
        options = listOf(
            "Galeri seni sedang memamerkan karya klasik maestro lukisan Tiongkok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Galeri seni sedang memamerkan karya klasik maestro lukisan Tiongkok.",
        audioToSpeak = "美术馆正在展出国画大师的经典作品。"
    ),
    Exercise(
        id = "u256_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 课后 留下 专门 给 同学 辅导 语法",
        targetPinyin = "Lǎoshī kèhòu liúxià zhuānmén gěi tóngxué fǔdǎo yǔfǎ",
        targetTranslation = "Guru tinggal seusai kelas khusus membimbing tata bahasa siswa.",
        options = listOf(
            "Guru tinggal seusai kelas khusus membimbing tata bahasa siswa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru tinggal seusai kelas khusus membimbing tata bahasa siswa.",
        audioToSpeak = "老师课后留下专门给同学辅导语法。"
    ),
    Exercise(
        id = "u256_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "美术馆 正在 展出 国画 大师 的 经典 作品",
        targetPinyin = "Měishùguǎn zhèngzài zhǎnchū guóhuà dàshī de jīngdiǎn zuòpǐn",
        targetTranslation = "Galeri seni sedang memamerkan karya klasik maestro lukisan Tiongkok.",
        sentenceWithBlank = "Arti dari 「研讨」 adalah ________.",
        options = listOf("melanjutkan studi", "berdiskusi ilmiah", "dosen pembimbing", "gelar akademik"),
        correctAnswer = "berdiskusi ilmiah",
        audioToSpeak = "美术馆正在展出国画大师的经典作品。"
    ),
    Exercise(
        id = "u256_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Galeri seni sedang memamerkan karya klasik maestro lukisan Tiongkok.",
        targetHanzi = "美术馆 正在 展出 国画 大师 的 经典 作品",
        targetPinyin = "Měishùguǎn zhèngzài zhǎnchū guóhuà dàshī de jīngdiǎn zuòpǐn",
        wordChips = listOf("的:de", "美术馆:Měishùguǎn", "正在:zhèngzài", "经典:jīngdiǎn", "国画:guóhuà", "大师:dàshī", "作品:zuòpǐn", "展出:zhǎnchū"),
        correctAnswer = "美术馆,正在,展出,国画,大师,的,经典,作品",
        illustrationRes = 0,
        audioToSpeak = "美术馆正在展出国画大师的经典作品。"
    ),
    Exercise(
        id = "u256_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru tinggal seusai kelas khusus membimbing tata bahasa siswa.",
        targetHanzi = "老师 课后 留下 专门 给 同学 辅导 语法",
        targetPinyin = "Lǎoshī kèhòu liúxià zhuānmén gěi tóngxué fǔdǎo yǔfǎ",
        wordChips = listOf("语法:yǔfǎ", "课后:kèhòu", "老师:Lǎoshī", "专门:zhuānmén", "给:gěi", "同学:tóngxué", "留下:liúxià", "辅导:fǔdǎo"),
        correctAnswer = "老师,课后,留下,专门,给,同学,辅导,语法",
        audioToSpeak = "老师课后留下专门给同学辅导语法。"
    )
)
