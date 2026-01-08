package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VirtualViewIndexSpec.kt */
/* loaded from: classes8.dex */
public final class jnn {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList f5969a = new ArrayList();

    public static int a(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "elementType");
        ArrayList arrayList = f5969a;
        if (!arrayList.contains(str)) {
            arrayList.add(str);
        }
        return i + (arrayList.indexOf(str) << 28);
    }
}
