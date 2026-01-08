package com.oplus.gallery.basebiz.sidepane;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.epe;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kma;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ISidePaneWithViewStateAdjust.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/basebiz/sidepane/PageLayoutDisabledAdjust;", "Lcom/oplus/gallery/basebiz/sidepane/ISidePaneWithViewStateAdjust;", "Lcom/oplus/aiunit/vision/kma;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nISidePaneWithViewStateAdjust.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ISidePaneWithViewStateAdjust.kt\ncom/oplus/gallery/basebiz/sidepane/PageLayoutDisabledAdjust\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,359:1\n260#2:360\n260#2:361\n*S KotlinDebug\n*F\n+ 1 ISidePaneWithViewStateAdjust.kt\ncom/oplus/gallery/basebiz/sidepane/PageLayoutDisabledAdjust\n*L\n195#1:360\n223#1:361\n*E\n"})
/* loaded from: classes8.dex */
public final class PageLayoutDisabledAdjust implements ISidePaneWithViewStateAdjust, kma {

    /* renamed from: a  reason: collision with root package name */
    public final LifecycleOwner f13471a;
    public final fma b;
    public final Function0<Long> c;
    public final String d;
    public View e;
    public int f;
    public boolean g;
    public final Lazy h = LazyKt.lazy(new epe(this));

    public PageLayoutDisabledAdjust(BaseFragment baseFragment, fma fma, Function0 function0) {
        Intrinsics.checkNotNullParameter(baseFragment, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fma, "sidePaneAccessor");
        Intrinsics.checkNotNullParameter(function0, "onGetEnableDelayTime");
        this.f13471a = baseFragment;
        this.b = fma;
        this.c = function0;
        this.d = "PageLayoutDisabledAdjust#".concat(baseFragment.getClass().getSimpleName());
        baseFragment.getLifecycle().addObserver(this);
        fma.b(this);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        View view;
        View view2;
        boolean z;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        View view3 = this.e;
        if (view3 != null) {
            view3.removeCallbacks((Runnable) this.h.getValue());
        }
        if (!this.g && (view2 = this.e) != null) {
            this.f = view2.getVisibility();
            StringBuilder sb = new StringBuilder("onSidePaneSlideStart isVisible=");
            if (view2.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(" isResumed=");
            sb.append(b());
            kg8.e(this.d, sb.toString(), null);
        }
        if (sidePaneState.isFlat() && !b() && !this.g && (view = this.e) != null) {
            view.setVisibility(8);
        }
        this.g = true;
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (b()) {
            c();
            return;
        }
        long longValue = this.c.invoke().longValue();
        if (longValue <= 0) {
            c();
            return;
        }
        View view = this.e;
        if (view != null) {
            view.postDelayed((Runnable) this.h.getValue(), longValue);
        }
    }

    public final boolean b() {
        return this.f13471a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
    }

    public final void c() {
        boolean z;
        View view = this.e;
        if (view != null) {
            view.setVisibility(this.f);
            StringBuilder sb = new StringBuilder("onSidePaneSlideEnd isVisible=");
            if (view.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            kg8.e(this.d, sb.toString(), null);
        }
        this.g = false;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        this.f13471a.getLifecycle().removeObserver(this);
        this.b.j(this);
        this.e = null;
    }

    @Override // com.oplus.gallery.basebiz.sidepane.ISidePaneWithViewStateAdjust
    public final void v(View view) {
        Intrinsics.checkNotNullParameter(view, "contentView");
        view.post(new bl3(2, this, view));
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }
}
