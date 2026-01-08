package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimelineAccessibilityTouchHelper.kt */
/* loaded from: classes8.dex */
public abstract class gnh {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f4668a = new LinkedHashMap();

    public abstract void a(fnn fnn);

    public final fnn b(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "elementType");
        int c = c(i, i2, str);
        LinkedHashMap linkedHashMap = this.f4668a;
        if (c != Integer.MIN_VALUE && !linkedHashMap.containsKey(Integer.valueOf(c))) {
            linkedHashMap.put(Integer.valueOf(c), new fnn(c, i, i2, str));
        }
        return (fnn) linkedHashMap.get(Integer.valueOf(c));
    }

    public abstract int c(int i, int i2, String str);

    public abstract ArrayList d();
}
