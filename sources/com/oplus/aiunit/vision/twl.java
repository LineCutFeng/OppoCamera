package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextOcrComponent.kt */
/* loaded from: classes9.dex */
public final class twl extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ TextOcrComponent this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public twl(TextOcrComponent textOcrComponent) {
        super(1);
        this.this$0 = textOcrComponent;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        TextOcrComponent textOcrComponent = this.this$0;
        View view = textOcrComponent.b;
        if (view != null) {
            textOcrComponent.a(view);
        }
    }
}
