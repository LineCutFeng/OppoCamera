package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryMediaBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class mm extends Lambda implements Function0<String> {
    public static final mm INSTANCE = new mm();

    public mm() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decodeOriginal, Bitmap is recycled";
    }
}
