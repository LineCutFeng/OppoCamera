package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataConflictStrategy.kt */
/* loaded from: classes9.dex */
public final class izc extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ tt7 $localFile;
    final /* synthetic */ a $this_isOrigFileMatchMetadataExactly;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public izc(tt7 tt7, a aVar, String str) {
        super(0);
        this.$localFile = tt7;
        this.$this_isOrigFileMatchMetadataExactly = aVar;
        this.$filePath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("isOrigFileMatchMetadataExactly, size not equal, ");
        sb.append(this.$localFile.t());
        sb.append(" != ");
        sb.append(this.$this_isOrigFileMatchMetadataExactly.i());
        sb.append(", filePath = ");
        return q62.a(que.b, this.$filePath, sb);
    }
}
