package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabFragment.kt */
/* loaded from: classes10.dex */
public final class iem extends Lambda implements Function0<a<qlc>> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ String $modelType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iem(String str, Bundle bundle) {
        super(0);
        this.$modelType = str;
        this.$bundle = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a<qlc> invoke() {
        return y45.c(this.$bundle, this.$modelType);
    }
}
