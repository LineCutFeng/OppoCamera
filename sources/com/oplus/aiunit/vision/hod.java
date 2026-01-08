package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.standard_lib.codec.drawable.BasicOLiveImageContent;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.io.DataOutputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLiveContentDrawable.kt */
/* loaded from: classes10.dex */
public final class hod extends Drawable implements k4a {

    /* renamed from: a  reason: collision with root package name */
    public final k4a f5158a;

    public hod(BasicOLiveImageContent basicOLiveImageContent) {
        Intrinsics.checkNotNullParameter(basicOLiveImageContent, "oliveImageContent");
        this.f5158a = basicOLiveImageContent;
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean a() {
        return this.f5158a.a();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean b() {
        return this.f5158a.b();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final AVPlayer.d c() {
        return this.f5158a.c();
    }

    @Override // com.oplus.aiunit.vision.g65
    public final void d(DataOutputStream dataOutputStream) {
        Intrinsics.checkNotNullParameter(dataOutputStream, "dos");
        this.f5158a.d(dataOutputStream);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long g() {
        return this.f5158a.g();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final RectF j() {
        return this.f5158a.j();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long k() {
        return this.f5158a.k();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long m() {
        return this.f5158a.m();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final Long o() {
        return this.f5158a.o();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final RectF p() {
        return this.f5158a.p();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean q() {
        return this.f5158a.q();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long s() {
        return this.f5158a.s();
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final boolean t() {
        return this.f5158a.t();
    }

    @Override // java.lang.Object
    public final String toString() {
        return "OLiveContentDrawable(oliveImageContent: " + this.f5158a + ')';
    }

    @Override // com.oplus.aiunit.vision.k4a
    public final long u() {
        return this.f5158a.u();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
