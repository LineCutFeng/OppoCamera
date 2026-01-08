package com.heytap.accessory.nfc.sdk.ipc.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes6.dex */
public final class NfcEventRoleType extends Enum<NfcEventRoleType> {
    private static final /* synthetic */ NfcEventRoleType[] b;
    private static final /* synthetic */ EnumEntries c;

    /* renamed from: a  reason: collision with root package name */
    private final int f1491a;
    public static final NfcEventRoleType UNKNOWN = new NfcEventRoleType("UNKNOWN", 0, 0);
    public static final NfcEventRoleType SENDER = new NfcEventRoleType("SENDER", 1, 1);
    public static final NfcEventRoleType RECEIVER = new NfcEventRoleType("RECEIVER", 2, 2);

    static {
        NfcEventRoleType[] a2 = a();
        b = a2;
        c = EnumEntriesKt.enumEntries(a2);
    }

    private NfcEventRoleType(String str, int i, int i2) {
        this.f1491a = i2;
    }

    private static final /* synthetic */ NfcEventRoleType[] a() {
        return new NfcEventRoleType[]{UNKNOWN, SENDER, RECEIVER};
    }

    public static EnumEntries<NfcEventRoleType> getEntries() {
        return c;
    }

    public static NfcEventRoleType valueOf(String str) {
        return (NfcEventRoleType) Enum.valueOf(NfcEventRoleType.class, str);
    }

    public static NfcEventRoleType[] values() {
        return (NfcEventRoleType[]) b.clone();
    }

    public final int getValue() {
        return this.f1491a;
    }
}
