package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetDataHelper.kt */
/* loaded from: classes8.dex */
public final class wze extends Lambda implements Function0<String> {
    public static final wze INSTANCE = new wze();

    public wze() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadPetEntries,  Fail to load pet entry.";
    }
}
