package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseContainerSection.kt */
/* loaded from: classes8.dex */
public final class gdf extends Lambda implements Function0<String> {
    public static final gdf INSTANCE = new gdf();

    public gdf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initViews] can't get pagerSection, not config in PhotoFragment? check code!";
    }
}
