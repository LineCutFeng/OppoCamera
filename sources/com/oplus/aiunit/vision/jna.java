package com.oplus.aiunit.vision;

import androidx.graphics.surface.SurfaceControlCompat;
import androidx.hardware.DataSpace;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IHdrMode.kt */
/* loaded from: classes10.dex */
public interface jna extends tba {
    public static final a M = a.f5964a;

    /* compiled from: IHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ a f5964a = new a();
        public static final Lazy<Integer> b = LazyKt.lazy(h.INSTANCE);
        public static final Lazy<Integer> c = LazyKt.lazy(d.INSTANCE);
        public static final Lazy<Integer> d = LazyKt.lazy(b.INSTANCE);
        public static final Lazy<Integer> e = LazyKt.lazy(c.INSTANCE);
        public static final Lazy<Integer> f = LazyKt.lazy(g.INSTANCE);
        public static final Lazy<Integer> g = LazyKt.lazy(i.INSTANCE);
        public static final Lazy<Integer> h = LazyKt.lazy(C0274a.INSTANCE);
        public static final Lazy<Integer> i = LazyKt.lazy(f.INSTANCE);
        public static final Lazy<Integer> j = LazyKt.lazy(e.INSTANCE);

        /* compiled from: IHdrMode.kt */
        /* renamed from: com.oplus.aiunit.vision.jna$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0274a extends Lambda implements Function0<Integer> {
            public static final C0274a INSTANCE = new C0274a();

            public C0274a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf((int) DataSpace.DATASPACE_ADOBE_RGB);
            }
        }

        /* compiled from: IHdrMode.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<Integer> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf((int) DataSpace.DATASPACE_BT2020_HLG);
            }
        }

        /* compiled from: IHdrMode.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<Integer> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf((int) DataSpace.DATASPACE_BT2020_PQ);
            }
        }

        /* compiled from: IHdrMode.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<Integer> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(e65.g(8388608, DataSpace.RANGE_EXTENDED));
            }
        }

        /* compiled from: IHdrMode.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<Integer> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf((int) DataSpace.DATASPACE_DCI_P3);
            }
        }

        /* compiled from: IHdrMode.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<Integer> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf((int) DataSpace.DATASPACE_DISPLAY_P3);
            }
        }

        /* compiled from: IHdrMode.kt */
        /* loaded from: classes10.dex */
        public static final class g extends Lambda implements Function0<Integer> {
            public static final g INSTANCE = new g();

            public g() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(e65.g(CastModeFlagInfo.MODE_SINGLE_APP_CAST, 134217728));
            }
        }

        /* compiled from: IHdrMode.kt */
        /* loaded from: classes10.dex */
        public static final class h extends Lambda implements Function0<Integer> {
            public static final h INSTANCE = new h();

            public h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf((int) DataSpace.DATASPACE_SCRGB);
            }
        }

        /* compiled from: IHdrMode.kt */
        /* loaded from: classes10.dex */
        public static final class i extends Lambda implements Function0<Integer> {
            public static final i INSTANCE = new i();

            public i() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf((int) DataSpace.DATASPACE_SRGB);
            }
        }

        public static int a() {
            return h.getValue().intValue();
        }

        public static int b() {
            return d.getValue().intValue();
        }

        public static int c() {
            return e.getValue().intValue();
        }

        public static int d() {
            return c.getValue().intValue();
        }

        public static int e() {
            return i.getValue().intValue();
        }

        public static int f() {
            return f.getValue().intValue();
        }

        public static int g() {
            return b.getValue().intValue();
        }

        public static int h() {
            return g.getValue().intValue();
        }
    }

    boolean a(eri eri);

    void c(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat);

    void d(boolean z);
}
