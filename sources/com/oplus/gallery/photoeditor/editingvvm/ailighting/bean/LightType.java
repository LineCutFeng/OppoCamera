package com.oplus.gallery.photoeditor.editingvvm.ailighting.bean;

import androidx.annotation.StringRes;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LightType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/ailighting/bean/LightType;", "", "lightNameRes", "", "lightDescRes", "lightMatchFlawRes", "(Ljava/lang/String;IIII)V", "getLightDescRes", "()I", "getLightMatchFlawRes", "getLightNameRes", "BASIC", "OUTLINE", "NATURE", "FLASH", "STUDIO", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class LightType extends Enum<LightType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LightType[] $VALUES;
    private final int lightDescRes;
    private final int lightMatchFlawRes;
    private final int lightNameRes;
    public static final LightType BASIC = new LightType("BASIC", 0, R$string.picture3d_editor_text_ai_lighting_light_base, R$string.picture3d_editor_text_ai_lighting_light_base_desc, R$string.picture3d_editor_text_ai_lighting_analysis_photo_desc_5);
    public static final LightType OUTLINE = new LightType("OUTLINE", 1, R$string.picture3d_editor_text_ai_lighting_light_outline, R$string.picture3d_editor_text_ai_lighting_light_outline_desc, R$string.picture3d_editor_text_ai_lighting_analysis_photo_desc_3);
    public static final LightType NATURE = new LightType("NATURE", 2, R$string.picture3d_editor_text_ai_lighting_light_nature, R$string.picture3d_editor_text_ai_lighting_light_nature_desc, R$string.picture3d_editor_text_ai_lighting_analysis_photo_desc_1);
    public static final LightType FLASH = new LightType("FLASH", 3, R$string.picture3d_editor_text_ai_lighting_light_flash, R$string.picture3d_editor_text_ai_lighting_light_flash_desc, R$string.picture3d_editor_text_ai_lighting_analysis_photo_desc_2);
    public static final LightType STUDIO = new LightType("STUDIO", 4, R$string.picture3d_editor_text_ai_lighting_light_studio, R$string.picture3d_editor_text_ai_lighting_light_studio_desc, R$string.picture3d_editor_text_ai_lighting_analysis_photo_desc_4);

    private static final /* synthetic */ LightType[] $values() {
        return new LightType[]{BASIC, OUTLINE, NATURE, FLASH, STUDIO};
    }

    static {
        LightType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LightType(@StringRes String str, @StringRes int i, @StringRes int i2, int i3, int i4) {
        this.lightNameRes = i2;
        this.lightDescRes = i3;
        this.lightMatchFlawRes = i4;
    }

    public static EnumEntries<LightType> getEntries() {
        return $ENTRIES;
    }

    public static LightType valueOf(String str) {
        return (LightType) Enum.valueOf(LightType.class, str);
    }

    public static LightType[] values() {
        return (LightType[]) $VALUES.clone();
    }

    public final int getLightDescRes() {
        return this.lightDescRes;
    }

    public final int getLightMatchFlawRes() {
        return this.lightMatchFlawRes;
    }

    public final int getLightNameRes() {
        return this.lightNameRes;
    }
}
