package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryMediaBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class tm extends Lambda implements Function0<String> {
    public static final tm INSTANCE = new tm();

    public tm() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[saveBitmapIntoCache] low resolution, no need save to cache.";
    }
}
