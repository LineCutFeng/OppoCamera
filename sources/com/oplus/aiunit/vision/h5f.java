package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class h5f extends Lambda implements Function0<String> {
    public static final h5f INSTANCE = new h5f();

    public h5f() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "prepareScanData,  has no new image and update image, do not need to continue!";
    }
}
