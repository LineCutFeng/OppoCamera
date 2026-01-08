package com.oplus.gallery.framework.abilities.basecloudability.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EnvConfig.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/basecloudability/base/EnvConfig;", "", "(Ljava/lang/String;I)V", "PROCESS_TEST", "RELEASE", "basecloudability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class EnvConfig extends Enum<EnvConfig> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnvConfig[] $VALUES;
    public static final EnvConfig PROCESS_TEST = new EnvConfig("PROCESS_TEST", 0);
    public static final EnvConfig RELEASE = new EnvConfig("RELEASE", 1);

    private static final /* synthetic */ EnvConfig[] $values() {
        return new EnvConfig[]{PROCESS_TEST, RELEASE};
    }

    static {
        EnvConfig[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EnvConfig(String str, int i) {
    }

    public static EnumEntries<EnvConfig> getEntries() {
        return $ENTRIES;
    }

    public static EnvConfig valueOf(String str) {
        return (EnvConfig) Enum.valueOf(EnvConfig.class, str);
    }

    public static EnvConfig[] values() {
        return (EnvConfig[]) $VALUES.clone();
    }
}
