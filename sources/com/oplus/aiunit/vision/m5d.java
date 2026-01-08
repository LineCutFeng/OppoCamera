package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicSection.kt */
/* loaded from: classes10.dex */
public final class m5d extends Lambda implements Function0<String> {
    final /* synthetic */ MosaicStatus.a $brushStyles;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m5d(MosaicStatus.a aVar) {
        super(0);
        this.$brushStyles = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onMenuConfigStatus] brushStyles=" + this.$brushStyles;
    }
}
