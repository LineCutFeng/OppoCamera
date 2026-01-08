package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class q21 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8782a;

    public /* synthetic */ q21(int i) {
        this.f8782a = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f8782a) {
            case 0:
                dialogInterface.dismiss();
                return;
            default:
                do3 do3 = do3.f3355a;
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                CloudSyncTrackHelper.s(1, 1);
                return;
        }
    }
}
