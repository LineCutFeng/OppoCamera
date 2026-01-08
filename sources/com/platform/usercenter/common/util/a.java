package com.platform.usercenter.common.util;

import java.util.concurrent.ThreadFactory;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return AcThreadPoolUtils$schedulerCallBackThread$2.invoke$lambda$0(runnable);
    }
}
