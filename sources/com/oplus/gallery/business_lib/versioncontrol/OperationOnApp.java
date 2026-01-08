package com.oplus.gallery.business_lib.versioncontrol;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperationOnApp.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/business_lib/versioncontrol/OperationOnApp;", "", "(Ljava/lang/String;I)V", "START", "UPDATE", "INSTALL", "ENABLE", "ERROR", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OperationOnApp extends Enum<OperationOnApp> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperationOnApp[] $VALUES;
    public static final OperationOnApp START = new OperationOnApp("START", 0);
    public static final OperationOnApp UPDATE = new OperationOnApp("UPDATE", 1);
    public static final OperationOnApp INSTALL = new OperationOnApp("INSTALL", 2);
    public static final OperationOnApp ENABLE = new OperationOnApp("ENABLE", 3);
    public static final OperationOnApp ERROR = new OperationOnApp("ERROR", 4);

    private static final /* synthetic */ OperationOnApp[] $values() {
        return new OperationOnApp[]{START, UPDATE, INSTALL, ENABLE, ERROR};
    }

    static {
        OperationOnApp[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OperationOnApp(String str, int i) {
    }

    public static EnumEntries<OperationOnApp> getEntries() {
        return $ENTRIES;
    }

    public static OperationOnApp valueOf(String str) {
        return (OperationOnApp) Enum.valueOf(OperationOnApp.class, str);
    }

    public static OperationOnApp[] values() {
        return (OperationOnApp[]) $VALUES.clone();
    }
}
