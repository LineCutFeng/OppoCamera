package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jp2;
import com.oplus.gallery.basebiz.constants.IntentConstant$CShotPageConstant$Feature;
import com.oplus.gallery.photo_page.R$menu;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class kp2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ jp2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kp2(jp2 jp2) {
        super(1);
        this.this$0 = jp2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        int i;
        jp2 jp2 = this.this$0;
        Integer value = jp2.c.W().e.getValue();
        int ordinal = IntentConstant$CShotPageConstant$Feature.CSHOT_RELEASE_DEFAULT.ordinal();
        if (value != null && value.intValue() == ordinal) {
            i = R$menu.photo_page_cshot_actionbar_menu;
        } else {
            i = (value != null && value.intValue() == IntentConstant$CShotPageConstant$Feature.CSHOT_GIF_SYNTHESIS_EDITOR.ordinal()) ? R$menu.photo_page_cshot_gif_synthesis_actionbar_menu : 0;
        }
        jp2.d.postValue(new jp2.a(i));
    }
}
