package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$string;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class mak extends Lambda implements Function1<ukk, Unit> {
    final /* synthetic */ BaseActivity $activity;
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mak(ShareViewBinding shareViewBinding, BaseActivity baseActivity) {
        super(1);
        this.this$0 = shareViewBinding;
        this.$activity = baseActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ukk ukk) {
        invoke(ukk);
        return Unit.INSTANCE;
    }

    public final void invoke(ukk ukk) {
        View inflate;
        ShareViewBinding shareViewBinding = this.this$0;
        BaseActivity baseActivity = this.$activity;
        boolean z = ukk.f10844a;
        ViewStub viewStub = (ViewStub) shareViewBinding.f15482a.findViewById(R$id.share_tip_stub);
        if (viewStub != null && (inflate = viewStub.inflate()) != null) {
            shareViewBinding.d0 = (ConstraintLayout) inflate.findViewById(R$id.share_delete_tip_layout);
            COUICheckBox cOUICheckBox = (COUICheckBox) inflate.findViewById(R$id.checkbox);
            ConstraintLayout constraintLayout = shareViewBinding.d0;
            int i = 2;
            if (constraintLayout != null) {
                constraintLayout.setOnClickListener(new whc(2, cOUICheckBox, shareViewBinding));
            }
            if (cOUICheckBox != null) {
                if (!z) {
                    i = 0;
                }
                cOUICheckBox.setState(i);
            }
            if (!ukk.b && !shareViewBinding.d(baseActivity)) {
                COUIToolTips cOUIToolTips = new COUIToolTips(baseActivity);
                cOUIToolTips.setDismissOnTouchOutside(false);
                cOUIToolTips.setContent(inflate.getResources().getString(R$string.share_page_delete_photos_find_tip));
                shareViewBinding.e0 = cOUIToolTips;
                ConstraintLayout constraintLayout2 = shareViewBinding.d0;
                if (constraintLayout2 != null) {
                    constraintLayout2.postDelayed(shareViewBinding.f0, 500);
                }
            }
        }
    }
}
