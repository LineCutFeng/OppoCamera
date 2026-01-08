package com.oplus.tblplayer.remote;

import com.oplus.tblplayer.remote.TBLRemotePlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLRemotePlayer.AnonymousClass1 f16194a;
    public final /* synthetic */ int b;

    public /* synthetic */ i(TBLRemotePlayer.AnonymousClass1 r1, int i) {
        this.f16194a = r1;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16194a.lambda$notifyBufferedUpdate$3(this.b);
    }
}
