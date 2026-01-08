package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class jpg extends Lambda implements Function0<String> {
    public static final jpg INSTANCE = new jpg();

    public jpg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateSpecialThumbnailLoadRequesterIfNeeded] update requester to null, indicates that it has been consumed";
    }
}
