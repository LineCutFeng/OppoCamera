package com.oplus.gallery.framework.abilities.download.networkrequest;

import android.content.Context;
import com.oplus.aiunit.vision.dea;
import com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkRequest.kt */
/* loaded from: classes9.dex */
public abstract class d<Param, T> extends NetworkRequest<Param, T> {
    private final NetworkRequest.HttpMethod requestType = NetworkRequest.HttpMethod.POST;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, dea dea) {
        super(context, dea);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final NetworkRequest.HttpMethod getRequestType() {
        return this.requestType;
    }
}
