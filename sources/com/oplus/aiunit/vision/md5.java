package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DensityUtils.kt */
/* loaded from: classes9.dex */
public final class md5 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f7137a;
    public static int b;
    public static int c;
    public static final Lazy d = LazyKt.lazy(a.INSTANCE);

    /* compiled from: DensityUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            boolean z = md5.f7137a;
            int a2 = n4o.a();
            if (a2 == -1) {
                kg8.o("DensityUtils", "Unable to get initial display density.", null);
                a2 = 480;
            }
            return Integer.valueOf(a2);
        }
    }

    /* compiled from: DensityUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ DisplayMetrics $displayMetrics;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(DisplayMetrics displayMetrics) {
            super(0);
            this.$displayMetrics = displayMetrics;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateConfiguration, displayMetrics:");
            DisplayMetrics displayMetrics = this.$displayMetrics;
            Intrinsics.checkNotNullExpressionValue(displayMetrics, "$displayMetrics");
            sb.append(md5.c(displayMetrics));
            return sb.toString();
        }
    }

    @JvmStatic
    public static final DisplayMetrics a(Context context) {
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("window");
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        } else {
            windowManager = null;
        }
        if (windowManager == null) {
            kg8.o("DensityUtils", "getDefaultMetrics. WindowManager is null, context=".concat(context.getClass().getName()), null);
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    @JvmStatic
    public static final int[] b() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        DisplayMetrics a2 = a(context);
        if (a2 != null) {
            return new int[]{a2.widthPixels, a2.heightPixels};
        }
        return null;
    }

    @JvmStatic
    public static final String c(DisplayMetrics displayMetrics) {
        return "DisplayMetrics: density=" + displayMetrics.density + ", scaledDensity=" + displayMetrics.scaledDensity + ", densityDpi=" + displayMetrics.densityDpi;
    }

    @JvmStatic
    public static final void d(Configuration configuration, int i) {
        if (configuration.densityDpi != i) {
            StringBuilder sb = new StringBuilder("updateConfigDensityDpi. oldDensityDpi=");
            u61.b(sb, configuration.densityDpi, ", newDensityDpi=", i, ",oldWidthDp=");
            Rect rect = ogj.f8043a;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            sb.append(ogj.d(context));
            sb.append(", oldHeightDp=");
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            sb.append(ogj.c(context2));
            kg8.e("DensityUtils", sb.toString(), null);
            configuration.densityDpi = i;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003d, code lost:
        if (r6 != r2) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004c, code lost:
        if (r0 == false) goto L_0x0050;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void e(android.content.res.Resources r7, boolean r8, boolean r9) {
        /*
            java.lang.String r0 = "resources"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.content.res.Configuration r0 = r7.getConfiguration()
            java.lang.String r1 = "getConfiguration(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            kotlin.Lazy r1 = com.oplus.aiunit.vision.ps7.p0
            java.lang.Object r2 = r1.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.String r3 = "configuration"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            kotlin.Lazy r3 = com.oplus.aiunit.vision.md5.d
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 1
            if (r8 != 0) goto L_0x0040
            int r6 = r0.densityDpi
            if (r2 == 0) goto L_0x0033
            if (r8 == 0) goto L_0x0030
            int r2 = com.oplus.aiunit.vision.md5.c
            goto L_0x003d
        L_0x0030:
            int r2 = com.oplus.aiunit.vision.md5.b
            goto L_0x003d
        L_0x0033:
            java.lang.Object r2 = r3.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
        L_0x003d:
            if (r6 == r2) goto L_0x0040
            goto L_0x0050
        L_0x0040:
            r2 = 0
            if (r9 != 0) goto L_0x004f
            float r0 = r0.fontScale
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x004b
            r0 = r5
            goto L_0x004c
        L_0x004b:
            r0 = r2
        L_0x004c:
            if (r0 != 0) goto L_0x004f
            goto L_0x0050
        L_0x004f:
            r5 = r2
        L_0x0050:
            if (r5 == 0) goto L_0x0092
            android.content.res.Configuration r0 = r7.getConfiguration()
            android.util.DisplayMetrics r2 = r7.getDisplayMetrics()
            if (r9 != 0) goto L_0x005e
            r0.fontScale = r4
        L_0x005e:
            if (r8 != 0) goto L_0x0084
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r9 = r1.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x0077
            if (r8 == 0) goto L_0x0074
            int r8 = com.oplus.aiunit.vision.md5.c
            goto L_0x0081
        L_0x0074:
            int r8 = com.oplus.aiunit.vision.md5.b
            goto L_0x0081
        L_0x0077:
            java.lang.Object r8 = r3.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
        L_0x0081:
            d(r0, r8)
        L_0x0084:
            r7.updateConfiguration(r0, r2)
            com.oplus.aiunit.vision.md5$b r7 = new com.oplus.aiunit.vision.md5$b
            r7.<init>(r2)
            r8 = 0
            java.lang.String r9 = "DensityUtils"
            com.oplus.aiunit.vision.kg8.z(r9, r8, r7)
        L_0x0092:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.md5.e(android.content.res.Resources, boolean, boolean):void");
    }
}
