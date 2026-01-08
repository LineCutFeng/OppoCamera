package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ElementHolder.kt */
/* loaded from: classes8.dex */
public final class okh {

    /* renamed from: a  reason: collision with root package name */
    public int f8096a;
    public final Rect b;

    public okh() {
        Rect rect = new Rect();
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.f8096a = -1;
        Rect rect2 = new Rect();
        this.b = rect2;
        this.f8096a = -1;
        rect2.set(rect);
    }

    public final void a(okh okh) {
        Intrinsics.checkNotNullParameter(okh, "positionInfo");
        this.f8096a = okh.f8096a;
        this.b.set(okh.b);
    }

    public okh(okh okh) {
        Intrinsics.checkNotNullParameter(okh, "positionInfo");
        this.f8096a = -1;
        Rect rect = new Rect();
        this.b = rect;
        this.f8096a = okh.f8096a;
        rect.set(okh.b);
    }
}
