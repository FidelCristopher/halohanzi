#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 36 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Kompleks Hunian & Fasilitas Vertikal (附近, 小区, 楼梯, 电梯)
# =========================================================================
k1_p1_q4 = make_keys("fujin")
k1_p1_q8 = make_keys("xiaoqu")
k1_p2_q4 = make_keys("louti")
k1_p2_q8 = make_keys("dianti")

check_tokens("我 家 附近 有 超市 和 药店 。", "Wǒ jiā fùjìn yǒu chāoshì hé yàodiàn .")
check_tokens("这个 小区 的 环境 非常 好 。", "Zhège xiǎoqū de huánjìng fēicháng hǎo .")
check_tokens("学校 附近 有 一 个 美丽 的 公园 。", "Xuéxiào fùjìn yǒu yí gè měilì de gōngyuán .")
check_tokens("医院 附近 有 一 个 干净 的 药店 。", "Yīyuàn fùjìn yǒu yí gè gānjìng de yàodiàn .")
check_tokens("车站 附近 有 一 个 繁华 的 商场 。", "Chēzhàn fùjìn yǒu yí gè fánhuá de shāngchǎng .")
check_tokens("他 住 在 一 个 新 小区 里 。", "Tā zhù zài yí gè xīn xiǎoqū lǐ .")

check_tokens("为了 锻炼 身体 ， 他 走 楼梯 。", "Wèile duànliàn shēntǐ , tā zǒu lóutī .")
check_tokens("请 大家 站在 电梯 旁边 等候 。", "Qǐng dàjiā zhànzài diàntī pángbiān děnghòu .")
check_tokens("电梯 坏 了 ， 我们 走 楼梯 吧 。", "Diàntī huài le , wǒmen zǒu lóutī ba .")
check_tokens("汽车 坏 了 ， 我们 坐 地铁 吧 。", "Qìchē huài le , wǒmen zuò dìtiě ba .")
check_tokens("门锁 坏 了 ， 我们 叫 师傅 吧 。", "Ménsuǒ huài le , wǒmen jiào shīfu ba .")
check_tokens("这 座 楼 的 电梯 非常 快 。", "Zhè zuò lóu de diàntī fēicháng kuài .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (附近 -> sekitar / dekat)
    Exercise(
        id = "u36_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "sekitar / dekat",
        correctAnswer = "sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s1_p1_opt1", "sekitar / dekat", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s1_p1_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u36_s1_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di dekat rumah ada supermarket.)
    Exercise(
        id = "u36_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dekat rumah saya ada supermarket dan apotek.",
        targetHanzi = "我 家 附近 有 超市 和 药店 。",
        targetPinyin = "Wǒ jiā fùjìn yǒu chāoshì hé yàodiàn .",
        wordChips = listOf("我:wǒ", "家:jiā", "附近:fùjìn", "有:yǒu", "超市:chāoshì", "和:hé", "药店:yàodiàn", "。:."),
        correctAnswer = "我,家,附近,有,超市,和,药店,。",
        audioToSpeak = "我家附近有一家大型超市和药店。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Dekat & Kompleks)
    Exercise(
        id = "u36_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s1_p1_m1", "附近", "fùjìn", "dekat / sekitar"),
            MatchPairItem("u36_s1_p1_m2", "小区", "xiǎoqū", "kompleks perumahan"),
            MatchPairItem("u36_s1_p1_m3", "超市", "chāoshì", "supermarket"),
            MatchPairItem("u36_s1_p1_m4", "环境", "huánjìng", "lingkungan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (dekat -> fùjìn)
    Exercise(
        id = "u36_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dekat / sekitar",
        sentenceWithBlank = "附近 (________)",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        correctAnswer = "fujin",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "附近"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lingkungan kompleks perumahan ini sangat baik.",
        targetHanzi = "这个 小区 的 环境 非常 好 。",
        targetPinyin = "Zhège xiǎoqū de huánjìng fēicháng hǎo .",
        wordChips = listOf("这个:zhège", "小区:xiǎoqū", "的:de", "环境:huánjìng", "非常:fēicháng", "好:hǎo", "。:."),
        correctAnswer = "这个,小区,的,环境,非常,好,。",
        illustrationRes = 0,
        audioToSpeak = "这个小区的绿化和治安都非常好。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 附近 有 一 个 美丽 的 公园 。",
        targetPinyin = "Xuéxiào fùjìn yǒu yí gè měilì de gōngyuán .",
        targetTranslation = "Di dekat sekolah ada sebuah taman yang indah.",
        correctAnswer = "Xuéxiào fùjìn yǒu yí gè měilì de gōngyuán .\\n学校 附近 有 一 个 美丽 的 公园 。",
        options = listOf(
            "Xuéxiào fùjìn yǒu yí gè měilì de gōngyuán .\\n学校 附近 有 一 个 美丽 的 公园 。",
            "Yīyuàn fùjìn yǒu yí gè gānjìng de yàodiàn .\\n医院 附近 有 一 个 干净 的 药店 。",
            "Chēzhàn fùjìn yǒu yí gè fánhuá de shāngchǎng .\\n车站 附近 有 一 个 繁华 的 商场 。"
        ),
        audioToSpeak = "学校附近有一个美丽的花园公园。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (小区 -> kompleks perumahan)
    Exercise(
        id = "u36_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s1_p1_opt7_1", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s1_p1_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u36_s1_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s1_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kompleks perumahan -> xiǎoqū)
    Exercise(
        id = "u36_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kompleks perumahan",
        sentenceWithBlank = "小区 (________)",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        correctAnswer = "xiaoqu",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "小区"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia tinggal di kompleks baru.)
    Exercise(
        id = "u36_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tinggal di dalam sebuah kompleks baru.",
        targetHanzi = "他 住 在 一 个 新 小区 里 。",
        targetPinyin = "Tā zhù zài yí gè xīn xiǎoqū lǐ .",
        wordChips = listOf("他:tā", "住:zhù", "在:zài", "一:yí", "个:gè", "新:xīn", "小区:xiǎoqū", "里:lǐ", "。:."),
        correctAnswer = "他,住,在,一,个,新,小区,里,。",
        audioToSpeak = "他住在一个新小区里。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Dekat & Kompleks)
    Exercise(
        id = "u36_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s1_p1_m10_1", "附近", "fùjìn", "dekat / sekitar"),
            MatchPairItem("u36_s1_p1_m2", "小区", "xiǎoqū", "kompleks perumahan"),
            MatchPairItem("u36_s1_p1_m3", "学校", "xuéxiào", "sekolah"),
            MatchPairItem("u36_s1_p1_m4", "美丽", "měilì", "indah / asri")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (楼梯 -> tangga)
    Exercise(
        id = "u36_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "楼梯",
        targetPinyin = "lóutī",
        targetTranslation = "tangga",
        correctAnswer = "tangga",
        audioToSpeak = "楼梯",
        pictureOptions = listOf(
            PictureOption("u36_s1_p2_opt1", "tangga", "", R.drawable.ic_work_office_building, true),
            PictureOption("u36_s1_p2_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s1_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s1_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Untuk olahraga dia naik tangga.)
    Exercise(
        id = "u36_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi berolahraga badan, dia berjalan lewat tangga.",
        targetHanzi = "为了 锻炼 身体 ， 他 走 楼梯 。",
        targetPinyin = "Wèile duànliàn shēntǐ , tā zǒu lóutī .",
        wordChips = listOf("为了:wèile", "锻炼:duànliàn", "身体:shēntǐ", "，:,", "他:tā", "走:zǒu", "楼梯:lóutī", "。:."),
        correctAnswer = "为了,锻炼,身体,，,他,走,楼梯,。",
        audioToSpeak = "为了锻炼身体，他走楼梯。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tangga & Lift)
    Exercise(
        id = "u36_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s1_p2_m1", "楼梯", "lóutī", "tangga"),
            MatchPairItem("u36_s1_p2_m2", "电梯", "diàntī", "lift / elevator"),
            MatchPairItem("u36_s1_p2_m3", "身体", "shēntǐ", "badan / tubuh"),
            MatchPairItem("u36_s1_p2_m4", "等候", "děnghòu", "menunggu")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tangga -> lóutī)
    Exercise(
        id = "u36_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tangga",
        sentenceWithBlank = "楼梯 (________)",
        targetHanzi = "楼梯",
        targetPinyin = "lóutī",
        correctAnswer = "louti",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "楼梯"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong semua orang berdiri di samping lift menunggu.",
        targetHanzi = "请 大家 站在 电梯 旁边 等候 。",
        targetPinyin = "Qǐng dàjiā zhànzài diàntī pángbiān děnghòu .",
        wordChips = listOf("请:qǐng", "大家:dàjiā", "站在:zhànzài", "电梯:diàntī", "旁边:pángbiān", "等候:děnghòu", "。:."),
        correctAnswer = "请,大家,站在,电梯,旁边,等候,。",
        illustrationRes = 0,
        audioToSpeak = "请大家站在电梯门旁边耐心等候。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电梯 坏 了 ， 我们 走 楼梯 吧 。",
        targetPinyin = "Diàntī huài le , wǒmen zǒu lóutī ba .",
        targetTranslation = "Lift rusak, ayo kita jalan lewat tangga saja.",
        correctAnswer = "Diàntī huài le , wǒmen zǒu lóutī ba .\\n电梯 坏 了 ， 我们 走 楼梯 吧 。",
        options = listOf(
            "Diàntī huài le , wǒmen zǒu lóutī ba .\\n电梯 坏 了 ， 我们 走 楼梯 吧 。",
            "Qìchē huài le , wǒmen zuò dìtiě ba .\\n汽车 坏 了 ， 我们 坐 地铁 吧 。",
            "Ménsuǒ huài le , wǒmen jiào shīfu ba .\\n门锁 坏 了 ， 我们 叫 师傅 吧 。"
        ),
        audioToSpeak = "电梯坏了，我们走楼梯吧。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (电梯 -> lift / elevator)
    Exercise(
        id = "u36_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电梯",
        targetPinyin = "diàntī",
        targetTranslation = "lift / elevator",
        correctAnswer = "lift / elevator",
        audioToSpeak = "电梯",
        pictureOptions = listOf(
            PictureOption("u36_s1_p2_opt7_1", "lift / elevator", "", R.drawable.ic_work_office_building, true),
            PictureOption("u36_s1_p2_opt7_2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s1_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s1_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (lift -> diàntī)
    Exercise(
        id = "u36_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lift / elevator",
        sentenceWithBlank = "电梯 (________)",
        targetHanzi = "电梯",
        targetPinyin = "diàntī",
        correctAnswer = "dianti",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "电梯"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Lift gedung ini sangat cepat.)
    Exercise(
        id = "u36_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lift gedung ini bergerak sangat cepat.",
        targetHanzi = "这 座 楼 的 电梯 非常 快 。",
        targetPinyin = "Zhè zuò lóu de diàntī fēicháng kuài .",
        wordChips = listOf("这:zhè", "座:zuò", "楼:lóu", "的:de", "电梯:diàntī", "非常:fēicháng", "快:kuài", "。:."),
        correctAnswer = "这,座,楼,的,电梯,非常,快,。",
        audioToSpeak = "这座楼的电梯非常快。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tangga & Lift)
    Exercise(
        id = "u36_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s1_p2_m10_1", "楼梯", "lóutī", "tangga"),
            MatchPairItem("u36_s1_p2_m10_2", "电梯", "diàntī", "lift"),
            MatchPairItem("u36_s1_p2_m3", "大楼", "dàlóu", "gedung besar"),
            MatchPairItem("u36_s1_p2_m4", "非常快", "fēicháng kuài", "sangat cepat")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Tingkat Lantai & Suasana Hunian (层, 安全, 安静, 环境)
# =========================================================================
k2_p1_q4 = make_keys("ceng")
k2_p1_q8 = make_keys("anquan")
k2_p2_q4 = make_keys("anjing")
k2_p2_q8 = make_keys("huanjing")

check_tokens("我们 的 办公室 在 第 八 层 。", "Wǒmen de bàngōngshì zài dì bā céng .")
check_tokens("过 马路 一定 要 注意 交通 安全 。", "Guò mǎlù yídìng yào zhùyì jiāotōng ānquán .")
check_tokens("住 在 这 个 楼层 非常 安全 。", "Zhù zài zhè gè lóucéng fēicháng ānquán .")
check_tokens("住 在 那 个 小区 非常 方便 。", "Zhù zài nà gè xiǎoqū fēicháng fāngbiàn .")
check_tokens("走 在 这 条 街道 非常 热闹 。", "Zǒu zài zhè tiáo jiēdào fēicháng rènao .")
check_tokens("我家 住 在 这 栋 楼 的 三 层 。", "Wǒjiā zhù zài zhè dòng lóu de sān céng .")

check_tokens("图书馆 里 很 安静 ， 适合 看书 。", "Túshūguǎn lǐ hěn ānjìng , shìhé kànshū .")
check_tokens("这里 的 生活 环境 非常 优美 宜人 。", "Zhèlǐ de shēnghuó huánjìng fēicháng yōuměi yírén .")
check_tokens("这 间 房间 很 安静 ， 睡 得 好 。", "Zhè jiān fángjiān hěn ānjìng , shuì de hǎo .")
check_tokens("那 个 教室 很 明亮 ， 学 得 好 。", "Nà gè jiàoshì hěn míngliàng , xué de hǎo .")
check_tokens("这 所 医院 很 干净 ， 治 得 好 。", "Zhè suǒ yīyuàn hěn gānjìng , zhì de hǎo .")
check_tokens("我们 要 保护 校园 的 卫生 环境 。", "Wǒmen yào bǎohù xiàoyuán de wèishēng huánjìng .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (层 -> lantai / tingkat)
    Exercise(
        id = "u36_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "层",
        targetPinyin = "céng",
        targetTranslation = "lantai / tingkat",
        correctAnswer = "lantai / tingkat",
        audioToSpeak = "层",
        pictureOptions = listOf(
            PictureOption("u36_s2_p1_opt1", "lantai / tingkat", "", R.drawable.ic_work_office_building, true),
            PictureOption("u36_s2_p1_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s2_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s2_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kantor kami ada di lantai delapan.)
    Exercise(
        id = "u36_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kantor kami berada di lantai delapan gedung ini.",
        targetHanzi = "我们 的 办公室 在 第 八 层 。",
        targetPinyin = "Wǒmen de bàngōngshì zài dì bā céng .",
        wordChips = listOf("我们:wǒmen", "的:de", "办公室:bàngōngshì", "在:zài", "第:dì", "八:bā", "层:céng", "。:."),
        correctAnswer = "我们,的,办公室,在,第,八,层,。",
        audioToSpeak = "我们的办公室位于这座大楼的第八层。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lantai & Aman)
    Exercise(
        id = "u36_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s2_p1_m1", "层", "céng", "lantai / tingkat"),
            MatchPairItem("u36_s2_p1_m2", "安全", "ānquán", "aman / selamat"),
            MatchPairItem("u36_s2_p1_m3", "办公室", "bàngōngshì", "kantor"),
            MatchPairItem("u36_s2_p1_m4", "马路", "mǎlù", "jalan raya")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (lantai -> céng)
    Exercise(
        id = "u36_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lantai / tingkat",
        sentenceWithBlank = "层 (________)",
        targetHanzi = "层",
        targetPinyin = "céng",
        correctAnswer = "ceng",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "层"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyeberang jalan harus memperhatikan keselamatan.",
        targetHanzi = "过 马路 一定 要 注意 交通 安全 。",
        targetPinyin = "Guò mǎlù yídìng yào zhùyì jiāotōng ānquán .",
        wordChips = listOf("过:guò", "马路:mǎlù", "一定:yídìng", "要:yào", "注意:zhùyì", "交通:jiāotōng", "安全:ānquán", "。:."),
        correctAnswer = "过,马路,一定,要,注意,交通,安全,。",
        illustrationRes = 0,
        audioToSpeak = "过马路的时候一定要注意交通安全。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "住 在 这 个 楼层 非常 安全 。",
        targetPinyin = "Zhù zài zhè gè lóucéng fēicháng ānquán .",
        targetTranslation = "Tinggal di lantai ini sangat aman.",
        correctAnswer = "Zhù zài zhè gè lóucéng fēicháng ānquán .\\n住 在 这 个 楼层 非常 安全 。",
        options = listOf(
            "Zhù zài zhè gè lóucéng fēicháng ānquán .\\n住 在 这 个 楼层 非常 安全 。",
            "Zhù zài nà gè xiǎoqū fēicháng fāngbiàn .\\n住 在 那 个 小区 非常 方便 。",
            "Zǒu zài zhè tiáo jiēdào fēicháng rènao .\\n走 在 这 条 街道 非常 热闹 。"
        ),
        audioToSpeak = "住在这个楼层非常安全。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (安全 -> aman / keselamatan)
    Exercise(
        id = "u36_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安全",
        targetPinyin = "ānquán",
        targetTranslation = "aman / keselamatan",
        correctAnswer = "aman / keselamatan",
        audioToSpeak = "安全",
        pictureOptions = listOf(
            PictureOption("u36_s2_p1_opt7_1", "aman / keselamatan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s2_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s2_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u36_s2_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (aman -> ānquán)
    Exercise(
        id = "u36_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aman / keselamatan",
        sentenceWithBlank = "安全 (________)",
        targetHanzi = "安全",
        targetPinyin = "ānquán",
        correctAnswer = "anquan",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "安全"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Keluarga kami tinggal di lantai tiga.)
    Exercise(
        id = "u36_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluarga kami tinggal di lantai tiga gedung ini.",
        targetHanzi = "我家 住 在 这 栋 楼 的 三 层 。",
        targetPinyin = "Wǒjiā zhù zài zhè dòng lóu de sān céng .",
        wordChips = listOf("我家:wǒjiā", "住:zhù", "在:zài", "这:zhè", "栋:dòng", "楼:lóu", "的:de", "三:sān", "层:céng", "。:."),
        correctAnswer = "我家,住,在,这,栋,楼,的,三,层,。",
        audioToSpeak = "我家住在这一栋楼的三层。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lantai & Aman)
    Exercise(
        id = "u36_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s2_p1_m10_1", "层", "céng", "lantai / tingkat"),
            MatchPairItem("u36_s2_p1_m2", "安全", "ānquán", "aman"),
            MatchPairItem("u36_s2_p1_m3", "注意", "zhùyì", "memperhatikan"),
            MatchPairItem("u36_s2_p1_m4", "交通", "jiāotōng", "lalu lintas")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (安静 -> tenang / sunyi)
    Exercise(
        id = "u36_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安静",
        targetPinyin = "ānjìng",
        targetTranslation = "tenang / sunyi",
        correctAnswer = "tenang / sunyi",
        audioToSpeak = "安静",
        pictureOptions = listOf(
            PictureOption("u36_s2_p2_opt1", "tenang / sunyi", "", R.drawable.art_person_murid, true),
            PictureOption("u36_s2_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u36_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di perpustakaan tenang untuk baca buku.)
    Exercise(
        id = "u36_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam perpustakaan sangat tenang, cocok untuk membaca.",
        targetHanzi = "图书馆 里 很 安静 ， 适合 看书 。",
        targetPinyin = "Túshūguǎn lǐ hěn ānjìng , shìhé kànshū .",
        wordChips = listOf("图书馆:túshūguǎn", "里:lǐ", "很:hěn", "安静:ānjìng", "，:,", "适合:shìhé", "看书:kànshū", "。:."),
        correctAnswer = "图书馆,里,很,安静,，,适合,看书,。",
        audioToSpeak = "图书馆里非常安静，适合专心看书。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tenang & Lingkungan)
    Exercise(
        id = "u36_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s2_p2_m1", "安静", "ānjìng", "tenang / sunyi"),
            MatchPairItem("u36_s2_p2_m2", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u36_s2_p2_m3", "图书馆", "túshūguǎn", "perpustakaan"),
            MatchPairItem("u36_s2_p2_m4", "优美", "yōuměi", "indah asri")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tenang -> ānjìng)
    Exercise(
        id = "u36_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang / sunyi",
        sentenceWithBlank = "安静 (________)",
        targetHanzi = "安静",
        targetPinyin = "ānjìng",
        correctAnswer = "anjing",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "安静"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lingkungan hidup di sini sangat indah dan asri.",
        targetHanzi = "这里 的 生活 环境 非常 优美 宜人 。",
        targetPinyin = "Zhèlǐ de shēnghuó huánjìng fēicháng yōuměi yírén .",
        wordChips = listOf("这里:zhèlǐ", "的:de", "生活:shēnghuó", "环境:huánjìng", "非常:fēicháng", "优美:yōuměi", "宜人:yírén", "。:."),
        correctAnswer = "这里,的,生活,环境,非常,优美,宜人,。",
        illustrationRes = 0,
        audioToSpeak = "这里的生活环境非常优美宜人。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 间 房间 很 安静 ， 睡 得 好 。",
        targetPinyin = "Zhè jiān fángjiān hěn ānjìng , shuì de hǎo .",
        targetTranslation = "Kamar ini sangat tenang, tidurnya nyenyak.",
        correctAnswer = "Zhè jiān fángjiān hěn ānjìng , shuì de hǎo .\\n这 间 房间 很 安静 ， 睡 得 好 。",
        options = listOf(
            "Zhè jiān fángjiān hěn ānjìng , shuì de hǎo .\\n这 间 房间 很 安静 ， 睡 得 好 。",
            "Nà gè jiàoshì hěn míngliàng , xué de hǎo .\\n那 个 教室 很 明亮 ， 学 得 好 。",
            "Zhè suǒ yīyuàn hěn gānjìng , zhì de hǎo .\\n这 所 医院 很 干净 ， 治 得 好 。"
        ),
        audioToSpeak = "这间房间很安静，睡得好。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (环境 -> lingkungan)
    Exercise(
        id = "u36_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环境",
        targetPinyin = "huánjìng",
        targetTranslation = "lingkungan",
        correctAnswer = "lingkungan",
        audioToSpeak = "环境",
        pictureOptions = listOf(
            PictureOption("u36_s2_p2_opt7_1", "lingkungan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s2_p2_opt7_2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s2_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s2_p2_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (lingkungan -> huánjìng)
    Exercise(
        id = "u36_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lingkungan",
        sentenceWithBlank = "环境 (________)",
        targetHanzi = "环境",
        targetPinyin = "huánjìng",
        correctAnswer = "huanjing",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "环境"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kita harus melindungi lingkungan kampus.)
    Exercise(
        id = "u36_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menjaga lingkungan kebersihan kampus.",
        targetHanzi = "我们 要 保护 校园 的 卫生 环境 。",
        targetPinyin = "Wǒmen yào bǎohù xiàoyuán de wèishēng huánjìng .",
        wordChips = listOf("我们:wǒmen", "要:yào", "保护:bǎohù", "校园:xiàoyuán", "的:de", "卫生:wèishēng", "环境:huánjìng", "。:."),
        correctAnswer = "我们,要,保护,校园,的,卫生,环境,。",
        audioToSpeak = "我们要保护校园的卫生环境。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tenang & Lingkungan)
    Exercise(
        id = "u36_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s2_p2_m10_1", "安静", "ānjìng", "tenang"),
            MatchPairItem("u36_s2_p2_m10_2", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u36_s2_p2_m3", "保护", "bǎohù", "melindungi"),
            MatchPairItem("u36_s2_p2_m4", "校园", "xiàoyuán", "kampus")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Penunjuk Lokasi & Ruang Terbuka Hijau (地方, 地点, 园, 花园)
# =========================================================================
k3_p1_q4 = make_keys("difang")
k3_p1_q8 = make_keys("didian")
k3_p2_q4 = make_keys("yuan")
k3_p2_q8 = make_keys("huayuan")

check_tokens("中国 是 一 个 美丽 的 地方 。", "Zhōngguó shì yí gè měilì de dìfang .")
check_tokens("明天 开会 的 地点 在 会议室 。", "Míngtiān kāihuì de dìdiǎn zài huìyìshì .")
check_tokens("这 个 地方 非常 安静 和 干净 。", "Zhè gè dìfang fēicháng ānjìng hé gānjìng .")
check_tokens("那 个 城市 非常 繁华 和 现代 。", "Nà gè chéngshì fēicháng fánhuá hé xiàndài .")
check_tokens("这 家 酒店 非常 豪华 和 舒适 。", "Zhè jiā jiǔdiàn fēicháng háohuá hé shūshì .")
check_tokens("出发 的 地点 设 在 学校 门口 。", "Chūfā de dìdiǎn shè zài xuéxiào ménkǒu .")

check_tokens("爷爷 在 楼下 的 花园 种花 。", "Yéye zài lóuxià de huāyuán zhònghuā .")
check_tokens("春天 到 了 ， 果园 的 树 开花 了 。", "Chūntiān dào le , guǒyuán de shù kāihuā le .")
check_tokens("小区 花园 里 的 花 开 得 很 好看 。", "Xiǎoqū huāyuán lǐ de huā kāi de hěn hǎokàn .")
check_tokens("公园 草地 上 的 草 长 得 很 茂盛 。", "Gōngyuán cǎodì shang de cǎo zhǎng de hěn màoshèng .")
check_tokens("河边 柳树 上 的 鸟 叫 得 很 动听 。", "Hébiān liǔshù shang de niǎo jiào de hěn dòngtīng .")
check_tokens("美丽 的 花园 里 有 很 多 蝴蝶 。", "Měilì de huāyuán lǐ yǒu hěn duō húdié .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (地方 -> tempat)
    Exercise(
        id = "u36_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地方",
        targetPinyin = "dìfang",
        targetTranslation = "tempat",
        correctAnswer = "tempat",
        audioToSpeak = "地方",
        pictureOptions = listOf(
            PictureOption("u36_s3_p1_opt1", "tempat", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s3_p1_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s3_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u36_s3_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Tiongkok adalah tempat yang indah.)
    Exercise(
        id = "u36_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiongkok adalah sebuah tempat yang indah.",
        targetHanzi = "中国 是 一 个 美丽 的 地方 。",
        targetPinyin = "Zhōngguó shì yí gè měilì de dìfang .",
        wordChips = listOf("中国:Zhōngguó", "是:shì", "一:yí", "个:gè", "美丽:měilì", "的:de", "地方:dìfang", "。:."),
        correctAnswer = "中国,是,一,个,美丽,的,地方,。",
        audioToSpeak = "中国是一个历史悠久又美丽的地方。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tempat & Titik Lokasi)
    Exercise(
        id = "u36_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s3_p1_m1", "地方", "dìfang", "tempat / lokasi"),
            MatchPairItem("u36_s3_p1_m2", "地点", "dìdiǎn", "titik lokasi"),
            MatchPairItem("u36_s3_p1_m3", "中国", "Zhōngguó", "Tiongkok"),
            MatchPairItem("u36_s3_p1_m4", "开会", "kāihuì", "rapat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tempat -> dìfang)
    Exercise(
        id = "u36_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat",
        sentenceWithBlank = "地方 (________)",
        targetHanzi = "地方",
        targetPinyin = "dìfang",
        correctAnswer = "difang",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "地方"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Titik lokasi rapat besok ada di ruang rapat.",
        targetHanzi = "明天 开会 的 地点 在 会议室 。",
        targetPinyin = "Míngtiān kāihuì de dìdiǎn zài huìyìshì .",
        wordChips = listOf("明天:míngtiān", "开会:kāihuì", "的:de", "地点:dìdiǎn", "在:zài", "会议室:huìyìshì", "。:."),
        correctAnswer = "明天,开会,的,地点,在,会议室,。",
        illustrationRes = 0,
        audioToSpeak = "明天上午开会的地点设在三楼会议室。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 地方 非常 安静 和 干净 。",
        targetPinyin = "Zhè gè dìfang fēicháng ānjìng hé gānjìng .",
        targetTranslation = "Tempat ini sangat tenang dan bersih.",
        correctAnswer = "Zhè gè dìfang fēicháng ānjìng hé gānjìng .\\n这 个 地方 非常 安静 和 干净 。",
        options = listOf(
            "Zhè gè dìfang fēicháng ānjìng hé gānjìng .\\n这 个 地方 非常 安静 和 干净 。",
            "Nà gè chéngshì fēicháng fánhuá hé xiàndài .\\n那 个 城市 非常 繁华 和 现代 。",
            "Zhè jiā jiǔdiàn fēicháng háohuá hé shūshì .\\n这 家 酒店 非常 豪华 和 舒适 。"
        ),
        audioToSpeak = "这个地方非常安静和干净。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (地点 -> titik lokasi)
    Exercise(
        id = "u36_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地点",
        targetPinyin = "dìdiǎn",
        targetTranslation = "titik lokasi",
        correctAnswer = "titik lokasi",
        audioToSpeak = "地点",
        pictureOptions = listOf(
            PictureOption("u36_s3_p1_opt7_1", "titik lokasi", "", R.drawable.ic_work_office_building, true),
            PictureOption("u36_s3_p1_opt7_2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s3_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s3_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (lokasi -> dìdiǎn)
    Exercise(
        id = "u36_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "titik lokasi",
        sentenceWithBlank = "地点 (________)",
        targetHanzi = "地点",
        targetPinyin = "dìdiǎn",
        correctAnswer = "didian",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "地点"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Titik berangkat di depan gerbang sekolah.)
    Exercise(
        id = "u36_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Titik lokasi berangkat ditetapkan di depan gerbang sekolah.",
        targetHanzi = "出发 的 地点 设 在 学校 门口 。",
        targetPinyin = "Chūfā de dìdiǎn shè zài xuéxiào ménkǒu .",
        wordChips = listOf("出发:chūfā", "的:de", "地点:dìdiǎn", "设:shè", "在:zài", "学校:xuéxiào", "门口:ménkǒu", "。:."),
        correctAnswer = "出发,的,地点,设,在,学校,门口,。",
        audioToSpeak = "出发的地点设在学校门口。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tempat & Lokasi)
    Exercise(
        id = "u36_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s3_p1_m10_1", "地方", "dìfang", "tempat"),
            MatchPairItem("u36_s3_p1_m10_2", "地点", "dìdiǎn", "titik lokasi"),
            MatchPairItem("u36_s3_p1_m3", "会议室", "huìyìshì", "ruang rapat"),
            MatchPairItem("u36_s3_p1_m4", "出发", "chūfā", "berangkat")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (花园 -> taman bunga)
    Exercise(
        id = "u36_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花园",
        targetPinyin = "huāyuán",
        targetTranslation = "taman bunga",
        correctAnswer = "taman bunga",
        audioToSpeak = "花园",
        pictureOptions = listOf(
            PictureOption("u36_s3_p2_opt1", "taman bunga", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s3_p2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s3_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u36_s3_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kakek menanam bunga di taman bawah.)
    Exercise(
        id = "u36_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek menanam bunga di taman bawah lantai.",
        targetHanzi = "爷爷 在 楼下 的 花园 种花 。",
        targetPinyin = "Yéye zài lóuxià de huāyuán zhònghuā .",
        wordChips = listOf("爷爷:yéye", "在:zài", "楼下:lóuxià", "的:de", "花园:huāyuán", "种花:zhònghuā", "。:."),
        correctAnswer = "爷爷,在,楼下,的,花园,种花,。",
        audioToSpeak = "爷爷在楼下的花园里种花。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kebun & Taman Bunga)
    Exercise(
        id = "u36_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s3_p2_m1", "园", "yuán", "taman / kebun"),
            MatchPairItem("u36_s3_p2_m2", "花园", "huāyuán", "taman bunga"),
            MatchPairItem("u36_s3_p2_m3", "果树", "guǒshù", "pohon buah"),
            MatchPairItem("u36_s3_p2_m4", "开花", "kāihuā", "berbunga")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kebun -> yuán)
    Exercise(
        id = "u36_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman / kebun",
        sentenceWithBlank = "园 (________)",
        targetHanzi = "园",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "园"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi tiba, pohon di kebun buah berbunga.",
        targetHanzi = "春天 到 了 ， 果园 的 树 开花 了 。",
        targetPinyin = "Chūntiān dào le , guǒyuán de shù kāihuā le .",
        wordChips = listOf("春天:chūntiān", "到:dào", "了:le", "，:,", "果园:guǒyuán", "的:de", "树:shù", "开花:kāihuā", "了:le", "。:."),
        correctAnswer = "春天,到,了,，,果园,的,树,开花,了,。",
        illustrationRes = 0,
        audioToSpeak = "春天到了，果园的树开花了。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 花园 里 的 花 开 得 很 好看 。",
        targetPinyin = "Xiǎoqū huāyuán lǐ de huā kāi de hěn hǎokàn .",
        targetTranslation = "Bunga di taman kompleks mekar sangat indah.",
        correctAnswer = "Xiǎoqū huāyuán lǐ de huā kāi de hěn hǎokàn .\\n小区 花园 里 的 花 开 得 很 好看 。",
        options = listOf(
            "Xiǎoqū huāyuán lǐ de huā kāi de hěn hǎokàn .\\n小区 花园 里 的 花 开 得 很 好看 。",
            "Gōngyuán cǎodì shang de cǎo zhǎng de hěn màoshèng .\\n公园 草地 上 的 草 长 得 很 茂盛 。",
            "Hébiān liǔshù shang de niǎo jiào de hěn dòngtīng .\\n河边 柳树 上 的 鸟 叫 得 很 动听 。"
        ),
        audioToSpeak = "小区花园里的花开得很好看。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (园 -> kebun / taman)
    Exercise(
        id = "u36_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "园",
        targetPinyin = "yuán",
        targetTranslation = "taman / kebun",
        correctAnswer = "taman / kebun",
        audioToSpeak = "园",
        pictureOptions = listOf(
            PictureOption("u36_s3_p2_opt7_1", "taman / kebun", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s3_p2_opt7_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s3_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s3_p2_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (taman bunga -> huāyuán)
    Exercise(
        id = "u36_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman bunga",
        sentenceWithBlank = "花园 (________)",
        targetHanzi = "花园",
        targetPinyin = "huāyuán",
        correctAnswer = "huayuan",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "花园"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di taman bunga ada banyak kupu-kupu.)
    Exercise(
        id = "u36_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam taman bunga yang indah ada banyak kupu-kupu.",
        targetHanzi = "美丽 的 花园 里 有 很 多 蝴蝶 。",
        targetPinyin = "Měilì de huāyuán lǐ yǒu hěn duō húdié .",
        wordChips = listOf("美丽:měilì", "的:de", "花园:huāyuán", "里:lǐ", "有:yǒu", "很:hěn", "多:duō", "蝴蝶:húdié", "。:."),
        correctAnswer = "美丽,的,花园,里,有,很,多,蝴蝶,。",
        audioToSpeak = "美丽的花园里有许多蝴蝶。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kebun & Taman)
    Exercise(
        id = "u36_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s3_p2_m10_1", "园", "yuán", "taman / kebun"),
            MatchPairItem("u36_s3_p2_m10_2", "花园", "huāyuán", "taman bunga"),
            MatchPairItem("u36_s3_p2_m3", "春天", "chūntiān", "musim semi"),
            MatchPairItem("u36_s3_p2_m4", "楼下", "lóuxià", "lantai bawah")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Taman Kota & Lanskap Pepohonan (公园, 草, 草地, 树)
# =========================================================================
k4_p1_q4 = make_keys("gongyuan")
k4_p1_q8 = make_keys("cao")
k4_p2_q4 = make_keys("caodi")
k4_p2_q8 = make_keys("shu")

check_tokens("周末 父母 带 孩子 去 公园 玩耍 。", "Zhōumò fùmǔ dài háizi qù gōngyuán wánshuǎ .")
check_tokens("春天 刚刚 到了 ， 绿 草 长 出来 了 。", "Chūntiān gānggāng dàole , lǜ cǎo zhǎng chūlái le .")
check_tokens("我家 附近 的 公园 又 大 又 美 。", "Wǒjiā fùjìn de gōngyuán yòu dà yòu měi .")
check_tokens("学校 旁边 的 花园 又 绿 又 净 。", "Xuéxiào pángbiān de huāyuán yòu lǜ yòu jìng .")
check_tokens("小区 里面 的 草坪 又 软 又 密 。", "Xiǎoqū lǐmiàn de cǎopíng yòu ruǎn yòu mì .")
check_tokens("请 大家 不要 踩 踏 路边 的 小 草 。", "Qǐng dàjiā búyào cǎi tà lùbiān de xiǎo cǎo .")

check_tokens("孩子 们 在 草地 上 快乐 奔跑 。", "Háizi men zài cǎodì shang kuàilè bēnpǎo .")
check_tokens("马路 两边 种 满 了 高大 的 树 。", "Mǎlù liǎngbiān zhòng mǎn le gāodà de shù .")
check_tokens("小 鸟 在 绿 树 上 欢快 唱歌 。", "Xiǎo niǎo zài lǜ shù shang huānkuài chànggē .")
check_tokens("松 鼠 在 大 树 间 自由 跳跃 。", "Sōng shǔ zài dà shù jiān zìyóu tiàoyuè .")
check_tokens("猴 子 在 树 枝 头 欢快 玩闹 。", "Hóu zi zài shù zhī tóu huānkuài wánnào .")
check_tokens("夏天 坐 在 大 树 下 很 凉快 。", "Xiàtiān zuò zài dà shù xià hěn liángkuai .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (公园 -> taman kota)
    Exercise(
        id = "u36_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公园",
        targetPinyin = "gōngyuán",
        targetTranslation = "taman kota",
        correctAnswer = "taman kota",
        audioToSpeak = "公园",
        pictureOptions = listOf(
            PictureOption("u36_s4_p1_opt1", "taman kota", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s4_p1_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s4_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s4_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Orang tua bawa anak ke taman.)
    Exercise(
        id = "u36_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan orang tua membawa anak ke taman bermain.",
        targetHanzi = "周末 父母 带 孩子 去 公园 玩耍 。",
        targetPinyin = "Zhōumò fùmǔ dài háizi qù gōngyuán wánshuǎ .",
        wordChips = listOf("周末:zhōumò", "父母:fùmǔ", "带:dài", "孩子:háizi", "去:qù", "公园:gōngyuán", "玩耍:wánshuǎ", "。:."),
        correctAnswer = "周末,父母,带,孩子,去,公园,玩耍,。",
        audioToSpeak = "周末有很多父母带着孩子在公园里玩耍。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Taman & Rumput)
    Exercise(
        id = "u36_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s4_p1_m1", "公园", "gōngyuán", "taman kota"),
            MatchPairItem("u36_s4_p1_m2", "草", "cǎo", "rumput"),
            MatchPairItem("u36_s4_p1_m3", "绿色", "lǜsè", "warna hijau"),
            MatchPairItem("u36_s4_p1_m4", "玩耍", "wánshuǎ", "bermain")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (taman -> gōngyuán)
    Exercise(
        id = "u36_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman kota",
        sentenceWithBlank = "公园 (________)",
        targetHanzi = "公园",
        targetPinyin = "gōngyuán",
        correctAnswer = "gongyuan",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "公园"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi tiba, rumput hijau tumbuh keluar.",
        targetHanzi = "春天 刚刚 到了 ， 绿 草 长 出来 了 。",
        targetPinyin = "Chūntiān gānggāng dàole , lǜ cǎo zhǎng chūlái le .",
        wordChips = listOf("春天:chūntiān", "刚刚:gānggāng", "到了:dàole", "，:,", "绿:lǜ", "草:cǎo", "长:zhǎng", "出来:chūlái", "了:le", "。:."),
        correctAnswer = "春天,刚刚,到了,，,绿,草,长,出来,了,。",
        illustrationRes = 0,
        audioToSpeak = "春天刚刚到来，嫩绿的细草钻出了地面。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我家 附近 的 公园 又 大 又 美 。",
        targetPinyin = "Wǒjiā fùjìn de gōngyuán yòu dà yòu měi .",
        targetTranslation = "Taman di dekat rumah kami luas dan indah.",
        correctAnswer = "Wǒjiā fùjìn de gōngyuán yòu dà yòu měi .\\n我家 附近 的 公园 又 大 又 美 。",
        options = listOf(
            "Wǒjiā fùjìn de gōngyuán yòu dà yòu měi .\\n我家 附近 的 公园 又 大 又 美 。",
            "Xuéxiào pángbiān de huāyuán yòu lǜ yòu jìng .\\n学校 旁边 的 花园 又 绿 又 净 。",
            "Xiǎoqū lǐmiàn de cǎopíng yòu ruǎn yòu mì .\\n小区 里面 的 草坪 又 软 又 密 。"
        ),
        audioToSpeak = "我家附近的花园公园又大又美。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (草 -> rumput)
    Exercise(
        id = "u36_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "草",
        targetPinyin = "cǎo",
        targetTranslation = "rumput",
        correctAnswer = "rumput",
        audioToSpeak = "草",
        pictureOptions = listOf(
            PictureOption("u36_s4_p1_opt7_1", "rumput", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s4_p1_opt7_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s4_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s4_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (rumput -> cǎo)
    Exercise(
        id = "u36_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumput",
        sentenceWithBlank = "草 (________)",
        targetHanzi = "草",
        targetPinyin = "cǎo",
        correctAnswer = "cao",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "草"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Jangan menginjak rumput kecil tepi jalan.)
    Exercise(
        id = "u36_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong jangan menginjak rumput kecil di pinggir jalan.",
        targetHanzi = "请 大家 不要 踩 踏 路边 的 小 草 。",
        targetPinyin = "Qǐng dàjiā búyào cǎi tà lùbiān de xiǎo cǎo .",
        wordChips = listOf("请:qǐng", "大家:dàjiā", "不要:búyào", "踩:cǎi", "踏:tà", "路边:lùbiān", "的:de", "小:xiǎo", "草:cǎo", "。:."),
        correctAnswer = "请,大家,不要,踩,踏,路边,的,小,草,。",
        audioToSpeak = "请大家不要踩踏路边的小草。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Taman & Rumput)
    Exercise(
        id = "u36_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s4_p1_m10_1", "公园", "gōngyuán", "taman umum"),
            MatchPairItem("u36_s4_p1_m10_2", "草", "cǎo", "rumput"),
            MatchPairItem("u36_s4_p1_m3", "长出来", "zhǎng chūlái", "tumbuh keluar"),
            MatchPairItem("u36_s4_p1_m4", "路边", "lùbiān", "pinggir jalan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (草地 -> padang rumput)
    Exercise(
        id = "u36_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "草地",
        targetPinyin = "cǎodì",
        targetTranslation = "padang rumput",
        correctAnswer = "padang rumput",
        audioToSpeak = "草地",
        pictureOptions = listOf(
            PictureOption("u36_s4_p2_opt1", "padang rumput", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s4_p2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u36_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u36_s4_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Anak-anak berlari di padang rumput.)
    Exercise(
        id = "u36_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak-anak berlari gembira di atas padang rumput.",
        targetHanzi = "孩子 们 在 草地 上 快乐 奔跑 。",
        targetPinyin = "Háizi men zài cǎodì shang kuàilè bēnpǎo .",
        wordChips = listOf("孩子:háizi", "们:men", "在:zài", "草地:cǎodì", "上:shang", "快乐:kuàilè", "奔跑:bēnpǎo", "。:."),
        correctAnswer = "孩子,们,在,草地,上,快乐,奔跑,。",
        audioToSpeak = "孩子们在开阔平坦的草地上欢快地奔跑。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Padang Rumput & Pohon)
    Exercise(
        id = "u36_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s4_p2_m1", "草地", "cǎodì", "padang rumput"),
            MatchPairItem("u36_s4_p2_m2", "树", "shù", "pohon"),
            MatchPairItem("u36_s4_p2_m3", "高大", "gāodà", "tinggi besar"),
            MatchPairItem("u36_s4_p2_m4", "奔跑", "bēnpǎo", "berlari kencang")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (padang rumput -> cǎodì)
    Exercise(
        id = "u36_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "padang rumput",
        sentenceWithBlank = "草地 (________)",
        targetHanzi = "草地",
        targetPinyin = "cǎodì",
        correctAnswer = "caodi",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "草地"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua sisi jalan ditanami pohon yang tinggi besar.",
        targetHanzi = "马路 两边 种 满 了 高大 的 树 。",
        targetPinyin = "Mǎlù liǎngbiān zhòng mǎn le gāodà de shù .",
        wordChips = listOf("马路:mǎlù", "两边:liǎngbiān", "种:zhòng", "满:mǎn", "了:le", "高大:gāodà", "的:de", "树:shù", "。:."),
        correctAnswer = "马路,两边,种,满,了,高大,的,树,。",
        illustrationRes = 0,
        audioToSpeak = "马路两旁种满了高大葱绿的树木。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 鸟 在 绿 树 上 欢快 唱歌 。",
        targetPinyin = "Xiǎo niǎo zài lǜ shù shang huānkuài chànggē .",
        targetTranslation = "Burung berkicau gembira di atas pohon hijau.",
        correctAnswer = "Xiǎo niǎo zài lǜ shù shang huānkuài chànggē .\\n小 鸟 在 绿 树 上 欢快 唱歌 。",
        options = listOf(
            "Xiǎo niǎo zài lǜ shù shang huānkuài chànggē .\\n小 鸟 在 绿 树 上 欢快 唱歌 。",
            "Sōng shǔ zài dà shù jiān zìyóu tiàoyuè .\\n松 鼠 在 大 树 间 自由 跳跃 。",
            "Hóu zi zài shù zhī tóu huānkuài wánnào .\\n猴 子 在 树 枝 头 欢快 玩闹 。"
        ),
        audioToSpeak = "小鸟在绿树上欢快唱歌。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (树 -> pohon)
    Exercise(
        id = "u36_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "树",
        targetPinyin = "shù",
        targetTranslation = "pohon",
        correctAnswer = "pohon",
        audioToSpeak = "树",
        pictureOptions = listOf(
            PictureOption("u36_s4_p2_opt7_1", "pohon", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u36_s4_p2_opt7_2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s4_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (pohon -> shù)
    Exercise(
        id = "u36_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pohon",
        sentenceWithBlank = "树 (________)",
        targetHanzi = "树",
        targetPinyin = "shù",
        correctAnswer = "shu",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "树"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Musim panas duduk di bawah pohon sejuk.)
    Exercise(
        id = "u36_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim panas duduk di bawah pohon besar sangat sejuk.",
        targetHanzi = "夏天 坐 在 大 树 下 很 凉快 。",
        targetPinyin = "Xiàtiān zuò zài dà shù xià hěn liángkuai .",
        wordChips = listOf("夏天:xiàtiān", "坐:zuò", "在:zài", "大:dà", "树:shù", "下:xià", "很:hěn", "凉快:liángkuai", "。:."),
        correctAnswer = "夏天,坐,在,大,树,下,很,凉快,。",
        audioToSpeak = "夏天坐在大树下很凉快。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Padang Rumput & Pohon)
    Exercise(
        id = "u36_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s4_p2_m10_1", "草地", "cǎodì", "padang rumput"),
            MatchPairItem("u36_s4_p2_m10_2", "树", "shù", "pohon"),
            MatchPairItem("u36_s4_p2_m3", "凉快", "liángkuai", "sejuk / adem"),
            MatchPairItem("u36_s4_p2_m4", "马路", "mǎlù", "jalan raya")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Urusan Administrasi, Kehati-hatian & Evaluasi Bab 36 (办, 办法, 丢, 小心)
# =========================================================================
k5_p1_q4 = make_keys("ban")
k5_p1_q8 = make_keys("banfa")
k5_p2_q4 = make_keys("diu")
k5_p2_q8 = make_keys("xiaoxin")

check_tokens("今天 下午 我 去 银行 办 卡 。", "Jīntiān xiàwǔ wǒ qù yínháng bàn kǎ .")
check_tokens("大家 坐 在 一起 商量 好 办法 。", "Dàjiā zuò zài yìqǐ shāngliang hǎo bànfǎ .")
check_tokens("这 个 难题 已经 找到 了 解决 办法 。", "Zhè gè nántí yǐjīng zhǎodào le jiějué bànfǎ .")
check_tokens("那 个 疑问 已经 找到 了 明白 答案 。", "Nà gè yíwèn yǐjīng zhǎodào le míngbai dá'àn .")
check_tokens("这 道 试题 已经 找到 了 简便 答案 。", "Zhè dào shìtí yǐjīng zhǎodào le jiǎnbiàn dá'àn .")
check_tokens("这个 护照 应该 怎么 去 办 呢 ？", "Zhège hùzhào yīnggāi zěnme qù bàn ne ?")

check_tokens("他 不小心 在 车 上 把 钱包 丢 了 。", "Tā bùxiǎoxīn zài chē shang bǎ qiánbāo diū le .")
check_tokens("雨天 地板 很 滑 ， 走路 要 小心 。", "Yǔtiān dìbǎn hěn huá , zǒulù yào xiǎoxīn .")
check_tokens("小心 一点儿 ， 别 把 杯子 弄 坏 。", "Xiǎoxīn yìdiǎnr , bié bǎ bēizi nòng huài .")
check_tokens("留神 一点儿 ， 别 把 盘子 弄 碎 。", "Liúshén yìdiǎnr , bié bǎ pánzi nòng suì .")
check_tokens("谨慎 一点儿 ， 别 把 碗筷 弄 脏 。", "Jǐnshèn yìdiǎnr , bié bǎ wǎnkuài nòng zāng .")
check_tokens("我家 的 钥匙 丢 了 ， 开 不 了 门 。", "Wǒjiā de yàoshi diū le , kāi bù liǎo mén .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (办 -> mengurus urusan)
    Exercise(
        id = "u36_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办",
        targetPinyin = "bàn",
        targetTranslation = "mengurus",
        correctAnswer = "mengurus",
        audioToSpeak = "办",
        pictureOptions = listOf(
            PictureOption("u36_s5_p1_opt1", "mengurus", "", R.drawable.ic_work_office_building, true),
            PictureOption("u36_s5_p1_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u36_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u36_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Siang ini saya ke bank mengurus kartu.)
    Exercise(
        id = "u36_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siang hari ini saya ke bank mengurus kartu baru.",
        targetHanzi = "今天 下午 我 去 银行 办 卡 。",
        targetPinyin = "Jīntiān xiàwǔ wǒ qù yínháng bàn kǎ .",
        wordChips = listOf("今天:jīntiān", "下午:xiàwǔ", "我:wǒ", "去:qù", "银行:yínháng", "办:bàn", "卡:kǎ", "。:."),
        correctAnswer = "今天,下午,我,去,银行,办,卡,。",
        audioToSpeak = "今天下午我得去银行办一张新的银行卡。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mengurus & Solusi)
    Exercise(
        id = "u36_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s5_p1_m1", "办", "bàn", "mengurus"),
            MatchPairItem("u36_s5_p1_m2", "办法", "bànfǎ", "cara / solusi"),
            MatchPairItem("u36_s5_p1_m3", "银行", "yínháng", "bank"),
            MatchPairItem("u36_s5_p1_m4", "商量", "shāngliang", "berdiskusi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mengurus -> bàn)
    Exercise(
        id = "u36_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurus",
        sentenceWithBlank = "办 (________)",
        targetHanzi = "办",
        targetPinyin = "bàn",
        correctAnswer = "ban",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "办"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang duduk bersama merundingkan solusi yang baik.",
        targetHanzi = "大家 坐 在 一起 商量 好 办法 。",
        targetPinyin = "Dàjiā zuò zài yìqǐ shāngliang hǎo bànfǎ .",
        wordChips = listOf("大家:dàjiā", "坐:zuò", "在:zài", "一起:yìqǐ", "商量:shāngliang", "好:hǎo", "办法:bànfǎ", "。:."),
        correctAnswer = "大家,坐,在,一起,商量,好,办法,。",
        illustrationRes = 0,
        audioToSpeak = "大家坐在一起商量解决难题的好办法。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 难题 已经 找到 了 解决 办法 。",
        targetPinyin = "Zhè gè nántí yǐjīng zhǎodào le jiějué bànfǎ .",
        targetTranslation = "Soal sulit ini sudah ditemukan solusi penyelesaiannya.",
        correctAnswer = "Zhè gè nántí yǐjīng zhǎodào le jiějué bànfǎ .\\n这 个 难题 已经 找到 了 解决 办法 。",
        options = listOf(
            "Zhè gè nántí yǐjīng zhǎodào le jiějué bànfǎ .\\n这 个 难题 已经 找到 了 解决 办法 。",
            "Nà gè yíwèn yǐjīng zhǎodào le míngbai dá'àn .\\n那 个 疑问 已经 找到 了 明白 答案 。",
            "Zhè dào shìtí yǐjīng zhǎodào le jiǎnbiàn dá'àn .\\n这 道 试题 已经 找到 了 简便 答案 。"
        ),
        audioToSpeak = "这个难题已经找到了解决办法。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (办法 -> solusi / cara)
    Exercise(
        id = "u36_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办法",
        targetPinyin = "bànfǎ",
        targetTranslation = "solusi / cara",
        correctAnswer = "solusi / cara",
        audioToSpeak = "办法",
        pictureOptions = listOf(
            PictureOption("u36_s5_p1_opt7_1", "solusi / cara", "", R.drawable.art_person_guru, true),
            PictureOption("u36_s5_p1_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u36_s5_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (solusi -> bànfǎ)
    Exercise(
        id = "u36_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "solusi / cara",
        sentenceWithBlank = "办法 (________)",
        targetHanzi = "办法",
        targetPinyin = "bànfǎ",
        correctAnswer = "banfa",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "办法"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Bagaimana cara mengurus paspor ini?)
    Exercise(
        id = "u36_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paspor ini sebaiknya bagaimana cara mengurusnya ya?",
        targetHanzi = "这个 护照 应该 怎么 去 办 呢 ？",
        targetPinyin = "Zhège hùzhào yīnggāi zěnme qù bàn ne ?",
        wordChips = listOf("这个:zhège", "护照:hùzhào", "应该:yīnggāi", "怎么:zěnme", "去:qù", "办:bàn", "呢:ne", "？:?"),
        correctAnswer = "这个,护照,应该,怎么,去,办,呢,？",
        audioToSpeak = "这个护照应该怎么去办呢？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mengurus & Solusi)
    Exercise(
        id = "u36_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s5_p1_m10_1", "办", "bàn", "mengurus"),
            MatchPairItem("u36_s5_p1_m10_2", "办法", "bànfǎ", "solusi / cara"),
            MatchPairItem("u36_s5_p1_m3", "护照", "hùzhào", "paspor"),
            MatchPairItem("u36_s5_p1_m4", "难题", "nántí", "soal sulit")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (小心 -> hati-hati)
    Exercise(
        id = "u36_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小心",
        targetPinyin = "xiǎoxīn",
        targetTranslation = "hati-hati",
        correctAnswer = "hati-hati",
        audioToSpeak = "小心",
        pictureOptions = listOf(
            PictureOption("u36_s5_p2_opt1", "hati-hati", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s5_p2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u36_s5_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u36_s5_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dia tidak sengaja kehilangan dompet.)
    Exercise(
        id = "u36_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tidak sengaja menghilangkan dompetnya di dalam bus.",
        targetHanzi = "他 不小心 在 车 上 把 钱包 丢 了 。",
        targetPinyin = "Tā bùxiǎoxīn zài chē shang bǎ qiánbāo diū le .",
        wordChips = listOf("他:tā", "不小心:bùxiǎoxīn", "在:zài", "车:chē", "上:shang", "把:bǎ", "钱包:qiánbāo", "丢:diū", "了:le", "。:."),
        correctAnswer = "他,不小心,在,车,上,把,钱包,丢,了,。",
        audioToSpeak = "他不小心在公交车上把自己的钱包弄丢了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Hilang & Hati-hati)
    Exercise(
        id = "u36_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s5_p2_m1", "丢", "diū", "hilang / kehilangan"),
            MatchPairItem("u36_s5_p2_m2", "小心", "xiǎoxīn", "hati-hati"),
            MatchPairItem("u36_s5_p2_m3", "钱包", "qiánbāo", "dompet"),
            MatchPairItem("u36_s5_p2_m4", "湿滑", "shīhuá", "basah licin")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (hilang -> diū)
    Exercise(
        id = "u36_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hilang / kehilangan",
        sentenceWithBlank = "丢 (________)",
        targetHanzi = "丢",
        targetPinyin = "diū",
        correctAnswer = "diu",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "丢"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u36_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat hujan lantai licin, berjalan harus hati-hati.",
        targetHanzi = "雨天 地板 很 滑 ， 走路 要 小心 。",
        targetPinyin = "Yǔtiān dìbǎn hěn huá , zǒulù yào xiǎoxīn .",
        wordChips = listOf("雨天:yǔtiān", "地板:dìbǎn", "很:hěn", "滑:huá", "，:,", "走路:zǒulù", "要:yào", "小心:xiǎoxīn", "。:."),
        correctAnswer = "雨天,地板,很,滑,，,走路,要,小心,。",
        illustrationRes = 0,
        audioToSpeak = "下雨天地板很湿滑，走路一定要多加小心。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u36_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小心 一点儿 ， 别 把 杯子 弄 坏 。",
        targetPinyin = "Xiǎoxīn yìdiǎnr , bié bǎ bēizi nòng huài .",
        targetTranslation = "Hati-hati sedikit, jangan sampai merusak cangkir.",
        correctAnswer = "Xiǎoxīn yìdiǎnr , bié bǎ bēizi nòng huài .\\n小心 一点儿 ， 别 把 杯子 弄 坏 。",
        options = listOf(
            "Xiǎoxīn yìdiǎnr , bié bǎ bēizi nòng huài .\\n小心 一点儿 ， 别 把 杯子 弄 坏 。",
            "Liúshén yìdiǎnr , bié bǎ pánzi nòng suì .\\n留神 一点儿 ， 别 把 盘子 弄 碎 。",
            "Jǐnshèn yìdiǎnr , bié bǎ wǎnkuài nòng zāng .\\n谨慎 一点儿 ， 别 把 碗筷 弄 脏 。"
        ),
        audioToSpeak = "小心一点儿，别把杯子弄坏。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (丢 -> hilang / membuang)
    Exercise(
        id = "u36_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丢",
        targetPinyin = "diū",
        targetTranslation = "hilang / membuang",
        correctAnswer = "hilang / membuang",
        audioToSpeak = "丢",
        pictureOptions = listOf(
            PictureOption("u36_s5_p2_opt7_1", "hilang / membuang", "", R.drawable.ic_cloth_bag, true),
            PictureOption("u36_s5_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u36_s5_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u36_s5_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (hati-hati -> xiǎoxīn)
    Exercise(
        id = "u36_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hati-hati",
        sentenceWithBlank = "小心 (________)",
        targetHanzi = "小心",
        targetPinyin = "xiǎoxīn",
        correctAnswer = "xiaoxin",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "小心"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kunci rumah saya hilang, tidak bisa buka pintu.)
    Exercise(
        id = "u36_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kunci rumah saya hilang, tidak bisa membuka pintu.",
        targetHanzi = "我家 的 钥匙 丢 了 ， 开 不 了 门 。",
        targetPinyin = "Wǒjiā de yàoshi diū le , kāi bù liǎo mén .",
        wordChips = listOf("我家:wǒjiā", "的:de", "钥匙:yàoshi", "丢:diū", "了:le", "，:,", "开:kāi", "不:bù", "了:liǎo", "门:mén", "。:."),
        correctAnswer = "我家,的,钥匙,丢,了,，,开,不,了,门,。",
        audioToSpeak = "我家的钥匙丢了，开不了门。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Gedung & Fasilitas)
    Exercise(
        id = "u36_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s5_p2_m10_1", "附近", "fùjìn", "dekat / sekitar"),
            MatchPairItem("u36_s5_p2_m10_2", "电梯", "diàntī", "lift"),
            MatchPairItem("u36_s5_p2_m3", "公园", "gōngyuán", "taman"),
            MatchPairItem("u36_s5_p2_m4", "小心", "xiǎoxīn", "hati-hati")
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
    file_path = os.path.join(base_dir, f"Bab36Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab36Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab36Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 36 Stage 1 to 5 data files generated successfully!")
