package com.oplus.gallery.photoeditor.editingvvm.watermark.adapter;

import com.oplus.aiunit.vision.h3a;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkTypeAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkTypeAdapter.kt */
/* loaded from: classes10.dex */
public final class d extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $currentState;
    final /* synthetic */ h3a $target;
    final /* synthetic */ WatermarkTypeAdapter.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(h3a h3a, WatermarkTypeAdapter.b bVar, int i) {
        super(0);
        this.$target = h3a;
        this.this$0 = bVar;
        this.$currentState = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$target.z(new WatermarkTypeAdapter.a(2, Integer.valueOf(this.this$0.d(this.$currentState))));
    }
}
