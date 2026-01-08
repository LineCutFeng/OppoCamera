package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCommonViewModel.kt */
/* loaded from: classes7.dex */
public final class adf extends Lambda implements Function0<String> {
    public static final adf INSTANCE = new adf();

    public adf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleEventActionDrop], clipData mimeTypeCount is not only one, ignore!";
    }
}
