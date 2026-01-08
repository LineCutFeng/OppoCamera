package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class tp8 extends Lambda implements Function0<String> {
    public static final tp8 INSTANCE = new tp8();

    public tp8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "queryExistPersonPetGroup, Person Pet Group is not exist.";
    }
}
