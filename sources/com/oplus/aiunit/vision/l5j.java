package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.view.ViewParent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RotateClipConfig.kt */
/* loaded from: classes9.dex */
public final class l5j {

    /* renamed from: a  reason: collision with root package name */
    public final float f6627a;
    public final float b;
    public final int c;
    public final Function1<ViewParent, Rect> d;
    public final Function1<Context, Boolean> e;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.ViewParent, android.graphics.Rect> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super android.content.Context, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public l5j(float f, float f2, int i, Function1<? super ViewParent, Rect> function1, Function1<? super Context, Boolean> function12) {
        this.f6627a = f;
        this.b = f2;
        this.c = i;
        this.d = function1;
        this.e = function12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l5j)) {
            return false;
        }
        l5j l5j = (l5j) obj;
        if (Float.compare(this.f6627a, l5j.f6627a) == 0 && Float.compare(this.b, l5j.b) == 0 && this.c == l5j.c && Intrinsics.areEqual(this.d, l5j.d) && Intrinsics.areEqual(this.e, l5j.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.c, ym4.a(this.b, Float.hashCode(this.f6627a) * 31, 31), 31);
        int i2 = 0;
        Function1<ViewParent, Rect> function1 = this.d;
        if (function1 == null) {
            i = 0;
        } else {
            i = function1.hashCode();
        }
        int i3 = (a2 + i) * 31;
        Function1<Context, Boolean> function12 = this.e;
        if (function12 != null) {
            i2 = function12.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "RotateClipConfig(frameLineScaleMinHeight=" + this.f6627a + ", photoViewMinimumClipWidth=" + this.b + ", clipHorizontalMargin=" + this.c + ", getPreviewArea=" + this.d + ", isEditorLandscape=" + this.e + ')';
    }
}
