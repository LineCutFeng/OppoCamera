package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.EliminateIntroductionBuilder;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class d17 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3079a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d17(Object obj, int i) {
        this.f3079a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog alertDialog;
        int i = this.f3079a;
        Object obj = this.b;
        switch (i) {
            case 0:
                EliminateIntroductionBuilder eliminateIntroductionBuilder = (EliminateIntroductionBuilder) obj;
                int i2 = EliminateIntroductionBuilder.i;
                Intrinsics.checkNotNullParameter(eliminateIntroductionBuilder, "this$0");
                if (!e8k.g() && (alertDialog = eliminateIntroductionBuilder.c) != null) {
                    if (!alertDialog.isShowing()) {
                        alertDialog = null;
                    }
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment sharedAlbumSettingPreferenceFragment = (SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment) obj;
                int i3 = SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment.i;
                Intrinsics.checkNotNullParameter(sharedAlbumSettingPreferenceFragment, "this$0");
                FragmentActivity activity = sharedAlbumSettingPreferenceFragment.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
        }
    }
}
