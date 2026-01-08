package com.oplus.aiunit.core.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/core/data/ServiceType;", "", "pkgName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getPkgName", "()Ljava/lang/String;", "NONE", "AIUNIT", "OCRSERVICE", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ServiceType extends Enum<ServiceType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ServiceType[] $VALUES;
    private final String pkgName;
    public static final ServiceType NONE = new ServiceType("NONE", 0, "");
    public static final ServiceType AIUNIT = new ServiceType("AIUNIT", 1, "com.oplus.aiunit");
    public static final ServiceType OCRSERVICE = new ServiceType("OCRSERVICE", 2, ConfigKt.OCRSERVICE_PACKAGE_NAME);

    private static final /* synthetic */ ServiceType[] $values() {
        return new ServiceType[]{NONE, AIUNIT, OCRSERVICE};
    }

    static {
        ServiceType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ServiceType(String str, int i, String str2) {
        this.pkgName = str2;
    }

    public static EnumEntries<ServiceType> getEntries() {
        return $ENTRIES;
    }

    public static ServiceType valueOf(String str) {
        return (ServiceType) Enum.valueOf(ServiceType.class, str);
    }

    public static ServiceType[] values() {
        return (ServiceType[]) $VALUES.clone();
    }

    public final String getPkgName() {
        return this.pkgName;
    }
}
