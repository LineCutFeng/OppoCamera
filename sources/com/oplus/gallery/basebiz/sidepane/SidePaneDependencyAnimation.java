package com.oplus.gallery.basebiz.sidepane;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.ilk;
import com.oplus.aiunit.vision.ima;
import com.oplus.aiunit.vision.mlk;
import com.oplus.aiunit.vision.nlk;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ISidePaneAnimation.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/basebiz/sidepane/SidePaneDependencyAnimation;", "Lcom/oplus/aiunit/vision/ima;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SidePaneDependencyAnimation implements ima, DefaultLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final View f13472a;
    public final View b;
    public final View c;
    public ilk d = ilk.h;
    public boolean e;
    public int f;

    /* compiled from: ISidePaneAnimation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<View, Unit> {
        final /* synthetic */ int $currentWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(1);
            this.$currentWidth = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            invoke(view);
            return Unit.INSTANCE;
        }

        public final void invoke(View view) {
            ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.width = this.$currentWidth;
            }
        }
    }

    public SidePaneDependencyAnimation(View view, RecyclerView recyclerView, View view2) {
        Intrinsics.checkNotNullParameter(view, "targetRootView");
        Intrinsics.checkNotNullParameter(recyclerView, "dependedView");
        this.f13472a = view;
        this.b = recyclerView;
        this.c = view2;
        this.f = recyclerView.getWidth();
    }

    public static void e(View view, View view2, Function1 function1) {
        ViewGroup viewGroup;
        if (view2 != null && view != null && !Intrinsics.areEqual(view, view2)) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null && !Intrinsics.areEqual(viewGroup, view2)) {
                if (function1 != null) {
                    function1.invoke(viewGroup);
                }
                e(viewGroup, view2, function1);
            } else if (function1 != null) {
                function1.invoke(view2);
            }
        } else if (function1 != null) {
            function1.invoke(view2);
        }
    }

    @Override // com.oplus.aiunit.vision.ima
    public final void b(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (this.e) {
            this.e = false;
            mlk mlk = mlk.INSTANCE;
            View view = this.c;
            View view2 = this.f13472a;
            e(view, view2, mlk);
            view2.requestLayout();
        }
    }

    @Override // com.oplus.aiunit.vision.ima
    public final boolean c(ilk ilk) {
        int i;
        Intrinsics.checkNotNullParameter(ilk, "config");
        if (!this.e) {
            nlk nlk = nlk.INSTANCE;
            View view = this.c;
            View view2 = this.f13472a;
            e(view, view2, nlk);
            view2.requestLayout();
            int width = this.b.getWidth();
            if (ilk.g.isOpen()) {
                i = 0;
            } else {
                i = ilk.e;
            }
            this.f = width + i;
        }
        this.e = true;
        this.d = ilk;
        return true;
    }

    @Override // com.oplus.aiunit.vision.ima
    public final void d(SidePaneState sidePaneState, float f) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (this.e) {
            e(this.c, this.f13472a, new a(this.f + ((int) (f * ((float) (-this.d.e))))));
        }
    }
}
