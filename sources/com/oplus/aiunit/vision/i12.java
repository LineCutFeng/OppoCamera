package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyVM.kt */
/* loaded from: classes10.dex */
public final class i12 extends Lambda implements Function0<String> {
    public static final i12 INSTANCE = new i12();

    public i12() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "beautyEntries.size != ipuBeautyList.size doNot setDisplayValue";
    }
}
