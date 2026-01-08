package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuEditActionRule.kt */
/* loaded from: classes8.dex */
public final class z6g extends Lambda implements Function0<String> {
    final /* synthetic */ String $invoker;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ x6g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z6g(x6g x6g, String str, qlc qlc) {
        super(0);
        this.this$0 = x6g;
        this.$invoker = str;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doEditVideo] type = " + this.this$0.m + ", fromPage = " + this.this$0.g() + ", invoker = " + this.$invoker + ", contentUri = " + this.$mediaItem.e();
    }
}
