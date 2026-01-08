package com.oplus.gallery.cobox.systems.spawn;

import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SpawnSystem.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ LayoutManager.LayoutClassification $layoutOrientation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(LayoutManager.LayoutClassification layoutClassification) {
        super(0);
        this.$layoutOrientation = layoutClassification;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        LayoutManager.LayoutClassification layoutClassification = this.$layoutOrientation;
        return "The layout type of Join Collage MUST BE HORIZONTAL or VERTICAL, but current is " + layoutClassification;
    }
}
