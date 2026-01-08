package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.annotation.MainThread;
import androidx.core.graphics.Insets;
import com.oplus.gallery.photopager.renderer.content.tile.TileDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TileDrawable.kt */
/* loaded from: classes10.dex */
public final class n8m {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f7491a;
    public final int b;
    public final int c;
    public final Insets d;
    public final Function2<? super Rect, ? super Integer, Unit> e;
    public Bitmap f;

    public n8m(Rect rect, int i, int i2, Insets insets, @MainThread TileDrawable.h hVar) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(insets, "padding");
        this.f7491a = rect;
        this.b = i;
        this.c = i2;
        this.d = insets;
        this.e = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n8m)) {
            return false;
        }
        n8m n8m = (n8m) obj;
        if (Intrinsics.areEqual(this.f7491a, n8m.f7491a) && this.b == n8m.b && this.c == n8m.c && Intrinsics.areEqual(this.d, n8m.d) && Intrinsics.areEqual(this.e, n8m.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.d.hashCode() + l65.a(this.c, l65.a(this.b, this.f7491a.hashCode() * 31, 31), 31)) * 31;
        Function2<? super Rect, ? super Integer, Unit> function2 = this.e;
        if (function2 == null) {
            i = 0;
        } else {
            i = function2.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "TileHolder(rect=" + this.f7491a + ", level=" + this.b + ", tileSize=" + this.c + ", padding=" + this.d + ", invalidateCallback=" + this.e + ')';
    }
}
