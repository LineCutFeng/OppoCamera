package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class zvf extends Lambda implements Function0<String> {
    public static final zvf INSTANCE = new zvf();

    public zvf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadPreviewShotThumbnail] get full thumbnail failed, try to get micro thumbnail.";
    }
}
