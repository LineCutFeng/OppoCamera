package com.oplus.aiunit.vision;

import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class g45 implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f4411a;

    public /* synthetic */ g45(String str) {
        this.f4411a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f4411a;
        Intrinsics.checkNotNullParameter(str, "$threadName");
        Thread thread = new Thread(runnable);
        thread.setName(str);
        return thread;
    }
}
