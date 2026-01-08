package com.oplus.aiunit.vision;

import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StringCacheHolder.kt */
@SourceDebugExtension({"SMAP\nStringCacheHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringCacheHolder.kt\ncom/oplus/gallery/tools/StringCacheHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
/* loaded from: classes10.dex */
public final class ael {

    /* renamed from: a  reason: collision with root package name */
    public static final ael f1901a = new ael();
    public static volatile q3j b;

    @JvmStatic
    public static final String a(Throwable th, Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        String str = (String) function0.invoke();
        if (str == null) {
            return "";
        }
        if (th == null) {
            return str;
        }
        String concat = str.concat(b(th));
        Intrinsics.checkNotNull(concat);
        return concat;
    }

    @JvmStatic
    public static final String b(Throwable th) {
        if (th != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(th.getMessage());
            sb.append(' ');
            StackTraceElement[] stackTrace = th.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            sb.append(ArraysKt.getOrNull(stackTrace, 0));
            String sb2 = sb.toString();
            if (sb2 != null) {
                return sb2;
            }
        }
        return "";
    }
}
