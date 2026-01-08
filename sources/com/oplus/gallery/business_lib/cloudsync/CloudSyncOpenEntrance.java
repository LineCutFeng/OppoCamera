package com.oplus.gallery.business_lib.cloudsync;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CloudSyncOpenEntrance.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/business_lib/cloudsync/CloudSyncOpenEntrance;", "", "(Ljava/lang/String;I)V", "MAIN_TIP", "EMPTY", "SETTING", "OP_OLD_HIDDEN_COLLECTION", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CloudSyncOpenEntrance extends Enum<CloudSyncOpenEntrance> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CloudSyncOpenEntrance[] $VALUES;
    public static final CloudSyncOpenEntrance MAIN_TIP = new CloudSyncOpenEntrance("MAIN_TIP", 0);
    public static final CloudSyncOpenEntrance EMPTY = new CloudSyncOpenEntrance("EMPTY", 1);
    public static final CloudSyncOpenEntrance SETTING = new CloudSyncOpenEntrance("SETTING", 2);
    public static final CloudSyncOpenEntrance OP_OLD_HIDDEN_COLLECTION = new CloudSyncOpenEntrance("OP_OLD_HIDDEN_COLLECTION", 3);

    private static final /* synthetic */ CloudSyncOpenEntrance[] $values() {
        return new CloudSyncOpenEntrance[]{MAIN_TIP, EMPTY, SETTING, OP_OLD_HIDDEN_COLLECTION};
    }

    static {
        CloudSyncOpenEntrance[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CloudSyncOpenEntrance(String str, int i) {
    }

    public static EnumEntries<CloudSyncOpenEntrance> getEntries() {
        return $ENTRIES;
    }

    public static CloudSyncOpenEntrance valueOf(String str) {
        return (CloudSyncOpenEntrance) Enum.valueOf(CloudSyncOpenEntrance.class, str);
    }

    public static CloudSyncOpenEntrance[] values() {
        return (CloudSyncOpenEntrance[]) $VALUES.clone();
    }
}
