package com.oplus.gallery.framework.abilities.editing.track;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IAvTrack.kt */
/* loaded from: classes9.dex */
public interface IAvTrack {

    /* compiled from: IAvTrack.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/editing/track/IAvTrack$AvTrackType;", "", "(Ljava/lang/String;I)V", "VIDEO", "AUDIO", "SUBTITLE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class AvTrackType extends Enum<AvTrackType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AvTrackType[] $VALUES;
        public static final AvTrackType VIDEO = new AvTrackType("VIDEO", 0);
        public static final AvTrackType AUDIO = new AvTrackType("AUDIO", 1);
        public static final AvTrackType SUBTITLE = new AvTrackType("SUBTITLE", 2);

        private static final /* synthetic */ AvTrackType[] $values() {
            return new AvTrackType[]{VIDEO, AUDIO, SUBTITLE};
        }

        static {
            AvTrackType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AvTrackType(String str, int i) {
        }

        public static EnumEntries<AvTrackType> getEntries() {
            return $ENTRIES;
        }

        public static AvTrackType valueOf(String str) {
            return (AvTrackType) Enum.valueOf(AvTrackType.class, str);
        }

        public static AvTrackType[] values() {
            return (AvTrackType[]) $VALUES.clone();
        }
    }
}
