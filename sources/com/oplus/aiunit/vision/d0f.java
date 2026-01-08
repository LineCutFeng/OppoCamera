package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class d0f {
    public static StringBuilder a(String str, float f, String str2, float f2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f);
        sb.append(str2);
        sb.append(f2);
        sb.append(str3);
        return sb;
    }

    public static boolean b(fue fue, String str, String str2) {
        String fue2 = fue.toString();
        Intrinsics.checkNotNullExpressionValue(fue2, str);
        return StringsKt__StringsJVMKt.startsWith$default(str2, fue2, false, 2, null);
    }
}
