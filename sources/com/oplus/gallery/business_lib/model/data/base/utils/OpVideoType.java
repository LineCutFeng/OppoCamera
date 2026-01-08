package com.oplus.gallery.business_lib.model.data.base.utils;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.zr2;
import com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OpVideoType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0015\b\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/business_lib/model/data/base/utils/OpVideoType;", "", "", "exifTag", "Ljava/lang/String;", "getExifTag", "()Ljava/lang/String;", "setExifTag", "(Ljava/lang/String;)V", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "UNKNOWN", "TIME_LAPSE", "SLOW_MOTION", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class OpVideoType extends Enum<OpVideoType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OpVideoType[] $VALUES;
    private static final float FAST_VIDEO_MIN_PLAY_SPEED = 3.0f;
    private static final float SLOW_MOTION_VIDEO_MAX_PLAY_SPEED = 0.33333334f;
    private static final String TAG = "OpVideoType";
    private String exifTag;
    public static final OpVideoType UNKNOWN = new OpVideoType("UNKNOWN", 0, null, 1, null);
    public static final OpVideoType TIME_LAPSE = new OpVideoType("TIME_LAPSE", 1, "Oplus_8");
    public static final OpVideoType SLOW_MOTION = new OpVideoType("SLOW_MOTION", 2, null, 1, null);
    public static final a Companion = new a();

    /* compiled from: OpVideoType.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    private static final /* synthetic */ OpVideoType[] $values() {
        return new OpVideoType[]{UNKNOWN, TIME_LAPSE, SLOW_MOTION};
    }

    static {
        OpVideoType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OpVideoType(String str, int i, String str2) {
        this.exifTag = str2;
    }

    @JvmStatic
    public static final OpVideoType from(IMediaMetadataRetriever iMediaMetadataRetriever) {
        String str;
        Companion.getClass();
        Intrinsics.checkNotNullParameter(iMediaMetadataRetriever, "retriever");
        String extractMetadata = iMediaMetadataRetriever.extractMetadata(25);
        String extractMetadata2 = iMediaMetadataRetriever.extractMetadata(9);
        String extractMetadata3 = iMediaMetadataRetriever.extractMetadata(32);
        zr2.e(xdo.a("from, captureFrameRate: ", extractMetadata, ", duration: ", extractMetadata2, ", frameCount: "), extractMetadata3, TAG, null);
        try {
            if (extractMetadata == null) {
                return UNKNOWN;
            }
            float parseFloat = Float.parseFloat(extractMetadata);
            if (extractMetadata3 == null) {
                return UNKNOWN;
            }
            long parseLong = Long.parseLong(extractMetadata3);
            if (extractMetadata2 == null) {
                return UNKNOWN;
            }
            float parseLong2 = (((float) parseLong) / (((float) Long.parseLong(extractMetadata2)) / 1000.0f)) / parseFloat;
            if (parseLong2 > 3.0f) {
                return TIME_LAPSE;
            }
            if (parseLong2 >= SLOW_MOTION_VIDEO_MAX_PLAY_SPEED) {
                return UNKNOWN;
            }
            OpVideoType opVideoType = SLOW_MOTION;
            if (Float.compare(120.0f, parseFloat) == 0) {
                str = "0slow_motion_hfr_120";
            } else {
                if (Float.compare(240.0f, parseFloat) != 0 && Float.compare(480.0f, parseFloat) == 0) {
                    str = "0slow_motion_hfr_480";
                }
                str = "0slow_motion_hfr_240";
            }
            opVideoType.setExifTag("Oplus_" + str + ":0,0,0,0");
            return opVideoType;
        } catch (NumberFormatException e) {
            kg8.K(TAG, "from, e: " + e, null);
            return UNKNOWN;
        }
    }

    public static EnumEntries<OpVideoType> getEntries() {
        return $ENTRIES;
    }

    public static OpVideoType valueOf(String str) {
        return (OpVideoType) Enum.valueOf(OpVideoType.class, str);
    }

    public static OpVideoType[] values() {
        return (OpVideoType[]) $VALUES.clone();
    }

    public final String getExifTag() {
        return this.exifTag;
    }

    public final void setExifTag(String str) {
        this.exifTag = str;
    }

    public /* synthetic */ OpVideoType(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 1) != 0 ? null : str2);
    }
}
