package com.oplus.gallery.business_lib.supertext;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SuperTextAbility.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/supertext/ImageEdgeState;", "", "(Ljava/lang/String;I)V", "AVAILABLE", "UNAVAILABLE", "UNSCANNED", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ImageEdgeState extends Enum<ImageEdgeState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ImageEdgeState[] $VALUES;
    public static final ImageEdgeState AVAILABLE = new ImageEdgeState("AVAILABLE", 0);
    public static final ImageEdgeState UNAVAILABLE = new ImageEdgeState("UNAVAILABLE", 1);
    public static final ImageEdgeState UNSCANNED = new ImageEdgeState("UNSCANNED", 2);

    private static final /* synthetic */ ImageEdgeState[] $values() {
        return new ImageEdgeState[]{AVAILABLE, UNAVAILABLE, UNSCANNED};
    }

    static {
        ImageEdgeState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ImageEdgeState(String str, int i) {
    }

    public static EnumEntries<ImageEdgeState> getEntries() {
        return $ENTRIES;
    }

    public static ImageEdgeState valueOf(String str) {
        return (ImageEdgeState) Enum.valueOf(ImageEdgeState.class, str);
    }

    public static ImageEdgeState[] values() {
        return (ImageEdgeState[]) $VALUES.clone();
    }
}
