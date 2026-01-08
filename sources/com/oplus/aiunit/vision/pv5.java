package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.aiunit.vision.jcc;
import com.oplus.gallery.cobox.solutions.LayoutOrientation;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DraggingStrategy.kt */
/* loaded from: classes8.dex */
public abstract class pv5 {

    /* renamed from: a  reason: collision with root package name */
    public ra7 f8701a;
    public Function0<Float> b = f.INSTANCE;
    public Function0<Float> c = d.INSTANCE;
    public Function0<Float> d = c.INSTANCE;
    public Function0<Long> e = k.INSTANCE;
    public Function0<? extends k38> f = j.INSTANCE;
    public Function0<? extends LayoutOrientation> g = i.INSTANCE;
    public Function0<? extends qa7> h = g.INSTANCE;
    public Function2<? super Float, ? super Float, ? extends PointF> i = l.INSTANCE;
    public Function0<? extends Set<? extends ra7>> j = e.INSTANCE;
    public Function2<? super Float, ? super Float, ? extends ra7> k = h.INSTANCE;
    public Function0<Unit> l = m.INSTANCE;

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends v8i {
        public static final a o = new a();
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class b extends jui {
        public static final b m = new b();
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Float> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(1.0f);
        }
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Float> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(0.0f);
        }
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Set<? extends ra7>> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<com.oplus.aiunit.vision.ra7>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends ra7> invoke() {
            return SetsKt.emptySet();
        }
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Float> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(1.0f);
        }
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0 {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            return null;
        }
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function2 {
        public static final h INSTANCE = new h();

        public h() {
            super(2);
        }

        public final Void invoke(float f, float f2) {
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
        }
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<LayoutOrientation> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final LayoutOrientation invoke() {
            return LayoutOrientation.Unspecified;
        }
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<k38> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final k38 invoke() {
            return new k38(0, 0);
        }
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Long> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return 0L;
        }
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function2<Float, Float, PointF> {
        public static final l INSTANCE = new l();

        public l() {
            super(2);
        }

        public final PointF invoke(float f, float f2) {
            return new PointF(f, f2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ PointF invoke(Float f, Float f2) {
            return invoke(f.floatValue(), f2.floatValue());
        }
    }

    /* compiled from: DraggingStrategy.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    public final void a(ra7 ra7, float f2, float f3) {
        Unit unit;
        Intrinsics.checkNotNullParameter(ra7, "<this>");
        kcc kcc = (kcc) pz9.c(ra7, kcc.h);
        jcc.a aVar = jcc.l;
        if (kcc != null) {
            kcc.b = this.e.invoke().longValue();
            kcc.e = f3;
            kcc.f = f2;
            ((jcc) pz9.b(ra7, aVar)).f = f2;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            ((jcc) pz9.b(ra7, aVar)).f = f3;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.aiunit.vision.ra7 r11, kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.tii, kotlin.Unit> r12, kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.tii, kotlin.Unit> r13) {
        /*
        // Method dump skipped, instructions count: 329
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pv5.b(com.oplus.aiunit.vision.ra7, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    public abstract void c(ra7 ra7);

    public abstract void d(ra7 ra7, float f2, float f3);

    public abstract void e(ra7 ra7, ra7 ra72);

    public abstract boolean f(ra7 ra7, float f2, float f3, boolean z);

    public abstract void g(ra7 ra7, float f2, float f3);
}
