package com.oplus.gallery.photoeditor.editingvvm.eliminate.view;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateEffectView.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ List<Integer> $layerIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(List<Integer> list) {
        super(0);
        this.$layerIds = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "startEliminateAnimation layerIds:" + this.$layerIds;
    }
}
