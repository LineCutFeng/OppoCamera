package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IBrightenSession.kt */
/* loaded from: classes9.dex */
public final class ux6 {

    /* renamed from: a  reason: collision with root package name */
    public Size f11012a;
    public int b;
    public final int[] c;
    public Rect d;
    public xgc e;

    public ux6() {
        this(0);
    }

    public final boolean a() {
        Rect rect = this.d;
        if (rect.left == 0 && rect.top == 0 && rect.right == 0 && rect.bottom == 0) {
            return true;
        }
        return false;
    }

    public final void b() {
        this.d.set(0, 0, 0, 0);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(ux6.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrParameters");
        ux6 ux6 = (ux6) obj;
        if (!Intrinsics.areEqual(this.f11012a, ux6.f11012a) || this.b != ux6.b || !Arrays.equals(this.c, ux6.c) || !Intrinsics.areEqual(this.d, ux6.d)) {
            return false;
        }
        xgc xgc = this.e;
        xgc xgc2 = ux6.e;
        xgc.getClass();
        van van = new van(0.0f, 1.0f, 0.0f, 1);
        van van2 = new van(1.0f, 0.0f, 0.0f, 1);
        van van3 = new van(0.0f, 0.0f, 1.0f, 1);
        van van4 = new van(0.0f, 1.0f, 0.0f, 1);
        van van5 = new van(1.0f, 0.0f, 0.0f, 1);
        van van6 = new van(0.0f, 0.0f, 1.0f, 1);
        xgc.a(van);
        xgc.a(van2);
        xgc.a(van3);
        xgc2.a(van4);
        xgc2.a(van5);
        xgc2.a(van6);
        if (!van.equals(van4) || !van2.equals(van5) || !van3.equals(van6)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.c);
        return this.e.hashCode() + vm2.a(this.d, (hashCode + (((this.f11012a.hashCode() * 31) + this.b) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("rotation:");
        sb.append(this.b);
        sb.append(", location:");
        String arrays = Arrays.toString(this.c);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        sb.append(", rect:");
        sb.append(this.d);
        sb.append(", matrix:");
        String arrays2 = Arrays.toString(this.e.b);
        Intrinsics.checkNotNullExpressionValue(arrays2, "toString(...)");
        sb.append(arrays2);
        return sb.toString();
    }

    public ux6(int i) {
        Size size = new Size(0, 0);
        int[] iArr = new int[2];
        Rect rect = new Rect();
        xgc c = xgc.c();
        Intrinsics.checkNotNullExpressionValue(c, "obtain(...)");
        Intrinsics.checkNotNullParameter(size, "contentSize");
        Intrinsics.checkNotNullParameter(iArr, "containerLocation");
        Intrinsics.checkNotNullParameter(rect, "containerVisibleRect");
        Intrinsics.checkNotNullParameter(c, "containerMatrix");
        this.f11012a = size;
        this.b = 0;
        this.c = iArr;
        this.d = rect;
        this.e = c;
    }
}
