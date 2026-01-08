package com.oplus.gallery.addon.oshare;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* compiled from: OShareServiceManager.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OShareServiceManager$Companion$SINGLE_UN_BUSY$2 extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
    public static final OShareServiceManager$Companion$SINGLE_UN_BUSY$2 INSTANCE = new OShareServiceManager$Companion$SINGLE_UN_BUSY$2();

    public OShareServiceManager$Companion$SINGLE_UN_BUSY$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ExecutorCoroutineDispatcher invoke() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.oplus.gallery.addon.oshare.OShareServiceManager$Companion$SINGLE_UN_BUSY$2.1
            private final AtomicInteger number = new AtomicInteger();

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Intrinsics.checkNotNullParameter(runnable, "r");
                return new OShareServiceManager$Companion$SINGLE_UN_BUSY$2$1$newThread$1(runnable, "singleUnBusy-OShareManager-" + this.number.getAndIncrement());
            }
        });
        Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        return ExecutorsKt.from(newSingleThreadExecutor);
    }
}
