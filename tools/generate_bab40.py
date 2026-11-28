#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 40 Kotlin Data Files (Stage 1 to Stage 5)
Follows docs/EXERCISE_CONTRACT.md strictly:
- Rule 10: Listening exercises must have illustrationRes = 0
- Rule 13: Zero emoji (""), zero generic placeholders
- Rule 14: Use 2D cartoon expressive illustrations (art_*) and semantic icons
- Exact 1-to-1 token symmetry between targetHanzi and targetPinyin
"""

import os

extra_distractors = ['a', 'e', 'i', 'o', 'u', 'b', 'd', 'g', 'h', 'j', 'l', 'm', 'n', 'q', 'r', 's', 't', 'w', 'x', 'y', 'z']

def make_keys(ans):
    ans_clean = ans.lower().strip()
    needed = [c for c in ans_clean if c.isalpha()]
    keys = list(dict.fromkeys(needed))
    for d in extra_distractors:
        if d not in keys:
            keys.append(d)
        if len(keys) >= 12:
            break
    return "listOf(" + ", ".join(f'"{k}"' for k in keys) + ")"

def check_tokens(h, p):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"

stages = {}

# =========================================================================
# STAGE 1: Jenjang Kelas, Institusi Sekolah & Kampus (班级, 年级, 初中, 校园)
# =========================================================================
k1_p1_q4 = make_keys("banji")
k1_p1_q8 = make_keys("nianji")
k1_p2_q4 = make_keys("chuzhong")
k1_p2_q8 = make_keys("xiaoyuan")

check_tokens("我们 班级 共有 四十 名 学生 。", "Wǒmen bānjí gòngyǒu sìshí míng xuésheng .")
check_tokens("他 现在 读 初中 二 年级 。", "Tā xiànzài dú chūzhōng èr niánjí .")
check_tokens("这个 班级 的 同学 非常 团结 。", "Zhège bānjí de tóngxué fēicháng tuánjié .")
check_tokens("那个 年级 的 课程 相当 紧张 。", "Nàge niánjí de kèchéng xiāngdāng jǐnzhāng .")
check_tokens("这个 班级 的 纪律 非常 优良 。", "Zhège bānjí de jìlǜ fēicháng yōuliáng .")
check_tokens("妹妹 今年 刚 升入 一 年级 。", "Mèimei jīnnián gāng shēngrù yī niánjí .")

check_tokens("从 初中 起 学习 科目 增多 了 。", "Cóng chūzhōng qǐ xuéxí kēmù zēngduō le .")
check_tokens("秋天 校园 飘落 着 金黄 树叶 。", "Qiūtiān xiàoyuán piāoluò zhe jīnhuáng shùyè .")
check_tokens("我们 的 校园 又 美丽 又 整洁 。", "Wǒmen de xiàoyuán yòu měilì yòu zhěngjié .")
check_tokens("他们 的 学校 又 宽敞 又 漂亮 。", "Tāmen de xuéxiào yòu kuānchang yòu piàoliang .")
check_tokens("我们 的 操场 又 开阔 又 平坦 。", "Wǒmen de cāochǎng yòu kāikuò yòu píngtǎn .")
check_tokens("他 毕业 于 市 重点 初中 。", "Tā bìyè yú shì zhòngdiǎn chūzhōng .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (班级 -> kelas)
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
            PictureOption("u40_s1_p1_opt1", "kelas", "", R.drawable.ic_edu_classroom, true),
            PictureOption("u40_s1_p1_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u40_s1_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Rombel kelas kami memiliki empat puluh murid.)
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
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kelas & Tingkat)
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
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kelas -> bānjí)
    Exercise(
        id = "u40_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelas",
        sentenceWithBlank = "班级 (________)",
        targetHanzi = "班级",
        targetPinyin = "bānjí",
        correctAnswer = "banji",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "班级"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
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
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 班级 的 同学 非常 团结 。",
        targetPinyin = "Zhège bānjí de tóngxué fēicháng tuánjié .",
        targetTranslation = "Teman-teman di kelas ini sangat kompak.",
        correctAnswer = "Zhège bānjí de tóngxué fēicháng tuánjié .\\n这个 班级 的 同学 非常 团结 。",
        options = listOf(
            "Zhège bānjí de tóngxué fēicháng tuánjié .\\n这个 班级 的 同学 非常 团结 。",
            "Nàge niánjí de kèchéng xiāngdāng jǐnzhāng .\\n那个 年级 的 课程 相当 紧张 。",
            "Zhège bānjí de jìlǜ fēicháng yōuliáng .\\n这个 班级 的 纪律 非常 优良 。"
        ),
        audioToSpeak = "这个班级的同学非常团结。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (年级 -> tingkat kelas)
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
            PictureOption("u40_s1_p1_opt7_1", "tingkat kelas", "", R.drawable.ic_edu_school, true),
            PictureOption("u40_s1_p1_opt7_2", "kelas", "", R.drawable.ic_edu_classroom, false),
            PictureOption("u40_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u40_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (tingkat kelas -> niánjí)
    Exercise(
        id = "u40_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat kelas",
        sentenceWithBlank = "年级 (________)",
        targetHanzi = "年级",
        targetPinyin = "niánjí",
        correctAnswer = "nianji",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "年级"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Adik baru saja naik ke kelas satu.)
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
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kelas & Tingkat)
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
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (初中 -> SMP)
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
            PictureOption("u40_s1_p2_opt2", "kelas", "", R.drawable.ic_edu_classroom, false),
            PictureOption("u40_s1_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s1_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sejak SMP mata pelajaran bertambah banyak.)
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
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (SMP & Kampus)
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
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (SMP -> chūzhōng)
    Exercise(
        id = "u40_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "SMP",
        sentenceWithBlank = "初中 (________)",
        targetHanzi = "初中",
        targetPinyin = "chūzhōng",
        correctAnswer = "chuzhong",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "初中"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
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
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 的 校园 又 美丽 又 整洁 。",
        targetPinyin = "Wǒmen de xiàoyuán yòu měilì yòu zhěngjié .",
        targetTranslation = "Sekolah kami sangat indah dan rapi.",
        correctAnswer = "Wǒmen de xiàoyuán yòu měilì yòu zhěngjié .\\n我们 的 校园 又 美丽 又 整洁 。",
        options = listOf(
            "Wǒmen de xiàoyuán yòu měilì yòu zhěngjié .\\n我们 的 校园 又 美丽 又 整洁 。",
            "Tāmen de xuéxiào yòu kuānchang yòu piàoliang .\\n他们 的 学校 又 宽敞 又 漂亮 。",
            "Wǒmen de cāochǎng yòu kāikuò yòu píngtǎn .\\n我们 的 操场 又 开阔 又 平坦 。"
        ),
        audioToSpeak = "我们的校园又美丽又整洁。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (校园 -> lingkungan sekolah)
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
            PictureOption("u40_s1_p2_opt7_1", "lingkungan sekolah", "", R.drawable.ic_edu_school, true),
            PictureOption("u40_s1_p2_opt7_2", "kelas", "", R.drawable.ic_edu_classroom, false),
            PictureOption("u40_s1_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u40_s1_p2_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (sekolah -> xiàoyuán)
    Exercise(
        id = "u40_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kampus / lingkungan sekolah",
        sentenceWithBlank = "校园 (________)",
        targetHanzi = "校园",
        targetPinyin = "xiàoyuán",
        correctAnswer = "xiaoyuan",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "校园"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia lulus dari SMP unggulan kota.)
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
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman SMP & Sekolah)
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
    )"""
    ]
}

# =========================================================================
# STAGE 2: Bahan Ajar & Periode Semester (校长, 课本, 课文, 学期)
# =========================================================================
k2_p1_q4 = make_keys("xiaozhang")
k2_p1_q8 = make_keys("keben")
k2_p2_q4 = make_keys("kewen")
k2_p2_q8 = make_keys("xueqi")

check_tokens("开学 典礼 上 校长 发表 讲话 。", "Kāixué diǎnlǐ shang xiàozhǎng fābiǎo jiǎnghuà .")
check_tokens("请 同学 们 打开 语文 课本 。", "Qǐng tóngxué men dǎkāi yǔwén kèběn .")
check_tokens("校长 非常 关心 同学 们 的 学习 。", "Xiàozhǎng fēicháng guānxīn tóngxué men de xuéxí .")
check_tokens("老师 非常 关心 同学 们 的 生活 。", "Lǎoshī fēicháng guānxīn tóngxué men de shēnghuó .")
check_tokens("父母 非常 关心 孩子 们 的 健康 。", "Fùmǔ fēicháng guānxīn háizi men de jiànkāng .")
check_tokens("这 本 新 课本 内容 很 丰富 。", "Zhè běn xīn kèběn nèiróng hěn fēngfù .")

check_tokens("这 篇 课文 讲述 友谊 的 故事 。", "Zhè piān kèwén jiǎngshù yǒuyì de gùshi .")
check_tokens("新 学期 大家 制定 了 学习 计划 。", "Xīn xuéqī dàjiā zhìdìng le xuéxí jìhuà .")
check_tokens("老师 让 我们 大声 朗读 这 篇 课文 。", "Lǎoshī ràng wǒmen dàshēng lǎngdú zhè piān kèwén .")
check_tokens("老师 让 我们 认真 背诵 这 首 古诗 。", "Lǎoshī ràng wǒmen rènzhēn bèisòng zhè shǒu gǔshī .")
check_tokens("老师 让 我们 仔细 抄写 这 个 句子 。", "Lǎoshī ràng wǒmen zǐxì chāoxiě zhè gè jùzi .")
check_tokens("这个 学期 我们 学 了 很多 新 汉字 。", "Zhège xuéqī wǒmen xué le hěnduō xīn Hànzì .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (校长 -> kepala sekolah)
    Exercise(
        id = "u40_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "校长",
        targetPinyin = "xiàozhǎng",
        targetTranslation = "kepala sekolah",
        correctAnswer = "kepala sekolah",
        audioToSpeak = "校长",
        pictureOptions = listOf(
            PictureOption("u40_s2_p1_opt1", "kepala sekolah", "", R.drawable.art_person_guru, true),
            PictureOption("u40_s2_p1_opt2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s2_p1_opt3", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u40_s2_p1_opt4", "buku", "", R.drawable.ic_edu_notebook, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kepala sekolah berpidato di upacara.)
    Exercise(
        id = "u40_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada upacara pembukaan kepala sekolah menyampaikan pidato.",
        targetHanzi = "开学 典礼 上 校长 发表 讲话 。",
        targetPinyin = "Kāixué diǎnlǐ shang xiàozhǎng fābiǎo jiǎnghuà .",
        wordChips = listOf("开学:kāixué", "典礼:diǎnlǐ", "上:shang", "校长:xiàozhǎng", "发表:fābiǎo", "讲话:jiǎnghuà", "。:."),
        correctAnswer = "开学,典礼,上,校长,发表,讲话,。",
        audioToSpeak = "开学典礼上校长发表了热情洋溢的讲话。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kepala Sekolah & Buku Paket)
    Exercise(
        id = "u40_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s2_p1_m1", "校长", "xiàozhǎng", "kepala sekolah"),
            MatchPairItem("u40_s2_p1_m2", "课本", "kèběn", "buku paket"),
            MatchPairItem("u40_s2_p1_m3", "讲话", "jiǎnghuà", "berbicara / pidato"),
            MatchPairItem("u40_s2_p1_m4", "语文", "yǔwén", "pelajaran bahasa")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kepala sekolah -> xiàozhǎng)
    Exercise(
        id = "u40_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepala sekolah",
        sentenceWithBlank = "校长 (________)",
        targetHanzi = "校长",
        targetPinyin = "xiàozhǎng",
        correctAnswer = "xiaozhang",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "校长"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Murid-murid tolong buka buku pelajaran bahasa.",
        targetHanzi = "请 同学 们 打开 语文 课本 。",
        targetPinyin = "Qǐng tóngxué men dǎkāi yǔwén kèběn .",
        wordChips = listOf("请:qǐng", "同学:tóngxué", "们:men", "打开:dǎkāi", "语文:yǔwén", "课本:kèběn", "。:."),
        correctAnswer = "请,同学,们,打开,语文,课本,。",
        illustrationRes = 0,
        audioToSpeak = "请同学们打开语文课本翻到第二十八页。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "校长 非常 关心 同学 们 的 学习 。",
        targetPinyin = "Xiàozhǎng fēicháng guānxīn tóngxué men de xuéxí .",
        targetTranslation = "Kepala sekolah sangat peduli pada belajar para murid.",
        correctAnswer = "Xiàozhǎng fēicháng guānxīn tóngxué men de xuéxí .\\n校长 非常 关心 同学 们 的 学习 。",
        options = listOf(
            "Xiàozhǎng fēicháng guānxīn tóngxué men de xuéxí .\\n校长 非常 关心 同学 们 的 学习 。",
            "Lǎoshī fēicháng guānxīn tóngxué men de shēnghuó .\\n老师 非常 关心 同学 们 的 生活 。",
            "Fùmǔ fēicháng guānxīn háizi men de jiànkāng .\\n父母 非常 关心 孩子 们 的 健康 。"
        ),
        audioToSpeak = "校长非常关心同学们的学习。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (课本 -> buku paket)
    Exercise(
        id = "u40_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课本",
        targetPinyin = "kèběn",
        targetTranslation = "buku paket",
        correctAnswer = "buku paket",
        audioToSpeak = "课本",
        pictureOptions = listOf(
            PictureOption("u40_s2_p1_opt7_1", "buku paket", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u40_s2_p1_opt7_2", "pensil", "", R.drawable.ic_edu_pen_pencil, false),
            PictureOption("u40_s2_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s2_p1_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (buku paket -> kèběn)
    Exercise(
        id = "u40_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku pelajaran",
        sentenceWithBlank = "课本 (________)",
        targetHanzi = "课本",
        targetPinyin = "kèběn",
        correctAnswer = "keben",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "课本"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Isi buku paket baru ini sangat kaya.)
    Exercise(
        id = "u40_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Isi buku pelajaran baru ini sangat kaya dan beragam.",
        targetHanzi = "这 本 新 课本 内容 很 丰富 。",
        targetPinyin = "Zhè běn xīn kèběn nèiróng hěn fēngfù .",
        wordChips = listOf("这:zhè", "本:běn", "新:xīn", "课本:kèběn", "内容:nèiróng", "很:hěn", "丰富:fēngfù", "。:."),
        correctAnswer = "这,本,新,课本,内容,很,丰富,。",
        audioToSpeak = "这本新课本内容很丰富。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kepala Sekolah & Buku)
    Exercise(
        id = "u40_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s2_p1_m10_1", "校长", "xiàozhǎng", "kepala sekolah"),
            MatchPairItem("u40_s2_p1_m10_2", "课本", "kèběn", "buku paket"),
            MatchPairItem("u40_s2_p1_m3", "内容", "nèiróng", "isi / materi"),
            MatchPairItem("u40_s2_p1_m4", "丰富", "fēngfù", "beragam")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (课文 -> teks bacaan)
    Exercise(
        id = "u40_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课文",
        targetPinyin = "kèwén",
        targetTranslation = "teks bacaan",
        correctAnswer = "teks bacaan",
        audioToSpeak = "课文",
        pictureOptions = listOf(
            PictureOption("u40_s2_p2_opt1", "teks bacaan", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u40_s2_p2_opt2", "papan tulis", "", R.drawable.ic_edu_classroom, false),
            PictureOption("u40_s2_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s2_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Teks bacaan menceritakan kisah persahabatan.)
    Exercise(
        id = "u40_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teks pelajaran ini menceritakan kisah persahabatan.",
        targetHanzi = "这 篇 课文 讲述 友谊 的 故事 。",
        targetPinyin = "Zhè piān kèwén jiǎngshù yǒuyì de gùshi .",
        wordChips = listOf("这:zhè", "篇:piān", "课文:kèwén", "讲述:jiǎngshù", "友谊:yǒuyì", "的:de", "故事:gùshi", "。:."),
        correctAnswer = "这,篇,课文,讲述,友谊,的,故事,。",
        audioToSpeak = "这篇课文生动地讲述了一个关于友谊的故事。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Teks & Semester)
    Exercise(
        id = "u40_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s2_p2_m1", "课文", "kèwén", "teks bacaan"),
            MatchPairItem("u40_s2_p2_m2", "学期", "xuéqī", "semester"),
            MatchPairItem("u40_s2_p2_m3", "友谊", "yǒuyì", "persahabatan"),
            MatchPairItem("u40_s2_p2_m4", "计划", "jìhuà", "rencana")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (teks -> kèwén)
    Exercise(
        id = "u40_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teks bacaan",
        sentenceWithBlank = "课文 (________)",
        targetHanzi = "课文",
        targetPinyin = "kèwén",
        correctAnswer = "kewen",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "课文"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semester baru semua membuat rencana belajar.",
        targetHanzi = "新 学期 大家 制定 了 学习 计划 。",
        targetPinyin = "Xīn xuéqī dàjiā zhìdìng le xuéxí jìhuà .",
        wordChips = listOf("新:xīn", "学期:xuéqī", "大家:dàjiā", "制定:zhìdìng", "了:le", "学习:xuéxí", "计划:jìhuà", "。:."),
        correctAnswer = "新,学期,大家,制定,了,学习,计划,。",
        illustrationRes = 0,
        audioToSpeak = "新学期伊始，大家都要制定清晰的学习计划。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 让 我们 大声 朗读 这 篇 课文 。",
        targetPinyin = "Lǎoshī ràng wǒmen dàshēng lǎngdú zhè piān kèwén .",
        targetTranslation = "Guru meminta kami membaca lantang teks bacaan ini.",
        correctAnswer = "Lǎoshī ràng wǒmen dàshēng lǎngdú zhè piān kèwén .\\n老师 让 我们 大声 朗读 这 篇 课文 。",
        options = listOf(
            "Lǎoshī ràng wǒmen dàshēng lǎngdú zhè piān kèwén .\\n老师 让 我们 大声 朗读 这 篇 课文 。",
            "Lǎoshī ràng wǒmen rènzhēn bèisòng zhè shǒu gǔshī .\\n老师 让 我们 认真 背诵 这 首 古诗 。",
            "Lǎoshī ràng wǒmen zǐxì chāoxiě zhè gè jùzi .\\n老师 让 我们 仔细 抄写 这 个 句子 。"
        ),
        audioToSpeak = "老师让我们大声朗读这篇课文。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (学期 -> semester)
    Exercise(
        id = "u40_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学期",
        targetPinyin = "xuéqī",
        targetTranslation = "semester",
        correctAnswer = "semester",
        audioToSpeak = "学期",
        pictureOptions = listOf(
            PictureOption("u40_s2_p2_opt7_1", "semester", "", R.drawable.ic_edu_school, true),
            PictureOption("u40_s2_p2_opt7_2", "buku", "", R.drawable.ic_edu_notebook, false),
            PictureOption("u40_s2_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u40_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (semester -> xuéqī)
    Exercise(
        id = "u40_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semester",
        sentenceWithBlank = "学期 (________)",
        targetHanzi = "学期",
        targetPinyin = "xuéqī",
        correctAnswer = "xueqi",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "学期"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Semester ini kami belajar banyak hanzi.)
    Exercise(
        id = "u40_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semester ini kami belajar banyak karakter Hanzi baru.",
        targetHanzi = "这个 学期 我们 学 了 很多 新 汉字 。",
        targetPinyin = "Zhège xuéqī wǒmen xué le hěnduō xīn Hànzì .",
        wordChips = listOf("这个:zhège", "学期:xuéqī", "我们:wǒmen", "学:xué", "了:le", "很多:hěnduō", "新:xīn", "汉字:Hànzì", "。:."),
        correctAnswer = "这个,学期,我们,学,了,很多,新,汉字,。",
        audioToSpeak = "这个学期我们学了很多新汉字。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Teks & Semester)
    Exercise(
        id = "u40_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s2_p2_m10_1", "课文", "kèwén", "teks bacaan"),
            MatchPairItem("u40_s2_p2_m10_2", "学期", "xuéqī", "semester"),
            MatchPairItem("u40_s2_p2_m3", "朗读", "lǎngdú", "membaca lantang"),
            MatchPairItem("u40_s2_p2_m4", "汉字", "Hànzì", "karakter Hanzi")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Alat Tulis, Catatan & Kamus Referensi (纸, 笔记, 笔记本, 铅笔)
# =========================================================================
k3_p1_q4 = make_keys("zhi")
k3_p1_q8 = make_keys("biji")
k3_p2_q4 = make_keys("bijiben")
k3_p2_q8 = make_keys("qianbi")

check_tokens("桌 上 放 着 一 张 白 纸 。", "Zhuō shang fàng zhe yì zhāng bái zhǐ .")
check_tokens("他 上课 记 的 笔记 非常 工整 。", "Tā shàngkè jì de bǐjì fēicháng gōngzhěng .")
check_tokens("请 在 这 张 纸 上 写 名字 。", "Qǐng zài zhè zhāng zhǐ shang xiě míngzi .")
check_tokens("请 在 那 本 册 上 签 姓名 。", "Qǐng zài nà běn cè shang qiān xìngmíng .")
check_tokens("请 在 这 张 表 上 填 电话 。", "Qǐng zài zhè zhāng biǎo shang tián diànhuà .")
check_tokens("复习 课堂 笔记 能 巩固 记忆 。", "Fùxí kètáng bǐjì néng gǒnggù jìyì .")

check_tokens("我 在 笔记本 上 记录 想法 。", "Wǒ zài bǐjìběn shang jìlù xiǎngfǎ .")
check_tokens("考试 答题 必须 用 2B 铅笔 。", "Kǎoshì dātí bìxū yòng 2B qiānbǐ .")
check_tokens("这 个 笔记本 的 封皮 很 漂亮 。", "Zhè gè bǐjìběn de fēngpí hěn piàoliang .")
check_tokens("那 支 钢笔 的 笔尖 很 顺滑 。", "Nà zhī gāngbǐ de bǐjiān hěn shùnhuá .")
check_tokens("这 块 橡皮 的 质地 很 柔软 。", "Zhè kuài xiàngpí de zhìdì hěn róuruǎn .")
check_tokens("弟弟 用 彩色 铅笔 画 了 一 朵 花 。", "Dìdi yòng cǎisè qiānbǐ huà le yì duǒ huā .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (纸 -> kertas)
    Exercise(
        id = "u40_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纸",
        targetPinyin = "zhǐ",
        targetTranslation = "kertas",
        correctAnswer = "kertas",
        audioToSpeak = "纸",
        pictureOptions = listOf(
            PictureOption("u40_s3_p1_opt1", "kertas", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u40_s3_p1_opt2", "pensil", "", R.drawable.ic_edu_pen_pencil, false),
            PictureOption("u40_s3_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s3_p1_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di atas meja ada selembar kertas putih.)
    Exercise(
        id = "u40_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja ada selembar kertas putih bersih.",
        targetHanzi = "桌 上 放 着 一 张 白 纸 。",
        targetPinyin = "Zhuō shang fàng zhe yì zhāng bái zhǐ .",
        wordChips = listOf("桌:zhuō", "上:shang", "放:fàng", "着:zhe", "一:yì", "张:zhāng", "白:bái", "纸:zhǐ", "。:."),
        correctAnswer = "桌,上,放,着,一,张,白,纸,。",
        audioToSpeak = "桌上放着一张白纸。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kertas & Catatan)
    Exercise(
        id = "u40_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s3_p1_m1", "纸", "zhǐ", "kertas"),
            MatchPairItem("u40_s3_p1_m2", "笔记", "bǐjì", "catatan ringkas"),
            MatchPairItem("u40_s3_p1_m3", "白纸", "báizhǐ", "kertas putih"),
            MatchPairItem("u40_s3_p1_m4", "工整", "gōngzhěng", "rapi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kertas -> zhǐ)
    Exercise(
        id = "u40_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kertas",
        sentenceWithBlank = "纸 (________)",
        targetHanzi = "纸",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "纸"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Catatan di kelasnya sangat rapi.",
        targetHanzi = "他 上课 记 的 笔记 非常 工整 。",
        targetPinyin = "Tā shàngkè jì de bǐjì fēicháng gōngzhěng .",
        wordChips = listOf("他:tā", "上课:shàngkè", "记:jì", "的:de", "笔记:bǐjì", "非常:fēicháng", "工整:gōngzhěng", "。:."),
        correctAnswer = "他,上课,记,的,笔记,非常,工整,。",
        illustrationRes = 0,
        audioToSpeak = "他在课堂上记下的笔记非常工整详尽。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 这 张 纸 上 写 名字 。",
        targetPinyin = "Qǐng zài zhè zhāng zhǐ shang xiě míngzi .",
        targetTranslation = "Tolong tuliskan nama di atas kertas ini.",
        correctAnswer = "Qǐng zài zhè zhāng zhǐ shang xiě míngzi .\\n请 在 这 张 纸 上 写 名字 。",
        options = listOf(
            "Qǐng zài zhè zhāng zhǐ shang xiě míngzi .\\n请 在 这 张 纸 上 写 名字 。",
            "Qǐng zài nà běn cè shang qiān xìngmíng .\\n请 在 那 本 册 上 签 姓名 。",
            "Qǐng zài zhè zhāng biǎo shang tián diànhuà .\\n请 在 这 张 表 上 填 电话 。"
        ),
        audioToSpeak = "请在这张纸上写名字。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (笔记 -> catatan)
    Exercise(
        id = "u40_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔记",
        targetPinyin = "bǐjì",
        targetTranslation = "catatan",
        correctAnswer = "catatan",
        audioToSpeak = "笔记",
        pictureOptions = listOf(
            PictureOption("u40_s3_p1_opt7_1", "catatan", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u40_s3_p1_opt7_2", "pensil", "", R.drawable.ic_edu_pen_pencil, false),
            PictureOption("u40_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u40_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (catatan -> bǐjì)
    Exercise(
        id = "u40_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "catatan ringkas",
        sentenceWithBlank = "笔记 (________)",
        targetHanzi = "笔记",
        targetPinyin = "bǐjì",
        correctAnswer = "biji",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "笔记"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Mengulang catatan memperkuat ingatan.)
    Exercise(
        id = "u40_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengulang catatan kelas dapat menguatkan ingatan.",
        targetHanzi = "复习 课堂 笔记 能 巩固 记忆 。",
        targetPinyin = "Fùxí kètáng bǐjì néng gǒnggù jìyì .",
        wordChips = listOf("复习:fùxí", "课堂:kètáng", "笔记:bǐjì", "能:néng", "巩固:gǒnggù", "记忆:jìyì", "。:."),
        correctAnswer = "复习,课堂,笔记,能,巩固,记忆,。",
        audioToSpeak = "复习课堂笔记能巩固记忆。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kertas & Catatan)
    Exercise(
        id = "u40_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s3_p1_m10_1", "纸", "zhǐ", "kertas"),
            MatchPairItem("u40_s3_p1_m10_2", "笔记", "bǐjì", "catatan"),
            MatchPairItem("u40_s3_p1_m3", "复习", "fùxí", "mengulang"),
            MatchPairItem("u40_s3_p1_m4", "写名字", "xiě míngzi", "menulis nama")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (笔记本 -> buku catatan)
    Exercise(
        id = "u40_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔记本",
        targetPinyin = "bǐjìběn",
        targetTranslation = "buku catatan",
        correctAnswer = "buku catatan",
        audioToSpeak = "笔记本",
        pictureOptions = listOf(
            PictureOption("u40_s3_p2_opt1", "buku catatan", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u40_s3_p2_opt2", "pensil", "", R.drawable.ic_edu_pen_pencil, false),
            PictureOption("u40_s3_p2_opt3", "kelas", "", R.drawable.ic_edu_classroom, false),
            PictureOption("u40_s3_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Saya mencatat ide di buku catatan.)
    Exercise(
        id = "u40_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mencatat ide di buku catatan.",
        targetHanzi = "我 在 笔记本 上 记录 想法 。",
        targetPinyin = "Wǒ zài bǐjìběn shang jìlù xiǎngfǎ .",
        wordChips = listOf("我:wǒ", "在:zài", "笔记本:bǐjìběn", "上:shang", "记录:jìlù", "想法:xiǎngfǎ", "。:."),
        correctAnswer = "我,在,笔记本,上,记录,想法,。",
        audioToSpeak = "我习惯在随身带的笔记本上记录灵感。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Buku Catatan & Pensil)
    Exercise(
        id = "u40_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s3_p2_m1", "笔记本", "bǐjìběn", "buku catatan"),
            MatchPairItem("u40_s3_p2_m2", "铅笔", "qiānbǐ", "pensil"),
            MatchPairItem("u40_s3_p2_m3", "灵感", "línggǎn", "inspirasi"),
            MatchPairItem("u40_s3_p2_m4", "答题", "dātí", "menjawab soal")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (buku catatan -> bǐjìběn)
    Exercise(
        id = "u40_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku catatan",
        sentenceWithBlank = "笔记本 (________)",
        targetHanzi = "笔记本",
        targetPinyin = "bǐjìběn",
        correctAnswer = "bijiben",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "笔记本"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ujian menjawab soal harus menggunakan pensil 2B.",
        targetHanzi = "考试 答题 必须 用 2B 铅笔 。",
        targetPinyin = "Kǎoshì dātí bìxū yòng 2B qiānbǐ .",
        wordChips = listOf("考试:kǎoshì", "答题:dātí", "必须:bìxū", "用:yòng", "2B:2B", "铅笔:qiānbǐ", "。:."),
        correctAnswer = "考试,答题,必须,用,2B,铅笔,。",
        illustrationRes = 0,
        audioToSpeak = "做选择题答题卡必须使用标准的2B铅笔填涂。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 笔记本 的 封皮 很 漂亮 。",
        targetPinyin = "Zhè gè bǐjìběn de fēngpí hěn piàoliang .",
        targetTranslation = "Sampul buku catatan ini sangat indah.",
        correctAnswer = "Zhè gè bǐjìběn de fēngpí hěn piàoliang .\\n这 个 笔记本 的 封皮 很 漂亮 。",
        options = listOf(
            "Zhè gè bǐjìběn de fēngpí hěn piàoliang .\\n这 个 笔记本 的 封皮 很 漂亮 。",
            "Nà zhī gāngbǐ de bǐjiān hěn shùnhuá .\\n那 支 钢笔 的 笔尖 很 顺滑 。",
            "Zhè kuài xiàngpí de zhìdì hěn róuruǎn .\\n这 块 橡皮 的 质地 很 柔软 。"
        ),
        audioToSpeak = "这个笔记本的封皮很漂亮。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (铅笔 -> pensil)
    Exercise(
        id = "u40_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铅笔",
        targetPinyin = "qiānbǐ",
        targetTranslation = "pensil",
        correctAnswer = "pensil",
        audioToSpeak = "铅笔",
        pictureOptions = listOf(
            PictureOption("u40_s3_p2_opt7_1", "pensil", "", R.drawable.ic_edu_pen_pencil, true),
            PictureOption("u40_s3_p2_opt7_2", "buku", "", R.drawable.ic_edu_notebook, false),
            PictureOption("u40_s3_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u40_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (pensil -> qiānbǐ)
    Exercise(
        id = "u40_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pensil",
        sentenceWithBlank = "铅笔 (________)",
        targetHanzi = "铅笔",
        targetPinyin = "qiānbǐ",
        correctAnswer = "qianbi",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "铅笔"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Adik memakai pensil warna menggambar bunga.)
    Exercise(
        id = "u40_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik memakai pensil warna menggambar sekuntum bunga.",
        targetHanzi = "弟弟 用 彩色 铅笔 画 了 一 朵 花 。",
        targetPinyin = "Dìdi yòng cǎisè qiānbǐ huà le yì duǒ huā .",
        wordChips = listOf("弟弟:dìdi", "用:yòng", "彩色:cǎisè", "铅笔:qiānbǐ", "画:huà", "了:le", "一:yì", "朵:duǒ", "花:huā", "。:."),
        correctAnswer = "弟弟,用,彩色,铅笔,画,了,一,朵,花,。",
        audioToSpeak = "弟弟用彩色铅笔画了一朵花。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Buku Catatan & Pensil)
    Exercise(
        id = "u40_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s3_p2_m10_1", "笔记本", "bǐjìběn", "buku catatan"),
            MatchPairItem("u40_s3_p2_m10_2", "铅笔", "qiānbǐ", "pensil"),
            MatchPairItem("u40_s3_p2_m3", "画花", "huàhuā", "gambar bunga"),
            MatchPairItem("u40_s3_p2_m4", "彩色", "cǎisè", "warna-warni")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Papan Tulis, Tugas Rumah & Mengulang Materi (字典, 黑板, 作业, 复习)
# =========================================================================
k4_p1_q4 = make_keys("zidian")
k4_p1_q8 = make_keys("heiban")
k4_p2_q4 = make_keys("zuoye")
k4_p2_q8 = make_keys("fuxi")

check_tokens("遇到 生字 可以 查 汉语 字典 。", "Yùdào shēngzì kěyǐ chá Hànyǔ zìdiǎn .")
check_tokens("老师 在 黑板 上 写 下 了 重点 。", "Lǎoshī zài hēibǎn shang xiě xià le zhòngdiǎn .")
check_tokens("这 本 字典 对 学习 汉语 很 有用 。", "Zhè běn zìdiǎn duì xuéxí Hànyǔ hěn yǒuyòng .")
check_tokens("那 本 词典 对 提高 词汇 很 有效 。", "Nà běn cídiǎn duì tígāo cíhuì hěn yǒuxiào .")
check_tokens("这 部 资料 对 了解 历史 很 有益 。", "Zhè bù zīliào duì liǎojiě lìshǐ hěn yǒuyì .")
check_tokens("请 同学 把 黑板 擦 得 干干净净 。", "Qǐng tóngxué bǎ hēibǎn cā de gāngānjìngjìng .")

check_tokens("回家 后 要 认真 完成 当天 作业 。", "Huíjiā hòu yào rènzhēn wánchéng dāngtiān zuòyè .")
check_tokens("考 前 复习 能 帮 我们 巩固 记忆 。", "Kǎo qián fùxí néng bāng wǒmen gǒnggù jìyì .")
check_tokens("我 已经 写 完 了 今天的 作业 。", "Wǒ yǐjīng xiě wán le jīntiānde zuòyè .")
check_tokens("他 已经 复习 熟 了 明天的 课文 。", "Tā yǐjīng fùxí shú le míngtiānde kèwén .")
check_tokens("大家 已经 整理 好 了 刚才的 试卷 。", "Dàjiā yǐjīng zhěnglǐ hǎo le gāngcáide shìjuàn .")
check_tokens("他 每天 晚上 认真 复习 功课 。", "Tā měitiān wǎnshang rènzhēn fùxí gōngkè .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (字典 -> kamus karakter)
    Exercise(
        id = "u40_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "字典",
        targetPinyin = "zìdiǎn",
        targetTranslation = "kamus",
        correctAnswer = "kamus",
        audioToSpeak = "字典",
        pictureOptions = listOf(
            PictureOption("u40_s4_p1_opt1", "kamus", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u40_s4_p1_opt2", "papan tulis", "", R.drawable.ic_edu_classroom, false),
            PictureOption("u40_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s4_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Ketemu huruf baru periksa kamus.)
    Exercise(
        id = "u40_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika menemui huruf baru bisa memeriksa kamus bahasa Mandarin.",
        targetHanzi = "遇到 生字 可以 查 汉语 字典 。",
        targetPinyin = "Yùdào shēngzì kěyǐ chá Hànyǔ zìdiǎn .",
        wordChips = listOf("遇到:yùdào", "生字:shēngzì", "可以:kěyǐ", "查:chá", "汉语:Hànyǔ", "字典:zìdiǎn", "。:."),
        correctAnswer = "遇到,生字,可以,查,汉语,字典,。",
        audioToSpeak = "遇到不认识的生字时，最好的办法是查汉语字典。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kamus & Papan Tulis)
    Exercise(
        id = "u40_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s4_p1_m1", "字典", "zìdiǎn", "kamus karakter"),
            MatchPairItem("u40_s4_p1_m2", "黑板", "hēibǎn", "papan tulis hitam"),
            MatchPairItem("u40_s4_p1_m3", "生字", "shēngzì", "huruf baru"),
            MatchPairItem("u40_s4_p1_m4", "重点", "zhòngdiǎn", "poin penting")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kamus -> zìdiǎn)
    Exercise(
        id = "u40_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamus",
        sentenceWithBlank = "字典 (________)",
        targetHanzi = "字典",
        targetPinyin = "zìdiǎn",
        correctAnswer = "zidian",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "字典"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru menuliskan poin penting di papan tulis.",
        targetHanzi = "老师 在 黑板 上 写 下 了 重点 。",
        targetPinyin = "Lǎoshī zài hēibǎn shang xiě xià le zhòngdiǎn .",
        wordChips = listOf("老师:lǎoshī", "在:zài", "黑板:hēibǎn", "上:shang", "写:xiě", "下:xià", "了:le", "重点:zhòngdiǎn", "。:."),
        correctAnswer = "老师,在,黑板,上,写,下,了,重点,。",
        illustrationRes = 0,
        audioToSpeak = "老师在黑板上端正地写下了今天这节课的重点。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 字典 对 学习 汉语 很 有用 。",
        targetPinyin = "Zhè běn zìdiǎn duì xuéxí Hànyǔ hěn yǒuyòng .",
        targetTranslation = "Kamus ini sangat berguna untuk belajar bahasa Mandarin.",
        correctAnswer = "Zhè běn zìdiǎn duì xuéxí Hànyǔ hěn yǒuyòng .\\n这 本 字典 对 学习 汉语 很 有用 。",
        options = listOf(
            "Zhè běn zìdiǎn duì xuéxí Hànyǔ hěn yǒuyòng .\\n这 本 字典 对 学习 汉语 很 有用 。",
            "Nà běn cídiǎn duì tígāo cíhuì hěn yǒuxiào .\\n那 本 词典 对 提高 词汇 很 有效 。",
            "Zhè bù zīliào duì liǎojiě lìshǐ hěn yǒuyì .\\n这 部 资料 对 了解 历史 很 有益 。"
        ),
        audioToSpeak = "这本字典对学习汉语很有用。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (黑板 -> papan tulis)
    Exercise(
        id = "u40_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑板",
        targetPinyin = "hēibǎn",
        targetTranslation = "papan tulis",
        correctAnswer = "papan tulis",
        audioToSpeak = "黑板",
        pictureOptions = listOf(
            PictureOption("u40_s4_p1_opt7_1", "papan tulis", "", R.drawable.ic_edu_classroom, true),
            PictureOption("u40_s4_p1_opt7_2", "buku", "", R.drawable.ic_edu_notebook, false),
            PictureOption("u40_s4_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u40_s4_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (papan tulis -> hēibǎn)
    Exercise(
        id = "u40_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "papan tulis hitam",
        sentenceWithBlank = "黑板 (________)",
        targetHanzi = "黑板",
        targetPinyin = "hēibǎn",
        correctAnswer = "heiban",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "黑板"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tolong hapus papan tulis hingga bersih.)
    Exercise(
        id = "u40_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong murid-murid hapus papan tulis hingga bersih.",
        targetHanzi = "请 同学 把 黑板 擦 得 干干净净 。",
        targetPinyin = "Qǐng tóngxué bǎ hēibǎn cā de gāngānjìngjìng .",
        wordChips = listOf("请:qǐng", "同学:tóngxué", "把:bǎ", "黑板:hēibǎn", "擦:cā", "得:de", "干干净净:gāngānjìngjìng", "。:."),
        correctAnswer = "请,同学,把,黑板,擦,得,干干净净,。",
        audioToSpeak = "请同学把黑板擦得干干净净。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kamus & Papan Tulis)
    Exercise(
        id = "u40_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s4_p1_m10_1", "字典", "zìdiǎn", "kamus"),
            MatchPairItem("u40_s4_p1_m10_2", "黑板", "hēibǎn", "papan tulis"),
            MatchPairItem("u40_s4_p1_m3", "有用", "yǒuyòng", "berguna"),
            MatchPairItem("u40_s4_p1_m4", "擦干净", "cā gānjìng", "menghapus bersih")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (作业 -> tugas PR)
    Exercise(
        id = "u40_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作业",
        targetPinyin = "zuòyè",
        targetTranslation = "tugas PR",
        correctAnswer = "tugas PR",
        audioToSpeak = "作业",
        pictureOptions = listOf(
            PictureOption("u40_s4_p2_opt1", "tugas PR", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u40_s4_p2_opt2", "pensil", "", R.drawable.ic_edu_pen_pencil, false),
            PictureOption("u40_s4_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pulang ke rumah selesaikan tugas hari itu.)
    Exercise(
        id = "u40_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pulang ke rumah harus menyelesaikan tugas PR hari itu.",
        targetHanzi = "回家 后 要 认真 完成 当天 作业 。",
        targetPinyin = "Huíjiā hòu yào rènzhēn wánchéng dāngtiān zuòyè .",
        wordChips = listOf("回家:huíjiā", "后:hòu", "要:yào", "认真:rènzhēn", "完成:wánchéng", "当天:dāngtiān", "作业:zuòyè", "。:."),
        correctAnswer = "回家,后,要,认真,完成,当天,作业,。",
        audioToSpeak = "放学回到家后的第一件事就是认真完成当天的作业。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tugas PR & Mengulang)
    Exercise(
        id = "u40_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s4_p2_m1", "作业", "zuòyè", "tugas PR"),
            MatchPairItem("u40_s4_p2_m2", "复习", "fùxí", "mengulang materi"),
            MatchPairItem("u40_s4_p2_m3", "完成", "wánchéng", "menyelesaikan"),
            MatchPairItem("u40_s4_p2_m4", "考试", "kǎoshì", "ujian")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tugas PR -> zuòyè)
    Exercise(
        id = "u40_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tugas PR",
        sentenceWithBlank = "作业 (________)",
        targetHanzi = "作业",
        targetPinyin = "zuòyè",
        correctAnswer = "zuoye",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "作业"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum ujian mengulang membantu menguatkan ingatan.",
        targetHanzi = "考 前 复习 能 帮 我们 巩固 记忆 。",
        targetPinyin = "Kǎo qián fùxí néng bāng wǒmen gǒnggù jìyì .",
        wordChips = listOf("考:kǎo", "前:qián", "复习:fùxí", "能:néng", "帮:bāng", "我们:wǒmen", "巩固:gǒnggù", "记忆:jìyì", "。:."),
        correctAnswer = "考,前,复习,能,帮,我们,巩固,记忆,。",
        illustrationRes = 0,
        audioToSpeak = "考前认真复习旧知识能够帮助我们巩固记忆。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 已经 写 完 了 今天的 作业 。",
        targetPinyin = "Wǒ yǐjīng xiě wán le jīntiānde zuòyè .",
        targetTranslation = "Saya sudah selesai menulis tugas PR hari ini.",
        correctAnswer = "Wǒ yǐjīng xiě wán le jīntiānde zuòyè .\\n我 已经 写 完 了 今天的 作业 。",
        options = listOf(
            "Wǒ yǐjīng xiě wán le jīntiānde zuòyè .\\n我 已经 写 完 了 今天的 作业 。",
            "Tā yǐjīng fùxí shú le míngtiānde kèwén .\\n他 已经 复习 熟 了 明天的 课文 。",
            "Dàjiā yǐjīng zhěnglǐ hǎo le gāngcáide shìjuàn .\\n大家 已经 整理 好 了 刚才的 试卷 。"
        ),
        audioToSpeak = "我已经写完了今天的作业。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (复习 -> mengulang pelajaran)
    Exercise(
        id = "u40_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复习",
        targetPinyin = "fùxí",
        targetTranslation = "mengulang pelajaran",
        correctAnswer = "mengulang pelajaran",
        audioToSpeak = "复习",
        pictureOptions = listOf(
            PictureOption("u40_s4_p2_opt7_1", "mengulang", "", R.drawable.ic_edu_classroom, true),
            PictureOption("u40_s4_p2_opt7_2", "pensil", "", R.drawable.ic_edu_pen_pencil, false),
            PictureOption("u40_s4_p2_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u40_s4_p2_opt7_4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mengulang -> fùxí)
    Exercise(
        id = "u40_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengulang pelajaran",
        sentenceWithBlank = "复习 (________)",
        targetHanzi = "复习",
        targetPinyin = "fùxí",
        correctAnswer = "fuxi",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "复习"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Setiap malam dia rajin mengulang pelajaran.)
    Exercise(
        id = "u40_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap malam dia tekun mengulang pelajaran.",
        targetHanzi = "他 每天 晚上 认真 复习 功课 。",
        targetPinyin = "Tā měitiān wǎnshang rènzhēn fùxí gōngkè .",
        wordChips = listOf("他:tā", "每天:měitiān", "晚上:wǎnshang", "认真:rènzhēn", "复习:fùxí", "功课:gōngkè", "。:."),
        correctAnswer = "他,每天,晚上,认真,复习,功课,。",
        audioToSpeak = "他每天晚上认真复习功课。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tugas & Mengulang)
    Exercise(
        id = "u40_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s4_p2_m10_1", "作业", "zuòyè", "tugas PR"),
            MatchPairItem("u40_s4_p2_m10_2", "复习", "fùxí", "mengulang pelajaran"),
            MatchPairItem("u40_s4_p2_m3", "认真", "rènzhēn", "sungguh-sungguh"),
            MatchPairItem("u40_s4_p2_m4", "功课", "gōngkè", "pelajaran")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Matematika, Nilai Prestasi, Jam Pulang & Evaluasi Bab 40 (难题, 数学, 成绩, 放学)
# =========================================================================
k5_p1_q4 = make_keys("nanti")
k5_p1_q8 = make_keys("shuxue")
k5_p2_q4 = make_keys("chengji")
k5_p2_q8 = make_keys("fangxue")

check_tokens("这 道 数学 难题 终于 解决 了 。", "Zhè dào shùxué nántí zhōngyú jiějué le .")
check_tokens("他 在 数学 考试 拿到 了 满分 。", "Tā zài shùxué kǎoshì nádào le mǎnfēn .")
check_tokens("学习 数学 能 锻炼 我们 的 思维 。", "Xuéxí shùxué néng duànliàn wǒmen de sīwéi .")
check_tokens("学习 语言 能 开阔 我们 的 视野 。", "Xuéxí yǔyán néng kāikuò wǒmen de shìyě .")
check_tokens("练习 绘画 能 陶冶 我们 的 情操 。", "Liànxí huìhuà néng táoyě wǒmen de qíngcāo .")
check_tokens("遇到 难题 时候 千万 别 放弃 。", "Yùdào nántí shíhou qiānwàn bié fàngqì .")

check_tokens("只要 努力 ， 就 能 取得 好 成绩 。", "Zhǐyào nǔlì , jiù néng qǔdé hǎo chéngjì .")
check_tokens("下午 放学 后 ， 广播 响 起 音乐 。", "Xiàwǔ fàngxué hòu , guǎngbō xiǎng qǐ yīnyuè .")
check_tokens("他 这个 学期 的 考试 成绩 很 好 。", "Tā zhège xuéqī de kǎoshì chéngjì hěn hǎo .")
check_tokens("他 那个 学年 的 综合 表现 很 棒 。", "Tā nàge xuénián de zōnghé biǎoxiàn hěn bàng .")
check_tokens("大家 这个 季度 的 业务 指标 很 高 。", "Dàjiā zhège jìdù de yèwù zhǐbiāo hěn gāo .")
check_tokens("放学 之后 同学 们 一起 去 运动 。", "Fàngxué zhīhòu tóngxué men yìqǐ qù yùndòng .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (数学 -> matematika)
    Exercise(
        id = "u40_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数学",
        targetPinyin = "shùxué",
        targetTranslation = "matematika",
        correctAnswer = "matematika",
        audioToSpeak = "数学",
        pictureOptions = listOf(
            PictureOption("u40_s5_p1_opt1", "matematika", "", R.drawable.ic_edu_exam_test, true),
            PictureOption("u40_s5_p1_opt2", "kelas", "", R.drawable.ic_edu_classroom, false),
            PictureOption("u40_s5_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s5_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Soal matematika sulit ini akhirnya selesai.)
    Exercise(
        id = "u40_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Soal matematika yang rumit ini akhirnya berhasil dipecahkan.",
        targetHanzi = "这 道 数学 难题 终于 解决 了 。",
        targetPinyin = "Zhè dào shùxué nántí zhōngyú jiějué le .",
        wordChips = listOf("这:zhè", "道:dào", "数学:shùxué", "难题:nántí", "终于:zhōngyú", "解决:jiějué", "了:le", "。:."),
        correctAnswer = "这,道,数学,难题,终于,解决,了,。",
        audioToSpeak = "经过大家热烈讨论，这道数学难题终于被攻克了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Soal Sulit & Matematika)
    Exercise(
        id = "u40_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s5_p1_m1", "难题", "nántí", "soal sulit / rumit"),
            MatchPairItem("u40_s5_p1_m2", "数学", "shùxué", "matematika"),
            MatchPairItem("u40_s5_p1_m3", "解决", "jiějué", "memecahkan"),
            MatchPairItem("u40_s5_p1_m4", "满分", "mǎnfēn", "nilai sempurna")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (soal sulit -> nántí)
    Exercise(
        id = "u40_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "soal sulit",
        sentenceWithBlank = "难题 (________)",
        targetHanzi = "难题",
        targetPinyin = "nántí",
        correctAnswer = "nanti",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "难题"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia di ujian matematika meraih nilai sempurna.",
        targetHanzi = "他 在 数学 考试 拿到 了 满分 。",
        targetPinyin = "Tā zài shùxué kǎoshì nádào le mǎnfēn .",
        wordChips = listOf("他:tā", "在:zài", "数学:shùxué", "考试:kǎoshì", "拿到:nádào", "了:le", "满分:mǎnfēn", "。:."),
        correctAnswer = "他,在,数学,考试,拿到,了,满分,。",
        illustrationRes = 0,
        audioToSpeak = "他在数学考试中凭借严谨的逻辑拿到了满分。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习 数学 能 锻炼 我们 的 思维 。",
        targetPinyin = "Xuéxí shùxué néng duànliàn wǒmen de sīwéi .",
        targetTranslation = "Belajar matematika melatih pola pikir kita.",
        correctAnswer = "Xuéxí shùxué néng duànliàn wǒmen de sīwéi .\\n学习 数学 能 锻炼 我们 的 思维 。",
        options = listOf(
            "Xuéxí shùxué néng duànliàn wǒmen de sīwéi .\\n学习 数学 能 锻炼 我们 的 思维 。",
            "Xuéxí yǔyán néng kāikuò wǒmen de shìyě .\\n学习 语言 能 开阔 我们 的 视野 。",
            "Liànxí huìhuà néng táoyě wǒmen de qíngcāo .\\n练习 绘画 能 陶冶 我们 的 情操 。"
        ),
        audioToSpeak = "学习数学能锻炼我们的思维。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (难题 -> soal sulit)
    Exercise(
        id = "u40_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难题",
        targetPinyin = "nántí",
        targetTranslation = "soal sulit",
        correctAnswer = "soal sulit",
        audioToSpeak = "难题",
        pictureOptions = listOf(
            PictureOption("u40_s5_p1_opt7_1", "soal sulit", "", R.drawable.ic_edu_exam_test, true),
            PictureOption("u40_s5_p1_opt7_2", "pensil", "", R.drawable.ic_edu_pen_pencil, false),
            PictureOption("u40_s5_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s5_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (matematika -> shùxué)
    Exercise(
        id = "u40_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "matematika",
        sentenceWithBlank = "数学 (________)",
        targetHanzi = "数学",
        targetPinyin = "shùxué",
        correctAnswer = "shuxue",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "数学"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saat bertemu soal sulit jangan menyerah.)
    Exercise(
        id = "u40_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika menemui soal sulit jangan pernah menyerah.",
        targetHanzi = "遇到 难题 时候 千万 别 放弃 。",
        targetPinyin = "Yùdào nántí shíhou qiānwàn bié fàngqì .",
        wordChips = listOf("遇到:yùdào", "难题:nántí", "时候:shíhou", "千万:qiānwàn", "别:bié", "放弃:fàngqì", "。:."),
        correctAnswer = "遇到,难题,时候,千万,别,放弃,。",
        audioToSpeak = "遇到难题时候千万别放弃。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Soal & Matematika)
    Exercise(
        id = "u40_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s5_p1_m10_1", "难题", "nántí", "soal sulit"),
            MatchPairItem("u40_s5_p1_m10_2", "数学", "shùxué", "matematika"),
            MatchPairItem("u40_s5_p1_m3", "思维", "sīwéi", "pola pikir"),
            MatchPairItem("u40_s5_p1_m4", "放弃", "fàngqì", "menyerah")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (放学 -> pulang sekolah)
    Exercise(
        id = "u40_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放学",
        targetPinyin = "fàngxué",
        targetTranslation = "pulang sekolah",
        correctAnswer = "pulang sekolah",
        audioToSpeak = "放学",
        pictureOptions = listOf(
            PictureOption("u40_s5_p2_opt1", "pulang sekolah", "", R.drawable.ic_edu_finish_class, true),
            PictureOption("u40_s5_p2_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u40_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u40_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Asalkan tekun bisa raih prestasi baik.)
    Exercise(
        id = "u40_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asalkan tekun berusaha, bisa meraih prestasi yang baik.",
        targetHanzi = "只要 努力 ， 就 能 取得 好 成绩 。",
        targetPinyin = "Zhǐyào nǔlì , jiù néng qǔdé hǎo chéngjì .",
        wordChips = listOf("只要:zhǐyào", "努力:nǔlì", "，:,", "就:jiù", "能:néng", "取得:qǔdé", "好:hǎo", "成绩:chéngjì", "。:."),
        correctAnswer = "只要,努力,，,就,能,取得,好,成绩,。",
        audioToSpeak = "只要平时肯努力付出，期末就一定能取得好成绩。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Nilai & Pulang Sekolah)
    Exercise(
        id = "u40_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s5_p2_m1", "成绩", "chéngjì", "nilai prestasi"),
            MatchPairItem("u40_s5_p2_m2", "放学", "fàngxué", "pulang sekolah"),
            MatchPairItem("u40_s5_p2_m3", "广播", "guǎngbō", "siaran radio"),
            MatchPairItem("u40_s5_p2_m4", "期末", "qīmò", "akhir semester")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (nilai prestasi -> chéngjì)
    Exercise(
        id = "u40_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nilai prestasi",
        sentenceWithBlank = "成绩 (________)",
        targetHanzi = "成绩",
        targetPinyin = "chéngjì",
        correctAnswer = "chengji",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "成绩"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sore pulang sekolah, radio berbunyi musik.",
        targetHanzi = "下午 放学 后 ， 广播 响 起 音乐 。",
        targetPinyin = "Xiàwǔ fàngxué hòu , guǎngbō xiǎng qǐ yīnyuè .",
        wordChips = listOf("下午:xiàwǔ", "放学:fàngxué", "后:hòu", "，:,", "广播:guǎngbō", "响:xiǎng", "起:qǐ", "音乐:yīnyuè", "。:."),
        correctAnswer = "下午,放学,后,，,广播,响,起,音乐,。",
        illustrationRes = 0,
        audioToSpeak = "下午四点半放学后，校园广播响起了轻快的音乐。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 这个 学期 的 考试 成绩 很 好 。",
        targetPinyin = "Tā zhège xuéqī de kǎoshì chéngjì hěn hǎo .",
        targetTranslation = "Prestasi ujian dia semester ini sangat baik.",
        correctAnswer = "Tā zhège xuéqī de kǎoshì chéngjì hěn hǎo .\\n他 这个 学期 的 考试 成绩 很 好 。",
        options = listOf(
            "Tā zhège xuéqī de kǎoshì chéngjì hěn hǎo .\\n他 这个 学期 的 考试 成绩 很 好 。",
            "Tā nàge xuénián de zōnghé biǎoxiàn hěn bàng .\\n他 那个 学年 的 综合 表现 很 棒 。",
            "Dàjiā zhège jìdù de yèwù zhǐbiāo hěn gāo .\\n大家 这个 季度 的 业务 指标 很 高 。"
        ),
        audioToSpeak = "他这个学期的考试成绩很好。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (成绩 -> nilai prestasi ujian)
    Exercise(
        id = "u40_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成绩",
        targetPinyin = "chéngjì",
        targetTranslation = "nilai prestasi",
        correctAnswer = "nilai prestasi",
        audioToSpeak = "成绩",
        pictureOptions = listOf(
            PictureOption("u40_s5_p2_opt7_1", "nilai prestasi", "", R.drawable.ic_edu_exam_test, true),
            PictureOption("u40_s5_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s5_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s5_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (pulang sekolah -> fàngxué)
    Exercise(
        id = "u40_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulang sekolah",
        sentenceWithBlank = "放学 (________)",
        targetHanzi = "放学",
        targetPinyin = "fàngxué",
        correctAnswer = "fangxue",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "放学"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Setelah pulang sekolah murid olahraga.)
    Exercise(
        id = "u40_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah pulang sekolah para murid bersama pergi olahraga.",
        targetHanzi = "放学 之后 同学 们 一起 去 运动 。",
        targetPinyin = "Fàngxué zhīhòu tóngxué men yìqǐ qù yùndòng .",
        wordChips = listOf("放学:fàngxué", "之后:zhīhòu", "同学:tóngxué", "们:men", "一起:yìqǐ", "去:qù", "运动:yùndòng", "。:."),
        correctAnswer = "放学,之后,同学,们,一起,去,运动,。",
        audioToSpeak = "放学之后同学们一起去运动。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Akademik Bab 40)
    Exercise(
        id = "u40_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s5_p2_m10_1", "班级", "bānjí", "kelas"),
            MatchPairItem("u40_s5_p2_m10_2", "课本", "kèběn", "buku paket"),
            MatchPairItem("u40_s5_p2_m3", "数学", "shùxué", "matematika"),
            MatchPairItem("u40_s5_p2_m4", "放学", "fàngxué", "pulang sekolah")
        )
    )"""
    ]
}

# Output to files
base_dir = "/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository"

header = """package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption
"""

for s_num in range(1, 6):
    file_path = os.path.join(base_dir, f"Bab40Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab40Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab40Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 40 Stage 1 to 5 data files generated successfully!")
