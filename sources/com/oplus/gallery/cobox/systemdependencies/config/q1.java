package com.oplus.gallery.cobox.systemdependencies.config;

import android.net.Uri;
import com.oplus.aiunit.vision.szk;
import com.oplus.aiunit.vision.uw3;
import com.oplus.aiunit.vision.y61;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConfigEventPort.kt */
/* loaded from: classes8.dex */
public final class q1 implements v1 {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super List<? extends Uri>, Unit> f13809a = c.INSTANCE;
    public Function1<? super szk, Unit> b = d.INSTANCE;
    public Function2<? super y61, ? super y61, Unit> c = a.INSTANCE;
    public Function2<? super Configs.PresentationView, ? super Configs.PresentationView, Unit> d = b.INSTANCE;
    public Function2<? super szk, ? super szk, Unit> e = e.INSTANCE;

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<y61, y61, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        public final void invoke(y61 y61, y61 y612) {
            Intrinsics.checkNotNullParameter(y61, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(y612, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(y61 y61, y61 y612) {
            invoke(y61, y612);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<Configs.PresentationView, Configs.PresentationView, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        public final void invoke(Configs.PresentationView presentationView, Configs.PresentationView presentationView2) {
            Intrinsics.checkNotNullParameter(presentationView, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(presentationView2, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Configs.PresentationView presentationView, Configs.PresentationView presentationView2) {
            invoke(presentationView, presentationView2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<List<? extends Uri>, Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        public final void invoke(List<? extends Uri> list) {
            Intrinsics.checkNotNullParameter(list, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Uri> list) {
            invoke(list);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<szk, Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(1);
        }

        public final void invoke(szk szk) {
            Intrinsics.checkNotNullParameter(szk, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(szk szk) {
            invoke(szk);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function2<szk, szk, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(2);
        }

        public final void invoke(szk szk, szk szk2) {
            Intrinsics.checkNotNullParameter(szk, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(szk2, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(szk szk, szk szk2) {
            invoke(szk, szk2);
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.v1
    public final void a(uw3.a.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.b = bVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.v1
    public final void b(uw3.a.C0493a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f13809a = aVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.v1
    public final void c(uw3.a.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.c = cVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.v1
    public final void d(uw3.a.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.e = eVar;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.config.v1
    public final void e(uw3.a.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.d = dVar;
    }

    public final void f(uw3.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "scope");
        aVar.invoke((uw3.a) this);
    }
}
