package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayRecommendedViewModel;
import com.oplus.aiunit.vision.uo3;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder;
import com.oplus.gallery.sharepage.sendbynearby.SendByNearbyShare;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class yo3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12640a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yo3(Object obj, int i) {
        this.f12640a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f12640a;
        Object obj = this.b;
        switch (i) {
            case 0:
                CloudPayRecommendedViewModel cloudPayRecommendedViewModel = ((CloudPayRecommendedPanelFragment) obj).l;
                cloudPayRecommendedViewModel.f1522a.setValue(new uo3.c());
                cloudPayRecommendedViewModel.y();
                return;
            case 1:
                Function0 function0 = (Function0) obj;
                Intrinsics.checkNotNullParameter(function0, "$listener");
                function0.invoke();
                return;
            case 2:
                CollageViewModel collageViewModel = (CollageViewModel) obj;
                Intrinsics.checkNotNullParameter(collageViewModel, "$collageViewModel");
                cd4 cd4 = (cd4) collageViewModel.o.getValue();
                cd4.getClass();
                kg8.c("CollagePopoutAnimationViewModel", 3, new dd4(cd4));
                cd4.f2732a.K().i(cd4.c.getValue().f2733a, true);
                return;
            case 3:
                ImageQualityEnhanceIntroductionDialogBuilder imageQualityEnhanceIntroductionDialogBuilder = (ImageQualityEnhanceIntroductionDialogBuilder) obj;
                int i2 = ImageQualityEnhanceIntroductionDialogBuilder.g;
                Intrinsics.checkNotNullParameter(imageQualityEnhanceIntroductionDialogBuilder, "this$0");
                if (!e8k.g()) {
                    Job job = imageQualityEnhanceIntroductionDialogBuilder.e;
                    AlertDialog alertDialog = null;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    ValueAnimator valueAnimator = imageQualityEnhanceIntroductionDialogBuilder.f;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    AlertDialog alertDialog2 = imageQualityEnhanceIntroductionDialogBuilder.c;
                    if (alertDialog2 != null) {
                        if (alertDialog2.isShowing()) {
                            alertDialog = alertDialog2;
                        }
                        if (alertDialog != null) {
                            alertDialog.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                SendByNearbyShare sendByNearbyShare = (SendByNearbyShare) obj;
                int i3 = SendByNearbyShare.o;
                Intrinsics.checkNotNullParameter(sendByNearbyShare, "this$0");
                sendByNearbyShare.b();
                return;
        }
    }
}
