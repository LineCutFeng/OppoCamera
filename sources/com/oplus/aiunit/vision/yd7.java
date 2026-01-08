package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExifTagParser.kt */
/* loaded from: classes9.dex */
public final class yd7 extends Lambda implements Function0<String> {
    final /* synthetic */ String $jsonKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yd7(String str) {
        super(0);
        this.$jsonKey = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return vdo.a(new StringBuilder("<parseTagFlagFromJson> not container key="), this.$jsonKey, " return null!");
    }
}
