package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uw3;
import com.oplus.gallery.cobox.preview.CoBoxView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConfigEventPort.kt */
/* loaded from: classes8.dex */
public final class t34 implements oth {

    /* renamed from: a  reason: collision with root package name */
    public Function2<? super CoBoxView, ? super CoBoxView, Unit> f10196a = f.INSTANCE;
    public Function2<? super tii, ? super tii, Unit> b = d.INSTANCE;
    public final a c = a.INSTANCE;
    public Function2<? super wj4, ? super wj4, Unit> d = e.INSTANCE;
    public final b e = b.INSTANCE;
    public final c f = c.INSTANCE;

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<tii, tii, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        public final void invoke(tii tii, tii tii2) {
            Intrinsics.checkNotNullParameter(tii, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(tii2, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(tii tii, tii tii2) {
            invoke(tii, tii2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<Boolean, Boolean, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        public final void invoke(boolean z, boolean z2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
            invoke(bool.booleanValue(), bool2.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<Boolean, Boolean, Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(2);
        }

        public final void invoke(boolean z, boolean z2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
            invoke(bool.booleanValue(), bool2.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function2<tii, tii, Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(2);
        }

        public final void invoke(tii tii, tii tii2) {
            Intrinsics.checkNotNullParameter(tii, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(tii2, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(tii tii, tii tii2) {
            invoke(tii, tii2);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function2<wj4, wj4, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(2);
        }

        public final void invoke(wj4 wj4, wj4 wj42) {
            Intrinsics.checkNotNullParameter(wj4, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(wj42, "<anonymous parameter 1>");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(wj4 wj4, wj4 wj42) {
            invoke(wj4, wj42);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function2<CoBoxView, CoBoxView, Unit> {
        public static final f INSTANCE = new f();

        public f() {
            super(2);
        }

        public final void invoke(CoBoxView coBoxView, CoBoxView coBoxView2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(CoBoxView coBoxView, CoBoxView coBoxView2) {
            invoke(coBoxView, coBoxView2);
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.oth
    public final void a(uw3.b.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.d = cVar;
    }

    @Override // com.oplus.aiunit.vision.oth
    public final void b(uw3.b.C0499b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.b = bVar;
    }

    @Override // com.oplus.aiunit.vision.oth
    public final void c(uw3.b.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f10196a = aVar;
    }

    public final void d(uw3.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "scope");
        bVar.invoke((uw3.b) this);
    }
}
