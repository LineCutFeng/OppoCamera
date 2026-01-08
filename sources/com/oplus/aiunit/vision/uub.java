package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.analyzer.bean.AnalyzedTerm;
import java.util.function.ToIntFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class uub implements ToIntFunction {
    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return ((AnalyzedTerm) obj).getCharacterPos();
    }
}
