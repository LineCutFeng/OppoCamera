package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.mapability.IMapSdkInit$MapType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapSdkInitImpl.kt */
/* loaded from: classes9.dex */
public final class a8c extends Lambda implements Function0<String> {
    final /* synthetic */ IMapSdkInit$MapType $mapType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a8c(IMapSdkInit$MapType iMapSdkInit$MapType) {
        super(0);
        this.$mapType = iMapSdkInit$MapType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "Initialize NOT supported in Baidu failed, mapType " + this.$mapType;
    }
}
