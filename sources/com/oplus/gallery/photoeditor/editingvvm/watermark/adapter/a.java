package com.oplus.gallery.photoeditor.editingvvm.watermark.adapter;

import android.content.res.ColorStateList;
import com.oplus.aiunit.vision.h3a;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkTypeAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkTypeAdapter.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ h3a $target;
    final /* synthetic */ WatermarkTypeAdapter.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(h3a h3a, WatermarkTypeAdapter.b bVar) {
        super(1);
        this.$target = h3a;
        this.this$0 = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        h3a h3a = this.$target;
        WatermarkTypeAdapter.b bVar = this.this$0;
        h3a.z(new WatermarkTypeAdapter.a(1, new ColorStateList(bVar.h, new int[]{bVar.g, i})));
    }
}
