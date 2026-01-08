package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import com.oplus.gallery.photo_page.ui.section.playback.uicontroller.PlaybackDefaultUIController;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.settingpage.UserAgreementActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class zaf implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12910a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zaf(Object obj, int i) {
        this.f12910a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        boolean z2 = false;
        int i = this.f12910a;
        Object obj = this.b;
        switch (i) {
            case 0:
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = (PhotoCastingDeviceListDialog) obj;
                PathInterpolator pathInterpolator = PhotoCastingDeviceListDialog.A;
                Intrinsics.checkNotNullParameter(photoCastingDeviceListDialog, "this$0");
                photoCastingDeviceListDialog.i(PhotoCastingDeviceListDialog.a.USER_RETRY);
                return;
            case 1:
                PhotoOliveSection photoOliveSection = (PhotoOliveSection) obj;
                Intrinsics.checkNotNullParameter(photoOliveSection, "this$0");
                PhotoMenuControlViewModel.v(photoOliveSection.D().L(), R$id.action_transform_to_sdr, false, null, 6);
                COUISnackBar cOUISnackBar = photoOliveSection.h;
                if (cOUISnackBar != null) {
                    cOUISnackBar.dismiss();
                    return;
                }
                return;
            case 2:
                PlaybackDefaultUIController playbackDefaultUIController = (PlaybackDefaultUIController) obj;
                Intrinsics.checkNotNullParameter(playbackDefaultUIController, "this$0");
                if (playbackDefaultUIController.m()) {
                    playbackDefaultUIController.j().pause();
                    return;
                }
                PhotoItemViewData f = e7j.f(playbackDefaultUIController.k().H());
                if (f == null || !(!f.m())) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    playbackDefaultUIController.j().play();
                    return;
                }
                vch vch = playbackDefaultUIController.o;
                if (vch != null && !vch.f) {
                    z2 = true;
                }
                if (z2) {
                    kg8.i("PlaybackDefaultUIController", lch.INSTANCE, 2);
                    return;
                }
                Context x = playbackDefaultUIController.x();
                if (x != null) {
                    vch vch2 = new vch(x, playbackDefaultUIController.k());
                    playbackDefaultUIController.o = vch2;
                    vch2.c = new mch(playbackDefaultUIController);
                    vch2.a();
                    return;
                }
                return;
            default:
                UserAgreementActivity userAgreementActivity = (UserAgreementActivity) obj;
                int i2 = UserAgreementActivity.D;
                Intrinsics.checkNotNullParameter(userAgreementActivity, "this$0");
                userAgreementActivity.a0();
                return;
        }
    }
}
