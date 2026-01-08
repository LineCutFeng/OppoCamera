package com.oplus.gallery.business_lib.model.data.base.timeline;

import com.oplus.aiunit.vision.gam;
import com.oplus.gallery.business_lib.model.data.base.timeline.PickedDayAlbum;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedDayAlbum.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ List<gam> $nodes;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(List<gam> list) {
        super(0);
        this.$nodes = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getTimeNodes. second merge:");
        int i = PickedDayAlbum.Y;
        sb.append(PickedDayAlbum.a.a(this.$nodes));
        return sb.toString();
    }
}
