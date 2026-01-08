package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class cgg extends Lambda implements Function0<String> {
    public static final cgg INSTANCE = new cgg();

    public cgg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<handleLongPress> canHasOtherOverlay is false but has other overlay, skip handle long press.";
    }
}
