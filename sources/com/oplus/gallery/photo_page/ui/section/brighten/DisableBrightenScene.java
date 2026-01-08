package com.oplus.gallery.photo_page.ui.section.brighten;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/brighten/DisableBrightenScene;", "", "(Ljava/lang/String;I)V", "NONE", "PERMISSION_DIALOG_SHOWING", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class DisableBrightenScene extends Enum<DisableBrightenScene> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DisableBrightenScene[] $VALUES;
    public static final DisableBrightenScene NONE = new DisableBrightenScene("NONE", 0);
    public static final DisableBrightenScene PERMISSION_DIALOG_SHOWING = new DisableBrightenScene("PERMISSION_DIALOG_SHOWING", 1);

    private static final /* synthetic */ DisableBrightenScene[] $values() {
        return new DisableBrightenScene[]{NONE, PERMISSION_DIALOG_SHOWING};
    }

    static {
        DisableBrightenScene[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DisableBrightenScene(String str, int i) {
    }

    public static EnumEntries<DisableBrightenScene> getEntries() {
        return $ENTRIES;
    }

    public static DisableBrightenScene valueOf(String str) {
        return (DisableBrightenScene) Enum.valueOf(DisableBrightenScene.class, str);
    }

    public static DisableBrightenScene[] values() {
        return (DisableBrightenScene[]) $VALUES.clone();
    }
}
