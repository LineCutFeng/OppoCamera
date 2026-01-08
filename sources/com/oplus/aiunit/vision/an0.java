package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.task.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumViewModel.kt */
/* loaded from: classes8.dex */
public final class an0 extends Lambda implements Function0<Unit> {
    final /* synthetic */ vbb $oldViewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public an0(vbb vbb) {
        super(0);
        this.$oldViewData = vbb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        a aVar = this.$oldViewData.d;
        if (aVar != null) {
            aVar.i();
        }
        this.$oldViewData.d = null;
    }
}
