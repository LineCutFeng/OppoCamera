package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryMediaBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class um extends Lambda implements Function0<String> {
    public static final um INSTANCE = new um();

    public um() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[saveBitmapToCache] Partial image, no need save to cache.";
    }
}
