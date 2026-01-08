package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class w92 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11608a;

    public /* synthetic */ w92(int i) {
        this.f11608a = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f11608a) {
            case 0:
                q9j.b();
                q9j.f();
                return;
            default:
                do3 do3 = do3.f3355a;
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                CloudSyncTrackHelper.s(1, 1);
                return;
        }
    }
}
