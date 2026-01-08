package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSheet.kt */
/* loaded from: classes10.dex */
public final class e37 extends Lambda implements Function0<String> {
    final /* synthetic */ u17 $path;
    final /* synthetic */ y27 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e37(u17 u17, y27 y27) {
        super(0);
        this.$path = u17;
        this.this$0 = y27;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkEliminateLegality] path invalid in current eliminate type, point:" + this.$path.d + ", type:" + this.this$0.F;
    }
}
