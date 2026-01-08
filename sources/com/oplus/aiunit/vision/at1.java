package com.oplus.aiunit.vision;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.basebiz.transition.a;
import com.oplus.gallery.basebiz.transition.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BasePhotoPageTransitionAdapter.kt */
/* loaded from: classes8.dex */
public abstract class at1 implements a {

    /* renamed from: a  reason: collision with root package name */
    public paa f2067a;
    public int b = -1;
    public int c;
    public wy4 d;
    public Drawable e;
    public Intent f;
    public boolean g;
    public PhotoPageTransitionManager.b h;
    public tum i;
    public mia j;

    public wy4 A(Rect rect) {
        return this.d;
    }

    public int B() {
        return this.c;
    }

    public final tum C() {
        tum tum = this.i;
        if (tum != null) {
            return tum;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTransition");
        return null;
    }

    public final void D(ylg ylg) {
        Intrinsics.checkNotNullParameter(ylg, "listener");
        this.f2067a = ylg;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void a(int i, String str) {
        e01.e().a(i, str);
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public boolean b() {
        return this.g;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void c(int i) {
        this.b = i;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public boolean d() {
        return true;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void f(tum tum) {
        Intrinsics.checkNotNullParameter(tum, "transition");
        Intrinsics.checkNotNullParameter(tum, "<set-?>");
        this.i = tum;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final Rect g(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return e01.e().c(i, str, true);
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public PhotoPageTransitionManager.b h() {
        return this.h;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public xx0<Rect> i() {
        return C().g.b();
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public o6f k(Rect rect) {
        o6f o6f = new o6f();
        v(new zs1(o6f, A(rect), this));
        return o6f;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public String n() {
        String str = C().e;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void o(wy4 wy4) {
        this.d = wy4;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public int p() {
        return this.b;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public xx0<Color> q() {
        return C().g.a();
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void r(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.e = drawable;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void setIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(intent, "<set-?>");
        this.f = intent;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public void v(Function1<? super Drawable, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
        Drawable drawable = this.e;
        if (drawable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDrawable");
            drawable = null;
        }
        function1.invoke(drawable);
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void w(int i, String str) {
        e01.e().e(i, str, true);
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void x(int i) {
        this.c = i;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public final void y(q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "listener");
        this.j = qVar;
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public void e() {
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public void release() {
    }

    @Override // com.oplus.gallery.basebiz.transition.a
    public void z() {
    }
}
