package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EdrParamsGetter.kt */
/* loaded from: classes10.dex */
public final class ca5 {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<Rect, Unit> f2693a;
    public final Function1<int[], Unit> b;
    public final o8a c;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Rect, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super int[], kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public ca5(Function1<? super Rect, Unit> function1, Function1<? super int[], Unit> function12, o8a o8a) {
        Intrinsics.checkNotNullParameter(function1, "visibleRectGetter");
        Intrinsics.checkNotNullParameter(function12, "outLocationGetter");
        Intrinsics.checkNotNullParameter(o8a, IndexProtocol.CONFIG_DISPLAY);
        this.f2693a = function1;
        this.b = function12;
        this.c = o8a;
    }

    public final Size a() {
        o8a o8a = this.c;
        return new Size((int) o8a.b(), (int) o8a.a());
    }

    public final void b(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "outLocation");
        this.b.invoke(iArr);
    }

    public final void c(xgc xgc) {
        Intrinsics.checkNotNullParameter(xgc, "matrix");
        Matrix c = this.c.c();
        Intrinsics.checkNotNullParameter(c, "<this>");
        Intrinsics.checkNotNullParameter(xgc, "matrix");
        System.arraycopy(c.getMatrix(), 0, xgc.b, 0, 16);
    }

    public final void d(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.f2693a.invoke(rect);
    }
}
