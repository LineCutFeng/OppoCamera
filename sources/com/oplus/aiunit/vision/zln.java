package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Px;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.foundation.util.ext.DrawType;
import com.oplus.wrapper.view.ViewRootImpl;
import java.lang.reflect.Method;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: ViewExt.kt */
@SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/oplus/gallery/foundation/util/ext/ViewExtKt\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,540:1\n55#2,4:541\n1#3:545\n260#4:546\n*S KotlinDebug\n*F\n+ 1 ViewExt.kt\ncom/oplus/gallery/foundation/util/ext/ViewExtKt\n*L\n131#1:541,4\n483#1:546\n*E\n"})
/* loaded from: classes9.dex */
public final class zln {

    /* compiled from: ViewExt.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $orientation;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$orientation = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "canViewScroll: unknown orientation=" + this.$orientation;
        }
    }

    /* compiled from: ViewExt.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enabled;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$enabled = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setHdrAnimationEnabled. Successfully. enabled=" + this.$enabled;
        }
    }

    /* compiled from: ViewExt.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ View $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view, boolean z) {
            super(0);
            this.$this_run = view;
            this.$enabled = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setHdrAnimationEnabled. Can't reflect ViewRootImpl object. isAttached=" + this.$this_run.isAttachedToWindow() + ", enabled=" + this.$enabled;
        }
    }

    /* compiled from: ViewExt.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enabled;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$enabled = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c21.b(new StringBuilder("setHdrAnimationEnabled. Failed. enabled="), this.$enabled, ", try old method.");
        }
    }

    /* compiled from: ViewExt.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enabled;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z) {
            super(0);
            this.$enabled = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setHdrAnimationEnabledOld. Successfully. enabled=" + this.$enabled;
        }
    }

    /* compiled from: ViewExt.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ View $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(View view, boolean z) {
            super(0);
            this.$this_run = view;
            this.$enabled = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setHdrAnimationEnabledOld. Can't reflect ViewRootImpl object. isAttached=" + this.$this_run.isAttachedToWindow() + ", enabled=" + this.$enabled;
        }
    }

    /* compiled from: ViewExt.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enabled;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z) {
            super(0);
            this.$enabled = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setHdrAnimationEnabledOld. Failed. enabled=" + this.$enabled;
        }
    }

    public static final boolean a(View view, int i, float f2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int i2 = -((int) f2);
        if (i == 0) {
            return view.canScrollHorizontally(i2);
        }
        if (i == 1) {
            return view.canScrollVertically(i2);
        }
        kg8.s("ViewExt", 3, null, new a(i), 4);
        if (view.canScrollHorizontally(i2) || view.canScrollVertically(i2)) {
            return true;
        }
        return false;
    }

    public static final boolean b(View view, float f2, float f3) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (f2 < ((float) view.getLeft()) || f2 > ((float) view.getRight()) || f3 < ((float) view.getTop()) || f3 > ((float) view.getBottom())) {
            return false;
        }
        return true;
    }

    public static final Rect c(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (z) {
            return rect;
        }
        int height = rect.height() - view.getHeight();
        int width = rect.width() - view.getWidth();
        kg8.e("ViewExt", "getCoverGlobalVisibleRect:d=" + width + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + height + FileHighlighter.PARAMS_DIVIDER + rect, null);
        if (height < 0) {
            int i = rect.top;
            if (i == 0) {
                rect.top = i + height;
            } else {
                rect.bottom -= height;
            }
        }
        if (width < 0) {
            int i2 = rect.left;
            if (i2 == 0) {
                rect.left = i2 + width;
            } else {
                rect.right -= width;
            }
        }
        return rect;
    }

    public static final Pair<Integer, Integer> d(View view) {
        if (view == null) {
            return new Pair<>(0, 0);
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return new Pair<>(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
    }

    public static Bitmap e(View view, int i, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        if (i != 0) {
            Rect rect = new Rect(0, 0, view.getWidth(), view.getHeight());
            Paint paint = new Paint(5);
            paint.setColor(i);
            canvas.drawRoundRect(new RectF(rect), 0.0f, 0.0f, paint);
        }
        view.draw(canvas);
        return createBitmap;
    }

    public static Bitmap f(View view, int i, int i2, boolean z, int i3) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Drawable background;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        if (i2 != 0) {
            canvas.drawColor(i2);
        }
        if (i != 0) {
            canvas.drawColor(i);
        }
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            if (z && (background = (viewGroup2 = (ViewGroup) view).getBackground()) != null) {
                Intrinsics.checkNotNull(background);
                canvas.save();
                wv5.a(canvas, background, (float) viewGroup2.getWidth(), (float) viewGroup2.getHeight(), 0.0f, DrawType.CENTER_CROP);
                canvas.restore();
            }
            ViewGroup viewGroup3 = (ViewGroup) view;
            int childCount = viewGroup3.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = viewGroup3.getChildAt(i4);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                if (childAt.getVisibility() == 0) {
                    canvas.save();
                    canvas.translate((float) childAt.getLeft(), (float) childAt.getTop());
                    childAt.draw(canvas);
                    canvas.restore();
                }
            }
        }
        return createBitmap;
    }

    public static final boolean g(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean h(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (!view.isShown() || !view.hasWindowFocus()) {
            return false;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean i(View view) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (view.getAlpha() == 1.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public static final Size j(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return new Size(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public static void k(LinearLayout linearLayout, IntRange intRange, int i, int i2, int i3) {
        int i4;
        int i5 = -1;
        if ((i3 & 2) != 0) {
            i = -1;
        }
        if ((i3 & 4) != 0) {
            i2 = -1;
        }
        if ((i3 & 8) != 0) {
            i4 = -1;
        } else {
            i4 = 0;
        }
        if ((i3 & 16) == 0) {
            i5 = 0;
        }
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        Intrinsics.checkNotNullParameter(intRange, "range");
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                View childAt = linearLayout.getChildAt(first);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                o(childAt, i, i2, i4, i5);
                if (first != last) {
                    first++;
                } else {
                    return;
                }
            }
        }
    }

    @SuppressLint({"PrivateApi"})
    public static final void l(View view, boolean z) {
        Object obj;
        Object invoke;
        Intrinsics.checkNotNullParameter(view, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            ViewRootImpl viewRootImpl = new com.oplus.wrapper.view.View(view).getViewRootImpl();
            if (viewRootImpl == null) {
                kg8.s("ViewExt", 3, null, new c(view, z), 4);
                return;
            }
            Intrinsics.checkNotNull(viewRootImpl);
            Method declaredMethod = viewRootImpl.getClass().getDeclaredMethod("setCustomVriFlags", Bundle.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("hdr_animate_enable", z);
            declaredMethod.invoke(viewRootImpl, bundle);
            kg8.c("ViewExt", 3, new b(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.m("ViewExt", 3, c2, new d(z));
            }
            try {
                invoke = View.class.getMethod("getViewRootImpl", new Class[0]).invoke(view, new Object[0]);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            if (invoke == null) {
                kg8.s("ViewExt", 3, null, new f(view, z), 4);
                return;
            }
            Intrinsics.checkNotNull(invoke);
            Method declaredMethod2 = ViewRootImpl.class.getDeclaredMethod("setCustomVriFlags", Class.forName("android.view.ViewRootImpl"), Bundle.class);
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("hdr_animate_enable", z);
            declaredMethod2.invoke(null, invoke, bundle2);
            kg8.c("ViewExt", 3, new e(z));
            obj = Result.m99constructorimpl(Unit.INSTANCE);
            Throwable r12 = Result.m102exceptionOrNullimpl(obj);
            if (r12 != null) {
                kg8.m("ViewExt", 3, r12, new g(z));
            }
        }
    }

    public static final void m(View view, boolean z) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m(viewGroup.getChildAt(i), z);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void n(android.view.View r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            if (r0 == 0) goto L_0x0054
            boolean r1 = r0 instanceof android.widget.LinearLayout.LayoutParams
            r2 = 0
            if (r1 == 0) goto L_0x0014
            r3 = r0
            android.widget.LinearLayout$LayoutParams r3 = (android.widget.LinearLayout.LayoutParams) r3
            goto L_0x0015
        L_0x0014:
            r3 = r2
        L_0x0015:
            if (r3 == 0) goto L_0x0032
            float r4 = r3.weight
            r5 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            r6 = 1
            if (r4 != 0) goto L_0x0022
            r4 = r6
            goto L_0x0023
        L_0x0022:
            r4 = 0
        L_0x0023:
            r4 = r4 ^ r6
            if (r4 == 0) goto L_0x0027
            goto L_0x0028
        L_0x0027:
            r3 = r2
        L_0x0028:
            if (r3 == 0) goto L_0x0032
            r3.weight = r5
            r7.setLayoutParams(r3)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            goto L_0x0033
        L_0x0032:
            r7 = r2
        L_0x0033:
            if (r7 != 0) goto L_0x0054
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r3 = "setWeight,update Weight fail,"
            r7.<init>(r3)
            if (r1 == 0) goto L_0x0042
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            goto L_0x0043
        L_0x0042:
            r0 = r2
        L_0x0043:
            r7.append(r0)
            java.lang.String r0 = ",1.0"
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "ViewExt"
            com.oplus.aiunit.vision.kg8.e(r0, r7, r2)
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zln.n(android.view.View):void");
    }

    public static final void o(View view, @Px int i, @Px int i2, @Px int i3, @Px int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            boolean z2 = true;
            if (i == -1 || i == marginLayoutParams.leftMargin) {
                z = false;
            } else {
                marginLayoutParams.leftMargin = i;
                z = true;
            }
            if (!(i2 == -1 || i2 == marginLayoutParams.topMargin)) {
                marginLayoutParams.topMargin = i2;
                z = true;
            }
            if (!(i3 == -1 || i3 == marginLayoutParams.rightMargin)) {
                marginLayoutParams.rightMargin = i3;
                z = true;
            }
            if (i4 == -1 || i4 == marginLayoutParams.bottomMargin) {
                z2 = z;
            } else {
                marginLayoutParams.bottomMargin = i4;
            }
            if (z2) {
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static /* synthetic */ void p(View view, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = -1;
        }
        if ((i5 & 2) != 0) {
            i2 = -1;
        }
        if ((i5 & 4) != 0) {
            i3 = -1;
        }
        if ((i5 & 8) != 0) {
            i4 = -1;
        }
        o(view, i, i2, i3, i4);
    }

    public static final boolean q(View view, @Px int i, @Px int i2, @Px int i3, @Px int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        boolean z = false;
        if (marginLayoutParams == null) {
            return false;
        }
        boolean z2 = true;
        if (!(i == -1 || i == marginLayoutParams.getMarginStart())) {
            marginLayoutParams.setMarginStart(i);
            z = true;
        }
        if (!(i2 == -1 || i2 == marginLayoutParams.topMargin)) {
            marginLayoutParams.topMargin = i2;
            z = true;
        }
        if (!(i3 == -1 || i3 == marginLayoutParams.getMarginEnd())) {
            marginLayoutParams.setMarginEnd(i3);
            z = true;
        }
        if (i4 == -1 || i4 == marginLayoutParams.bottomMargin) {
            z2 = z;
        } else {
            marginLayoutParams.bottomMargin = i4;
        }
        if (z2) {
            view.setLayoutParams(marginLayoutParams);
        }
        return z2;
    }

    public static /* synthetic */ boolean r(View view, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = -1;
        }
        if ((i5 & 2) != 0) {
            i2 = -1;
        }
        if ((i5 & 4) != 0) {
            i3 = -1;
        }
        if ((i5 & 8) != 0) {
            i4 = -1;
        }
        return q(view, i, i2, i3, i4);
    }
}
