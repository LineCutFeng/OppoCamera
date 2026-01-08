package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import com.oplus.gallery.photo_page.viewmodel.cloudsync.PlayerStateOnNetwork;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import com.oplus.gallery.timelinepage.TimelineTabFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class tpg implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10460a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tpg(Object obj, int i) {
        this.f10460a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String str;
        int i;
        int i2 = this.f10460a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                PhotoPlaybackOverlay photoPlaybackOverlay = (PhotoPlaybackOverlay) obj2;
                PlayerStateOnNetwork playerStateOnNetwork = (PlayerStateOnNetwork) obj;
                Intrinsics.checkNotNullParameter(photoPlaybackOverlay, "this$0");
                String str2 = photoPlaybackOverlay.r;
                PhotoItemViewData f = e7j.f(photoPlaybackOverlay.f14467a.B0().H());
                if (f != null) {
                    str = f.c;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str2, str)) {
                    kg8.i("PhotoPlaybackOverlay", new PhotoPlaybackOverlay.d(photoPlaybackOverlay), 2);
                    return;
                }
                kg8.i("PhotoPlaybackOverlay", new PhotoPlaybackOverlay.e(playerStateOnNetwork, photoPlaybackOverlay), 2);
                if (playerStateOnNetwork == null) {
                    i = -1;
                } else {
                    i = PhotoPlaybackOverlay.a.b[playerStateOnNetwork.ordinal()];
                }
                if (i == 1) {
                    photoPlaybackOverlay.h(false);
                    photoPlaybackOverlay.i(true);
                    return;
                } else if (i != 2) {
                    vch vch = photoPlaybackOverlay.e;
                    if (vch != null) {
                        vch.b();
                        return;
                    }
                    return;
                } else {
                    vch vch2 = photoPlaybackOverlay.e;
                    if (vch2 != null) {
                        vch2.b();
                    }
                    photoPlaybackOverlay.h(false);
                    photoPlaybackOverlay.i(true);
                    if (photoPlaybackOverlay.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                        kim.g(R$string.common_network_disconnected);
                        return;
                    }
                    return;
                }
            case 1:
                c cVar = (c) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                if (cVar.c.P().i().a()) {
                    kg8.c("PhotoFuncViewModel", 3, new atf(booleanValue));
                    cVar.p();
                    return;
                }
                return;
            default:
                TimelineTabFragment timelineTabFragment = (TimelineTabFragment) obj2;
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                int i3 = TimelineTabFragment.W1;
                Intrinsics.checkNotNullParameter(timelineTabFragment, "this$0");
                if (timelineTabFragment.P4()) {
                    kg8.b("TimelineTabFragment", 3, "switchOrder. Picked presentation no need header skip.");
                } else {
                    timelineTabFragment.Y4(booleanValue2);
                }
                timelineTabFragment.P3().k();
                return;
        }
    }
}
