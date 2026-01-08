package com.oplus.vfxsdk.naive.coe.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: RotateMode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/vfxsdk/naive/coe/model/RotateMode;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "ROTATION_0", "ROTATION_90", "ROTATION_180", "ROTATION_270", "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RotateMode extends Enum<RotateMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RotateMode[] $VALUES;
    private final int value;
    public static final RotateMode ROTATION_0 = new RotateMode("ROTATION_0", 0, 0);
    public static final RotateMode ROTATION_90 = new RotateMode("ROTATION_90", 1, 1);
    public static final RotateMode ROTATION_180 = new RotateMode("ROTATION_180", 2, 2);
    public static final RotateMode ROTATION_270 = new RotateMode("ROTATION_270", 3, 3);

    private static final /* synthetic */ RotateMode[] $values() {
        return new RotateMode[]{ROTATION_0, ROTATION_90, ROTATION_180, ROTATION_270};
    }

    static {
        RotateMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RotateMode(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<RotateMode> getEntries() {
        return $ENTRIES;
    }

    public static RotateMode valueOf(String str) {
        return (RotateMode) Enum.valueOf(RotateMode.class, str);
    }

    public static RotateMode[] values() {
        return (RotateMode[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
