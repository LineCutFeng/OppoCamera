package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ht3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5216a;

    public /* synthetic */ ht3(int i) {
        this.f5216a = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f5216a) {
            case 0:
                it3.a(dialogInterface, i);
                return;
            default:
                do3 do3 = do3.f3355a;
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                CloudSyncTrackHelper.s(2, 1);
                return;
        }
    }
}
