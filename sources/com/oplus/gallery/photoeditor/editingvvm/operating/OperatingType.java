package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/OperatingType;", "", "applyEffect", "", "applyRecord", "undoEffect", "(Ljava/lang/String;IZZZ)V", "getApplyEffect", "()Z", "getApplyRecord", "getUndoEffect", "RECORD_AND_EFFECT", "ONLY_EFFECT", "ONLY_RECORD", "ONLY_UNDO_EFFECT", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OperatingType extends Enum<OperatingType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperatingType[] $VALUES;
    private final boolean applyEffect;
    private final boolean applyRecord;
    private final boolean undoEffect;
    public static final OperatingType RECORD_AND_EFFECT = new OperatingType("RECORD_AND_EFFECT", 0, true, true, false);
    public static final OperatingType ONLY_EFFECT = new OperatingType("ONLY_EFFECT", 1, true, false, false);
    public static final OperatingType ONLY_RECORD = new OperatingType("ONLY_RECORD", 2, false, true, false);
    @Deprecated(message = "弃用")
    public static final OperatingType ONLY_UNDO_EFFECT = new OperatingType("ONLY_UNDO_EFFECT", 3, false, false, true);

    private static final /* synthetic */ OperatingType[] $values() {
        return new OperatingType[]{RECORD_AND_EFFECT, ONLY_EFFECT, ONLY_RECORD, ONLY_UNDO_EFFECT};
    }

    static {
        OperatingType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OperatingType(String str, int i, boolean z, boolean z2, boolean z3) {
        this.applyEffect = z;
        this.applyRecord = z2;
        this.undoEffect = z3;
    }

    public static EnumEntries<OperatingType> getEntries() {
        return $ENTRIES;
    }

    public static OperatingType valueOf(String str) {
        return (OperatingType) Enum.valueOf(OperatingType.class, str);
    }

    public static OperatingType[] values() {
        return (OperatingType[]) $VALUES.clone();
    }

    public final boolean getApplyEffect() {
        return this.applyEffect;
    }

    public final boolean getApplyRecord() {
        return this.applyRecord;
    }

    public final boolean getUndoEffect() {
        return this.undoEffect;
    }
}
