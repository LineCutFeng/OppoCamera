package com.oplus.tbl.exoplayer2.drm;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultDrmSession f16074a;

    public /* synthetic */ b(DefaultDrmSession defaultDrmSession) {
        this.f16074a = defaultDrmSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16074a.release(null);
    }
}
