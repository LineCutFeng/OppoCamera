package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: TimelineInfo.kt */
/* loaded from: classes8.dex */
public final class afi {

    /* renamed from: a  reason: collision with root package name */
    public IntRange f1913a;
    public IntRange b;
    public IntRange c;
    public IntRange d;
    public IntRange e;

    public afi() {
        IntRange.Companion companion = IntRange.Companion;
        IntRange empty = companion.getEMPTY();
        IntRange empty2 = companion.getEMPTY();
        IntRange empty3 = companion.getEMPTY();
        IntRange empty4 = companion.getEMPTY();
        IntRange empty5 = companion.getEMPTY();
        Intrinsics.checkNotNullParameter(empty, "visibleRange");
        Intrinsics.checkNotNullParameter(empty2, "activeRange");
        Intrinsics.checkNotNullParameter(empty3, "cacheRange");
        Intrinsics.checkNotNullParameter(empty4, "visibleBlockRange");
        Intrinsics.checkNotNullParameter(empty5, "activeBlockRange");
        this.f1913a = empty;
        this.b = empty2;
        this.c = empty3;
        this.d = empty4;
        this.e = empty5;
    }

    public final String toString() {
        return "[visR:" + this.f1913a + ",actR:" + this.b + ",cacR:" + this.c + ",visBR:" + this.d + ",actBR:" + this.e + ']';
    }
}
