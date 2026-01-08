package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data;

import android.graphics.RectF;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lg1;

/* loaded from: classes11.dex */
public final class PhotoAutoRect {

    /* renamed from: a  reason: collision with root package name */
    public float f15601a;
    public final float b;
    public final float c;
    public final float d;
    public final lg1 e;
    public lg1 f;
    public TransformType g;
    public final lg1 h;
    public lg1 i;
    public float j;
    public float k;
    public float l;
    public boolean m;
    public float n;

    /* loaded from: classes11.dex */
    public enum TransformType {
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        TOP_TO_BOTTOM,
        BOTTOM_TO_TOP,
        ENLARGE,
        REDUCE,
        TOPLEFT_TO_BOTTOMRIGHT,
        TOPRIGHT_TO_BOTTOMLEFT,
        BOTTOMRIGHT_TO_TOPLEFT,
        BOTTOMLEFT_TO_TOPRIGHT
    }

    /* loaded from: classes11.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15602a;

        static {
            int[] iArr = new int[TransformType.values().length];
            f15602a = iArr;
            try {
                iArr[TransformType.REDUCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15602a[TransformType.ENLARGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15602a[TransformType.TOP_TO_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15602a[TransformType.BOTTOM_TO_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15602a[TransformType.LEFT_TO_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15602a[TransformType.RIGHT_TO_LEFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15602a[TransformType.TOPLEFT_TO_BOTTOMRIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15602a[TransformType.BOTTOMRIGHT_TO_TOPLEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15602a[TransformType.TOPRIGHT_TO_BOTTOMLEFT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15602a[TransformType.BOTTOMLEFT_TO_TOPRIGHT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* loaded from: classes11.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f15603a;
        public int b;
        public float c;
        public int d;
        public RectF e;
        public boolean f;
        public float g;
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x0112  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PhotoAutoRect(com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.PhotoAutoRect.b r26) {
        /*
        // Method dump skipped, instructions count: 348
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.PhotoAutoRect.<init>(com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.PhotoAutoRect$b):void");
    }

    public final boolean a(float f, long j) {
        lg1 lg1;
        lg1 lg12;
        lg1 lg13;
        boolean z = false;
        lg1 lg14 = this.e;
        if (lg14 == null || (lg1 = this.h) == null || (lg12 = this.f) == null || lg14.j == 0.0f || lg14.k == 0.0f || lg1.j == 0.0f || lg1.k == 0.0f || lg12.j == 0.0f || lg12.k == 0.0f) {
            return false;
        }
        kg8.A("PhotoAutoRect", "changeSize   " + f);
        float f2 = (float) j;
        this.n = f2 / 1000000.0f;
        this.j = (f2 * 0.1f) / 1000000.0f;
        this.f15601a = f;
        lg1.e(f);
        lg14.e(f);
        this.f.e(f);
        b();
        f();
        if (this.m && (lg13 = this.i) != null) {
            if (this.n < 0.5f) {
                z = true;
            }
            e(lg13, z);
        }
        return true;
    }

    public final void b() {
        boolean z;
        boolean z2;
        boolean z3;
        float f = this.f15601a;
        float f2 = this.b;
        int i = (Math.abs(f2 - f) > 0.01f ? 1 : (Math.abs(f2 - f) == 0.01f ? 0 : -1));
        float f3 = this.c;
        float f4 = this.d;
        if (i <= 0) {
            float f5 = f4 * 0.8f;
            this.k = f5;
            this.l = f5 * this.f15601a;
        } else {
            boolean z4 = false;
            if (f2 > 1.78f) {
                TransformType transformType = this.g;
                if (transformType == TransformType.LEFT_TO_RIGHT || transformType == TransformType.RIGHT_TO_LEFT) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    this.k = f4;
                    this.l = this.f15601a * f4;
                }
            }
            if (f2 > 1.0f) {
                TransformType transformType2 = this.g;
                if (transformType2 == TransformType.LEFT_TO_RIGHT || transformType2 == TransformType.RIGHT_TO_LEFT) {
                    z4 = true;
                }
                if (z4) {
                    this.k = f4;
                } else {
                    this.k = f4 * 0.8f;
                }
                float f6 = this.k;
                float f7 = this.f15601a;
                float f8 = f6 * f7;
                this.l = f8;
                if (f8 >= f3) {
                    float f9 = f3 * 0.8f;
                    this.l = f9;
                    this.k = f9 / f7;
                }
            } else {
                int i2 = (f2 > 0.75f ? 1 : (f2 == 0.75f ? 0 : -1));
                if (i2 >= 0) {
                    TransformType transformType3 = this.g;
                    if (transformType3 == TransformType.BOTTOM_TO_TOP || transformType3 == TransformType.TOP_TO_BOTTOM) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        this.l = f3;
                        float f10 = this.f15601a;
                        float f11 = f3 / f10;
                        this.k = f11;
                        if (f11 >= f4) {
                            float f12 = f4 * 0.8f;
                            this.k = f12;
                            this.l = f12 * f10;
                        }
                    }
                }
                if (i2 < 0) {
                    TransformType transformType4 = this.g;
                    if (transformType4 == TransformType.BOTTOMLEFT_TO_TOPRIGHT || transformType4 == TransformType.BOTTOMRIGHT_TO_TOPLEFT || transformType4 == TransformType.TOPLEFT_TO_BOTTOMRIGHT || transformType4 == TransformType.TOPRIGHT_TO_BOTTOMLEFT) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        float f13 = this.f15601a;
                        float f14 = f3 / f13;
                        if (f14 < f4) {
                            if (transformType4 == TransformType.BOTTOM_TO_TOP || transformType4 == TransformType.TOP_TO_BOTTOM) {
                                z4 = true;
                            }
                            if (z4) {
                                this.l = f3;
                            } else {
                                this.l = f3 * 0.8f;
                            }
                            this.k = this.l / f13;
                        } else if (f14 > f4) {
                            float f15 = f4 * 0.8f;
                            this.k = f15;
                            this.l = f15 * f13;
                        }
                    }
                }
                float f16 = f3 * 0.8f;
                this.l = f16;
                float f17 = this.f15601a;
                float f18 = f16 / f17;
                this.k = f18;
                if (f18 >= f4) {
                    float f19 = f4 * 0.8f;
                    this.k = f19;
                    this.l = f19 * f17;
                }
            }
        }
        if (f2 < 1.0f) {
            lg1 lg1 = this.h;
            float f20 = lg1.d;
            lg1.b(f20 - f20, (0.3f * f4) - lg1.e);
        }
        TransformType transformType5 = this.g;
        if (transformType5 == TransformType.ENLARGE || transformType5 == TransformType.REDUCE) {
            float f21 = this.f15601a;
            if (f2 > f21) {
                this.k = f4;
                this.l = f21 * f4;
            } else {
                this.l = f3;
                this.k = f3 / f21;
            }
        }
        if (this.l > f3) {
            float f22 = f3 * 0.8f;
            this.l = f22;
            this.k = f22 * this.f15601a;
        }
        float f23 = this.k;
        if (f23 > f4) {
            float f24 = f23 * 0.8f;
            this.k = f24;
            this.l = f24 / this.f15601a;
        }
        float f25 = this.l;
        float f26 = (f3 - f25) / 2.0f;
        float f27 = f25 + f26;
        float f28 = this.k;
        float f29 = (f4 - f28) / 2.0f;
        float f30 = f28 + f29;
        this.e.d(f26, f29, f27, f30);
        this.f.d(f26, f29, f27, f30);
    }

    public final void c(float f, float f2, float f3) {
        boolean z;
        do {
            lg1 lg1 = this.e;
            if (lg1.h(f, 0.0f) && this.f.h(f2, 0.0f)) {
                if (Math.abs(lg1.d - this.f.d) >= Math.abs(f3)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z || !lg1.b(f, 0.0f)) {
                    return;
                }
            } else {
                return;
            }
        } while (this.f.b(f2, 0.0f));
    }

    public final void d(float f, float f2, float f3) {
        boolean z;
        do {
            lg1 lg1 = this.e;
            if (lg1.h(0.0f, f) && this.f.h(0.0f, f2)) {
                if (Math.abs(lg1.e - this.f.e) >= Math.abs(f3)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z || !lg1.b(0.0f, f)) {
                    return;
                }
            } else {
                return;
            }
        } while (this.f.b(0.0f, f2));
    }

    public final void e(lg1 lg1, boolean z) {
        float f;
        float f2;
        float f3 = lg1.d;
        lg1 lg12 = this.e;
        if (Math.abs(f3 - (lg12.j / 2.0f)) >= 0.0f || Math.abs(lg1.e - (this.f.k / 2.0f)) >= 0.0f) {
            lg1 lg13 = this.h;
            lg13.getClass();
            lg13.b(lg1.d - lg13.d, lg1.e - lg13.e);
            int i = ((lg1.d - lg12.d) > 0.0f ? 1 : ((lg1.d - lg12.d) == 0.0f ? 0 : -1));
            float f4 = this.c;
            if (i > 0) {
                f = f4 * 0.01f;
            } else {
                f = (-f4) * 0.01f;
            }
            int i2 = ((lg1.e - lg12.e) > 0.0f ? 1 : ((lg1.e - lg12.e) == 0.0f ? 0 : -1));
            float f5 = this.d;
            if (i2 > 0) {
                f2 = f5 * 0.01f;
            } else {
                f2 = (-f5) * 0.01f;
            }
            if (z) {
                this.f = new lg1(lg12.f, lg12.g, lg12.h, lg12.i, lg12.f6752a, lg12.b, lg12.c);
            }
            while (lg12.h(f, 0.0f) && this.f.h(f, 0.0f) && Math.abs(lg12.d - lg1.d) >= Math.abs(f * 2.0f) && lg12.b(f, 0.0f) && this.f.b(f, 0.0f)) {
            }
            while (lg12.h(0.0f, f2) && this.f.h(0.0f, f2) && Math.abs(lg12.e - lg1.e) >= Math.abs(f2 * 2.0f) && lg12.b(0.0f, f2) && this.f.b(0.0f, f2)) {
            }
            this.i = lg1;
            this.m = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        if (r3 > 0.0f) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0020, code lost:
        if (r3 > 0.0f) goto L_0x0031;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
        // Method dump skipped, instructions count: 354
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.PhotoAutoRect.f():void");
    }
}
