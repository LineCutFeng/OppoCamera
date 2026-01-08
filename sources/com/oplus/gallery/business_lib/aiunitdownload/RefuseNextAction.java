package com.oplus.gallery.business_lib.aiunitdownload;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EntranceListener.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business_lib/aiunitdownload/RefuseNextAction;", "", "(Ljava/lang/String;I)V", "ACTION_USE_MAGIC_ELIMINATE", "ACTION_USE_FACE_RESOLUTION", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class RefuseNextAction extends Enum<RefuseNextAction> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RefuseNextAction[] $VALUES;
    public static final RefuseNextAction ACTION_USE_MAGIC_ELIMINATE = new RefuseNextAction("ACTION_USE_MAGIC_ELIMINATE", 0);
    public static final RefuseNextAction ACTION_USE_FACE_RESOLUTION = new RefuseNextAction("ACTION_USE_FACE_RESOLUTION", 1);

    private static final /* synthetic */ RefuseNextAction[] $values() {
        return new RefuseNextAction[]{ACTION_USE_MAGIC_ELIMINATE, ACTION_USE_FACE_RESOLUTION};
    }

    static {
        RefuseNextAction[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RefuseNextAction(String str, int i) {
    }

    public static EnumEntries<RefuseNextAction> getEntries() {
        return $ENTRIES;
    }

    public static RefuseNextAction valueOf(String str) {
        return (RefuseNextAction) Enum.valueOf(RefuseNextAction.class, str);
    }

    public static RefuseNextAction[] values() {
        return (RefuseNextAction[]) $VALUES.clone();
    }
}
