package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecorationItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.selector.TextSelector;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextSelector.kt */
/* loaded from: classes11.dex */
public final class vxl extends Lambda implements Function3<View, Integer, TextDecorationItem, Unit> {
    final /* synthetic */ TextSelector this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vxl(TextSelector textSelector) {
        super(3);
        this.this$0 = textSelector;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(View view, Integer num, TextDecorationItem textDecorationItem) {
        invoke(view, num.intValue(), textDecorationItem);
        return Unit.INSTANCE;
    }

    public final void invoke(View view, int i, TextDecorationItem textDecorationItem) {
        TextSelector textSelector;
        m03 m03;
        if (textDecorationItem != null && (m03 = (textSelector = this.this$0).c) != null) {
            m03.s(textSelector.f7342a, textDecorationItem);
        }
    }
}
