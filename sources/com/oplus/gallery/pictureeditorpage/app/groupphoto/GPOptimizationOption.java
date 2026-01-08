package com.oplus.gallery.pictureeditorpage.app.groupphoto;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EditorGroupPhotoUIController.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/groupphoto/GPOptimizationOption;", "", "pos", "", "(Ljava/lang/String;II)V", "getPos", "()I", "OPTION_EXPRESSION", "OPTION_RESOLUTION", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class GPOptimizationOption extends Enum<GPOptimizationOption> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GPOptimizationOption[] $VALUES;
    public static final GPOptimizationOption OPTION_EXPRESSION = new GPOptimizationOption("OPTION_EXPRESSION", 0, 0);
    public static final GPOptimizationOption OPTION_RESOLUTION = new GPOptimizationOption("OPTION_RESOLUTION", 1, 1);
    private final int pos;

    private static final /* synthetic */ GPOptimizationOption[] $values() {
        return new GPOptimizationOption[]{OPTION_EXPRESSION, OPTION_RESOLUTION};
    }

    static {
        GPOptimizationOption[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private GPOptimizationOption(String str, int i, int i2) {
        this.pos = i2;
    }

    public static EnumEntries<GPOptimizationOption> getEntries() {
        return $ENTRIES;
    }

    public static GPOptimizationOption valueOf(String str) {
        return (GPOptimizationOption) Enum.valueOf(GPOptimizationOption.class, str);
    }

    public static GPOptimizationOption[] values() {
        return (GPOptimizationOption[]) $VALUES.clone();
    }

    public final int getPos() {
        return this.pos;
    }
}
