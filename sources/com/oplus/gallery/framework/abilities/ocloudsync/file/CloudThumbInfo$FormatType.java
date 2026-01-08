package com.oplus.gallery.framework.abilities.ocloudsync.file;

import com.oplus.gallery.openabilitypage.SmartOpenProvider;
import com.oplus.tbluniformeditor.meicam.utils.NveEffectUtil;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CloudThumbInfo.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"com/oplus/gallery/framework/abilities/ocloudsync/file/CloudThumbInfo$FormatType", "", "Lcom/oplus/gallery/framework/abilities/ocloudsync/file/CloudThumbInfo$FormatType;", "", "formatType", "Ljava/lang/String;", "getFormatType", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "JPG", "BMP", SmartOpenProvider.SEARCH_RESULT_TYPE_SPECIAL, "PNG", "WEBP", "HEIC", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CloudThumbInfo$FormatType extends Enum<CloudThumbInfo$FormatType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CloudThumbInfo$FormatType[] $VALUES;
    private final String formatType;
    public static final CloudThumbInfo$FormatType JPG = new CloudThumbInfo$FormatType("JPG", 0, "jpg");
    public static final CloudThumbInfo$FormatType BMP = new CloudThumbInfo$FormatType("BMP", 1, "bmp");
    public static final CloudThumbInfo$FormatType GIF = new CloudThumbInfo$FormatType(SmartOpenProvider.SEARCH_RESULT_TYPE_SPECIAL, 2, "gif");
    public static final CloudThumbInfo$FormatType PNG = new CloudThumbInfo$FormatType("PNG", 3, NveEffectUtil.FILTER_PNG_SUFFIX);
    public static final CloudThumbInfo$FormatType WEBP = new CloudThumbInfo$FormatType("WEBP", 4, "webp");
    public static final CloudThumbInfo$FormatType HEIC = new CloudThumbInfo$FormatType("HEIC", 5, "heic");

    private static final /* synthetic */ CloudThumbInfo$FormatType[] $values() {
        return new CloudThumbInfo$FormatType[]{JPG, BMP, GIF, PNG, WEBP, HEIC};
    }

    static {
        CloudThumbInfo$FormatType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CloudThumbInfo$FormatType(String str, int i, String str2) {
        this.formatType = str2;
    }

    public static EnumEntries<CloudThumbInfo$FormatType> getEntries() {
        return $ENTRIES;
    }

    public static CloudThumbInfo$FormatType valueOf(String str) {
        return (CloudThumbInfo$FormatType) Enum.valueOf(CloudThumbInfo$FormatType.class, str);
    }

    public static CloudThumbInfo$FormatType[] values() {
        return (CloudThumbInfo$FormatType[]) $VALUES.clone();
    }

    public final String getFormatType() {
        return this.formatType;
    }
}
