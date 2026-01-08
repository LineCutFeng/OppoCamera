package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.statement.COUIIndividualStatementDialog;
import com.oplus.gallery.settingpage.PrivacyPolicyActivity;
import com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class mk2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7210a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mk2(Object obj, int i) {
        this.f7210a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f7210a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIIndividualStatementDialog.initView$lambda$8((COUIIndividualStatementDialog) obj, view);
                return;
            case 1:
                PrivacyPolicyActivity privacyPolicyActivity = (PrivacyPolicyActivity) obj;
                int i2 = PrivacyPolicyActivity.D;
                Intrinsics.checkNotNullParameter(privacyPolicyActivity, "this$0");
                privacyPolicyActivity.a0();
                return;
            default:
                BaseSharedAlbumTabListFragment baseSharedAlbumTabListFragment = (BaseSharedAlbumTabListFragment) obj;
                int i3 = BaseSharedAlbumTabListFragment.T;
                Intrinsics.checkNotNullParameter(baseSharedAlbumTabListFragment, "this$0");
                if (bc3.a()) {
                    baseSharedAlbumTabListFragment.S2(104);
                    return;
                }
                return;
        }
    }
}
