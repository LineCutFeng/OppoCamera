package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.o8k;
import com.oplus.aiunit.vision.pzk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class m1 extends Lambda implements Function0<String> {
    final /* synthetic */ j.c $key;
    final /* synthetic */ Object $payload;
    final /* synthetic */ o8k $session;
    final /* synthetic */ pzk<qlc> $snapshot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m1(j.c cVar, pzk<qlc> pzk, Object obj, o8k o8k) {
        super(0);
        this.$key = cVar;
        this.$snapshot = pzk;
        this.$payload = obj;
        this.$session = o8k;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadDataFromShare] load failed , cause snapshot not valid , key : " + this.$key + " , snapshot : " + this.$snapshot + " , payload : " + this.$payload + " , session : " + this.$session;
    }
}
