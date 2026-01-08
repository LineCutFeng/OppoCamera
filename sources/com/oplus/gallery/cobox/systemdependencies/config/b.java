package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.uw3;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConfigEventPort.kt */
/* loaded from: classes8.dex */
public final class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public Function3<? super Integer, ? super Float, ? super Float, Unit> f13786a = C0718b.INSTANCE;
    public Function3<? super Integer, ? super Configs.MirrorState, ? super Configs.MirrorState, Unit> b = d.INSTANCE;
    public Function3<? super Integer, ? super Configs.WatermarkState, ? super Configs.WatermarkState, Unit> c = h.INSTANCE;
    public Function3<? super Integer, ? super Configs.MuteState, ? super Configs.MuteState, Unit> d = e.INSTANCE;
    public Function3<? super Integer, ? super Configs.SelectedState, ? super Configs.SelectedState, Unit> e = g.INSTANCE;
    public Function3<? super Integer, ? super tii, ? super tii, Unit> f = c.INSTANCE;
    public Function3<? super Integer, ? super Configs.b, ? super Configs.b, Unit> g = i.INSTANCE;
    public Function3<? super Integer, ? super Integer, ? super Integer, Unit> h = f.INSTANCE;
    public Function3<? super Integer, ? super g38, ? super g38, Unit> i = a.INSTANCE;

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function3<Integer, g38, g38, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(3);
        }

        public final void invoke(int i, g38 g38, g38 g382) {
            Intrinsics.checkNotNullParameter(g38, "<anonymous parameter 1>");
            Intrinsics.checkNotNullParameter(g382, "<anonymous parameter 2>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, g38 g38, g38 g382) {
            invoke(num.intValue(), g38, g382);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.b$b  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0718b extends Lambda implements Function3<Integer, Float, Float, Unit> {
        public static final C0718b INSTANCE = new C0718b();

        public C0718b() {
            super(3);
        }

        public final void invoke(int i, float f, float f2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Float f, Float f2) {
            invoke(num.intValue(), f.floatValue(), f2.floatValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function3<Integer, tii, tii, Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(3);
        }

        public final void invoke(int i, tii tii, tii tii2) {
            Intrinsics.checkNotNullParameter(tii, "<anonymous parameter 1>");
            Intrinsics.checkNotNullParameter(tii2, "<anonymous parameter 2>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, tii tii, tii tii2) {
            invoke(num.intValue(), tii, tii2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function3<Integer, Configs.MirrorState, Configs.MirrorState, Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(3);
        }

        public final void invoke(int i, Configs.MirrorState mirrorState, Configs.MirrorState mirrorState2) {
            Intrinsics.checkNotNullParameter(mirrorState, "<anonymous parameter 1>");
            Intrinsics.checkNotNullParameter(mirrorState2, "<anonymous parameter 2>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.MirrorState mirrorState, Configs.MirrorState mirrorState2) {
            invoke(num.intValue(), mirrorState, mirrorState2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function3<Integer, Configs.MuteState, Configs.MuteState, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(3);
        }

        public final void invoke(int i, Configs.MuteState muteState, Configs.MuteState muteState2) {
            Intrinsics.checkNotNullParameter(muteState, "<anonymous parameter 1>");
            Intrinsics.checkNotNullParameter(muteState2, "<anonymous parameter 2>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.MuteState muteState, Configs.MuteState muteState2) {
            invoke(num.intValue(), muteState, muteState2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function3<Integer, Integer, Integer, Unit> {
        public static final f INSTANCE = new f();

        public f() {
            super(3);
        }

        public final void invoke(int i, int i2, int i3) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3) {
            invoke(num.intValue(), num2.intValue(), num3.intValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function3<Integer, Configs.SelectedState, Configs.SelectedState, Unit> {
        public static final g INSTANCE = new g();

        public g() {
            super(3);
        }

        public final void invoke(int i, Configs.SelectedState selectedState, Configs.SelectedState selectedState2) {
            Intrinsics.checkNotNullParameter(selectedState, "<anonymous parameter 1>");
            Intrinsics.checkNotNullParameter(selectedState2, "<anonymous parameter 2>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.SelectedState selectedState, Configs.SelectedState selectedState2) {
            invoke(num.intValue(), selectedState, selectedState2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function3<Integer, Configs.WatermarkState, Configs.WatermarkState, Unit> {
        public static final h INSTANCE = new h();

        public h() {
            super(3);
        }

        public final void invoke(int i, Configs.WatermarkState watermarkState, Configs.WatermarkState watermarkState2) {
            Intrinsics.checkNotNullParameter(watermarkState, "<anonymous parameter 1>");
            Intrinsics.checkNotNullParameter(watermarkState2, "<anonymous parameter 2>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.WatermarkState watermarkState, Configs.WatermarkState watermarkState2) {
            invoke(num.intValue(), watermarkState, watermarkState2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function3<Integer, Configs.b, Configs.b, Unit> {
        public static final i INSTANCE = new i();

        public i() {
            super(3);
        }

        public final void invoke(int i, Configs.b bVar, Configs.b bVar2) {
            Intrinsics.checkNotNullParameter(bVar, "<anonymous parameter 1>");
            Intrinsics.checkNotNullParameter(bVar2, "<anonymous parameter 2>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.b bVar, Configs.b bVar2) {
            invoke(num.intValue(), bVar, bVar2);
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.a
    public final void a(uw3.e.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<set-?>");
        this.h = hVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.a
    public final void b(uw3.e.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f13786a = aVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.a
    public final void c(uw3.e.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<set-?>");
        this.i = iVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.a
    public final void d(uw3.e.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.b = bVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.a
    public final void e(uw3.e.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.d = dVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.a
    public final void f(uw3.e.C0502e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.e = eVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.a
    public final void g(uw3.e.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<set-?>");
        this.g = gVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.a
    public final void h(uw3.e.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.c = cVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.a
    public final void i(uw3.e.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.f = fVar;
    }

    public final void j(uw3.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "scope");
        eVar.invoke((uw3.e) this);
    }
}
