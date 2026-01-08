package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.view.Window;
import androidx.annotation.MainThread;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.colorspace.convert.ColorConvertUtils;
import com.oplus.tblplayer.misc.MediaInfo;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ColorManagementAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nColorManagementAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorManagementAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/colormanagement/ColorManagementAbilityImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,335:1\n1#2:336\n*E\n"})
/* loaded from: classes9.dex */
public final class ik4 extends fl implements c7a {
    public static final ColorSpace i;
    public static final ColorSpace j;
    public final Lazy b = LazyKt.lazy(new d(this));
    public final LinkedHashMap c = new LinkedHashMap();
    public final Lazy d = LazyKt.lazy(new c(this));
    public final Lazy e = LazyKt.lazy(new j(this));
    public final ik4 f = this;
    public Boolean g = Boolean.FALSE;
    public m7a h;

    /* compiled from: ColorManagementAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<adjustBitmapColorSpace>. bitmap is null or isRecycled";
        }
    }

    /* compiled from: ColorManagementAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<adjustBitmapColorSpace>: set sRGB";
        }
    }

    /* compiled from: ColorManagementAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ ik4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ik4 ik4) {
            super(0);
            this.this$0 = ik4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            try {
                Result.Companion companion = Result.Companion;
                i = Result.m99constructorimpl(Integer.valueOf(ActivityInfo.class.getDeclaredField("COLOR_MODE_DEFAULT_SURFACE10BIT").getInt(null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                i = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(i) != null) {
                kg8.K("ColorManagementAbilityImpl", "get default custom mode fail, return invalid value!", null);
            }
            i = 0;
            if (Result.m105isFailureimpl(i)) {
            }
            return (Integer) i;
        }
    }

    /* compiled from: ColorManagementAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ ik4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ik4 ik4) {
            super(0);
            this.this$0 = ik4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            ik4 ik4 = this.this$0;
            ColorSpace colorSpace = ik4.i;
            h7a h7a = (h7a) ik4.U0().c(h7a.class);
            boolean z = false;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("feature_is_support_ultra_hdr", false);
                    if (l6 != null) {
                        z = l6.booleanValue();
                    }
                    th = null;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: ColorManagementAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ ik4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ik4 ik4) {
            super(0);
            this.this$0 = ik4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[field] isWideColorGamutEnabled: " + this.this$0.n5();
        }
    }

    /* compiled from: ColorManagementAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "switch10bitColorMode. Device don't support 10bit color mode. skip.";
        }
    }

    /* compiled from: ColorManagementAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $newColorMode;
        final /* synthetic */ boolean $switchOn;
        final /* synthetic */ Window $window;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z, Window window, int i) {
            super(0);
            this.$switchOn = z;
            this.$window = window;
            this.$newColorMode = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "switch10bitColorMode. Color mode switched. switchOn=" + this.$switchOn + ", " + this.$window.getColorMode() + " -> " + this.$newColorMode;
        }
    }

    /* compiled from: ColorManagementAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "switchHdrColorMode. Device don't support ultra hdr. skip.";
        }
    }

    /* compiled from: ColorManagementAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $newColorMode;
        final /* synthetic */ boolean $switchOn;
        final /* synthetic */ Window $window;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z, Window window, int i) {
            super(0);
            this.$switchOn = z;
            this.$window = window;
            this.$newColorMode = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "switchHdrColorMode. Color mode switched. switchOn=" + this.$switchOn + ", " + this.$window.getColorMode() + " -> " + this.$newColorMode;
        }
    }

    /* compiled from: ColorManagementAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        final /* synthetic */ ik4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(ik4 ik4) {
            super(0);
            this.this$0 = ik4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            try {
                Result.Companion companion = Result.Companion;
                i = Result.m99constructorimpl(Integer.valueOf(ActivityInfo.class.getDeclaredField("COLOR_MODE_WIDECOLORGAMUT_SURFACE10BIT").getInt(null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                i = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(i) != null) {
                kg8.K("ColorManagementAbilityImpl", "get wcg custom mode fail, return invalid value!", null);
            }
            i = 1;
            if (Result.m105isFailureimpl(i)) {
            }
            return (Integer) i;
        }
    }

    static {
        ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        Intrinsics.checkNotNullExpressionValue(colorSpace, "get(...)");
        i = colorSpace;
        ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        Intrinsics.checkNotNullExpressionValue(colorSpace2, "get(...)");
        j = colorSpace2;
    }

    @Override // com.oplus.aiunit.vision.c7a
    public final Boolean B1(Window window) {
        ColorSpace colorSpace;
        boolean z;
        Intrinsics.checkNotNullParameter(window, "window");
        boolean z2 = true;
        boolean z3 = false;
        if (N1()) {
            boolean N1 = N1();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            boolean isScreenWideColorGamut = context.getResources().getConfiguration().isScreenWideColorGamut();
            if (window.getColorMode() != 1) {
                z = true;
            } else {
                z = false;
            }
            kg8.x("ColorManagementAbilityImpl", 3, new kk4(N1, isScreenWideColorGamut, z));
            if (isScreenWideColorGamut && N1 && z) {
                mk4.f7211a.getClass();
                mk4.d = mk4.c;
                mk4.f = true;
                kg8.c("ColorModelManager", 3, new pk4(true));
                L1(Boolean.TRUE);
                window.setColorMode(1);
            }
        } else {
            int colorMode = window.getColorMode();
            window.setColorMode(0);
            boolean isWideColorGamut = window.isWideColorGamut();
            window.setColorMode(colorMode);
            boolean z4 = !Intrinsics.areEqual(Boolean.valueOf(isWideColorGamut), n5());
            kg8.x("ColorManagementAbilityImpl", 3, new jk4(isWideColorGamut, z4, this));
            mk4.f7211a.getClass();
            if (isWideColorGamut) {
                colorSpace = mk4.c;
            } else {
                colorSpace = mk4.b;
            }
            mk4.d = colorSpace;
            mk4.e = isWideColorGamut;
            kg8.c("ColorModelManager", 3, new qk4(isWideColorGamut));
            if (z4) {
                L1(Boolean.valueOf(isWideColorGamut));
            } else {
                z2 = false;
            }
            z3 = z2;
        }
        return Boolean.valueOf(z3);
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.h = (m7a) ((AppAbilityBrokerImpl) z1a).c(m7a.class);
    }

    public final synchronized void L1(Boolean bool) {
        Boolean bool2;
        ColorSpace colorSpace;
        boolean z;
        if (bool == null) {
            try {
                bool2 = Boolean.FALSE;
            } catch (Throwable th) {
                throw th;
            }
        } else {
            bool2 = bool;
        }
        this.g = bool2;
        m7a m7a = this.h;
        boolean z2 = false;
        if (m7a != null) {
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            int i2 = z ? 1 : 0;
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            m7a.z1(i2, "is_wide_color_gamut_enabled");
        }
        mk4 mk4 = mk4.f7211a;
        if (bool != null) {
            z2 = bool.booleanValue();
        }
        mk4.getClass();
        if (z2) {
            colorSpace = mk4.c;
        } else {
            colorSpace = mk4.b;
        }
        mk4.d = colorSpace;
        mk4.e = z2;
        kg8.c("ColorModelManager", 3, new qk4(z2));
        kg8.c("ColorManagementAbilityImpl", 3, new e(this));
    }

    @Override // com.oplus.aiunit.vision.c7a
    public final boolean N1() {
        Boolean l6;
        m7a m7a = this.h;
        if (m7a == null || (l6 = m7a.l6("is_display_support_wcg_v2", false)) == null) {
            return false;
        }
        return l6.booleanValue();
    }

    @Override // com.oplus.aiunit.vision.c7a
    public final Bitmap N2(ColorSpace colorSpace, Bitmap bitmap) {
        ColorSpace colorSpace2;
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        if (N1()) {
            return bitmap;
        }
        ColorSpace colorSpace3 = bitmap.getColorSpace();
        if (colorSpace == null) {
            colorSpace = j();
        }
        if (Intrinsics.areEqual(colorSpace3, colorSpace)) {
            return bitmap;
        }
        ColorSpace colorSpace4 = i;
        if (colorSpace3 != null) {
            if (Intrinsics.areEqual(colorSpace3.getName(), MediaInfo.RENDERER_TYPE_UNKNOWN)) {
                colorSpace2 = colorSpace4;
            } else {
                colorSpace2 = colorSpace3;
            }
            if (colorSpace2 != null) {
                colorSpace4 = colorSpace2;
            }
        }
        if (!bitmap.isMutable()) {
            bitmap = bitmap.copy(a42.f(bitmap), true);
        }
        Intrinsics.checkNotNull(bitmap);
        ColorConvertUtils.a(colorSpace4, colorSpace, bitmap);
        e0(colorSpace, bitmap);
        if (bi8.N()) {
            kg8.c("ColorManagementAbilityImpl", 5, new lk4(colorSpace3, bitmap));
        }
        return bitmap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0063 A[RETURN] */
    @Override // com.oplus.aiunit.vision.c7a
    @androidx.annotation.MainThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Q6(android.view.Window r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "window"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.Lazy r0 = r6.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 3
            java.lang.String r2 = "ColorManagementAbilityImpl"
            r3 = 0
            if (r0 != 0) goto L_0x001e
            com.oplus.aiunit.vision.ik4$h r6 = com.oplus.aiunit.vision.ik4.h.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r2, r1, r6)
            return r3
        L_0x001e:
            boolean r0 = r6.q1(r7)
            r4 = 1
            if (r0 == 0) goto L_0x003e
            if (r8 == 0) goto L_0x0028
            goto L_0x0040
        L_0x0028:
            java.lang.Boolean r0 = r6.n5()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L_0x0039
            int r6 = r6.a1()
            goto L_0x0051
        L_0x0039:
            int r6 = r6.Y0()
            goto L_0x0051
        L_0x003e:
            if (r8 == 0) goto L_0x0042
        L_0x0040:
            r6 = 2
            goto L_0x0051
        L_0x0042:
            java.lang.Boolean r6 = r6.n5()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r6 == 0) goto L_0x0050
            r6 = r4
            goto L_0x0051
        L_0x0050:
            r6 = r3
        L_0x0051:
            int r0 = r7.getColorMode()
            if (r0 == r6) goto L_0x0063
            com.oplus.aiunit.vision.ik4$i r0 = new com.oplus.aiunit.vision.ik4$i
            r0.<init>(r8, r7, r6)
            com.oplus.aiunit.vision.kg8.c(r2, r1, r0)
            r7.setColorMode(r6)
            return r4
        L_0x0063:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ik4.Q6(android.view.Window, boolean):boolean");
    }

    @Override // com.oplus.aiunit.vision.c7a
    public final void X5(Bitmap bitmap) {
        String str = null;
        if (bitmap == null || bitmap.isRecycled()) {
            kg8.s("ColorManagementAbilityImpl", 3, null, a.INSTANCE, 4);
            return;
        }
        if (bitmap.getColorSpace() != null) {
            mk4.f7211a.getClass();
            if (mk4.e) {
                ColorSpace colorSpace = bitmap.getColorSpace();
                if (colorSpace != null) {
                    str = colorSpace.getName();
                }
                if (!Intrinsics.areEqual(str, MediaInfo.RENDERER_TYPE_UNKNOWN)) {
                    return;
                }
            }
        }
        mk4.f7211a.getClass();
        bitmap.setColorSpace(mk4.b);
        kg8.c("ColorManagementAbilityImpl", 3, b.INSTANCE);
    }

    public final int Y0() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final int a1() {
        return ((Number) this.e.getValue()).intValue();
    }

    @Override // com.oplus.aiunit.vision.c7a
    public final Boolean e0(ColorSpace colorSpace, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        if (N1()) {
            return Boolean.FALSE;
        }
        if (colorSpace == null) {
            colorSpace = j();
        }
        w52.I(bitmap, colorSpace, "adjustColorSpace");
        return Boolean.valueOf(Intrinsics.areEqual(bitmap.getColorSpace(), colorSpace));
    }

    @Override // com.oplus.aiunit.vision.c7a
    @MainThread
    public final void g3(Window window, boolean z) {
        Intrinsics.checkNotNullParameter(window, "window");
        if (!ps7.i()) {
            kg8.H("ColorManagementAbilityImpl", 3, f.INSTANCE);
        } else if (q1(window) != z) {
            int i2 = 1;
            this.c.put(Integer.valueOf(window.hashCode()), Boolean.valueOf(!q1(window)));
            int colorMode = window.getColorMode();
            if (colorMode == 0) {
                i2 = Y0();
            } else if (colorMode == 1) {
                i2 = a1();
            } else if (colorMode == Y0()) {
                i2 = 0;
            } else if (colorMode != a1()) {
                i2 = window.getColorMode();
            }
            if (window.getColorMode() != i2) {
                kg8.c("ColorManagementAbilityImpl", 3, new g(z, window, i2));
                window.setColorMode(i2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.c7a
    public final ColorSpace j() {
        if (Intrinsics.areEqual(n5(), Boolean.TRUE) || N1()) {
            return j;
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0029  */
    @Override // com.oplus.aiunit.vision.c7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean n5() {
        /*
            r4 = this;
            com.oplus.aiunit.vision.m7a r0 = r4.h
            r1 = 0
            if (r0 == 0) goto L_0x001c
            java.lang.Boolean r2 = r4.g
            if (r2 == 0) goto L_0x000e
            boolean r2 = r2.booleanValue()
            goto L_0x000f
        L_0x000e:
            r2 = r1
        L_0x000f:
            java.lang.String r3 = "is_wide_color_gamut_enabled"
            java.lang.Integer r0 = r0.d4(r2, r3)
            if (r0 == 0) goto L_0x001c
            int r4 = r0.intValue()
            goto L_0x0026
        L_0x001c:
            java.lang.Boolean r4 = r4.g
            if (r4 == 0) goto L_0x0025
            boolean r4 = r4.booleanValue()
            goto L_0x0026
        L_0x0025:
            r4 = r1
        L_0x0026:
            r0 = 1
            if (r4 != r0) goto L_0x002a
            r1 = r0
        L_0x002a:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ik4.n5():java.lang.Boolean");
    }

    public final boolean q1(Window window) {
        boolean z;
        if (window.getColorMode() != 2 || !((Boolean) this.c.getOrDefault(Integer.valueOf(window.hashCode()), Boolean.FALSE)).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        if (window.getColorMode() == Y0() || window.getColorMode() == a1() || z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        m7a m7a = this.h;
        if (m7a != null) {
            m7a.close();
        }
        this.h = null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
