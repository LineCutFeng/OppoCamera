package com.oplus.gallery.photoeditor.editingvvm.inputarguments;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: InputArgumentsVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/inputarguments/FinishOperation;", "", "(Ljava/lang/String;I)V", "TO_PHOTO_PAGE", "TO_SHARE", "FINISH", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FinishOperation extends Enum<FinishOperation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FinishOperation[] $VALUES;
    public static final FinishOperation TO_PHOTO_PAGE = new FinishOperation("TO_PHOTO_PAGE", 0);
    public static final FinishOperation TO_SHARE = new FinishOperation("TO_SHARE", 1);
    public static final FinishOperation FINISH = new FinishOperation("FINISH", 2);

    private static final /* synthetic */ FinishOperation[] $values() {
        return new FinishOperation[]{TO_PHOTO_PAGE, TO_SHARE, FINISH};
    }

    static {
        FinishOperation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FinishOperation(String str, int i) {
    }

    public static EnumEntries<FinishOperation> getEntries() {
        return $ENTRIES;
    }

    public static FinishOperation valueOf(String str) {
        return (FinishOperation) Enum.valueOf(FinishOperation.class, str);
    }

    public static FinishOperation[] values() {
        return (FinishOperation[]) $VALUES.clone();
    }
}
