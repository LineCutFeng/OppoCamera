package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.oplus.gallery.cshot_page.widget.CShotAppUiObserverCheckBox;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: CShotPagerOverlay.kt */
/* loaded from: classes8.dex */
public final class hq2 implements kxg {

    /* renamed from: a  reason: collision with root package name */
    public final View f5176a;
    public final CShotAppUiObserverCheckBox b;
    public int c;
    public boolean d;
    public float e;
    public ViewGroup f;
    public final b g = new b(this);

    /* compiled from: CShotPagerOverlay.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[attach], width or height is invalid, need addOnGlobalLayoutListener";
        }
    }

    /* compiled from: CShotPagerOverlay.kt */
    /* loaded from: classes8.dex */
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ hq2 f5177a;

        public b(hq2 hq2) {
            this.f5177a = hq2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            hq2 hq2 = this.f5177a;
            ViewGroup viewGroup = hq2.f;
            if (viewGroup != null) {
                hq2.a(viewGroup);
                viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        }
    }

    public hq2(View view) {
        Intrinsics.checkNotNullParameter(view, "containerView");
        this.f5176a = view;
        View findViewById = view.findViewById(R$id.cshot_page_check_box);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.b = (CShotAppUiObserverCheckBox) findViewById;
    }

    public final void a(ViewGroup viewGroup) {
        boolean z;
        f();
        if (this.c != -1) {
            if (this.e == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int dimension = (int) viewGroup.getResources().getDimension(R$dimen.photopage_cshot_page_checkbox_margin);
                int height = viewGroup.getHeight();
                float f = (float) height;
                float width = (float) viewGroup.getWidth();
                CShotAppUiObserverCheckBox cShotAppUiObserverCheckBox = this.b;
                ViewGroup.LayoutParams layoutParams = cShotAppUiObserverCheckBox.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams).bottomMargin = ((viewGroup.getHeight() - ((int) RangesKt.coerceAtMost(f, width / this.e))) / 2) + dimension;
                ViewGroup.LayoutParams layoutParams2 = cShotAppUiObserverCheckBox.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams2).setMarginEnd(((viewGroup.getWidth() - ((int) RangesKt.coerceAtMost(this.e * f, width))) / 2) + dimension);
            }
            viewGroup.addView(this.f5176a, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void c(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        this.f = viewGroup;
        if (viewGroup.getWidth() <= 0 || viewGroup.getHeight() <= 0) {
            kg8.i("CShotPagerOverlay", a.INSTANCE, 2);
            viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(this.g);
            return;
        }
        a(viewGroup);
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void d(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        f();
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void e(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "slotTransform");
    }

    public final void f() {
        ViewGroup viewGroup;
        ViewTreeObserver viewTreeObserver;
        View view = this.f5176a;
        ViewParent parent = view.getParent();
        ViewGroup viewGroup2 = null;
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ViewParent parent2 = view.getParent();
        if (parent2 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent2;
        }
        if (viewGroup2 != null && (viewTreeObserver = viewGroup2.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.g);
        }
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void b() {
    }
}
