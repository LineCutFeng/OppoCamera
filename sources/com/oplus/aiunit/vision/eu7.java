package com.oplus.aiunit.vision;

import android.os.Handler;
import com.oplus.aiunit.vision.du7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileChannel.kt */
/* loaded from: classes9.dex */
public final class eu7 extends Lambda implements Function0<Handler> {
    final /* synthetic */ du7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eu7(du7 du7) {
        super(0);
        this.this$0 = du7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Handler invoke() {
        return new Handler(de3.a("file-logger").getLooper(), new du7.c());
    }
}
