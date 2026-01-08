package com.oplus.aiunit.vision;

import kotlin.ResultKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class kj1 {
    public static String a(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder b(Object obj, String str) {
        ResultKt.throwOnFailure(obj);
        return new StringBuilder(str);
    }
}
