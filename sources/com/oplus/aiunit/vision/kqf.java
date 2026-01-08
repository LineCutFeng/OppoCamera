package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsPanelSection.kt */
/* loaded from: classes9.dex */
public final class kqf extends Lambda implements Function0<String> {
    public static final kqf INSTANCE = new kqf();

    public kqf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<doOnFocusIdleRendered> curPhotoSlot is null, wont attach anything.";
    }
}
