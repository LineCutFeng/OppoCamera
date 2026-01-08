package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout;
import com.oplus.gallery.pictureeditorpage.app.groupphoto.ui.GroupPhotoGuideDialogBuilder;
import com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class plk implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8558a;
    public final /* synthetic */ Object b;

    public /* synthetic */ plk(Object obj, int i) {
        this.f8558a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog alertDialog;
        int i = this.f8558a;
        Object obj = this.b;
        switch (i) {
            case 0:
                SidePaneFragment sidePaneFragment = (SidePaneFragment) obj;
                int i2 = SidePaneFragment.X0;
                Intrinsics.checkNotNullParameter(sidePaneFragment, "this$0");
                SidePaneLayout sidePaneLayout = sidePaneFragment.L0;
                if (sidePaneLayout != null && !sidePaneLayout.getIsInEditState()) {
                    if (sidePaneLayout.isDrawerOpening()) {
                        sidePaneLayout.close();
                        return;
                    } else {
                        sidePaneLayout.open();
                        return;
                    }
                } else {
                    return;
                }
            case 1:
                GroupPhotoGuideDialogBuilder groupPhotoGuideDialogBuilder = (GroupPhotoGuideDialogBuilder) obj;
                int i3 = GroupPhotoGuideDialogBuilder.d;
                Intrinsics.checkNotNullParameter(groupPhotoGuideDialogBuilder, "this$0");
                if (!e8k.g() && (alertDialog = groupPhotoGuideDialogBuilder.c) != null) {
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
                SetAsWallpaperActivity.f.a((SetAsWallpaperActivity) obj, view);
                return;
        }
    }
}
