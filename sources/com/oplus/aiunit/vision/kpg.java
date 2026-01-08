package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class kpg extends Lambda implements Function0<String> {
    public static final kpg INSTANCE = new kpg();

    public kpg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateSpecialThumbnailLoadRequesterIfNeeded] viewData is null, can't get focus media info, return";
    }
}
