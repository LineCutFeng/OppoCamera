package com.oplus.gallery.business_lib.timeline.view;

import android.content.Context;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.j38;
import com.oplus.aiunit.vision.jdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pcm;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.rfm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.R$dimen;
import com.oplus.gallery.business_lib.timeline.presentation.b;
import java.util.ArrayDeque;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* compiled from: TimelinePinchController.kt */
/* loaded from: classes8.dex */
public final class d implements jdj.b {

    /* renamed from: a  reason: collision with root package name */
    public a f13673a;
    public final Lazy b;
    public float c;
    public float d;
    public int e;
    public final jdj f;
    public long g;
    public float h;
    public final j38 i;
    public final j38 j;
    public boolean k;
    public final Lazy l;

    /* compiled from: TimelinePinchController.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(float f);

        void b(float f, float f2, boolean z);

        boolean c(int i, int i2, boolean z);
    }

    public d(Context context, b.d dVar) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, "zoomListener");
        this.f13673a = dVar;
        this.b = LazyKt.lazy(new f(context));
        boolean z = rfm.i;
        if (z) {
            f = r8j.c(context, "pref_timeline_animation_debug", "ZOOM_OUT_ACCELERATION_MAX", context.getResources().getFloat(R$dimen.zoom_out_acceleration_max));
        } else {
            f = context.getResources().getFloat(R$dimen.zoom_out_acceleration_max);
        }
        this.c = f;
        if (z) {
            f2 = r8j.c(context, "pref_timeline_animation_debug", "ZOOM_IN_ACCELERATION_MAX", context.getResources().getFloat(R$dimen.zoom_in_acceleration_max));
        } else {
            f2 = context.getResources().getFloat(R$dimen.zoom_in_acceleration_max);
        }
        this.d = f2;
        this.e = -1;
        this.f = new jdj(this);
        this.i = new j38(5);
        this.j = new j38(10);
        this.l = LazyKt.lazy(e.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.jdj.b
    public final boolean a(float f, float f2, jdj jdj) {
        boolean z;
        boolean z2;
        float f3;
        boolean z3;
        Intrinsics.checkNotNullParameter(jdj, "detector");
        boolean z4 = false;
        if (this.k) {
            return false;
        }
        float f4 = jdj.e - jdj.d;
        if (bi8.f2380a) {
            z = ((Boolean) ci8.B.getValue()).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = new StringBuilder("onScaleRotate zoomDis=");
            sb.append(f4);
            sb.append(" lastDis=");
            sb.append(this.h);
            sb.append(" pinchState=");
            d3c.a(sb, this.e, "TimelinePinchController", null);
        }
        int i = this.e;
        int i2 = 2;
        int i3 = 1;
        j38 j38 = this.j;
        j38 j382 = this.i;
        if (i == 0) {
            float f5 = f4 - this.h;
            if (f5 > 0.0f) {
                i2 = 1;
            } else if (f5 >= 0.0f) {
                return true;
            }
            this.e = i2;
            this.h = f4;
            a aVar = this.f13673a;
            int i4 = (int) f;
            int i5 = (int) f2;
            if (i2 == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean c = aVar.c(i4, i5, z3);
            j382.b.clear();
            j382.c = 0.0f;
            j38.b.clear();
            j38.c = 0.0f;
            if (c) {
                return true;
            }
            this.e = 0;
            return true;
        }
        if (i == 1 || i == 2) {
            z4 = true;
        }
        if (!z4) {
            return true;
        }
        Ref.FloatRef floatRef = new Ref.FloatRef();
        float f6 = f4 - this.h;
        floatRef.element = f6;
        if (Math.abs(f6) < ((float) ((Number) this.b.getValue()).intValue())) {
            return true;
        }
        float f7 = floatRef.element;
        if (f7 <= 0.0f) {
            if (f7 >= 0.0f) {
                return true;
            }
            i3 = 2;
        }
        this.e = i3;
        long currentTimeMillis = System.currentTimeMillis();
        long coerceAtLeast = RangesKt.coerceAtLeast(currentTimeMillis - this.g, 1L);
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        float f8 = (float) coerceAtLeast;
        floatRef2.element = Math.abs(floatRef.element) / f8;
        float b = j382.b();
        float f9 = floatRef2.element;
        ArrayDeque<Float> arrayDeque = j382.b;
        if (arrayDeque.size() != 0) {
            float f10 = j382.c;
            Float first = arrayDeque.getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "getFirst(...)");
            f9 = ((f10 - first.floatValue()) + f9) / ((float) j382.f5734a);
        }
        float f11 = (f9 - b) / f8;
        if (this.e == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            f3 = this.c;
        } else {
            f3 = this.d;
        }
        if (f11 > f3) {
            float f12 = (f3 * f8) + b;
            floatRef2.element = f12;
            floatRef.element = Math.signum(floatRef.element) * f12 * f8;
            kg8.i("TimelinePinchController", new pcm(floatRef2, floatRef), 2);
        }
        j382.a(floatRef2.element);
        j38.a(floatRef.element);
        this.f13673a.a(j38.b());
        this.g = currentTimeMillis;
        this.h = f4;
        return true;
    }

    @Override // com.oplus.aiunit.vision.jdj.b
    public final void b(jdj jdj) {
        boolean z;
        Intrinsics.checkNotNullParameter(jdj, "detector");
        int i = this.e;
        boolean z2 = false;
        if (i == 1 || i == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            float f = jdj.e - jdj.d;
            a aVar = this.f13673a;
            float b = this.i.b();
            if (this.e == 1) {
                z2 = true;
            }
            aVar.b(f, b, z2);
        }
        this.e = 3;
        this.k = true;
    }

    @Override // com.oplus.aiunit.vision.jdj.b
    public final void c(jdj jdj) {
        Intrinsics.checkNotNullParameter(jdj, "detector");
        this.e = 0;
        this.g = System.currentTimeMillis();
        this.h = 0.0f;
        j38 j38 = this.i;
        j38.b.clear();
        j38.c = 0.0f;
        j38 j382 = this.j;
        j382.b.clear();
        j382.c = 0.0f;
        if (rfm.i) {
            Context context = zt4.f13129a;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Context context3 = zt4.f13129a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            this.c = r8j.c(context, "pref_timeline_animation_debug", "ZOOM_OUT_ACCELERATION_MAX", context3.getResources().getFloat(R$dimen.zoom_out_acceleration_max));
            Context context4 = zt4.f13129a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            Context context5 = zt4.f13129a;
            if (context5 != null) {
                context2 = context5;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            this.d = r8j.c(context4, "pref_timeline_animation_debug", "ZOOM_IN_ACCELERATION_MAX", context2.getResources().getFloat(R$dimen.zoom_in_acceleration_max));
        }
    }
}
