package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class ye9 extends Lambda implements Function0<String> {
    final /* synthetic */ String $targetFilePath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ye9(String str) {
        super(0);
        this.$targetFilePath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<preDecodeThumbnail> mediaItem is null, targetFilePath=" + this.$targetFilePath;
    }
}
