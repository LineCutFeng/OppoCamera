package com.platform.usercenter.common.util;

import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;

/* compiled from: AcThreadPoolUtils.kt */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"com/platform/usercenter/common/util/AcThreadPoolUtils$Companion$runInBlock$1", "Lcom/platform/usercenter/common/util/Submitter;", "submit", "", "res", "(Ljava/lang/Object;)V", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcThreadPoolUtils$Companion$runInBlock$1 implements Submitter<R> {
    final /* synthetic */ CountDownLatch $lock;
    final /* synthetic */ Ref.ObjectRef<R> $response;

    public AcThreadPoolUtils$Companion$runInBlock$1(Ref.ObjectRef<R> objectRef, CountDownLatch countDownLatch) {
        this.$response = objectRef;
        this.$lock = countDownLatch;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: R */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.platform.usercenter.common.util.Submitter
    public void submit(R r) {
        this.$response.element = r;
        this.$lock.countDown();
    }
}
