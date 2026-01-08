package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.aiidphoto.base.IDConfig;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.CropType;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.FreeCropType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CropConfig.kt */
/* loaded from: classes10.dex */
public final class gy4 {
    public static final Lazy<gy4> h = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<gy4> i = LazyKt.lazy(d.INSTANCE);
    public static final Lazy<gy4> j = LazyKt.lazy(f.INSTANCE);
    public static final Lazy<gy4> k = LazyKt.lazy(e.INSTANCE);
    public static final Lazy<gy4> l = LazyKt.lazy(i.INSTANCE);
    public static final Lazy<gy4> m = LazyKt.lazy(k.INSTANCE);
    public static final Lazy<gy4> n = LazyKt.lazy(j.INSTANCE);
    public static final Lazy<gy4> o = LazyKt.lazy(c.INSTANCE);
    public static final Lazy<gy4> p = LazyKt.lazy(h.INSTANCE);
    public static final Lazy<gy4> q = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<gy4> r = LazyKt.lazy(g.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final CropType f4838a;
    public final int b;
    public final IDConfig c;
    public final int d;
    public final int e;
    public final long f;
    public final int g;

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<gy4> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy4 invoke() {
            return new gy4(0);
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<gy4> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy4 invoke() {
            return new gy4(4);
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<gy4> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy4 invoke() {
            return new gy4(1);
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<gy4> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy4 invoke() {
            return new gy4(5);
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<gy4> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy4 invoke() {
            return new gy4(7);
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<gy4> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy4 invoke() {
            return new gy4(6);
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<gy4> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy4 invoke() {
            return new gy4(10002);
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<gy4> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy4 invoke() {
            return new gy4(10001);
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<gy4> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy4 invoke() {
            return new gy4(8);
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<gy4> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy4 invoke() {
            return new gy4(10);
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<gy4> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final gy4 invoke() {
            return new gy4(9);
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public static final class l {
        public static gy4 a() {
            return gy4.h.getValue();
        }
    }

    /* compiled from: CropConfig.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class m {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f4839a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[FreeCropType.values().length];
            try {
                iArr[FreeCropType.FREE_SIZE_PX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FreeCropType.FREE_SIZE_MM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4839a = iArr;
            int[] iArr2 = new int[CropType.values().length];
            try {
                iArr2[CropType.FIXED_SIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[CropType.FREE_SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    public gy4(int i2, int i3, FreeCropType freeCropType, long j2) {
        Intrinsics.checkNotNullParameter(freeCropType, "cropStrategyFree");
        this.f4838a = CropType.FREE_SIZE;
        this.b = -1;
        this.f = j2;
        this.g = 300;
        int i4 = m.f4839a[freeCropType.ordinal()];
        if (i4 == 1) {
            this.d = i2;
            this.e = i3;
        } else if (i4 == 2) {
            float f2 = (float) 300;
            this.d = (int) ((((float) i2) / 25.4f) * f2);
            this.e = (int) ((((float) i3) / 25.4f) * f2);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.c = new IDConfig(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof gy4)) {
            return false;
        }
        gy4 gy4 = (gy4) obj;
        if (gy4 != this) {
            CropType cropType = gy4.f4838a;
            CropType cropType2 = this.f4838a;
            if (cropType != cropType2) {
                return false;
            }
            int i2 = m.b[cropType2.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                } else if (!(gy4.d == this.d && gy4.e == this.e)) {
                    return false;
                }
            } else if (gy4.b != this.b) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return ((((((this.f4838a.hashCode() + (Float.hashCode(25.4f) * 31)) * 31) + this.b) * 31) + this.d) * 31) + this.e;
    }

    public final String toString() {
        int i2 = m.b[this.f4838a.ordinal()];
        long j2 = this.f;
        if (i2 == 1) {
            return "type:FIXED_SIZE, idType=" + this.b + ", size=" + j2;
        } else if (i2 == 2) {
            return "type:FREE_SIZE, width=" + this.d + ", height=" + this.e + ", size=" + j2;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public gy4(int i2) {
        int i3;
        this.f4838a = CropType.FIXED_SIZE;
        this.b = i2;
        if (i2 != 0) {
            if (i2 == 1 || i2 == 10001) {
                i3 = 1;
            } else {
                if (i2 != 10002) {
                    switch (i2) {
                        case 4:
                            i3 = 4;
                            break;
                        case 6:
                            i3 = 6;
                            break;
                        case 7:
                            i3 = 7;
                            break;
                        case 8:
                            i3 = 8;
                            break;
                        case 9:
                            i3 = 9;
                            break;
                        case 10:
                            i3 = 10;
                            break;
                    }
                }
                i3 = 5;
            }
            IDConfig iDConfig = new IDConfig(i3);
            this.c = iDConfig;
            this.d = iDConfig.getPxWidth();
            this.e = iDConfig.getPxHeight();
            this.f = (i2 != 1 || i2 == 10001) ? 28672 : 0;
            this.g = 300;
        }
        i3 = 0;
        IDConfig iDConfig = new IDConfig(i3);
        this.c = iDConfig;
        this.d = iDConfig.getPxWidth();
        this.e = iDConfig.getPxHeight();
        this.f = (i2 != 1 || i2 == 10001) ? 28672 : 0;
        this.g = 300;
    }
}
