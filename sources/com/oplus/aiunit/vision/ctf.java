package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFuncViewModel.kt */
/* loaded from: classes8.dex */
public final class ctf extends Lambda implements Function0<String> {
    final /* synthetic */ List<FuncItem> $appendFuncItems;
    final /* synthetic */ c this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ctf(c cVar, List<? extends FuncItem> list) {
        super(0);
        this.this$0 = cVar;
        this.$appendFuncItems = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onFuncDetectInfoChanged currentItems:" + this.this$0.A + ", appendFuncItems:" + this.$appendFuncItems;
    }
}
