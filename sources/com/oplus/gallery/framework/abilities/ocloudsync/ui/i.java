package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import com.oplus.aiunit.vision.ecb;
import com.oplus.aiunit.vision.fcb;
import com.oplus.aiunit.vision.oll;
import com.oplus.aiunit.vision.qt3;
import com.oplus.aiunit.vision.qub;
import com.oplus.aiunit.vision.ro0;
import com.oplus.aiunit.vision.rok;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSyncAlbumActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudSyncAlbumActivity.kt */
/* loaded from: classes9.dex */
public final class i implements ecb<Void> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudSyncAlbumActivity.LocalAlbumListFragment f14229a;

    public i(CloudSyncAlbumActivity.LocalAlbumListFragment localAlbumListFragment) {
        this.f14229a = localAlbumListFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.ecb
    public final Void e(fcb fcb) {
        ArrayList<qub> arrayList;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        CloudSyncAlbumActivity.LocalAlbumListFragment localAlbumListFragment = this.f14229a;
        localAlbumListFragment.s.sendEmptyMessageDelayed(1, 500);
        ArrayList b = ro0.b();
        new ArrayList();
        oll oll = localAlbumListFragment.o;
        if (oll != null) {
            arrayList = oll.a(b, new rok(localAlbumListFragment));
        } else {
            arrayList = null;
        }
        boolean l = qt3.l();
        CloudSyncAlbumActivity.LocalAlbumListFragment.e eVar = localAlbumListFragment.s;
        eVar.removeMessages(1);
        eVar.sendMessage(eVar.obtainMessage(2, l ? 1 : 0, 0, arrayList));
        return null;
    }
}
