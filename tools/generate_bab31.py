#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 31 Kotlin Data Files (Stage 1 to Stage 5)
Follows docs/EXERCISE_CONTRACT.md strictly:
- Rule 10: Listening exercises must have illustrationRes = 0
- Rule 13: Zero emoji (""), zero generic placeholders
- Rule 14: Use 2D cartoon expressive illustrations (art_*) and semantic icons
- Exact 1-to-1 token symmetry between targetHanzi and targetPinyin
"""

import os
import re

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

# Build all 5 stages for Bab 31
stages = {}

# =========================================================================
# STAGE 1: Pasangan Hidup & Pernikahan (爱人, 夫妻, 结婚, 姐妹)
# =========================================================================
k1_p1_q4 = make_keys("airen")
k1_p1_q8 = make_keys("fuqi")
k1_p2_q4 = make_keys("jiehun")
k1_p2_q8 = make_keys("jiemei")

check_tokens("他 和 爱人 感情 很 好。", "Tā hé àiren gǎnqíng hěn hǎo.")
check_tokens("他们 是 一 对 年轻 的 夫妻。", "Tāmen shì yí duì niánqīng de fūqī.")
check_tokens("那 对 夫妻 非常 幸福。", "Nà duì fūqī fēicháng xìngfú.")
check_tokens("那 对 夫妻 不 太 幸福。", "Nà duì fūqī bú tài xìngfú.")
check_tokens("那 两 个 人 非常 幸福。", "Nà liǎng gè rén fēicháng xìngfú.")
check_tokens("我 的 爱人 在 医院 工作。", "Wǒ de àiren zài yīyuàn gōngzuò.")

check_tokens("我 哥哥 下 个 月 要 结婚 了。", "Wǒ gēge xià gè yuè yào jiéhūn le.")
check_tokens("她们 俩 就 像 亲 姐妹 一样。", "Tāmen liǎ jiù xiàng qīn jiěmèi yíyàng.")
check_tokens("你 打算 什么 时候 结婚 ？", "Nǐ dǎsuàn shénme shíhou jiéhūn ?")
check_tokens("你 打算 什么时候 去 结婚 ？", "Nǐ dǎsuàn shénmeshíhou qù jiéhūn ?")
check_tokens("他 打算 明年 准备 结婚 。", "Tā dǎsuàn míngnián zhǔnbèi jiéhūn .")
check_tokens("她们 姐妹 关系 非常 好。", "Tāmen jiěmèi guānxì fēicháng hǎo.")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (爱人 -> pasangan)
    Exercise(
        id = "u31_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan",
        correctAnswer = "pasangan",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s1_p1_opt1", "pasangan", "", R.drawable.art_person_guru, true),
            PictureOption("u31_s1_p1_opt2", "suami", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u31_s1_p1_opt3", "istri", "", R.drawable.ic_work_lady, false),
            PictureOption("u31_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dia dan pasangannya memiliki hubungan sangat baik.)
    Exercise(
        id = "u31_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia dan pasangannya memiliki hubungan sangat baik.",
        targetHanzi = "他 和 爱人 感情 很 好。",
        targetPinyin = "Tā hé àiren gǎnqíng hěn hǎo.",
        wordChips = listOf("他:tā", "和:hé", "爱人:àiren", "感情:gǎnqíng", "很:hěn", "好。:hǎo.", "夫妻:fūqī"),
        correctAnswer = "他,和,爱人,感情,很,好。",
        audioToSpeak = "他和爱人感情很好。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pasangan & Pasutri)
    Exercise(
        id = "u31_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s1_p1_m1", "爱人", "àiren", "pasangan"),
            MatchPairItem("u31_s1_p1_m2", "夫妻", "fūqī", "suami istri"),
            MatchPairItem("u31_s1_p1_m3", "感情", "gǎnqíng", "hubungan perasaan"),
            MatchPairItem("u31_s1_p1_m4", "很好", "hěn hǎo", "sangat baik")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (pasangan -> àiren)
    Exercise(
        id = "u31_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasangan",
        sentenceWithBlank = "爱人 (________)",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        correctAnswer = "airen",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "爱人"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka adalah sepasang suami istri muda.",
        targetHanzi = "他们 是 一 对 年轻 的 夫妻。",
        targetPinyin = "Tāmen shì yí duì niánqīng de fūqī.",
        wordChips = listOf("他们:tāmen", "是:shì", "一:yí", "对:duì", "年轻:niánqīng", "的:de", "夫妻。:fūqī.", "爱人:àiren"),
        correctAnswer = "他们,是,一,对,年轻,的,夫妻。",
        illustrationRes = 0,
        audioToSpeak = "他们是一对年轻的夫妻。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 对 夫妻 非常 幸福。",
        targetPinyin = "Nà duì fūqī fēicháng xìngfú.",
        targetTranslation = "Pasangan suami istri itu sangat bahagia.",
        correctAnswer = "Nà duì fūqī fēicháng xìngfú.\\n那 对 夫妻 非常 幸福。",
        options = listOf(
            "Nà duì fūqī fēicháng xìngfú.\\n那 对 夫妻 非常 幸福。",
            "Nà duì fūqī bú tài xìngfú.\\n那 对 夫妻 不 太 幸福。",
            "Nà liǎng gè rén fēicháng xìngfú.\\n那 两 个 人 非常 幸福。"
        ),
        audioToSpeak = "那对夫妻非常幸福。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (夫妻 -> suami istri)
    Exercise(
        id = "u31_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s1_p1_opt7_1", "suami istri", "", R.drawable.ic_fam_family_group, true),
            PictureOption("u31_s1_p1_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s1_p1_opt7_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u31_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (suami istri -> fūqī)
    Exercise(
        id = "u31_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suami istri",
        sentenceWithBlank = "夫妻 (________)",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        correctAnswer = "fuqi",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "夫妻"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Pasangan saya bekerja di rumah sakit.)
    Exercise(
        id = "u31_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pasangan saya bekerja di rumah sakit.",
        targetHanzi = "我 的 爱人 在 医院 工作。",
        targetPinyin = "Wǒ de àiren zài yīyuàn gōngzuò.",
        wordChips = listOf("我:wǒ", "的:de", "爱人:àiren", "在:zài", "医院:yīyuàn", "工作。:gōngzuò.", "学校:xuéxiào"),
        correctAnswer = "我,的,爱人,在,医院,工作。",
        audioToSpeak = "我的爱人在医院工作。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pasangan & Pasutri)
    Exercise(
        id = "u31_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s1_p1_m10_1", "爱人", "àiren", "pasangan"),
            MatchPairItem("u31_s1_p1_m10_2", "夫妻", "fūqī", "suami istri"),
            MatchPairItem("u31_s1_p1_m10_3", "医院", "yīyuàn", "rumah sakit"),
            MatchPairItem("u31_s1_p1_m10_4", "工作", "gōngzuò", "bekerja")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (结婚 -> menikah)
    Exercise(
        id = "u31_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结婚",
        targetPinyin = "jiéhūn",
        targetTranslation = "menikah",
        correctAnswer = "menikah",
        audioToSpeak = "结婚",
        pictureOptions = listOf(
            PictureOption("u31_s1_p2_opt1", "menikah", "", R.drawable.ic_fam_family_group, true),
            PictureOption("u31_s1_p2_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s1_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kakak laki-laki saya bulan depan akan menikah.)
    Exercise(
        id = "u31_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-laki saya bulan depan akan menikah.",
        targetHanzi = "我 哥哥 下 个 月 要 结婚 了。",
        targetPinyin = "Wǒ gēge xià gè yuè yào jiéhūn le.",
        wordChips = listOf("我:wǒ", "哥哥:gēge", "下:xià", "个:gè", "月:yuè", "要:yào", "结婚:jiéhūn", "了。:le.", "姐妹:jiěmèi"),
        correctAnswer = "我,哥哥,下,个,月,要,结婚,了。",
        audioToSpeak = "我哥哥下个月要结婚了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menikah & Saudari)
    Exercise(
        id = "u31_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s1_p2_m1", "结婚", "jiéhūn", "menikah"),
            MatchPairItem("u31_s1_p2_m2", "姐妹", "jiěmèi", "saudari perempuan"),
            MatchPairItem("u31_s1_p2_m3", "哥哥", "gēge", "kakak laki-laki"),
            MatchPairItem("u31_s1_p2_m4", "下个月", "xià gè yuè", "bulan depan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (menikah -> jiéhūn)
    Exercise(
        id = "u31_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menikah",
        sentenceWithBlank = "结婚 (________)",
        targetHanzi = "结婚",
        targetPinyin = "jiéhūn",
        correctAnswer = "jiehun",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "结婚"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka berdua seperti saudara kandung perempuan.",
        targetHanzi = "她们 俩 就 像 亲 姐妹 一样。",
        targetPinyin = "Tāmen liǎ jiù xiàng qīn jiěmèi yíyàng.",
        wordChips = listOf("她们:tāmen", "俩:liǎ", "就:jiù", "像:xiàng", "亲:qīn", "姐妹:jiěmèi", "一样。:yíyàng.", "爱人:àiren"),
        correctAnswer = "她们,俩,就,像,亲,姐妹,一样。",
        illustrationRes = 0,
        audioToSpeak = "她们俩就像亲姐妹一样。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 打算 什么 时候 结婚 ？",
        targetPinyin = "Nǐ dǎsuàn shénme shíhou jiéhūn ?",
        targetTranslation = "Kapan kamu berencana untuk menikah?",
        correctAnswer = "Nǐ dǎsuàn shénme shíhou jiéhūn ?\\n你 打算 什么 时候 结婚 ？",
        options = listOf(
            "Nǐ dǎsuàn shénme shíhou jiéhūn ?\\n你 打算 什么 时候 结婚 ？",
            "Nǐ dǎsuàn shénmeshíhou qù jiéhūn ?\\n你 打算 什么时候 去 结婚 ？",
            "Tā dǎsuàn míngnián zhǔnbèi jiéhūn .\\n他 打算 明年 准备 结婚 。"
        ),
        audioToSpeak = "你打算什么时候结婚？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (姐妹 -> saudari perempuan)
    Exercise(
        id = "u31_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姐妹",
        targetPinyin = "jiěmèi",
        targetTranslation = "saudari perempuan",
        correctAnswer = "saudari perempuan",
        audioToSpeak = "姐妹",
        pictureOptions = listOf(
            PictureOption("u31_s1_p2_opt7_1", "saudari perempuan", "", R.drawable.ic_two_friends, true),
            PictureOption("u31_s1_p2_opt7_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s1_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u31_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (saudari perempuan -> jiěmèi)
    Exercise(
        id = "u31_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saudari perempuan",
        sentenceWithBlank = "姐妹 (________)",
        targetHanzi = "姐妹",
        targetPinyin = "jiěmèi",
        correctAnswer = "jiemei",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "姐妹"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Hubungan saudari mereka sangat baik.)
    Exercise(
        id = "u31_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hubungan saudari mereka sangat baik.",
        targetHanzi = "她们 姐妹 关系 非常 好。",
        targetPinyin = "Tāmen jiěmèi guānxì fēicháng hǎo.",
        wordChips = listOf("她们:tāmen", "姐妹:jiěmèi", "关系:guānxì", "非常:fēicháng", "好。:hǎo.", "结婚:jiéhūn"),
        correctAnswer = "她们,姐妹,关系,非常,好。",
        audioToSpeak = "她们姐妹关系非常好。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menikah & Saudari)
    Exercise(
        id = "u31_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s1_p2_m10_1", "结婚", "jiéhūn", "menikah"),
            MatchPairItem("u31_s1_p2_m10_2", "姐妹", "jiěmèi", "saudari perempuan"),
            MatchPairItem("u31_s1_p2_m10_3", "打算", "dǎsuàn", "berencana"),
            MatchPairItem("u31_s1_p2_m10_4", "亲密", "qīnmì", "akrab / dekat")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Kerabat & Sapaan Sopan (阿姨, 叔叔, 大人, 老人)
# =========================================================================
k2_p1_q4 = make_keys("ayi")
k2_p1_q8 = make_keys("shushu")
k2_p2_q4 = make_keys("daren")
k2_p2_q8 = make_keys("laoren")

check_tokens("阿姨 做饭 非常 好吃。", "Āyí zuòfàn fēicháng hǎochī.")
check_tokens("叔叔 从 国外 回来 看 我们。", "Shūshu cóng guówài huílái kàn wǒmen.")
check_tokens("阿姨 您好 ， 最近 身体 好 吗 ？", "Āyí nínhǎo , zuìjìn shēntǐ hǎo ma ?")
check_tokens("叔叔 您好 ， 最近 工作 忙 吗 ？", "Shūshu nínhǎo , zuìjìn gōngzuò máng ma ?")
check_tokens("阿姨 您好 ， 今天 身体 好 吗 ？", "Āyí nínhǎo , jīntiān shēntǐ hǎo ma ?")
check_tokens("我 叔叔 在 那 家 公司 工作。", "Wǒ shūshu zài nà jiā gōngsī gōngzuò.")

check_tokens("这个 问题 连 大人 都 觉得 难。", "Zhège wèntí lián dàren dōu juéde nán.")
check_tokens("我们 应该 尊敬 身边 的 老人。", "Wǒmen yīnggāi zūnjìng shēnbiān de lǎorén.")
check_tokens("在 公交车 上 要 给 老人 让座。", "Zài gōngjiāochē shang yào gěi lǎorén ràngzuò.")
check_tokens("在 地铁 上 要 给 老人 让座。", "Zài dìtiě shang yào gěi lǎorén ràngzuò.")
check_tokens("在 房间 里 要 给 老人 让座。", "Zài fángjiān lǐ yào gěi lǎorén ràngzuò.")
check_tokens("那个 小孩儿 像 大人 一样 说话。", "Nàge xiǎoháiér xiàng dàren yíyàng shuōhuà.")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (阿姨 -> bibi / tante)
    Exercise(
        id = "u31_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阿姨",
        targetPinyin = "āyí",
        targetTranslation = "bibi / tante",
        correctAnswer = "bibi / tante",
        audioToSpeak = "阿姨",
        pictureOptions = listOf(
            PictureOption("u31_s2_p1_opt1", "bibi / tante", "", R.drawable.ic_fam_mother, true),
            PictureOption("u31_s2_p1_opt2", "paman", "", R.drawable.ic_fam_father, false),
            PictureOption("u31_s2_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Bibi memasak sangat enak.)
    Exercise(
        id = "u31_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bibi memasak sangat enak.",
        targetHanzi = "阿姨 做饭 非常 好吃。",
        targetPinyin = "Āyí zuòfàn fēicháng hǎochī.",
        wordChips = listOf("阿姨:āyí", "做饭:zuòfàn", "非常:fēicháng", "好吃。:hǎochī.", "叔叔:shūshu"),
        correctAnswer = "阿姨,做饭,非常,好吃。",
        audioToSpeak = "阿姨做饭非常好吃。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bibi & Paman)
    Exercise(
        id = "u31_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s2_p1_m1", "阿姨", "āyí", "bibi / tante"),
            MatchPairItem("u31_s2_p1_m2", "叔叔", "shūshu", "paman"),
            MatchPairItem("u31_s2_p1_m3", "做饭", "zuòfàn", "memasak"),
            MatchPairItem("u31_s2_p1_m4", "好吃", "hǎochī", "enak")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (bibi -> āyí)
    Exercise(
        id = "u31_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bibi / tante",
        sentenceWithBlank = "阿姨 (________)",
        targetHanzi = "阿姨",
        targetPinyin = "āyí",
        correctAnswer = "ayi",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "阿姨"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Paman datang dari luar negeri menjenguk kami.",
        targetHanzi = "叔叔 从 国外 回来 看 我们。",
        targetPinyin = "Shūshu cóng guówài huílái kàn wǒmen.",
        wordChips = listOf("叔叔:shūshu", "从:cóng", "国外:guówài", "回来:huílái", "看:kàn", "我们。:wǒmen.", "阿姨:āyí"),
        correctAnswer = "叔叔,从,国外,回来,看,我们。",
        illustrationRes = 0,
        audioToSpeak = "叔叔从国外回来看我们。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阿姨 您好 ， 最近 身体 好 吗 ？",
        targetPinyin = "Āyí nínhǎo , zuìjìn shēntǐ hǎo ma ?",
        targetTranslation = "Halo Bibi, bagaimana kesehatan Anda akhir-akhir ini?",
        correctAnswer = "Āyí nínhǎo , zuìjìn shēntǐ hǎo ma ?\\n阿姨 您好 ， 最近 身体 好 吗 ？",
        options = listOf(
            "Āyí nínhǎo , zuìjìn shēntǐ hǎo ma ?\\n阿姨 您好 ， 最近 身体 好 吗 ？",
            "Shūshu nínhǎo , zuìjìn gōngzuò máng ma ?\\n叔叔 您好 ， 最近 工作 忙 吗 ？",
            "Āyí nínhǎo , jīntiān shēntǐ hǎo ma ?\\n阿姨 您好 ， 今天 身体 好 吗 ？"
        ),
        audioToSpeak = "阿姨您好，最近身体好吗？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (叔叔 -> paman)
    Exercise(
        id = "u31_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叔叔",
        targetPinyin = "shūshu",
        targetTranslation = "paman",
        correctAnswer = "paman",
        audioToSpeak = "叔叔",
        pictureOptions = listOf(
            PictureOption("u31_s2_p1_opt7_1", "paman", "", R.drawable.ic_fam_father, true),
            PictureOption("u31_s2_p1_opt7_2", "bibi", "", R.drawable.ic_fam_mother, false),
            PictureOption("u31_s2_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u31_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (paman -> shūshu)
    Exercise(
        id = "u31_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paman",
        sentenceWithBlank = "叔叔 (________)",
        targetHanzi = "叔叔",
        targetPinyin = "shūshu",
        correctAnswer = "shushu",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "叔叔"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Paman saya bekerja di perusahaan itu.)
    Exercise(
        id = "u31_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paman saya bekerja di perusahaan itu.",
        targetHanzi = "我 叔叔 在 那 家 公司 工作。",
        targetPinyin = "Wǒ shūshu zài nà jiā gōngsī gōngzuò.",
        wordChips = listOf("我:wǒ", "叔叔:shūshu", "在:zài", "那:nà", "家:jiā", "公司:gōngsī", "工作。:gōngzuò.", "医院:yīyuàn"),
        correctAnswer = "我,叔叔,在,那,家,公司,工作。",
        audioToSpeak = "我叔叔在那家公司工作。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bibi & Paman)
    Exercise(
        id = "u31_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s2_p1_m10_1", "阿姨", "āyí", "bibi / tante"),
            MatchPairItem("u31_s2_p1_m10_2", "叔叔", "shūshu", "paman"),
            MatchPairItem("u31_s2_p1_m10_3", "国外", "guówài", "luar negeri"),
            MatchPairItem("u31_s2_p1_m10_4", "公司", "gōngsī", "perusahaan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (大人 -> orang dewasa)
    Exercise(
        id = "u31_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大人",
        targetPinyin = "dàren",
        targetTranslation = "orang dewasa",
        correctAnswer = "orang dewasa",
        audioToSpeak = "大人",
        pictureOptions = listOf(
            PictureOption("u31_s2_p2_opt1", "orang dewasa", "", R.drawable.ic_work_gentleman, true),
            PictureOption("u31_s2_p2_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s2_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u31_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Masalah ini bahkan orang dewasa pun merasa sulit.)
    Exercise(
        id = "u31_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masalah ini bahkan orang dewasa pun merasa sulit.",
        targetHanzi = "这个 问题 连 大人 都 觉得 难。",
        targetPinyin = "Zhège wèntí lián dàren dōu juéde nán.",
        wordChips = listOf("这个:zhège", "问题:wèntí", "连:lián", "大人:dàren", "都:dōu", "觉得:juéde", "难。:nán.", "老人:lǎorén"),
        correctAnswer = "这个,问题,连,大人,都,觉得,难。",
        audioToSpeak = "这个问题连大人都觉得难。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Dewasa & Lansia)
    Exercise(
        id = "u31_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s2_p2_m1", "大人", "dàren", "orang dewasa"),
            MatchPairItem("u31_s2_p2_m2", "老人", "lǎorén", "orang tua / lansia"),
            MatchPairItem("u31_s2_p2_m3", "问题", "wèntí", "masalah"),
            MatchPairItem("u31_s2_p2_m4", "觉得", "juéde", "merasa")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (orang dewasa -> dàren)
    Exercise(
        id = "u31_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang dewasa",
        sentenceWithBlank = "大人 (________)",
        targetHanzi = "大人",
        targetPinyin = "dàren",
        correctAnswer = "daren",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "大人"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menghormati orang tua di sekitar kita.",
        targetHanzi = "我们 应该 尊敬 身边 的 老人。",
        targetPinyin = "Wǒmen yīnggāi zūnjìng shēnbiān de lǎorén.",
        wordChips = listOf("我们:wǒmen", "应该:yīnggāi", "尊敬:zūnjìng", "身边:shēnbiān", "的:de", "老人。:lǎorén.", "大人:dàren"),
        correctAnswer = "我们,应该,尊敬,身边,的,老人。",
        illustrationRes = 0,
        audioToSpeak = "我们应该尊敬身边的老人。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 公交车 上 要 给 老人 让座。",
        targetPinyin = "Zài gōngjiāochē shang yào gěi lǎorén ràngzuò.",
        targetTranslation = "Di dalam bus kita harus memberi tempat duduk untuk lansia.",
        correctAnswer = "Zài gōngjiāochē shang yào gěi lǎorén ràngzuò.\\n在 公交车 上 要 给 老人 让座。",
        options = listOf(
            "Zài gōngjiāochē shang yào gěi lǎorén ràngzuò.\\n在 公交车 上 要 给 老人 让座。",
            "Zài dìtiě shang yào gěi lǎorén ràngzuò.\\n在 地铁 上 要 给 老人 让座。",
            "Zài fángjiān lǐ yào gěi lǎorén ràngzuò.\\n在 房间 里 要 给 老人 让座。"
        ),
        audioToSpeak = "在公交车上要给老人让座。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (老人 -> orang tua / lansia)
    Exercise(
        id = "u31_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老人",
        targetPinyin = "lǎorén",
        targetTranslation = "orang tua / lansia",
        correctAnswer = "orang tua / lansia",
        audioToSpeak = "老人",
        pictureOptions = listOf(
            PictureOption("u31_s2_p2_opt7_1", "orang tua / lansia", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u31_s2_p2_opt7_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u31_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (lansia -> lǎorén)
    Exercise(
        id = "u31_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang tua / lansia",
        sentenceWithBlank = "老人 (________)",
        targetHanzi = "老人",
        targetPinyin = "lǎorén",
        correctAnswer = "laoren",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "老人"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Bocah itu berbicara seperti orang dewasa.)
    Exercise(
        id = "u31_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bocah itu berbicara seperti orang dewasa.",
        targetHanzi = "那个 小孩儿 像 大人 一样 说话。",
        targetPinyin = "Nàge xiǎoháiér xiàng dàren yíyàng shuōhuà.",
        wordChips = listOf("那个:nàge", "小孩儿:xiǎoháiér", "像:xiàng", "大人:dàren", "一样:yíyàng", "说话。:shuōhuà.", "老人:lǎorén"),
        correctAnswer = "那个,小孩儿,像,大人,一样,说话。",
        audioToSpeak = "那个小孩儿像大人一样说话。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Dewasa & Lansia)
    Exercise(
        id = "u31_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s2_p2_m10_1", "大人", "dàren", "orang dewasa"),
            MatchPairItem("u31_s2_p2_m10_2", "老人", "lǎorén", "orang tua / lansia"),
            MatchPairItem("u31_s2_p2_m10_3", "应该", "yīnggāi", "seharusnya"),
            MatchPairItem("u31_s2_p2_m10_4", "说话", "shuōhuà", "berbicara")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Panggilan Komunitas & Gender (男人, 女人, 男生, 女生)
# =========================================================================
k3_p1_q4 = make_keys("nanren")
k3_p1_q8 = make_keys("nvren")
k3_p2_q4 = make_keys("nansheng")
k3_p2_q8 = make_keys("nvsheng")

check_tokens("那个 高 个子 的 男人 是 谁 ？", "Nàge gāo gèzi de nánrén shì shéi ?")
check_tokens("这 家 店 专门 卖 女人 的 衣服。", "Zhè jiā diàn zhuānmén mài nǚrén de yīfu.")
check_tokens("男人 和 女人 都 应该 互相 尊重。", "Nánrén hé nǚrén dōu yīnggāi hùxiāng zūnzhòng.")
check_tokens("男人 和 女人 都 喜欢 踢 足球。", "Nánrén hé nǚrén dōu xǐhuan tī zúqiú.")
check_tokens("老人 和 小孩 都 应该 互相 照顾。", "Lǎorén hé xiǎohái dōu yīnggāi hùxiāng zhàogù.")
check_tokens("那个 女人 是 我们 的 汉语 老师。", "Nàge nǚrén shì wǒmen de Hànyǔ lǎoshī.")

check_tokens("班 里 的 男生 都 喜欢 踢 足球。", "Bān lǐ de nánshēng dōu xǐhuan tī zúqiú.")
check_tokens("图书馆 里 有 很 多 女生 在 看书。", "Túshūguǎn lǐ yǒu hěn duō nǚshēng zài kànshū.")
check_tokens("我们 班 有 二十 个 男生 和 二十 个 女生。", "Wǒmen bān yǒu èrshí gè nánshēng hé èrshí gè nǚshēng.")
check_tokens("我们 班 有 十 个 男生 和 二十 个 女生。", "Wǒmen bān yǒu shí gè nánshēng hé èrshí gè nǚshēng.")
check_tokens("学校 里 有 很多 男人 和 很多 女人 。", "Xuéxiào lǐ yǒu hěnduō nánrén hé hěnduō nǚrén .")
check_tokens("那个 女生 唱歌 唱 得 很 好听。", "Nàge nǚshēng chànggē chàng de hěn hǎotīng.")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (男人 -> pria dewasa)
    Exercise(
        id = "u31_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男人",
        targetPinyin = "nánrén",
        targetTranslation = "pria dewasa",
        correctAnswer = "pria dewasa",
        audioToSpeak = "男人",
        pictureOptions = listOf(
            PictureOption("u31_s3_p1_opt1", "pria dewasa", "", R.drawable.ic_work_gentleman, true),
            PictureOption("u31_s3_p1_opt2", "wanita dewasa", "", R.drawable.ic_work_lady, false),
            PictureOption("u31_s3_p1_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u31_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pria bertubuh tinggi itu siapa?)
    Exercise(
        id = "u31_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pria bertubuh tinggi itu siapa?",
        targetHanzi = "那个 高 个子 的 男人 是 谁 ？",
        targetPinyin = "Nàge gāo gèzi de nánrén shì shéi ?",
        wordChips = listOf("那个:nàge", "高:gāo", "个子:gèzi", "的:de", "男人:nánrén", "是:shì", "谁？:shéi?", "女人:nǚrén"),
        correctAnswer = "那个,高,个子,的,男人,是,谁？",
        audioToSpeak = "那个高个子的男人是谁？"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pria & Wanita)
    Exercise(
        id = "u31_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s3_p1_m1", "男人", "nánrén", "pria dewasa"),
            MatchPairItem("u31_s3_p1_m2", "女人", "nǚrén", "wanita dewasa"),
            MatchPairItem("u31_s3_p1_m3", "高个子", "gāo gèzi", "tubuh tinggi"),
            MatchPairItem("u31_s3_p1_m4", "是谁", "shì shéi", "siapakah")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (pria dewasa -> nánrén)
    Exercise(
        id = "u31_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pria dewasa",
        sentenceWithBlank = "男人 (________)",
        targetHanzi = "男人",
        targetPinyin = "nánrén",
        correctAnswer = "nanren",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "男人"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko ini khusus menjual pakaian wanita.",
        targetHanzi = "这 家 店 专门 卖 女人 的 衣服。",
        targetPinyin = "Zhè jiā diàn zhuānmén mài nǚrén de yīfu.",
        wordChips = listOf("这:zhè", "家:jiā", "店:diàn", "专门:zhuānmén", "卖:mài", "女人:nǚrén", "的:de", "衣服。:yīfu.", "男人:nánrén"),
        correctAnswer = "这,家,店,专门,卖,女人,的,衣服。",
        illustrationRes = 0,
        audioToSpeak = "这家店专门卖女人的衣服。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "男人 和 女人 都 应该 互相 尊重。",
        targetPinyin = "Nánrén hé nǚrén dōu yīnggāi hùxiāng zūnzhòng.",
        targetTranslation = "Pria dan wanita sama-sama harus saling menghormati.",
        correctAnswer = "Nánrén hé nǚrén dōu yīnggāi hùxiāng zūnzhòng.\\n男人 和 女人 都 应该 互相 尊重。",
        options = listOf(
            "Nánrén hé nǚrén dōu yīnggāi hùxiāng zūnzhòng.\\n男人 和 女人 都 应该 互相 尊重。",
            "Nánrén hé nǚrén dōu xǐhuan tī zúqiú.\\n男人 和 女人 都 喜欢 踢 足球。",
            "Lǎorén hé xiǎohái dōu yīnggāi hùxiāng zhàogù.\\n老人 和 小孩 都 应该 互相 照顾。"
        ),
        audioToSpeak = "男人和女人都应该互相尊重。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (女人 -> wanita dewasa)
    Exercise(
        id = "u31_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女人",
        targetPinyin = "nǚrén",
        targetTranslation = "wanita dewasa",
        correctAnswer = "wanita dewasa",
        audioToSpeak = "女人",
        pictureOptions = listOf(
            PictureOption("u31_s3_p1_opt7_1", "wanita dewasa", "", R.drawable.ic_work_lady, true),
            PictureOption("u31_s3_p1_opt7_2", "pria dewasa", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u31_s3_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u31_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (wanita dewasa -> nǚrén)
    Exercise(
        id = "u31_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wanita dewasa",
        sentenceWithBlank = "女人 (________)",
        targetHanzi = "女人",
        targetPinyin = "nǚrén",
        correctAnswer = "nvren",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "女人"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Wanita itu adalah guru bahasa Mandarin kami.)
    Exercise(
        id = "u31_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wanita itu adalah guru bahasa Mandarin kami.",
        targetHanzi = "那个 女人 是 我们 的 汉语 老师。",
        targetPinyin = "Nàge nǚrén shì wǒmen de Hànyǔ lǎoshī.",
        wordChips = listOf("那个:nàge", "女人:nǚrén", "是:shì", "我们:wǒmen", "的:de", "汉语:Hànyǔ", "老师。:lǎoshī.", "男人:nánrén"),
        correctAnswer = "那个,女人,是,我们,的,汉语,老师。",
        audioToSpeak = "那个女人是我们的汉语老师。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pria & Wanita)
    Exercise(
        id = "u31_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s3_p1_m10_1", "男人", "nánrén", "pria dewasa"),
            MatchPairItem("u31_s3_p1_m10_2", "女人", "nǚrén", "wanita dewasa"),
            MatchPairItem("u31_s3_p1_m10_3", "专门", "zhuānmén", "khusus"),
            MatchPairItem("u31_s3_p1_m10_4", "衣服", "yīfu", "pakaian")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (男生 -> murid laki-laki)
    Exercise(
        id = "u31_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男生",
        targetPinyin = "nánshēng",
        targetTranslation = "murid laki-laki",
        correctAnswer = "murid laki-laki",
        audioToSpeak = "男生",
        pictureOptions = listOf(
            PictureOption("u31_s3_p2_opt1", "murid laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u31_s3_p2_opt2", "murid perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u31_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Semua murid laki-laki di kelas suka bermain sepak bola.)
    Exercise(
        id = "u31_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua murid laki-laki di kelas suka main sepak bola.",
        targetHanzi = "班 里 的 男生 都 喜欢 踢 足球。",
        targetPinyin = "Bān lǐ de nánshēng dōu xǐhuan tī zúqiú.",
        wordChips = listOf("班:bān", "里:lǐ", "的:de", "男生:nánshēng", "都:dōu", "喜欢:xǐhuan", "踢:tī", "足球。:zúqiú.", "女生:nǚshēng"),
        correctAnswer = "班,里,的,男生,都,喜欢,踢,足球。",
        audioToSpeak = "班里的男生都喜欢踢足球。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Murid Cowok & Cewek)
    Exercise(
        id = "u31_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s3_p2_m1", "男生", "nánshēng", "murid laki-laki"),
            MatchPairItem("u31_s3_p2_m2", "女生", "nǚshēng", "murid perempuan"),
            MatchPairItem("u31_s3_p2_m3", "班里", "bān lǐ", "di kelas"),
            MatchPairItem("u31_s3_p2_m4", "足球", "zúqiú", "sepak bola")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (murid laki-laki -> nánshēng)
    Exercise(
        id = "u31_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "murid laki-laki",
        sentenceWithBlank = "男生 (________)",
        targetHanzi = "男生",
        targetPinyin = "nánshēng",
        correctAnswer = "nansheng",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "男生"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak murid perempuan membaca buku di perpustakaan.",
        targetHanzi = "图书馆 里 有 很 多 女生 在 看书。",
        targetPinyin = "Túshūguǎn lǐ yǒu hěn duō nǚshēng zài kànshū.",
        wordChips = listOf("图书馆:túshūguǎn", "里:lǐ", "有:yǒu", "很:hěn", "多:duō", "女生:nǚshēng", "在:zài", "看书。:kànshū.", "男生:nánshēng"),
        correctAnswer = "图书馆,里,有,很,多,女生,在,看书。",
        illustrationRes = 0,
        audioToSpeak = "图书馆里有很多女生在看书。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班 有 二十 个 男生 和 二十 个 女生。",
        targetPinyin = "Wǒmen bān yǒu èrshí gè nánshēng hé èrshí gè nǚshēng.",
        targetTranslation = "Kelas kami memiliki 20 murid laki-laki dan 20 murid perempuan.",
        correctAnswer = "Wǒmen bān yǒu èrshí gè nánshēng hé èrshí gè nǚshēng.\\n我们 班 有 二十 个 男生 和 二十 个 女生。",
        options = listOf(
            "Wǒmen bān yǒu èrshí gè nánshēng hé èrshí gè nǚshēng.\\n我们 班 有 二十 个 男生 和 二十 个 女生。",
            "Wǒmen bān yǒu shí gè nánshēng hé èrshí gè nǚshēng.\\n我们 班 有 十 个 男生 和 二十 个 女生。",
            "Xuéxiào lǐ yǒu hěnduō nánrén hé hěnduō nǚrén .\\n学校 里 有 很多 男人 和 很多 女人 。"
        ),
        audioToSpeak = "我们班有二十个男生和二十个女生。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (女生 -> murid perempuan)
    Exercise(
        id = "u31_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女生",
        targetPinyin = "nǚshēng",
        targetTranslation = "murid perempuan",
        correctAnswer = "murid perempuan",
        audioToSpeak = "女生",
        pictureOptions = listOf(
            PictureOption("u31_s3_p2_opt7_1", "murid perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u31_s3_p2_opt7_2", "murid laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s3_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u31_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (murid perempuan -> nǚshēng)
    Exercise(
        id = "u31_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "murid perempuan",
        sentenceWithBlank = "女生 (________)",
        targetHanzi = "女生",
        targetPinyin = "nǚshēng",
        correctAnswer = "nvsheng",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "女生"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Murid perempuan itu bernyanyi sangat merdu.)
    Exercise(
        id = "u31_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Murid perempuan itu bernyanyi sangat merdu.",
        targetHanzi = "那个 女生 唱歌 唱 得 很 好听。",
        targetPinyin = "Nàge nǚshēng chànggē chàng de hěn hǎotīng.",
        wordChips = listOf("那个:nàge", "女生:nǚshēng", "唱歌:chànggē", "唱:chàng", "得:de", "很:hěn", "好听。:hǎotīng.", "男生:nánshēng"),
        correctAnswer = "那个,女生,唱歌,唱,得,很,好听。",
        audioToSpeak = "那个女生唱歌唱得很好听。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Murid Cowok & Cewek)
    Exercise(
        id = "u31_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s3_p2_m10_1", "男生", "nánshēng", "murid laki-laki"),
            MatchPairItem("u31_s3_p2_m10_2", "女生", "nǚshēng", "murid perempuan"),
            MatchPairItem("u31_s3_p2_m10_3", "图书馆", "túshūguǎn", "perpustakaan"),
            MatchPairItem("u31_s3_p2_m10_4", "好听", "hǎotīng", "merdu didengar")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Lingkungan Bertetangga & Kebersamaan (邻居, 别人, 咱们, 身边)
# =========================================================================
k4_p1_q4 = make_keys("linju")
k4_p1_q8 = make_keys("bieren")
k4_p2_q4 = make_keys("zanmen")
k4_p2_q8 = make_keys("shenbian")

check_tokens("新 搬来 的 邻居 非常 热情 友善。", "Xīn bānlái de línjū fēicháng rèqíng yǒushàn.")
check_tokens("我们 不 能 随便 拿 别人 的 东西。", "Wǒmen bù néng suíbiàn ná biérén de dōngxi.")
check_tokens("我们 要 学会 尊重 别人 的 想法。", "Wǒmen yào xuéhuì zūnzhòng biérén de xiǎngfǎ.")
check_tokens("我们 要 学会 照顾 身边 的 朋友。", "Wǒmen yào xuéhuì zhàogù shēnbiān de péngyou.")
check_tokens("他们 常常 帮助 邻居 解决 难题 。", "Tāmen chángcháng bāngzhù línjū jiějué nántí .")
check_tokens("邻居 常常 帮 我们 照顾 花草。", "Línjū chángcháng bāng wǒmen zhàogù huācǎo.")

check_tokens("咱们 一起 去 吃 午饭 吧。", "Zánmen yìqǐ qù chī wǔfàn ba.")
check_tokens("好 朋友 一直 陪伴 在 我 身边。", "Hǎo péngyou yìzhí péibàn zài wǒ shēnbiān.")
check_tokens("时间 不 早 了 ， 咱们 出发 吧 ！", "Shíjiān bù zǎo le , zánmen chūfā ba !")
check_tokens("时间 不 晚 了 ， 咱们 出发 吧 ！", "Shíjiān bù wǎn le , zánmen chūfā ba !")
check_tokens("他们 一起 去 ， 咱们 回家 吧 ！", "Tāmen yìqǐ qù , zánmen huíjiā ba !")
check_tokens("幸福 常常 就 在 我们 的 身边。", "Xìngfú chángcháng jiù zài wǒmen de shēnbiān.")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (邻居 -> tetangga)
    Exercise(
        id = "u31_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邻居",
        targetPinyin = "línjū",
        targetTranslation = "tetangga",
        correctAnswer = "tetangga",
        audioToSpeak = "邻居",
        pictureOptions = listOf(
            PictureOption("u31_s4_p1_opt1", "tetangga", "", R.drawable.ic_two_friends, true),
            PictureOption("u31_s4_p1_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u31_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Tetangga baru kami sangat ramah.)
    Exercise(
        id = "u31_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tetangga baru kami sangat ramah.",
        targetHanzi = "新 搬来 的 邻居 非常 热情 友善。",
        targetPinyin = "Xīn bānlái de línjū fēicháng rèqíng yǒushàn.",
        wordChips = listOf("新:xīn", "搬来:bānlái", "的:de", "邻居:línjū", "非常:fēicháng", "热情:rèqíng", "友善。:yǒushàn.", "别人:biérén"),
        correctAnswer = "新,搬来,的,邻居,非常,热情,友善。",
        audioToSpeak = "新搬来的邻居非常热情友善。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tetangga & Orang Lain)
    Exercise(
        id = "u31_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s4_p1_m1", "邻居", "línjū", "tetangga"),
            MatchPairItem("u31_s4_p1_m2", "别人", "biérén", "orang lain"),
            MatchPairItem("u31_s4_p1_m3", "热情", "rèqíng", "ramah / hangat"),
            MatchPairItem("u31_s4_p1_m4", "友善", "yǒushàn", "baik hati")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tetangga -> línjū)
    Exercise(
        id = "u31_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetangga",
        sentenceWithBlank = "邻居 (________)",
        targetHanzi = "邻居",
        targetPinyin = "línjū",
        correctAnswer = "linju",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "邻居"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita tidak boleh sembarangan mengambil barang orang lain.",
        targetHanzi = "我们 不 能 随便 拿 别人 的 东西。",
        targetPinyin = "Wǒmen bù néng suíbiàn ná biérén de dōngxi.",
        wordChips = listOf("我们:wǒmen", "不:bù", "能:néng", "随便:suíbiàn", "拿:ná", "别人:biérén", "的:de", "东西。:dōngxi.", "邻居:línjū"),
        correctAnswer = "我们,不,能,随便,拿,别人,的,东西。",
        illustrationRes = 0,
        audioToSpeak = "我们不能随便拿别人的东西。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 学会 尊重 别人 的 想法。",
        targetPinyin = "Wǒmen yào xuéhuì zūnzhòng biérén de xiǎngfǎ.",
        targetTranslation = "Kita harus belajar menghormati pendapat orang lain.",
        correctAnswer = "Wǒmen yào xuéhuì zūnzhòng biérén de xiǎngfǎ.\\n我们 要 学会 尊重 别人 的 想法。",
        options = listOf(
            "Wǒmen yào xuéhuì zūnzhòng biérén de xiǎngfǎ.\\n我们 要 学会 尊重 别人 的 想法。",
            "Wǒmen yào xuéhuì zhàogù shēnbiān de péngyou.\\n我们 要 学会 照顾 身边 的 朋友。",
            "Tāmen chángcháng bāngzhù línjū jiějué nántí .\\n他们 常常 帮助 邻居 解决 难题 。"
        ),
        audioToSpeak = "我们要学会尊重别人的想法。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (别人 -> orang lain)
    Exercise(
        id = "u31_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "别人",
        targetPinyin = "biérén",
        targetTranslation = "orang lain",
        correctAnswer = "orang lain",
        audioToSpeak = "别人",
        pictureOptions = listOf(
            PictureOption("u31_s4_p1_opt7_1", "orang lain", "", R.drawable.ic_person_single, true),
            PictureOption("u31_s4_p1_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s4_p1_opt7_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u31_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (orang lain -> biérén)
    Exercise(
        id = "u31_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang lain",
        sentenceWithBlank = "别人 (________)",
        targetHanzi = "别人",
        targetPinyin = "biérén",
        correctAnswer = "bieren",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "别人"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tetangga sering membantu kami merawat bunga.)
    Exercise(
        id = "u31_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tetangga sering membantu kami merawat bunga.",
        targetHanzi = "邻居 常常 帮 我们 照顾 花草。",
        targetPinyin = "Línjū chángcháng bāng wǒmen zhàogù huācǎo.",
        wordChips = listOf("邻居:línjū", "常常:chángcháng", "帮:bāng", "我们:wǒmen", "照顾:zhàogù", "花草。:huācǎo.", "别人:biérén"),
        correctAnswer = "邻居,常常,帮,我们,照顾,花草。",
        audioToSpeak = "邻居常常帮我们照顾花草。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tetangga & Orang Lain)
    Exercise(
        id = "u31_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s4_p1_m10_1", "邻居", "línjū", "tetangga"),
            MatchPairItem("u31_s4_p1_m10_2", "别人", "biérén", "orang lain"),
            MatchPairItem("u31_s4_p1_m10_3", "随便", "suíbiàn", "sembarangan"),
            MatchPairItem("u31_s4_p1_m10_4", "东西", "dōngxi", "barang / benda")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (咱们 -> kita inklusif)
    Exercise(
        id = "u31_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咱们",
        targetPinyin = "zánmen",
        targetTranslation = "kita (inklusif)",
        correctAnswer = "kita (inklusif)",
        audioToSpeak = "咱们",
        pictureOptions = listOf(
            PictureOption("u31_s4_p2_opt1", "kita (inklusif)", "", R.drawable.ic_two_friends, true),
            PictureOption("u31_s4_p2_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Mari kita pergi makan siang bersama.)
    Exercise(
        id = "u31_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari kita pergi makan siang bersama.",
        targetHanzi = "咱们 一起 去 吃 午饭 吧。",
        targetPinyin = "Zánmen yìqǐ qù chī wǔfàn ba.",
        wordChips = listOf("咱们:zánmen", "一起:yìqǐ", "去:qù", "吃:chī", "午饭:wǔfàn", "吧。:ba.", "他们:tāmen"),
        correctAnswer = "咱们,一起,去,吃,午饭,吧。",
        audioToSpeak = "咱们一起去吃午饭吧。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kita & Di Samping)
    Exercise(
        id = "u31_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s4_p2_m1", "咱们", "zánmen", "kita (inklusif)"),
            MatchPairItem("u31_s4_p2_m2", "身边", "shēnbiān", "di sisi / samping"),
            MatchPairItem("u31_s4_p2_m3", "一起", "yìqǐ", "bersama-sama"),
            MatchPairItem("u31_s4_p2_m4", "午饭", "wǔfàn", "makan siang")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kita inklusif -> zánmen)
    Exercise(
        id = "u31_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kita (inklusif)",
        sentenceWithBlank = "咱们 (________)",
        targetHanzi = "咱们",
        targetPinyin = "zánmen",
        correctAnswer = "zanmen",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "咱们"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sahabat baik selalu berada di sisiku.",
        targetHanzi = "好 朋友 一直 陪伴 在 我 身边。",
        targetPinyin = "Hǎo péngyou yìzhí péibàn zài wǒ shēnbiān.",
        wordChips = listOf("好:hǎo", "朋友:péngyou", "一直:yìzhí", "陪伴:péibàn", "在:zài", "我:wǒ", "身边。:shēnbiān.", "咱们:zánmen"),
        correctAnswer = "好,朋友,一直,陪伴,在,我,身边。",
        illustrationRes = 0,
        audioToSpeak = "好朋友一直陪伴在我身边。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 不 早 了 ， 咱们 出发 吧 ！",
        targetPinyin = "Shíjiān bù zǎo le , zánmen chūfā ba !",
        targetTranslation = "Waktu sudah tidak pagi lagi, ayo kita berangkat!",
        correctAnswer = "Shíjiān bù zǎo le , zánmen chūfā ba !\\n时间 不 早 了 ， 咱们 出发 吧 ！",
        options = listOf(
            "Shíjiān bù zǎo le , zánmen chūfā ba !\\n时间 不 早 了 ， 咱们 出发 吧 ！",
            "Shíjiān bù wǎn le , zánmen chūfā ba !\\n时间 不 晚 了 ， 咱们 出发 吧 ！",
            "Tāmen yìqǐ qù , zánmen huíjiā ba !\\n他们 一起 去 ， 咱们 回家 吧 ！"
        ),
        audioToSpeak = "时间不早了，咱们出发吧！"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (身边 -> di sisi diri)
    Exercise(
        id = "u31_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身边",
        targetPinyin = "shēnbiān",
        targetTranslation = "di sisi / samping",
        correctAnswer = "di sisi / samping",
        audioToSpeak = "身边",
        pictureOptions = listOf(
            PictureOption("u31_s4_p2_opt7_1", "di sisi / samping", "", R.drawable.ic_two_friends, true),
            PictureOption("u31_s4_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u31_s4_p2_opt7_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u31_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (di sisi -> shēnbiān)
    Exercise(
        id = "u31_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di sisi / samping",
        sentenceWithBlank = "身边 (________)",
        targetHanzi = "身边",
        targetPinyin = "shēnbiān",
        correctAnswer = "shenbian",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "身边"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kebahagiaan sering kali ada di samping kita.)
    Exercise(
        id = "u31_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebahagiaan sering kali ada di samping kita.",
        targetHanzi = "幸福 常常 就 在 我们 的 身边。",
        targetPinyin = "Xìngfú chángcháng jiù zài wǒmen de shēnbiān.",
        wordChips = listOf("幸福:xìngfú", "常常:chángcháng", "就:jiù", "在:zài", "我们:wǒmen", "的:de", "身边。:shēnbiān.", "别人:biérén"),
        correctAnswer = "幸福,常常,就,在,我们,的,身边。",
        audioToSpeak = "幸福常常就在我们的身边。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kita & Di Samping)
    Exercise(
        id = "u31_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s4_p2_m10_1", "咱们", "zánmen", "kita (inklusif)"),
            MatchPairItem("u31_s4_p2_m10_2", "身边", "shēnbiān", "di sisi / samping"),
            MatchPairItem("u31_s4_p2_m10_3", "幸福", "xìngfú", "kebahagiaan"),
            MatchPairItem("u31_s4_p2_m10_4", "陪伴", "péibàn", "menemani")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Interaksi Sosial, Perhatian & Evaluasi Bab 31 (见面, 照顾, 关心, 关系)
# =========================================================================
k5_p1_q4 = make_keys("jianmian")
k5_p1_q8 = make_keys("zhaogu")
k5_p2_q4 = make_keys("guanxin")
k5_p2_q8 = make_keys("guanxi")

check_tokens("我们 已经 好几 年 没有 见面 了。", "Wǒmen yǐjīng hǎojǐ nián méiyǒu jiànmiàn le.")
check_tokens("母亲 在 家里 细心 照顾 小 宝宝。", "Mǔqīn zài jiālǐ xìxīn zhàogù xiǎo bǎobao.")
check_tokens("今天 能 跟 你 见面 太 高兴 了 ！", "Jīntiān néng gēn nǐ jiànmiàn tài gāoxìng le !")
check_tokens("明天 能 跟 他 见面 太 开心 了 ！", "Míngtiān néng gēn tā jiànmiàn tài kāixīn le !")
check_tokens("我们 已经 好久 没 去 学校 了 ！", "Wǒmen yǐjīng hǎojiǔ méi qù xuéxiào le !")
check_tokens("我们 一定 要 照顾 好 自己。", "Wǒmen yídìng yào zhàogù hǎo zìjǐ.")

check_tokens("老师 平时 非常 关心 大家 的 生活。", "Lǎoshī píngshí fēicháng guānxīn dàjiā de shēnghuó.")
check_tokens("他 和 同事 的 关系 非常 好。", "Tā hé tóngshì de guānxì fēicháng hǎo.")
check_tokens("他们 一 家 人 互相 关心 关爱。", "Tāmen yì jiā rén hùxiāng guānxīn guān'ài.")
check_tokens("他们 一 家 人 互相 照顾 照顾。", "Tāmen yì jiā rén hùxiāng zhàogù zhàogù.")
check_tokens("他们 俩 的 关系 非常 不错 。", "Tāmen liǎ de guānxì fēicháng búcuò .")
check_tokens("非常 感谢 您 对 我 的 关心。", "Fēicháng gǎnxiè nín duì wǒ de guānxīn.")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (见面 -> bertemu muka)
    Exercise(
        id = "u31_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "见面",
        targetPinyin = "jiànmiàn",
        targetTranslation = "bertemu / jumpa muka",
        correctAnswer = "bertemu / jumpa muka",
        audioToSpeak = "见面",
        pictureOptions = listOf(
            PictureOption("u31_s5_p1_opt1", "bertemu / jumpa muka", "", R.drawable.ic_two_friends, true),
            PictureOption("u31_s5_p1_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s5_p1_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u31_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kita sudah bertahun-tahun tidak saling bertemu.)
    Exercise(
        id = "u31_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita sudah bertahun-tahun tidak saling bertemu.",
        targetHanzi = "我们 已经 好几 年 没有 见面 了。",
        targetPinyin = "Wǒmen yǐjīng hǎojǐ nián méiyǒu jiànmiàn le.",
        wordChips = listOf("我们:wǒmen", "已经:yǐjīng", "好几:hǎojǐ", "年:nián", "没有:méiyǒu", "见面:jiànmiàn", "了。:le.", "照顾:zhàogù"),
        correctAnswer = "我们,已经,好几,年,没有,见面,了。",
        audioToSpeak = "我们已经好几年没有见面了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bertemu & Merawat)
    Exercise(
        id = "u31_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s5_p1_m1", "见面", "jiànmiàn", "bertemu"),
            MatchPairItem("u31_s5_p1_m2", "照顾", "zhàogù", "merawat"),
            MatchPairItem("u31_s5_p1_m3", "已经", "yǐjīng", "sudah"),
            MatchPairItem("u31_s5_p1_m4", "好几年", "hǎojǐ nián", "bertahun-tahun")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (bertemu -> jiànmiàn)
    Exercise(
        id = "u31_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu / tatap muka",
        sentenceWithBlank = "见面 (________)",
        targetHanzi = "见面",
        targetPinyin = "jiànmiàn",
        correctAnswer = "jianmian",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "见面"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu di rumah merawat bayi kecil dengan telaten.",
        targetHanzi = "母亲 在 家里 细心 照顾 小 宝宝。",
        targetPinyin = "Mǔqīn zài jiālǐ xìxīn zhàogù xiǎo bǎobao.",
        wordChips = listOf("母亲:mǔqīn", "在:zài", "家里:jiālǐ", "细心:xìxīn", "照顾:zhàogù", "小:xiǎo", "宝宝。:bǎobao.", "见面:jiànmiàn"),
        correctAnswer = "母亲,在,家里,细心,照顾,小,宝宝。",
        illustrationRes = 0,
        audioToSpeak = "母亲在家里细心照顾小宝宝。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 能 跟 你 见面 太 高兴 了 ！",
        targetPinyin = "Jīntiān néng gēn nǐ jiànmiàn tài gāoxìng le !",
        targetTranslation = "Senang sekali bisa bertemu denganmu hari ini!",
        correctAnswer = "Jīntiān néng gēn nǐ jiànmiàn tài gāoxìng le !\\n今天 能 跟 你 见面 太 高兴 了 ！",
        options = listOf(
            "Jīntiān néng gēn nǐ jiànmiàn tài gāoxìng le !\\n今天 能 跟 你 见面 太 高兴 了 ！",
            "Míngtiān néng gēn tā jiànmiàn tài kāixīn le !\\n明天 能 跟 他 见面 太 开心 了 ！",
            "Wǒmen yǐjīng hǎojiǔ méi qù xuéxiào le !\\n我们 已经 好久 没 去 学校 了 ！"
        ),
        audioToSpeak = "今天能跟你见面太高兴了！"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (照顾 -> merawat)
    Exercise(
        id = "u31_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照顾",
        targetPinyin = "zhàogù",
        targetTranslation = "merawat / menjaga",
        correctAnswer = "merawat / menjaga",
        audioToSpeak = "照顾",
        pictureOptions = listOf(
            PictureOption("u31_s5_p1_opt7_1", "merawat / menjaga", "", R.drawable.ic_fam_mother, true),
            PictureOption("u31_s5_p1_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s5_p1_opt7_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u31_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (merawat -> zhàogù)
    Exercise(
        id = "u31_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merawat / menjaga",
        sentenceWithBlank = "照顾 (________)",
        targetHanzi = "照顾",
        targetPinyin = "zhàogù",
        correctAnswer = "zhaogu",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "照顾"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kita harus merawat diri sendiri dengan baik.)
    Exercise(
        id = "u31_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menjaga diri sendiri dengan baik.",
        targetHanzi = "我们 一定 要 照顾 好 自己。",
        targetPinyin = "Wǒmen yídìng yào zhàogù hǎo zìjǐ.",
        wordChips = listOf("我们:wǒmen", "一定:yídìng", "要:yào", "照顾:zhàogù", "好:hǎo", "自己。:zìjǐ.", "别人:biérén"),
        correctAnswer = "我们,一定,要,照顾,好,自己。",
        audioToSpeak = "我们一定要照顾好自己。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bertemu & Merawat)
    Exercise(
        id = "u31_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s5_p1_m10_1", "见面", "jiànmiàn", "bertemu"),
            MatchPairItem("u31_s5_p1_m10_2", "照顾", "zhàogù", "merawat"),
            MatchPairItem("u31_s5_p1_m10_3", "细心", "xìxīn", "teliti / telaten"),
            MatchPairItem("u31_s5_p1_m10_4", "自己", "zìjǐ", "diri sendiri")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (关心 -> peduli / perhatian)
    Exercise(
        id = "u31_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关心",
        targetPinyin = "guānxīn",
        targetTranslation = "peduli / perhatian",
        correctAnswer = "peduli / perhatian",
        audioToSpeak = "关心",
        pictureOptions = listOf(
            PictureOption("u31_s5_p2_opt1", "peduli / perhatian", "", R.drawable.ic_fam_family_group, true),
            PictureOption("u31_s5_p2_opt2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Guru sangat peduli pada kehidupan kita.)
    Exercise(
        id = "u31_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru sangat peduli pada kehidupan kita.",
        targetHanzi = "老师 平时 非常 关心 大家 的 生活。",
        targetPinyin = "Lǎoshī píngshí fēicháng guānxīn dàjiā de shēnghuó.",
        wordChips = listOf("老师:lǎoshī", "平时:píngshí", "非常:fēicháng", "关心:guānxīn", "大家:dàjiā", "的:de", "生活。:shēnghuó.", "关系:guānxì"),
        correctAnswer = "老师,平时,非常,关心,大家,的,生活。",
        audioToSpeak = "老师平时非常关心大家的生活。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Perhatian & Relasi)
    Exercise(
        id = "u31_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s5_p2_m1", "关心", "guānxīn", "perhatian / peduli"),
            MatchPairItem("u31_s5_p2_m2", "关系", "guānxì", "hubungan / relasi"),
            MatchPairItem("u31_s5_p2_m3", "平时", "píngshí", "hari-hari biasa"),
            MatchPairItem("u31_s5_p2_m4", "生活", "shēnghuó", "kehidupan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (perhatian -> guānxīn)
    Exercise(
        id = "u31_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perhatian / peduli",
        sentenceWithBlank = "关心 (________)",
        targetHanzi = "关心",
        targetPinyin = "guānxīn",
        correctAnswer = "guanxin",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "关心"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hubungan dia dengan rekan kerjanya sangat baik.",
        targetHanzi = "他 和 同事 的 关系 非常 好。",
        targetPinyin = "Tā hé tóngshì de guānxì fēicháng hǎo.",
        wordChips = listOf("他:tā", "和:hé", "同事:tóngshì", "的:de", "关系:guānxì", "非常:fēicháng", "好。:hǎo.", "关心:guānxīn"),
        correctAnswer = "他,和,同事,的,关系,非常,好。",
        illustrationRes = 0,
        audioToSpeak = "他和同事的关系非常好。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 一 家 人 互相 关心 关爱。",
        targetPinyin = "Tāmen yì jiā rén hùxiāng guānxīn guān'ài.",
        targetTranslation = "Satu keluarga mereka saling peduli dan saling menyayangi.",
        correctAnswer = "Tāmen yì jiā rén hùxiāng guānxīn guān'ài.\\n他们 一 家 人 互相 关心 关爱。",
        options = listOf(
            "Tāmen yì jiā rén hùxiāng guānxīn guān'ài.\\n他们 一 家 人 互相 关心 关爱。",
            "Tāmen yì jiā rén hùxiāng zhàogù zhàogù.\\n他们 一 家 人 互相 照顾 照顾。",
            "Tāmen liǎ de guānxì fēicháng búcuò .\\n他们 俩 的 关系 非常 不错 。"
        ),
        audioToSpeak = "他们一家人互相关心关爱。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (关系 -> hubungan / relasi)
    Exercise(
        id = "u31_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关系",
        targetPinyin = "guānxì",
        targetTranslation = "hubungan / relasi",
        correctAnswer = "hubungan / relasi",
        audioToSpeak = "关系",
        pictureOptions = listOf(
            PictureOption("u31_s5_p2_opt7_1", "hubungan / relasi", "", R.drawable.ic_two_friends, true),
            PictureOption("u31_s5_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u31_s5_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u31_s5_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (hubungan -> guānxì)
    Exercise(
        id = "u31_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hubungan / relasi",
        sentenceWithBlank = "关系 (________)",
        targetHanzi = "关系",
        targetPinyin = "guānxì",
        correctAnswer = "guanxi",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "关系"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Sangat berterima kasih atas perhatian Anda kepada saya.)
    Exercise(
        id = "u31_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sangat terima kasih atas perhatian Anda kepada saya.",
        targetHanzi = "非常 感谢 您 对 我 的 关心。",
        targetPinyin = "Fēicháng gǎnxiè nín duì wǒ de guānxīn.",
        wordChips = listOf("非常:fēicháng", "感谢:gǎnxiè", "您:nín", "对:duì", "我:wǒ", "的:de", "关心。:guānxīn.", "关系:guānxì"),
        correctAnswer = "非常,感谢,您,对,我,的,关心。",
        audioToSpeak = "非常感谢您对我的关心。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Relasi Bab 31)
    Exercise(
        id = "u31_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s5_p2_m10_1", "爱人", "àiren", "pasangan"),
            MatchPairItem("u31_s5_p2_m10_2", "结婚", "jiéhūn", "menikah"),
            MatchPairItem("u31_s5_p2_m10_3", "邻居", "línjū", "tetangga"),
            MatchPairItem("u31_s5_p2_m10_4", "关系", "guānxì", "hubungan")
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
    file_path = os.path.join(base_dir, f"Bab31Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab31Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab31Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 31 Stage 1 to 5 data files generated successfully!")
