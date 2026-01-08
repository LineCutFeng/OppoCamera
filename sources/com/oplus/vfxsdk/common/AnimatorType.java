package com.oplus.vfxsdk.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AbsAnimator.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/vfxsdk/common/AnimatorType;", "", "(Ljava/lang/String;I)V", "Animator", "Slot", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AnimatorType extends Enum<AnimatorType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnimatorType[] $VALUES;
    public static final AnimatorType Animator = new AnimatorType("Animator", 0);
    public static final AnimatorType Slot = new AnimatorType("Slot", 1);

    private static final /* synthetic */ AnimatorType[] $values() {
        return new AnimatorType[]{Animator, Slot};
    }

    static {
        AnimatorType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AnimatorType(String str, int i) {
    }

    public static EnumEntries<AnimatorType> getEntries() {
        return $ENTRIES;
    }

    public static AnimatorType valueOf(String str) {
        return (AnimatorType) Enum.valueOf(AnimatorType.class, str);
    }

    public static AnimatorType[] values() {
        return (AnimatorType[]) $VALUES.clone();
    }
}
