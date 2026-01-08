package com.heytap.accessory.nfc.sdk;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes6.dex */
public final class NfcAction extends Enum<NfcAction> {
    public static final NfcAction INTERCONNECT = new NfcAction("INTERCONNECT", 0, 0);
    public static final NfcAction SHARE = new NfcAction("SHARE", 1, 1);
    private static final /* synthetic */ NfcAction[] b;
    private static final /* synthetic */ EnumEntries c;

    /* renamed from: a  reason: collision with root package name */
    private final int f1484a;

    static {
        NfcAction[] a2 = a();
        b = a2;
        c = EnumEntriesKt.enumEntries(a2);
    }

    private NfcAction(String str, int i, int i2) {
        this.f1484a = i2;
    }

    private static final /* synthetic */ NfcAction[] a() {
        return new NfcAction[]{INTERCONNECT, SHARE};
    }

    public static EnumEntries<NfcAction> getEntries() {
        return c;
    }

    public static NfcAction valueOf(String str) {
        return (NfcAction) Enum.valueOf(NfcAction.class, str);
    }

    public static NfcAction[] values() {
        return (NfcAction[]) b.clone();
    }

    public final int getValue() {
        return this.f1484a;
    }
}
