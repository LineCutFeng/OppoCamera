package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoEditorUIScheme.kt */
/* loaded from: classes10.dex */
public final class vrf implements h9a {
    public static int o;
    public static int p;

    /* renamed from: a  reason: collision with root package name */
    public BaseActivity f11386a;
    public ViewGroup b;
    public View c;
    public View d;
    public View e;
    public View f;
    public View g;
    public View h;
    public Pair<String, ? extends HashMap<Integer, View>> i;
    public final lw6 j = new lw6();
    public h9a k;
    public static final b l = new b();
    public static final int m = R$layout.picture3d_editor_frame_layout;
    public static final int n = R$layout.picture3d_editor_frame_layout_landscape;
    public static final Lazy<List<Integer>> q = LazyKt.lazy(a.INSTANCE);

    /* compiled from: PhotoEditorUIScheme.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<List<? extends Integer>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<java.lang.Integer>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends Integer> invoke() {
            return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.photo_editor_ui_framework), Integer.valueOf(R$id.left_safe_area), Integer.valueOf(R$id.right_safe_area), Integer.valueOf(R$id.right_masking), Integer.valueOf(R$id.title_bar_container), Integer.valueOf(R$id.toolbar_container), Integer.valueOf(R$id.default_preview_area), Integer.valueOf(R$id.compare_button)});
        }
    }

    /* compiled from: PhotoEditorUIScheme.kt */
    @SourceDebugExtension({"SMAP\nPhotoEditorUIScheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoEditorUIScheme.kt\ncom/oplus/gallery/pictureeditorpage/frame/PhotoEditorUIScheme$Companion\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,330:1\n337#2,10:331\n*S KotlinDebug\n*F\n+ 1 PhotoEditorUIScheme.kt\ncom/oplus/gallery/pictureeditorpage/frame/PhotoEditorUIScheme$Companion\n*L\n99#1:331,10\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b {

        /* compiled from: PhotoEditorUIScheme.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Throwable $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Throwable th) {
                super(0);
                this.$it = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return hb5.b(this.$it, new StringBuilder("error msg: "));
            }
        }

        @JvmStatic
        public static void a(View view) {
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    ((RelativeLayout.LayoutParams) layoutParams).addRule(2, R$id.title_bar_container);
                }
            }
        }

        @JvmStatic
        public static Rect b(View view) {
            View findViewById;
            try {
                Result.Companion companion = Result.Companion;
                if (view == null || (findViewById = view.findViewById(R$id.default_preview_area)) == null) {
                    return new Rect();
                }
                return new Rect(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                if (c == null) {
                    return new Rect();
                }
                kg8.u("PhotoEditorUIScheme", null, new a(c), 2);
                return new Rect();
            }
        }

        @JvmStatic
        public static boolean c(Context context) {
            BaseActivity baseActivity;
            Intrinsics.checkNotNullParameter(context, "context");
            if (context instanceof BaseActivity) {
                baseActivity = (BaseActivity) context;
            } else {
                baseActivity = null;
            }
            if (baseActivity != null) {
                return kw6.t(baseActivity.k());
            }
            return false;
        }
    }

    @JvmStatic
    public static final boolean a(Context context) {
        l.getClass();
        return b.c(context);
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return n;
        }
        return m;
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Pair pair;
        int i2;
        float f;
        boolean z;
        boolean z2;
        float f2;
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        int i3;
        boolean z3;
        int i4;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        lw6 lw6 = this.j;
        lw6.getClass();
        Intrinsics.checkNotNullParameter(pd6, "config");
        lw6.a(pd6);
        WindowSizeForm.a aVar = WindowSizeForm.Companion;
        AppUiResponder.b bVar = pd6.f8441a;
        aVar.getClass();
        WindowSizeForm a2 = WindowSizeForm.a.a(bVar);
        int i5 = 0;
        f9a f9a = null;
        int i6 = n;
        if (i == i6 || a2 == WindowSizeForm.STANDARD_PORTRAIT_MIDDLE) {
            Lazy lazy = kw6.f6492a;
            View view = this.c;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftEdge");
                view = null;
            }
            View view2 = this.d;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightEdge");
                view2 = null;
            }
            View view3 = this.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightMask");
                view3 = null;
            }
            pair = kw6.a(baseActivity, view, view2, view3, a2);
        } else {
            pair = new Pair(0, 0);
        }
        AppUiResponder.b bVar2 = pd6.f8441a;
        Lazy lazy2 = kw6.f6492a;
        Intrinsics.checkNotNullParameter(bVar2, "config");
        if (kw6.t(bVar2)) {
            i2 = ((Number) kw6.t.getValue()).intValue();
        } else {
            i2 = ((Number) kw6.r.getValue()).intValue();
        }
        WindowSizeForm windowSizeForm = WindowSizeForm.MICRO_SIZE;
        if (a2 == windowSizeForm) {
            i2 = kw6.k(bVar2);
        }
        BaseActivity baseActivity2 = this.f11386a;
        if (baseActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            baseActivity2 = null;
        }
        int i1 = baseActivity2.i1(false);
        int i7 = i2 + i1;
        View view4 = this.f;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBarContainer");
            view4 = null;
        }
        if (!(view4.getLayoutParams().height == i7 && view4.getPaddingBottom() == i1 && view4.getPaddingLeft() == ((Number) pair.getFirst()).intValue() && view4.getPaddingRight() == ((Number) pair.getSecond()).intValue())) {
            ViewGroup.LayoutParams layoutParams3 = view4.getLayoutParams();
            layoutParams3.height = i7;
            view4.setPadding(((Number) pair.getFirst()).intValue(), view4.getPaddingTop(), ((Number) pair.getSecond()).intValue(), i1);
            view4.setLayoutParams(layoutParams3);
        }
        if (a2 == windowSizeForm) {
            f = 0.9f;
        } else {
            f = 1.0f;
        }
        View view5 = this.g;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            view5 = null;
        }
        boolean z4 = true;
        if (view5.getScaleX() == f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            view5.setScaleX(f);
            view5.setScaleY(f);
            int i8 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i8 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f2 = 0.0f;
            } else {
                f2 = (((float) view5.getHeight()) * 0.100000024f) / 2.0f;
            }
            view5.setTranslationY(f2);
            View view6 = this.f;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBarContainer");
                view6 = null;
            }
            ViewGroup.LayoutParams layoutParams4 = view6.getLayoutParams();
            if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams4;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                if (i8 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    i4 = layoutParams.topMargin;
                } else {
                    i4 = 0;
                }
                layoutParams.setMargins(layoutParams.leftMargin, i4, layoutParams.rightMargin, layoutParams.bottomMargin);
            }
            View view7 = this.h;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preview");
                view7 = null;
            }
            ViewGroup.LayoutParams layoutParams5 = view7.getLayoutParams();
            if (layoutParams5 instanceof RelativeLayout.LayoutParams) {
                layoutParams2 = (RelativeLayout.LayoutParams) layoutParams5;
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 != null) {
                if (i8 != 0) {
                    z4 = false;
                }
                if (z4) {
                    i3 = 0;
                } else {
                    View view8 = this.g;
                    if (view8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
                        view8 = null;
                    }
                    i3 = (int) (((float) (-view8.getHeight())) * 0.100000024f);
                }
                layoutParams2.setMargins(layoutParams2.leftMargin, layoutParams2.topMargin, layoutParams2.rightMargin, i3);
            }
        }
        if (!pd6.b) {
            AppUiResponder.b bVar3 = pd6.f8441a;
            if (i == i6) {
                View view9 = this.f;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleBarContainer");
                    view9 = null;
                }
                int intValue = bVar3.b.f14056a.intValue() - view9.getLayoutParams().height;
                if (intValue >= ((Number) kw6.l.getValue()).intValue()) {
                    i5 = ((kw6.f() + (((intValue - (kw6.h() * 2)) - (kw6.f() * 11)) / 12)) * 2) + kw6.h();
                } else if (intValue >= kw6.m()) {
                    i5 = kw6.h();
                }
                o = i5;
                View view10 = this.g;
                if (view10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
                    view10 = null;
                }
                if (!(view10.getPaddingTop() == o && view10.getPaddingBottom() == o)) {
                    view10.setPadding(view10.getPaddingLeft(), o, view10.getPaddingRight(), o);
                }
            } else {
                if (bVar3.f14055a.f14056a.intValue() >= kw6.m()) {
                    i5 = kw6.h();
                }
                p = i5;
                View view11 = this.g;
                if (view11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
                    view11 = null;
                }
                if (!(view11.getPaddingLeft() == p && view11.getPaddingRight() == p)) {
                    view11.setPadding(p, view11.getPaddingTop(), p, view11.getPaddingBottom());
                }
            }
        }
        h9a h9a = this.k;
        if (h9a instanceof f9a) {
            f9a = (f9a) h9a;
        }
        if (f9a != null) {
            f9a.K();
        }
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final ViewGroup e() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final List<Integer> r() {
        l.getClass();
        return q.getValue();
    }
}
