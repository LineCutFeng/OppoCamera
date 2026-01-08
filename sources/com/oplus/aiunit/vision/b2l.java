package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.IOUtils;

/* compiled from: SourceConstants.kt */
/* loaded from: classes8.dex */
public final class b2l {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap<String, fue> f2197a = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> b = new ConcurrentHashMap<>();

    public static fue a(fue fue, String str) {
        boolean z;
        String str2;
        Intrinsics.checkNotNullParameter(fue, "oldPath");
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return fue;
        }
        String fue2 = fue.toString();
        Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
        if (StringsKt__StringsKt.contains$default(fue2, str, false, 2, (Object) null)) {
            return fue;
        }
        String str3 = fue.b;
        Intrinsics.checkNotNull(str3);
        Intrinsics.checkNotNullParameter(str3, "<this>");
        if (new Regex("[0-9]").containsMatchIn(str3)) {
            str2 = StringsKt__StringsKt.substringBefore$default(fue2, str3, (String) null, 2, (Object) null) + str + IOUtils.DIR_SEPARATOR_UNIX + str3;
        } else {
            str2 = mu4.b(fue2, IOUtils.DIR_SEPARATOR_UNIX, str);
        }
        ConcurrentHashMap<String, fue> concurrentHashMap = f2197a;
        fue fue3 = concurrentHashMap.get(str2);
        if (fue3 != null) {
            return fue3;
        }
        fue b2 = fue.b(str2);
        Intrinsics.checkNotNull(b2);
        concurrentHashMap.put(str2, b2);
        b.put(str2, str);
        Intrinsics.checkNotNullExpressionValue(b2, "apply(...)");
        return b2;
    }
}
