package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingStatus.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/CompareTarget;", "", "(Ljava/lang/String;I)V", "PreEffect", "RecoverEffect", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CompareTarget extends Enum<CompareTarget> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CompareTarget[] $VALUES;
    public static final CompareTarget PreEffect = new CompareTarget("PreEffect", 0);
    public static final CompareTarget RecoverEffect = new CompareTarget("RecoverEffect", 1);

    private static final /* synthetic */ CompareTarget[] $values() {
        return new CompareTarget[]{PreEffect, RecoverEffect};
    }

    static {
        CompareTarget[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CompareTarget(String str, int i) {
    }

    public static EnumEntries<CompareTarget> getEntries() {
        return $ENTRIES;
    }

    public static CompareTarget valueOf(String str) {
        return (CompareTarget) Enum.valueOf(CompareTarget.class, str);
    }

    public static CompareTarget[] values() {
        return (CompareTarget[]) $VALUES.clone();
    }
}
