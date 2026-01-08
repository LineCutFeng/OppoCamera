package com.oplus.tbluniformeditor.plugins.airepair;

import com.oplus.aiunit.vision.kwh;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* compiled from: AIRepairAlgoImpl.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AIRepairAlgoImpl$algorithm$2 extends Lambda implements Function0<ExecutorCoroutineDispatcher> {
    public static final AIRepairAlgoImpl$algorithm$2 INSTANCE = new AIRepairAlgoImpl$algorithm$2();

    public AIRepairAlgoImpl$algorithm$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ExecutorCoroutineDispatcher invoke() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new kwh("AIRepairAlgoImpl"));
        Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(…D\n            )\n        )");
        return ExecutorsKt.from(newSingleThreadExecutor);
    }
}
