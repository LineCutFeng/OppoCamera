package com.oplus.gallery.framework.abilities.config;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ISettingsAbility.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/framework/abilities/config/SensitiveFuncBanItem;", "", "refuseTimeConfigId", "", "refuseCountConfigId", "bannedTimeConfigId", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBannedTimeConfigId", "()Ljava/lang/String;", "getRefuseCountConfigId", "getRefuseTimeConfigId", "AI_REPAIR", "AI_ELIMINATE", "IMAGE_QUALITY_ENHANCE", "AI_COMPOSITION", "AUTO_CORRECTION", "AI_BEST_TAKE", "AI_LIGHTING", "AI_REALME_EDIT_PIC", "COLLAGE_POPOUT", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class SensitiveFuncBanItem extends Enum<SensitiveFuncBanItem> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SensitiveFuncBanItem[] $VALUES;
    private final String bannedTimeConfigId;
    private final String refuseCountConfigId;
    private final String refuseTimeConfigId;
    public static final SensitiveFuncBanItem AI_REPAIR = new SensitiveFuncBanItem("AI_REPAIR", 0, "ai_repair_refuse_time", "ai_repair_refuse_count", "ai_repair_banned_time");
    public static final SensitiveFuncBanItem AI_ELIMINATE = new SensitiveFuncBanItem("AI_ELIMINATE", 1, "eliminate_refuse_time", "eliminate_refuse_count", "eliminate_banned_count");
    public static final SensitiveFuncBanItem IMAGE_QUALITY_ENHANCE = new SensitiveFuncBanItem("IMAGE_QUALITY_ENHANCE", 2, "image_quality_enhance_refuse_time", "image_quality_enhance_refuse_count", "image_quality_enhance_banned_time");
    public static final SensitiveFuncBanItem AI_COMPOSITION = new SensitiveFuncBanItem("AI_COMPOSITION", 3, "ai_composition_refuse_time", "ai_composition_refuse_count", "ai_composition_banned_time");
    public static final SensitiveFuncBanItem AUTO_CORRECTION = new SensitiveFuncBanItem("AUTO_CORRECTION", 4, "auto_correction_refuse_time", "auto_correction_refuse_count", "auto_correction_banned_time");
    public static final SensitiveFuncBanItem AI_BEST_TAKE = new SensitiveFuncBanItem("AI_BEST_TAKE", 5, "ai_best_take_refuse_time", "ai_best_take_refuse_count", "ai_best_take_banned_time");
    public static final SensitiveFuncBanItem AI_LIGHTING = new SensitiveFuncBanItem("AI_LIGHTING", 6, "ai_lighting_refuse_time", "ai_lighting_refuse_count", "ai_lighting_banned_time");
    public static final SensitiveFuncBanItem AI_REALME_EDIT_PIC = new SensitiveFuncBanItem("AI_REALME_EDIT_PIC", 7, "ai_realme_edit_pic_refuse_time", "ai_realme_edit_pic_refuse_count", "ai_realme_edit_pic_banned_time");
    public static final SensitiveFuncBanItem COLLAGE_POPOUT = new SensitiveFuncBanItem("COLLAGE_POPOUT", 8, "collage_popout_refuse_time", "collage_popout_refuse_count", "collage_popout_banned_time");

    private static final /* synthetic */ SensitiveFuncBanItem[] $values() {
        return new SensitiveFuncBanItem[]{AI_REPAIR, AI_ELIMINATE, IMAGE_QUALITY_ENHANCE, AI_COMPOSITION, AUTO_CORRECTION, AI_BEST_TAKE, AI_LIGHTING, AI_REALME_EDIT_PIC, COLLAGE_POPOUT};
    }

    static {
        SensitiveFuncBanItem[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SensitiveFuncBanItem(String str, int i, String str2, String str3, String str4) {
        this.refuseTimeConfigId = str2;
        this.refuseCountConfigId = str3;
        this.bannedTimeConfigId = str4;
    }

    public static EnumEntries<SensitiveFuncBanItem> getEntries() {
        return $ENTRIES;
    }

    public static SensitiveFuncBanItem valueOf(String str) {
        return (SensitiveFuncBanItem) Enum.valueOf(SensitiveFuncBanItem.class, str);
    }

    public static SensitiveFuncBanItem[] values() {
        return (SensitiveFuncBanItem[]) $VALUES.clone();
    }

    public final String getBannedTimeConfigId() {
        return this.bannedTimeConfigId;
    }

    public final String getRefuseCountConfigId() {
        return this.refuseCountConfigId;
    }

    public final String getRefuseTimeConfigId() {
        return this.refuseTimeConfigId;
    }
}
