package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uq;
import java.util.concurrent.CountDownLatch;

/* compiled from: AcAppInitInterceptor.java */
/* loaded from: classes6.dex */
public final class tq implements uq.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f10467a;

    public tq(CountDownLatch countDownLatch) {
        this.f10467a = countDownLatch;
    }

    @Override // com.oplus.aiunit.vision.uq.a
    public final void a(boolean z) {
        s58.E("AcIntercept.Init", Thread.currentThread() + " other request, in callback to countdown:" + z);
        uq.b.remove(this);
        this.f10467a.countDown();
    }
}
