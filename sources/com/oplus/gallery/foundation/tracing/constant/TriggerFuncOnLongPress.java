package com.oplus.gallery.foundation.tracing.constant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PictureTrackConstant.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/foundation/tracing/constant/TriggerFuncOnLongPress;", "", "funcAction", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getFuncAction", "()Ljava/lang/String;", "FUNC_LIFT_SHIFT", "FUNC_PLAY_OLIVE", "FUNC_LIFT_SHIFT_AND_PLAY_OLIVE", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TriggerFuncOnLongPress extends Enum<TriggerFuncOnLongPress> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TriggerFuncOnLongPress[] $VALUES;
    private final String funcAction;
    public static final TriggerFuncOnLongPress FUNC_LIFT_SHIFT = new TriggerFuncOnLongPress("FUNC_LIFT_SHIFT", 0, "1");
    public static final TriggerFuncOnLongPress FUNC_PLAY_OLIVE = new TriggerFuncOnLongPress("FUNC_PLAY_OLIVE", 1, "2");
    public static final TriggerFuncOnLongPress FUNC_LIFT_SHIFT_AND_PLAY_OLIVE = new TriggerFuncOnLongPress("FUNC_LIFT_SHIFT_AND_PLAY_OLIVE", 2, "3");

    private static final /* synthetic */ TriggerFuncOnLongPress[] $values() {
        return new TriggerFuncOnLongPress[]{FUNC_LIFT_SHIFT, FUNC_PLAY_OLIVE, FUNC_LIFT_SHIFT_AND_PLAY_OLIVE};
    }

    static {
        TriggerFuncOnLongPress[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TriggerFuncOnLongPress(String str, int i, String str2) {
        this.funcAction = str2;
    }

    public static EnumEntries<TriggerFuncOnLongPress> getEntries() {
        return $ENTRIES;
    }

    public static TriggerFuncOnLongPress valueOf(String str) {
        return (TriggerFuncOnLongPress) Enum.valueOf(TriggerFuncOnLongPress.class, str);
    }

    public static TriggerFuncOnLongPress[] values() {
        return (TriggerFuncOnLongPress[]) $VALUES.clone();
    }

    public final String getFuncAction() {
        return this.funcAction;
    }
}
