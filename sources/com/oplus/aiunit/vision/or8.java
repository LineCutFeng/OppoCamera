package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class or8 extends Lambda implements Function0<String> {
    public static final or8 INSTANCE = new or8();

    public or8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "deleteInvalidPet,  old version is null, skip.";
    }
}
