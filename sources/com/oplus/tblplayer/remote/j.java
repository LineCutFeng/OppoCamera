package com.oplus.tblplayer.remote;

import com.oplus.tblplayer.remote.TBLRemotePlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLRemotePlayer.AnonymousClass1 f16195a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ j(TBLRemotePlayer.AnonymousClass1 r1, boolean z) {
        this.f16195a = r1;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16195a.lambda$notifyIsPlayingChanged$11(this.b);
    }
}
