package com.oplus.gallery.framework.abilities.sharing.nfc;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Constants.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"com/oplus/gallery/framework/abilities/sharing/nfc/Constants$EventRoleType", "", "Lcom/oplus/gallery/framework/abilities/sharing/nfc/Constants$EventRoleType;", "", "type", "I", "getType", "()I", "<init>", "(Ljava/lang/String;II)V", "UNKNOWN", "SENDER", "RECEIVER", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class Constants$EventRoleType extends Enum<Constants$EventRoleType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Constants$EventRoleType[] $VALUES;
    private final int type;
    public static final Constants$EventRoleType UNKNOWN = new Constants$EventRoleType("UNKNOWN", 0, 0);
    public static final Constants$EventRoleType SENDER = new Constants$EventRoleType("SENDER", 1, 1);
    public static final Constants$EventRoleType RECEIVER = new Constants$EventRoleType("RECEIVER", 2, 2);

    private static final /* synthetic */ Constants$EventRoleType[] $values() {
        return new Constants$EventRoleType[]{UNKNOWN, SENDER, RECEIVER};
    }

    static {
        Constants$EventRoleType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Constants$EventRoleType(String str, int i, int i2) {
        this.type = i2;
    }

    public static EnumEntries<Constants$EventRoleType> getEntries() {
        return $ENTRIES;
    }

    public static Constants$EventRoleType valueOf(String str) {
        return (Constants$EventRoleType) Enum.valueOf(Constants$EventRoleType.class, str);
    }

    public static Constants$EventRoleType[] values() {
        return (Constants$EventRoleType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
