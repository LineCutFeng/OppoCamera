package com.oplus.aiunit.vision;

import com.coui.appcompat.toolbar.COUIToolbar;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationTopMenu.kt */
/* loaded from: classes9.dex */
public final class kkm extends Lambda implements Function0<String> {
    final /* synthetic */ oa1<COUIToolbar> $asyncObj;
    final /* synthetic */ List<Integer> $menuResId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kkm(oa1<COUIToolbar> oa1, List<Integer> list) {
        super(0);
        this.$asyncObj = oa1;
        this.$menuResId = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[preloadToolbar] preload asyncObj : " + this.$asyncObj + " , menuResId : " + this.$menuResId;
    }
}
