package com.platform.usercenter.common.util;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcThreadPoolUtils.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ThreadPoolExecutor;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcThreadPoolUtils$workerThread$2 extends Lambda implements Function0<ThreadPoolExecutor> {
    public static final AcThreadPoolUtils$workerThread$2 INSTANCE = new AcThreadPoolUtils$workerThread$2();

    public AcThreadPoolUtils$workerThread$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ThreadPoolExecutor invoke() {
        return new ThreadPoolExecutor(AcThreadPoolUtils.CORE_POOL_SIZE, AcThreadPoolUtils.MAX_POOL_SIZE, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }
}
