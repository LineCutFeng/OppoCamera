package com.oplus.gallery.framework.abilities.editing.editor;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PipelineEditMode.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/editing/editor/PipelineEditMode;", "", "(Ljava/lang/String;I)V", "SDR_DISPLAY_MODE", "HDR_DISPLAY_COMBINE_MODE", "HDR_DISPLAY_INDEPENDENT_MODE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PipelineEditMode extends Enum<PipelineEditMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PipelineEditMode[] $VALUES;
    public static final PipelineEditMode SDR_DISPLAY_MODE = new PipelineEditMode("SDR_DISPLAY_MODE", 0);
    public static final PipelineEditMode HDR_DISPLAY_COMBINE_MODE = new PipelineEditMode("HDR_DISPLAY_COMBINE_MODE", 1);
    public static final PipelineEditMode HDR_DISPLAY_INDEPENDENT_MODE = new PipelineEditMode("HDR_DISPLAY_INDEPENDENT_MODE", 2);

    private static final /* synthetic */ PipelineEditMode[] $values() {
        return new PipelineEditMode[]{SDR_DISPLAY_MODE, HDR_DISPLAY_COMBINE_MODE, HDR_DISPLAY_INDEPENDENT_MODE};
    }

    static {
        PipelineEditMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PipelineEditMode(String str, int i) {
    }

    public static EnumEntries<PipelineEditMode> getEntries() {
        return $ENTRIES;
    }

    public static PipelineEditMode valueOf(String str) {
        return (PipelineEditMode) Enum.valueOf(PipelineEditMode.class, str);
    }

    public static PipelineEditMode[] values() {
        return (PipelineEditMode[]) $VALUES.clone();
    }
}
