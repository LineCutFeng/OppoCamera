package com.oplus.gallery.business_lib.saver;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ISaveAble.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business_lib/saver/SaveErrorReason;", "", "(Ljava/lang/String;I)V", "NO_SPACE", "OTHER", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SaveErrorReason extends Enum<SaveErrorReason> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SaveErrorReason[] $VALUES;
    public static final SaveErrorReason NO_SPACE = new SaveErrorReason("NO_SPACE", 0);
    public static final SaveErrorReason OTHER = new SaveErrorReason("OTHER", 1);

    private static final /* synthetic */ SaveErrorReason[] $values() {
        return new SaveErrorReason[]{NO_SPACE, OTHER};
    }

    static {
        SaveErrorReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SaveErrorReason(String str, int i) {
    }

    public static EnumEntries<SaveErrorReason> getEntries() {
        return $ENTRIES;
    }

    public static SaveErrorReason valueOf(String str) {
        return (SaveErrorReason) Enum.valueOf(SaveErrorReason.class, str);
    }

    public static SaveErrorReason[] values() {
        return (SaveErrorReason[]) $VALUES.clone();
    }
}
