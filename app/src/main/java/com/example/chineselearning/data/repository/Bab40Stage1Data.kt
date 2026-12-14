package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab40Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (班级 -> kelas)
    Exercise(
        id = "u40_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        targetTranslation = "kelas",
        correctAnswer = "kelas",
        audioToSpeak = "班级",
        pictureOptions = listOf(
            PictureOption("u40_s1_p1_opt1", "kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s1_p1_opt2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u40_s1_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Rombel kelas kami memiliki empat puluh murid.)
    Exercise(
        id = "u40_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kelas kami memiliki empat puluh orang murid.",
        targetHanzi = "我们 班级 共有 四十 名 学生 。",
        targetPinyin = "Wǒmen bānjí gòngyǒu sìshí míng xuésheng .",
        wordChips = listOf("我们:wǒmen", "班级:bānjí", "共有:gòngyǒu", "四十:sìshí", "名:míng", "学生:xuésheng", "。:."),
        correctAnswer = "我们,班级,共有,四十,名,学生,。",
        audioToSpeak = "我们班级一共有四十名积极向上的学生。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kelas & Tingkat)
    Exercise(
        id = "u40_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s1_p1_m1", "班级", "bānjí", "kelas / rombel"),
            MatchPairItem("u40_s1_p1_m2", "年级", "niánjí", "tingkat kelas"),
            MatchPairItem("u40_s1_p1_m3", "初中", "chūzhōng", "SMP"),
            MatchPairItem("u40_s1_p1_m4", "学生", "xuésheng", "murid / siswa")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kelas -> bānjí)
    Exercise(
        id = "u40_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelas",
        sentenceWithBlank = "班级 (________)",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        correctAnswer = "banji",
        keyboardKeys = listOf("b", "a", "n", "j", "i", "e", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "班级"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sekarang sedang bersekolah di kelas dua SMP.",
        targetHanzi = "他 现在 读 初中 二 年级 。",
        targetPinyin = "Tā xiànzài dú chūzhōng èr niánjí .",
        wordChips = listOf("他:tā", "现在:xiànzài", "读:dú", "初中:chūzhōng", "二:èr", "年级:niánjí", "。:."),
        correctAnswer = "他,现在,读,初中,二,年级,。",
        illustrationRes = 0,
        audioToSpeak = "他现在正在读初中二年级。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 班级 的 同学 非常 团结 。",
        targetPinyin = "Zhège bānjí de tóngxué fēicháng tuánjié .",
        targetTranslation = "Teman-teman di kelas ini sangat kompak.",
        correctAnswer = "Zhège bānjí de tóngxué fēicháng tuánjié .\n这个 班级 的 同学 非常 团结 。",
        options = listOf(
            "Zhège bānjí de tóngxué fēicháng tuánjié .\n这个 班级 的 同学 非常 团结 。",
            "Nàge niánjí de kèchéng xiāngdāng jǐnzhāng .\n那个 年级 的 课程 相当 紧张 。",
            "Zhège bānjí de jìlǜ fēicháng yōuliáng .\n这个 班级 的 纪律 非常 优良 。"
        ),
        audioToSpeak = "这个班级的同学非常团结。"
    ),

    // 7. Soal 7: Pilihan Gambar (年级 -> tingkat kelas)
    Exercise(
        id = "u40_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        targetTranslation = "tingkat kelas",
        correctAnswer = "tingkat kelas",
        audioToSpeak = "年级",
        pictureOptions = listOf(
            PictureOption("u40_s1_p1_opt7_1", "tingkat kelas", "", R.drawable.art_edu_school, true),
            PictureOption("u40_s1_p1_opt7_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u40_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u40_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (tingkat kelas -> niánjí)
    Exercise(
        id = "u40_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat kelas",
        sentenceWithBlank = "年级 (________)",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        correctAnswer = "nianji",
        keyboardKeys = listOf("n", "i", "a", "j", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "年级"
    ),

    // 9. Soal 9: Susun Kalimat (Adik baru saja naik ke kelas satu.)
    Exercise(
        id = "u40_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan tahun ini baru masuk ke kelas satu.",
        targetHanzi = "妹妹 今年 刚 升入 一 年级 。",
        targetPinyin = "Mèimei jīnnián gāng shēngrù yī niánjí .",
        wordChips = listOf("妹妹:mèimei", "今年:jīnnián", "刚:gāng", "升入:shēngrù", "一:yī", "年级:niánjí", "。:."),
        correctAnswer = "妹妹,今年,刚,升入,一,年级,。",
        audioToSpeak = "妹妹今年刚升入一年级。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kelas & Tingkat)
    Exercise(
        id = "u40_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s1_p1_m10_1", "班级", "bānjí", "kelas"),
            MatchPairItem("u40_s1_p1_m10_2", "年级", "niánjí", "tingkat kelas"),
            MatchPairItem("u40_s1_p1_m3", "团结", "tuánjié", "kompak bersatu"),
            MatchPairItem("u40_s1_p1_m4", "妹妹", "mèimei", "adik perempuan")
        )
    )
)

val bab40Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (初中 -> SMP)
    Exercise(
        id = "u40_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初中",
        targetPinyin = "chūzhōng",
        targetTranslation = "SMP",
        correctAnswer = "SMP",
        audioToSpeak = "初中",
        pictureOptions = listOf(
            PictureOption("u40_s1_p2_opt1", "SMP", "", R.drawable.ic_edu_high_school, true),
            PictureOption("u40_s1_p2_opt2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u40_s1_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s1_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sejak SMP mata pelajaran bertambah banyak.)
    Exercise(
        id = "u40_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mulai dari SMP, mata pelajaran yang dipelajari bertambah.",
        targetHanzi = "从 初中 起 学习 科目 增多 了 。",
        targetPinyin = "Cóng chūzhōng qǐ xuéxí kēmù zēngduō le .",
        wordChips = listOf("从:cóng", "初中:chūzhōng", "起:qǐ", "学习:xuéxí", "科目:kēmù", "增多:zēngduō", "了:le", "。:."),
        correctAnswer = "从,初中,起,学习,科目,增多,了,。",
        audioToSpeak = "从初中开始，学习的科目比小学增多了不少。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (SMP & Kampus)
    Exercise(
        id = "u40_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s1_p2_m1", "初中", "chūzhōng", "SMP"),
            MatchPairItem("u40_s1_p2_m2", "校园", "xiàoyuán", "kampus / sekolah"),
            MatchPairItem("u40_s1_p2_m3", "树叶", "shùyè", "daun pohon"),
            MatchPairItem("u40_s1_p2_m4", "美丽", "měilì", "indah asri")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (SMP -> chūzhōng)
    Exercise(
        id = "u40_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "SMP",
        sentenceWithBlank = "初中 (________)",
        targetHanzi = "初中",
        targetPinyin = "chūzhōng",
        correctAnswer = "chuzhong",
        keyboardKeys = listOf("c", "h", "u", "z", "o", "n", "g", "a", "e", "i", "b", "d"),
        audioToSpeak = "初中"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim gugur di sekolah gugur dedaunan keemasan.",
        targetHanzi = "秋天 校园 飘落 着 金黄 树叶 。",
        targetPinyin = "Qiūtiān xiàoyuán piāoluò zhe jīnhuáng shùyè .",
        wordChips = listOf("秋天:qiūtiān", "校园:xiàoyuán", "飘落:piāoluò", "着:zhe", "金黄:jīnhuáng", "树叶:shùyè", "。:."),
        correctAnswer = "秋天,校园,飘落,着,金黄,树叶,。",
        illustrationRes = 0,
        audioToSpeak = "秋天的校园里到处都飘落着金黄色的银杏树叶。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 的 校园 又 美丽 又 整洁 。",
        targetPinyin = "Wǒmen de xiàoyuán yòu měilì yòu zhěngjié .",
        targetTranslation = "Sekolah kami sangat indah dan rapi.",
        correctAnswer = "Wǒmen de xiàoyuán yòu měilì yòu zhěngjié .\n我们 的 校园 又 美丽 又 整洁 。",
        options = listOf(
            "Wǒmen de xiàoyuán yòu měilì yòu zhěngjié .\n我们 的 校园 又 美丽 又 整洁 。",
            "Tāmen de xuéxiào yòu kuānchang yòu piàoliang .\n他们 的 学校 又 宽敞 又 漂亮 。",
            "Wǒmen de cāochǎng yòu kāikuò yòu píngtǎn .\n我们 的 操场 又 开阔 又 平坦 。"
        ),
        audioToSpeak = "我们的校园又美丽又整洁。"
    ),

    // 7. Soal 7: Pilihan Gambar (校园 -> lingkungan sekolah)
    Exercise(
        id = "u40_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "校园",
        targetPinyin = "xiàoyuán",
        targetTranslation = "lingkungan sekolah",
        correctAnswer = "lingkungan sekolah",
        audioToSpeak = "校园",
        pictureOptions = listOf(
            PictureOption("u40_s1_p2_opt7_1", "lingkungan sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u40_s1_p2_opt7_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u40_s1_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u40_s1_p2_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (sekolah -> xiàoyuán)
    Exercise(
        id = "u40_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kampus / lingkungan sekolah",
        sentenceWithBlank = "校园 (________)",
        targetHanzi = "校园",
        targetPinyin = "xiàoyuán",
        correctAnswer = "xiaoyuan",
        keyboardKeys = listOf("x", "i", "a", "o", "y", "u", "n", "e", "b", "d", "g", "h"),
        audioToSpeak = "校园"
    ),

    // 9. Soal 9: Susun Kalimat (Dia lulus dari SMP unggulan kota.)
    Exercise(
        id = "u40_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia lulus dari sebuah sekolah SMP unggulan kota.",
        targetHanzi = "他 毕业 于 市 重点 初中 。",
        targetPinyin = "Tā bìyè yú shì zhòngdiǎn chūzhōng .",
        wordChips = listOf("他:tā", "毕业:bìyè", "于:yú", "市:shì", "重点:zhòngdiǎn", "初中:chūzhōng", "。:."),
        correctAnswer = "他,毕业,于,市,重点,初中,。",
        audioToSpeak = "他毕业于市重点初中。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman SMP & Sekolah)
    Exercise(
        id = "u40_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s1_p2_m10_1", "初中", "chūzhōng", "SMP"),
            MatchPairItem("u40_s1_p2_m10_2", "校园", "xiàoyuán", "lingkungan sekolah"),
            MatchPairItem("u40_s1_p2_m3", "毕业", "bìyè", "lulus sekolah"),
            MatchPairItem("u40_s1_p2_m4", "科目", "kēmù", "mata pelajaran")
        )
    )
)
