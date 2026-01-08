package com.oplus.tblplayer.remote;

import com.oplus.tblplayer.remote.TBLRemotePlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLRemotePlayer.AnonymousClass1 f16188a;
    public final /* synthetic */ int b;

    public /* synthetic */ c(TBLRemotePlayer.AnonymousClass1 r1, int i) {
        this.f16188a = r1;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16188a.lambda$notifyPlayerStateChanged$10(this.b);
    }
}
