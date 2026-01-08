package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataRepository.kt */
/* loaded from: classes9.dex */
public final class e55 extends Lambda implements Function0<String> {
    final /* synthetic */ String $pathStr;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e55(String str) {
        super(0);
        this.$pathStr = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getPersonPetGroupAlbumModel, path:" + this.$pathStr;
    }
}
