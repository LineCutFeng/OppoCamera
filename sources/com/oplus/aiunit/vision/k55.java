package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataRepository.kt */
/* loaded from: classes9.dex */
public final class k55 extends Lambda implements Function0<a<qlc>> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ y45.b $this_run;
    final /* synthetic */ String $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k55(y45.b bVar, String str, Bundle bundle) {
        super(0);
        this.$this_run = bVar;
        this.$type = str;
        this.$bundle = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a<qlc> invoke() {
        return this.$this_run.b(this.$bundle, this.$type);
    }
}
