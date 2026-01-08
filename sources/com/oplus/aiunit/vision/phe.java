package com.oplus.aiunit.vision;

import com.heytap.addon.screenshot.OplusLongshotCustomController;
import com.oplus.aiunit.vision.ohe;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OplusLongShotCustomControllerWrapper.kt */
/* loaded from: classes6.dex */
public final class phe extends Lambda implements Function0<OplusLongshotCustomController> {
    final /* synthetic */ String $source;
    final /* synthetic */ ohe this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public phe(ohe ohe, String str) {
        super(0);
        this.this$0 = ohe;
        this.$source = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final OplusLongshotCustomController invoke() {
        return new OplusLongshotCustomController(new ohe.c(), this.$source);
    }
}
