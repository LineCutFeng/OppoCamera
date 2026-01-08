package com.oplus.gallery.photoeditor.editingvvm.beauty.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: InputFuncType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/beauty/data/InputFuncType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "EDIT", "AI_PHOTO", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InputFuncType extends Enum<InputFuncType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InputFuncType[] $VALUES;
    private final int value;
    public static final InputFuncType EDIT = new InputFuncType("EDIT", 0, 0);
    public static final InputFuncType AI_PHOTO = new InputFuncType("AI_PHOTO", 1, 1);

    private static final /* synthetic */ InputFuncType[] $values() {
        return new InputFuncType[]{EDIT, AI_PHOTO};
    }

    static {
        InputFuncType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private InputFuncType(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<InputFuncType> getEntries() {
        return $ENTRIES;
    }

    public static InputFuncType valueOf(String str) {
        return (InputFuncType) Enum.valueOf(InputFuncType.class, str);
    }

    public static InputFuncType[] values() {
        return (InputFuncType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
