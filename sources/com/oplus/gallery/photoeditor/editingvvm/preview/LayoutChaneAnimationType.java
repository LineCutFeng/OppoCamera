package com.oplus.gallery.photoeditor.editingvvm.preview;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PreviewVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/preview/LayoutChaneAnimationType;", "", "(Ljava/lang/String;I)V", "REVERT", "EVOLUTION", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class LayoutChaneAnimationType extends Enum<LayoutChaneAnimationType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LayoutChaneAnimationType[] $VALUES;
    public static final LayoutChaneAnimationType REVERT = new LayoutChaneAnimationType("REVERT", 0);
    public static final LayoutChaneAnimationType EVOLUTION = new LayoutChaneAnimationType("EVOLUTION", 1);

    private static final /* synthetic */ LayoutChaneAnimationType[] $values() {
        return new LayoutChaneAnimationType[]{REVERT, EVOLUTION};
    }

    static {
        LayoutChaneAnimationType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LayoutChaneAnimationType(String str, int i) {
    }

    public static EnumEntries<LayoutChaneAnimationType> getEntries() {
        return $ENTRIES;
    }

    public static LayoutChaneAnimationType valueOf(String str) {
        return (LayoutChaneAnimationType) Enum.valueOf(LayoutChaneAnimationType.class, str);
    }

    public static LayoutChaneAnimationType[] values() {
        return (LayoutChaneAnimationType[]) $VALUES.clone();
    }
}
