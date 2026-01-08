package com.oplus.gallery.photoeditor.editingvvm.watermark.adapter;

import android.content.res.ColorStateList;
import com.oplus.aiunit.vision.h3a;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkTypeAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkTypeAdapter.kt */
/* loaded from: classes10.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $currentState;
    final /* synthetic */ h3a $target;
    final /* synthetic */ WatermarkTypeAdapter.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(h3a h3a, WatermarkTypeAdapter.b bVar, int i) {
        super(0);
        this.$target = h3a;
        this.this$0 = bVar;
        this.$currentState = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        h3a h3a = this.$target;
        WatermarkTypeAdapter.b bVar = this.this$0;
        h3a.z(new WatermarkTypeAdapter.a(1, new ColorStateList(bVar.h, new int[]{bVar.g, bVar.g(this.$currentState)})));
    }
}
