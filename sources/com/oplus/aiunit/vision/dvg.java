package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotContract.kt */
/* loaded from: classes9.dex */
public final class dvg extends Lambda implements Function0<String> {
    public static final dvg INSTANCE = new dvg();

    public dvg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCurrentSlotPanelAnimateEnd] found pending transform request! executing now.";
    }
}
