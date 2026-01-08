package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GooglePassScanFuncFactory.kt */
/* loaded from: classes8.dex */
public final class b89 extends Lambda implements Function0<String> {
    final /* synthetic */ FuncItem.f $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b89(FuncItem.f fVar) {
        super(0);
        this.$it = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[queryGooglePassScanState] mediaItem state:" + this.$it;
    }
}
