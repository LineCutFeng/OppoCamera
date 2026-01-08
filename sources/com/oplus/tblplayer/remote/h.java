package com.oplus.tblplayer.remote;

import com.oplus.tblplayer.remote.TBLRemotePlayer;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLRemotePlayer.AnonymousClass1 f16193a;
    public final /* synthetic */ int b;
    public final /* synthetic */ List c;

    public /* synthetic */ h(TBLRemotePlayer.AnonymousClass1 r1, int i, List list) {
        this.f16193a = r1;
        this.b = i;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16193a.lambda$notifyInfo$7(this.b, this.c);
    }
}
