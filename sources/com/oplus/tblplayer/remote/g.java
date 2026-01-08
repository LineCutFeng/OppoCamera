package com.oplus.tblplayer.remote;

import com.oplus.tblplayer.remote.TBLRemotePlayer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TBLRemotePlayer.AnonymousClass1 f16192a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ float e;

    public /* synthetic */ g(TBLRemotePlayer.AnonymousClass1 r1, int i, int i2, int i3, float f) {
        this.f16192a = r1;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16192a.lambda$notifyVideoSizeChanged$5(this.b, this.c, this.d, this.e);
    }
}
