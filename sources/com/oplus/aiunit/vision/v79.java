package com.oplus.aiunit.vision;

import java.io.FileNotFoundException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GooglePassScanAbility.kt */
/* loaded from: classes9.dex */
public final class v79 extends Lambda implements Function0<String> {
    final /* synthetic */ FileNotFoundException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v79(FileNotFoundException fileNotFoundException) {
        super(0);
        this.$e = fileNotFoundException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadImage] fail:" + this.$e;
    }
}
