package com.oplus.aiunit.vision;

import com.oua.util.MemoryMonitor;
import java.util.Map;
import java.util.function.ToDoubleFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class hwc implements ToDoubleFunction {
    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        return MemoryMonitor.lambda$toSummaryString$0((Map.Entry) obj);
    }
}
