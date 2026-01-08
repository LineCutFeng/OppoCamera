package com.oplus.gallery.framework.abilities.sharing.nfc;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Constants.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\n¨\u0006\u000b"}, d2 = {"com/oplus/gallery/framework/abilities/sharing/nfc/Constants$ContractEventType", "", "Lcom/oplus/gallery/framework/abilities/sharing/nfc/Constants$ContractEventType;", "", "type", "I", "getType", "()I", "<init>", "(Ljava/lang/String;II)V", "CONTRACT_START", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class Constants$ContractEventType extends Enum<Constants$ContractEventType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Constants$ContractEventType[] $VALUES;
    public static final Constants$ContractEventType CONTRACT_START = new Constants$ContractEventType("CONTRACT_START", 0, 1);
    private final int type;

    private static final /* synthetic */ Constants$ContractEventType[] $values() {
        return new Constants$ContractEventType[]{CONTRACT_START};
    }

    static {
        Constants$ContractEventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Constants$ContractEventType(String str, int i, int i2) {
        this.type = i2;
    }

    public static EnumEntries<Constants$ContractEventType> getEntries() {
        return $ENTRIES;
    }

    public static Constants$ContractEventType valueOf(String str) {
        return (Constants$ContractEventType) Enum.valueOf(Constants$ContractEventType.class, str);
    }

    public static Constants$ContractEventType[] values() {
        return (Constants$ContractEventType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
