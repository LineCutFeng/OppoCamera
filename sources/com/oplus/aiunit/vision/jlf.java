package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class jlf extends Lambda implements Function0<Unit> {
    final /* synthetic */ j this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jlf(j jVar) {
        super(0);
        this.this$0 = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        a8a a8a = this.this$0.k;
        if (a8a != null) {
            a8a.close();
        }
        eoa eoa = this.this$0.j;
        if (eoa != null) {
            eoa.close();
        }
        j jVar = this.this$0;
        jVar.k = null;
        jVar.j = null;
    }
}
