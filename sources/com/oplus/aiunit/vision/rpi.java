package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.g3d;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RemoteModelInfoManager.kt */
/* loaded from: classes8.dex */
public final class rpi extends Lambda implements Function0<String> {
    final /* synthetic */ List<g3d.a> $modelBeanList;
    final /* synthetic */ g3d $modelData;
    final /* synthetic */ uhe<g3d> $oplusResponseData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rpi(uhe<g3d> uhe, g3d g3d, List<g3d.a> list) {
        super(0);
        this.$oplusResponseData = uhe;
        this.$modelData = g3d;
        this.$modelBeanList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onSuccess, data error, data=" + this.$oplusResponseData + ", modelData=" + this.$modelData + ", modelBeanList=" + this.$modelBeanList;
    }
}
