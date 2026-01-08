package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class x47 extends Lambda implements Function0<String> {
    final /* synthetic */ long $delayTime;
    final /* synthetic */ f47 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x47(long j, f47 f47) {
        super(0);
        this.$delayTime = j;
        this.this$0 = f47;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[performSegment] failed, because exceed timeout " + this.$delayTime + " , isLightOs = " + ((Boolean) this.this$0.l.getValue()).booleanValue() + ", segmentErrorState=" + EliminateState.TIMEOUT;
    }
}
