package com.oplus.tbl.exoplayer2.source.ads;

import com.oplus.tbl.exoplayer2.source.MediaSource;
import com.oplus.tbl.exoplayer2.source.ads.AdsMediaSource;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource.AdPrepareListener f16158a;
    public final /* synthetic */ MediaSource.MediaPeriodId b;

    public /* synthetic */ c(AdsMediaSource.AdPrepareListener adPrepareListener, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f16158a = adPrepareListener;
        this.b = mediaPeriodId;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16158a.lambda$onPrepareComplete$0(this.b);
    }
}
