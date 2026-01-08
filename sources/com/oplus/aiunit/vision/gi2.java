package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.IOUtils;

/* compiled from: BytesBufferPool.kt */
/* loaded from: classes9.dex */
public final class gi2 extends Lambda implements Function0<String> {
    final /* synthetic */ ai2 $buffer;
    final /* synthetic */ int $length;
    final /* synthetic */ a5a $pool;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gi2(int i, ai2 ai2, a5a a5a) {
        super(0);
        this.$length = i;
        this.$buffer = ai2;
        this.$pool = a5a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[use] hitCount/totalCount:" + bi2.f + IOUtils.DIR_SEPARATOR_UNIX + bi2.e + " length:" + this.$length + " buffer:" + this.$buffer + ' ' + this.$pool;
    }
}
