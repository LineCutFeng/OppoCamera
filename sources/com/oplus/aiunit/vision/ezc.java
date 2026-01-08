package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataBackupProcessor.kt */
/* loaded from: classes9.dex */
public final class ezc extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ int $filePathIndex;
    final /* synthetic */ String $folder;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ezc(String str, int i, String str2) {
        super(0);
        this.$folder = str;
        this.$filePathIndex = i;
        this.$filePath = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateForNoMedia error!!! folder:" + this.$folder + " index:" + this.$filePathIndex + " filePath:" + hma.l(this.$filePath);
    }
}
