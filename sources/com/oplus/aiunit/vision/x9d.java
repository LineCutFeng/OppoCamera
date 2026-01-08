package com.oplus.aiunit.vision;

import java.util.ArrayDeque;
import kotlin.ranges.RangesKt;

/* compiled from: MoveTracker.kt */
/* loaded from: classes10.dex */
public final class x9d {

    /* renamed from: a  reason: collision with root package name */
    public float f12018a;
    public float b;
    public float d;
    public long c = System.currentTimeMillis();
    public final a e = new a();

    /* compiled from: MoveTracker.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayDeque<Float> f12019a = new ArrayDeque<>(4);
        public float b;
    }

    public final float a() {
        a aVar = this.e;
        ArrayDeque<Float> arrayDeque = aVar.f12019a;
        if (arrayDeque.size() == 0) {
            return 0.0f;
        }
        return RangesKt.coerceAtLeast(aVar.b / ((float) arrayDeque.size()), 1.0E-5f);
    }
}
