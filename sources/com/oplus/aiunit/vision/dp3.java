package com.oplus.aiunit.vision;

import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayResultPanelFragment;
import com.oplus.aiunit.vision.v53;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCapsuleStateView;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairIntroductionBuilder;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneVM;
import com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoCustomTrimTouchView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class dp3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3370a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dp3(Object obj, int i) {
        this.f3370a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        v53.a aVar;
        AlertDialog alertDialog;
        int i = this.f3370a;
        ImageView imageView = null;
        AlertDialog alertDialog2 = null;
        ImageView imageView2 = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                int i2 = CloudPayResultPanelFragment.q;
                ((CloudPayResultPanelFragment) obj).dismiss();
                return;
            case 1:
                v53 v53 = (v53) obj;
                PathInterpolator pathInterpolator = v53.D;
                Intrinsics.checkNotNullParameter(v53, "this$0");
                if (!rmn.b(v53.h()) && (aVar = v53.u) != null) {
                    aVar.b(v53.B);
                    return;
                }
                return;
            case 2:
                AIBestTakeSection aIBestTakeSection = (AIBestTakeSection) obj;
                doj doj = AIBestTakeSection.l0;
                Intrinsics.checkNotNullParameter(aIBestTakeSection, "this$0");
                AIBestTakeCapsuleStateView aIBestTakeCapsuleStateView = aIBestTakeSection.H;
                if (aIBestTakeCapsuleStateView != null) {
                    aIBestTakeCapsuleStateView.d();
                }
                han.e(aIBestTakeSection.j, "AIBestTakeVM/CancelAIBestTake", new Object[0]);
                return;
            case 3:
                AIRepairIntroductionBuilder aIRepairIntroductionBuilder = (AIRepairIntroductionBuilder) obj;
                int i3 = AIRepairIntroductionBuilder.f;
                Intrinsics.checkNotNullParameter(aIRepairIntroductionBuilder, "this$0");
                if (!e8k.g() && (alertDialog = aIRepairIntroductionBuilder.d) != null) {
                    if (alertDialog.isShowing()) {
                        alertDialog2 = alertDialog;
                    }
                    if (alertDialog2 != null) {
                        alertDialog2.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                EditorRingtoneUIController editorRingtoneUIController = (EditorRingtoneUIController) obj;
                Intrinsics.checkNotNullParameter(editorRingtoneUIController, "this$0");
                EditorRingtoneVM o0 = editorRingtoneUIController.o0();
                ipa ipa = ((spa) o0.f15787a.t().getVideoTrackList().get(0)).s().get(0);
                ipa.V0(0, true);
                ipa.V0(o0.A(), false);
                kg8.c("EditorRingtoneUIController", 3, new bq6(editorRingtoneUIController));
                if (editorRingtoneUIController.o0().f15787a.J()) {
                    editorRingtoneUIController.o0().f15787a.o();
                    ImageView imageView3 = editorRingtoneUIController.y;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("playButton");
                    } else {
                        imageView2 = imageView3;
                    }
                    imageView2.setSelected(false);
                    return;
                }
                if (editorRingtoneUIController.o0().j || editorRingtoneUIController.o0().f15787a.s() > editorRingtoneUIController.r0() - ((long) 100)) {
                    GalleryVideoCustomTrimTouchView galleryVideoCustomTrimTouchView = editorRingtoneUIController.x;
                    if (galleryVideoCustomTrimTouchView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                        galleryVideoCustomTrimTouchView = null;
                    }
                    float leftBorderPosPercent = galleryVideoCustomTrimTouchView.getLeftBorderPosPercent();
                    galleryVideoCustomTrimTouchView.getRightBorderPosPercent();
                    if (galleryVideoCustomTrimTouchView.a0 && galleryVideoCustomTrimTouchView.m == 1) {
                        leftBorderPosPercent = galleryVideoCustomTrimTouchView.l;
                    }
                    editorRingtoneUIController.D = leftBorderPosPercent;
                    editorRingtoneUIController.o0().j = false;
                }
                editorRingtoneUIController.o0().f15787a.m0(editorRingtoneUIController.p0(), editorRingtoneUIController.r0() * 1000);
                ImageView imageView4 = editorRingtoneUIController.y;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playButton");
                } else {
                    imageView = imageView4;
                }
                imageView.setSelected(true);
                return;
        }
    }
}
