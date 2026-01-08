package com.oplus.gallery.business_lib.cloud;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransferPriority.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/business_lib/cloud/TransferPriority;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "MAX", "HIGH", "DEFAULT", "LOW", "MIN", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class TransferPriority extends Enum<TransferPriority> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransferPriority[] $VALUES;
    private final int value;
    public static final TransferPriority MAX = new TransferPriority("MAX", 0, 100000);
    public static final TransferPriority HIGH = new TransferPriority("HIGH", 1, 10000);
    public static final TransferPriority DEFAULT = new TransferPriority("DEFAULT", 2, 1000);
    public static final TransferPriority LOW = new TransferPriority("LOW", 3, 100);
    public static final TransferPriority MIN = new TransferPriority("MIN", 4, 10);

    private static final /* synthetic */ TransferPriority[] $values() {
        return new TransferPriority[]{MAX, HIGH, DEFAULT, LOW, MIN};
    }

    static {
        TransferPriority[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransferPriority(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<TransferPriority> getEntries() {
        return $ENTRIES;
    }

    public static TransferPriority valueOf(String str) {
        return (TransferPriority) Enum.valueOf(TransferPriority.class, str);
    }

    public static TransferPriority[] values() {
        return (TransferPriority[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
