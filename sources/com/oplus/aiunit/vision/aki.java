package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.yji;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import kotlin.Lazy;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class aki implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1969a;

    public /* synthetic */ aki(int i) {
        this.f1969a = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f1969a) {
            case 0:
                yji.c.invokeSuspend$lambda$1(dialogInterface, i);
                return;
            case 1:
                do3 do3 = do3.f3355a;
                qkl.f9039a.getClass();
                qkl.d(null, false);
                do3.f3355a.getClass();
                do3.o(false);
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                CloudSyncTrackHelper.s(2, 2);
                return;
            default:
                Lazy lazy = ebm.f3624a;
                return;
        }
    }
}
