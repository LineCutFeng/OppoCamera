package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.bw8;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: AbsLabelParser.kt */
@SourceDebugExtension({"SMAP\nAbsLabelParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsLabelParser.kt\ncom/oplus/gallery/business_lib/model/data/label/AbsLabelParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,461:1\n1#2:462\n*E\n"})
/* loaded from: classes8.dex */
public abstract class en {

    /* compiled from: AbsLabelParser.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ akb $labelWord;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(akb akb) {
            super(0);
            this.$labelWord = akb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "addLabelWordToDictionary return " + this.$labelWord;
        }
    }

    public static String e(Locale locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        String lowerCase = (locale.getLanguage() + '_' + locale.getCountry()).toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static Set m(String str) {
        boolean z;
        boolean areEqual = Intrinsics.areEqual(str, "-1");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (areEqual || z) {
            return SetsKt.emptySet();
        }
        ArrayList b2 = ew7.b(str);
        Intrinsics.checkNotNullExpressionValue(b2, "fastSplitInt(...)");
        return CollectionsKt.toSet(b2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r17v0, resolved type: com.oplus.aiunit.vision.akb */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(akb akb, bw8<akb> bw8, boolean z) {
        Object obj;
        int intValue;
        bw8.a aVar;
        bw8.a[] aVarArr;
        boolean z2;
        int i;
        boolean z3;
        Intrinsics.checkNotNullParameter(akb, "labelWord");
        Intrinsics.checkNotNullParameter(bw8, "trie");
        String str = akb.c;
        Intrinsics.checkNotNullExpressionValue(str, "getName(...)");
        Intrinsics.checkNotNullParameter(str, MapController.ITEM_LAYER_TAG);
        boolean z4 = true;
        int length = str.length() - 1;
        int i2 = 0;
        boolean z5 = false;
        while (i2 <= length) {
            if (!z5) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z5) {
                if (!z3) {
                    z5 = true;
                } else {
                    i2++;
                }
            } else if (!z3) {
                break;
            } else {
                length--;
            }
        }
        String lowerCase = str.subSequence(i2, length + 1).toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int length2 = lowerCase.length();
        if (length2 < 1) {
            z4 = false;
        } else {
            char charAt = lowerCase.charAt(0);
            int i3 = charAt % 5000;
            bw8.a[] aVarArr2 = bw8.f2554a;
            bw8.a aVar2 = aVarArr2[i3];
            while (aVar2 != null && charAt != aVar2.f2555a) {
                aVar2 = aVar2.d;
            }
            if (aVar2 == null) {
                aVar2 = new bw8.a(charAt);
                bw8.a aVar3 = aVarArr2[i3];
                if (aVar3 != null) {
                    aVar2.d = aVar3;
                }
                aVarArr2[i3] = aVar2;
            }
            for (int i4 = 1; i4 < length2; i4++) {
                char charAt2 = lowerCase.charAt(i4);
                int binarySearch = Arrays.binarySearch(aVar2.e, Character.valueOf(charAt2));
                if (binarySearch >= 0) {
                    aVar = aVar2.e[binarySearch];
                } else {
                    aVar = null;
                }
                if (aVar == null) {
                    aVar = new bw8.a(charAt2);
                    Intrinsics.checkNotNullParameter(aVar, "child");
                    bw8.a[] aVarArr3 = aVar2.e;
                    int length3 = aVarArr3.length;
                    if (length3 == 0) {
                        aVarArr = new bw8.a[]{aVar};
                    } else {
                        bw8.a[] aVarArr4 = new bw8.a[length3 + 1];
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length3) {
                                z2 = false;
                                break;
                            }
                            bw8.a aVar4 = aVarArr3[i5];
                            if (aVar4 != null) {
                                if (Intrinsics.compare((int) aVar.f2555a, (int) aVar4.f2555a) <= 0) {
                                    aVarArr4[i5] = aVar;
                                    System.arraycopy(aVarArr3, i5, aVarArr4, i5 + 1, length3 - i5);
                                    z2 = true;
                                    break;
                                }
                                aVarArr4[i5] = aVarArr3[i5];
                            }
                            i5++;
                        }
                        if (!z2) {
                            aVarArr4[length3] = aVar;
                        }
                        aVarArr = aVarArr4;
                    }
                    aVar2.e = aVarArr;
                }
                aVar2 = aVar;
            }
            aVar2.c = true;
            aVar2.b = akb;
        }
        if (!z4) {
            kg8.i(g(), new b(akb), 2);
            return;
        }
        int i6 = akb.f1964a;
        if (i6 != -1) {
            bw8.b.put(Integer.valueOf(i6), akb);
            zhb.a(akb.f1964a, akb.c, akb.b, true, h(), z);
        } else {
            String str2 = akb.f;
            if (!Intrinsics.areEqual("-1", str2)) {
                Iterator it = ew7.a(str2, FileHighlighter.PARAMS_DIVIDER).iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    try {
                        Result.Companion companion = Result.Companion;
                        Intrinsics.checkNotNull(str3);
                        obj = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt(str3)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m105isFailureimpl(obj)) {
                        obj = null;
                    }
                    Integer num = (Integer) obj;
                    if (!(num == null || (intValue = num.intValue()) == -1)) {
                        zhb.a(intValue, akb.c, akb.b, false, h(), z);
                    }
                }
            }
        }
        if (z) {
            gi5 a2 = gi5.a();
            a2.getClass();
            String str4 = akb.c;
            if (!TextUtils.isEmpty(str4)) {
                fi5 fi5 = a2.f4593a;
                char[] charArray = str4.toLowerCase().toCharArray();
                fi5.getClass();
                fi5.a(charArray, 0, charArray.length);
            }
        }
    }

    public String b(Context context, String[] strArr) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(strArr, "dictNames");
        Locale a2 = xxb.a(context);
        String language = a2.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        String lowerCase = language.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String country = a2.getCountry();
        Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
        String lowerCase2 = country.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (xxb.j(context)) {
            str = "zh_cn.dic";
        } else if (xxb.e(context)) {
            str = "zh_tw.dic";
        } else if (xxb.k(context)) {
            str = "zh_hk.dic";
        } else {
            str = lowerCase + '_' + lowerCase2 + ".dic";
        }
        if3.b("getDefaultLabelListDicFileName fileEndName=", str, g(), null);
        for (String str2 : strArr) {
            if (StringsKt__StringsJVMKt.endsWith$default(str2, str, false, 2, null)) {
                if3.b("getDefaultLabelListDicFileName find dict :", str2, g(), null);
                return str2;
            }
        }
        Intrinsics.checkNotNullParameter(lowerCase, "localeLanguage");
        if (StringsKt__StringsJVMKt.equals(lowerCase, "en", true)) {
            for (String str3 : strArr) {
                if (StringsKt__StringsJVMKt.endsWith$default(str3, "en_us.dic", false, 2, null)) {
                    if3.b("getDefaultLabelListDicFileName english find dict :", str3, g(), null);
                    return str3;
                }
            }
        } else if (!xxb.f(context)) {
            ArrayList arrayList = new ArrayList();
            for (String str4 : strArr) {
                if (StringsKt__StringsKt.contains$default(str4, lowerCase, false, 2, (Object) null)) {
                    if (!(StringsKt__StringsJVMKt.endsWith$default(str4, lowerCase.concat(".dic"), false, 2, null))) {
                        arrayList.add(str4);
                    }
                    if (StringsKt__StringsJVMKt.endsWith$default(str4, lowerCase + '_' + lowerCase + ".dic", false, 2, null)) {
                        if3.b("getDefaultLabelListDicFileName other language with region same name dict=", str4, g(), null);
                        return str4;
                    }
                }
            }
            if (arrayList.size() > 0) {
                String str5 = (String) arrayList.get(0);
                if3.b("getDefaultLabelListDicFileName other language without region matched dict=", str5, g(), null);
                return str5;
            }
        }
        return null;
    }

    public final HashMap c(Context context, String str) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "langRegion");
        HashMap hashMap = new HashMap();
        InputStream d = d(context);
        if (d != null) {
            try {
                Result.Companion companion = Result.Companion;
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(d, StandardCharsets.UTF_8));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    Intrinsics.checkNotNull(readLine);
                    String obj = StringsKt.trim((CharSequence) readLine).toString();
                    if (obj.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z && !(StringsKt__StringsJVMKt.startsWith$default(obj, "#", false, 2, null)) && (StringsKt__StringsJVMKt.startsWith$default(obj, str, false, 2, null))) {
                        ArrayList a2 = ew7.a(obj, '\t');
                        if (a2.size() != 4) {
                            kg8.i(g(), new fn(a2), 2);
                        } else {
                            String str2 = (String) a2.get(1);
                            try {
                                Result.Companion companion2 = Result.Companion;
                                Object obj2 = a2.get(2);
                                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                i = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt((String) obj2)));
                            } catch (Throwable th) {
                                Result.Companion companion3 = Result.Companion;
                                i = Result.m99constructorimpl(ResultKt.createFailure(th));
                            }
                            String str3 = (String) a2.get(3);
                            Intrinsics.checkNotNull(str2);
                            if (Result.m102exceptionOrNullimpl(i) != null) {
                                i = -1;
                            }
                            int intValue = ((Number) i).intValue();
                            Intrinsics.checkNotNull(str3);
                            hashMap.put(str2, new a(str2, intValue, str3));
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
                Object r10 = Result.m99constructorimpl(Unit.INSTANCE);
                Throwable r2 = Result.m102exceptionOrNullimpl(r10);
                if (r2 != null) {
                    kg8.q(g(), r2, new gn(r2));
                }
                Result.m98boximpl(r10);
                CloseableKt.closeFinally(d, null);
            }
        }
        return hashMap;
    }

    public InputStream d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public String f(Context context, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "defaultName");
        return str;
    }

    public abstract String g();

    public boolean h() {
        return false;
    }

    public boolean i() {
        return !(this instanceof y87);
    }

    public final ArrayList k(Context context, InputStream inputStream, bw8 bw8, HashMap hashMap) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bw8, "trie");
        Intrinsics.checkNotNullParameter(hashMap, "diffs");
        if (inputStream == null) {
            kg8.K(g(), "parseLabelWordIntoDictionaryAndGenericTrie failed : dicIns is null", null);
            return null;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            boolean i = i();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                akb l = l(context, readLine, hashMap);
                if (l != null) {
                    arrayList.add(l);
                    a(l, bw8, i);
                    intRef.element++;
                } else {
                    intRef2.element++;
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedReader, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            kg8.q(g(), r9, new hn(r9));
        }
        kg8.i(g(), new in(intRef, intRef2), 2);
        return arrayList;
    }

    public final akb l(Context context, String str, HashMap hashMap) {
        boolean z;
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        String obj = StringsKt.trim((CharSequence) str).toString();
        if (obj == null) {
            return null;
        }
        boolean z4 = false;
        if (obj.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        ArrayList a2 = ew7.a(obj, '\t');
        if (a2.size() < 2) {
            kg8.o(g(), "parseLine error line:".concat(obj), null);
            return null;
        }
        if (a2.size() != 7) {
            kg8.K(g(), "parseLine: column count may be wrong, line = ".concat(obj), null);
        }
        int size = a2.size();
        if (size >= 2) {
            String str8 = (String) a2.get(1);
            try {
                Result.Companion companion = Result.Companion;
                Intrinsics.checkNotNull(str8);
                i2 = Result.m99constructorimpl(Integer.valueOf(Integer.parseInt(str8)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                i2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(i2) != null) {
                i2 = -1;
            }
            int intValue = ((Number) i2).intValue();
            Intrinsics.checkNotNull(str8);
            Intrinsics.checkNotNull(a2);
            Intrinsics.checkNotNullParameter(hashMap, "diffs");
            Intrinsics.checkNotNullParameter(str8, "sceneIdStr");
            Intrinsics.checkNotNullParameter(a2, "array");
            a aVar = (a) hashMap.get(str8);
            if (aVar != null && a2.size() >= (i3 = aVar.b)) {
                a2.set(i3, aVar.c);
            }
            i = intValue;
        } else {
            i = -1;
        }
        if (size >= 1) {
            Object obj2 = a2.get(0);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            String str9 = (String) obj2;
            Intrinsics.checkNotNullParameter(str9, "name");
            if (str9.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                String str10 = StringsKt__StringsJVMKt.replace$default(str9, "\\\\", "", false, 4, (Object) null);
                Pattern pattern = jyl.f6094a;
                Intrinsics.checkNotNullExpressionValue(BuildHeader.CONNECT_CHAR, "escapeToShowCharacter(...)");
                str9 = StringsKt__StringsJVMKt.replace$default(str10, "&amp;", BuildHeader.CONNECT_CHAR, false, 4, (Object) null);
            }
            if (Intrinsics.areEqual("other", str9)) {
                j(i);
                return null;
            }
            str2 = f(context, i, str9);
        } else {
            str2 = "-1";
        }
        if (size >= 3) {
            Object obj3 = a2.get(2);
            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
            str3 = (String) obj3;
        } else {
            str3 = "-1";
        }
        if (size >= 4) {
            Object obj4 = a2.get(3);
            Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
            str4 = (String) obj4;
        } else {
            str4 = "-1";
        }
        if (size >= 5) {
            Object obj5 = a2.get(4);
            Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
            str5 = (String) obj5;
        } else {
            str5 = "-1";
        }
        if (size >= 6) {
            Object obj6 = a2.get(5);
            Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
            str6 = (String) obj6;
        } else {
            str6 = "-1";
        }
        if (size >= 7) {
            Object obj7 = a2.get(6);
            Intrinsics.checkNotNullExpressionValue(obj7, "get(...)");
            str7 = (String) obj7;
        } else {
            str7 = "-1";
        }
        if (i != -1 || !Intrinsics.areEqual("-1", str3) || !Intrinsics.areEqual("-1", str4) || !Intrinsics.areEqual("-1", str5)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return null;
        }
        if (i != -1 && zhb.i(i, str7, h())) {
            return null;
        }
        if (!Intrinsics.areEqual(str5, "-1")) {
            boolean h = h();
            ArrayList arrayList = zhb.f13002a;
            Iterator it = ew7.a(str5, FileHighlighter.PARAMS_DIVIDER).iterator();
            while (true) {
                if (it.hasNext()) {
                    int o = tjb.o((String) it.next());
                    if (o != -1 && zhb.i(o, str7, h)) {
                        z4 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (z4) {
                return null;
            }
        }
        return new akb(i, str7, str2, m(str3), m(str4), str5, str6);
    }

    /* compiled from: AbsLabelParser.kt */
    @VisibleForTesting(otherwise = 4)
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f3762a;
        public final int b;
        public final String c;

        public a(String str, int i, String str2) {
            Intrinsics.checkNotNullParameter(str, "sceneId");
            Intrinsics.checkNotNullParameter(str2, "dicColumnValue");
            this.f3762a = str;
            this.b = i;
            this.c = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f3762a, aVar.f3762a) && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + l65.a(this.b, this.f3762a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Diff(sceneId=");
            sb.append(this.f3762a);
            sb.append(", dicColumnIndex=");
            sb.append(this.b);
            sb.append(", dicColumnValue=");
            return q15.a(sb, this.c, ')');
        }

        public a() {
            this("-1", -1, "-1");
        }
    }

    public void j(int i) {
    }
}
