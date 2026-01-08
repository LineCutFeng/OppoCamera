package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import java.io.Closeable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Pose.kt */
/* loaded from: classes10.dex */
public final class hkh implements ay0, hji, Closeable {
    public static final xli<hkh> h = new xli<>(a.INSTANCE);
    public float c;
    public float d;
    public float e;

    /* renamed from: a  reason: collision with root package name */
    public float f5123a = 1.0f;
    public float b = 1.0f;
    public boolean f = true;
    public final ikh g = new ikh();

    /* compiled from: Pose.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<hkh> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final hkh invoke() {
            return new hkh();
        }
    }

    /* compiled from: Pose.kt */
    /* loaded from: classes10.dex */
    public static final class b {
        @JvmStatic
        public static hkh a() {
            hkh hkh;
            xli<hkh> xli = hkh.h;
            synchronized (xli.c) {
                hkh = (hji) xli.c.poll();
                if (hkh == null) {
                    hkh = xli.b.invoke();
                } else {
                    Intrinsics.checkNotNullExpressionValue(hkh, "pool.poll() ?: onAlloc()");
                }
                hkh.s(false);
            }
            return (hkh) hkh;
        }
    }

    @Override // com.oplus.aiunit.vision.ay0
    public final float Q() {
        return this.f5123a;
    }

    @Override // com.oplus.aiunit.vision.ay0
    public final float X() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.ay0
    public final float a() {
        return 0.0f;
    }

    @Override // com.oplus.aiunit.vision.ay0
    public final float c() {
        return 0.0f;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        n0();
    }

    @Override // com.oplus.aiunit.vision.ay0
    public final float k() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.ay0
    public final float m() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.ay0
    public final float n() {
        return this.d;
    }

    public final void n0() {
        if (!this.f) {
            this.f = true;
            this.c = 0.0f;
            this.d = 0.0f;
            this.f5123a = 1.0f;
            this.b = 1.0f;
            this.e = 0.0f;
            xli<hkh> xli = h;
            xli.getClass();
            Intrinsics.checkNotNullParameter(this, MapController.ITEM_LAYER_TAG);
            this.f = true;
            synchronized (xli.c) {
                if (xli.c.size() < xli.f12176a) {
                    xli.c.offer(this);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hji
    public final void s(boolean z) {
        this.f = z;
    }

    @Override // java.lang.Object
    public final String toString() {
        StringBuilder sb = new StringBuilder("Pose[T:(");
        sb.append(this.c);
        sb.append(", ");
        sb.append(this.d);
        sb.append("), S: (");
        sb.append(this.f5123a);
        sb.append(", ");
        sb.append(this.b);
        sb.append("), R: ");
        return tue.b(sb, this.e, ']');
    }
}
