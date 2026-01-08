package com.oplus.aiunit.vision;

import java.util.Locale;
import java.util.concurrent.CountDownLatch;

/* compiled from: CloudAccountAgentDelegate.java */
/* loaded from: classes6.dex */
public final class hd3 {

    /* renamed from: a  reason: collision with root package name */
    public CountDownLatch f5023a;
    public ed3 b;

    public hd3(k6a k6a) {
    }

    public static void a(String str) {
        Thread currentThread = Thread.currentThread();
        el3.a("CloudAccountAgentDelegate", String.format(Locale.getDefault(), "[%s : %d]-%s", currentThread.getName(), Long.valueOf(currentThread.getId()), str));
    }
}
