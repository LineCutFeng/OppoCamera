package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.collections.SetsKt;

/* compiled from: ActivityInfoExt.kt */
/* loaded from: classes9.dex */
public final class ft {

    /* renamed from: a  reason: collision with root package name */
    public static final Set<Integer> f4269a = SetsKt.setOf((Object[]) new Integer[]{-1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14});

    public static int a(int i) {
        Integer valueOf = Integer.valueOf(i);
        Set<Integer> set = f4269a;
        if (set.contains(valueOf)) {
            return i;
        }
        set.contains(2);
        return 2;
    }
}
