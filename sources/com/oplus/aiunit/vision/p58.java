package com.oplus.aiunit.vision;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FragmentTransitionAnimation.kt */
@SourceDebugExtension({"SMAP\nFragmentTransitionAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentTransitionAnimation.kt\ncom/oplus/gallery/basebiz/uikit/fragment/transition/FragmentTransitionAnimation\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,232:1\n193#2,3:233\n*S KotlinDebug\n*F\n+ 1 FragmentTransitionAnimation.kt\ncom/oplus/gallery/basebiz/uikit/fragment/transition/FragmentTransitionAnimation\n*L\n159#1:233,3\n*E\n"})
/* loaded from: classes8.dex */
public abstract class p58 implements cae {

    /* renamed from: a  reason: collision with root package name */
    public final Fragment f8347a;
    public final View b;
    public float d;
    public float f;
    public boolean g;
    public final ArrayList c = new ArrayList();
    public final Rect e = new Rect();

    /* compiled from: FragmentTransitionAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ p58 f8348a;
        public final /* synthetic */ View b;

        public a(p58 p58, View view) {
            this.f8348a = p58;
            this.b = view;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            Rect rect;
            Intrinsics.checkNotNullParameter(outline, "outline");
            p58 p58 = this.f8348a;
            if (p58.e.isEmpty()) {
                View view2 = this.b;
                rect = new Rect(0, 0, view2.getWidth(), view2.getHeight());
            } else {
                rect = p58.e;
            }
            outline.setRoundRect(rect, p58.d);
        }
    }

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$postDelayed$runnable$1\n+ 2 FragmentTransitionAnimation.kt\ncom/oplus/gallery/basebiz/uikit/fragment/transition/FragmentTransitionAnimation\n*L\n1#1,432:1\n160#2,5:433\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ p58 f8349a;

        public b(p58 p58) {
            this.f8349a = p58;
        }

        @Override // java.lang.Runnable
        public final void run() {
            p58 p58 = this.f8349a;
            if (!p58.g) {
                p58.b.setTranslationZ(p58.f);
                p58.b.setOutlineProvider(null);
            }
        }
    }

    /* compiled from: FragmentTransitionAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ p58 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(p58 p58) {
            super(0);
            this.this$0 = p58;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onFragmentTransitionEnd: ");
            sb.append(this.this$0);
            sb.append(", ");
            sb.append(this.this$0.f);
            sb.append(" -> ");
            View view = this.this$0.b;
            sb.append(view != null ? Float.valueOf(view.getTranslationZ()) : null);
            return sb.toString();
        }
    }

    /* compiled from: FragmentTransitionAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ p58 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(p58 p58) {
            super(0);
            this.this$0 = p58;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onFragmentTransitionStart: ");
            sb.append(this.this$0);
            sb.append(", ");
            sb.append(this.this$0.f);
            sb.append(" -> ");
            View view = this.this$0.b;
            sb.append(view != null ? Float.valueOf(view.getTranslationZ()) : null);
            return sb.toString();
        }
    }

    public p58(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f8347a = fragment;
        this.b = fragment.getView();
        Intrinsics.checkNotNullExpressionValue(fragment.requireContext(), "requireContext(...)");
    }

    public final void a() {
        View view = this.b;
        if (view != null) {
            view.setOutlineProvider(new a(this, view));
            view.setClipToOutline(true);
        }
    }

    public abstract void b(AnimationSet animationSet, int i);

    public abstract void c();

    public final void d(float f) {
        boolean z;
        if (this.d == f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.d = f;
            a();
            View view = this.b;
            if (view != null) {
                view.invalidateOutline();
            }
        }
    }

    public final void e(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.e.set(rect);
        a();
        View view = this.b;
        if (view != null) {
            view.invalidateOutline();
        }
    }

    @Override // com.oplus.aiunit.vision.cae
    public void q0(Animation animation, int i) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        kg8.c("FragmentTransitionAnimation", 3, new c(this));
        View view = this.b;
        if (view != null) {
            view.postDelayed(new b(this), 100);
        }
    }

    @Override // com.oplus.aiunit.vision.cae
    public void t1(Animation animation, int i) {
        float f;
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = this.b;
        if (view != null) {
            f = view.getTranslationZ();
        } else {
            f = 0.0f;
        }
        this.f = f;
        if (view != null) {
            view.setTranslationZ((float) animation.getZAdjustment());
        }
        kg8.c("FragmentTransitionAnimation", 3, new d(this));
        a();
    }
}
