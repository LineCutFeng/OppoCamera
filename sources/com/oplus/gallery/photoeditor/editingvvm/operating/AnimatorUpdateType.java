package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/AnimatorUpdateType;", "", "(Ljava/lang/String;I)V", "ENTERING", "EXITING", "RESET", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AnimatorUpdateType extends Enum<AnimatorUpdateType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnimatorUpdateType[] $VALUES;
    public static final AnimatorUpdateType ENTERING = new AnimatorUpdateType("ENTERING", 0);
    public static final AnimatorUpdateType EXITING = new AnimatorUpdateType("EXITING", 1);
    public static final AnimatorUpdateType RESET = new AnimatorUpdateType("RESET", 2);

    private static final /* synthetic */ AnimatorUpdateType[] $values() {
        return new AnimatorUpdateType[]{ENTERING, EXITING, RESET};
    }

    static {
        AnimatorUpdateType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AnimatorUpdateType(String str, int i) {
    }

    public static EnumEntries<AnimatorUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static AnimatorUpdateType valueOf(String str) {
        return (AnimatorUpdateType) Enum.valueOf(AnimatorUpdateType.class, str);
    }

    public static AnimatorUpdateType[] values() {
        return (AnimatorUpdateType[]) $VALUES.clone();
    }
}
