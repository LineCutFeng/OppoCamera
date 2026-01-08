package com.oplus.gallery.framework.abilities.download.networkrequest;

import android.content.Context;
import com.oplus.aiunit.vision.dea;
import com.oplus.aiunit.vision.tu1;
import com.oplus.aiunit.vision.w48;
import com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkRequest.kt */
/* loaded from: classes9.dex */
public abstract class a<T> extends NetworkRequest<Map<String, ? extends Object>, T> {
    private final tu1<Map<String, Object>> requestParam;
    private final NetworkRequest.HttpMethod requestType;

    public /* synthetic */ a(Context context, dea dea, w48 w48, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, dea, (i & 4) != 0 ? null : w48);
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.tu1<java.util.Map<java.lang.String, java.lang.Object>>' to match base method */
    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final tu1<Map<String, ? extends Object>> getRequestParam() {
        return this.requestParam;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final NetworkRequest.HttpMethod getRequestType() {
        return this.requestType;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, dea dea, w48 w48) {
        super(context, dea);
        Intrinsics.checkNotNullParameter(context, "context");
        this.requestType = NetworkRequest.HttpMethod.GET;
        this.requestParam = w48;
    }
}
