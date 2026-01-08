package com.oplus.gallery.photoeditor.editingvvm.transition;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransitionVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transition/TransitionState;", "", "(Ljava/lang/String;I)V", "UNINITIALIZED", "ENTER_START", "ENTER_END", "EXIT_START", "EXIT_END", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TransitionState extends Enum<TransitionState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransitionState[] $VALUES;
    public static final TransitionState UNINITIALIZED = new TransitionState("UNINITIALIZED", 0);
    public static final TransitionState ENTER_START = new TransitionState("ENTER_START", 1);
    public static final TransitionState ENTER_END = new TransitionState("ENTER_END", 2);
    public static final TransitionState EXIT_START = new TransitionState("EXIT_START", 3);
    public static final TransitionState EXIT_END = new TransitionState("EXIT_END", 4);

    private static final /* synthetic */ TransitionState[] $values() {
        return new TransitionState[]{UNINITIALIZED, ENTER_START, ENTER_END, EXIT_START, EXIT_END};
    }

    static {
        TransitionState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransitionState(String str, int i) {
    }

    public static EnumEntries<TransitionState> getEntries() {
        return $ENTRIES;
    }

    public static TransitionState valueOf(String str) {
        return (TransitionState) Enum.valueOf(TransitionState.class, str);
    }

    public static TransitionState[] values() {
        return (TransitionState[]) $VALUES.clone();
    }
}
