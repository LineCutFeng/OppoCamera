package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ca7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EnhancerInputParamsConverter.kt */
/* loaded from: classes10.dex */
public final class ea7 extends Lambda implements Function0<String> {
    final /* synthetic */ ca7.a $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ea7(ca7.a aVar) {
        super(0);
        this.$it = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[extractImageExifInfo] exifInfo = " + this.$it;
    }
}
