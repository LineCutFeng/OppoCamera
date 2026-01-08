package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataConflictStrategy.kt */
/* loaded from: classes9.dex */
public final class hzc extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ a $this_isOrigFileMatchMetadataExactly;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hzc(String str, a aVar) {
        super(0);
        this.$filePath = str;
        this.$this_isOrigFileMatchMetadataExactly = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("isOrigFileMatchMetadataExactly, filePath not equal, ");
        que que = que.b;
        xr4.c(que, this.$filePath, sb, " != ");
        xr4.c(que, this.$this_isOrigFileMatchMetadataExactly.F, sb, " | ");
        return q62.a(que, this.$this_isOrigFileMatchMetadataExactly.d, sb);
    }
}
