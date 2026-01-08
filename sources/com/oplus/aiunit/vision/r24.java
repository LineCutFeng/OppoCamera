package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uw3;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConfigEventPort.kt */
/* loaded from: classes8.dex */
public final class r24 implements klb {

    /* renamed from: a  reason: collision with root package name */
    public Function2<? super Float, ? super Float, Unit> f9251a = c.INSTANCE;
    public Function2<? super Float, ? super Float, Unit> b = d.INSTANCE;
    public Function2<? super Float, ? super Float, Unit> c = b.INSTANCE;
    public Function2<? super wj4, ? super wj4, Unit> d = a.INSTANCE;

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
    public static final class b extends Lambda implements Function2<Float, Float, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        public final void invoke(float f, float f2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
            invoke(f.floatValue(), f2.floatValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<Float, Float, Unit> {
        public static final c INSTANCE = new c();

        public c() {
            super(2);
        }

        public final void invoke(float f, float f2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
            invoke(f.floatValue(), f2.floatValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ConfigEventPort.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function2<Float, Float, Unit> {
        public static final d INSTANCE = new d();

        public d() {
            super(2);
        }

        public final void invoke(float f, float f2) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
            invoke(f.floatValue(), f2.floatValue());
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.klb
    public final void a(uw3.c.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.d = dVar;
    }

    @Override // com.oplus.aiunit.vision.klb
    public final void b(uw3.c.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.b = bVar;
    }

    @Override // com.oplus.aiunit.vision.klb
    public final void c(uw3.c.C0500c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.c = cVar;
    }

    @Override // com.oplus.aiunit.vision.klb
    public final void d(uw3.c.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f9251a = aVar;
    }

    public final void e(uw3.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "scope");
        cVar.invoke((uw3.c) this);
    }
}
