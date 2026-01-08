package com.oplus.aiunit.vision;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.aiunit.vision.jyh;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.support.dmp.aiask.AIAskContainer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class im2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5548a;
    public final /* synthetic */ Object b;

    public /* synthetic */ im2(Object obj, int i) {
        this.f5548a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f5548a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIUserStatementDialog.initMINIView$lambda$23$lambda$22((COUIUserStatementDialog) obj, view);
                return;
            case 1:
                PhotoGoogleLensSection photoGoogleLensSection = (PhotoGoogleLensSection) obj;
                Intrinsics.checkNotNullParameter(photoGoogleLensSection, "this$0");
                if (!e8k.g()) {
                    PhotoMenuControlViewModel.v(photoGoogleLensSection.D().L(), R$id.action_lens, false, null, 6);
                    return;
                }
                return;
            case 2:
                jyh.d.a((byh) obj, view);
                return;
            case 3:
                SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment = (SharedAlbumAccountInviteFragment) obj;
                int i2 = SharedAlbumAccountInviteFragment.q0;
                Intrinsics.checkNotNullParameter(sharedAlbumAccountInviteFragment, "this$0");
                Intrinsics.checkNotNullParameter(TrackHelper.KEY_CANCEL, "button");
                tt0.h("2006021007", new jhk(TrackHelper.KEY_CANCEL, null, null));
                sharedAlbumAccountInviteFragment.E3();
                FragmentActivity activity = sharedAlbumAccountInviteFragment.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
            default:
                AIAskContainer.a((AIAskContainer) obj);
                return;
        }
    }
}
