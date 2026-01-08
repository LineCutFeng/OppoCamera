package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.aiunit.vision.ei4;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.mh4;
import com.oplus.aiunit.vision.nh4;
import com.oplus.aiunit.vision.qed;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.wj4;
import com.oplus.aiunit.vision.y61;
import com.oplus.gallery.cobox.components.PlaybackOrder;
import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.cobox.preview.CoBoxView;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: Configs.kt */
/* loaded from: classes8.dex */
public interface u1 {

    /* compiled from: Configs.kt */
    /* loaded from: classes8.dex */
    public interface a extends Configs.a {
        qed<Configs.SelectedState> a();

        c.e b();

        qed<g38> d();
    }

    /* compiled from: Configs.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void c(CollageViewModel.a.b.C0741a aVar);

        void e(CollageViewModel.a.b.j jVar);

        void h(CollageViewModel.a.b.C0743b bVar);

        void k(CollageViewModel.a.b.i iVar);

        void m(CollageViewModel.a.b.l lVar);

        void n(CollageViewModel.a.b.d dVar);

        void q(CollageViewModel.a.b.f fVar);

        void t(CollageViewModel.a.b.e eVar);

        void w(CollageViewModel.a.b.h hVar);

        void x(CollageViewModel.a.b.c cVar);

        void y(CollageViewModel.a.b.g gVar);

        void z(CollageViewModel.a.b.k kVar);
    }

    /* compiled from: Configs.kt */
    /* loaded from: classes8.dex */
    public interface c {
        void a(boolean z);

        void b(nh4 nh4);

        void c(boolean z);

        void d(mh4 mh4);
    }

    /* compiled from: Configs.kt */
    /* loaded from: classes8.dex */
    public interface d {
        void a(float f);

        void b(float f);

        void c(wj4 wj4);

        void d(float f);
    }

    /* compiled from: Configs.kt */
    /* loaded from: classes8.dex */
    public interface e {
        AtomicLong a();

        void b(PlaybackOrder playbackOrder);

        void c(PlaybackState playbackState);
    }

    /* compiled from: Configs.kt */
    /* loaded from: classes8.dex */
    public interface f {
        void a(boolean z);

        void b(CoBoxView coBoxView);

        void c();

        void d(wj4 wj4);

        void e(tii tii);
    }

    /* compiled from: Configs.kt */
    /* loaded from: classes8.dex */
    public interface g extends Configs.c {
        void a(y61.a aVar);

        void c(Configs.PresentationView presentationView);
    }

    /* compiled from: Configs.kt */
    /* loaded from: classes8.dex */
    public interface h {
        void a(int i);

        void b(int i);

        void c(int i);

        void d(int i);

        void e(int i);

        void f(int i);
    }

    void a(CollageViewModel.a.b bVar);

    void b(Function1<? super e, Unit> function1);

    void c(Function1<? super g, Unit> function1);

    void d(Function1<? super a, Unit> function1);

    void e(Function1<? super d, Unit> function1);

    void f(CollageViewModel.a.d dVar);

    void g(ei4.b bVar);

    void h(Function1<? super f, Unit> function1);
}
