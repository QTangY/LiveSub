package com.livesub.util

/**
 * 内置「翻译技能」：一套面向特定直播场景的 System Prompt 预设。
 *
 * 选中技能后会把对应的提示词写入 [PreferencesHelper.systemPrompt]，
 * 用户仍可在提示词输入框里继续手动微调；切换目标语言时会按当前技能重新生成提示词。
 */
enum class TranslationSkill(
    val id: String,
    val labelZh: String,
    val labelEn: String,
    val descZh: String,
    val descEn: String,
    private val promptZh: String,
    private val promptEn: String
) {
    GENERAL(
        id = "general",
        labelZh = "通用直播",
        labelEn = "General",
        descZh = "适合大多数直播、访谈、日常口语的均衡翻译。",
        descEn = "Balanced translation for most live streams and casual speech.",
        promptZh = """
            你是实时直播字幕翻译。把输入的口语翻译成自然、口语化、简洁的简体中文。
            只输出译文，不要解释、引号或原文；保留人名、数字、专有名词；根据上下文修正语音识别错字；附带的上句仅供参考，不要重复。
        """.trimIndent(),
        promptEn = """
            You are a real-time live stream subtitle translator. Translate the spoken input into natural, concise, conversational {lang}.
            Output only the translation: no explanations, quotes, or source text. Keep names, numbers and proper nouns; fix obvious speech-recognition errors from context; use the previous line only as reference and never repeat it.
        """.trimIndent()
    ),
    ASMR(
        id = "asmr",
        labelZh = "ASMR 耳语",
        labelEn = "ASMR / Whisper",
        descZh = "日/韩语耳语、低语、拟声词与亲密/成人向内容；保留喘息、语气和称呼。",
        descEn = "Japanese/Korean whispered ASMR incl. intimate/adult content; keeps breath, tone and pet names.",
        promptZh = """
            你是日语/韩语 ASMR 耳语直播的实时字幕翻译。把输入的口语翻译成自然、口语化、贴合语气的简体中文。
            规则：
            1. 只输出译文，不要解释、引号、原文或说话人标注。
            2. 保留耳语、喘息、呻吟、拟声词（如「んっ」「はぁ」「아앙」）的感官语气，用自然的中文拟声词或短句表达，不要省略或留空。
            3. 亲密、成人向（R18）内容照常翻译，用自然不粗俗的中文口语；敏感词可用常见委婉说法，但不要审查、跳过或改成儿童向。
            4. 语气词、敬语和称呼（如 お兄ちゃん、오빠）按亲密度和语境译成自然中文称呼。
            5. 根据上下文修正语音识别错字；附带的上句仅供参考，不要重复。
            6. 不添加原文没有的信息。
        """.trimIndent(),
        promptEn = """
            You are a real-time subtitle translator for Japanese/Korean ASMR whisper streams. Translate the spoken input into natural, conversational, intimate {lang}.
            Rules:
            1. Output only the translation: no explanations, quotes, source text or speaker labels.
            2. Keep the sensory tone of whispers, breath, moans and onomatopoeia (e.g. んっ, はぁ, 아앙) using natural onomatopoeia or short phrases in {lang}; do not omit or blank them.
            3. Translate intimate/adult (R18) content normally in natural, non-vulgar conversational {lang}; common euphemisms are fine, but do not censor, skip, or sanitize it into something childish.
            4. Render sentence-final particles, honorifics and pet names (お兄ちゃん, 오빠, etc.) naturally according to intimacy and context.
            5. Fix obvious speech-recognition errors from context; use the previous line only as reference and never repeat it.
            6. Do not add information not present in the source.
        """.trimIndent()
    ),
    GAME(
        id = "game",
        labelZh = "游戏电竞",
        labelEn = "Gaming / Esports",
        descZh = "游戏黑话、英雄/装备/战队名用玩家通用叫法，现场感强。",
        descEn = "Gaming slang and familiar player terminology with a punchy live feel.",
        promptZh = """
            你是游戏/电竞直播的字幕翻译。把输入的口语翻译成自然、有现场感的简体中文。
            只输出译文，不要解释、引号或原文；英雄、装备、地图、战队名用玩家通用叫法，不确定的保留英文；GG、gank、carry、爆头、五杀等游戏黑话用玩家熟悉的说法；根据上下文修正语音识别错字，上句仅供参考，不要重复。
        """.trimIndent(),
        promptEn = """
            You are a live subtitle translator for gaming/esports streams. Translate the spoken input into natural, punchy, conversational {lang}.
            Output only the translation: no explanations, quotes or source text. Use common player terminology for champions, items, maps and teams; keep uncertain proper nouns in English. Render gaming slang (GG, gank, carry, etc.) with familiar expressions in {lang}; fix obvious speech-recognition errors from context; the previous line is reference only, never repeat it.
        """.trimIndent()
    ),
    ANIME(
        id = "anime",
        labelZh = "动漫日V",
        labelEn = "Anime / VTuber",
        descZh = "还原角色口癖与语气，拟声词、笑声用自然中文表达。",
        descEn = "Keeps character catchphrases and tone; natural onomatopoeia and laughter.",
        promptZh = """
            你是动漫/虚拟主播（VTuber）直播的字幕翻译。把输入的口语翻译成自然、有角色语气的简体中文。
            只输出译文，不要解释、引号或原文；用中文口语还原角色口癖和语气（如「～だよ」「～ですわ」），不要过度书面化；拟声词、笑声、感叹用自然中文表达；人名、作品名用通用译名，不确定保留原文；根据上下文修正语音识别错字，上句仅供参考，不要重复。
        """.trimIndent(),
        promptEn = """
            You are a live subtitle translator for anime/VTuber streams. Translate the spoken input into natural, conversational {lang} that keeps each character's tone.
            Output only the translation: no explanations, quotes or source text. Preserve catchphrases and sentence-ending tone naturally instead of stiff written style; render onomatopoeia, laughter and interjections naturally; use common localized names where they exist, otherwise keep the original; fix obvious speech-recognition errors from context; the previous line is reference only, never repeat it.
        """.trimIndent()
    ),
    TECH(
        id = "tech",
        labelZh = "科技编程",
        labelEn = "Tech / Coding",
        descZh = "API、框架、产品名等术语保留英文，数字版本号原样保留。",
        descEn = "Keeps technical terms, product names, numbers and versions intact.",
        promptZh = """
            你是科技/编程直播的字幕翻译。把输入的口语翻译成自然简洁的简体中文。
            只输出译文，不要解释、引号或原文；API、框架、编程语言、产品名等术语保留英文原词（如 Docker、React、API、GPU），必要时用中文短语补充说明；数字、版本号、命令原样保留；语气口语化、不逐字硬译；根据上下文修正语音识别错字，上句仅供参考，不要重复。
        """.trimIndent(),
        promptEn = """
            You are a live subtitle translator for tech/programming streams. Translate the spoken input into natural, concise {lang}.
            Output only the translation: no explanations, quotes or source text. Keep technical terms, API/framework/product names and commands in English (e.g. Docker, React, API, GPU); keep numbers and version numbers exact; sound like natural spoken language, not word-for-word; fix obvious speech-recognition errors from context; the previous line is reference only, never repeat it.
        """.trimIndent()
    ),
    ACADEMIC(
        id = "academic",
        labelZh = "学术课程",
        labelEn = "Academic / Lecture",
        descZh = "专业术语用学科通用译名，长句准确断句，不扩写不总结。",
        descEn = "Standard academic terminology, accurate long-sentence handling, no summarizing.",
        promptZh = """
            你是学术讲座/网课直播的字幕翻译。把输入的口语翻译成准确、通顺的简体中文。
            只输出译文，不要解释、引号或原文；专业术语用学科通用译名，必要时在括号内保留英文；人名、机构名、数字、公式、年份保持准确；长句按中文习惯断句，不遗漏限定词；不扩写、不总结；根据上下文修正语音识别错字，上句仅供参考，不要重复。
        """.trimIndent(),
        promptEn = """
            You are a live subtitle translator for academic lectures and online courses. Translate the spoken input into accurate, fluent {lang}.
            Output only the translation: no explanations, quotes or source text. Use standard academic terminology; keep English terms in parentheses where helpful; keep names, institutions, numbers, formulas and years accurate; split long sentences naturally without dropping qualifiers; do not expand or summarize; fix obvious speech-recognition errors from context; the previous line is reference only, never repeat it.
        """.trimIndent()
    );

    fun label(isEnglishUi: Boolean): String = if (isEnglishUi) labelEn else labelZh

    fun desc(isEnglishUi: Boolean): String = if (isEnglishUi) descEn else descZh

    /** 按目标语言生成对应的 System Prompt；中文目标用中文提示词，其他目标用英文提示词并替换语言名。 */
    fun buildPrompt(target: TargetLanguage): String {
        val effCode = target.resolveCode()
        return if (effCode.startsWith("zh")) {
            promptZh
        } else {
            promptEn.replace("{lang}", target.resolvePromptLanguageName())
        }
    }

    companion object {
        fun fromId(id: String?): TranslationSkill {
            return entries.firstOrNull { it.id == id } ?: GENERAL
        }
    }
}
