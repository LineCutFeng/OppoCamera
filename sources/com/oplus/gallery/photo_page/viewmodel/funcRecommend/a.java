package com.oplus.gallery.photo_page.viewmodel.funcRecommend;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFuncViewModel.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ List<FuncItem> $result;
    final /* synthetic */ c.a this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(c.a aVar, List<? extends FuncItem> list) {
        super(0);
        this.this$0 = aVar;
        this.$result = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "CachedFuncTask.onComplete, isCancelled:" + this.this$0.b + ", result:" + this.$result;
    }
}
