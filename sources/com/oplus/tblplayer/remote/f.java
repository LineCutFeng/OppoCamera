package com.oplus.tblplayer.remote;

import com.oplus.tblplayer.remote.TBLRemotePlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLRemotePlayer.AnonymousClass1 f16191a;
    public final /* synthetic */ int b;

    public /* synthetic */ f(TBLRemotePlayer.AnonymousClass1 r1, int i) {
        this.f16191a = r1;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16191a.lambda$notifyBufferingUpdate$2(this.b);
    }
}
