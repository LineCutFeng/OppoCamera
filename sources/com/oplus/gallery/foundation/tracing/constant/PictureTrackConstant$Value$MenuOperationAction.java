package com.oplus.gallery.foundation.tracing.constant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PictureTrackConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"com/oplus/gallery/foundation/tracing/constant/PictureTrackConstant$Value$MenuOperationAction", "", "Lcom/oplus/gallery/foundation/tracing/constant/PictureTrackConstant$Value$MenuOperationAction;", "", "actionCode", "Ljava/lang/String;", "getActionCode", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ENTER", "EXIT", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PictureTrackConstant$Value$MenuOperationAction extends Enum<PictureTrackConstant$Value$MenuOperationAction> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PictureTrackConstant$Value$MenuOperationAction[] $VALUES;
    public static final PictureTrackConstant$Value$MenuOperationAction ENTER = new PictureTrackConstant$Value$MenuOperationAction("ENTER", 0, "0");
    public static final PictureTrackConstant$Value$MenuOperationAction EXIT = new PictureTrackConstant$Value$MenuOperationAction("EXIT", 1, "1");
    private final String actionCode;

    private static final /* synthetic */ PictureTrackConstant$Value$MenuOperationAction[] $values() {
        return new PictureTrackConstant$Value$MenuOperationAction[]{ENTER, EXIT};
    }

    static {
        PictureTrackConstant$Value$MenuOperationAction[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PictureTrackConstant$Value$MenuOperationAction(String str, int i, String str2) {
        this.actionCode = str2;
    }

    public static EnumEntries<PictureTrackConstant$Value$MenuOperationAction> getEntries() {
        return $ENTRIES;
    }

    public static PictureTrackConstant$Value$MenuOperationAction valueOf(String str) {
        return (PictureTrackConstant$Value$MenuOperationAction) Enum.valueOf(PictureTrackConstant$Value$MenuOperationAction.class, str);
    }

    public static PictureTrackConstant$Value$MenuOperationAction[] values() {
        return (PictureTrackConstant$Value$MenuOperationAction[]) $VALUES.clone();
    }

    public final String getActionCode() {
        return this.actionCode;
    }
}
