package com.oplus.travelengine.databroadcast;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: DataBroadcastEnum.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/travelengine/databroadcast/DataBroadcastEnum;", "", "processorType", "", "ruxKey", "", "metaDataKey", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getMetaDataKey", "()Ljava/lang/String;", "getProcessorType", "()I", "getRuxKey", "ADDRESS_FINDER", "INTELLIGENCE_ABILITY", "IM_NOTIFICATION", "IM_NOTIFICATION_CONFIG", "WECHAT_BIND_NOTIFY", "common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public enum DataBroadcastEnum {
    ADDRESS_FINDER(1, "addressFinder", "com.oplus.travelengine.sdk.metedata.ADDRESS_FINDER_LISTENER"),
    INTELLIGENCE_ABILITY(2, "intelligenceAbilityConfig", "com.oplus.travelengine.sdk.metedata.INTELLIGENCE_ABILITY_LISTENER"),
    IM_NOTIFICATION(3, null, null, 6, null),
    IM_NOTIFICATION_CONFIG(4, null, null, 6, null),
    WECHAT_BIND_NOTIFY(5, null, null, 6, null);
    
    private final String metaDataKey;
    private final int processorType;
    private final String ruxKey;

    DataBroadcastEnum(int i, String str, String str2) {
        this.processorType = i;
        this.ruxKey = str;
        this.metaDataKey = str2;
    }

    public final String getMetaDataKey() {
        return this.metaDataKey;
    }

    public final int getProcessorType() {
        return this.processorType;
    }

    public final String getRuxKey() {
        return this.ruxKey;
    }

    /* synthetic */ DataBroadcastEnum(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2);
    }
}
