#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 33 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Atasan, Mantel & Panjang Pendek (衬衫, 大衣, 上衣, 短)
# =========================================================================
k1_p1_q4 = make_keys("chenshan")
k1_p1_q8 = make_keys("dayi")
k1_p2_q4 = make_keys("shangyi")
k1_p2_q8 = make_keys("duan")

check_tokens("他 穿 了 一 件 白 衬衫 。", "Tā chuān le yí jiàn bái chènshān .")
check_tokens("冬天 出门 别 忘 了 穿 厚 大衣 。", "Dōngtiān chūmén bié wàng le chuān hòu dàyī .")
check_tokens("这 件 新 衬衫 穿 起来 很 舒服 。", "Zhè jiàn xīn chènshān chuān qǐlái hěn shūfu .")
check_tokens("那 件 旧 衬衫 穿 起来 不 舒服 。", "Nà jiàn jiù chènshān chuān qǐlái bù shūfu .")
check_tokens("这 条 新 裤子 穿 起来 很 合身 。", "Zhè tiáo xīn kùzi chuān qǐlái hěn héshēn .")
check_tokens("那 件 黑色 大衣 的 颜色 很 好看 。", "Nà jiàn hēisè dàyī de yánsè hěn hǎokàn .")

check_tokens("他 今天 穿 了 一 件 蓝色 上衣 。", "Tā jīntiān chuān le yí jiàn lánsè shàngyī .")
check_tokens("这 条 裤子 做 得 有点儿 短 。", "Zhè tiáo kùzi zuò de yǒudiǎnr duǎn .")
check_tokens("这 件 上衣 很 厚 ， 也 很 暖和 。", "Zhè jiàn shàngyī hěn hòu , yě hěn nuǎnhuo .")
check_tokens("那 件 大衣 很 轻 ， 也 很 保暖 。", "Nà jiàn dàyī hěn qīng , yě hěn bǎonuǎn .")
check_tokens("这 条 裤子 很 长 ， 也 很 宽松 。", "Zhè tiáo kùzi hěn cháng , yě hěn kuānsōng .")
check_tokens("姐姐 的 头发 不 短 ， 非常 长 。", "Jiějie de tóufa bù duǎn , fēicháng cháng .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (衬衫 -> kemeja)
    Exercise(
        id = "u33_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s1_p1_opt1", "kemeja", "", R.drawable.ic_shop_clothes, true),
            PictureOption("u33_s1_p1_opt2", "celana", "", R.drawable.ic_cloth_pants, false),
            PictureOption("u33_s1_p1_opt3", "tas", "", R.drawable.ic_cloth_bag, false),
            PictureOption("u33_s1_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dia memakai kemeja putih.)
    Exercise(
        id = "u33_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memakai sebuah kemeja putih baru.",
        targetHanzi = "他 穿 了 一 件 白 衬衫 。",
        targetPinyin = "Tā chuān le yí jiàn bái chènshān .",
        wordChips = listOf("他:tā", "穿:chuān", "了:le", "一:yí", "件:jiàn", "白:bái", "衬衫:chènshān", "。:.", "大衣:dàyī"),
        correctAnswer = "他,穿,了,一,件,白,衬衫,。",
        audioToSpeak = "他穿了一件白衬衫。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kemeja & Mantel)
    Exercise(
        id = "u33_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s1_p1_m1", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s1_p1_m2", "大衣", "dàyī", "mantel / overcoat"),
            MatchPairItem("u33_s1_p1_m3", "白色", "báisè", "warna putih"),
            MatchPairItem("u33_s1_p1_m4", "穿衣服", "chuān yīfu", "memakai pakaian")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kemeja -> chènshān)
    Exercise(
        id = "u33_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemeja",
        sentenceWithBlank = "衬衫 (________)",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        correctAnswer = "chenshan",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "衬衫"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin keluar rumah jangan lupa pakai mantel tebal.",
        targetHanzi = "冬天 出门 别 忘 了 穿 厚 大衣 。",
        targetPinyin = "Dōngtiān chūmén bié wàng le chuān hòu dàyī .",
        wordChips = listOf("冬天:dōngtiān", "出门:chūmén", "别:bié", "忘:wàng", "了:le", "穿:chuān", "厚:hòu", "大衣:dàyī", "。:."),
        correctAnswer = "冬天,出门,别,忘,了,穿,厚,大衣,。",
        illustrationRes = 0,
        audioToSpeak = "冬天出门别忘了穿厚大衣。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 新 衬衫 穿 起来 很 舒服 。",
        targetPinyin = "Zhè jiàn xīn chènshān chuān qǐlái hěn shūfu .",
        targetTranslation = "Kemeja baru ini sangat nyaman dipakai.",
        correctAnswer = "Zhè jiàn xīn chènshān chuān qǐlái hěn shūfu .\\n这 件 新 衬衫 穿 起来 很 舒服 。",
        options = listOf(
            "Zhè jiàn xīn chènshān chuān qǐlái hěn shūfu .\\n这 件 新 衬衫 穿 起来 很 舒服 。",
            "Nà jiàn jiù chènshān chuān qǐlái bù shūfu .\\n那 件 旧 衬衫 穿 起来 不 舒服 。",
            "Zhè tiáo xīn kùzi chuān qǐlái hěn héshēn .\\n这 条 新 裤子 穿 起来 很 合身 。"
        ),
        audioToSpeak = "这件新衬衫穿起来很舒服。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (大衣 -> mantel)
    Exercise(
        id = "u33_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel / overcoat",
        correctAnswer = "mantel / overcoat",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s1_p1_opt7_1", "mantel / overcoat", "", R.drawable.ic_shop_piece_clothes, true),
            PictureOption("u33_s1_p1_opt7_2", "kemeja", "", R.drawable.ic_shop_clothes, false),
            PictureOption("u33_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u33_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mantel -> dàyī)
    Exercise(
        id = "u33_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mantel / overcoat",
        sentenceWithBlank = "大衣 (________)",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        correctAnswer = "dayi",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "大衣"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Warna mantel hitam itu sangat bagus.)
    Exercise(
        id = "u33_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Warna mantel hitam itu sangat bagus.",
        targetHanzi = "那 件 黑色 大衣 的 颜色 很 好看 。",
        targetPinyin = "Nà jiàn hēisè dàyī de yánsè hěn hǎokàn .",
        wordChips = listOf("那:nà", "件:jiàn", "黑色:hēisè", "大衣:dàyī", "的:de", "颜色:yánsè", "很:hěn", "好看:hǎokàn", "。:.", "衣服:yīfu"),
        correctAnswer = "那,件,黑色,大衣,的,颜色,很,好看,。",
        audioToSpeak = "那件黑色大衣的颜色很好看。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kemeja & Mantel)
    Exercise(
        id = "u33_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s1_p1_m10_1", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s1_p1_m10_2", "大衣", "dàyī", "mantel"),
            MatchPairItem("u33_s1_p1_m10_3", "出门", "chūmén", "keluar rumah"),
            MatchPairItem("u33_s1_p1_m10_4", "好看", "hǎokàn", "bagus dilihat")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (上衣 -> baju atasan)
    Exercise(
        id = "u33_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上衣",
        targetPinyin = "shàngyī",
        targetTranslation = "baju atasan",
        correctAnswer = "baju atasan",
        audioToSpeak = "上衣",
        pictureOptions = listOf(
            PictureOption("u33_s1_p2_opt1", "baju atasan", "", R.drawable.ic_shop_clothes, true),
            PictureOption("u33_s1_p2_opt2", "celana", "", R.drawable.ic_cloth_pants, false),
            PictureOption("u33_s1_p2_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u33_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dia hari ini memakai baju atasan biru.)
    Exercise(
        id = "u33_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia hari ini memakai sepotong baju atasan biru.",
        targetHanzi = "他 今天 穿 了 一 件 蓝色 上衣 。",
        targetPinyin = "Tā jīntiān chuān le yí jiàn lánsè shàngyī .",
        wordChips = listOf("他:tā", "今天:jīntiān", "穿:chuān", "了:le", "一:yí", "件:jiàn", "蓝色:lánsè", "上衣:shàngyī", "。:.", "大衣:dàyī"),
        correctAnswer = "他,今天,穿,了,一,件,蓝色,上衣,。",
        audioToSpeak = "他今天穿了一件蓝色上衣。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Atasan & Pendek)
    Exercise(
        id = "u33_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s1_p2_m1", "上衣", "shàngyī", "baju atasan"),
            MatchPairItem("u33_s1_p2_m2", "短", "duǎn", "pendek (benda)"),
            MatchPairItem("u33_s1_p2_m3", "长", "cháng", "panjang"),
            MatchPairItem("u33_s1_p2_m4", "今天", "jīntiān", "hari ini")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (atasan -> shàngyī)
    Exercise(
        id = "u33_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baju atasan",
        sentenceWithBlank = "上衣 (________)",
        targetHanzi = "上衣",
        targetPinyin = "shàngyī",
        correctAnswer = "shangyi",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "上衣"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Celana ini pembuatannya tampak agak pendek.",
        targetHanzi = "这 条 裤子 做 得 有点儿 短 。",
        targetPinyin = "Zhè tiáo kùzi zuò de yǒudiǎnr duǎn .",
        wordChips = listOf("这:zhè", "条:tiáo", "裤子:kùzi", "做:zuò", "得:de", "有点儿:yǒudiǎnr", "短:duǎn", "。:.", "长:cháng"),
        correctAnswer = "这,条,裤子,做,得,有点儿,短,。",
        illustrationRes = 0,
        audioToSpeak = "这条裤子做工显得有点儿短。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 上衣 很 厚 ， 也 很 暖和 。",
        targetPinyin = "Zhè jiàn shàngyī hěn hòu , yě hěn nuǎnhuo .",
        targetTranslation = "Baju atasan ini sangat tebal dan hangat.",
        correctAnswer = "Zhè jiàn shàngyī hěn hòu , yě hěn nuǎnhuo .\\n这 件 上衣 很 厚 ， 也 很 暖和 。",
        options = listOf(
            "Zhè jiàn shàngyī hěn hòu , yě hěn nuǎnhuo .\\n这 件 上衣 很 厚 ， 也 很 暖和 。",
            "Nà jiàn dàyī hěn qīng , yě hěn bǎonuǎn .\\n那 件 大衣 很 轻 ， 也 很 保暖 。",
            "Zhè tiáo kùzi hěn cháng , yě hěn kuānsōng .\\n这 条 裤子 很 长 ， 也 很 宽松 。"
        ),
        audioToSpeak = "这件上衣很厚，也很暖和。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (短 -> pendek benda)
    Exercise(
        id = "u33_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短",
        targetPinyin = "duǎn",
        targetTranslation = "pendek (benda)",
        correctAnswer = "pendek (benda)",
        audioToSpeak = "短",
        pictureOptions = listOf(
            PictureOption("u33_s1_p2_opt7_1", "pendek (benda)", "", R.drawable.art_child_boy, true),
            PictureOption("u33_s1_p2_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s1_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (pendek -> duǎn)
    Exercise(
        id = "u33_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendek (benda)",
        sentenceWithBlank = "短 (________)",
        targetHanzi = "短",
        targetPinyin = "duǎn",
        correctAnswer = "duan",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "短"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Rambut kakak perempuan sangat panjang.)
    Exercise(
        id = "u33_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rambut kakak perempuan tidak pendek, melainkan sangat panjang.",
        targetHanzi = "姐姐 的 头发 不 短 ， 非常 长 。",
        targetPinyin = "Jiějie de tóufa bù duǎn , fēicháng cháng .",
        wordChips = listOf("姐姐:jiějie", "的:de", "头发:tóufa", "不:bù", "短:duǎn", "，:,", "非常:fēicháng", "长:cháng", "。:."),
        correctAnswer = "姐姐,的,头发,不,短,，,非常,长,。",
        audioToSpeak = "姐姐的头发不短，非常长。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Atasan & Pendek)
    Exercise(
        id = "u33_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s1_p2_m10_1", "上衣", "shàngyī", "baju atasan"),
            MatchPairItem("u33_s1_p2_m2", "短", "duǎn", "pendek"),
            MatchPairItem("u33_s1_p2_m3", "暖和", "nuǎnhuo", "hangat"),
            MatchPairItem("u33_s1_p2_m4", "头发", "tóufa", "rambut")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Bawahan, Rok & Pilihan Busana (裙子, 短裤, 合适, 试)
# =========================================================================
k2_p1_q4 = make_keys("qunzi")
k2_p1_q8 = make_keys("duanku")
k2_p2_q4 = make_keys("heshi")
k2_p2_q8 = make_keys("shi")

check_tokens("小 妹妹 穿 了 一 条 红 裙子 。", "Xiǎo mèimei chuān le yì tiáo hóng qúnzi .")
check_tokens("炎热 的 夏天 大家 都 喜欢 穿 短裤 。", "Yánrè de xiàtiān dàjiā dōu xǐhuan chuān duǎnkù .")
check_tokens("这 条 黄 裙子 很 适合 你 。", "Zhè tiáo huáng qúnzi hěn shìhé nǐ .")
check_tokens("那 件 白 衬衫 很 适合 他 。", "Nà jiàn bái chènshān hěn shìhé tā .")
check_tokens("这 双 黑 皮鞋 很 适合 我 。", "Zhè shuāng hēi píxié hěn shìhé wǒ .")
check_tokens("外面 很 热 ， 换 上 短裤 吧 。", "Wàimiàn hěn rè , huàn shang duǎnkù ba .")

check_tokens("这 件 衣服 穿 在 你 身上 很 合适 。", "Zhè jiàn yīfu chuān zài nǐ shēnshang hěn héshì .")
check_tokens("请问 我 能 试穿 一下 那 双 鞋 吗 ？", "Qǐngwèn wǒ néng shìchuān yíxià nà shuāng xié ma ?")
check_tokens("这 份 工作 非常 适合 年轻人 。", "Zhè fèn gōngzuò fēicháng shìhé niánqīngrén .")
check_tokens("那 份 工作 非常 适合 老年人 。", "Nà fèn gōngzuò fēicháng shìhé lǎoniánrén .")
check_tokens("这 所 学校 非常 适合 小朋友 。", "Zhè suǒ xuéxiào fēicháng shìhé xiǎopéngyou .")
check_tokens("你 试 一下 ， 看 合适 不 合适 。", "Nǐ shì yíxià , kàn héshì bù héshì .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (裙子 -> rok)
    Exercise(
        id = "u33_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "裙子",
        targetPinyin = "qúnzi",
        targetTranslation = "rok",
        correctAnswer = "rok",
        audioToSpeak = "裙子",
        pictureOptions = listOf(
            PictureOption("u33_s2_p1_opt1", "rok", "", R.drawable.ic_shop_clothes, true),
            PictureOption("u33_s2_p1_opt2", "celana", "", R.drawable.ic_cloth_pants, false),
            PictureOption("u33_s2_p1_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u33_s2_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Adik memakai rok merah.)
    Exercise(
        id = "u33_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan kecil memakai sebuah rok merah.",
        targetHanzi = "小 妹妹 穿 了 一 条 红 裙子 。",
        targetPinyin = "Xiǎo mèimei chuān le yì tiáo hóng qúnzi .",
        wordChips = listOf("小:xiǎo", "妹妹:mèimei", "穿:chuān", "了:le", "一:yì", "条:tiáo", "红:hóng", "裙子:qúnzi", "。:.", "短裤:duǎnkù"),
        correctAnswer = "小,妹妹,穿,了,一,条,红,裙子,。",
        audioToSpeak = "小妹妹穿了一条红裙子。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Rok & Celana Pendek)
    Exercise(
        id = "u33_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s2_p1_m1", "裙子", "qúnzi", "rok"),
            MatchPairItem("u33_s2_p1_m2", "短裤", "duǎnkù", "celana pendek"),
            MatchPairItem("u33_s2_p1_m3", "夏天", "xiàtiān", "musim panas"),
            MatchPairItem("u33_s2_p1_m4", "凉快", "liángkuai", "sejuk / adem")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (rok -> qúnzi)
    Exercise(
        id = "u33_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rok",
        sentenceWithBlank = "裙子 (________)",
        targetHanzi = "裙子",
        targetPinyin = "qúnzi",
        correctAnswer = "qunzi",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "裙子"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas terik semua orang suka memakai celana pendek.",
        targetHanzi = "炎热 的 夏天 大家 都 喜欢 穿 短裤 。",
        targetPinyin = "Yánrè de xiàtiān dàjiā dōu xǐhuan chuān duǎnkù .",
        wordChips = listOf("炎热:yánrè", "的:de", "夏天:xiàtiān", "大家:dàjiā", "都:dōu", "喜欢:xǐhuan", "穿:chuān", "短裤:duǎnkù", "。:."),
        correctAnswer = "炎热,的,夏天,大家,都,喜欢,穿,短裤,。",
        illustrationRes = 0,
        audioToSpeak = "炎热的夏天大家都喜欢穿短裤。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 黄 裙子 很 适合 你 。",
        targetPinyin = "Zhè tiáo huáng qúnzi hěn shìhé nǐ .",
        targetTranslation = "Rok kuning ini sangat cocok untukmu.",
        correctAnswer = "Zhè tiáo huáng qúnzi hěn shìhé nǐ .\\n这 条 黄 裙子 很 适合 你 。",
        options = listOf(
            "Zhè tiáo huáng qúnzi hěn shìhé nǐ .\\n这 条 黄 裙子 很 适合 你 。",
            "Nà jiàn bái chènshān hěn shìhé tā .\\n那 件 白 衬衫 很 适合 他 。",
            "Zhè shuāng hēi píxié hěn shìhé wǒ .\\n这 双 黑 皮鞋 很 适合 我 。"
        ),
        audioToSpeak = "这条黄裙子很适合你。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (短裤 -> celana pendek)
    Exercise(
        id = "u33_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短裤",
        targetPinyin = "duǎnkù",
        targetTranslation = "celana pendek",
        correctAnswer = "celana pendek",
        audioToSpeak = "短裤",
        pictureOptions = listOf(
            PictureOption("u33_s2_p1_opt7_1", "celana pendek", "", R.drawable.ic_cloth_pants, true),
            PictureOption("u33_s2_p1_opt7_2", "baju", "", R.drawable.ic_shop_clothes, false),
            PictureOption("u33_s2_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u33_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (celana pendek -> duǎnkù)
    Exercise(
        id = "u33_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "celana pendek",
        sentenceWithBlank = "短裤 (________)",
        targetHanzi = "短裤",
        targetPinyin = "duǎnkù",
        correctAnswer = "duanku",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "短裤"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di luar panas, ganti pakai celana pendek.)
    Exercise(
        id = "u33_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar sangat panas, berganti memakai celana pendek saja.",
        targetHanzi = "外面 很 热 ， 换 上 短裤 吧 。",
        targetPinyin = "Wàimiàn hěn rè , huàn shang duǎnkù ba .",
        wordChips = listOf("外面:wàimiàn", "很:hěn", "热:rè", "，:,", "换:huàn", "上:shang", "短裤:duǎnkù", "吧:ba", "。:."),
        correctAnswer = "外面,很,热,，,换,上,短裤,吧,。",
        audioToSpeak = "外面很热，换上短裤吧。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rok & Celana Pendek)
    Exercise(
        id = "u33_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s2_p1_m10_1", "裙子", "qúnzi", "rok"),
            MatchPairItem("u33_s2_p1_m10_2", "短裤", "duǎnkù", "celana pendek"),
            MatchPairItem("u33_s2_p1_m10_3", "换上", "huàn shang", "berganti memakai"),
            MatchPairItem("u33_s2_p1_m10_4", "合适", "héshì", "pas / serasi")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (合适 -> pas / serasi)
    Exercise(
        id = "u33_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合适",
        targetPinyin = "héshì",
        targetTranslation = "pas / cocok",
        correctAnswer = "pas / cocok",
        audioToSpeak = "合适",
        pictureOptions = listOf(
            PictureOption("u33_s2_p2_opt1", "pas / cocok", "", R.drawable.art_rel_couple, true),
            PictureOption("u33_s2_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s2_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pakaian ini di badanmu sangat cocok.)
    Exercise(
        id = "u33_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pakaian ini dipakai di badanmu sangat cocok.",
        targetHanzi = "这 件 衣服 穿 在 你 身上 很 合适 。",
        targetPinyin = "Zhè jiàn yīfu chuān zài nǐ shēnshang hěn héshì .",
        wordChips = listOf("这:zhè", "件:jiàn", "衣服:yīfu", "穿:chuān", "在:zài", "你:nǐ", "身上:shēnshang", "很:hěn", "合适:héshì", "。:."),
        correctAnswer = "这,件,衣服,穿,在,你,身上,很,合适,。",
        audioToSpeak = "这件衣服穿在你身上非常合适。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Cocok & Mencoba)
    Exercise(
        id = "u33_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s2_p2_m1", "合适", "héshì", "pas / cocok"),
            MatchPairItem("u33_s2_p2_m2", "试", "shì", "mencoba"),
            MatchPairItem("u33_s2_p2_m3", "试穿", "shìchuān", "mencoba pakaian"),
            MatchPairItem("u33_s2_p2_m4", "身上", "shēnshang", "di badan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (cocok -> héshì)
    Exercise(
        id = "u33_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pas / cocok",
        sentenceWithBlank = "合适 (________)",
        targetHanzi = "合适",
        targetPinyin = "héshì",
        correctAnswer = "heshi",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "合适"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bolehkah saya mencoba memakai sepasang sepatu itu sebentar?",
        targetHanzi = "请问 我 能 试穿 一下 那 双 鞋 吗 ？",
        targetPinyin = "Qǐngwèn wǒ néng shìchuān yíxià nà shuāng xié ma ?",
        wordChips = listOf("请问:qǐngwèn", "我:wǒ", "能:néng", "试穿:shìchuān", "一下:yíxià", "那:nà", "双:shuāng", "鞋:xié", "吗？:ma?"),
        correctAnswer = "请问,我,能,试穿,一下,那,双,鞋,吗？",
        illustrationRes = 0,
        audioToSpeak = "请问我能试穿一下那双鞋吗？"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 工作 非常 适合 年轻人 。",
        targetPinyin = "Zhè fèn gōngzuò fēicháng shìhé niánqīngrén .",
        targetTranslation = "Pekerjaan ini sangat cocok untuk kalangan muda.",
        correctAnswer = "Zhè fèn gōngzuò fēicháng shìhé niánqīngrén .\\n这 份 工作 非常 适合 年轻人 。",
        options = listOf(
            "Zhè fèn gōngzuò fēicháng shìhé niánqīngrén .\\n这 份 工作 非常 适合 年轻人 。",
            "Nà fèn gōngzuò fēicháng shìhé lǎoniánrén .\\n那 份 工作 非常 适合 老年人 。",
            "Zhè suǒ xuéxiào fēicháng shìhé xiǎopéngyou .\\n这 所 学校 非常 适合 小朋友 。"
        ),
        audioToSpeak = "这份工作非常适合年轻人。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (试 -> mencoba)
    Exercise(
        id = "u33_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试",
        targetPinyin = "shì",
        targetTranslation = "mencoba",
        correctAnswer = "mencoba",
        audioToSpeak = "试",
        pictureOptions = listOf(
            PictureOption("u33_s2_p2_opt7_1", "mencoba", "", R.drawable.ic_shop_clothes, true),
            PictureOption("u33_s2_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u33_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u33_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mencoba -> shì)
    Exercise(
        id = "u33_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencoba",
        sentenceWithBlank = "试 (________)",
        targetHanzi = "试",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "试"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kamu coba sebentar lihat pas atau tidak.)
    Exercise(
        id = "u33_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu coba sebentar saja, lihat pas atau tidak.",
        targetHanzi = "你 试 一下 ， 看 合适 不 合适 。",
        targetPinyin = "Nǐ shì yíxià , kàn héshì bù héshì .",
        wordChips = listOf("你:nǐ", "试:shì", "一下:yíxià", "，:,", "看:kàn", "合适:héshì", "不:bù", "合适:héshì", "。:."),
        correctAnswer = "你,试,一下,，,看,合适,不,合适,。",
        audioToSpeak = "你试一下，看合适不合适。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Cocok & Mencoba)
    Exercise(
        id = "u33_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s2_p2_m10_1", "合适", "héshì", "pas / cocok"),
            MatchPairItem("u33_s2_p2_m10_2", "试", "shì", "mencoba"),
            MatchPairItem("u33_s2_p2_m10_3", "一下", "yíxià", "sebentar"),
            MatchPairItem("u33_s2_p2_m10_4", "工作", "gōngzuò", "pekerjaan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Alas Kaki, Satuan Pasang & Perawatan (鞋, 双, 刷, 换)
# =========================================================================
k3_p1_q4 = make_keys("xie")
k3_p1_q8 = make_keys("shuang")
k3_p2_q4 = make_keys("shua")
k3_p2_q8 = make_keys("huan")

check_tokens("这 双 运动 鞋 穿 起来 很 轻便 。", "Zhè shuāng yùndòng xié chuān qǐlái hěn qīngbiàn .")
check_tokens("他 买 了 一 双 新 鞋 准备 比赛 。", "Tā mǎi le yì shuāng xīn xié zhǔnbèi bǐsài .")
check_tokens("请 给 我 一 双 筷子 和 一 个 勺子 。", "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè sháozi .")
check_tokens("请 给 我 一 双 筷子 和 一 个 碗 。", "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè wǎn .")
check_tokens("请 给 他 一 把 叉子 和 一 个 盘子 。", "Qǐng gěi tā yì bǎ chāzi hé yí gè pánzi .")
check_tokens("妈妈 给 我 买 了 一 双 黑 皮鞋 。", "Māma gěi wǒ mǎi le yì shuāng hēi píxié .")

check_tokens("周末 早上 我 在 阳台 刷 运动 鞋 。", "Zhōumò zǎoshang wǒ zài yángtái shuā yùndòng xié .")
check_tokens("回到 家 之后 ， 他 先 去 换 衣服 。", "Huídào jiā zhīhòu , tā xiān qù huàn yīfu .")
check_tokens("睡觉 之前 别 忘 了 去 刷牙 。", "Shuìjiào zhīqián bié wàng le qù shuāyá .")
check_tokens("出门 之前 别 忘 了 去 关门 。", "Chūmén zhīqián bié wàng le qù guānmén .")
check_tokens("吃饭 之前 别 忘 了 去 洗手 。", "Chīfàn zhīqián bié wàng le qù xǐshǒu .")
check_tokens("这 张 钱 破 了 ， 请 换 一 张 。", "Zhè zhāng qián pò le , qǐng huàn yì zhāng .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (鞋 -> sepatu)
    Exercise(
        id = "u33_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鞋",
        targetPinyin = "xié",
        targetTranslation = "sepatu",
        correctAnswer = "sepatu",
        audioToSpeak = "鞋",
        pictureOptions = listOf(
            PictureOption("u33_s3_p1_opt1", "sepatu", "", R.drawable.art_child_boy, true),
            PictureOption("u33_s3_p1_opt2", "baju", "", R.drawable.ic_shop_clothes, false),
            PictureOption("u33_s3_p1_opt3", "celana", "", R.drawable.ic_cloth_pants, false),
            PictureOption("u33_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Sepatu olahraga ini sangat ringan.)
    Exercise(
        id = "u33_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepatu olahraga ini sangat ringan dan nyaman dipakai.",
        targetHanzi = "这 双 运动 鞋 穿 起来 很 轻便 。",
        targetPinyin = "Zhè shuāng yùndòng xié chuān qǐlái hěn qīngbiàn .",
        wordChips = listOf("这:zhè", "双:shuāng", "运动:yùndòng", "鞋:xié", "穿:chuān", "起来:qǐlái", "很:hěn", "轻便:qīngbiàn", "。:."),
        correctAnswer = "这,双,运动,鞋,穿,起来,很,轻便,。",
        audioToSpeak = "这双运动鞋穿起来很轻便。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sepatu & Sepasang)
    Exercise(
        id = "u33_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s3_p1_m1", "鞋", "xié", "sepatu"),
            MatchPairItem("u33_s3_p1_m2", "双", "shuāng", "pasang"),
            MatchPairItem("u33_s3_p1_m3", "运动鞋", "yùndòngxié", "sepatu olahraga"),
            MatchPairItem("u33_s3_p1_m4", "轻便", "qīngbiàn", "ringan praktis")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (sepatu -> xié)
    Exercise(
        id = "u33_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepatu",
        sentenceWithBlank = "鞋 (________)",
        targetHanzi = "鞋",
        targetPinyin = "xié",
        correctAnswer = "xie",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "鞋"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia membeli sepasang sepatu baru bersiap ikut lomba.",
        targetHanzi = "他 买 了 一 双 新 鞋 准备 比赛 。",
        targetPinyin = "Tā mǎi le yì shuāng xīn xié zhǔnbèi bǐsài .",
        wordChips = listOf("他:tā", "买:mǎi", "了:le", "一:yì", "双:shuāng", "新:xīn", "鞋:xié", "准备:zhǔnbèi", "比赛:bǐsài", "。:."),
        correctAnswer = "他,买,了,一,双,新,鞋,准备,比赛,。",
        illustrationRes = 0,
        audioToSpeak = "他买了一双新鞋准备比赛。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 给 我 一 双 筷子 和 一 个 勺子 。",
        targetPinyin = "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè sháozi .",
        targetTranslation = "Tolong beri saya sepasang sumpit dan sebuah sendok.",
        correctAnswer = "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè sháozi .\\n请 给 我 一 双 筷子 和 一 个 勺子 。",
        options = listOf(
            "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè sháozi .\\n请 给 我 一 双 筷子 和 一 个 勺子 。",
            "Qǐng gěi wǒ yì shuāng kuàizi hé yí gè wǎn .\\n请 给 我 一 双 筷子 和 一 个 碗 。",
            "Qǐng gěi tā yì bǎ chāzi hé yí gè pánzi .\\n请 给 他 一 把 叉子 和 一 个 盘子 。"
        ),
        audioToSpeak = "请给我一双筷子和一个勺子。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (双 -> pasang)
    Exercise(
        id = "u33_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "双",
        targetPinyin = "shuāng",
        targetTranslation = "pasang",
        correctAnswer = "pasang",
        audioToSpeak = "双",
        pictureOptions = listOf(
            PictureOption("u33_s3_p1_opt7_1", "pasang", "", R.drawable.art_child_boy, true),
            PictureOption("u33_s3_p1_opt7_2", "tas", "", R.drawable.ic_cloth_bag, false),
            PictureOption("u33_s3_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u33_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (pasang -> shuāng)
    Exercise(
        id = "u33_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasang",
        sentenceWithBlank = "双 (________)",
        targetHanzi = "双",
        targetPinyin = "shuāng",
        correctAnswer = "shuang",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "双"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Ibu membelikan saya sepasang sepatu kulit hitam.)
    Exercise(
        id = "u33_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu membelikan saya sepasang sepatu kulit hitam.",
        targetHanzi = "妈妈 给 我 买 了 一 双 黑 皮鞋 。",
        targetPinyin = "Māma gěi wǒ mǎi le yì shuāng hēi píxié .",
        wordChips = listOf("妈妈:māma", "给:gěi", "我:wǒ", "买:mǎi", "了:le", "一:yì", "双:shuāng", "黑:hēi", "皮鞋:píxié", "。:."),
        correctAnswer = "妈妈,给,我,买,了,一,双,黑,皮鞋,。",
        audioToSpeak = "妈妈给我买了一双黑皮鞋。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sepatu & Pasang)
    Exercise(
        id = "u33_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s3_p1_m10_1", "鞋", "xié", "sepatu"),
            MatchPairItem("u33_s3_p1_m10_2", "双", "shuāng", "pasang"),
            MatchPairItem("u33_s3_p1_m10_3", "皮鞋", "píxié", "sepatu kulit"),
            MatchPairItem("u33_s3_p1_m10_4", "准备", "zhǔnbèi", "mempersiapkan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (刷 -> menyikat)
    Exercise(
        id = "u33_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刷",
        targetPinyin = "shuā",
        targetTranslation = "menyikat",
        correctAnswer = "menyikat",
        audioToSpeak = "刷",
        pictureOptions = listOf(
            PictureOption("u33_s3_p2_opt1", "menyikat", "", R.drawable.art_fam_home, true),
            PictureOption("u33_s3_p2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s3_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u33_s3_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pagi akhir pekan saya menyikat sepatu di balkon.)
    Exercise(
        id = "u33_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi akhir pekan saya menyikat sepatu di balkon.",
        targetHanzi = "周末 早上 我 在 阳台 刷 运动 鞋 。",
        targetPinyin = "Zhōumò zǎoshang wǒ zài yángtái shuā yùndòng xié .",
        wordChips = listOf("周末:zhōumò", "早上:zǎoshang", "我:wǒ", "在:zài", "阳台:yángtái", "刷:shuā", "运动:yùndòng", "鞋:xié", "。:."),
        correctAnswer = "周末,早上,我,在,阳台,刷,运动,鞋,。",
        audioToSpeak = "周末早上我在阳台刷运动鞋。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menyikat & Mengganti)
    Exercise(
        id = "u33_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s3_p2_m1", "刷", "shuā", "menyikat"),
            MatchPairItem("u33_s3_p2_m2", "换", "huàn", "menukar / mengganti"),
            MatchPairItem("u33_s3_p2_m3", "阳台", "yángtái", "balkon"),
            MatchPairItem("u33_s3_p2_m4", "衣服", "yīfu", "pakaian")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (menyikat -> shuā)
    Exercise(
        id = "u33_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyikat",
        sentenceWithBlank = "刷 (________)",
        targetHanzi = "刷",
        targetPinyin = "shuā",
        correctAnswer = "shua",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "刷"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah pulang ke rumah, dia pergi berganti baju dulu.",
        targetHanzi = "回到 家 之后 ， 他 先 去 换 衣服 。",
        targetPinyin = "Huídào jiā zhīhòu , tā xiān qù huàn yīfu .",
        wordChips = listOf("回到:huídào", "家:jiā", "之后:zhīhòu", "，:,", "他:tā", "先:xiān", "去:qù", "换:huàn", "衣服:yīfu", "。:."),
        correctAnswer = "回到,家,之后,，,他,先,去,换,衣服,。",
        illustrationRes = 0,
        audioToSpeak = "回到家之后，他先去换衣服。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "睡觉 之前 别 忘 了 去 刷牙 。",
        targetPinyin = "Shuìjiào zhīqián bié wàng le qù shuāyá .",
        targetTranslation = "Sebelum tidur jangan lupa menyikat gigi.",
        correctAnswer = "Shuìjiào zhīqián bié wàng le qù shuāyá .\\n睡觉 之前 别 忘 了 去 刷牙 。",
        options = listOf(
            "Shuìjiào zhīqián bié wàng le qù shuāyá .\\n睡觉 之前 别 忘 了 去 刷牙 。",
            "Chūmén zhīqián bié wàng le qù guānmén .\\n出门 之前 别 忘 了 去 关门 。",
            "Chīfàn zhīqián bié wàng le qù xǐshǒu .\\n吃饭 之前 别 忘 了 去 洗手 。"
        ),
        audioToSpeak = "睡觉之前别忘了去刷牙。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (换 -> menukar / mengganti)
    Exercise(
        id = "u33_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "换",
        targetPinyin = "huàn",
        targetTranslation = "menukar / mengganti",
        correctAnswer = "menukar / mengganti",
        audioToSpeak = "换",
        pictureOptions = listOf(
            PictureOption("u33_s3_p2_opt7_1", "menukar / mengganti", "", R.drawable.ic_shop_clothes, true),
            PictureOption("u33_s3_p2_opt7_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u33_s3_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u33_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (menukar -> huàn)
    Exercise(
        id = "u33_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menukar / mengganti",
        sentenceWithBlank = "换 (________)",
        targetHanzi = "换",
        targetPinyin = "huàn",
        correctAnswer = "huan",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "换"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Uang ini sobek, tolong ganti selembar.)
    Exercise(
        id = "u33_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Uang ini sobek, tolong ganti selembar.",
        targetHanzi = "这 张 钱 破 了 ， 请 换 一 张 。",
        targetPinyin = "Zhè zhāng qián pò le , qǐng huàn yì zhāng .",
        wordChips = listOf("这:zhè", "张:zhāng", "钱:qián", "破:pò", "了:le", "，:,", "请:qǐng", "换:huàn", "一:yì", "张:zhāng", "。:."),
        correctAnswer = "这,张,钱,破,了,，,请,换,一,张,。",
        audioToSpeak = "这张钱破了，请换一张。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menyikat & Mengganti)
    Exercise(
        id = "u33_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s3_p2_m10_1", "刷", "shuā", "menyikat"),
            MatchPairItem("u33_s3_p2_m10_2", "换", "huàn", "menukar / ganti"),
            MatchPairItem("u33_s3_p2_m10_3", "刷牙", "shuāyá", "sikat gigi"),
            MatchPairItem("u33_s3_p2_m10_4", "之后", "zhīhòu", "setelah")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Perlengkapan Hujan & Spektrum Warna (雨衣, 伞, 黄色, 蓝)
# =========================================================================
k4_p1_q4 = make_keys("yuyi")
k4_p1_q8 = make_keys("san")
k4_p2_q4 = make_keys("huangse")
k4_p2_q8 = make_keys("lan")

check_tokens("外面 下 大雨 ， 骑车 必须 穿 雨衣 。", "Wàimiàn xià dàyǔ , qíchē bìxū chuān yǔyī .")
check_tokens("天 阴 了 ， 出门 记得 带 一 把 伞 。", "Tiān yīn le , chūmén jìde dài yì bǎ sǎn .")
check_tokens("我 把 雨伞 放 在 了 门 旁边 。", "Wǒ bǎ yǔsǎn fàng zài le mén pángbiān .")
check_tokens("我 把 雨衣 放 在 了 车 里面 。", "Wǒ bǎ yǔyī fàng zài le chē lǐmiàn .")
check_tokens("他 把 书包 放 在 了 桌 旁边 。", "Tā bǎ shūbāo fàng zài le zhuō pángbiān .")
check_tokens("那个 小孩 的 雨衣 是 明 黄色 的 。", "Nàge xiǎohái de yǔyī shì míng huángsè de .")

check_tokens("秋天 树上 的 叶子 都 变 成 了 黄色 。", "Qiūtiān shùshang de yèzi dōu biàn chéng le huángsè .")
check_tokens("晴天 的 天空 显得 格外 的 蓝 。", "Qíngtiān de tiānkōng xiǎnde géwài de lán .")
check_tokens("她 穿 着 一 条 蓝 裙子 。", "Tā chuān zhe yì tiáo lán qúnzi .")
check_tokens("他 穿 着 一 件 红 上衣 。", "Tā chuān zhe yí jiàn hóng shàngyī .")
check_tokens("我 戴 着 一 顶 白 帽子 。", "Wǒ dài zhe yì dǐng bái màozi .")
check_tokens("那 辆 蓝 汽车 是 我 叔叔 的 。", "Nà liàng lán qìchē shì wǒ shūshu de .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (雨衣 -> jas hujan)
    Exercise(
        id = "u33_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雨衣",
        targetPinyin = "yǔyī",
        targetTranslation = "jas hujan",
        correctAnswer = "jas hujan",
        audioToSpeak = "雨衣",
        pictureOptions = listOf(
            PictureOption("u33_s4_p1_opt1", "jas hujan", "", R.drawable.ic_weather_rain, true),
            PictureOption("u33_s4_p1_opt2", "baju", "", R.drawable.ic_shop_clothes, false),
            PictureOption("u33_s4_p1_opt3", "celana", "", R.drawable.ic_cloth_pants, false),
            PictureOption("u33_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Hujan lebat bersepeda harus pakai jas hujan.)
    Exercise(
        id = "u33_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar hujan lebat, bersepeda harus memakai jas hujan.",
        targetHanzi = "外面 下 大雨 ， 骑车 必须 穿 雨衣 。",
        targetPinyin = "Wàimiàn xià dàyǔ , qíchē bìxū chuān yǔyī .",
        wordChips = listOf("外面:wàimiàn", "下:xià", "大雨:dàyǔ", "，:,", "骑车:qíchē", "必须:bìxū", "穿:chuān", "雨衣:yǔyī", "。:."),
        correctAnswer = "外面,下,大雨,，,骑车,必须,穿,雨衣,。",
        audioToSpeak = "外面下大雨，骑车必须穿雨衣。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jas Hujan & Payung)
    Exercise(
        id = "u33_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s4_p1_m1", "雨衣", "yǔyī", "jas hujan"),
            MatchPairItem("u33_s4_p1_m2", "伞", "sǎn", "payung"),
            MatchPairItem("u33_s4_p1_m3", "下大雨", "xià dàyǔ", "hujan lebat"),
            MatchPairItem("u33_s4_p1_m4", "必须", "bìxū", "harus / wajib")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (jas hujan -> yǔyī)
    Exercise(
        id = "u33_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jas hujan",
        sentenceWithBlank = "雨衣 (________)",
        targetHanzi = "雨衣",
        targetPinyin = "yǔyī",
        correctAnswer = "yuyi",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "雨衣"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit mendung, keluar rumah ingat bawa payung.",
        targetHanzi = "天 阴 了 ， 出门 记得 带 一 把 伞 。",
        targetPinyin = "Tiān yīn le , chūmén jìde dài yì bǎ sǎn .",
        wordChips = listOf("天:tiān", "阴:yīn", "了:le", "，:,", "出门:chūmén", "记得:jìde", "带:dài", "一:yì", "把:bǎ", "伞:sǎn", "。:."),
        correctAnswer = "天,阴,了,，,出门,记得,带,一,把,伞,。",
        illustrationRes = 0,
        audioToSpeak = "天阴了，出门记得带一把伞。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 把 雨伞 放 在 了 门 旁边 。",
        targetPinyin = "Wǒ bǎ yǔsǎn fàng zài le mén pángbiān .",
        targetTranslation = "Saya menaruh payung di sebelah pintu.",
        correctAnswer = "Wǒ bǎ yǔsǎn fàng zài le mén pángbiān .\\n我 把 雨伞 放 在 了 门 旁边 。",
        options = listOf(
            "Wǒ bǎ yǔsǎn fàng zài le mén pángbiān .\\n我 把 雨伞 放 在 了 门 旁边 。",
            "Wǒ bǎ yǔyī fàng zài le chē lǐmiàn .\\n我 把 雨衣 放 在 了 车 里面 。",
            "Tā bǎ shūbāo fàng zài le zhuō pángbiān .\\n他 把 书包 放 在 了 桌 旁边 。"
        ),
        audioToSpeak = "我把雨伞放在了门旁边。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (伞 -> payung)
    Exercise(
        id = "u33_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伞",
        targetPinyin = "sǎn",
        targetTranslation = "payung",
        correctAnswer = "payung",
        audioToSpeak = "伞",
        pictureOptions = listOf(
            PictureOption("u33_s4_p1_opt7_1", "payung", "", R.drawable.ic_weather_rain, true),
            PictureOption("u33_s4_p1_opt7_2", "tas", "", R.drawable.ic_cloth_bag, false),
            PictureOption("u33_s4_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u33_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (payung -> sǎn)
    Exercise(
        id = "u33_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "payung",
        sentenceWithBlank = "伞 (________)",
        targetHanzi = "伞",
        targetPinyin = "sǎn",
        correctAnswer = "san",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "伞"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Jas hujan anak itu berwarna kuning terang.)
    Exercise(
        id = "u33_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jas hujan anak itu berwarna kuning terang.",
        targetHanzi = "那个 小孩 的 雨衣 是 明 黄色 的 。",
        targetPinyin = "Nàge xiǎohái de yǔyī shì míng huángsè de .",
        wordChips = listOf("那个:nàge", "小孩:xiǎohái", "的:de", "雨衣:yǔyī", "是:shì", "明:míng", "黄色:huángsè", "的:de", "。:."),
        correctAnswer = "那个,小孩,的,雨衣,是,明,黄色,的,。",
        audioToSpeak = "那个小孩的雨衣是明黄色的。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jas Hujan & Payung)
    Exercise(
        id = "u33_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s4_p1_m10_1", "雨衣", "yǔyī", "jas hujan"),
            MatchPairItem("u33_s4_p1_m10_2", "伞", "sǎn", "payung"),
            MatchPairItem("u33_s4_p1_m10_3", "记得", "jìde", "ingat"),
            MatchPairItem("u33_s4_p1_m10_4", "旁边", "pángbiān", "sebelah / samping")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (黄色 -> warna kuning)
    Exercise(
        id = "u33_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黄色",
        targetPinyin = "huángsè",
        targetTranslation = "warna kuning",
        correctAnswer = "warna kuning",
        audioToSpeak = "黄色",
        pictureOptions = listOf(
            PictureOption("u33_s4_p2_opt1", "warna kuning", "", R.drawable.ic_color_green, true),
            PictureOption("u33_s4_p2_opt2", "merah", "", R.drawable.ic_color_red, false),
            PictureOption("u33_s4_p2_opt3", "putih", "", R.drawable.ic_color_white, false),
            PictureOption("u33_s4_p2_opt4", "hitam", "", R.drawable.ic_color_black, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Musim gugur daun di pohon berubah jadi kuning.)
    Exercise(
        id = "u33_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daun di pohon saat musim gugur berubah menjadi warna kuning.",
        targetHanzi = "秋天 树上 的 叶子 都 变 成 了 黄色 。",
        targetPinyin = "Qiūtiān shùshang de yèzi dōu biàn chéng le huángsè .",
        wordChips = listOf("秋天:qiūtiān", "树上:shùshang", "的:de", "叶子:yèzi", "都:dōu", "变:biàn", "成:chéng", "了:le", "黄色:huángsè", "。:."),
        correctAnswer = "秋天,树上,的,叶子,都,变,成,了,黄色,。",
        audioToSpeak = "秋天树上的叶子都变成了黄色。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kuning & Biru)
    Exercise(
        id = "u33_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s4_p2_m1", "黄色", "huángsè", "warna kuning"),
            MatchPairItem("u33_s4_p2_m2", "蓝", "lán", "warna biru"),
            MatchPairItem("u33_s4_p2_m3", "秋天", "qiūtiān", "musim gugur"),
            MatchPairItem("u33_s4_p2_m4", "晴天", "qíngtiān", "hari cerah")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kuning -> huángsè)
    Exercise(
        id = "u33_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna kuning",
        sentenceWithBlank = "黄色 (________)",
        targetHanzi = "黄色",
        targetPinyin = "huángsè",
        correctAnswer = "huangse",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "黄色"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit hari cerah tampak sangat biru.",
        targetHanzi = "晴天 的 天空 显得 格外 的 蓝 。",
        targetPinyin = "Qíngtiān de tiānkōng xiǎnde géwài de lán .",
        wordChips = listOf("晴天:qíngtiān", "的:de", "天空:tiānkōng", "显得:xiǎnde", "格外:géwài", "的:de", "蓝:lán", "。:."),
        correctAnswer = "晴天,的,天空,显得,格外,的,蓝,。",
        illustrationRes = 0,
        audioToSpeak = "晴天的天空显得格外湛蓝。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 穿 着 一 条 蓝 裙子 。",
        targetPinyin = "Tā chuān zhe yì tiáo lán qúnzi .",
        targetTranslation = "Dia memakai sebuah rok biru.",
        correctAnswer = "Tā chuān zhe yì tiáo lán qúnzi .\\n她 穿 着 一 条 蓝 裙子 。",
        options = listOf(
            "Tā chuān zhe yì tiáo lán qúnzi .\\n她 穿 着 一 条 蓝 裙子 。",
            "Tā chuān zhe yí jiàn hóng shàngyī .\\n他 穿 着 一 件 红 上衣 。",
            "Wǒ dài zhe yì dǐng bái màozi .\\n我 戴 着 一 顶 白 帽子 。"
        ),
        audioToSpeak = "她穿着一条蓝裙子。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (蓝 -> warna biru)
    Exercise(
        id = "u33_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蓝",
        targetPinyin = "lán",
        targetTranslation = "warna biru",
        correctAnswer = "warna biru",
        audioToSpeak = "蓝",
        pictureOptions = listOf(
            PictureOption("u33_s4_p2_opt7_1", "warna biru", "", R.drawable.ic_color_white, true),
            PictureOption("u33_s4_p2_opt7_2", "merah", "", R.drawable.ic_color_red, false),
            PictureOption("u33_s4_p2_opt7_3", "hijau", "", R.drawable.ic_color_green, false),
            PictureOption("u33_s4_p2_opt7_4", "hitam", "", R.drawable.ic_color_black, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (biru -> lán)
    Exercise(
        id = "u33_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna biru",
        sentenceWithBlank = "蓝 (________)",
        targetHanzi = "蓝",
        targetPinyin = "lán",
        correctAnswer = "lan",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "蓝"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Mobil biru itu milik paman saya.)
    Exercise(
        id = "u33_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil biru itu adalah milik paman saya.",
        targetHanzi = "那 辆 蓝 汽车 是 我 叔叔 的 。",
        targetPinyin = "Nà liàng lán qìchē shì wǒ shūshu de .",
        wordChips = listOf("那:nà", "辆:liàng", "蓝:lán", "汽车:qìchē", "是:shì", "我:wǒ", "叔叔:shūshu", "的:de", "。:."),
        correctAnswer = "那,辆,蓝,汽车,是,我,叔叔,的,。",
        audioToSpeak = "那辆蓝汽车是我叔叔的。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kuning & Biru)
    Exercise(
        id = "u33_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s4_p2_m10_1", "黄色", "huángsè", "warna kuning"),
            MatchPairItem("u33_s4_p2_m10_2", "蓝", "lán", "warna biru"),
            MatchPairItem("u33_s4_p2_m3", "天空", "tiānkōng", "langit"),
            MatchPairItem("u33_s4_p2_m4", "汽车", "qìchē", "mobil")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Barang Bawaan, Sanitasi & Evaluasi Bab 33 (箱子, 行李, 牙刷, 洗澡)
# =========================================================================
k5_p1_q4 = make_keys("xiangzi")
k5_p1_q8 = make_keys("xingli")
k5_p2_q4 = make_keys("yashua")
k5_p2_q8 = make_keys("xizao")

check_tokens("这个 箱子 里 装 的 全 是 厚 衣服 。", "Zhège xiāngzi lǐ zhuāng de quán shì hòu yīfu .")
check_tokens("下 飞机 后 我们 在 那里 等 行李 。", "Xià fēijī hòu wǒmen zài nàlǐ děng xíngli .")
check_tokens("他 的 行李 很 多 ， 需要 帮助 。", "Tā de xíngli hěn duō , xūyào bāngzhù .")
check_tokens("他 的 包袱 很 重 ， 需要 帮忙 。", "Tā de bāofu hěn zhòng , xūyào bāngmáng .")
check_tokens("他 的 钱包 很 轻 ， 没有 钞票 。", "Tā de qiánbāo hěn qīng , méiyǒu chāopiào .")
check_tokens("这个 大 箱子 太 重 了 ， 帮 我 拿 一下 。", "Zhège dà xiāngzi tài zhòng le , bāng wǒ ná yíxià .")

check_tokens("每 三 个 月 最好 换 一 把 新 牙刷 。", "Měi sān gè yuè zuìhǎo huàn yì bǎ xīn yáshuā .")
check_tokens("打 完 篮球 出 了 汗 ， 我 想 先 洗澡 。", "Dǎ wán lánqiú chū le hàn , wǒ xiǎng xiān xǐzǎo .")
check_tokens("晚上 洗澡 的 水 非常 的 暖和 。", "Wǎnshang xǐzǎo de shuǐ fēicháng de nuǎnhuo .")
check_tokens("早上 洗脸 的 水 非常 的 清凉 。", "Zǎoshang xǐliǎn de shuǐ fēicháng de qīngliáng .")
check_tokens("下午 游泳 的 水 非常 的 舒服 。", "Xiàwǔ yóuyǒng de shuǐ fēicháng de shūfu .")
check_tokens("你 用 这 把 新 牙刷 去 刷牙 吧 。", "Nǐ yòng zhè bǎ xīn yáshuā qù shuāyá ba .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (箱子 -> koper / kotak)
    Exercise(
        id = "u33_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "箱子",
        targetPinyin = "xiāngzi",
        targetTranslation = "koper / kotak",
        correctAnswer = "koper / kotak",
        audioToSpeak = "箱子",
        pictureOptions = listOf(
            PictureOption("u33_s5_p1_opt1", "koper / kotak", "", R.drawable.ic_cloth_bag, true),
            PictureOption("u33_s5_p1_opt2", "baju", "", R.drawable.ic_shop_clothes, false),
            PictureOption("u33_s5_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u33_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kotak ini berisi pakaian tebal.)
    Exercise(
        id = "u33_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam kotak ini berisi pakaian tebal musim dingin.",
        targetHanzi = "这个 箱子 里 装 的 全 是 厚 衣服 。",
        targetPinyin = "Zhège xiāngzi lǐ zhuāng de quán shì hòu yīfu .",
        wordChips = listOf("这个:zhège", "箱子:xiāngzi", "里:lǐ", "装:zhuāng", "的:de", "全:quán", "是:shì", "厚:hòu", "衣服:yīfu", "。:."),
        correctAnswer = "这个,箱子,里,装,的,全,是,厚,衣服,。",
        audioToSpeak = "这个箱子里装的全都是冬天的厚衣服。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Koper & Bagasi)
    Exercise(
        id = "u33_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s5_p1_m1", "箱子", "xiāngzi", "koper / kotak"),
            MatchPairItem("u33_s5_p1_m2", "行李", "xíngli", "bagasi / barang bawaan"),
            MatchPairItem("u33_s5_p1_m3", "衣服", "yīfu", "pakaian"),
            MatchPairItem("u33_s5_p1_m4", "飞机", "fēijī", "pesawat terbang")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (koper -> xiāngzi)
    Exercise(
        id = "u33_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "koper / kotak",
        sentenceWithBlank = "箱子 (________)",
        targetHanzi = "箱子",
        targetPinyin = "xiāngzi",
        correctAnswer = "xiangzi",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "箱子"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah turun pesawat kita di sana menunggu bagasi.",
        targetHanzi = "下 飞机 后 我们 在 那里 等 行李 。",
        targetPinyin = "Xià fēijī hòu wǒmen zài nàlǐ děng xíngli .",
        wordChips = listOf("下:xià", "飞机:fēijī", "后:hòu", "我们:wǒmen", "在:zài", "那里:nàlǐ", "等:děng", "行李:xíngli", "。:."),
        correctAnswer = "下,飞机,后,我们,在,那里,等,行李,。",
        illustrationRes = 0,
        audioToSpeak = "下飞机后我们在那里等行李。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 行李 很 多 ， 需要 帮助 。",
        targetPinyin = "Tā de xíngli hěn duō , xūyào bāngzhù .",
        targetTranslation = "Bawaan bagasinya sangat banyak, butuh bantuan.",
        correctAnswer = "Tā de xíngli hěn duō , xūyào bāngzhù .\\n他 的 行李 很 多 ， 需要 帮助 。",
        options = listOf(
            "Tā de xíngli hěn duō , xūyào bāngzhù .\\n他 的 行李 很 多 ， 需要 帮助 。",
            "Tā de bāofu hěn zhòng , xūyào bāngmáng .\\n他 的 包袱 很 重 ， 需要 帮忙 。",
            "Tā de qiánbāo hěn qīng , méiyǒu chāopiào .\\n他 的 钱包 很 轻 ， 没有 钞票 。"
        ),
        audioToSpeak = "他的行李很多，需要帮助。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (行李 -> bagasi)
    Exercise(
        id = "u33_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行李",
        targetPinyin = "xíngli",
        targetTranslation = "bagasi / barang bawaan",
        correctAnswer = "bagasi / barang bawaan",
        audioToSpeak = "行李",
        pictureOptions = listOf(
            PictureOption("u33_s5_p1_opt7_1", "bagasi / barang bawaan", "", R.drawable.ic_cloth_bag, true),
            PictureOption("u33_s5_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s5_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u33_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (bagasi -> xíngli)
    Exercise(
        id = "u33_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagasi / barang bawaan",
        sentenceWithBlank = "行李 (________)",
        targetHanzi = "行李",
        targetPinyin = "xíngli",
        correctAnswer = "xingli",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "行李"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Koper besar ini berat, bantu saya bawa.)
    Exercise(
        id = "u33_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Koper besar ini terlalu berat, bantu saya angkat sebentar.",
        targetHanzi = "这个 大 箱子 太 重 了 ， 帮 我 拿 一下 。",
        targetPinyin = "Zhège dà xiāngzi tài zhòng le , bāng wǒ ná yíxià .",
        wordChips = listOf("这个:zhège", "大:dà", "箱子:xiāngzi", "太:tài", "重:zhòng", "了:le", "，:,", "帮:bāng", "我:wǒ", "拿:ná", "一下:yíxià", "。:."),
        correctAnswer = "这个,大,箱子,太,重,了,，,帮,我,拿,一下,。",
        audioToSpeak = "这个大箱子太重了，帮我拿一下。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Koper & Bagasi)
    Exercise(
        id = "u33_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s5_p1_m10_1", "箱子", "xiāngzi", "koper / kotak"),
            MatchPairItem("u33_s5_p1_m10_2", "行李", "xíngli", "bagasi"),
            MatchPairItem("u33_s5_p1_m10_3", "帮助", "bāngzhù", "membantu"),
            MatchPairItem("u33_s5_p1_m10_4", "太重", "tài zhòng", "terlalu berat")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (牙刷 -> sikat gigi)
    Exercise(
        id = "u33_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        targetTranslation = "sikat gigi",
        correctAnswer = "sikat gigi",
        audioToSpeak = "牙刷",
        pictureOptions = listOf(
            PictureOption("u33_s5_p2_opt1", "sikat gigi", "", R.drawable.art_person_dokter, true),
            PictureOption("u33_s5_p2_opt2", "baju", "", R.drawable.ic_shop_clothes, false),
            PictureOption("u33_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u33_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Tiap 3 bulan sebaiknya ganti sikat gigi baru.)
    Exercise(
        id = "u33_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap tiga bulan sebaiknya mengganti sikat gigi baru.",
        targetHanzi = "每 三 个 月 最好 换 一 把 新 牙刷 。",
        targetPinyin = "Měi sān gè yuè zuìhǎo huàn yì bǎ xīn yáshuā .",
        wordChips = listOf("每:měi", "三:sān", "个:gè", "月:yuè", "最好:zuìhǎo", "换:huàn", "一:yì", "把:bǎ", "新:xīn", "牙刷:yáshuā", "。:."),
        correctAnswer = "每,三,个,月,最好,换,一,把,新,牙刷,。",
        audioToSpeak = "每三个月最好更换一把新牙刷。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sikat Gigi & Mandi)
    Exercise(
        id = "u33_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s5_p2_m1", "牙刷", "yáshuā", "sikat gigi"),
            MatchPairItem("u33_s5_p2_m2", "洗澡", "xǐzǎo", "mandi"),
            MatchPairItem("u33_s5_p2_m3", "最好", "zuìhǎo", "sebaiknya"),
            MatchPairItem("u33_s5_p2_m4", "出汗", "chūhàn", "berkeringat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (sikat gigi -> yáshuā)
    Exercise(
        id = "u33_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sikat gigi",
        sentenceWithBlank = "牙刷 (________)",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        correctAnswer = "yashua",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "牙刷"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Main basket berkeringat banyak, saya ingin mandi dulu.",
        targetHanzi = "打 完 篮球 出 了 汗 ， 我 想 先 洗澡 。",
        targetPinyin = "Dǎ wán lánqiú chū le hàn , wǒ xiǎng xiān xǐzǎo .",
        wordChips = listOf("打:dǎ", "完:wán", "篮球:lánqiú", "出:chū", "了:le", "汗:hàn", "，:,", "我:wǒ", "想:xiǎng", "先:xiān", "洗澡:xǐzǎo", "。:."),
        correctAnswer = "打,完,篮球,出,了,汗,，,我,想,先,洗澡,。",
        illustrationRes = 0,
        audioToSpeak = "打完篮球出了一身汗，我想先洗个澡。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 洗澡 的 水 非常 的 暖和 。",
        targetPinyin = "Wǎnshang xǐzǎo de shuǐ fēicháng de nuǎnhuo .",
        targetTranslation = "Air mandi malam hari sangat hangat dan nyaman.",
        correctAnswer = "Wǎnshang xǐzǎo de shuǐ fēicháng de nuǎnhuo .\\n晚上 洗澡 的 水 非常 的 暖和 。",
        options = listOf(
            "Wǎnshang xǐzǎo de shuǐ fēicháng de nuǎnhuo .\\n晚上 洗澡 的 水 非常 的 暖和 。",
            "Zǎoshang xǐliǎn de shuǐ fēicháng de qīngliáng .\\n早上 洗脸 的 水 非常 的 清凉 。",
            "Xiàwǔ yóuyǒng de shuǐ fēicháng de shūfu .\\n下午 游泳 的 水 非常 的 舒服 。"
        ),
        audioToSpeak = "晚上洗澡的水非常暖和。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (洗澡 -> mandi)
    Exercise(
        id = "u33_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        targetTranslation = "mandi",
        correctAnswer = "mandi",
        audioToSpeak = "洗澡",
        pictureOptions = listOf(
            PictureOption("u33_s5_p2_opt7_1", "mandi", "", R.drawable.art_fam_home, true),
            PictureOption("u33_s5_p2_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u33_s5_p2_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mandi -> xǐzǎo)
    Exercise(
        id = "u33_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mandi",
        sentenceWithBlank = "洗澡 (________)",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        correctAnswer = "xizao",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "洗澡"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kamu pakai sikat gigi baru ini sikat gigi.)
    Exercise(
        id = "u33_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu gunakan sikat gigi baru ini untuk menyikat gigi.",
        targetHanzi = "你 用 这 把 新 牙刷 去 刷牙 吧 。",
        targetPinyin = "Nǐ yòng zhè bǎ xīn yáshuā qù shuāyá ba .",
        wordChips = listOf("你:nǐ", "用:yòng", "这:zhè", "把:bǎ", "新:xīn", "牙刷:yáshuā", "去:qù", "刷牙:shuāyá", "吧:ba", "。:."),
        correctAnswer = "你,用,这,把,新,牙刷,去,刷牙,吧,。",
        audioToSpeak = "你用这把新牙刷去刷牙吧。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Busana Bab 33)
    Exercise(
        id = "u33_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s5_p2_m10_1", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s5_p2_m10_2", "雨衣", "yǔyī", "jas hujan"),
            MatchPairItem("u33_s5_p2_m10_3", "箱子", "xiāngzi", "koper"),
            MatchPairItem("u33_s5_p2_m10_4", "洗澡", "xǐzǎo", "mandi")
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
    file_path = os.path.join(base_dir, f"Bab33Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab33Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab33Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 33 Stage 1 to 5 data files generated successfully!")
