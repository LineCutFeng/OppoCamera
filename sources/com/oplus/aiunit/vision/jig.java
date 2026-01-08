package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class jig implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ nig f5910a;

    public /* synthetic */ jig(nig nig) {
        this.f5910a = nig;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        PhotoPageManagementViewModel.PageTransitionState pageTransitionState = (PhotoPageManagementViewModel.PageTransitionState) obj;
        nig nig = this.f5910a;
        Intrinsics.checkNotNullParameter(nig, "this$0");
        Intrinsics.checkNotNullParameter(pageTransitionState, "pageTransitionState");
        if (nig.i().a()) {
            qi8.b("PhotoOutputChannelsViewModel.photoPageTransitionStateObserver", new oig(nig, pageTransitionState));
        }
    }
}
