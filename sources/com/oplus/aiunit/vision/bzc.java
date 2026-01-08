package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataBackupProcessor.kt */
/* loaded from: classes9.dex */
public final class bzc extends Lambda implements Function0<String> {
    final /* synthetic */ a $cloudImageFile;
    final /* synthetic */ a $localImageFile;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bzc(a aVar, a aVar2) {
        super(0);
        this.$localImageFile = aVar;
        this.$cloudImageFile = aVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[processConflict], filePath:");
        que que = que.b;
        xr4.c(que, this.$localImageFile.F, sb, ", localOriginalData:");
        xr4.c(que, this.$localImageFile.d, sb, ", cloudOriginalData:");
        xr4.c(que, this.$cloudImageFile.d, sb, ", global_id:");
        sb.append(this.$localImageFile.l);
        return sb.toString();
    }
}
