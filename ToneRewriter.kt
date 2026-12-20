package com.dixon.aikeyboard

object ToneRewriter {

    enum class Tone {
        PROFESSIONAL, CASUAL, CONFIDENT, FRIENDLY, FUNNY, SAVAGE, SMS, REPHRASE
    }

    fun rewrite(input: String, tone: Tone): String {
        val text = input.trim()
        if (text.isEmpty()) return input

        return when (tone) {
            Tone.PROFESSIONAL -> toProfessional(text)
            Tone.CASUAL -> toCasual(text)
            Tone.CONFIDENT -> toConfident(text)
            Tone.FRIENDLY -> toFriendly(text)
            Tone.FUNNY -> toFunny(text)
            Tone.SAVAGE -> toSavage(text)
            Tone.SMS -> toSmsShorthand(text)
            Tone.REPHRASE -> toRephrase(text)
        }
    }

    private fun cleanEnd(s: String): String = s.trimEnd('.', '!', '?', ' ')

    private fun capitalizeFirst(s: String): String {
        if (s.isEmpty()) return s
        return s.replaceFirstChar { it.uppercaseChar() }
    }

    private fun toProfessional(raw: String): String {
        var s = raw
            .replace(Regex("(?i)\bhey\b"), "Hello")
            .replace(Regex("(?i)\bhi\b"), "Hello")
            .replace(Regex("(?i)\bu\b"), "you")
            .replace(Regex("(?i)\bur\b"), "your")
            .replace(Regex("(?i)\br\b"), "are")
            .replace(Regex("(?i)\bplz\b|\bpls\b"), "please")
            .replace(Regex("(?i)\bthx\b|\btks\b"), "thank you")
            .replace(Regex("(?i)\bidk\b"), "I am not certain")
            .replace(Regex("(?i)\basap\b"), "at your earliest convenience")
            .replace(Regex("(?i)\bgonna\b"), "going to")
            .replace(Regex("(?i)\bwanna\b"), "would like to")
            .replace(Regex("(?i)\bgotta\b"), "need to")
            .replace(Regex("(?i)\bcan't\b|\bcant\b"), "am unable to")
            .replace(Regex("(?i)\bdon't\b|\bdont\b"), "do not")
            .replace(Regex("(?i)\bmsg\b"), "message")
            .replace(Regex("(?i)\bbro\b|\bdude\b|\bman\b"), "colleague")
        s = capitalizeFirst(cleanEnd(s))
        return "$s. Please let me know if you need any further information."
    }

    private fun toCasual(raw: String): String {
        var s = raw
            .replace(Regex("(?i)\bhello\b"), "hey")
            .replace(Regex("(?i)\bplease\b"), "pls")
            .replace(Regex("(?i)\bthank you\b"), "thanks")
            .replace(Regex("(?i)\bgoing to\b"), "gonna")
            .replace(Regex("(?i)\bwant to\b"), "wanna")
            .replace(Regex("(?i)\bi am\b"), "I'm")
            .replace(Regex("(?i)\bdo not\b"), "don't")
        s = cleanEnd(s)
        return "Yo, ${s.replaceFirstChar { it.lowercaseChar() }} 😎"
    }

    private fun toConfident(raw: String): String {
        var s = raw
            .replace(Regex("(?i)\bmaybe\b|\bperhaps\b"), "definitely")
            .replace(Regex("(?i)\bi think\b"), "I know")
            .replace(Regex("(?i)\bsorry\b"), "no apologies needed,")
            .replace(Regex("(?i)\bjust\b"), "")
            .replace(Regex("(?i)\btry to\b"), "")
            .replace(Regex("(?i)\bhope\b"), "expect")
            .replace(Regex("\s+"), " ")
            .trim()
        s = capitalizeFirst(cleanEnd(s))
        return "$s. Simple as that. 🔥"
    }

    private fun toFriendly(raw: String): String {
        val s = capitalizeFirst(cleanEnd(raw))
        return "Hey friend! $s 😊 Let me know what you think!"
    }

    private fun toFunny(raw: String): String {
        val s = cleanEnd(raw)
        return "$s... not even my lawyer could explain this one 😂🤣"
    }

    private fun toSavage(raw: String): String {
        val s = capitalizeFirst(cleanEnd(raw))
        return "$s. Argue with your shadow, not me. 💀"
    }

    private fun toSmsShorthand(raw: String): String {
        var s = raw
            .replace(Regex("(?i)\bby the way\b"), "btw")
            .replace(Regex("(?i)\bi don't know\b|\bi do not know\b"), "idk")
            .replace(Regex("(?i)\bfor your information\b"), "fyi")
            .replace(Regex("(?i)\bas soon as possible\b"), "asap")
            .replace(Regex("(?i)\bon my way\b"), "omw")
            .replace(Regex("(?i)\btalk to you later\b"), "ttyl")
            .replace(Regex("(?i)\bbe right back\b"), "brb")
            .replace(Regex("(?i)\bin my opinion\b"), "imo")
            .replace(Regex("(?i)\bthank you\b|\bthanks\b"), "thx")
            .replace(Regex("(?i)\bplease\b"), "pls")
            .replace(Regex("(?i)\bbecause\b"), "bcz")
            .replace(Regex("(?i)\btomorrow\b"), "tmrw")
            .replace(Regex("(?i)\btonight\b"), "2nite")
            .replace(Regex("(?i)\btoday\b"), "2day")
            .replace(Regex("(?i)\bpeople\b"), "ppl")
            .replace(Regex("(?i)\bmessage\b"), "msg")
            .replace(Regex("(?i)\babout\b"), "abt")
            .replace(Regex("(?i)\bbefore\b"), "b4")
            .replace(Regex("(?i)\bgreat\b"), "gr8")
            .replace(Regex("(?i)\blater\b"), "l8r")
            .replace(Regex("(?i)\bnever mind\b"), "nvm")
            .replace(Regex("(?i)\bwithout\b"), "w/o")
            .replace(Regex("(?i)\bwith\b"), "w/")
            .replace(Regex("(?i)\byour\b|\byou're\b"), "ur")
            .replace(Regex("(?i)\byou\b"), "u")
            .replace(Regex("(?i)\bare\b"), "r")
            .replace(Regex("(?i)\bfor\b"), "4")
            .replace(Regex("(?i)\btoo\b|\btwo\b"), "2")
            .replace(Regex("(?i)\bto\b"), "2")
            .replace(Regex("(?i)\bsee\b"), "c")
            .replace(Regex("(?i)\bgoing to\b"), "gonna")
            .replace(Regex("(?i)\bwant to\b"), "wanna")
            .replace(Regex("(?i)\bthough\b"), "tho")
            .replace(Regex("(?i)\bprobably\b"), "prob")
            .replace(Regex("(?i)\bsomething\b"), "smth")
            .replace(Regex("(?i)\bnothing\b"), "nth")
            .replace(Regex("(?i)\beverything\b"), "evrythg")
            .replace(Regex("(?i)\bfriend\b"), "frnd")
            .replace(Regex("(?i)\bweekend\b"), "wknd")
            .replace(Regex("(?i)\bminutes\b"), "mins")
            .replace(Regex("(?i)\bseconds\b"), "secs")
            .replace(Regex("(?i)\bnumber\b"), "no.")
            .replace(Regex("(?i)\baddress\b"), "addr")
            .replace(Regex("(?i)\bokay\b"), "ok")
        return s.replace(Regex("\s+"), " ").trim()
    }

    private fun toRephrase(raw: String): String {
        var s = raw
            .replace(Regex("(?i)\bi want to\b"), "I'd like to")
            .replace(Regex("(?i)\bi need to\b"), "I have to")
            .replace(Regex("(?i)\bi think\b"), "In my view,")
            .replace(Regex("(?i)\bi can't\b|\bi cannot\b"), "I'm unable to")
            .replace(Regex("(?i)\bcan you\b"), "Could you")
            .replace(Regex("(?i)\bvery good\b"), "excellent")
            .replace(Regex("(?i)\bvery bad\b"), "terrible")
            .replace(Regex("(?i)\bvery big\b"), "huge")
            .replace(Regex("(?i)\bvery small\b"), "tiny")
            .replace(Regex("(?i)\bvery important\b"), "essential")
            .replace(Regex("(?i)\bhelp me\b"), "give me a hand")
            .replace(Regex("(?i)\btell me\b"), "let me know")
            .replace(Regex("(?i)\bgive me\b"), "send me")
            .replace(Regex("(?i)\bright now\b"), "at the moment")
            .replace(Regex("(?i)\bstart\b"), "begin")
            .replace(Regex("(?i)\bfinish\b"), "complete")
            .replace(Regex("(?i)\bfix\b"), "sort out")
            .replace(Regex("(?i)\bbuy\b"), "pick up")
            .replace(Regex("(?i)\bget\b"), "obtain")
            .replace(Regex("(?i)\bcheck\b"), "look into")
            .replace(Regex("(?i)\bmake sure\b"), "ensure")
            .replace(Regex("(?i)\balso\b"), "in addition,")
            .replace(Regex("(?i)\bbut\b"), "however,")
            .replace(Regex("(?i)\bbecause\b"), "since")
            .replace(Regex("(?i)\bso\b"), "therefore")
            .replace(Regex("(?i)\bhappy\b"), "glad")
            .replace(Regex("(?i)\bsad\b"), "upset")
            .replace(Regex("(?i)\btired\b"), "exhausted")
            .replace(Regex("(?i)\bfast\b"), "quickly")
            .replace(Regex("(?i)\bhard\b"), "difficult")
            .replace(Regex("(?i)\beasy\b"), "simple")
            .replace(Regex("(?i)\bnice\b"), "great")
            .replace(Regex("(?i)\bwait\b"), "hold on")
            .replace(Regex("(?i)\bcall me\b"), "ring me")
            .replace(Regex("(?i)\btext me\b"), "drop me a message")
            .replace(Regex("(?i)\bmeet\b"), "catch up")
            .replace(Regex("\s+"), " ")
            .trim()
        return capitalizeFirst(s)
    }
}
