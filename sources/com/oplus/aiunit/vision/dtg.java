package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.selection.NotifyState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPreviewViewModel.kt */
/* loaded from: classes8.dex */
public final class dtg extends Lambda implements Function0<String> {
    final /* synthetic */ fue $item;
    final /* synthetic */ NotifyState $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dtg(fue fue, NotifyState notifyState) {
        super(0);
        this.$item = fue;
        this.$state = notifyState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onSelectItemChange] item:");
        que que = que.b;
        fue fue = this.$item;
        xr4.c(que, fue != null ? fue.toString() : null, sb, " state:");
        sb.append(this.$state);
        return sb.toString();
    }
}
