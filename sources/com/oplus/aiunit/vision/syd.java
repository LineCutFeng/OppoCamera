package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class syd extends Lambda implements Function0<Boolean> {
    public static final syd INSTANCE = new syd();

    public syd() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_photo_page_hdr_video_olive_transform", false, 4));
    }
}
