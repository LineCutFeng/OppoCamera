package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r4o;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowStateMachine.kt */
/* loaded from: classes10.dex */
public final class f5o extends Lambda implements Function0<String> {
    final /* synthetic */ List<r4o.b> $dirtyStatesToTurnOff;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f5o(List<r4o.b> list) {
        super(0);
        this.$dirtyStatesToTurnOff = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryTurnOffExpectStates] dirtyStatesToTurnOff=" + this.$dirtyStatesToTurnOff;
    }
}
