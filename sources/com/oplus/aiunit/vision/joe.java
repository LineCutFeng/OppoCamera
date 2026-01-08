package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OverlayViewPreLoadManager.kt */
/* loaded from: classes9.dex */
public final class joe extends Lambda implements Function0<String> {
    final /* synthetic */ PanelStructure $newStructure;
    final /* synthetic */ PanelStructure $oldStructure;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public joe(PanelStructure panelStructure, PanelStructure panelStructure2) {
        super(0);
        this.$oldStructure = panelStructure;
        this.$newStructure = panelStructure2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[preloadByPanelStructure] oldStructure = " + this.$oldStructure + ", newStructure = " + this.$newStructure + ". return";
    }
}
