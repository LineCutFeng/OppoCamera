package com.oplus.gallery.foundation.archv2.bus;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IBusSubscriber.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/archv2/bus/QoSLevel;", "", "(Ljava/lang/String;I)V", "LEVEL_ZERO", "LEVEL_ONE", "LEVEL_TWO", "libarchv2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class QoSLevel extends Enum<QoSLevel> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ QoSLevel[] $VALUES;
    public static final QoSLevel LEVEL_ZERO = new QoSLevel("LEVEL_ZERO", 0);
    public static final QoSLevel LEVEL_ONE = new QoSLevel("LEVEL_ONE", 1);
    public static final QoSLevel LEVEL_TWO = new QoSLevel("LEVEL_TWO", 2);

    private static final /* synthetic */ QoSLevel[] $values() {
        return new QoSLevel[]{LEVEL_ZERO, LEVEL_ONE, LEVEL_TWO};
    }

    static {
        QoSLevel[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private QoSLevel(String str, int i) {
    }

    public static EnumEntries<QoSLevel> getEntries() {
        return $ENTRIES;
    }

    public static QoSLevel valueOf(String str) {
        return (QoSLevel) Enum.valueOf(QoSLevel.class, str);
    }

    public static QoSLevel[] values() {
        return (QoSLevel[]) $VALUES.clone();
    }
}
