package com.oplus.gallery.basebiz.transition;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.o6f;
import com.oplus.aiunit.vision.tum;
import com.oplus.aiunit.vision.wy4;
import com.oplus.aiunit.vision.xx0;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public interface a {
    void a(int i, String str);

    boolean b();

    void c(int i);

    boolean d();

    void e();

    void f(tum tum);

    Rect g(int i, String str);

    PhotoPageTransitionManager.b h();

    xx0<Rect> i();

    void j();

    o6f k(Rect rect);

    void l();

    void m(boolean z);

    String n();

    void o(wy4 wy4);

    int p();

    xx0<Color> q();

    void r(Drawable drawable);

    void release();

    void s(PhotoPageTransitionManager.TransitionType transitionType, PhotoPageTransitionManager.ExitTransitionFromType exitTransitionFromType, Rect rect, Rect rect2);

    void setIntent(Intent intent);

    void t();

    void u(float f);

    void v(Function1<? super Drawable, Unit> function1);

    void w(int i, String str);

    void x(int i);

    void y(q qVar);

    void z();
}
