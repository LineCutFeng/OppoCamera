package com.oplus.aiunit.vision.client;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DocRectificationClient.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/client/Rotate;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "R_O", "R_90", "R_180", "R_270", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class Rotate extends Enum<Rotate> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Rotate[] $VALUES;
    private final int value;
    public static final Rotate R_O = new Rotate("R_O", 0, 0);
    public static final Rotate R_90 = new Rotate("R_90", 1, 90);
    public static final Rotate R_180 = new Rotate("R_180", 2, 180);
    public static final Rotate R_270 = new Rotate("R_270", 3, 270);

    private static final /* synthetic */ Rotate[] $values() {
        return new Rotate[]{R_O, R_90, R_180, R_270};
    }

    static {
        Rotate[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Rotate(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<Rotate> getEntries() {
        return $ENTRIES;
    }

    public static Rotate valueOf(String str) {
        return (Rotate) Enum.valueOf(Rotate.class, str);
    }

    public static Rotate[] values() {
        return (Rotate[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
