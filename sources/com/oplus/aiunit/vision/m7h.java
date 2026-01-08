package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickerHelper.kt */
/* loaded from: classes11.dex */
public final class m7h extends Lambda implements Function0<String> {
    final /* synthetic */ y1a $fileInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m7h(y1a y1a) {
        super(0);
        this.$fileInfo = y1a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getVideoResolution, fileInfo: " + this.$fileInfo;
    }
}
