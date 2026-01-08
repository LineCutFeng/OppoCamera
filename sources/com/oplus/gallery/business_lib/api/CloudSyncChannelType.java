package com.oplus.gallery.business_lib.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ICloudSyncProxyDM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/business_lib/api/CloudSyncChannelType;", "", "classPath", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getClassPath", "()Ljava/lang/String;", "OPLUS_CHANNEL", "GOOGLE_CHANNEL", "NONE_CHANNEL", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CloudSyncChannelType extends Enum<CloudSyncChannelType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CloudSyncChannelType[] $VALUES;
    private final String classPath;
    public static final CloudSyncChannelType OPLUS_CHANNEL = new CloudSyncChannelType("OPLUS_CHANNEL", 0, "com.oplus.gallery.framework.abilities.ocloudsync.OCloudSyncDM");
    public static final CloudSyncChannelType GOOGLE_CHANNEL = new CloudSyncChannelType("GOOGLE_CHANNEL", 1, "com.oplus.gallery.framework.abilities.gcloudsync.GCloudSyncDM");
    public static final CloudSyncChannelType NONE_CHANNEL = new CloudSyncChannelType("NONE_CHANNEL", 2, "");

    private static final /* synthetic */ CloudSyncChannelType[] $values() {
        return new CloudSyncChannelType[]{OPLUS_CHANNEL, GOOGLE_CHANNEL, NONE_CHANNEL};
    }

    static {
        CloudSyncChannelType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CloudSyncChannelType(String str, int i, String str2) {
        this.classPath = str2;
    }

    public static EnumEntries<CloudSyncChannelType> getEntries() {
        return $ENTRIES;
    }

    public static CloudSyncChannelType valueOf(String str) {
        return (CloudSyncChannelType) Enum.valueOf(CloudSyncChannelType.class, str);
    }

    public static CloudSyncChannelType[] values() {
        return (CloudSyncChannelType[]) $VALUES.clone();
    }

    public final String getClassPath() {
        return this.classPath;
    }
}
