package com.oplus.gallery.business.contentloading;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ContentRendererFactory.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business/contentloading/LayerType;", "", "(Ljava/lang/String;I)V", "Unspecified", "IndependentLayer", "MultiplexingLayer", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class LayerType extends Enum<LayerType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LayerType[] $VALUES;
    public static final LayerType Unspecified = new LayerType("Unspecified", 0);
    public static final LayerType IndependentLayer = new LayerType("IndependentLayer", 1);
    public static final LayerType MultiplexingLayer = new LayerType("MultiplexingLayer", 2);

    private static final /* synthetic */ LayerType[] $values() {
        return new LayerType[]{Unspecified, IndependentLayer, MultiplexingLayer};
    }

    static {
        LayerType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LayerType(String str, int i) {
    }

    public static EnumEntries<LayerType> getEntries() {
        return $ENTRIES;
    }

    public static LayerType valueOf(String str) {
        return (LayerType) Enum.valueOf(LayerType.class, str);
    }

    public static LayerType[] values() {
        return (LayerType[]) $VALUES.clone();
    }
}
