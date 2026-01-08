package com.oplus.interconnect.share.sdk.data;

import com.oplus.interconnect.share.InternalSharedButtonParams;
import kotlin.Metadata;

/* compiled from: ButtonOptions.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toInternalButtonParams", "Lcom/oplus/interconnect/share/InternalSharedButtonParams;", "Lcom/oplus/interconnect/share/sdk/data/ButtonOptions;", "share-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ButtonOptionsKt {
    public static final InternalSharedButtonParams toInternalButtonParams(ButtonOptions buttonOptions) {
        InternalSharedButtonParams.Builder newBuilder = InternalSharedButtonParams.newBuilder();
        newBuilder.putAllButtonExtras(buttonOptions.getButtonExtras());
        return newBuilder.build();
    }
}
