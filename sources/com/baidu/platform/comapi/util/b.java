package com.baidu.platform.comapi.util;

import com.oplus.aiunit.vision.lda;
import java.util.concurrent.ThreadFactory;

/* compiled from: DefaultThreadPool.java */
/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    private String f1168a;

    public b(String str) {
        this.f1168a = lda.b("BaiduMapSDK-", str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.f1168a);
    }
}
