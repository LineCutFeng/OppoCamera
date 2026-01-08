package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.Deprecated;

/* compiled from: StateMachine.kt */
/* loaded from: classes10.dex */
public interface cxk {
    void a(Lifecycle.State state, Lifecycle.Event event);

    void b(int i);

    void c();

    @Deprecated(message = "临时版本方案，不得随便使用，下个版本删除")
    void d();

    void detach();

    void e(int i, int i2);

    void f(int i, int i2);

    void g(int i);

    int h();

    void i(bxk bxk, PhotoPager.f fVar, PhotoPager.g gVar);

    void j(int i, int i2);

    void k(int i, int i2);

    String l();

    void m(int i);
}
