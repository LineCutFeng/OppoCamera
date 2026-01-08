package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseContainerSection.kt */
/* loaded from: classes8.dex */
public final class odf extends Lambda implements Function0<String> {
    public static final odf INSTANCE = new odf();

    public odf() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryInitViewOutlineRadius] can not init, context from view is null";
    }
}
