package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import com.oplus.tblplayer.misc.MediaInfo;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/SelectedType;", "", "(Ljava/lang/String;I)V", "NONE", "PICTURE", MediaInfo.RENDERER_TYPE_TEXT, "BACKGROUND_COLOR", "TEXTURE", "COMPOSITION", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SelectedType extends Enum<SelectedType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SelectedType[] $VALUES;
    public static final SelectedType NONE = new SelectedType("NONE", 0);
    public static final SelectedType PICTURE = new SelectedType("PICTURE", 1);
    public static final SelectedType TEXT = new SelectedType(MediaInfo.RENDERER_TYPE_TEXT, 2);
    public static final SelectedType BACKGROUND_COLOR = new SelectedType("BACKGROUND_COLOR", 3);
    public static final SelectedType TEXTURE = new SelectedType("TEXTURE", 4);
    public static final SelectedType COMPOSITION = new SelectedType("COMPOSITION", 5);

    private static final /* synthetic */ SelectedType[] $values() {
        return new SelectedType[]{NONE, PICTURE, TEXT, BACKGROUND_COLOR, TEXTURE, COMPOSITION};
    }

    static {
        SelectedType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SelectedType(String str, int i) {
    }

    public static EnumEntries<SelectedType> getEntries() {
        return $ENTRIES;
    }

    public static SelectedType valueOf(String str) {
        return (SelectedType) Enum.valueOf(SelectedType.class, str);
    }

    public static SelectedType[] values() {
        return (SelectedType[]) $VALUES.clone();
    }
}
