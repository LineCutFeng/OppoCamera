package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.button.SingleButtonWrap;
import com.oplus.aisubsystem.sdk.common.tasks.impl.OnCanceledPendingResult;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class krk implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6445a;
    public final /* synthetic */ Object b;

    public /* synthetic */ krk(Object obj, int i) {
        this.f6445a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6445a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((SingleButtonWrap) obj).lambda$setSmallButtonLines$1();
                return;
            case 1:
                OnCanceledPendingResult.a((OnCanceledPendingResult) obj);
                return;
            case 2:
                jze.a((vye) obj);
                return;
            case 3:
                ViewGroup viewGroup = (ViewGroup) obj;
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = FilterSelector.t;
                Intrinsics.checkNotNullParameter(viewGroup, "$it");
                viewGroup.setVisibility(0);
                return;
            case 4:
                COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
                ((MosaicSection) obj).S0();
                return;
            case 5:
                ig6 ig6 = (ig6) obj;
                ig6.U = false;
                ig6.B.zoomStart();
                return;
            default:
                TimelineTabFragment timelineTabFragment = (TimelineTabFragment) obj;
                int i2 = TimelineTabFragment.W1;
                Intrinsics.checkNotNullParameter(timelineTabFragment, "this$0");
                timelineTabFragment.V4();
                return;
        }
    }
}
