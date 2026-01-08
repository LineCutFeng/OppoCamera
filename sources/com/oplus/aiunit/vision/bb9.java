package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoCache.kt */
/* loaded from: classes9.dex */
public final class bb9 extends Lambda implements Function0<String> {
    public static final bb9 INSTANCE = new bb9();

    public bb9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<getFaceDataFromCache> failed since getData error.";
    }
}
