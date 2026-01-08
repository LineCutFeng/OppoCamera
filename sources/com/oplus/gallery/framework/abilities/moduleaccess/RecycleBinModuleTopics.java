package com.oplus.gallery.framework.abilities.moduleaccess;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IModuleAccessAbility.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/moduleaccess/RecycleBinModuleTopics;", "", "(Ljava/lang/String;I)V", "INSERT_RECYCLE_BIN", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class RecycleBinModuleTopics extends Enum<RecycleBinModuleTopics> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RecycleBinModuleTopics[] $VALUES;
    public static final RecycleBinModuleTopics INSERT_RECYCLE_BIN = new RecycleBinModuleTopics("INSERT_RECYCLE_BIN", 0);

    private static final /* synthetic */ RecycleBinModuleTopics[] $values() {
        return new RecycleBinModuleTopics[]{INSERT_RECYCLE_BIN};
    }

    static {
        RecycleBinModuleTopics[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RecycleBinModuleTopics(String str, int i) {
    }

    public static EnumEntries<RecycleBinModuleTopics> getEntries() {
        return $ENTRIES;
    }

    public static RecycleBinModuleTopics valueOf(String str) {
        return (RecycleBinModuleTopics) Enum.valueOf(RecycleBinModuleTopics.class, str);
    }

    public static RecycleBinModuleTopics[] values() {
        return (RecycleBinModuleTopics[]) $VALUES.clone();
    }
}
