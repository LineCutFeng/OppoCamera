package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOneTouchShareViewModel.kt */
/* loaded from: classes8.dex */
public final class xhg extends Lambda implements Function0<String> {
    final /* synthetic */ String $modelType;
    final /* synthetic */ Integer $photoType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xhg(String str, Integer num) {
        super(0);
        this.$modelType = str;
        this.$photoType = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkIfOneTouchShareSupported] modelType = " + this.$modelType + " , photoType = " + this.$photoType;
    }
}
