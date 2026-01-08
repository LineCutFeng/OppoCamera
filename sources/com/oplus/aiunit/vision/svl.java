package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.ColorItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextEffectsSelector.kt */
/* loaded from: classes11.dex */
public final class svl extends Lambda implements Function3<View, Integer, ColorItem, Unit> {
    final /* synthetic */ tvl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public svl(tvl tvl) {
        super(3);
        this.this$0 = tvl;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num, ColorItem colorItem) {
        invoke(view, num.intValue(), colorItem);
        return Unit.INSTANCE;
    }

    public final void invoke(View view, int i, ColorItem colorItem) {
        tvl tvl;
        m03 m03;
        if (colorItem != null && (m03 = (tvl = this.this$0).c) != null) {
            m03.i(tvl.f7342a, colorItem.getColor());
        }
    }
}
