package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryWatermarkEditor.kt */
/* loaded from: classes9.dex */
public final class nu8 implements kba {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7774a;
    public final w5f b;
    public final Lazy c = LazyKt.lazy(c.INSTANCE);
    public final Lazy d = LazyKt.lazy(new e(this));
    public final Lazy e = LazyKt.lazy(new g(this));
    public final Lazy f = LazyKt.lazy(new d(this));
    public final Lazy g = LazyKt.lazy(new b(this));
    public final Lazy h = LazyKt.lazy(f.INSTANCE);

    /* compiled from: GalleryWatermarkEditor.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7775a;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            try {
                iArr[WatermarkPattern.PATTERN_FRAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_PRIVACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_STREET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_LONELY_PLANET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_COLOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f7775a = iArr;
        }
    }

    /* compiled from: GalleryWatermarkEditor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<nl4> {
        final /* synthetic */ nu8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(nu8 nu8) {
            super(0);
            this.this$0 = nu8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final nl4 invoke() {
            return new nl4(this.this$0.b);
        }
    }

    /* compiled from: GalleryWatermarkEditor.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<sb8> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final sb8 invoke() {
            return new sb8();
        }
    }

    /* compiled from: GalleryWatermarkEditor.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<s0c> {
        final /* synthetic */ nu8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(nu8 nu8) {
            super(0);
            this.this$0 = nu8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final s0c invoke() {
            return new s0c(this.this$0.b);
        }
    }

    /* compiled from: GalleryWatermarkEditor.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<sld> {
        final /* synthetic */ nu8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(nu8 nu8) {
            super(0);
            this.this$0 = nu8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final sld invoke() {
            return new sld(this.this$0.b);
        }
    }

    /* compiled from: GalleryWatermarkEditor.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<l4l> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final l4l invoke() {
            return new l4l();
        }
    }

    /* compiled from: GalleryWatermarkEditor.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<ydl> {
        final /* synthetic */ nu8 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(nu8 nu8) {
            super(0);
            this.this$0 = nu8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ydl invoke() {
            return new ydl(this.this$0.b);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v16, resolved type: com.oplus.aiunit.vision.h7a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Throwable, java.lang.String] */
    public nu8(Context context, z1a z1a) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f7774a = context;
        this.b = new w5f((String) null, false, false, false, false, 0, 127);
        h7a h7a = (h7a) z1a.c(h7a.class);
        if (h7a != 0) {
            try {
                Boolean l6 = h7a.l6("is_realme_brand", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                } else {
                    z = false;
                }
                Boolean l62 = h7a.l6("is_oneplus_brand", false);
                if (l62 != null) {
                    z2 = l62.booleanValue();
                } else {
                    z2 = false;
                }
                Boolean l63 = h7a.l6("is_region_cn", false);
                if (l63 != null) {
                    z3 = l63.booleanValue();
                } else {
                    z3 = false;
                }
                Boolean l64 = h7a.l6("is_tablet", false);
                if (l64 != null) {
                    z4 = l64.booleanValue();
                } else {
                    z4 = false;
                }
                th = 0;
                String R6 = h7a.R6("market_name", th);
                R6 = R6 == null ? Build.MODEL : R6;
                Integer d4 = h7a.d4(0, "first_api_level");
                if (d4 != null) {
                    i = d4.intValue();
                } else {
                    i = Build.VERSION.SDK_INT;
                }
                Intrinsics.checkNotNull(R6);
                this.b = new w5f(R6, z, z2, z3, z4, i, 64);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(h7a, th);
                }
            }
        }
    }

    public final dqa a(WatermarkPattern watermarkPattern) {
        int i;
        if (watermarkPattern == null) {
            i = -1;
        } else {
            i = a.f7775a[watermarkPattern.ordinal()];
        }
        Lazy lazy = this.d;
        switch (i) {
            case 1:
                return (dqa) this.c.getValue();
            case 2:
                return (dqa) lazy.getValue();
            case 3:
                return (dqa) this.e.getValue();
            case 4:
                return (dqa) this.f.getValue();
            case 5:
                return (dqa) this.g.getValue();
            case 6:
                return (dqa) this.h.getValue();
            default:
                return (dqa) lazy.getValue();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0058, code lost:
        if (r3 != false) goto L_0x005a;
     */
    @Override // com.oplus.aiunit.vision.kba
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pqn b(android.graphics.Bitmap r10, com.oplus.aiunit.vision.jsn r11) {
        /*
        // Method dump skipped, instructions count: 223
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nu8.b(android.graphics.Bitmap, com.oplus.aiunit.vision.jsn):com.oplus.aiunit.vision.pqn");
    }
}
