package com.oplus.gallery.business_lib.cloudsync;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OnCloudSwitchListener.kt */
/* loaded from: classes8.dex */
public interface OnCloudSwitchListener {

    /* compiled from: OnCloudSwitchListener.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/business_lib/cloudsync/OnCloudSwitchListener$SwitchType;", "", "(Ljava/lang/String;I)V", "ALBUM_SYNC", "GPRS_SYNC", "ALLOW_BIG_FILE", "SLIMMING", "SHARED_ALBUM", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class SwitchType extends Enum<SwitchType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SwitchType[] $VALUES;
        public static final SwitchType ALBUM_SYNC = new SwitchType("ALBUM_SYNC", 0);
        public static final SwitchType GPRS_SYNC = new SwitchType("GPRS_SYNC", 1);
        public static final SwitchType ALLOW_BIG_FILE = new SwitchType("ALLOW_BIG_FILE", 2);
        public static final SwitchType SLIMMING = new SwitchType("SLIMMING", 3);
        public static final SwitchType SHARED_ALBUM = new SwitchType("SHARED_ALBUM", 4);

        private static final /* synthetic */ SwitchType[] $values() {
            return new SwitchType[]{ALBUM_SYNC, GPRS_SYNC, ALLOW_BIG_FILE, SLIMMING, SHARED_ALBUM};
        }

        static {
            SwitchType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private SwitchType(String str, int i) {
        }

        public static EnumEntries<SwitchType> getEntries() {
            return $ENTRIES;
        }

        public static SwitchType valueOf(String str) {
            return (SwitchType) Enum.valueOf(SwitchType.class, str);
        }

        public static SwitchType[] values() {
            return (SwitchType[]) $VALUES.clone();
        }
    }

    void a(SwitchType switchType, boolean z);
}
