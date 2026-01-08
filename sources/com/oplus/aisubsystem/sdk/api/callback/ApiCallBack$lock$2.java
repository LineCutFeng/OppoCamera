package com.oplus.aisubsystem.sdk.api.callback;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/concurrent/locks/ReentrantLock;", "TResult", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ApiCallBack$lock$2 extends Lambda implements Function0<ReentrantLock> {
    public static final ApiCallBack$lock$2 INSTANCE = new ApiCallBack$lock$2();

    public ApiCallBack$lock$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ReentrantLock invoke() {
        return new ReentrantLock();
    }
}
