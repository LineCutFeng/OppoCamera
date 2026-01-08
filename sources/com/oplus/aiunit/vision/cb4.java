package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeIntroductionDialogBuilder;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class cb4 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2703a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cb4(Object obj, int i) {
        this.f2703a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f2703a;
        Object obj = this.b;
        switch (i) {
            case 0:
                pb4 pb4 = (pb4) obj;
                Intrinsics.checkNotNullParameter(pb4, "$viewModel");
                kg8.i("CollageLivePhotoToolViewBinder", mb4.INSTANCE, 2);
                pb4.getClass();
                kg8.i("CollageLivePhotoToolViewModel", sb4.INSTANCE, 2);
                CollageViewModel collageViewModel = pb4.f8410a;
                collageViewModel.U();
                collageViewModel.D.d(new bi4(0));
                collageViewModel.O();
                collageViewModel.T(PlaybackState.Resume);
                return;
            case 1:
                AIBestTakeIntroductionDialogBuilder aIBestTakeIntroductionDialogBuilder = (AIBestTakeIntroductionDialogBuilder) obj;
                int i2 = AIBestTakeIntroductionDialogBuilder.e;
                Intrinsics.checkNotNullParameter(aIBestTakeIntroductionDialogBuilder, "this$0");
                aIBestTakeIntroductionDialogBuilder.b.invoke();
                AlertDialog alertDialog = aIBestTakeIntroductionDialogBuilder.d;
                if (alertDialog != null) {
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
                SharedAlbumTimelineFragment sharedAlbumTimelineFragment = (SharedAlbumTimelineFragment) obj;
                int i3 = SharedAlbumTimelineFragment.y1;
                Intrinsics.checkNotNullParameter(sharedAlbumTimelineFragment, "this$0");
                int i4 = SharedAlbumTimelineFragment.b.f15434a[sharedAlbumTimelineFragment.x1.ordinal()];
                if (i4 == 1) {
                    sharedAlbumTimelineFragment.R4();
                    return;
                } else if (i4 != 2) {
                    sharedAlbumTimelineFragment.S4();
                    return;
                } else {
                    sharedAlbumTimelineFragment.Q4().S();
                    return;
                }
        }
    }
}
