package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class rpg implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9567a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rpg(Object obj, int i) {
        this.f9567a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f9567a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhotoPlaybackOverlay photoPlaybackOverlay = (PhotoPlaybackOverlay) obj2;
                ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(photoPlaybackOverlay, "this$0");
                qch value = photoPlaybackOverlay.h.h.getValue();
                if (value != null) {
                    photoPlaybackOverlay.j(value, false);
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                PhotoPageManagementViewModel.PageTransitionState pageTransitionState = (PhotoPageManagementViewModel.PageTransitionState) obj;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                Intrinsics.checkNotNullParameter(pageTransitionState, "it");
                kg8.c("PhotoFuncViewModel", 3, new etf(pageTransitionState));
                cVar.j();
                return;
        }
    }
}
