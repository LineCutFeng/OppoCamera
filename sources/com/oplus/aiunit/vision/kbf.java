package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.oplus.gallery.basebiz.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoCastingOverlay.kt */
/* loaded from: classes9.dex */
public final class kbf implements kxg {

    /* renamed from: a  reason: collision with root package name */
    public final View f6253a;
    public final Function1<? super Integer, Unit> b;
    public final Function1<? super Integer, Unit> c;
    public boolean d;
    public final Lazy e = LazyKt.lazy(new jbf(this));
    public final Lazy f = LazyKt.lazy(new ibf(this));
    public final Lazy g = LazyKt.lazy(new hbf(this));
    public Function0<Integer> h;
    public boolean i;
    public boolean j;

    public kbf(View view, pbf pbf, qbf qbf) {
        Intrinsics.checkNotNullParameter(view, "containerView");
        Intrinsics.checkNotNullParameter(pbf, "onItemClick");
        Intrinsics.checkNotNullParameter(qbf, "onItemDestroy");
        this.f6253a = view;
        this.b = pbf;
        this.c = qbf;
    }

    public final void a(boolean z) {
        int i;
        if (z != this.j) {
            this.j = z;
            Lazy lazy = this.f;
            if (z) {
                boolean z2 = this.d;
                Lazy lazy2 = this.g;
                if (!z2) {
                    ((ViewStub) this.e.getValue()).inflate();
                    this.d = true;
                    boolean e = bq4.e("is_tablet", false, 6);
                    COUIEmptyStateView cOUIEmptyStateView = (COUIEmptyStateView) lazy2.getValue();
                    if (e) {
                        i = R$string.picture3d_dlan_play_tablet_tips2;
                    } else {
                        i = R$string.picture3d_dlan_play_tips2;
                    }
                    cOUIEmptyStateView.setSubtitle(i);
                }
                ((COUIEmptyStateView) lazy2.getValue()).setOnClickListener(new gbf(this, 0));
                ((View) lazy.getValue()).setVisibility(0);
            } else if (this.d) {
                ((View) lazy.getValue()).setVisibility(8);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void c(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View view = this.f6253a;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent;
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void d(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View view = this.f6253a;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent;
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void e(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "slotTransform");
    }

    public final String toString() {
        Integer num;
        StringBuilder sb = new StringBuilder("PhotoCastingOverlay(hashCode=");
        sb.append(hashCode());
        sb.append(", isCastingOverlayInflated=");
        sb.append(this.d);
        sb.append(", slot=");
        Function0<Integer> function0 = this.h;
        if (function0 != null) {
            num = function0.invoke();
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", isVideo=");
        sb.append(this.i);
        sb.append(", isVideoCouldBeCasting=");
        return lg2.c(sb, this.j, ')');
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void b() {
    }
}
