package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionUIController;
import com.oplus.gallery.videoeditorpage.video.business.transition.b;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleParse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class qng implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9074a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qng(Object obj, int i) {
        this.f9074a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        int i = this.f9074a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhotoPagerSection photoPagerSection = (PhotoPagerSection) obj2;
                PhotoPageManagementViewModel.PageTransitionState pageTransitionState = (PhotoPageManagementViewModel.PageTransitionState) obj;
                PathInterpolator pathInterpolator = PhotoPagerSection.X;
                Intrinsics.checkNotNullParameter(photoPagerSection, "this$0");
                Intrinsics.checkNotNullParameter(pageTransitionState, "pageTransitionState");
                if (pageTransitionState.isExiting()) {
                    kg8.c("PhotoPagerSection", 3, uog.INSTANCE);
                    photoPagerSection.g0(rog.INSTANCE);
                }
                if (pageTransitionState == PhotoPageManagementViewModel.PageTransitionState.PRESENTED) {
                    z = true;
                } else {
                    z = false;
                }
                PhotoPagerSection.M0(photoPagerSection, PhotoPagerSection.TriggerSceneType.PAGE_TRANSITION_STATE_CHANGE, z, false, 54);
                return;
            case 1:
                int i2 = b.A;
                EditorTransitionUIController editorTransitionUIController = (EditorTransitionUIController) ((b) obj2).f3646a;
                editorTransitionUIController.getClass();
                editorTransitionUIController.m.runOnUiThread(new cl2(7, editorTransitionUIController, (List) obj));
                return;
            default:
                ((BaseProtocolTokenHandleParse) obj2).lambda$handle$2((String) obj);
                return;
        }
    }
}
