package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Size;
import android.view.RoundedCorner;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.coui.component.responsiveui.window.WindowHeightSizeClass;
import com.coui.component.responsiveui.window.WindowWidthSizeClass;
import com.oplus.aiunit.vision.l4o;
import com.oplus.gallery.foundation.util.R$dimen;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;

/* compiled from: ScreenUtils.kt */
@SourceDebugExtension({"SMAP\nScreenUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenUtils.kt\ncom/oplus/gallery/foundation/util/display/ScreenUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,545:1\n1864#2,3:546\n37#3,2:549\n*S KotlinDebug\n*F\n+ 1 ScreenUtils.kt\ncom/oplus/gallery/foundation/util/display/ScreenUtils\n*L\n289#1:546,3\n309#1:549,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ogj {
    public static int b;
    public static int c;
    public static int d;
    public static float e;
    public static int f;
    public static int g;
    public static int h;
    public static WindowManager j;

    /* renamed from: a  reason: collision with root package name */
    public static final Rect f8043a = new Rect();
    public static float i = -1.0f;

    /* compiled from: ScreenUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $radiusProperty;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$radiusProperty = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "radiusProperty:" + this.$radiusProperty;
        }
    }

    /* compiled from: ScreenUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $minRadius;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.IntRef intRef) {
            super(0);
            this.$minRadius = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "minRadius:" + this.$minRadius.element;
        }
    }

    /* compiled from: ScreenUtils.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "resetSystemGestureExclusionRect";
        }
    }

    /* compiled from: ScreenUtils.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setSystemGestureExclusionRect, touchArea = " + ogj.f8043a + ' ';
        }
    }

    @JvmStatic
    public static final int a(int i2) {
        return MathKt.roundToInt(i * ((float) i2));
    }

    @JvmStatic
    public static final int b(Context context) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = context.getResources().getDimensionPixelSize(R$dimen.common_video_frame_flash_bg_radius);
        String e2 = fo7.e("ro.display.rc.size");
        kg8.c("ScreenUtils", 3, new a(e2));
        if (e2 == null || e2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Intrinsics.checkNotNull(e2);
            String[] strArr = (String[]) new Regex(",").split(e2, 0).toArray(new String[0]);
            try {
                Result.Companion companion = Result.Companion;
                int i2 = Integer.MAX_VALUE;
                for (String str : strArr) {
                    int parseInt = Integer.parseInt(str);
                    if (parseInt < i2) {
                        intRef.element = parseInt;
                        i2 = parseInt;
                    }
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r7 = Result.m102exceptionOrNullimpl(obj);
            if (r7 != null) {
                kg8.o("ScreenUtils", "getScreenCornerRadius ERROR:", r7);
            }
        }
        kg8.c("ScreenUtils", 3, new b(intRef));
        return intRef.element;
    }

    @JvmStatic
    public static final int c(Context context) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        int i2 = context.getResources().getConfiguration().screenHeightDp;
        if (!csd.b(34)) {
            return i2;
        }
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = (int) (((float) context.getResources().getDimensionPixelSize(identifier)) / context.getResources().getDisplayMetrics().density);
        if (identifier == 0 || dimensionPixelSize == 0) {
            return i2;
        }
        return i2 - dimensionPixelSize;
    }

    @JvmStatic
    public static final int d(Context context) {
        Intrinsics.checkNotNullParameter(context, "ctx");
        return context.getResources().getConfiguration().screenWidthDp;
    }

    @JvmStatic
    public static final float e(Window window) {
        View decorView;
        WindowInsets rootWindowInsets;
        RoundedCorner roundedCorner;
        Lazy lazy = gbn.f4514a;
        if (!gbn.c()) {
            return e;
        }
        if (window == null || (decorView = window.getDecorView()) == null || (rootWindowInsets = decorView.getRootWindowInsets()) == null || (roundedCorner = rootWindowInsets.getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return (float) roundedCorner.getRadius();
    }

    @JvmStatic
    public static final Point f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Point point = new Point();
        Rect bounds = activity.getWindowManager().getCurrentWindowMetrics().getBounds();
        point.x = bounds.width();
        point.y = bounds.height();
        return point;
    }

    @JvmStatic
    public static final void g(Window window) {
        Object obj;
        WindowManager.LayoutParams layoutParams;
        Lazy lazy = n4o.f7437a;
        try {
            Result.Companion companion = Result.Companion;
            if (window != null) {
                layoutParams = window.getAttributes();
            } else {
                layoutParams = null;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (layoutParams != null) {
            Intrinsics.checkNotNull(layoutParams);
            l4o.a.a(layoutParams, l4o.a.f6618a);
            window.setAttributes(layoutParams);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                q8j.f("WindowManagerWrapper", "ignoreHomeMenuKey, e:", r2);
            }
        }
    }

    @JvmStatic
    public static final boolean h(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context.getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(WindowHeightSizeClass.Companion.fromHeight(context, context.getResources().getDisplayMetrics().heightPixels), WindowHeightSizeClass.Expanded) || !j(context)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean j(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Intrinsics.areEqual(WindowWidthSizeClass.Companion.fromWidth(context, context.getResources().getDisplayMetrics().widthPixels), WindowWidthSizeClass.Expanded);
    }

    @JvmStatic
    public static final boolean k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WindowHeightSizeClass fromHeight = WindowHeightSizeClass.Companion.fromHeight(context, context.getResources().getDisplayMetrics().heightPixels);
        WindowWidthSizeClass fromWidth = WindowWidthSizeClass.Companion.fromWidth(context, context.getResources().getDisplayMetrics().widthPixels);
        if ((Intrinsics.areEqual(fromHeight, WindowHeightSizeClass.Medium) || Intrinsics.areEqual(fromHeight, WindowHeightSizeClass.Expanded)) && (Intrinsics.areEqual(fromWidth, WindowWidthSizeClass.Medium) || Intrinsics.areEqual(fromWidth, WindowWidthSizeClass.Expanded))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean l(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (j(context) || n(context)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean m(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Intrinsics.areEqual(WindowHeightSizeClass.Companion.fromHeight(context, context.getResources().getDisplayMetrics().heightPixels), WindowHeightSizeClass.Medium);
    }

    @JvmStatic
    public static final boolean n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Intrinsics.areEqual(WindowWidthSizeClass.Companion.fromWidth(context, context.getResources().getDisplayMetrics().widthPixels), WindowWidthSizeClass.Medium);
    }

    @JvmStatic
    public static final boolean o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(WindowHeightSizeClass.Companion.fromHeight(context, context.getResources().getDisplayMetrics().heightPixels), WindowHeightSizeClass.Medium) || !n(context)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final float p(float f2) {
        if (((double) Math.abs(i)) < 1.0E-6d) {
            return f2;
        }
        return f2 / i;
    }

    @JvmStatic
    public static final int q(int i2) {
        return MathKt.roundToInt(p((float) i2));
    }

    @JvmStatic
    public static final void r(View view) {
        kg8.c("ScreenUtils", 3, c.INSTANCE);
        if (view != null) {
            view.setSystemGestureExclusionRects(new ArrayList());
        }
    }

    @JvmStatic
    public static final void s(View view, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(view, "view");
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(R$dimen.common_touch_edge_correction);
        int i6 = i2 + dimensionPixelSize;
        int i7 = i4 - dimensionPixelSize;
        int i8 = i5 - dimensionPixelSize;
        Rect rect = f8043a;
        rect.set(i6, i3, i7, i8);
        kg8.c("ScreenUtils", 3, d.INSTANCE);
        view.setSystemGestureExclusionRects(CollectionsKt.listOf(rect));
    }

    @JvmStatic
    public static final void t(Context context, boolean z) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        long currentTimeMillis = System.currentTimeMillis();
        i = context.getResources().getDisplayMetrics().density;
        WindowManager windowManager = j;
        if (windowManager == null) {
            windowManager = (WindowManager) context.getSystemService(WindowManager.class);
            j = windowManager;
        }
        if (windowManager == null) {
            kg8.s("ScreenUtils", 3, null, qgj.INSTANCE, 4);
            return;
        }
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        Rect bounds = currentWindowMetrics.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        int i4 = insetsIgnoringVisibility.right + insetsIgnoringVisibility.left;
        int i5 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
        if (z) {
            i2 = bounds.width();
        } else {
            i2 = bounds.width() - i4;
        }
        if (z) {
            i3 = bounds.height();
        } else {
            i3 = bounds.height() - i5;
        }
        Size size = new Size(i2, i3);
        g = size.getWidth();
        h = size.getHeight();
        int height = size.getHeight();
        b = height;
        if (height < size.getWidth()) {
            c = b;
            b = size.getWidth();
        } else {
            c = size.getWidth();
        }
        Rect bounds2 = windowManager.getMaximumWindowMetrics().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds2, "getBounds(...)");
        d = bounds2.height();
        f = RangesKt.coerceAtMost(bounds2.width(), d);
        RangesKt.coerceAtLeast(bounds2.width(), d);
        kg8.c("ScreenUtils", 3, new pgj(z, insetsIgnoringVisibility, bounds, size, currentTimeMillis));
    }
}
