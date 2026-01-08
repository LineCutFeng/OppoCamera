package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BottomTabMainSelectReplaceAnimator.kt */
@SourceDebugExtension({"SMAP\nBottomTabMainSelectReplaceAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomTabMainSelectReplaceAnimator.kt\ncom/coloros/gallery3d/app/anim/BottomTabMainSelectReplaceAnimator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,218:1\n1855#2,2:219\n1855#2,2:223\n262#3,2:221\n262#3,2:225\n*S KotlinDebug\n*F\n+ 1 BottomTabMainSelectReplaceAnimator.kt\ncom/coloros/gallery3d/app/anim/BottomTabMainSelectReplaceAnimator\n*L\n198#1:219,2\n203#1:223,2\n202#1:221,2\n210#1:225,2\n*E\n"})
/* loaded from: classes5.dex */
public final class oc2 {

    /* renamed from: a  reason: collision with root package name */
    public final View f7979a;
    public final View b;
    public final ViewGroup c;
    public boolean d;
    public boolean e;
    public final Lazy f = LazyKt.lazy(new lc2(this));
    public Function0<Unit> g;
    public final ValueAnimator h;
    public final ValueAnimator i;
    public List<BlurButtonWrapperView> j;
    public t4a k;

    public oc2(ViewGroup viewGroup, LinearLayout linearLayout, BottomNavigationView bottomNavigationView) {
        Intrinsics.checkNotNullParameter(linearLayout, "bottomButtonsContainer");
        Intrinsics.checkNotNullParameter(bottomNavigationView, "bottomMenuBar");
        Intrinsics.checkNotNullParameter(viewGroup, "bottomMenuBarContainer");
        this.f7979a = linearLayout;
        this.b = bottomNavigationView;
        this.c = viewGroup;
        ValueAnimator g = s3c.g();
        g.addUpdateListener(new jc2(this, 0));
        this.h = g;
        ValueAnimator f = s3c.f();
        f.addUpdateListener(new kc2(this, 0));
        this.i = f;
    }

    public final boolean a() {
        boolean z;
        boolean z2;
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator.isStarted() || valueAnimator.isRunning()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ValueAnimator valueAnimator2 = this.i;
            if (valueAnimator2.isStarted() || valueAnimator2.isRunning()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }

    public final void b(boolean z) {
        int i;
        int i2;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.f7979a.setVisibility(i);
        List<BlurButtonWrapperView> list = this.j;
        if (list != null) {
            for (BlurButtonWrapperView blurButtonWrapperView : list) {
                t4a t4a = this.k;
                if (t4a != null) {
                    t4a.a(blurButtonWrapperView, z);
                }
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                blurButtonWrapperView.setVisibility(i2);
            }
        }
    }

    public final void c(boolean z) {
        int i;
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.c.setVisibility(i);
        if (!z) {
            i2 = 4;
        }
        this.b.setVisibility(i2);
    }

    public final void d(float f) {
        List<BlurButtonWrapperView> list = this.j;
        if (list != null) {
            for (BlurButtonWrapperView blurButtonWrapperView : list) {
                blurButtonWrapperView.a(f, this.e);
            }
        }
    }

    public final void e(float f) {
        View view = (View) this.f.getValue();
        if (view != null) {
            nln.e(view, f, true);
        }
        this.b.setAlpha(f);
    }
}
