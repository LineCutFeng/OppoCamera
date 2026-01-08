package com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine;

import com.oplus.aiunit.vision.uma;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: State.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/ailighting/statemachine/State;", "", "Lcom/oplus/aiunit/vision/uma;", "<init>", "(Ljava/lang/String;I)V", "STATE_IDLE", "STATE_ANALYZE", "STATE_MATCH", "STATE_ERROR", "STATE_SUCCESS", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class State extends Enum<State> implements uma {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ State[] $VALUES;
    public static final State STATE_IDLE = new State("STATE_IDLE", 0);
    public static final State STATE_ANALYZE = new State("STATE_ANALYZE", 1);
    public static final State STATE_MATCH = new State("STATE_MATCH", 2);
    public static final State STATE_ERROR = new State("STATE_ERROR", 3);
    public static final State STATE_SUCCESS = new State("STATE_SUCCESS", 4);

    private static final /* synthetic */ State[] $values() {
        return new State[]{STATE_IDLE, STATE_ANALYZE, STATE_MATCH, STATE_ERROR, STATE_SUCCESS};
    }

    static {
        State[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private State(String str, int i) {
    }

    public static EnumEntries<State> getEntries() {
        return $ENTRIES;
    }

    public static State valueOf(String str) {
        return (State) Enum.valueOf(State.class, str);
    }

    public static State[] values() {
        return (State[]) $VALUES.clone();
    }
}
