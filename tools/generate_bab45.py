#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 45 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Status Pasien, Rawat Inap & Pemulihan (病人, 住院, 出院, 健康)
# =========================================================================
k1_p1_q4 = make_keys("bingren")
k1_p1_q8 = make_keys("zhuyuan")
k1_p2_q4 = make_keys("chuyuan")
k1_p2_q8 = make_keys("jiankang")

check_tokens("护士 询问 病人 的 身体 状况 。", "Hùshi xúnwèn bìngrén de shēntǐ zhuàngkuàng .")
check_tokens("生病 应该 听 医生 建议 住院 。", "Shēngbìng yīnggāi tīng yīshēng jiànyì zhùyuàn .")
check_tokens("爷爷 正在 医院 接受 住院 治疗 。", "Yéye zhèngzài yīyuàn jiēshòu zhùyuàn zhìliáo .")
check_tokens("奶奶 正在 病房 接受 医生 检查 。", "Nǎinai zhèngzài bìngfáng jiēshòu yīshēng jiǎnchá .")
check_tokens("叔叔 正在 诊所 接受 护士 护理 。", "Shūshu zhèngzài zhěnsuǒ jiēshòu hùshi hùlǐ .")
check_tokens("医生 检查 住院 病人 的 情况 。", "Yīshēng jiǎnchá zhùyuàn bìngrén de qíngkuàng .")

check_tokens("爷爷 今天 终于 康复 出院 了 。", "Yéye jīntiān zhōngyú kāngfù chūyuàn le .")
check_tokens("坚持 锻炼 是 保持 健康 的 秘诀 。", "Jiānchí duànliàn shì bǎochí jiànkāng de mìjué .")
check_tokens("医生 说 他 明天 就 能 出院 。", "Yīshēng shuō tā míngtiān jiù néng chūyuàn .")
check_tokens("护士 说 他 后天 就 能 康复 。", "Hùshi shuō tā hòutiān jiù néng kāngfù .")
check_tokens("专家 说 他 下周 就 能 上班 。", "Zhuānjiā shuō tā xiàzhōu jiù néng shàngbān .")
check_tokens("祝 你们 全家 身体 永远 健康 。", "Zhù nǐmen quánjiā shēntǐ yǒngyuǎn jiànkāng .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (病人 -> pasien)
    Exercise(
        id = "u45_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien",
        correctAnswer = "pasien",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s1_p1_opt1", "pasien", "", R.drawable.ic_med_sick, true),
            PictureOption("u45_s1_p1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s1_p1_opt3", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Perawat menanyakan kondisi tubuh pasien.)
    Exercise(
        id = "u45_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perawat menanyakan kondisi tubuh pasien.",
        targetHanzi = "护士 询问 病人 的 身体 状况 。",
        targetPinyin = "Hùshi xúnwèn bìngrén de shēntǐ zhuàngkuàng .",
        wordChips = listOf("护士:hùshi", "询问:xúnwèn", "病人:bìngrén", "的:de", "身体:shēntǐ", "状况:zhuàngkuàng", "。:."),
        correctAnswer = "护士,询问,病人,的,身体,状况,。",
        audioToSpeak = "护士正在病房里耐心地询问病人的身体状况。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pasien & Rawat Inap)
    Exercise(
        id = "u45_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s1_p1_m1", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s1_p1_m2", "住院", "zhùyuàn", "rawat inap / opname"),
            MatchPairItem("u45_s1_p1_m3", "护士", "hùshi", "perawat"),
            MatchPairItem("u45_s1_p1_m4", "治疗", "zhìliáo", "pengobatan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (pasien -> bìngrén)
    Exercise(
        id = "u45_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasien",
        sentenceWithBlank = "病人 (________)",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        correctAnswer = "bingren",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "病人"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sakit sebaiknya dengar saran dokter rawat inap.",
        targetHanzi = "生病 应该 听 医生 建议 住院 。",
        targetPinyin = "Shēngbìng yīnggāi tīng yīshēng jiànyì zhùyuàn .",
        wordChips = listOf("生病:shēngbìng", "应该:yīnggāi", "听:tīng", "医生:yīshēng", "建议:jiànyì", "住院:zhùyuàn", "。:."),
        correctAnswer = "生病,应该,听,医生,建议,住院,。",
        illustrationRes = 0,
        audioToSpeak = "生了重病一定要听从专业医生的建议住院治疗。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 正在 医院 接受 住院 治疗 。",
        targetPinyin = "Yéye zhèngzài yīyuàn jiēshòu zhùyuàn zhìliáo .",
        targetTranslation = "Kakek sedang menjalani rawat inap di rumah sakit.",
        correctAnswer = "Yéye zhèngzài yīyuàn jiēshòu zhùyuàn zhìliáo .\\n爷爷 正在 医院 接受 住院 治疗 。",
        options = listOf(
            "Yéye zhèngzài yīyuàn jiēshòu zhùyuàn zhìliáo .\\n爷爷 正在 医院 接受 住院 治疗 。",
            "Nǎinai zhèngzài bìngfáng jiēshòu yīshēng jiǎnchá .\\n奶奶 正在 病房 接受 医生 检查 。",
            "Shūshu zhèngzài zhěnsuǒ jiēshòu hùshi hùlǐ .\\n叔叔 正在 诊所 接受 护士 护理 。"
        ),
        audioToSpeak = "爷爷正在医院接受住院治疗。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (住院 -> rawat inap)
    Exercise(
        id = "u45_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s1_p1_opt7_1", "rawat inap", "", R.drawable.ic_med_bed_rest, true),
            PictureOption("u45_s1_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (rawat inap -> zhùyuàn)
    Exercise(
        id = "u45_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rawat inap",
        sentenceWithBlank = "住院 (________)",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        correctAnswer = "zhuyuan",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "住院"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dokter memeriksa kondisi pasien rawat inap.)
    Exercise(
        id = "u45_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter memeriksa kondisi pasien yang dirawat.",
        targetHanzi = "医生 检查 住院 病人 的 情况 。",
        targetPinyin = "Yīshēng jiǎnchá zhùyuàn bìngrén de qíngkuàng .",
        wordChips = listOf("医生:yīshēng", "检查:jiǎnchá", "住院:zhùyuàn", "病人:bìngrén", "的:de", "情况:qíngkuàng", "。:."),
        correctAnswer = "医生,检查,住院,病人,的,情况,。",
        audioToSpeak = "医生检查住院病人的情况。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pasien & Rawat Inap)
    Exercise(
        id = "u45_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s1_p1_m10_1", "病人", "bìngrén", "pasien"),
            MatchPairItem("u45_s1_p1_m10_2", "住院", "zhùyuàn", "rawat inap"),
            MatchPairItem("u45_s1_p1_m3", "医生", "yīshēng", "dokter"),
            MatchPairItem("u45_s1_p1_m4", "情况", "qíngkuàng", "keadaan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (出院 -> sembuh keluar RS)
    Exercise(
        id = "u45_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出院",
        targetPinyin = "chūyuàn",
        targetTranslation = "keluar RS",
        correctAnswer = "keluar RS",
        audioToSpeak = "出院",
        pictureOptions = listOf(
            PictureOption("u45_s1_p2_opt1", "keluar RS", "", R.drawable.ic_med_comfort_healthy, true),
            PictureOption("u45_s1_p2_opt2", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s1_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u45_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kakek akhirnya pulih keluar RS.)
    Exercise(
        id = "u45_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek hari ini akhirnya pulih dan keluar dari RS.",
        targetHanzi = "爷爷 今天 终于 康复 出院 了 。",
        targetPinyin = "Yéye jīntiān zhōngyú kāngfù chūyuàn le .",
        wordChips = listOf("爷爷:yéye", "今天:jīntiān", "终于:zhōngyú", "康复:kāngfù", "出院:chūyuàn", "了:le", "。:."),
        correctAnswer = "爷爷,今天,终于,康复,出院,了,。",
        audioToSpeak = "经过精心的医疗护理，爷爷今天终于康复出院了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Keluar RS & Sehat)
    Exercise(
        id = "u45_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s1_p2_m1", "出院", "chūyuàn", "keluar RS (sembuh)"),
            MatchPairItem("u45_s1_p2_m2", "健康", "jiànkāng", "sehat / kesehatan"),
            MatchPairItem("u45_s1_p2_m3", "锻炼", "duànliàn", "olahraga"),
            MatchPairItem("u45_s1_p2_m4", "康复", "kāngfù", "pulih sembuh")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (keluar RS -> chūyuàn)
    Exercise(
        id = "u45_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar RS (sembuh)",
        sentenceWithBlank = "出院 (________)",
        targetHanzi = "出院",
        targetPinyin = "chūyuàn",
        correctAnswer = "chuyuan",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "出院"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rajin olahraga adalah kunci menjaga kesehatan.",
        targetHanzi = "坚持 锻炼 是 保持 健康 的 秘诀 。",
        targetPinyin = "Jiānchí duànliàn shì bǎochí jiànkāng de mìjué .",
        wordChips = listOf("坚持:jiānchí", "锻炼:duànliàn", "是:shì", "保持:bǎochí", "健康:jiànkāng", "的:de", "秘诀:mìjué", "。:."),
        correctAnswer = "坚持,锻炼,是,保持,健康,的,秘诀,。",
        illustrationRes = 0,
        audioToSpeak = "坚持规律锻炼和均衡饮食是保持健康身体的秘诀。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 说 他 明天 就 能 出院 。",
        targetPinyin = "Yīshēng shuō tā míngtiān jiù néng chūyuàn .",
        targetTranslation = "Dokter berkata dia besok sudah bisa keluar RS.",
        correctAnswer = "Yīshēng shuō tā míngtiān jiù néng chūyuàn .\\n医生 说 他 明天 就 能 出院 。",
        options = listOf(
            "Yīshēng shuō tā míngtiān jiù néng chūyuàn .\\n医生 说 他 明天 就 能 出院 。",
            "Hùshi shuō tā hòutiān jiù néng kāngfù .\\n护士 说 他 后天 就 能 康复 。",
            "Zhuānjiā shuō tā xiàzhōu jiù néng shàngbān .\\n专家 说 他 下周 就 能 上班 。"
        ),
        audioToSpeak = "医生说他明天就能出院。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (健康 -> sehat)
    Exercise(
        id = "u45_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健康",
        targetPinyin = "jiànkāng",
        targetTranslation = "sehat",
        correctAnswer = "sehat",
        audioToSpeak = "健康",
        pictureOptions = listOf(
            PictureOption("u45_s1_p2_opt7_1", "sehat", "", R.drawable.ic_med_comfort_healthy, true),
            PictureOption("u45_s1_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (sehat -> jiànkāng)
    Exercise(
        id = "u45_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sehat / kesehatan",
        sentenceWithBlank = "健康 (________)",
        targetHanzi = "健康",
        targetPinyin = "jiànkāng",
        correctAnswer = "jiankang",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "健康"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Semoga seluruh keluarga kalian sehat selalu.)
    Exercise(
        id = "u45_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga seluruh keluargamu senantiasa sehat.",
        targetHanzi = "祝 你们 全家 身体 永远 健康 。",
        targetPinyin = "Zhù nǐmen quánjiā shēntǐ yǒngyuǎn jiànkāng .",
        wordChips = listOf("祝:zhù", "你们:nǐmen", "全家:quánjiā", "身体:shēntǐ", "永远:yǒngyuǎn", "健康:jiànkāng", "。:."),
        correctAnswer = "祝,你们,全家,身体,永远,健康,。",
        audioToSpeak = "祝你们全家身体永远健康。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Keluar RS & Sehat)
    Exercise(
        id = "u45_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s1_p2_m10_1", "出院", "chūyuàn", "keluar RS"),
            MatchPairItem("u45_s1_p2_m10_2", "健康", "jiànkāng", "sehat"),
            MatchPairItem("u45_s1_p2_m3", "永远", "yǒngyuǎn", "selamanya"),
            MatchPairItem("u45_s1_p2_m4", "秘诀", "mìjué", "kunci rahasia")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Gejala Demam, Flu, Cek Medis & Sensasi Tubuh (发烧, 感冒, 检查, 感到)
# =========================================================================
k2_p1_q4 = make_keys("fashao")
k2_p1_q8 = make_keys("ganmao")
k2_p2_q4 = make_keys("jiancha")
k2_p2_q8 = make_keys("gandao")

check_tokens("量 了 体温 ， 孩子 发烧 了 。", "Liáng le tǐwēn , háizi fāshāo le .")
check_tokens("天气 变 冷 ， 很 容易 着凉 感冒 。", "Tiānqì biàn lěng , hěn róngyì zháoliáng gǎnmào .")
check_tokens("他 昨天 淋雨 ， 今天 感冒 发烧 了 。", "Tā zuótiān línyǔ , jīntiān gǎnmào fāshāo le .")
check_tokens("他 昨晚 着凉 ， 今天 头疼 发烧 了 。", "Tā zuówǎn zháoliáng , jīntiān tóuténg fāshāo le .")
check_tokens("他 前天 受冻 ， 今天 咳嗽 发热 了 。", "Tā qiántiān shòudòng , jīntiān késou fārè le .")
check_tokens("感冒 的 时候 要 多 喝 热水 。", "Gǎnmào de shíhou yào duō hē rèshuǐ .")

check_tokens("医生 仔细 检查 病人 的 身体 。", "Yīshēng zǐxì jiǎnchá bìngrén de shēntǐ .")
check_tokens("工作 之后 ， 医生 感到 非常 疲劳 。", "Gōngzuò zhīhòu , yīshēng gǎndào fēicháng píláo .")
check_tokens("身体 检查 结果 证明 他 很 健康 。", "Shēntǐ jiǎnchá jiéguǒ zhèngmíng tā hěn jiànkāng .")
check_tokens("心理 测评 结论 证实 她 很 乐观 。", "Xīnlǐ cèpíng jiélùn zhèngshí tā hěn lèguān .")
check_tokens("常规 体检 报告 显示 他 很 健壮 。", "Chángguī tǐjiǎn bàogào xiǎnshì tā hěn jiànzhuàng .")
check_tokens("看到 孩子 康复 ， 妈妈 感到 高兴 。", "Kàndào háizi kāngfù , māma gǎndào gāoxìng .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (发烧 -> demam)
    Exercise(
        id = "u45_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发烧",
        targetPinyin = "fāshāo",
        targetTranslation = "demam",
        correctAnswer = "demam",
        audioToSpeak = "发烧",
        pictureOptions = listOf(
            PictureOption("u45_s2_p1_opt1", "demam", "", R.drawable.ic_med_thermometer_fever, true),
            PictureOption("u45_s2_p1_opt2", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Mengukur suhu, anak demam.)
    Exercise(
        id = "u45_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah diukur suhu badannya, anak itu demam.",
        targetHanzi = "量 了 体温 ， 孩子 发烧 了 。",
        targetPinyin = "Liáng le tǐwēn , háizi fāshāo le .",
        wordChips = listOf("量:liáng", "了:le", "体温:tǐwēn", "，:,", "孩子:háizi", "发烧:fāshāo", "了:le", "。:."),
        correctAnswer = "量,了,体温,，,孩子,发烧,了,。",
        audioToSpeak = "量了一下体温，孩子发烧到了三十八度五。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Demam & Flu)
    Exercise(
        id = "u45_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s2_p1_m1", "发烧", "fāshāo", "demam"),
            MatchPairItem("u45_s2_p1_m2", "感冒", "gǎnmào", "flu / masuk angin"),
            MatchPairItem("u45_s2_p1_m3", "体温", "tǐwēn", "suhu badan"),
            MatchPairItem("u45_s2_p1_m4", "换季", "huànjì", "ganti musim")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (demam -> fāshāo)
    Exercise(
        id = "u45_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "demam",
        sentenceWithBlank = "发烧 (________)",
        targetHanzi = "发烧",
        targetPinyin = "fāshāo",
        correctAnswer = "fashao",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "发烧"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca jadi dingin, mudah terserang flu.",
        targetHanzi = "天气 变 冷 ， 很 容易 着凉 感冒 。",
        targetPinyin = "Tiānqì biàn lěng , hěn róngyì zháoliáng gǎnmào .",
        wordChips = listOf("天气:tiānqì", "变:biàn", "冷:lěng", "，:,", "很:hěn", "容易:róngyì", "着凉:zháoliáng", "感冒:gǎnmào", "。:."),
        correctAnswer = "天气,变,冷,，,很,容易,着凉,感冒,。",
        illustrationRes = 0,
        audioToSpeak = "换季的时候气温骤降，很容易着凉感冒。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 昨天 淋雨 ， 今天 感冒 发烧 了 。",
        targetPinyin = "Tā zuótiān línyǔ , jīntiān gǎnmào fāshāo le .",
        targetTranslation = "Kemarin dia kehujanan, hari ini flu dan demam.",
        correctAnswer = "Tā zuótiān línyǔ , jīntiān gǎnmào fāshāo le .\\n他 昨天 淋雨 ， 今天 感冒 发烧 了 。",
        options = listOf(
            "Tā zuótiān línyǔ , jīntiān gǎnmào fāshāo le .\\n他 昨天 淋雨 ， 今天 感冒 发烧 了 。",
            "Tā zuówǎn zháoliáng , jīntiān tóuténg fāshāo le .\\n他 昨晚 着凉 ， 今天 头疼 发烧 了 。",
            "Tā qiántiān shòudòng , jīntiān késou fārè le .\\n他 前天 受冻 ， 今天 咳嗽 发热 了 。"
        ),
        audioToSpeak = "他昨天淋雨，今天感冒发烧了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (感冒 -> flu / masuk angin)
    Exercise(
        id = "u45_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感冒",
        targetPinyin = "gǎnmào",
        targetTranslation = "flu / masuk angin",
        correctAnswer = "flu / masuk angin",
        audioToSpeak = "感冒",
        pictureOptions = listOf(
            PictureOption("u45_s2_p1_opt7_1", "flu / masuk angin", "", R.drawable.ic_med_thermometer_fever, true),
            PictureOption("u45_s2_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s2_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u45_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (flu -> gǎnmào)
    Exercise(
        id = "u45_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "flu / masuk angin",
        sentenceWithBlank = "感冒 (________)",
        targetHanzi = "感冒",
        targetPinyin = "gǎnmào",
        correctAnswer = "ganmao",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "感冒"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saat flu harus banyak minum air hangat.)
    Exercise(
        id = "u45_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika flu harus banyak minum air hangat.",
        targetHanzi = "感冒 的 时候 要 多 喝 热水 。",
        targetPinyin = "Gǎnmào de shíhou yào duō hē rèshuǐ .",
        wordChips = listOf("感冒:gǎnmào", "的:de", "时候:shíhou", "要:yào", "多:duō", "喝:hē", "热水:rèshuǐ", "。:."),
        correctAnswer = "感冒,的,时候,要,多,喝,热水,。",
        audioToSpeak = "感冒的时候要多喝热水。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Demam & Flu)
    Exercise(
        id = "u45_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s2_p1_m10_1", "发烧", "fāshāo", "demam"),
            MatchPairItem("u45_s2_p1_m10_2", "感冒", "gǎnmào", "flu"),
            MatchPairItem("u45_s2_p1_m3", "热水", "rèshuǐ", "air panas"),
            MatchPairItem("u45_s2_p1_m4", "容易", "róngyì", "mudah")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (检查 -> memeriksa)
    Exercise(
        id = "u45_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检查",
        targetPinyin = "jiǎnchá",
        targetTranslation = "memeriksa",
        correctAnswer = "memeriksa",
        audioToSpeak = "检查",
        pictureOptions = listOf(
            PictureOption("u45_s2_p2_opt1", "memeriksa", "", R.drawable.art_person_dokter, true),
            PictureOption("u45_s2_p2_opt2", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dokter memeriksa tubuh pasien dengan cermat.)
    Exercise(
        id = "u45_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter memeriksa tubuh pasien dengan teliti.",
        targetHanzi = "医生 仔细 检查 病人 的 身体 。",
        targetPinyin = "Yīshēng zǐxì jiǎnchá bìngrén de shēntǐ .",
        wordChips = listOf("医生:yīshēng", "仔细:zǐxì", "检查:jiǎnchá", "病人:bìngrén", "的:de", "身体:shēntǐ", "。:."),
        correctAnswer = "医生,仔细,检查,病人,的,身体,。",
        audioToSpeak = "医生拿起听诊器仔细地检查病人的肺部心音。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Memeriksa & Merasa)
    Exercise(
        id = "u45_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s2_p2_m1", "检查", "jiǎnchá", "memeriksa"),
            MatchPairItem("u45_s2_p2_m2", "感到", "gǎndào", "merasa / merasakan"),
            MatchPairItem("u45_s2_p2_m3", "仔细", "zǐxì", "teliti"),
            MatchPairItem("u45_s2_p2_m4", "疲劳", "píláo", "lelah letih")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (memeriksa -> jiǎnchá)
    Exercise(
        id = "u45_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa",
        sentenceWithBlank = "检查 (________)",
        targetHanzi = "检查",
        targetPinyin = "jiǎnchá",
        correctAnswer = "jiancha",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "检查"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah kerja dokter merasa sangat lelah.",
        targetHanzi = "工作 之后 ， 医生 感到 非常 疲劳 。",
        targetPinyin = "Gōngzuò zhīhòu , yīshēng gǎndào fēicháng píláo .",
        wordChips = listOf("工作:gōngzuò", "之后:zhīhòu", "，:,", "医生:yīshēng", "感到:gǎndào", "非常:fēicháng", "疲劳:píláo", "。:."),
        correctAnswer = "工作,之后,，,医生,感到,非常,疲劳,。",
        illustrationRes = 0,
        audioToSpeak = "经过一整天紧张的手术，主治医生感到非常疲劳。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "身体 检查 结果 证明 他 很 健康 。",
        targetPinyin = "Shēntǐ jiǎnchá jiéguǒ zhèngmíng tā hěn jiànkāng .",
        targetTranslation = "Hasil pemeriksaan tubuh membuktikan dia sehat.",
        correctAnswer = "Shēntǐ jiǎnchá jiéguǒ zhèngmíng tā hěn jiànkāng .\\n身体 检查 结果 证明 他 很 健康 。",
        options = listOf(
            "Shēntǐ jiǎnchá jiéguǒ zhèngmíng tā hěn jiànkāng .\\n身体 检查 结果 证明 他 很 健康 。",
            "Xīnlǐ cèpíng jiélùn zhèngshí tā hěn lèguān .\\n心理 测评 结论 证实 她 很 乐观 。",
            "Chángguī tǐjiǎn bàogào xiǎnshì tā hěn jiànzhuàng .\\n常规 体检 报告 显示 他 很 健壮 。"
        ),
        audioToSpeak = "身体检查结果证明他很健康。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (感到 -> merasa)
    Exercise(
        id = "u45_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感到",
        targetPinyin = "gǎndào",
        targetTranslation = "merasa",
        correctAnswer = "merasa",
        audioToSpeak = "感到",
        pictureOptions = listOf(
            PictureOption("u45_s2_p2_opt7_1", "merasa", "", R.drawable.art_child_boy, true),
            PictureOption("u45_s2_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u45_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (merasa -> gǎndào)
    Exercise(
        id = "u45_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merasa",
        sentenceWithBlank = "感到 (________)",
        targetHanzi = "感到",
        targetPinyin = "gǎndào",
        correctAnswer = "gandao",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "感到"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Melihat anak pulih, ibu merasa gembira.)
    Exercise(
        id = "u45_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihat anak pulih sembuh, ibu merasa sangat senang.",
        targetHanzi = "看到 孩子 康复 ， 妈妈 感到 高兴 。",
        targetPinyin = "Kàndào háizi kāngfù , māma gǎndào gāoxìng .",
        wordChips = listOf("看到:kàndào", "孩子:háizi", "康复:kāngfù", "，:,", "妈妈:māma", "感到:gǎndào", "高兴:gāoxìng", "。:."),
        correctAnswer = "看到,孩子,康复,，,妈妈,感到,高兴,。",
        audioToSpeak = "看到孩子康复，妈妈感到高兴。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Periksa & Merasa)
    Exercise(
        id = "u45_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s2_p2_m10_1", "检查", "jiǎnchá", "memeriksa"),
            MatchPairItem("u45_s2_p2_m10_2", "感到", "gǎndào", "merasa"),
            MatchPairItem("u45_s2_p2_m3", "结果", "jiéguǒ", "hasil"),
            MatchPairItem("u45_s2_p2_m4", "康复", "kāngfù", "sembuh")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Kelahiran, Usia Tua, Usia Muda & Penekanan Khusus (出生, 老, 年轻, 特别)
# =========================================================================
k3_p1_q4 = make_keys("chusheng")
k3_p1_q8 = make_keys("lao")
k3_p2_q4 = make_keys("nianqing")
k3_p2_q8 = make_keys("tebie")

check_tokens("小 婴儿 在 妇幼 医院 出生 了 。", "Xiǎo yīng'ér zài fùyòu yīyuàn chūshēng le .")
check_tokens("人 都 会 慢慢 变 老 的 。", "Rén dōu huì mànmàn biàn lǎo de .")
check_tokens("爷爷 年纪 老 了 ， 精神 却 很 好 。", "Yéye niánjì lǎo le , jīngshén què hěn hǎo .")
check_tokens("奶奶 年岁 大 了 ， 耳目 却 很 灵 。", "Nǎinai niánsuì dà le , ěrmù què hěn líng .")
check_tokens("外公 岁月 悠 了 ， 步履 却 很 稳 。", "Wàigōng suìyuè yōu le , bùlǚ què hěn wěn .")
check_tokens("他 是 在 北京 出生 长大 的 。", "Tā shì zài Běijīng chūshēng zhǎngdà de .")

check_tokens("年轻 人 要 勇于 追逐 梦想 。", "Niánqīng rén yào yǒngyú zhuīzhú mèngxiǎng .")
check_tokens("生病 要 特别 注意 多 喝 温水 。", "Shēngbìng yào tèbié zhùyì duō hē wēnshuǐ .")
check_tokens("这位 医生 非常 年轻 ， 态度 也 好 。", "Zhèwèi yīshēng fēicháng niánqīng , tàidu yě hǎo .")
check_tokens("那位 护士 非常 温柔 ， 照顾 也 细 。", "Nàwèi hùshi fēicháng wēnróu , zhàogù yě xì .")
check_tokens("这个 专家 非常 严谨 ， 诊断 也 准 。", "Zhège zhuānjiā fēicháng yánjǐn , zhěnduàn yě zhǔn .")
check_tokens("今天 早上 的 空气 显得 特别 清新 。", "Jīntiān zǎoshang de kōngqì xiǎnde tèbié qīngxīn .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (出生 -> lahir)
    Exercise(
        id = "u45_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出生",
        targetPinyin = "chūshēng",
        targetTranslation = "lahir",
        correctAnswer = "lahir",
        audioToSpeak = "出生",
        pictureOptions = listOf(
            PictureOption("u45_s3_p1_opt1", "lahir", "", R.drawable.art_child_boy, true),
            PictureOption("u45_s3_p1_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u45_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Bayi kecil lahir di rumah sakit.)
    Exercise(
        id = "u45_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bayi mungil lahir di rumah sakit bersalin.",
        targetHanzi = "小 婴儿 在 妇幼 医院 出生 了 。",
        targetPinyin = "Xiǎo yīng'ér zài fùyòu yīyuàn chūshēng le .",
        wordChips = listOf("小:Xiǎo", "婴儿:yīng'ér", "在:zài", "妇幼:fùyòu", "医院:yīyuàn", "出生:chūshēng", "了:le", "。:."),
        correctAnswer = "小,婴儿,在,妇幼,医院,出生,了,。",
        audioToSpeak = "小婴儿今天清晨在妇幼保健医院健康平安出生。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lahir & Tua)
    Exercise(
        id = "u45_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s3_p1_m1", "出生", "chūshēng", "lahir / terlahir"),
            MatchPairItem("u45_s3_p1_m2", "老", "lǎo", "tua / lanjut usia"),
            MatchPairItem("u45_s3_p1_m3", "婴儿", "yīng'ér", "bayi"),
            MatchPairItem("u45_s3_p1_m4", "岁月", "suìyuè", "masa bertahun-tahun")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (lahir -> chūshēng)
    Exercise(
        id = "u45_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lahir",
        sentenceWithBlank = "出生 (________)",
        targetHanzi = "出生",
        targetPinyin = "chūshēng",
        correctAnswer = "chusheng",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "出生"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang perlahan akan menjadi tua.",
        targetHanzi = "人 都 会 慢慢 变 老 的 。",
        targetPinyin = "Rén dōu huì mànmàn biàn lǎo de .",
        wordChips = listOf("人:Rén", "都:dōu", "会:huì", "慢慢:mànmàn", "变:biàn", "老:lǎo", "的:de", "。:."),
        correctAnswer = "人,都,会,慢慢,变,老,的,。",
        illustrationRes = 0,
        audioToSpeak = "人都会慢慢变老，因此年轻时要养成好生活习惯。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 年纪 老 了 ， 精神 却 很 好 。",
        targetPinyin = "Yéye niánjì lǎo le , jīngshén què hěn hǎo .",
        targetTranslation = "Kakek sudah lanjut usia, tetapi semangatnya sangat baik.",
        correctAnswer = "Yéye niánjì lǎo le , jīngshén què hěn hǎo .\\n爷爷 年纪 老 了 ， 精神 却 很 好 。",
        options = listOf(
            "Yéye niánjì lǎo le , jīngshén què hěn hǎo .\\n爷爷 年纪 老 了 ， 精神 却 很 好 。",
            "Nǎinai niánsuì dà le , ěrmù què hěn líng .\\n奶奶 年岁 大 了 ， 耳目 却 很 灵 。",
            "Wàigōng suìyuè yōu le , bùlǚ què hěn wěn .\\n外公 岁月 悠 了 ， 步履 却 很 稳 。"
        ),
        audioToSpeak = "爷爷年纪老了，精神却很好。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (老 -> tua / lansia)
    Exercise(
        id = "u45_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老",
        targetPinyin = "lǎo",
        targetTranslation = "tua / lansia",
        correctAnswer = "tua / lansia",
        audioToSpeak = "老",
        pictureOptions = listOf(
            PictureOption("u45_s3_p1_opt7_1", "tua / lansia", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u45_s3_p1_opt7_2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (tua -> lǎo)
    Exercise(
        id = "u45_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tua / lanjut usia",
        sentenceWithBlank = "老 (________)",
        targetHanzi = "老",
        targetPinyin = "lǎo",
        correctAnswer = "lao",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "老"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia lahir dan besar di Beijing.)
    Exercise(
        id = "u45_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia lahir dan besar di Beijing.",
        targetHanzi = "他 是 在 北京 出生 长大 的 。",
        targetPinyin = "Tā shì zài Běijīng chūshēng zhǎngdà de .",
        wordChips = listOf("他:Tā", "是:shì", "在:zài", "北京:Běijīng", "出生:chūshēng", "长大:zhǎngdà", "的:de", "。:."),
        correctAnswer = "他,是,在,北京,出生,长大,的,。",
        audioToSpeak = "他是在北京出生长大的。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lahir & Tua)
    Exercise(
        id = "u45_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s3_p1_m10_1", "出生", "chūshēng", "lahir"),
            MatchPairItem("u45_s3_p1_m10_2", "老", "lǎo", "tua"),
            MatchPairItem("u45_s3_p1_m3", "北京", "Běijīng", "Beijing"),
            MatchPairItem("u45_s3_p1_m4", "精神", "jīngshén", "semangat")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (年轻 -> muda)
    Exercise(
        id = "u45_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年轻",
        targetPinyin = "niánqīng",
        targetTranslation = "muda",
        correctAnswer = "muda",
        audioToSpeak = "年轻",
        pictureOptions = listOf(
            PictureOption("u45_s3_p2_opt1", "muda", "", R.drawable.art_child_girl, true),
            PictureOption("u45_s3_p2_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u45_s3_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kaum muda harus berani kejar impian.)
    Exercise(
        id = "u45_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kaum muda harus berani mengejar impian.",
        targetHanzi = "年轻 人 要 勇于 追逐 梦想 。",
        targetPinyin = "Niánqīng rén yào yǒngyú zhuīzhú mèngxiǎng .",
        wordChips = listOf("年轻:Niánqīng", "人:rén", "要:yào", "勇于:yǒngyú", "追逐:zhuīzhú", "梦想:mèngxiǎng", "。:."),
        correctAnswer = "年轻,人,要,勇于,追逐,梦想,。",
        audioToSpeak = "年轻人精力充沛，应该勇于去追逐心中的梦想。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Muda & Khusus/Sangat)
    Exercise(
        id = "u45_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s3_p2_m1", "年轻", "niánqīng", "muda / belia"),
            MatchPairItem("u45_s3_p2_m2", "特别", "tèbié", "khusus / sangat"),
            MatchPairItem("u45_s3_p2_m3", "梦想", "mèngxiǎng", "impian"),
            MatchPairItem("u45_s3_p2_m4", "温水", "wēnshuǐ", "air hangat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (muda -> niánqīng)
    Exercise(
        id = "u45_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "muda",
        sentenceWithBlank = "年轻 (________)",
        targetHanzi = "年轻",
        targetPinyin = "niánqīng",
        correctAnswer = "nianqing",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "年轻"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat sakit harus khusus banyak minum air hangat.",
        targetHanzi = "生病 要 特别 注意 多 喝 温水 。",
        targetPinyin = "Shēngbìng yào tèbié zhùyì duō hē wēnshuǐ .",
        wordChips = listOf("生病:Shēngbìng", "要:yào", "特别:tèbié", "注意:zhùyì", "多:duō", "喝:hē", "温水:wēnshuǐ", "。:."),
        correctAnswer = "生病,要,特别,注意,多,喝,温水,。",
        illustrationRes = 0,
        audioToSpeak = "感冒生病的时候需要特别注意多补充温热开水。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 医生 非常 年轻 ， 态度 也 好 。",
        targetPinyin = "Zhèwèi yīshēng fēicháng niánqīng , tàidu yě hǎo .",
        targetTranslation = "Dokter ini sangat muda, sikapnya pun sangat baik.",
        correctAnswer = "Zhèwèi yīshēng fēicháng niánqīng , tàidu yě hǎo .\\n这位 医生 非常 年轻 ， 态度 也 好 。",
        options = listOf(
            "Zhèwèi yīshēng fēicháng niánqīng , tàidu yě hǎo .\\n这位 医生 非常 年轻 ， 态度 也 好 。",
            "Nàwèi hùshi fēicháng wēnróu , zhàogù yě xì .\\n那位 护士 非常 温柔 ， 照顾 也 细 。",
            "Zhège zhuānjiā fēicháng yánjǐn , zhěnduàn yě zhǔn .\\n这个 专家 非常 严谨 ， 诊断 也 准 。"
        ),
        audioToSpeak = "这位医生非常年轻，态度也好。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (特别 -> sangat istimewa)
    Exercise(
        id = "u45_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特别",
        targetPinyin = "tèbié",
        targetTranslation = "istimewa",
        correctAnswer = "istimewa",
        audioToSpeak = "特别",
        pictureOptions = listOf(
            PictureOption("u45_s3_p2_opt7_1", "istimewa", "", R.drawable.art_child_boy, true),
            PictureOption("u45_s3_p2_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u45_s3_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (khusus -> tèbié)
    Exercise(
        id = "u45_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "istimewa / sangat",
        sentenceWithBlank = "特别 (________)",
        targetHanzi = "特别",
        targetPinyin = "tèbié",
        correctAnswer = "tebie",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "特别"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Udara pagi hari ini terasa sangat segar.)
    Exercise(
        id = "u45_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Udara pagi hari ini terasa sangat segar.",
        targetHanzi = "今天 早上 的 空气 显得 特别 清新 。",
        targetPinyin = "Jīntiān zǎoshang de kōngqì xiǎnde tèbié qīngxīn .",
        wordChips = listOf("今天:Jīntiān", "早上:zǎoshang", "的:de", "空气:kōngqì", "显得:xiǎnde", "特别:tèbié", "清新:qīngxīn", "。:."),
        correctAnswer = "今天,早上,的,空气,显得,特别,清新,。",
        audioToSpeak = "今天早上的空气显得特别清新。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Muda & Khusus)
    Exercise(
        id = "u45_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s3_p2_m10_1", "年轻", "niánqīng", "muda"),
            MatchPairItem("u45_s3_p2_m10_2", "特别", "tèbié", "sangat / istimewa"),
            MatchPairItem("u45_s3_p2_m3", "空气", "kōngqì", "udara"),
            MatchPairItem("u45_s3_p2_m4", "清新", "qīngxīn", "segar jernih")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Peristiwa Klinis, Temuan Diagnostik & Emosi (发生, 发现, 担心, 放心)
# =========================================================================
k4_p1_q4 = make_keys("fasheng")
k4_p1_q8 = make_keys("faxian")
k4_p2_q4 = make_keys("danxin")
k4_p2_q8 = make_keys("fangxin")

check_tokens("医院 门口 发生 了 一 起 车祸 。", "Yīyuàn ménkǒu fāshēng le yì qǐ chēhuò .")
check_tokens("检查 时 医生 发现 了 血压 问题 。", "Jiǎnchá shí yīshēng fāxiàn le xuèyā wèntí .")
check_tokens("我们 发现 他 最近 确实 变 瘦 了 。", "Wǒmen fāxiàn tā zuìjìn quèshí biàn shòu le .")
check_tokens("大家 发现 她 最近 确实 变 胖 了 。", "Dàjiā fāxiàn tā zuìjìn quèshí biàn pàng le .")
check_tokens("老师 发现 他 最近 确实 变 强 了 。", "Lǎoshī fāxiàn tā zuìjìn quèshí biàn qiáng le .")
check_tokens("刚才 病房 里 到底 发生 了 什么 ？", "Gāngcái bìngfáng lǐ dàodǐ fāshēng le shénme ?")

check_tokens("家属 在 门 外 担心 着 病人 。", "Jiāshǔ zài mén wài dānxīn zhe bìngrén .")
check_tokens("检查 正常 ， 家人 终于 可以 放心 了 。", "Jiǎnchá zhèngcháng , jiārén zhōngyú kěyǐ fàngxīn le .")
check_tokens("医生 说 病 不 重 ， 请 大家 放心 。", "Yīshēng shuō bìng bú zhòng , qǐng dàjiā fàngxīn .")
check_tokens("护士 说 伤 不 痛 ， 请 大家 安歇 。", "Hùshi shuō shāng bú tòng , qǐng dàjiā ānxiē .")
check_tokens("专家 说 症 不 急 ， 请 大家 定心 。", "Zhuānjiā shuō zhèng bù jí , qǐng dàjiā dìngxīn .")
check_tokens("你 别 担心 ， 这个 药 很 管用 。", "Nǐ bié dānxīn , zhège yào hěn guǎnyòng .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (发生 -> terjadi)
    Exercise(
        id = "u45_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发生",
        targetPinyin = "fāshēng",
        targetTranslation = "terjadi",
        correctAnswer = "terjadi",
        audioToSpeak = "发生",
        pictureOptions = listOf(
            PictureOption("u45_s4_p1_opt1", "terjadi", "", R.drawable.ic_place_hospital, true),
            PictureOption("u45_s4_p1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di depan RS terjadi kecelakaan.)
    Exercise(
        id = "u45_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan gerbang rumah sakit terjadi kecelakaan.",
        targetHanzi = "医院 门口 发生 了 一 起 车祸 。",
        targetPinyin = "Yīyuàn ménkǒu fāshēng le yì qǐ chēhuò .",
        wordChips = listOf("医院:Yīyuàn", "门口:ménkǒu", "发生:fāshēng", "了:le", "一:yì", "起:qǐ", "车祸:chēhuò", "。:."),
        correctAnswer = "医院,门口,发生,了,一,起,车祸,。",
        audioToSpeak = "医院门口发生了一起轻微碰撞的交通事故。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Terjadi & Menemukan Gejala)
    Exercise(
        id = "u45_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s4_p1_m1", "发生", "fāshēng", "terjadi"),
            MatchPairItem("u45_s4_p1_m2", "发现", "fāxiàn", "menemukan"),
            MatchPairItem("u45_s4_p1_m3", "车祸", "chēhuò", "kecelakaan"),
            MatchPairItem("u45_s4_p1_m4", "问题", "wèntí", "masalah")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (terjadi -> fāshēng)
    Exercise(
        id = "u45_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terjadi",
        sentenceWithBlank = "发生 (________)",
        targetHanzi = "发生",
        targetPinyin = "fāshēng",
        correctAnswer = "fasheng",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "发生"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat periksa dokter menyadari masalah tensi darah.",
        targetHanzi = "检查 时 医生 发现 了 血压 问题 。",
        targetPinyin = "Jiǎnchá shí yīshēng fāxiàn le xuèyā wèntí .",
        wordChips = listOf("检查:Jiǎnchá", "时:shí", "医生:yīshēng", "发现:fāxiàn", "了:le", "血压:xuèyā", "问题:wèntí", "。:."),
        correctAnswer = "检查,时,医生,发现,了,血压,问题,。",
        illustrationRes = 0,
        audioToSpeak = "体检时医生早期发现了他血压偏高的问题。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 发现 他 最近 确实 变 瘦 了 。",
        targetPinyin = "Wǒmen fāxiàn tā zuìjìn quèshí biàn shòu le .",
        targetTranslation = "Kami menyadari dia akhir-akhir ini memang kurusan.",
        correctAnswer = "Wǒmen fāxiàn tā zuìjìn quèshí biàn shòu le .\\n我们 发现 他 最近 确实 变 瘦 了 。",
        options = listOf(
            "Wǒmen fāxiàn tā zuìjìn quèshí biàn shòu le .\\n我们 发现 他 最近 确实 变 瘦 了 。",
            "Dàjiā fāxiàn tā zuìjìn quèshí biàn pàng le .\\n大家 发现 她 最近 确实 变 胖 了 。",
            "Lǎoshī fāxiàn tā zuìjìn quèshí biàn qiáng le .\\n老师 发现 他 最近 确实 变 强 了 。"
        ),
        audioToSpeak = "我们发现他最近确实变瘦了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (发现 -> menemukan / menyadari)
    Exercise(
        id = "u45_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        targetTranslation = "menyadari",
        correctAnswer = "menyadari",
        audioToSpeak = "发现",
        pictureOptions = listOf(
            PictureOption("u45_s4_p1_opt7_1", "menyadari", "", R.drawable.art_person_dokter, true),
            PictureOption("u45_s4_p1_opt7_2", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s4_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u45_s4_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menemukan -> fāxiàn)
    Exercise(
        id = "u45_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menemukan / menyadari",
        sentenceWithBlank = "发现 (________)",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        correctAnswer = "faxian",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "发现"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tadi di ruang rawat terjadi apa?)
    Exercise(
        id = "u45_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tadi di dalam ruang rawat sebenarnya terjadi apa?",
        targetHanzi = "刚才 病房 里 到底 发生 了 什么 ？",
        targetPinyin = "Gāngcái bìngfáng lǐ dàodǐ fāshēng le shénme ?",
        wordChips = listOf("刚才:Gāngcái", "病房:bìngfáng", "里:lǐ", "到底:dàodǐ", "发生:fāshēng", "了:le", "什么:shénme", "？:?"),
        correctAnswer = "刚才,病房,里,到底,发生,了,什么,？",
        audioToSpeak = "刚才病房里到底发生了什么？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Terjadi & Sadar)
    Exercise(
        id = "u45_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s4_p1_m10_1", "发生", "fāshēng", "terjadi"),
            MatchPairItem("u45_s4_p1_m10_2", "发现", "fāxiàn", "menyadari"),
            MatchPairItem("u45_s4_p1_m3", "血压", "xuèyā", "tensi darah"),
            MatchPairItem("u45_s4_p1_m4", "病房", "bìngfáng", "kamar rawat")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (担心 -> cemas / khawatir)
    Exercise(
        id = "u45_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "担心",
        targetPinyin = "dānxīn",
        targetTranslation = "khawatir",
        correctAnswer = "khawatir",
        audioToSpeak = "担心",
        pictureOptions = listOf(
            PictureOption("u45_s4_p2_opt1", "khawatir", "", R.drawable.ic_med_sick, true),
            PictureOption("u45_s4_p2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Keluarga di luar cemas mengkhawatirkan pasien.)
    Exercise(
        id = "u45_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluarga di luar pintu cemas mengkhawatirkan pasien.",
        targetHanzi = "家属 在 门 外 担心 着 病人 。",
        targetPinyin = "Jiāshǔ zài mén wài dānxīn zhe bìngrén .",
        wordChips = listOf("家属:Jiāshǔ", "在:zài", "门:mén", "外:wài", "担心:dānxīn", "着:zhe", "病人:bìngrén", "。:."),
        correctAnswer = "家属,在,门,外,担心,着,病人,。",
        audioToSpeak = "家属在门外担心着病人。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Khawatir & Tenang)
    Exercise(
        id = "u45_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s4_p2_m1", "担心", "dānxīn", "khawatir / cemas"),
            MatchPairItem("u45_s4_p2_m2", "放心", "fàngxīn", "tenang / lega"),
            MatchPairItem("u45_s4_p2_m3", "正常", "zhèngcháng", "normal"),
            MatchPairItem("u45_s4_p2_m4", "结果", "jiéguǒ", "hasil")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (khawatir -> dānxīn)
    Exercise(
        id = "u45_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khawatir",
        sentenceWithBlank = "担心 (________)",
        targetHanzi = "担心",
        targetPinyin = "dānxīn",
        correctAnswer = "danxin",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "担心"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Periksa normal, keluarga akhirnya bisa tenang.",
        targetHanzi = "检查 正常 ， 家人 终于 可以 放心 了 。",
        targetPinyin = "Jiǎnchá zhèngcháng , jiārén zhōngyú kěyǐ fàngxīn le .",
        wordChips = listOf("检查:Jiǎnchá", "正常:zhèngcháng", "，:,", "家人:jiārén", "终于:zhōngyú", "可以:kěyǐ", "放心:fàngxīn", "了:le", "。:."),
        correctAnswer = "检查,正常,，,家人,终于,可以,放心,了,。",
        illustrationRes = 0,
        audioToSpeak = "检查结果一切正常，病人家属这下终于可以彻底放心了。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 说 病 不 重 ， 请 大家 放心 。",
        targetPinyin = "Yīshēng shuō bìng bú zhòng , qǐng dàjiā fàngxīn .",
        targetTranslation = "Dokter berkata sakit tidak parah, tolong tenanglah.",
        correctAnswer = "Yīshēng shuō bìng bú zhòng , qǐng dàjiā fàngxīn .\\n医生 说 病 不 重 ， 请 大家 放心 。",
        options = listOf(
            "Yīshēng shuō bìng bú zhòng , qǐng dàjiā fàngxīn .\\n医生 说 病 不 重 ， 请 大家 放心 。",
            "Hùshi shuō shāng bú tòng , qǐng dàjiā ānxiē .\\n护士 说 伤 不 痛 ， 请 大家 安歇 。",
            "Zhuānjiā shuō zhèng bù jí , qǐng dàjiā dìngxīn .\\n专家 说 症 不 急 ， 请 大家 定心 。"
        ),
        audioToSpeak = "医生说病不重，请大家放心。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (放心 -> merasa tenang)
    Exercise(
        id = "u45_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放心",
        targetPinyin = "fàngxīn",
        targetTranslation = "tenang lega",
        correctAnswer = "tenang lega",
        audioToSpeak = "放心",
        pictureOptions = listOf(
            PictureOption("u45_s4_p2_opt7_1", "tenang lega", "", R.drawable.ic_med_comfort_healthy, true),
            PictureOption("u45_s4_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s4_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u45_s4_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (tenang -> fàngxīn)
    Exercise(
        id = "u45_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang / lega",
        sentenceWithBlank = "放心 (________)",
        targetHanzi = "放心",
        targetPinyin = "fàngxīn",
        correctAnswer = "fangxin",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "放心"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kamu jangan cemas, obat ini manjur.)
    Exercise(
        id = "u45_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu jangan khawatir, obat ini sangat berkhasiat.",
        targetHanzi = "你 别 担心 ， 这个 药 很 管用 。",
        targetPinyin = "Nǐ bié dānxīn , zhège yào hěn guǎnyòng .",
        wordChips = listOf("你:Nǐ", "别:bié", "担心:dānxīn", "，:,", "这个:zhège", "药:yào", "很:hěn", "管用:guǎnyòng", "。:."),
        correctAnswer = "你,别,担心,，,这个,药,很,管用,。",
        audioToSpeak = "你别担心，这个药很管用。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Cemas & Lega)
    Exercise(
        id = "u45_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s4_p2_m10_1", "担心", "dānxīn", "khawatir"),
            MatchPairItem("u45_s4_p2_m10_2", "放心", "fàngxīn", "lega tenang"),
            MatchPairItem("u45_s4_p2_m3", "药", "yào", "obat"),
            MatchPairItem("u45_s4_p2_m4", "家人", "jiārén", "keluarga")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Perhatian Medis, Kondisi Batin & Evaluasi Bab 45 (注意, 心里, 重要, 影响)
# =========================================================================
k5_p1_q4 = make_keys("zhuyi")
k5_p1_q8 = make_keys("xinli")
k5_p2_q4 = make_keys("zhongyao")
k5_p2_q8 = make_keys("yingxiang")

check_tokens("吃药 期间 一定 要 注意 饮食 清淡 。", "Chīyào qījiān yídìng yào zhùyì yǐnshí qīngdàn .")
check_tokens("听到 诊断 结果 ， 他 心里 感到 轻松 。", "Tīngdào zhěnduàn jiéguǒ , tā xīnlǐ gǎndào qīngsōng .")
check_tokens("雨天 路滑 ， 走路 一定 要 注意 安全 。", "Yǔtiān lùhuá , zǒulù yídìng yào zhùyì ānquán .")
check_tokens("雾大 风狂 ， 行船 一定 要 关注 气象 。", "Wùdà fēngkuáng , xíngchuán yídìng yào guānzhù qìxiàng .")
check_tokens("雪厚 坡陡 ， 登山 一定 要 防备 滑坠 。", "Xuěhòu pōdǒu , dēngshān yídìng yào fángbèi huázhuì .")
check_tokens("他 心里 常常 挂念 父母 的 健康 。", "Tā xīnlǐ chángcháng guàniàn fùmǔ de jiànkāng .")

check_tokens("在 人生 中 ， 身体 健康 最 重要 。", "Zài rénshēng zhōng , shēntǐ jiànkāng zuì zhòngyào .")
check_tokens("缺少 睡眠 会 严重 影响 身体 免疫力 。", "Quēshǎo shuìmián huì yánzhòng yǐngxiǎng shēntǐ miǎnyìlì .")
check_tokens("保持 好 心情 对 健康 有 积极 影响 。", "Bǎochí hǎo xīnqíng duì jiànkāng yǒu jījí yǐngxiǎng .")
check_tokens("坚持 勤 运动 对 体能 有 显著 提高 。", "Jiānchí qín yùndòng duì tǐnéng yǒu xiǎnzhù tígāo .")
check_tokens("保持 衡 饮食 对 胃肠 有 良好 调理 。", "Bǎochí héng yǐnshí duì wèicháng yǒu liánghǎo tiáolǐ .")
check_tokens("良好 营养 对 病人 康复 非常 重要 。", "Liánghǎo yíngyǎng duì bìngrén kāngfù fēicháng zhòngyào .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (注意 -> memperhatikan)
    Exercise(
        id = "u45_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "注意",
        targetPinyin = "zhùyì",
        targetTranslation = "memperhatikan",
        correctAnswer = "memperhatikan",
        audioToSpeak = "注意",
        pictureOptions = listOf(
            PictureOption("u45_s5_p1_opt1", "memperhatikan", "", R.drawable.ic_comm_understand, true),
            PictureOption("u45_s5_p1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Selama minum obat harus jaga makan.)
    Exercise(
        id = "u45_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selama minum obat harus memperhatikan makanan hambar.",
        targetHanzi = "吃药 期间 一定 要 注意 饮食 清淡 。",
        targetPinyin = "Chīyào qījiān yídìng yào zhùyì yǐnshí qīngdàn .",
        wordChips = listOf("吃药:Chīyào", "期间:qījiān", "一定:yídìng", "要:yào", "注意:zhùyì", "饮食:yǐnshí", "清淡:qīngdàn", "。:."),
        correctAnswer = "吃药,期间,一定,要,注意,饮食,清淡,。",
        audioToSpeak = "服药期间请务必严格注意饮食清淡禁辛辣。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Perhatian & Dalam Hati)
    Exercise(
        id = "u45_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p1_m1", "注意", "zhùyì", "memperhatikan"),
            MatchPairItem("u45_s5_p1_m2", "心里", "xīnlǐ", "dalam hati"),
            MatchPairItem("u45_s5_p1_m3", "饮食", "yǐnshí", "pola makan"),
            MatchPairItem("u45_s5_p1_m4", "轻松", "qīngsōng", "santai lega")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (memperhatikan -> zhùyì)
    Exercise(
        id = "u45_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperhatikan",
        sentenceWithBlank = "注意 (________)",
        targetHanzi = "注意",
        targetPinyin = "zhùyì",
        correctAnswer = "zhuyi",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "注意"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar hasil periksa, di hatinya merasa lega.",
        targetHanzi = "听到 诊断 结果 ， 他 心里 感到 轻松 。",
        targetPinyin = "Tīngdào zhěnduàn jiéguǒ , tā xīnlǐ gǎndào qīngsōng .",
        wordChips = listOf("听到:Tīngdào", "诊断:zhěnduàn", "结果:jiéguǒ", "，:,", "他:tā", "心里:xīnlǐ", "感到:gǎndào", "轻松:qīngsōng", "。:."),
        correctAnswer = "听到,诊断,结果,，,他,心里,感到,轻松,。",
        illustrationRes = 0,
        audioToSpeak = "听到身体无恙的诊断结论，他心里感到一块石头落了地。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨天 路滑 ， 走路 一定 要 注意 安全 。",
        targetPinyin = "Yǔtiān lùhuá , zǒulù yídìng yào zhùyì ānquán .",
        targetTranslation = "Hari hujan jalan licin, berjalan harus berhati-hati.",
        correctAnswer = "Yǔtiān lùhuá , zǒulù yídìng yào zhùyì ānquán .\\n雨天 路滑 ， 走路 一定 要 注意 安全 。",
        options = listOf(
            "Yǔtiān lùhuá , zǒulù yídìng yào zhùyì ānquán .\\n雨天 路滑 ， 走路 一定 要 注意 安全 。",
            "Wùdà fēngkuáng , xíngchuán yídìng yào guānzhù qìxiàng .\\n雾大 风狂 ， 行船 一定 要 关注 气象 。",
            "Xuěhòu pōdǒu , dēngshān yídìng yào fángbèi huázhuì .\\n雪厚 坡陡 ， 登山 一定 要 防备 滑坠 。"
        ),
        audioToSpeak = "雨天路滑，走路一定要注意安全。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (心里 -> dalam hati)
    Exercise(
        id = "u45_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心里",
        targetPinyin = "xīnlǐ",
        targetTranslation = "dalam hati",
        correctAnswer = "dalam hati",
        audioToSpeak = "心里",
        pictureOptions = listOf(
            PictureOption("u45_s5_p1_opt7_1", "dalam hati", "", R.drawable.art_child_girl, true),
            PictureOption("u45_s5_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s5_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u45_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (dalam hati -> xīnlǐ)
    Exercise(
        id = "u45_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam hati",
        sentenceWithBlank = "心里 (________)",
        targetHanzi = "心里",
        targetPinyin = "xīnlǐ",
        correctAnswer = "xinli",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "心里"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di hati dia sering merindukan kesehatan orang tua.)
    Exercise(
        id = "u45_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam hati dia sering memikirkan kesehatan orang tuanya.",
        targetHanzi = "他 心里 常常 挂念 父母 的 健康 。",
        targetPinyin = "Tā xīnlǐ chángcháng guàniàn fùmǔ de jiànkāng .",
        wordChips = listOf("他:Tā", "心里:xīnlǐ", "常常:chángcháng", "挂念:guàniàn", "父母:fùmǔ", "的:de", "健康:jiànkāng", "。:."),
        correctAnswer = "他,心里,常常,挂念,父母,的,健康,。",
        audioToSpeak = "他心里常常挂念父母的健康。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Perhatian & Batin)
    Exercise(
        id = "u45_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p1_m10_1", "注意", "zhùyì", "memperhatikan"),
            MatchPairItem("u45_s5_p1_m10_2", "心里", "xīnlǐ", "dalam hati"),
            MatchPairItem("u45_s5_p1_m3", "安全", "ānquán", "keselamatan"),
            MatchPairItem("u45_s5_p1_m4", "挂念", "guàniàn", "memikirkan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (重要 -> penting)
    Exercise(
        id = "u45_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重要",
        targetPinyin = "zhòngyào",
        targetTranslation = "penting",
        correctAnswer = "penting",
        audioToSpeak = "重要",
        pictureOptions = listOf(
            PictureOption("u45_s5_p2_opt1", "penting", "", R.drawable.ic_med_comfort_healthy, true),
            PictureOption("u45_s5_p2_opt2", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dalam hidup kesehatan tubuh paling penting.)
    Exercise(
        id = "u45_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam hidup manusia kesehatan tubuh paling penting.",
        targetHanzi = "在 人生 中 ， 身体 健康 最 重要 。",
        targetPinyin = "Zài rénshēng zhōng , shēntǐ jiànkāng zuì zhòngyào .",
        wordChips = listOf("在:Zài", "人生:rénshēng", "中:zhōng", "，:,", "身体:shēntǐ", "健康:jiànkāng", "最:zuì", "重要:zhòngyào", "。:."),
        correctAnswer = "在,人生,中,，,身体,健康,最,重要,。",
        audioToSpeak = "在人的一生中，身体健康永远是最重要的财富。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Penting & Dampak)
    Exercise(
        id = "u45_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p2_m1", "重要", "zhòngyào", "penting / krusial"),
            MatchPairItem("u45_s5_p2_m2", "影响", "yǐngxiǎng", "dampak pengaruh"),
            MatchPairItem("u45_s5_p2_m3", "睡眠", "shuìmián", "tidur"),
            MatchPairItem("u45_s5_p2_m4", "财富", "cáifù", "kekayaan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (penting -> zhòngyào)
    Exercise(
        id = "u45_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penting",
        sentenceWithBlank = "重要 (________)",
        targetHanzi = "重要",
        targetPinyin = "zhòngyào",
        correctAnswer = "zhongyao",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "重要"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kurang tidur akan berdampak buruk pada imun tubuh.",
        targetHanzi = "缺少 睡眠 会 严重 影响 身体 免疫力 。",
        targetPinyin = "Quēshǎo shuìmián huì yánzhòng yǐngxiǎng shēntǐ miǎnyìlì .",
        wordChips = listOf("缺少:Quēshǎo", "睡眠:shuìmián", "会:huì", "严重:yánzhòng", "影响:yǐngxiǎng", "身体:shēntǐ", "免疫力:miǎnyìlì", "。:."),
        correctAnswer = "缺少,睡眠,会,严重,影响,身体,免疫力,。",
        illustrationRes = 0,
        audioToSpeak = "长期睡眠不足会对身体免疫力产生非常严重的不良影响。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 好 心情 对 健康 有 积极 影响 。",
        targetPinyin = "Bǎochí hǎo xīnqíng duì jiànkāng yǒu jījí yǐngxiǎng .",
        targetTranslation = "Menjaga suasana hati baik berdampak positif bagi kesehatan.",
        correctAnswer = "Bǎochí hǎo xīnqíng duì jiànkāng yǒu jījí yǐngxiǎng .\\n保持 好 心情 对 健康 有 积极 影响 。",
        options = listOf(
            "Bǎochí hǎo xīnqíng duì jiànkāng yǒu jījí yǐngxiǎng .\\n保持 好 心情 对 健康 有 积极 影响 。",
            "Jiānchí qín yùndòng duì tǐnéng yǒu xiǎnzhù tígāo .\\n坚持 勤 运动 对 体能 有 显著 提高 。",
            "Bǎochí héng yǐnshí duì wèicháng yǒu liánghǎo tiáolǐ .\\n保持 衡 饮食 对 胃肠 有 良好 调理 。"
        ),
        audioToSpeak = "保持好心情对健康有积极影响。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (影响 -> dampak / pengaruh)
    Exercise(
        id = "u45_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影响",
        targetPinyin = "yǐngxiǎng",
        targetTranslation = "dampak",
        correctAnswer = "dampak",
        audioToSpeak = "影响",
        pictureOptions = listOf(
            PictureOption("u45_s5_p2_opt7_1", "dampak", "", R.drawable.ic_med_bed_rest, true),
            PictureOption("u45_s5_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s5_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u45_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (dampak -> yǐngxiǎng)
    Exercise(
        id = "u45_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dampak / pengaruh",
        sentenceWithBlank = "影响 (________)",
        targetHanzi = "影响",
        targetPinyin = "yǐngxiǎng",
        correctAnswer = "yingxiang",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "影响"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Nutrisi baik sangat penting bagi pemulihan pasien.)
    Exercise(
        id = "u45_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nutrisi yang baik sangat penting bagi pemulihan pasien.",
        targetHanzi = "良好 营养 对 病人 康复 非常 重要 。",
        targetPinyin = "Liánghǎo yíngyǎng duì bìngrén kāngfù fēicháng zhòngyào .",
        wordChips = listOf("良好:Liánghǎo", "营养:yíngyǎng", "对:duì", "病人:bìngrén", "康复:kāngfù", "非常:fēicháng", "重要:zhòngyào", "。:."),
        correctAnswer = "良好,营养,对,病人,康复,非常,重要,。",
        audioToSpeak = "良好营养对病人康复非常重要。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kesehatan Bab 45)
    Exercise(
        id = "u45_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p2_m10_1", "病人", "bìngrén", "pasien"),
            MatchPairItem("u45_s5_p2_m10_2", "健康", "jiànkāng", "kesehatan"),
            MatchPairItem("u45_s5_p2_m3", "重要", "zhòngyào", "penting"),
            MatchPairItem("u45_s5_p2_m4", "影响", "yǐngxiǎng", "dampak / pengaruh")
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
    file_path = os.path.join(base_dir, f"Bab45Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab45Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab45Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 45 Stage 1 to 5 data files generated successfully!")
