package org.apache.commons.codec.language.bm;

import com.oplus.aiunit.vision.agc;
import com.oplus.aiunit.vision.ahd;
import com.oplus.aiunit.vision.dkc;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.jpc;
import com.oplus.aiunit.vision.k03;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.l7j;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.y8b;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import java.util.regex.Pattern;
import org.apache.commons.codec.Resources;
import org.apache.commons.codec.language.bm.Languages;
import org.apache.commons.codec.language.bm.NameType;
import org.apache.commons.codec.language.bm.Rule;
import org.apache.commons.codec.language.bm.RuleType;

/* loaded from: classes3.dex */
public class Rule {
    public static final String ALL = "ALL";
    private static final String DOUBLE_QUOTE = "\"";
    private static final String HASH_INCLUDE = "#include";
    private static final int HASH_INCLUDE_LENGTH = 8;
    private final RPattern lContext;
    private final String pattern;
    private final PhonemeExpr phoneme;
    private final RPattern rContext;
    public static final RPattern ALL_STRINGS_RMATCHER = new ij8();
    private static final Map<NameType, Map<RuleType, Map<String, Map<String, List<Rule>>>>> RULES = new EnumMap(NameType.class);

    /* loaded from: classes3.dex */
    public interface PhonemeExpr {
        Iterable<Phoneme> getPhonemes();
    }

    /* loaded from: classes3.dex */
    public static final class PhonemeList implements PhonemeExpr {
        private final List<Phoneme> phonemes;

        public PhonemeList(List<Phoneme> list) {
            this.phonemes = list;
        }

        @Override // org.apache.commons.codec.language.bm.Rule.PhonemeExpr
        public List<Phoneme> getPhonemes() {
            return this.phonemes;
        }
    }

    /* loaded from: classes3.dex */
    public interface RPattern {
        boolean isMatch(CharSequence charSequence);
    }

    static {
        NameType[] values = NameType.values();
        for (NameType nameType : values) {
            EnumMap enumMap = new EnumMap(RuleType.class);
            RuleType[] values2 = RuleType.values();
            for (RuleType ruleType : values2) {
                HashMap hashMap = new HashMap();
                Languages.getInstance(nameType).getLanguages().forEach(new Consumer(ruleType, hashMap) { // from class: com.oplus.aiunit.vision.g7j
                    public final /* synthetic */ RuleType b;
                    public final /* synthetic */ Map c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        Rule.lambda$static$1(NameType.this, this.b, this.c, (String) obj);
                    }
                });
                if (!ruleType.equals(RuleType.RULES)) {
                    Scanner createScanner = createScanner(nameType, ruleType, MeicamVideoClipEffect.JSON_TYPE_NAME);
                    try {
                        hashMap.put(MeicamVideoClipEffect.JSON_TYPE_NAME, parseRules(createScanner, createResourceName(nameType, ruleType, MeicamVideoClipEffect.JSON_TYPE_NAME)));
                        if (createScanner != null) {
                            createScanner.close();
                        }
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th) {
                        }
                    }
                }
                enumMap.put((EnumMap) ruleType, (RuleType) Collections.unmodifiableMap(hashMap));
            }
            RULES.put(nameType, Collections.unmodifiableMap(enumMap));
        }
    }

    public Rule(String str, String str2, String str3, PhonemeExpr phonemeExpr) {
        this.pattern = str;
        this.lContext = pattern(eq.a(str2, "$"));
        this.rContext = pattern(lda.b("^", str3));
        this.phoneme = phonemeExpr;
    }

    private static boolean contains(CharSequence charSequence, char c) {
        return charSequence.chars().anyMatch(new IntPredicate(c) { // from class: com.oplus.aiunit.vision.h7j

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ char f4947a;

            {
                this.f4947a = r1;
            }

            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return Rule.lambda$contains$2(this.f4947a, i);
            }
        });
    }

    private static String createResourceName(NameType nameType, RuleType ruleType, String str) {
        return String.format("org/apache/commons/codec/language/bm/%s_%s_%s.txt", nameType.getName(), ruleType.getName(), str);
    }

    private static Scanner createScanner(NameType nameType, RuleType ruleType, String str) {
        return new Scanner(Resources.getInputStream(createResourceName(nameType, ruleType, str)), "UTF-8");
    }

    /* access modifiers changed from: private */
    public static boolean endsWith(CharSequence charSequence, CharSequence charSequence2) {
        int length = charSequence2.length();
        int length2 = charSequence.length();
        if (length > length2) {
            return false;
        }
        int i = length2 - 1;
        for (int i2 = length - 1; i2 >= 0; i2--) {
            if (charSequence.charAt(i) != charSequence2.charAt(i2)) {
                return false;
            }
            i--;
        }
        return true;
    }

    public static List<Rule> getInstance(NameType nameType, RuleType ruleType, Languages.LanguageSet languageSet) {
        Map<String, List<Rule>> instanceMap = getInstanceMap(nameType, ruleType, languageSet);
        ArrayList arrayList = new ArrayList();
        instanceMap.values().forEach(new jpc(arrayList, 1));
        return arrayList;
    }

    public static Map<String, List<Rule>> getInstanceMap(NameType nameType, RuleType ruleType, Languages.LanguageSet languageSet) {
        if (languageSet.isSingleton()) {
            return getInstanceMap(nameType, ruleType, languageSet.getAny());
        }
        return getInstanceMap(nameType, ruleType, Languages.ANY);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$contains$2(char c, int i) {
        if (i == c) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List lambda$parseRules$4(String str) {
        return new ArrayList();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$pattern$10(String str, boolean z, CharSequence charSequence) {
        if (charSequence.length() <= 0 || contains(str, charSequence.charAt(0)) != z) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$pattern$11(String str, boolean z, CharSequence charSequence) {
        if (charSequence.length() <= 0 || contains(str, charSequence.charAt(charSequence.length() - 1)) != z) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$pattern$5(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$pattern$9(String str, boolean z, CharSequence charSequence) {
        if (charSequence.length() == 1 && contains(str, charSequence.charAt(0)) == z) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$static$0(CharSequence charSequence) {
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$1(NameType nameType, RuleType ruleType, Map map, String str) {
        try {
            Scanner createScanner = createScanner(nameType, ruleType, str);
            map.put(str, parseRules(createScanner, createResourceName(nameType, ruleType, str)));
            if (createScanner != null) {
                createScanner.close();
            }
        } catch (IllegalStateException e) {
            throw new IllegalStateException("Problem processing " + createResourceName(nameType, ruleType, str), e);
        }
    }

    private static Phoneme parsePhoneme(String str) {
        int indexOf = str.indexOf("[");
        if (indexOf < 0) {
            return new Phoneme(str, Languages.ANY_LANGUAGE);
        }
        if (str.endsWith("]")) {
            return new Phoneme(str.substring(0, indexOf), Languages.LanguageSet.from(new HashSet(Arrays.asList(str.substring(indexOf + 1, str.length() - 1).split("[+]")))));
        }
        throw new IllegalArgumentException("Phoneme expression contains a '[' but does not end in ']'");
    }

    private static PhonemeExpr parsePhonemeExpr(String str) {
        if (!str.startsWith("(")) {
            return parsePhoneme(str);
        }
        if (str.endsWith(")")) {
            ArrayList arrayList = new ArrayList();
            String substring = str.substring(1, str.length() - 1);
            for (String str2 : substring.split("[|]")) {
                arrayList.add(parsePhoneme(str2));
            }
            if (substring.startsWith("|") || substring.endsWith("|")) {
                arrayList.add(new Phoneme("", Languages.ANY_LANGUAGE));
            }
            return new PhonemeList(arrayList);
        }
        throw new IllegalArgumentException("Phoneme starts with '(' so must end with ')'");
    }

    private static Map<String, List<Rule>> parseRules(Scanner scanner, String str) {
        String str2;
        HashMap hashMap = new HashMap();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (scanner.hasNextLine()) {
            int i4 = i + 1;
            String nextLine = scanner.nextLine();
            if (i3 != 0) {
                if (nextLine.endsWith("*/")) {
                    i3 = i2;
                }
            } else if (nextLine.startsWith("/*")) {
                i3 = 1;
            } else {
                int indexOf = nextLine.indexOf("//");
                if (indexOf >= 0) {
                    str2 = nextLine.substring(i2, indexOf);
                } else {
                    str2 = nextLine;
                }
                String trim = str2.trim();
                if (trim.isEmpty()) {
                    continue;
                } else if (trim.startsWith(HASH_INCLUDE)) {
                    String trim2 = trim.substring(HASH_INCLUDE_LENGTH).trim();
                    if (!trim2.contains(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR)) {
                        Scanner createScanner = createScanner(trim2);
                        try {
                            hashMap.putAll(parseRules(createScanner, str + "->" + trim2));
                            if (createScanner != null) {
                                createScanner.close();
                            }
                        } finally {
                            try {
                                throw th;
                            } catch (Throwable th) {
                            }
                        }
                    } else {
                        throw new IllegalArgumentException(k03.b("Malformed import statement '", nextLine, "' in ", str));
                    }
                } else {
                    String[] split = trim.split("\\s+");
                    if (split.length == 4) {
                        try {
                            String stripQuotes = stripQuotes(split[i2]);
                            String stripQuotes2 = stripQuotes(split[1]);
                            String stripQuotes3 = stripQuotes(split[2]);
                            AnonymousClass1 r7 = new Rule(stripQuotes, stripQuotes2, stripQuotes3, parsePhonemeExpr(stripQuotes(split[3])), i4, str, stripQuotes, stripQuotes2, stripQuotes3) { // from class: org.apache.commons.codec.language.bm.Rule.1
                                private final String loc;
                                private final int myLine;
                                final /* synthetic */ int val$cLine;
                                final /* synthetic */ String val$lCon;
                                final /* synthetic */ String val$location;
                                final /* synthetic */ String val$pat;
                                final /* synthetic */ String val$rCon;

                                {
                                    this.val$cLine = r5;
                                    this.val$location = r6;
                                    this.val$pat = r7;
                                    this.val$lCon = r8;
                                    this.val$rCon = r9;
                                    this.myLine = r5;
                                    this.loc = r6;
                                }

                                public String toString() {
                                    StringBuilder sb = new StringBuilder("Rule{line=");
                                    sb.append(this.myLine);
                                    sb.append(", loc='");
                                    sb.append(this.loc);
                                    sb.append("', pat='");
                                    sb.append(this.val$pat);
                                    sb.append("', lcon='");
                                    sb.append(this.val$lCon);
                                    sb.append("', rcon='");
                                    return vdo.a(sb, this.val$rCon, "'}");
                                }
                            };
                            i2 = 0;
                            ((List) hashMap.computeIfAbsent(((Rule) r7).pattern.substring(0, 1), new agc(2))).add(r7);
                        } catch (IllegalArgumentException e) {
                            throw new IllegalStateException(dl2.a("Problem parsing line '", i4, "' in ", str), e);
                        }
                    } else {
                        StringBuilder sb = new StringBuilder("Malformed rule statement split into ");
                        y8b.a(sb, split.length, " parts: ", nextLine, " in ");
                        sb.append(str);
                        throw new IllegalArgumentException(sb.toString());
                    }
                }
            }
            i = i4;
        }
        return hashMap;
    }

    private static RPattern pattern(String str) {
        boolean startsWith = str.startsWith("^");
        boolean endsWith = str.endsWith("$");
        int length = str.length();
        if (endsWith) {
            length--;
        }
        String substring = str.substring(startsWith ? 1 : 0, length);
        if (substring.contains("[")) {
            boolean startsWith2 = substring.startsWith("[");
            boolean endsWith2 = substring.endsWith("]");
            if (startsWith2 && endsWith2) {
                String substring2 = substring.substring(1, substring.length() - 1);
                if (!substring2.contains("[")) {
                    boolean startsWith3 = substring2.startsWith("^");
                    if (startsWith3) {
                        substring2 = substring2.substring(1);
                    }
                    boolean z = !startsWith3;
                    if (startsWith && endsWith) {
                        return new RPattern(substring2, z) { // from class: com.oplus.aiunit.vision.i7j

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ String f5377a;
                            public final /* synthetic */ boolean b;

                            {
                                this.f5377a = r1;
                                this.b = r2;
                            }

                            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                            public final boolean isMatch(CharSequence charSequence) {
                                return Rule.lambda$pattern$9(this.f5377a, this.b, charSequence);
                            }
                        };
                    }
                    if (startsWith) {
                        return new RPattern(substring2, z) { // from class: com.oplus.aiunit.vision.j7j

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ String f5792a;
                            public final /* synthetic */ boolean b;

                            {
                                this.f5792a = r1;
                                this.b = r2;
                            }

                            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                            public final boolean isMatch(CharSequence charSequence) {
                                return Rule.lambda$pattern$10(this.f5792a, this.b, charSequence);
                            }
                        };
                    }
                    if (endsWith) {
                        return new RPattern(substring2, z) { // from class: com.oplus.aiunit.vision.k7j

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ String f6203a;
                            public final /* synthetic */ boolean b;

                            {
                                this.f6203a = r1;
                                this.b = r2;
                            }

                            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                            public final boolean isMatch(CharSequence charSequence) {
                                return Rule.lambda$pattern$11(this.f6203a, this.b, charSequence);
                            }
                        };
                    }
                }
            }
        } else if (!startsWith || !endsWith) {
            if ((startsWith || endsWith) && substring.isEmpty()) {
                return ALL_STRINGS_RMATCHER;
            }
            if (startsWith) {
                return new dkc(substring);
            }
            if (endsWith) {
                return new ahd(substring);
            }
        } else if (substring.isEmpty()) {
            return new k3c();
        } else {
            return new Object(substring) { // from class: com.oplus.aiunit.vision.lt4

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f6909a;

                {
                    this.f6909a = r1;
                }

                @Override // com.oplus.aiunit.vision.bkl
                public final Object get() {
                    return lda.b("cpc close: ", this.f6909a);
                }

                @Override // org.apache.commons.codec.language.bm.Rule.RPattern
                public final boolean isMatch(CharSequence charSequence) {
                    return charSequence.equals(this.f6909a);
                }
            };
        }
        return new RPattern(str) { // from class: org.apache.commons.codec.language.bm.Rule.2
            final Pattern pattern;
            final /* synthetic */ String val$regex;

            {
                this.val$regex = r1;
                this.pattern = Pattern.compile(r1);
            }

            @Override // org.apache.commons.codec.language.bm.Rule.RPattern
            public boolean isMatch(CharSequence charSequence) {
                return this.pattern.matcher(charSequence).find();
            }
        };
    }

    /* access modifiers changed from: private */
    public static boolean startsWith(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        for (int i = 0; i < charSequence2.length(); i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    private static String stripQuotes(String str) {
        if (str.startsWith(DOUBLE_QUOTE)) {
            str = str.substring(1);
        }
        if (str.endsWith(DOUBLE_QUOTE)) {
            return str.substring(0, str.length() - 1);
        }
        return str;
    }

    public RPattern getLContext() {
        return this.lContext;
    }

    public String getPattern() {
        return this.pattern;
    }

    public PhonemeExpr getPhoneme() {
        return this.phoneme;
    }

    public RPattern getRContext() {
        return this.rContext;
    }

    public boolean patternAndContextMatches(CharSequence charSequence, int i) {
        if (i >= 0) {
            int length = this.pattern.length() + i;
            if (length <= charSequence.length() && charSequence.subSequence(i, length).equals(this.pattern) && this.rContext.isMatch(charSequence.subSequence(length, charSequence.length()))) {
                return this.lContext.isMatch(charSequence.subSequence(0, i));
            }
            return false;
        }
        throw new IndexOutOfBoundsException("Can not match pattern at negative indexes");
    }

    /* loaded from: classes3.dex */
    public static final class Phoneme implements PhonemeExpr {
        public static final Comparator<Phoneme> COMPARATOR = new l7j();
        private final Languages.LanguageSet languages;
        private final StringBuilder phonemeText;

        public Phoneme(CharSequence charSequence, Languages.LanguageSet languageSet) {
            this.phonemeText = new StringBuilder(charSequence);
            this.languages = languageSet;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ int lambda$static$0(Phoneme phoneme, Phoneme phoneme2) {
            int length = phoneme.phonemeText.length();
            int length2 = phoneme2.phonemeText.length();
            for (int i = 0; i < length; i++) {
                if (i >= length2) {
                    return 1;
                }
                int charAt = phoneme.phonemeText.charAt(i) - phoneme2.phonemeText.charAt(i);
                if (charAt != 0) {
                    return charAt;
                }
            }
            if (length < length2) {
                return -1;
            }
            return 0;
        }

        public Phoneme append(CharSequence charSequence) {
            this.phonemeText.append(charSequence);
            return this;
        }

        public Languages.LanguageSet getLanguages() {
            return this.languages;
        }

        public CharSequence getPhonemeText() {
            return this.phonemeText;
        }

        @Override // org.apache.commons.codec.language.bm.Rule.PhonemeExpr
        public Iterable<Phoneme> getPhonemes() {
            return Collections.singleton(this);
        }

        @Deprecated
        public Phoneme join(Phoneme phoneme) {
            return new Phoneme(this.phonemeText.toString() + phoneme.phonemeText.toString(), this.languages.restrictTo(phoneme.languages));
        }

        public Phoneme mergeWithLanguage(Languages.LanguageSet languageSet) {
            return new Phoneme(this.phonemeText.toString(), this.languages.merge(languageSet));
        }

        public String toString() {
            return this.phonemeText.toString() + "[" + this.languages + "]";
        }

        public Phoneme(Phoneme phoneme, Phoneme phoneme2) {
            this(phoneme.phonemeText, phoneme.languages);
            this.phonemeText.append((CharSequence) phoneme2.phonemeText);
        }

        public Phoneme(Phoneme phoneme, Phoneme phoneme2, Languages.LanguageSet languageSet) {
            this(phoneme.phonemeText, languageSet);
            this.phonemeText.append((CharSequence) phoneme2.phonemeText);
        }
    }

    private static Scanner createScanner(String str) {
        return new Scanner(Resources.getInputStream(String.format("org/apache/commons/codec/language/bm/%s.txt", str)), "UTF-8");
    }

    public static Map<String, List<Rule>> getInstanceMap(NameType nameType, RuleType ruleType, String str) {
        Map<String, List<Rule>> map = RULES.get(nameType).get(ruleType).get(str);
        if (map != null) {
            return map;
        }
        throw new IllegalArgumentException(String.format("No rules found for %s, %s, %s.", nameType.getName(), ruleType.getName(), str));
    }

    public static List<Rule> getInstance(NameType nameType, RuleType ruleType, String str) {
        return getInstance(nameType, ruleType, Languages.LanguageSet.from(new HashSet(Arrays.asList(str))));
    }
}
