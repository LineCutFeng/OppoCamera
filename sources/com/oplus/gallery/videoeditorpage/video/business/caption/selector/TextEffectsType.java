package com.oplus.gallery.videoeditorpage.video.business.caption.selector;

import com.oplus.gallery.videoeditorpage.R$string;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TextEffectsSelector.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/selector/TextEffectsType;", "", "progressId", "", "nameResId", "(Ljava/lang/String;III)V", "getNameResId", "()I", "getProgressId", "TRANSPARENT", "THICKNESS", "BLUR", "ANGLE", "DISTANCE", "CORNERS", "MARGIN", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TextEffectsType extends Enum<TextEffectsType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TextEffectsType[] $VALUES;
    private final int nameResId;
    private final int progressId;
    public static final TextEffectsType TRANSPARENT = new TextEffectsType("TRANSPARENT", 0, 0, R$string.videoeditor_caption_text_transparent);
    public static final TextEffectsType THICKNESS = new TextEffectsType("THICKNESS", 1, 1, R$string.videoeditor_caption_text_thickness);
    public static final TextEffectsType BLUR = new TextEffectsType("BLUR", 2, 2, R$string.videoeditor_caption_text_blur);
    public static final TextEffectsType ANGLE = new TextEffectsType("ANGLE", 3, 3, R$string.videoeditor_caption_text_angle);
    public static final TextEffectsType DISTANCE = new TextEffectsType("DISTANCE", 4, 4, R$string.videoeditor_caption_text_distance);
    public static final TextEffectsType CORNERS = new TextEffectsType("CORNERS", 5, 5, R$string.videoeditor_caption_text_corners);
    public static final TextEffectsType MARGIN = new TextEffectsType("MARGIN", 6, 6, R$string.videoeditor_caption_text_margin);

    private static final /* synthetic */ TextEffectsType[] $values() {
        return new TextEffectsType[]{TRANSPARENT, THICKNESS, BLUR, ANGLE, DISTANCE, CORNERS, MARGIN};
    }

    static {
        TextEffectsType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TextEffectsType(String str, int i, int i2, int i3) {
        this.progressId = i2;
        this.nameResId = i3;
    }

    public static EnumEntries<TextEffectsType> getEntries() {
        return $ENTRIES;
    }

    public static TextEffectsType valueOf(String str) {
        return (TextEffectsType) Enum.valueOf(TextEffectsType.class, str);
    }

    public static TextEffectsType[] values() {
        return (TextEffectsType[]) $VALUES.clone();
    }

    public final int getNameResId() {
        return this.nameResId;
    }

    public final int getProgressId() {
        return this.progressId;
    }
}
