package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class qpg implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9097a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qpg(Object obj, int i) {
        this.f9097a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f9097a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhotoPlaybackOverlay photoPlaybackOverlay = (PhotoPlaybackOverlay) obj2;
                PhotoPageManagementViewModel.PageTransitionState pageTransitionState = (PhotoPageManagementViewModel.PageTransitionState) obj;
                Intrinsics.checkNotNullParameter(photoPlaybackOverlay, "this$0");
                Intrinsics.checkNotNullParameter(pageTransitionState, "transitionState");
                int i2 = PhotoPlaybackOverlay.a.f14468a[pageTransitionState.ordinal()];
                if (i2 == 1) {
                    photoPlaybackOverlay.f();
                    return;
                } else if (i2 != 2) {
                    kg8.A("PhotoPlaybackOverlay", "[transitionStateObserver] not deal with other transition state");
                    return;
                } else {
                    photoPlaybackOverlay.f();
                    return;
                }
            default:
                c cVar = (c) obj2;
                int intValue = ((Integer) obj).intValue();
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                kg8.c("PhotoFuncViewModel", 3, new ftf(intValue));
                cVar.j();
                return;
        }
    }
}
