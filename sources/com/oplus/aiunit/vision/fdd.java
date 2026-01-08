package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.codec.language.Soundex;

/* compiled from: MultiThumbnailTask.kt */
/* loaded from: classes8.dex */
public final class fdd extends Lambda implements Function0<String> {
    final /* synthetic */ int $index;
    final /* synthetic */ kdd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fdd(int i, kdd kdd) {
        super(0);
        this.$index = i;
        this.this$0 = kdd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "subDecode#" + this.$index + Soundex.SILENT_MARKER + this.this$0.hashCode();
    }
}
