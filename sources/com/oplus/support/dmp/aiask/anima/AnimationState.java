package com.oplus.support.dmp.aiask.anima;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AnimationState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/support/dmp/aiask/anima/AnimationState;", "", "(Ljava/lang/String;I)V", "EXPANDED", "COLLAPSED", "EXPANDING", "COLLAPSING", "aiaskui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class AnimationState extends Enum<AnimationState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnimationState[] $VALUES;
    public static final AnimationState EXPANDED = new AnimationState("EXPANDED", 0);
    public static final AnimationState COLLAPSED = new AnimationState("COLLAPSED", 1);
    public static final AnimationState EXPANDING = new AnimationState("EXPANDING", 2);
    public static final AnimationState COLLAPSING = new AnimationState("COLLAPSING", 3);

    private static final /* synthetic */ AnimationState[] $values() {
        return new AnimationState[]{EXPANDED, COLLAPSED, EXPANDING, COLLAPSING};
    }

    static {
        AnimationState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AnimationState(String str, int i) {
    }

    public static EnumEntries<AnimationState> getEntries() {
        return $ENTRIES;
    }

    public static AnimationState valueOf(String str) {
        return (AnimationState) Enum.valueOf(AnimationState.class, str);
    }

    public static AnimationState[] values() {
        return (AnimationState[]) $VALUES.clone();
    }
}
