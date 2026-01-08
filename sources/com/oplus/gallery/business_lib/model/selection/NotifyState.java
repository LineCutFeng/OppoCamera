package com.oplus.gallery.business_lib.model.selection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SelectionData.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business_lib/model/selection/NotifyState;", "", "(Ljava/lang/String;I)V", "PREVIEW", "END", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class NotifyState extends Enum<NotifyState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NotifyState[] $VALUES;
    public static final NotifyState PREVIEW = new NotifyState("PREVIEW", 0);
    public static final NotifyState END = new NotifyState("END", 1);

    private static final /* synthetic */ NotifyState[] $values() {
        return new NotifyState[]{PREVIEW, END};
    }

    static {
        NotifyState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private NotifyState(String str, int i) {
    }

    public static EnumEntries<NotifyState> getEntries() {
        return $ENTRIES;
    }

    public static NotifyState valueOf(String str) {
        return (NotifyState) Enum.valueOf(NotifyState.class, str);
    }

    public static NotifyState[] values() {
        return (NotifyState[]) $VALUES.clone();
    }
}
