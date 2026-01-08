package com.oplus.aiunit.vision;

import java.util.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimelinePinchController.kt */
/* loaded from: classes8.dex */
public final class j38 {

    /* renamed from: a  reason: collision with root package name */
    public final int f5734a;
    public final ArrayDeque<Float> b;
    public float c;

    public j38(int i) {
        this.f5734a = i;
        this.b = new ArrayDeque<>(i + 1);
    }

    public final void a(float f) {
        this.c += f;
        ArrayDeque<Float> arrayDeque = this.b;
        arrayDeque.addLast(Float.valueOf(f));
        if (arrayDeque.size() > this.f5734a) {
            float f2 = this.c;
            Float removeFirst = arrayDeque.removeFirst();
            Intrinsics.checkNotNullExpressionValue(removeFirst, "removeFirst(...)");
            this.c = f2 - removeFirst.floatValue();
        }
    }

    public final float b() {
        if (this.b.size() == 0) {
            return 0.0f;
        }
        return this.c / ((float) this.f5734a);
    }
}
