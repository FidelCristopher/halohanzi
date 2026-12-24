package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage1Part1Exercises = listOf(
    Exercise(
        id = "u153_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比例",
        targetPinyin = "bǐlì",
        targetTranslation = "proporsi / rasio",
        correctAnswer = "proporsi / rasio",
        audioToSpeak = "比例",
        pictureOptions = listOf(
            PictureOption("u153_s1_p1_opt1_1", "proporsi / rasio", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u153_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u153_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u153_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u153_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam eksperimen kimia ini, kita harus mencampur larutan sesuai proporsi yang tepat.",
        targetHanzi = "请 按照 准确 比例 调配 这 份 溶液 。",
        targetPinyin = "Qǐng ànzhào zhǔnquè bǐlì tiáopèi zhè fèn róngyè .",
        wordChips = listOf("请:Qǐng", "按照:ànzhào", "准确:zhǔnquè", "比例:bǐlì", "调配:tiáopèi", "这:zhè", "份:fèn", "溶液:róngyè", "。:."),
        correctAnswer = "请,按照,准确,比例,调配,这,份,溶液,。",
        audioToSpeak = "请按照准确比例调配这份溶液。"
    ),

    Exercise(
        id = "u153_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s1_p1_m3_1", "比例", "bǐlì", "proporsi / rasio"),
            MatchPairItem("u153_s1_p1_m3_2", "尺子", "chǐzi", "penggaris"),
            MatchPairItem("u153_s1_p1_m3_3", "除夕", "chúxī", "malam Tahun Baru Imlek"),
            MatchPairItem("u153_s1_p1_m3_4", "计算", "jìsuàn", "menghitung")
        )
    ),

    Exercise(
        id = "u153_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "proporsi / rasio",
        sentenceWithBlank = "比例 (________)",
        targetHanzi = "比例",
        targetPinyin = "bǐlì",
        correctAnswer = "bili",
        keyboardKeys = listOf("b", "i", "l", "c", "h", "z", "u", "x", "j", "s", "a", "n"),
        audioToSpeak = "比例"
    ),

    Exercise(
        id = "u153_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong gunakan penggaris ini untuk mengukur panjang dan lebar kertas gambar.",
        targetHanzi = "请 用 这 把 尺子 量 一下 纸 的 长度 。",
        targetPinyin = "Qǐng yòng zhè bǎ chǐzi liáng yíxià zhǐ de chángdù .",
        wordChips = listOf("请:Qǐng", "用:yòng", "这:zhè", "把:bǎ", "尺子:chǐzi", "量:liáng", "一下:yíxià", "纸:zhǐ", "的:de", "长度:chángdù", "。:."),
        correctAnswer = "请,用,这,把,尺子,量,一下,纸,的,长度,。",
        illustrationRes = 0,
        audioToSpeak = "请用这把尺子量一下纸的长度。"
    ),

    Exercise(
        id = "u153_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 张 建筑 图纸 是 严格 按照 实际 比例 绘制 的 。",
        targetPinyin = "Zhè zhāng jiànzhù túzhǐ shì yángé ànzhào shíjì bǐlì huìzhì de .",
        targetTranslation = "Gambar arsitektur ini digambar secara ketat mengikuti rasio ukuran sebenarnya.",
        correctAnswer = "Zhè zhāng jiànzhù túzhǐ shì yángé ànzhào shíjì bǐlì huìzhì de .\n这 张 建筑 图纸 是 严格 按照 实际 比例 绘制 的 。",
        options = listOf(
            "Zhè zhāng jiànzhù túzhǐ shì yángé ànzhào shíjì bǐlì huìzhì de .\n这 张 建筑 图纸 是 严格 按照 实际 比例 绘制 的 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这张建筑图纸是严格按照实际比例绘制的。"
    ),

    Exercise(
        id = "u153_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尺子",
        targetPinyin = "chǐzi",
        targetTranslation = "penggaris",
        correctAnswer = "penggaris",
        audioToSpeak = "尺子",
        pictureOptions = listOf(
            PictureOption("u153_s1_p1_opt7_1", "penggaris", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u153_s1_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u153_s1_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u153_s1_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u153_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penggaris",
        sentenceWithBlank = "尺子 (________)",
        targetHanzi = "尺子",
        targetPinyin = "chǐzi",
        correctAnswer = "chizi",
        keyboardKeys = listOf("c", "h", "i", "z", "b", "l", "u", "x", "j", "s", "a", "n"),
        audioToSpeak = "尺子"
    ),

    Exercise(
        id = "u153_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan bantuan penggaris, garis grafik statistik tampak jauh lebih lurus dan rapi.",
        targetHanzi = "用 尺子 画 出来 的 线条 更 整齐 。",
        targetPinyin = "Yòng chǐzi huà chūlái de xiàntiáo gèng zhěngqí .",
        wordChips = listOf("用:Yòng", "尺子:chǐzi", "画:huà", "出来:chūlái", "的:de", "线条:xiàntiáo", "更:gèng", "整齐:zhěngqí", "。:."),
        correctAnswer = "用,尺子,画,出来,的,线条,更,整齐,。",
        audioToSpeak = "用尺子画出来的线条更整齐。"
    ),

    Exercise(
        id = "u153_s1_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 大学 选修 科学 课程 的 学生 比例 明显 上升 。",
        targetPinyin = "Jīnnián dàxué xuǎnxiū kēxué kèchéng de xuésheng bǐlì míngxiǎn shàngshēng .",
        targetTranslation = "Tahun ini rasio mahasiswa yang mengambil mata kuliah sains meningkat secara jelas.",
        correctAnswer = "Jīnnián dàxué xuǎnxiū kēxué kèchéng de xuésheng bǐlì míngxiǎn shàngshēng .\n今年 大学 选修 科学 课程 的 学生 比例 明显 上升 。",
        options = listOf(
            "Jīnnián dàxué xuǎnxiū kēxué kèchéng de xuésheng bǐlì míngxiǎn shàngshēng .\n今年 大学 选修 科学 课程 的 学生 比例 明显 上升 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "今年大学选修科学课程的学生比例明显上升。"
    )
)

val bab153Stage1Part2Exercises = listOf(
    Exercise(
        id = "u153_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除夕",
        targetPinyin = "chúxī",
        targetTranslation = "malam Tahun Baru Imlek",
        correctAnswer = "malam Tahun Baru Imlek",
        audioToSpeak = "除夕",
        pictureOptions = listOf(
            PictureOption("u153_s1_p2_opt1_1", "malam Tahun Baru Imlek", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u153_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u153_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u153_s1_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u153_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada malam Tahun Baru Imlek, seluruh keluarga berkumpul menikmati makan malam bersama.",
        targetHanzi = "除夕 晚上 全 家 人 围坐 吃 年夜饭 。",
        targetPinyin = "Chúxī wǎnshang quán jiā rén wéizuò chī niányèfàn .",
        wordChips = listOf("除夕:Chúxī", "晚上:wǎnshang", "全:quán", "家:jiā", "人:rén", "围坐:wéizuò", "吃:chī", "年夜饭:niányèfàn", "。:."),
        correctAnswer = "除夕,晚上,全,家,人,围坐,吃,年夜饭,。",
        audioToSpeak = "除夕晚上全家人围坐吃年夜饭。"
    ),

    Exercise(
        id = "u153_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s1_p2_m3_1", "除夕", "chúxī", "malam Tahun Baru Imlek"),
            MatchPairItem("u153_s1_p2_m3_2", "计算", "jìsuàn", "menghitung"),
            MatchPairItem("u153_s1_p2_m3_3", "比例", "bǐlì", "proporsi / rasio"),
            MatchPairItem("u153_s1_p2_m3_4", "尺子", "chǐzi", "penggaris")
        )
    ),

    Exercise(
        id = "u153_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malam Tahun Baru Imlek",
        sentenceWithBlank = "除夕 (________)",
        targetHanzi = "除夕",
        targetPinyin = "chúxī",
        correctAnswer = "chuxi",
        keyboardKeys = listOf("c", "h", "u", "x", "i", "j", "s", "a", "n", "b", "l", "z"),
        audioToSpeak = "除夕"
    ),

    Exercise(
        id = "u153_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong hitung kembali total biaya proyek ini dengan teliti agar tidak ada kekeliruan.",
        targetHanzi = "请 仔细 重新 计算 一 遍 项目 总 费用 。",
        targetPinyin = "Qǐng zǐxì chóngxīn jìsuàn yí biàn xiàngmù zǒng fèiyòng .",
        wordChips = listOf("请:Qǐng", "仔细:zǐxì", "重新:chóngxīn", "计算:jìsuàn", "一:yí", "遍:biàn", "项目:xiàngmù", "总:zǒng", "费用:fèiyòng", "。:."),
        correctAnswer = "请,仔细,重新,计算,一,遍,项目,总,费用,。",
        illustrationRes = 0,
        audioToSpeak = "请仔细重新计算一遍项目总费用。"
    ),

    Exercise(
        id = "u153_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "除夕 之 夜 ， 家家户户 灯火 通明 ， 充满 欢声笑语 。",
        targetPinyin = "Chúxī zhī yè , jiājiāhùhù dēnghuǒ tōngmíng , chōngmǎn huānshēngxiàoyǔ .",
        targetTranslation = "Pada malam Tahun Baru Imlek, setiap rumah terang benderang dan penuh gelak tawa.",
        correctAnswer = "Chúxī zhī yè , jiājiāhùhù dēnghuǒ tōngmíng , chōngmǎn huānshēngxiàoyǔ .\n除夕 之 夜 ， 家家户户 灯火 通明 ， 充满 欢声笑语 。",
        options = listOf(
            "Chúxī zhī yè , jiājiāhùhù dēnghuǒ tōngmíng , chōngmǎn huānshēngxiàoyǔ .\n除夕 之 夜 ， 家家户户 灯火 通明 ， 充满 欢声笑语 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "除夕之夜，家家户户灯火通明，充满欢声笑语。"
    ),

    Exercise(
        id = "u153_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "计算",
        targetPinyin = "jìsuàn",
        targetTranslation = "menghitung",
        correctAnswer = "menghitung",
        audioToSpeak = "计算",
        pictureOptions = listOf(
            PictureOption("u153_s1_p2_opt7_1", "menghitung", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u153_s1_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u153_s1_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u153_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u153_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghitung",
        sentenceWithBlank = "计算 (________)",
        targetHanzi = "计算",
        targetPinyin = "jìsuàn",
        correctAnswer = "jisuan",
        keyboardKeys = listOf("j", "i", "s", "u", "a", "n", "c", "h", "x", "b", "l", "z"),
        audioToSpeak = "计算"
    ),

    Exercise(
        id = "u153_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rumus matematika ini membuat perhitungan luas segitiga menjadi sangat cepat.",
        targetHanzi = "这 个 公式 让 计算 面积 非常 快捷 。",
        targetPinyin = "Zhè ge gōngshì ràng jìsuàn miànjī fēicháng kuàijié .",
        wordChips = listOf("这:Zhè", "个:ge", "公式:gōngshì", "让:ràng", "计算:jìsuàn", "面积:miànjī", "非常:fēicháng", "快捷:kuàijié", "。:."),
        correctAnswer = "这,个,公式,让,计算,面积,非常,快捷,。",
        audioToSpeak = "这个公式让计算面积非常快捷。"
    ),

    Exercise(
        id = "u153_s1_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "按 这 个 速度 计算 ， 我们 提前 两 天 就 能 完工 。",
        targetPinyin = "Àn zhè ge sùdù jìsuàn , wǒmen tíqián liǎng tiān jiù néng wángōng .",
        targetTranslation = "Dihitung berdasarkan kecepatan ini, kita bisa selesai dua hari lebih awal.",
        correctAnswer = "Àn zhè ge sùdù jìsuàn , wǒmen tíqián liǎng tiān jiù néng wángōng .\n按 这 个 速度 计算 ， 我们 提前 两 天 就 能 完工 。",
        options = listOf(
            "Àn zhè ge sùdù jìsuàn , wǒmen tíqián liǎng tiān jiù néng wángōng .\n按 这 个 速度 计算 ， 我们 提前 两 天 就 能 完工 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "按这个速度计算，我们提前两天就能完工。"
    )
)
