package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoViewModel.kt */
/* loaded from: classes7.dex */
public final class b3g extends Lambda implements Function0<String> {
    final /* synthetic */ v2h $dataSet;
    final /* synthetic */ int $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b3g(int i, v2h v2h) {
        super(0);
        this.$slot = i;
        this.$dataSet = v2h;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[PhotoMediaItemGetter] cannot get mediaItem cause slot not in data set , slot : " + this.$slot + " , data range : " + this.$dataSet.f11076a.c;
    }
}
