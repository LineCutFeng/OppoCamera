package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSaver.kt */
/* loaded from: classes9.dex */
public final class ud9 extends Lambda implements Function0<String> {
    final /* synthetic */ bw7 $fileResponse;
    final /* synthetic */ bd9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ud9(bw7 bw7, bd9 bd9) {
        super(0);
        this.$fileResponse = bw7;
        this.this$0 = bd9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[saveFile] saveToNewFile OK. fileResponse=" + this.$fileResponse + ", tagFlags=" + this.this$0.f2318a;
    }
}
