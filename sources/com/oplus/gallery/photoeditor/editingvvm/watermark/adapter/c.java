package com.oplus.gallery.photoeditor.editingvvm.watermark.adapter;

import com.oplus.aiunit.vision.h3a;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkTypeAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkTypeAdapter.kt */
/* loaded from: classes10.dex */
public final class c extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ h3a $target;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(h3a h3a) {
        super(1);
        this.$target = h3a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.$target.z(new WatermarkTypeAdapter.a(2, Integer.valueOf(i)));
    }
}
