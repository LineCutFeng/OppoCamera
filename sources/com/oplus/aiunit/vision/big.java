package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOnlinePlayerViewModel.kt */
/* loaded from: classes7.dex */
public final class big extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $playing;
    final /* synthetic */ aig this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public big(aig aig, boolean z) {
        super(0);
        this.this$0 = aig;
        this.$playing = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doPlayerStateOnNetworkInvalid] hasFocused=" + this.this$0.g + ",playing=" + this.$playing + FileHighlighter.PARAMS_DIVIDER + this.this$0.f;
    }
}
