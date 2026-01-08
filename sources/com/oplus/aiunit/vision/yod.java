package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.io.DataOutputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLiveDrawable.kt */
/* loaded from: classes8.dex */
public class yod extends Drawable implements zea {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable f12644a;
    public final Drawable b;
    public final zea c;

    public yod(Drawable drawable, Drawable drawable2, lpd lpd) {
        Intrinsics.checkNotNullParameter(drawable, "coverDrawable");
        Intrinsics.checkNotNullParameter(drawable2, "videoDrawable");
        Intrinsics.checkNotNullParameter(lpd, "oliveImageContent");
        this.f12644a = drawable;
        this.b = drawable2;
        this.c = lpd;
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean a() {
        return this.c.a();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean b() {
        return this.c.b();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final AVPlayer.d c() {
        return this.c.c();
    }

    @Override // com.oplus.aiunit.vision.g65
    public final void d(DataOutputStream dataOutputStream) {
        Intrinsics.checkNotNullParameter(dataOutputStream, "dos");
        this.c.d(dataOutputStream);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.f12644a.draw(canvas);
    }

    @Override // com.oplus.aiunit.vision.zea
    public final boolean e() {
        return this.c.e();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long g() {
        return this.c.g();
    }

    @Override // com.oplus.aiunit.vision.zea
    public final float getFps() {
        return this.c.getFps();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // com.oplus.aiunit.vision.zea
    public final Bitmap h() {
        return this.c.h();
    }

    @Override // com.oplus.aiunit.vision.zea
    public final Bitmap i() {
        return this.c.i();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final RectF j() {
        return this.c.j();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long k() {
        return this.c.k();
    }

    @Override // com.oplus.aiunit.vision.zea
    public final Boolean l() {
        return this.c.l();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long m() {
        return this.c.m();
    }

    @Override // com.oplus.aiunit.vision.zea
    public final void n() {
        this.c.n();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final Long o() {
        return this.c.o();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final RectF p() {
        return this.c.p();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean q() {
        return this.c.q();
    }

    @Override // com.oplus.aiunit.vision.zea
    public final void r() {
        this.c.r();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long s() {
        return this.c.s();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean t() {
        return this.c.t();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long u() {
        return this.c.u();
    }

    public boolean v() {
        if (!xv5.c(this.b) || !xv5.c(this.f12644a)) {
            return false;
        }
        return true;
    }

    public void w() {
        if (e()) {
            Bitmap h = h();
            n();
            w42.g(h);
            Bitmap i = i();
            r();
            w42.g(i);
        }
        xv5.e(this.b);
        xv5.e(this.f12644a);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
