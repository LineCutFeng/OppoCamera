package com.oplus.aiunit.vision;

import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class s13 {
    public static Object a(byte[] bArr, int i, Function1 function1) {
        return function1.invoke(UByte.m111boximpl(UByteArray.m175getw2LRezQ(bArr, i)));
    }

    public static StringBuilder b(String str, int i, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static void c(String str, String str2, String str3, String str4) {
        yzb.a(str4, str + str2 + str3);
    }
}
