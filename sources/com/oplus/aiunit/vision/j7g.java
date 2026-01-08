package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class j7g extends Lambda implements Function0<String> {
    final /* synthetic */ x6g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j7g(x6g x6g) {
        super(0);
        this.this$0 = x6g;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[execute] don't match scene to download original, do action directly,editType = " + this.this$0.m.getTag() + ", return!";
    }
}
