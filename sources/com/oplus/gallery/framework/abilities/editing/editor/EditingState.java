package com.oplus.gallery.framework.abilities.editing.editor;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditingState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/editing/editor/EditingState;", "", "(Ljava/lang/String;I)V", "PREVIEWING", "SEEKING", "STOPPREVIEWING", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class EditingState extends Enum<EditingState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EditingState[] $VALUES;
    public static final EditingState PREVIEWING = new EditingState("PREVIEWING", 0);
    public static final EditingState SEEKING = new EditingState("SEEKING", 1);
    public static final EditingState STOPPREVIEWING = new EditingState("STOPPREVIEWING", 2);

    private static final /* synthetic */ EditingState[] $values() {
        return new EditingState[]{PREVIEWING, SEEKING, STOPPREVIEWING};
    }

    static {
        EditingState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EditingState(String str, int i) {
    }

    public static EnumEntries<EditingState> getEntries() {
        return $ENTRIES;
    }

    public static EditingState valueOf(String str) {
        return (EditingState) Enum.valueOf(EditingState.class, str);
    }

    public static EditingState[] values() {
        return (EditingState[]) $VALUES.clone();
    }
}
