package com.oplus.aiunit.vision;

/* compiled from: DownloadSend.java */
/* loaded from: classes9.dex */
public final class st5 implements s6i {

    /* renamed from: a  reason: collision with root package name */
    public volatile long f10068a = 0;
    public final /* synthetic */ y6i b;

    public st5(y6i y6i) {
        this.b = y6i;
    }

    @Override // com.oplus.aiunit.vision.s6i
    public final void a(long j, long j2, boolean z) {
        boolean z2;
        long j3 = j - this.f10068a;
        this.f10068a = j;
        y6i y6i = this.b;
        synchronized (y6i) {
            y6i.f12430a += j3;
            s6i s6i = y6i.c;
            if (s6i != null) {
                long j4 = y6i.f12430a;
                long j5 = y6i.b;
                if (y6i.f12430a == y6i.b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                s6i.a(j4, j5, z2);
            }
        }
    }
}
