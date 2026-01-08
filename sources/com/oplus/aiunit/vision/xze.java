package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetDataHelper.kt */
/* loaded from: classes8.dex */
public final class xze extends Lambda implements Function0<String> {
    public static final xze INSTANCE = new xze();

    public xze() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadPetItemFromDb, cursor is null or empty!";
    }
}
