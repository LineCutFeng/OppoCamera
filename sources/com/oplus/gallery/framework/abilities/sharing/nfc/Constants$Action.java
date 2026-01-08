package com.oplus.gallery.framework.abilities.sharing.nfc;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Constants.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/oplus/gallery/framework/abilities/sharing/nfc/Constants$Action", "", "Lcom/oplus/gallery/framework/abilities/sharing/nfc/Constants$Action;", "<init>", "(Ljava/lang/String;I)V", "INTERCONNECT", "SHARE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class Constants$Action extends Enum<Constants$Action> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Constants$Action[] $VALUES;
    public static final Constants$Action INTERCONNECT = new Constants$Action("INTERCONNECT", 0);
    public static final Constants$Action SHARE = new Constants$Action("SHARE", 1);

    private static final /* synthetic */ Constants$Action[] $values() {
        return new Constants$Action[]{INTERCONNECT, SHARE};
    }

    static {
        Constants$Action[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Constants$Action(String str, int i) {
    }

    public static EnumEntries<Constants$Action> getEntries() {
        return $ENTRIES;
    }

    public static Constants$Action valueOf(String str) {
        return (Constants$Action) Enum.valueOf(Constants$Action.class, str);
    }

    public static Constants$Action[] values() {
        return (Constants$Action[]) $VALUES.clone();
    }
}
