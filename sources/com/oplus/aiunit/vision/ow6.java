package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorVideoBrighten.kt */
/* loaded from: classes11.dex */
public final class ow6 extends Lambda implements Function0<String> {
    final /* synthetic */ int $newVideoType;
    final /* synthetic */ nw6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ow6(int i, nw6 nw6) {
        super(0);
        this.$newVideoType = i;
        this.this$0 = nw6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateBrightness newVideoType:" + this.$newVideoType + ",oldVideoType:" + this.this$0.b;
    }
}
