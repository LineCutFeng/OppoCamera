package com.oplus.interconnect.share.sdk.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ThumbnailTemplate.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/ThumbnailTemplate;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "THUMBNAIL_FULL_IMG", "THUMBNAIL_ROUND_CENTER_IMG", "THUMBNAIL_SQUARE_CENTER_IMG", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ThumbnailTemplate extends Enum<ThumbnailTemplate> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ThumbnailTemplate[] $VALUES;
    public static final ThumbnailTemplate THUMBNAIL_FULL_IMG = new ThumbnailTemplate("THUMBNAIL_FULL_IMG", 0, "full_img");
    public static final ThumbnailTemplate THUMBNAIL_ROUND_CENTER_IMG = new ThumbnailTemplate("THUMBNAIL_ROUND_CENTER_IMG", 1, "round_center_img");
    public static final ThumbnailTemplate THUMBNAIL_SQUARE_CENTER_IMG = new ThumbnailTemplate("THUMBNAIL_SQUARE_CENTER_IMG", 2, "square_center_img");
    private final String value;

    private static final /* synthetic */ ThumbnailTemplate[] $values() {
        return new ThumbnailTemplate[]{THUMBNAIL_FULL_IMG, THUMBNAIL_ROUND_CENTER_IMG, THUMBNAIL_SQUARE_CENTER_IMG};
    }

    static {
        ThumbnailTemplate[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ThumbnailTemplate(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<ThumbnailTemplate> getEntries() {
        return $ENTRIES;
    }

    public static ThumbnailTemplate valueOf(String str) {
        return (ThumbnailTemplate) Enum.valueOf(ThumbnailTemplate.class, str);
    }

    public static ThumbnailTemplate[] values() {
        return (ThumbnailTemplate[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
