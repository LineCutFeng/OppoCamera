package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.menucontrol.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class mvf extends Lambda implements Function0<String> {
    final /* synthetic */ h $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mvf(h hVar) {
        super(0);
        this.$it = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collect] photoMenuPresent=" + this.$it;
    }
}
