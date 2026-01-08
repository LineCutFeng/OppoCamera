package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uw3;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConfigEventPort.kt */
/* loaded from: classes8.dex */
public final class n44 implements hgl {

    /* renamed from: a  reason: collision with root package name */
    public Function2<? super wj4, ? super wj4, Unit> f7429a = e.INSTANCE;
    public Function2<? super Integer, ? super Integer, Unit> b = f.INSTANCE;
    public Function2<? super wj4, ? super wj4, Unit> c = c.INSTANCE;
    public Function2<? super Integer, ? super Integer, Unit> d = d.INSTANCE;
    public Function2<? super wj4, ? super wj4, Unit> e = a.INSTANCE;
    public Function2<? super Integer, ? super Integer, Unit> f = b.INSTANCE;

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<wj4, wj4, Unit> {
        public static final a INSTANCE = new a();

        public a() {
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
    public static final class b extends Lambda implements Function2<Integer, Integer, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        public final void invoke(int i, int i2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<wj4, wj4, Unit> {
        public static final c INSTANCE = new c();

        public c() {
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
    public static final class d extends Lambda implements Function2<Integer, Integer, Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(2);
        }

        public final void invoke(int i, int i2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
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
    public static final class f extends Lambda implements Function2<Integer, Integer, Unit> {
        public static final f INSTANCE = new f();

        public f() {
            super(2);
        }

        public final void invoke(int i, int i2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.hgl
    public final void a(uw3.g.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f7429a = aVar;
    }

    @Override // com.oplus.aiunit.vision.hgl
    public final void b(uw3.g.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.d = cVar;
    }

    @Override // com.oplus.aiunit.vision.hgl
    public final void c(uw3.g.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.e = fVar;
    }

    @Override // com.oplus.aiunit.vision.hgl
    public final void d(uw3.g.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.c = dVar;
    }

    @Override // com.oplus.aiunit.vision.hgl
    public final void e(uw3.g.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.f = eVar;
    }

    @Override // com.oplus.aiunit.vision.hgl
    public final void f(uw3.g.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.b = bVar;
    }

    public final void g(uw3.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "scope");
        gVar.invoke((uw3.g) this);
    }
}
