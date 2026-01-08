package com.oplus.aiunit.vision;

import java.io.ByteArrayOutputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExposedByteArrayOutputStream.kt */
/* loaded from: classes10.dex */
public final class al7 extends Lambda implements Function0<String> {
    final /* synthetic */ bl7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public al7(bl7 bl7) {
        super(0);
        this.this$0 = bl7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[grow] count:" + ((ByteArrayOutputStream) this.this$0).count + " buf:" + ((ByteArrayOutputStream) this.this$0).buf + ' ' + ((ByteArrayOutputStream) this.this$0).buf.length;
    }
}
