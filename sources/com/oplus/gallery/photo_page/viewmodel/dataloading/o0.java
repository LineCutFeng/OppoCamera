package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.pzk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.z55;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class o0 extends Lambda implements Function0<z55<PhotoItemViewData>> {
    final /* synthetic */ pzk<qlc> $data;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o0(pzk<qlc> pzk) {
        super(0);
        this.$data = pzk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final z55<PhotoItemViewData> invoke() {
        return c2.a(this.$data);
    }
}
