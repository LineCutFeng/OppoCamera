package com.oplus.aiunit.vision;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import com.oplus.gallery.albumsetpage.allalbum.ui.MainTabAlbumSetFragment;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class y3c implements ActivityResultCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12387a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y3c(Object obj, int i) {
        this.f12387a = i;
        this.b = obj;
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public final void onActivityResult(Object obj) {
        AlbumViewData albumViewData;
        int i = this.f12387a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                MainTabAlbumSetFragment mainTabAlbumSetFragment = (MainTabAlbumSetFragment) obj2;
                ActivityResult activityResult = (ActivityResult) obj;
                int i2 = MainTabAlbumSetFragment.I0;
                Intrinsics.checkNotNullParameter(mainTabAlbumSetFragment, "this$0");
                kg8.c("MainTabAlbumSetFragment", 3, new MainTabAlbumSetFragment.o(activityResult));
                if (activityResult.getResultCode() == -1 && (albumViewData = mainTabAlbumSetFragment.q0) != null) {
                    MainTabAlbumSetFragment.H3(mainTabAlbumSetFragment, albumViewData, 0, null, 0.0f, 22);
                    return;
                }
                return;
            default:
                IntegratePermissionManager.DualDisplayContinuationPermissionTips dualDisplayContinuationPermissionTips = (IntegratePermissionManager.DualDisplayContinuationPermissionTips) obj2;
                Intrinsics.checkNotNullParameter(dualDisplayContinuationPermissionTips, "this$0");
                kg8.i("DualDisplayContinuationPermissionTips", new IntegratePermissionManager.DualDisplayContinuationPermissionTips.b((ActivityResult) obj), 2);
                if (dualDisplayContinuationPermissionTips.b) {
                    BaseActivity baseActivity = dualDisplayContinuationPermissionTips.f13459a;
                    baseActivity.finish();
                    baseActivity.overridePendingTransition(0, 0);
                    return;
                }
                return;
        }
    }
}
