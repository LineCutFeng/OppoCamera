package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.annotation.MainThread;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.gy8;
import com.oplus.aiunit.vision.ky8;
import com.oplus.aiunit.vision.tfg;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.photopager.SlotContainerView;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.util.LinkedList;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class gwk implements jn4 {
    public SlotContainerView b;
    public final ky8 m;
    public final iy8 n;
    public final sz8 r;
    public a s;
    public a t;
    public boolean u;
    public boolean v;
    public boolean w;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4821a = false;
    public tfg c = e8d.f3580a;
    public Function2<? super Integer, ? super MotionEvent, Boolean> d = wwk.INSTANCE;
    public Function0<Integer> e = twk.INSTANCE;
    public Function1<? super tx0, Unit> f = xwk.INSTANCE;
    public Function2<? super RectF, ? super Rect, Unit> g = swk.INSTANCE;
    public boolean h = true;
    public boolean i = true;
    public boolean j = true;
    public final boolean k = true;
    public boolean l = true;
    public final fwk o = new fwk(this);
    public final mnn p = new mnn();
    public final b q = new b();

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f4822a;
        public final tx0 b;
        public MotionEvent c;
        public MotionEvent d;

        public a(int i, ky8 ky8) {
            Intrinsics.checkNotNullParameter(ky8, "animControl");
            this.f4822a = i;
            this.b = ky8;
        }

        public final void a() {
            c(this.f4822a, this.b);
            MotionEvent motionEvent = this.c;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
            this.c = null;
            MotionEvent motionEvent2 = this.d;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            this.d = null;
        }

        public abstract ygc b(int i, tx0 tx0, MotionEvent motionEvent, MotionEvent motionEvent2, tfg.a aVar);

        public abstract void c(int i, tx0 tx0);

        public final void d(MotionEvent motionEvent, tfg.a aVar) {
            Intrinsics.checkNotNullParameter(motionEvent, "currentMotionEvent");
            Intrinsics.checkNotNullParameter(aVar, "axisDistance");
            MotionEvent motionEvent2 = this.c;
            if (motionEvent2 == null) {
                motionEvent2 = MotionEvent.obtain(motionEvent);
                Intrinsics.checkNotNullExpressionValue(motionEvent2, "obtain(currentMotionEvent)");
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            Intrinsics.checkNotNullExpressionValue(obtain, "obtain(currentMotionEvent)");
            this.c = motionEvent2;
            this.d = obtain;
            b(this.f4822a, this.b, motionEvent2, obtain, aVar);
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public float f4823a = 0.0f;
        public float b = Float.NaN;
        public float c = 1.0f;
        public float d = 0.0f;
        public float e = 0.0f;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Float.compare(this.f4823a, bVar.f4823a) == 0 && Float.compare(this.b, bVar.b) == 0 && Float.compare(this.c, bVar.c) == 0 && Float.compare(this.d, bVar.d) == 0 && Float.compare(this.e, bVar.e) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Float.hashCode(this.e) + ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, Float.hashCode(this.f4823a) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("GestureRecord(startRotationAngle=");
            sb.append(this.f4823a);
            sb.append(", rotationOffsetAngle=");
            sb.append(this.b);
            sb.append(", startScaleRate=");
            sb.append(this.c);
            sb.append(", unconsumedScrollX=");
            sb.append(this.d);
            sb.append(", unconsumedScrollY=");
            return tue.b(sb, this.e, ')');
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class c extends a {
        public final tfg e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, ky8 ky8, tfg tfg) {
            super(i, ky8);
            Intrinsics.checkNotNullParameter(ky8, "animControl");
            Intrinsics.checkNotNullParameter(tfg, "motionCallback");
            this.e = tfg;
        }

        @Override // com.oplus.aiunit.vision.gwk.a
        public final ygc b(int i, tx0 tx0, MotionEvent motionEvent, MotionEvent motionEvent2, tfg.a aVar) {
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            Intrinsics.checkNotNullParameter(motionEvent, "validStartEvent");
            Intrinsics.checkNotNullParameter(motionEvent2, "validEndEvent");
            Intrinsics.checkNotNullParameter(aVar, "axisDistance");
            return this.e.o(i, tx0, motionEvent, motionEvent2, aVar);
        }

        @Override // com.oplus.aiunit.vision.gwk.a
        public final void c(int i, tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            this.e.f(i, tx0);
        }

        public final boolean e(int i, tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            return this.e.j(i, tx0);
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class d extends a {
        public final tfg e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, ky8 ky8, tfg tfg) {
            super(i, ky8);
            Intrinsics.checkNotNullParameter(ky8, "animControl");
            Intrinsics.checkNotNullParameter(tfg, "motionCallback");
            this.e = tfg;
        }

        @Override // com.oplus.aiunit.vision.gwk.a
        public final ygc b(int i, tx0 tx0, MotionEvent motionEvent, MotionEvent motionEvent2, tfg.a aVar) {
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            Intrinsics.checkNotNullParameter(motionEvent, "validStartEvent");
            Intrinsics.checkNotNullParameter(motionEvent2, "validEndEvent");
            Intrinsics.checkNotNullParameter(aVar, "axisDistance");
            return this.e.q(i, tx0, motionEvent, motionEvent2, aVar);
        }

        @Override // com.oplus.aiunit.vision.gwk.a
        public final void c(int i, tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            this.e.l(i, tx0);
        }

        public final boolean e(int i, tx0 tx0) {
            Intrinsics.checkNotNullParameter(tx0, "animControl");
            return this.e.h(i, tx0);
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ float $currentScale;
        final /* synthetic */ boolean $it;
        final /* synthetic */ float $minScale;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f, float f2, boolean z) {
            super(0);
            this.$currentScale = f;
            this.$minScale = f2;
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[hasZoomIn] current scale: " + (this.$currentScale * 100.0f) + "%, min scale: " + (this.$minScale * 100.0f) + "%, has zoomed in: " + this.$it;
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ MotionEvent $event;
        final /* synthetic */ gwk this$0;

        /* compiled from: SlotGesture.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function2<Float, Float, Unit> {
            final /* synthetic */ gwk this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(gwk gwk) {
                super(2);
                this.this$0 = gwk;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                invoke(f.floatValue(), f2.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2) {
                if (this.this$0.i()) {
                    this.this$0.m.A(f, f2);
                    return;
                }
                ky8 ky8 = this.this$0.m;
                float floatValue = ky8.F.invoke().floatValue();
                if (n85.f7485a.f5563a) {
                    n85.e("GestureScrollerAnimControl", new rz8(floatValue, f, f2, ky8));
                }
                ky8.f(floatValue, floatValue, f, f2);
                ky8.z();
                ky8.D.b(ky8.a.ZOOM_IN, true);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(gwk gwk, MotionEvent motionEvent) {
            super(1);
            this.this$0 = gwk;
            this.$event = motionEvent;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            ms5 ms5;
            if (!this.this$0.c.a()) {
                ky8 ky8 = this.this$0.m;
                gy0 invoke = ky8.O.invoke();
                if (!(invoke == null || (ms5 = invoke.f4836a) == null)) {
                    dhj dhj = ms5.b;
                    Intrinsics.checkNotNullParameter(dhj, PluginConfig.XML_TAG_PARAMETER);
                    ky8.t.c = dhj.f3278a;
                    ky8.q = dhj.b;
                    dhj dhj2 = ms5.f7312a;
                    Intrinsics.checkNotNullParameter(dhj2, PluginConfig.XML_TAG_PARAMETER);
                    ky8.u.c = dhj2.f3278a;
                    ky8.r = dhj2.b;
                }
                gwk gwk = this.this$0;
                float x = this.$event.getX();
                float y = this.$event.getY();
                a aVar = new a(this.this$0);
                gwk.getClass();
                gwk.k(x, y, aVar);
                this.this$0.c.g(i);
            }
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ gwk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(gwk gwk) {
            super(0);
            this.this$0 = gwk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onFling] current is zoomed in: " + this.this$0.i() + ", is forbid fling: " + this.this$0.r.b();
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ gwk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(gwk gwk) {
            super(1);
            this.this$0 = gwk;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.c.p(i);
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function2<Float, Float, Unit> {
        final /* synthetic */ float $angle;
        final /* synthetic */ float $scale;
        final /* synthetic */ gwk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(gwk gwk, float f, float f2) {
            super(2);
            this.this$0 = gwk;
            this.$angle = f;
            this.$scale = f2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
            invoke(f.floatValue(), f2.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f, float f2) {
            gwk gwk = this.this$0;
            if (gwk.j) {
                sz8 sz8 = gwk.r;
                sz8.getClass();
                if (!((Boolean) sz8.i.getValue(sz8, sz8.r[4])).booleanValue()) {
                    if (Float.isNaN(this.this$0.q.b)) {
                        this.this$0.q.b = this.$angle;
                    }
                    gwk gwk2 = this.this$0;
                    b bVar = gwk2.q;
                    gwk.g(gwk2);
                    ky8 ky8 = gwk2.m;
                    ky8.w((bVar.f4823a + this.$angle) - bVar.b, f, f2);
                    ky8.p();
                }
            }
            gwk gwk3 = this.this$0;
            if (gwk3.i) {
                sz8 sz82 = gwk3.r;
                sz82.getClass();
                if (!((Boolean) sz82.j.getValue(sz82, sz8.r[5])).booleanValue()) {
                    float f3 = this.$scale;
                    gwk gwk4 = this.this$0;
                    float f4 = gwk4.q.c;
                    float f5 = f3 / f4;
                    if (Math.abs(f3 - f4) >= 0.001f) {
                        gwk.g(gwk4);
                        ky8 ky82 = gwk4.m;
                        ky82.x(f5, f5, f, f2);
                        ky82.p();
                    } else {
                        n85.f("SlotGesture", "[onScaleRotate], current scale is to min, no need scale.", null);
                    }
                    gwk4.q.c = f3;
                }
            }
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<Integer, Boolean> {
        final /* synthetic */ float $angle;
        final /* synthetic */ float $rotatePivotX;
        final /* synthetic */ float $rotatePivotY;
        final /* synthetic */ float $scale;
        final /* synthetic */ float $scalePivotX;
        final /* synthetic */ float $scalePivotY;
        final /* synthetic */ gwk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(gwk gwk, float f, float f2, float f3, float f4, float f5, float f6) {
            super(1);
            this.this$0 = gwk;
            this.$scale = f;
            this.$scalePivotX = f2;
            this.$scalePivotY = f3;
            this.$angle = f4;
            this.$rotatePivotX = f5;
            this.$rotatePivotY = f6;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Boolean invoke(int i) {
            gwk gwk = this.this$0;
            return Boolean.valueOf(gwk.c.m(i, gwk.m, this.$scale, this.$angle));
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ float $angle;
        final /* synthetic */ float $rotatePivotX;
        final /* synthetic */ float $rotatePivotY;
        final /* synthetic */ float $scale;
        final /* synthetic */ float $scalePivotX;
        final /* synthetic */ float $scalePivotY;
        final /* synthetic */ gwk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(gwk gwk, float f, float f2, float f3, float f4, float f5, float f6) {
            super(1);
            this.this$0 = gwk;
            this.$scale = f;
            this.$scalePivotX = f2;
            this.$scalePivotY = f3;
            this.$angle = f4;
            this.$rotatePivotX = f5;
            this.$rotatePivotY = f6;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.c.c();
            gwk gwk = this.this$0;
            gwk.w = true;
            ky8 ky8 = gwk.m;
            float f = ky8.i.e;
            b bVar = gwk.q;
            bVar.f4823a = f;
            float f2 = this.$scale;
            bVar.c = f2;
            bVar.b = Float.NaN;
            gwk.c.n(i, ky8, f2, this.$scalePivotX, this.$scalePivotY, this.$angle, this.$rotatePivotX, this.$rotatePivotY);
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function2<Float, Float, Unit> {
        final /* synthetic */ float $angle;
        final /* synthetic */ float $scale;
        final /* synthetic */ gwk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(gwk gwk, float f, float f2) {
            super(2);
            this.this$0 = gwk;
            this.$angle = f;
            this.$scale = f2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
            invoke(f.floatValue(), f2.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f, float f2) {
            gwk gwk = this.this$0;
            if (gwk.j) {
                sz8 sz8 = gwk.r;
                sz8.getClass();
                if (!((Boolean) sz8.i.getValue(sz8, sz8.r[4])).booleanValue() && !Float.isNaN(this.this$0.q.b)) {
                    gwk gwk2 = this.this$0;
                    b bVar = gwk2.q;
                    gwk.g(gwk2);
                    ky8 ky8 = gwk2.m;
                    ky8.w((bVar.f4823a + this.$angle) - bVar.b, f, f2);
                    ky8.p();
                    this.this$0.q.b = Float.NaN;
                }
            }
            gwk gwk3 = this.this$0;
            if (gwk3.i) {
                sz8 sz82 = gwk3.r;
                sz82.getClass();
                if (!((Boolean) sz82.j.getValue(sz82, sz8.r[5])).booleanValue()) {
                    float f3 = this.$scale;
                    gwk gwk4 = this.this$0;
                    float f4 = f3 / gwk4.q.c;
                    gwk.g(gwk4);
                    ky8 ky82 = gwk4.m;
                    ky82.x(f4, f4, f, f2);
                    ky82.p();
                    gwk4.q.c = f3;
                }
            }
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function1<Integer, Boolean> {
        final /* synthetic */ float $angle;
        final /* synthetic */ float $rotatePivotX;
        final /* synthetic */ float $rotatePivotY;
        final /* synthetic */ float $scale;
        final /* synthetic */ float $scalePivotX;
        final /* synthetic */ float $scalePivotY;
        final /* synthetic */ gwk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(gwk gwk, float f, float f2, float f3, float f4, float f5, float f6) {
            super(1);
            this.this$0 = gwk;
            this.$scale = f;
            this.$scalePivotX = f2;
            this.$scalePivotY = f3;
            this.$angle = f4;
            this.$rotatePivotX = f5;
            this.$rotatePivotY = f6;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Boolean invoke(int i) {
            gwk gwk = this.this$0;
            return Boolean.valueOf(gwk.c.b(i, gwk.m));
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function2<Float, Float, Unit> {
        final /* synthetic */ float $distanceX;
        final /* synthetic */ float $distanceY;
        final /* synthetic */ MotionEvent $eventEnd;
        final /* synthetic */ float $normDistanceX;
        final /* synthetic */ float $normDistanceY;
        final /* synthetic */ gwk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(gwk gwk, float f, float f2, MotionEvent motionEvent, float f3, float f4) {
            super(2);
            this.this$0 = gwk;
            this.$normDistanceX = f;
            this.$normDistanceY = f2;
            this.$eventEnd = motionEvent;
            this.$distanceX = f3;
            this.$distanceY = f4;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
            invoke(f.floatValue(), f2.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f, float f2) {
            sz8 sz8 = this.this$0.r;
            gy8 a2 = sz8.a();
            if (Intrinsics.areEqual(a2, gy8.f.h)) {
                if (Math.abs(f) > 1.0f && !sz8.q) {
                    n85.b("GestureState", g09.INSTANCE);
                    sz8.e(false);
                }
            } else if (Intrinsics.areEqual(a2, gy8.g.h)) {
                if (f2 > 0.0f) {
                    n85.b("GestureState", h09.INSTANCE);
                }
            } else if (Intrinsics.areEqual(a2, gy8.h.h) && f2 < 0.0f) {
                n85.b("GestureState", i09.INSTANCE);
            }
            gwk gwk = this.this$0;
            b bVar = gwk.q;
            bVar.d = f;
            bVar.e = f2;
            MotionEvent motionEvent = this.$eventEnd;
            float f3 = this.$distanceX;
            float f4 = this.$distanceY;
            float f5 = this.$normDistanceX;
            float f6 = this.$normDistanceY;
            a aVar = gwk.s;
            if (aVar != null) {
                aVar.d(motionEvent, new tfg.a(-f3, f5, f, -f4, f6, f2));
            }
            a aVar2 = gwk.t;
            if (aVar2 != null) {
                aVar2.d(motionEvent, new tfg.a(-f3, f5, f, -f4, f6, f2));
            }
        }
    }

    /* compiled from: SlotGesture.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function1<Integer, Boolean> {
        final /* synthetic */ gwk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(gwk gwk) {
            super(1);
            this.this$0 = gwk;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Boolean invoke(int i) {
            return Boolean.valueOf(this.this$0.c.e(i));
        }
    }

    public gwk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ky8 ky8 = new ky8(context, new hwk(this));
        iwk iwk = iwk.INSTANCE;
        py0 py0 = ky8.d;
        py0.getClass();
        Intrinsics.checkNotNullParameter(iwk, "<set-?>");
        py0.f8738a = iwk;
        jwk jwk = jwk.INSTANCE;
        Intrinsics.checkNotNullParameter(jwk, "<set-?>");
        py0.b = jwk;
        kwk kwk = new kwk(ky8, this);
        Intrinsics.checkNotNullParameter(kwk, "<set-?>");
        py0.c = kwk;
        lwk lwk = new lwk(this);
        Intrinsics.checkNotNullParameter(lwk, "<set-?>");
        ky8.e = lwk;
        this.m = ky8;
        this.n = new iy8(context, this);
        this.r = new sz8(new nwk(this), ky8.M, ky8.N, new owk(this));
    }

    public static final void g(gwk gwk) {
        odj odj;
        ky8 ky8 = gwk.m;
        gy0 invoke = ky8.O.invoke();
        if (invoke != null && (odj = invoke.b) != null) {
            dhj dhj = odj.f8000a;
            Intrinsics.checkNotNullParameter(dhj, PluginConfig.XML_TAG_PARAMETER);
            ky8.u.c = dhj.f3278a;
            ky8.r = dhj.b;
            dhj dhj2 = odj.b;
            Intrinsics.checkNotNullParameter(dhj2, PluginConfig.XML_TAG_PARAMETER);
            ky8.t.c = dhj2.f3278a;
            ky8.q = dhj2.b;
            dhj dhj3 = odj.c;
            Intrinsics.checkNotNullParameter(dhj3, PluginConfig.XML_TAG_PARAMETER);
            ky8.v.b = dhj3.f3278a;
            ky8.s = dhj3.b;
        }
    }

    public static void k(float f2, float f3, Function2 function2) {
        Intrinsics.checkNotNullParameter(function2, Constants.METHOD_CALLBACK);
        function2.invoke(Float.valueOf(f2), Float.valueOf(f3));
    }

    @Override // com.oplus.aiunit.vision.u5n.a
    public final boolean a(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        boolean z = this.v;
        ky8 ky8 = this.m;
        ky8.getClass();
        n85.b("GestureScrollerAnimControl", az8.INSTANCE);
        ky8.D.b(ky8.a.AUTO_ANIM, true);
        sz8 sz8 = this.r;
        sz8.q = false;
        KProperty<?>[] kPropertyArr = sz8.r;
        sz8.m.setValue(sz8, kPropertyArr[8], Boolean.FALSE);
        if (!((Boolean) sz8.l.getValue(sz8, kPropertyArr[7])).booleanValue()) {
            ky8.d();
        }
        a aVar = this.s;
        if (aVar != null) {
            aVar.a();
        }
        this.s = null;
        a aVar2 = this.t;
        if (aVar2 != null) {
            aVar2.a();
        }
        this.t = null;
        return z;
    }

    @Override // com.oplus.aiunit.vision.g0a.a
    public final boolean b(float f2, float f3) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.ndj.e
    public final boolean c(float f2, float f3, float f4, float f5, float f6, float f7, ndj ndj) {
        boolean z;
        gy8 gy8;
        Intrinsics.checkNotNullParameter(ndj, "detector");
        float f8 = 1.0f - f2;
        sz8 sz8 = this.r;
        sz8.getClass();
        boolean z2 = true;
        if (Math.abs(f5 - this.q.f4823a) > sz8.b.invoke().floatValue()) {
            z = true;
        } else {
            z = false;
        }
        if (Math.abs(f8) <= sz8.c.invoke().floatValue()) {
            z2 = false;
        }
        if (z) {
            gy8 = gy8.c.h;
        } else if (sz8.f10153a.invoke().booleanValue()) {
            if (f2 > 1.0f) {
                gy8 = gy8.d.h;
            } else {
                gy8 = gy8.e.h;
            }
        } else if (!z2 || z) {
            gy8 = sz8.a();
        } else if (f2 > 1.0f) {
            gy8 = gy8.d.h;
        } else {
            gy8 = gy8.e.h;
        }
        n85.b("GestureState", new b09(f5, f8, gy8));
        if (sz8.a().a(gy8)) {
            sz8.c(gy8);
        }
        n85.b("GestureState", new f09(gy8, sz8));
        if (!this.w) {
            return this.v;
        }
        PointF pointF = ndj.i;
        k(pointF.x, pointF.y, new i(this, f5, f2));
        j(new j(this, f2, f3, f4, f5, f6, f7));
        return this.v;
    }

    @Override // com.oplus.aiunit.vision.ndj.e
    public final boolean d(float f2, float f3, float f4, float f5, float f6, float f7, ndj ndj) {
        Intrinsics.checkNotNullParameter(ndj, "detector");
        sz8 sz8 = this.r;
        sz8.getClass();
        sz8.m.setValue(sz8, sz8.r[8], Boolean.TRUE);
        gy8 a2 = sz8.a();
        gy8.a aVar = gy8.a.h;
        if (a2.a(aVar)) {
            sz8.c(aVar);
        }
        j(new k(this, f2, f3, f4, f5, f6, f7));
        return this.v;
    }

    @Override // com.oplus.aiunit.vision.ndj.e
    public final boolean e(float f2, float f3, float f4, float f5, float f6, float f7, ndj ndj) {
        Intrinsics.checkNotNullParameter(ndj, "detector");
        this.r.getClass();
        if (!this.w) {
            return this.v;
        }
        PointF pointF = ndj.i;
        k(pointF.x, pointF.y, new l(this, f5, f2));
        j(new m(this, f2, f3, f4, f5, f6, f7));
        this.w = false;
        return this.v;
    }

    @Override // com.oplus.aiunit.vision.g0a.a
    public final boolean f(float f2, float f3) {
        return false;
    }

    @MainThread
    public final void h() {
        ViewParent parent;
        View view;
        Rect rect;
        SlotContainerView slotContainerView = this.b;
        if (slotContainerView != null && (parent = slotContainerView.getParent()) != null) {
            Intrinsics.checkNotNullExpressionValue(parent, "parent");
            View view2 = (View) parent;
            Rect rect2 = new Rect(0, 0, view2.getWidth(), view2.getHeight());
            ViewParent parent2 = view2.getParent();
            if (parent2 instanceof View) {
                view = (View) parent2;
            } else {
                view = null;
            }
            if (view != null) {
                rect = new Rect(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
            } else {
                rect = new Rect(0, 0, 0, 0);
            }
            rect2.set(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
            mnn mnn = this.p;
            mnn.getClass();
            Intrinsics.checkNotNullParameter(slotContainerView, TypedValues.AttributesType.S_TARGET);
            Intrinsics.checkNotNullParameter(rect2, "visibleRect");
            lnn lnn = new lnn(slotContainerView.getMatrix(), mnn, (float) slotContainerView.getWidth(), (float) slotContainerView.getHeight(), rect2);
            knn knn = new knn(mnn, slotContainerView);
            lnn.invoke();
            knn.invoke();
            this.g.invoke(mnn.b, mnn.c);
        }
    }

    public final boolean i() {
        boolean z;
        ky8 ky8 = this.m;
        hkh hkh = ky8.j;
        float f2 = hkh.f5123a;
        float a2 = kw5.a(hkh.b, f2, 0.5f, f2);
        float floatValue = ky8.G.invoke().floatValue();
        if (a2 - floatValue > 0.02f) {
            z = true;
        } else {
            z = false;
        }
        if (n85.f7485a.f5563a) {
            n85.e("SlotGesture", new e(a2, floatValue, z));
        }
        return z;
    }

    public final <R> R j(Function1<? super Integer, ? extends R> function1) {
        int intValue = this.e.invoke().intValue();
        if (intValue >= 0) {
            return (R) function1.invoke(Integer.valueOf(intValue));
        }
        return null;
    }

    public final void l() {
        ky8 ky8 = this.m;
        ky8.getClass();
        n85.b("AbsScrollerAnimControl", ro.INSTANCE);
        ky8.v.f7247a.f = true;
        ygc ygc = ky8.l;
        ygc ygc2 = ky8.m;
        oc7.a(ygc, ygc2);
        oc7.b(ygc2, ky8.j);
        ky8.s("abortRotateAnimation");
        float[] fArr = {((float) ky8.f.getWidth()) * 0.5f, ((float) ky8.f.getHeight()) * 0.5f};
        Intrinsics.checkNotNullParameter(fArr, "inOutPoint");
        ygc.getClass();
        ygc.a(fArr, fArr, 2, 2);
        ky8.w(0.0f, fArr[0], fArr[1]);
        ky8.d();
        ky8.p();
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.v;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        boolean z = this.v;
        if (motionEvent.getAction() == 1) {
            sz8 sz8 = this.r;
            sz8.getClass();
            sz8.c(gy8.k.h);
            sz8.getClass();
            if (!((Boolean) sz8.k.getValue(sz8, sz8.r[6])).booleanValue()) {
                j(new f(this, motionEvent));
            }
        }
        return z;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        ky8 ky8 = this.m;
        ky8.getClass();
        ky8.a aVar = ky8.a.ZOOM_IN;
        ved<ky8.a> ved = ky8.D;
        if (ved.a(aVar) || ved.a(ky8.a.ZOOM_OUT)) {
            z = true;
        } else {
            z = false;
        }
        one one = ky8.u;
        boolean z3 = !one.b();
        if (!z || !z3) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z4 = !z2;
        this.v = z4;
        if (z4) {
            b bVar = this.q;
            bVar.d = 0.0f;
            bVar.e = 0.0f;
            sz8 sz8 = this.r;
            sz8.getClass();
            sz8.c(gy8.b.h);
            sz8.n.clear();
            n85.b("GestureScrollerAnimControl", zy8.INSTANCE);
            n85.b("AbsScrollerAnimControl", so.INSTANCE);
            one.f8127a.l = true;
            one.b.l = true;
            ygc ygc = ky8.l;
            ygc ygc2 = ky8.m;
            oc7.a(ygc, ygc2);
            hkh hkh = ky8.j;
            oc7.b(ygc2, hkh);
            ky8.s("abortScaleAnimation");
            n85.b("AbsScrollerAnimControl", to.INSTANCE);
            one one2 = ky8.t;
            one2.f8127a.l = true;
            one2.b.l = true;
            oc7.a(ygc, ygc2);
            oc7.b(ygc2, hkh);
            ky8.s("abortTranslateAnimation");
            ved.b(ky8.a.AUTO_ANIM, false);
            ved.b(ky8.a.SNAPBACK_POSITION, false);
            ved.b(ky8.a.SNAPBACK_ROTATE, false);
            ved.b(ky8.a.SNAPBACK_SCALE, false);
            ved.b(aVar, false);
            ved.b(ky8.a.ZOOM_OUT, false);
        }
        return z4;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        Triple triple;
        boolean z;
        boolean z2;
        gy0 invoke;
        x28 x28;
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        boolean z3 = this.w;
        ky8 ky8 = this.m;
        float f4 = 0.0f;
        if (z3 || !i() || (invoke = ky8.O.invoke()) == null || (x28 = invoke.c) == null) {
            triple = new Triple(Float.valueOf(f2), Float.valueOf(f3), null);
        } else {
            float f5 = x28.b;
            if (f5 > 0.0f) {
                f2 /= f5;
                f3 /= f5;
            }
            triple = new Triple(Float.valueOf(f2), Float.valueOf(f3), x28.f11944a);
        }
        float floatValue = ((Number) triple.component1()).floatValue();
        float floatValue2 = ((Number) triple.component2()).floatValue();
        Interpolator interpolator = (Interpolator) triple.component3();
        sz8 sz8 = this.r;
        LinkedList linkedList = sz8.n;
        if (linkedList.contains(gy8.a.h) || linkedList.contains(gy8.k.h)) {
            z = true;
        } else {
            z = false;
        }
        if (!sz8.f10153a.invoke().booleanValue() || sz8.b() || z) {
            z2 = true;
        } else {
            z2 = false;
        }
        sz8.d(z2);
        n85.b("SlotGesture", new g(this));
        if (sz8.b()) {
            return false;
        }
        KProperty<?>[] kPropertyArr = sz8.r;
        if (((Boolean) sz8.e.getValue(sz8, kPropertyArr[0])).booleanValue() || !this.k) {
            floatValue = 0.0f;
        }
        if (!((Boolean) sz8.f.getValue(sz8, kPropertyArr[1])).booleanValue() && this.l) {
            f4 = floatValue2;
        }
        ky8.getClass();
        ky8.n(new xy8(ky8, floatValue, f4, interpolator), yy8.INSTANCE);
        return this.v;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        j(new h(this));
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        boolean z;
        gy8 gy8;
        float f4;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(motionEvent2, "eventEnd");
        float f5 = -f2;
        float f6 = -f3;
        sz8 sz8 = this.r;
        if (sz8.q || Math.abs(f6) > Math.abs(f5)) {
            z = true;
        } else {
            z = false;
        }
        sz8.q = z;
        Function0<Boolean> function0 = sz8.f10153a;
        float f7 = 0.0f;
        if (function0.invoke().booleanValue()) {
            gy8 = gy8.f.h;
        } else {
            if (Math.abs(f6) <= Math.abs(f5)) {
                gy8 = gy8.i.h;
            } else if (f6 < 0.0f) {
                gy8 = gy8.h.h;
            } else {
                gy8 = gy8.g.h;
            }
            n85.b("GestureState", new c09(f5, f6, gy8));
        }
        if (sz8.a().a(gy8)) {
            if (Intrinsics.areEqual(gy8, gy8.g.h) || Intrinsics.areEqual(gy8, gy8.h.h)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!function0.invoke().booleanValue() || !z2) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                sz8.c(gy8);
            }
        }
        KProperty<?>[] kPropertyArr = sz8.r;
        if (((Boolean) sz8.e.getValue(sz8, kPropertyArr[0])).booleanValue() || !this.k) {
            f4 = 0.0f;
        } else {
            f4 = f5;
        }
        if (!((Boolean) sz8.f.getValue(sz8, kPropertyArr[1])).booleanValue() && this.l) {
            f7 = f6;
        }
        n nVar = new n(this, f4, f7, motionEvent2, f2, f3);
        ky8 ky8 = this.m;
        ky8.y(f4, f7, nVar);
        ky8.p();
        return this.v;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        boolean z = this.v;
        j(new o(this));
        return z;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.v;
    }
}
