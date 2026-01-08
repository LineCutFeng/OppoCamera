package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumSettingViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class wbf implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11635a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wbf(Object obj, int i) {
        this.f11635a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        boolean z;
        String str2;
        int i2 = this.f11635a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Activity activity = (Activity) obj;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                Intrinsics.checkNotNullParameter(dialogInterface, "<anonymous parameter 0>");
                ybf.f12484a.getClass();
                Intent intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                if (ybf.a()) {
                    str2 = (String) y11.f.b.getValue();
                } else {
                    str2 = (String) y11.f.f12352a.getValue();
                }
                intent.setData(Uri.fromParts("package", str2, null));
                activity.startActivity(intent);
                return;
            default:
                SharedAlbumSettingFragment sharedAlbumSettingFragment = (SharedAlbumSettingFragment) obj;
                int i3 = SharedAlbumSettingFragment.i0;
                Intrinsics.checkNotNullParameter(sharedAlbumSettingFragment, "this$0");
                dialogInterface.dismiss();
                SharedAlbumResponse sharedAlbumResponse = sharedAlbumSettingFragment.B3().f15456a;
                if (sharedAlbumResponse != null) {
                    str = sharedAlbumResponse.getAlbumId();
                } else {
                    str = null;
                }
                boolean z2 = false;
                if (str == null || str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if3.b("deleteOrQuite albumId = ", str, "SharedAlbumSettingFragment", null);
                } else {
                    SharedAlbumResponse sharedAlbumResponse2 = sharedAlbumSettingFragment.B3().f15456a;
                    if (sharedAlbumResponse2 != null) {
                        z2 = sharedAlbumResponse2.getMaster();
                    }
                    SharedAlbumSettingViewModel B3 = sharedAlbumSettingFragment.B3();
                    B3.getClass();
                    Intrinsics.checkNotNullParameter(str, "albumId");
                    Job unused = BuildersKt__Builders_commonKt.launch$default(B3, Dispatchers.getIO(), null, new kfk(z2, str, B3, null), 2, null);
                }
                sharedAlbumSettingFragment.B3().C(sharedAlbumSettingFragment.g0.h, "confirm");
                return;
        }
    }
}
