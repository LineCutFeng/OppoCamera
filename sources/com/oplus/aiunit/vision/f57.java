package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.f47;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateVM.kt */
/* loaded from: classes10.dex */
public final class f57 extends Lambda implements Function0<String> {
    final /* synthetic */ String $key;
    final /* synthetic */ f47.g.a $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f57(String str, f47.g.a aVar) {
        super(0);
        this.$key = str;
        this.$this_apply = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "get: key=" + this.$key + ", found=" + this.$this_apply;
    }
}
