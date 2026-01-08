package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataConflictStrategy.kt */
/* loaded from: classes9.dex */
public final class jzc extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ long $lastModified;
    final /* synthetic */ a $this_isOrigFileMatchMetadataExactly;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jzc(long j, a aVar, String str) {
        super(0);
        this.$lastModified = j;
        this.$this_isOrigFileMatchMetadataExactly = aVar;
        this.$filePath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("isOrigFileMatchMetadataExactly, date modify not equal, ");
        sb.append(this.$lastModified);
        sb.append(" != ");
        sb.append(this.$this_isOrigFileMatchMetadataExactly.f);
        sb.append(", filePath = ");
        return q62.a(que.b, this.$filePath, sb);
    }
}
