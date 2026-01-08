package com.oplus.tblplayer.remote;

import com.oplus.tblplayer.misc.TimedText;
import com.oplus.tblplayer.remote.TBLRemotePlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLRemotePlayer.AnonymousClass1 f16187a;
    public final /* synthetic */ TimedText b;

    public /* synthetic */ b(TBLRemotePlayer.AnonymousClass1 r1, TimedText timedText) {
        this.f16187a = r1;
        this.b = timedText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16187a.lambda$notifyTimedText$8(this.b);
    }
}
