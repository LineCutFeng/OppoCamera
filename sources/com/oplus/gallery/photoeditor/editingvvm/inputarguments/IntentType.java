package com.oplus.gallery.photoeditor.editingvvm.inputarguments;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: InputArgumentsVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/inputarguments/IntentType;", "", "(Ljava/lang/String;I)V", "FOR_RESULT", "FOR_LAUNCH_PHOTO_PAGE", "FOR_LAUNCH_SHARE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class IntentType extends Enum<IntentType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IntentType[] $VALUES;
    public static final IntentType FOR_RESULT = new IntentType("FOR_RESULT", 0);
    public static final IntentType FOR_LAUNCH_PHOTO_PAGE = new IntentType("FOR_LAUNCH_PHOTO_PAGE", 1);
    public static final IntentType FOR_LAUNCH_SHARE = new IntentType("FOR_LAUNCH_SHARE", 2);

    private static final /* synthetic */ IntentType[] $values() {
        return new IntentType[]{FOR_RESULT, FOR_LAUNCH_PHOTO_PAGE, FOR_LAUNCH_SHARE};
    }

    static {
        IntentType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private IntentType(String str, int i) {
    }

    public static EnumEntries<IntentType> getEntries() {
        return $ENTRIES;
    }

    public static IntentType valueOf(String str) {
        return (IntentType) Enum.valueOf(IntentType.class, str);
    }

    public static IntentType[] values() {
        return (IntentType[]) $VALUES.clone();
    }
}
