package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageExifDataReader.kt */
/* loaded from: classes9.dex */
public final class zsa extends Lambda implements Function0<String> {
    final /* synthetic */ String $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zsa(String str) {
        super(0);
        this.$key = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getExifData, invalid param, do not support metadata: " + this.$key;
    }
}
