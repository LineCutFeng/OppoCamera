package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.f47;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class h57 extends Lambda implements Function0<String> {
    final /* synthetic */ f47.g.a $detectInfo;
    final /* synthetic */ String $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h57(String str, f47.g.a aVar) {
        super(0);
        this.$key = str;
        this.$detectInfo = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "put: key=" + this.$key + ", detectInfo=" + this.$detectInfo;
    }
}
