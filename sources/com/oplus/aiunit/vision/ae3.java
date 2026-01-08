package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.be3;
import java.util.concurrent.CountDownLatch;

/* compiled from: CloudCheckSchrArgsInterceptor.java */
/* loaded from: classes6.dex */
public final class ae3 implements be3.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f1883a;

    public ae3(CountDownLatch countDownLatch) {
        this.f1883a = countDownLatch;
    }

    @Override // com.oplus.aiunit.vision.be3.a
    public final void a(boolean z) {
        el3.d("Interceptor.CheckSchrArgs", Thread.currentThread() + "other request, in callback to countdown: " + z);
        be3.d.remove(this);
        this.f1883a.countDown();
    }
}
