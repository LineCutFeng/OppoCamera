package com.oplus.tbl.exoplayer2;

import com.oplus.tbl.exoplayer2.StreamVolumeManager;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class d0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StreamVolumeManager f16072a;

    public /* synthetic */ d0(StreamVolumeManager streamVolumeManager) {
        this.f16072a = streamVolumeManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StreamVolumeManager.VolumeChangeReceiver.lambda$onReceive$0(this.f16072a);
    }
}
