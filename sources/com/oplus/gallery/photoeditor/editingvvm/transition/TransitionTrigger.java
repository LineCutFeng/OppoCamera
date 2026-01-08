package com.oplus.gallery.photoeditor.editingvvm.transition;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransitionVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transition/TransitionTrigger;", "", "(Ljava/lang/String;I)V", "ENTER_TRANSITION_ON", "EXIT_TRANSITION_ON", "TRANSITION_OFF", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TransitionTrigger extends Enum<TransitionTrigger> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransitionTrigger[] $VALUES;
    public static final TransitionTrigger ENTER_TRANSITION_ON = new TransitionTrigger("ENTER_TRANSITION_ON", 0);
    public static final TransitionTrigger EXIT_TRANSITION_ON = new TransitionTrigger("EXIT_TRANSITION_ON", 1);
    public static final TransitionTrigger TRANSITION_OFF = new TransitionTrigger("TRANSITION_OFF", 2);

    private static final /* synthetic */ TransitionTrigger[] $values() {
        return new TransitionTrigger[]{ENTER_TRANSITION_ON, EXIT_TRANSITION_ON, TRANSITION_OFF};
    }

    static {
        TransitionTrigger[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TransitionTrigger(String str, int i) {
    }

    public static EnumEntries<TransitionTrigger> getEntries() {
        return $ENTRIES;
    }

    public static TransitionTrigger valueOf(String str) {
        return (TransitionTrigger) Enum.valueOf(TransitionTrigger.class, str);
    }

    public static TransitionTrigger[] values() {
        return (TransitionTrigger[]) $VALUES.clone();
    }
}
