package com.oplus.tbluniformeditor.plugins.transformcpu.engine;

import com.oplus.aiunit.vision.cj0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* compiled from: TransformEngine.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/CoroutineDispatcher;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TransformEngine$limitedDispatcher$2 extends Lambda implements Function0<CoroutineDispatcher> {
    public static final TransformEngine$limitedDispatcher$2 INSTANCE = new TransformEngine$limitedDispatcher$2();

    public TransformEngine$limitedDispatcher$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final CoroutineDispatcher invoke() {
        int coerceAtLeast = RangesKt.coerceAtLeast(Runtime.getRuntime().availableProcessors() - 2, 1);
        cj0.c("TransformEngine", "[TransformEngine] limitedDispatcher created, parallelism: " + coerceAtLeast);
        return Dispatchers.getDefault().limitedParallelism(coerceAtLeast);
    }
}
