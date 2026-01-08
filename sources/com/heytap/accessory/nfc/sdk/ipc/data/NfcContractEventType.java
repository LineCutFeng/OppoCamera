package com.heytap.accessory.nfc.sdk.ipc.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes6.dex */
public final class NfcContractEventType extends Enum<NfcContractEventType> {
    public static final NfcContractEventType CONTRACT_START = new NfcContractEventType("CONTRACT_START", 0, 1);
    private static final /* synthetic */ NfcContractEventType[] b;
    private static final /* synthetic */ EnumEntries c;

    /* renamed from: a  reason: collision with root package name */
    private final int f1488a;

    static {
        NfcContractEventType[] a2 = a();
        b = a2;
        c = EnumEntriesKt.enumEntries(a2);
    }

    private NfcContractEventType(String str, int i, int i2) {
        this.f1488a = i2;
    }

    private static final /* synthetic */ NfcContractEventType[] a() {
        return new NfcContractEventType[]{CONTRACT_START};
    }

    public static EnumEntries<NfcContractEventType> getEntries() {
        return c;
    }

    public static NfcContractEventType valueOf(String str) {
        return (NfcContractEventType) Enum.valueOf(NfcContractEventType.class, str);
    }

    public static NfcContractEventType[] values() {
        return (NfcContractEventType[]) b.clone();
    }

    public final int getValue() {
        return this.f1488a;
    }
}
