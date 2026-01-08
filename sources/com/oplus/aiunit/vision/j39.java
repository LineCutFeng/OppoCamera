package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisPlayOrderUIController.kt */
/* loaded from: classes10.dex */
public final class j39 extends Lambda implements Function0<String> {
    final /* synthetic */ PlayOrder $currentPlayOrder;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j39(int i, PlayOrder playOrder) {
        super(0);
        this.$position = i;
        this.$currentPlayOrder = playOrder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onItemClick, position = " + this.$position + ", currentPlayOrder = " + this.$currentPlayOrder;
    }
}
