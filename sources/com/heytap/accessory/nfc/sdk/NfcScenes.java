package com.heytap.accessory.nfc.sdk;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes6.dex */
public final class NfcScenes extends Enum<NfcScenes> {
    private static final /* synthetic */ NfcScenes[] b;
    private static final /* synthetic */ EnumEntries c;

    /* renamed from: a  reason: collision with root package name */
    private final int f1485a;
    public static final NfcScenes SYSTEM_SHARE = new NfcScenes("SYSTEM_SHARE", 0, 0);
    public static final NfcScenes GALLERY_SELECT = new NfcScenes("GALLERY_SELECT", 1, 1);
    public static final NfcScenes GALLERY_SHARE = new NfcScenes("GALLERY_SHARE", 2, 2);
    public static final NfcScenes OSHARE_SHARE = new NfcScenes("OSHARE_SHARE", 3, 3);

    static {
        NfcScenes[] a2 = a();
        b = a2;
        c = EnumEntriesKt.enumEntries(a2);
    }

    private NfcScenes(String str, int i, int i2) {
        this.f1485a = i2;
    }

    private static final /* synthetic */ NfcScenes[] a() {
        return new NfcScenes[]{SYSTEM_SHARE, GALLERY_SELECT, GALLERY_SHARE, OSHARE_SHARE};
    }

    public static EnumEntries<NfcScenes> getEntries() {
        return c;
    }

    public static NfcScenes valueOf(String str) {
        return (NfcScenes) Enum.valueOf(NfcScenes.class, str);
    }

    public static NfcScenes[] values() {
        return (NfcScenes[]) b.clone();
    }

    public final int getValue() {
        return this.f1485a;
    }
}
