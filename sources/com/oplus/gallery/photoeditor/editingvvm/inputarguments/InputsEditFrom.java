package com.oplus.gallery.photoeditor.editingvvm.inputarguments;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: InputArgumentsVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/inputarguments/InputsEditFrom;", "", "(Ljava/lang/String;I)V", "SCREENSHOT", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InputsEditFrom extends Enum<InputsEditFrom> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InputsEditFrom[] $VALUES;
    public static final InputsEditFrom SCREENSHOT = new InputsEditFrom("SCREENSHOT", 0);

    private static final /* synthetic */ InputsEditFrom[] $values() {
        return new InputsEditFrom[]{SCREENSHOT};
    }

    static {
        InputsEditFrom[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private InputsEditFrom(String str, int i) {
    }

    public static EnumEntries<InputsEditFrom> getEntries() {
        return $ENTRIES;
    }

    public static InputsEditFrom valueOf(String str) {
        return (InputsEditFrom) Enum.valueOf(InputsEditFrom.class, str);
    }

    public static InputsEditFrom[] values() {
        return (InputsEditFrom[]) $VALUES.clone();
    }
}
