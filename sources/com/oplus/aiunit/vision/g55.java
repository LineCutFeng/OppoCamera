package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataRepository.kt */
/* loaded from: classes9.dex */
public final class g55 extends Lambda implements Function0<String> {
    final /* synthetic */ String $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g55(String str) {
        super(0);
        this.$type = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getAlbumModel, unsupported type:" + this.$type;
    }
}
