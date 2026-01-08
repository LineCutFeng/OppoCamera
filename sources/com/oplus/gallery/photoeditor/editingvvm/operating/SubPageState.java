package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/SubPageState;", "", "(Ljava/lang/String;I)V", "ENTER", "CANCEL_EXIT", "CONFIRM_EXIT", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SubPageState extends Enum<SubPageState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SubPageState[] $VALUES;
    public static final SubPageState ENTER = new SubPageState("ENTER", 0);
    public static final SubPageState CANCEL_EXIT = new SubPageState("CANCEL_EXIT", 1);
    public static final SubPageState CONFIRM_EXIT = new SubPageState("CONFIRM_EXIT", 2);

    private static final /* synthetic */ SubPageState[] $values() {
        return new SubPageState[]{ENTER, CANCEL_EXIT, CONFIRM_EXIT};
    }

    static {
        SubPageState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SubPageState(String str, int i) {
    }

    public static EnumEntries<SubPageState> getEntries() {
        return $ENTRIES;
    }

    public static SubPageState valueOf(String str) {
        return (SubPageState) Enum.valueOf(SubPageState.class, str);
    }

    public static SubPageState[] values() {
        return (SubPageState[]) $VALUES.clone();
    }
}
