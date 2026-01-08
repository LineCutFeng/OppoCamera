package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorAiIDPhotoState.kt */
/* loaded from: classes10.dex */
public final class pc6 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ rc6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pc6(rc6 rc6) {
        super(1);
        this.this$0 = rc6;
    }

    public final void invoke(boolean z) {
        u4c.a("switchState,  isSupport:", z, "EditorAiIDPhotoState", 3);
        if (z) {
            this.this$0.W();
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
