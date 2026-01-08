package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperator.kt */
/* loaded from: classes9.dex */
public final class qrn extends Lambda implements Function0<String> {
    public static final qrn INSTANCE = new qrn();

    public qrn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getPhotoSize, photo size less than 0, return null ";
    }
}
