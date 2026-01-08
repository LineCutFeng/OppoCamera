package com.oplus.gallery.business_lib.ui.fragment;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kma;
import com.oplus.aiunit.vision.lma;
import com.oplus.aiunit.vision.lzj;
import com.oplus.aiunit.vision.zfm;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SidePaneAnimationController.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/fragment/SidePaneAnimationController;", "Lcom/oplus/aiunit/vision/kma;", "Lcom/oplus/aiunit/vision/lma;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SidePaneAnimationController implements kma, lma, DefaultLifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final LifecycleOwner f13705a;
    public final TimelineView b;
    public final fma c;
    public int d;
    public int e;

    public SidePaneAnimationController(BaseTimeNodeFragment baseTimeNodeFragment, TimelineView timelineView, fma fma) {
        Intrinsics.checkNotNullParameter(baseTimeNodeFragment, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(timelineView, "timelineView");
        Intrinsics.checkNotNullParameter(fma, "sidePaneAccessor");
        this.f13705a = baseTimeNodeFragment;
        this.b = timelineView;
        this.c = fma;
        this.e = hma.f(fma);
        baseTimeNodeFragment.getLifecycle().addObserver(this);
        fma.b(this);
        fma.i(this);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        int i;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (this.f13705a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && sidePaneState.isFlat()) {
            boolean h = this.c.h();
            TimelineView timelineView = this.b;
            if (!h || timelineView.a0) {
                if (!sidePaneState.isFlat()) {
                    this.d = timelineView.getWidth();
                } else {
                    boolean z = !sidePaneState.isOpen();
                    int width = timelineView.getWidth();
                    if (z) {
                        i = this.e;
                    } else {
                        i = 0;
                    }
                    this.d = width + i;
                }
                timelineView.setLayoutEnabled(false);
                int i2 = this.d;
                if (sidePaneState.isFlat() && sidePaneState.isOpen()) {
                    i2 -= this.e;
                }
                timelineView.n.c(new zfm(i2));
                StringBuilder sb = new StringBuilder("onSidePaneSlideStart. startAnim,viewWidth=");
                sb.append(i2);
                sb.append(",maxWidth=");
                d3c.a(sb, this.d, "SidePaneAnimationController", null);
                return;
            }
            int i3 = this.d;
            if (sidePaneState.isFlat() && sidePaneState.isOpen()) {
                i3 -= this.e;
            }
            timelineView.n.c(new zfm(i3));
            StringBuilder sb2 = new StringBuilder("onSidePaneSlideStart. interruptAnim,viewWidth=");
            sb2.append(i3);
            sb2.append(",maxWidth=");
            d3c.a(sb2, this.d, "SidePaneAnimationController", null);
        }
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        kg8.e("SidePaneAnimationController", "onSidePaneSlideEnd. finish state=" + sidePaneState + ' ', null);
        this.b.post(new lzj(this, 4));
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState2, "oldState");
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i) {
        this.e = i;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        this.f13705a.getLifecycle().removeObserver(this);
        fma fma = this.c;
        fma.j(this);
        fma.g(this);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }
}
