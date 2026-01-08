package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsFuncTask.kt */
/* loaded from: classes8.dex */
public final class ql extends Lambda implements Function0<List<? extends FuncItem>> {
    final /* synthetic */ rl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ql(rl rlVar) {
        super(0);
        this.this$0 = rlVar;
    }

    /* Return type fixed from 'java.util.List<com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final List<? extends FuncItem> invoke() {
        return this.this$0.g();
    }
}
