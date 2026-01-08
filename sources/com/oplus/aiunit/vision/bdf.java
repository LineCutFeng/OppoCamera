package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCommonViewModel.kt */
/* loaded from: classes7.dex */
public final class bdf extends Lambda implements Function0<String> {
    public static final bdf INSTANCE = new bdf();

    public bdf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleEventActionDrop], drop data is not image,not support, ignore!";
    }
}
