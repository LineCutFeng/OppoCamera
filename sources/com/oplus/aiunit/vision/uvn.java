package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class uvn extends Lambda implements Function0<String> {
    final /* synthetic */ String $photoStyleId;
    final /* synthetic */ String $videoStyleId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uvn(String str, String str2) {
        super(0);
        this.$photoStyleId = str;
        this.$videoStyleId = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "MasterStyleDebug:[sendStyleDataToCamera] photoStyleId:" + this.$photoStyleId + ", videoStyleId:" + this.$videoStyleId;
    }
}
