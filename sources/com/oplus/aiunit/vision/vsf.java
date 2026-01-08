package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.factory.FlawFuncFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFuncViewModel.kt */
/* loaded from: classes8.dex */
public final class vsf extends Lambda implements Function0<pl[]> {
    final /* synthetic */ c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vsf(c cVar) {
        super(0);
        this.this$0 = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final pl[] invoke() {
        return new pl[]{new gxl(this.this$0.c), new y79(this.this$0.c.getContext()), new FlawFuncFactory(this.this$0.c), new y3i(this.this$0.c), new q79(this.this$0.c)};
    }
}
