package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.LongSparseArray;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TileCacheManager.kt */
/* loaded from: classes10.dex */
public final class j7m {

    /* renamed from: a  reason: collision with root package name */
    public final LongSparseArray<n8m> f5794a = new LongSparseArray<>();

    public static boolean a(int i, Rect rect, jmb jmb, HashMap hashMap) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(jmb, "levelInfo");
        Intrinsics.checkNotNullParameter(hashMap, "visibleSourceAreas");
        int i2 = jmb.c;
        if (i > jmb.d || i2 > i) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Rect rect2 = (Rect) hashMap.get(Integer.valueOf(i));
            if (rect2 == null || !rect2.contains(rect.left, rect.top)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }
}
