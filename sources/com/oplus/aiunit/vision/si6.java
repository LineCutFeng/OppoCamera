package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoState.kt */
/* loaded from: classes10.dex */
public final class si6 extends Lambda implements Function0<String> {
    final /* synthetic */ ni6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public si6(ni6 ni6) {
        super(0);
        this.this$0 = ni6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<queryImageScore> imageQualityScore=" + this.this$0.H;
    }
}
