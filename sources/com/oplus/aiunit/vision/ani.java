package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RegexDataMask.kt */
@SourceDebugExtension({"SMAP\nRegexDataMask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegexDataMask.kt\ncom/oplus/gallery/foundation/util/mask/RegexDataMask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1855#2,2:58\n*S KotlinDebug\n*F\n+ 1 RegexDataMask.kt\ncom/oplus/gallery/foundation/util/mask/RegexDataMask\n*L\n34#1:58,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class ani implements e8a {

    /* renamed from: a  reason: collision with root package name */
    public final Pattern f2004a;

    public ani(String str) {
        Intrinsics.checkNotNullParameter(str, "regex");
        Pattern compile = Pattern.compile(str);
        Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
        this.f2004a = compile;
    }

    @Override // com.oplus.aiunit.vision.e8a
    public final String a(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str);
        Matcher matcher = this.f2004a.matcher(str);
        boolean z = false;
        int i = 0;
        while (matcher.find()) {
            Intrinsics.checkNotNull(matcher);
            Iterator<T> it = b(str, matcher).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                int intValue = ((Number) pair.getFirst()).intValue() - i;
                int intValue2 = ((Number) pair.getSecond()).intValue() - i;
                StringBuilder sb2 = new StringBuilder();
                for (int i2 = intValue; i2 < intValue2; i2++) {
                    sb2.append('*');
                }
                i += (intValue2 - intValue) - sb2.length();
                sb.replace(intValue, intValue2, sb2.toString());
            }
        }
        if (sb.length() == 0) {
            z = true;
        }
        if (z) {
            sb.append(str);
        }
        return sb.toString();
    }

    public abstract List<Pair<Integer, Integer>> b(String str, Matcher matcher);
}
