package com.oplus.tbl.exoplayer2.source.ads;

import com.oplus.tbl.exoplayer2.source.ads.AdsMediaSource;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource.ComponentListener f16160a;
    public final /* synthetic */ AdPlaybackState b;

    public /* synthetic */ e(AdsMediaSource.ComponentListener componentListener, AdPlaybackState adPlaybackState) {
        this.f16160a = componentListener;
        this.b = adPlaybackState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16160a.lambda$onAdPlaybackState$0(this.b);
    }
}
