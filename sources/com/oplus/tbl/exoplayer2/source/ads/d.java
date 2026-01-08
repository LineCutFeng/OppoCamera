package com.oplus.tbl.exoplayer2.source.ads;

import com.oplus.tbl.exoplayer2.source.MediaSource;
import com.oplus.tbl.exoplayer2.source.ads.AdsMediaSource;
import java.io.IOException;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource.AdPrepareListener f16159a;
    public final /* synthetic */ MediaSource.MediaPeriodId b;
    public final /* synthetic */ IOException c;

    public /* synthetic */ d(AdsMediaSource.AdPrepareListener adPrepareListener, MediaSource.MediaPeriodId mediaPeriodId, IOException iOException) {
        this.f16159a = adPrepareListener;
        this.b = mediaPeriodId;
        this.c = iOException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16159a.lambda$onPrepareError$1(this.b, this.c);
    }
}
