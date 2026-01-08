package com.oplus.gallery.framework.editingability.pipeline.source;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: FramePipelineSource.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/editingability/pipeline/source/RenderCacheKeyType;", "", "(Ljava/lang/String;I)V", "DECODER", "EFFECT", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class RenderCacheKeyType extends Enum<RenderCacheKeyType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RenderCacheKeyType[] $VALUES;
    public static final RenderCacheKeyType DECODER = new RenderCacheKeyType("DECODER", 0);
    public static final RenderCacheKeyType EFFECT = new RenderCacheKeyType("EFFECT", 1);

    private static final /* synthetic */ RenderCacheKeyType[] $values() {
        return new RenderCacheKeyType[]{DECODER, EFFECT};
    }

    static {
        RenderCacheKeyType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RenderCacheKeyType(String str, int i) {
    }

    public static EnumEntries<RenderCacheKeyType> getEntries() {
        return $ENTRIES;
    }

    public static RenderCacheKeyType valueOf(String str) {
        return (RenderCacheKeyType) Enum.valueOf(RenderCacheKeyType.class, str);
    }

    public static RenderCacheKeyType[] values() {
        return (RenderCacheKeyType[]) $VALUES.clone();
    }
}
