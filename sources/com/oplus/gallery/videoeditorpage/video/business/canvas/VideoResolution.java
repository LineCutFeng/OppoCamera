package com.oplus.gallery.videoeditorpage.video.business.canvas;

import android.util.Size;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: VideoResolution.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B!\b\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/canvas/VideoResolution;", "", "", "aspectRatio", "Landroid/util/Size;", "calcSizeByMinPixels", "calcSizeByMaxPixels", "", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "", "minPixels", "I", "getMinPixels", "()I", "maxPixels", "getMaxPixels", "<init>", "(Ljava/lang/String;ILjava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "P480", "P720", "P1080", "K2", "K4", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nVideoResolution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoResolution.kt\ncom/oplus/gallery/videoeditorpage/video/business/canvas/VideoResolution\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
/* loaded from: classes11.dex */
public final class VideoResolution extends Enum<VideoResolution> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VideoResolution[] $VALUES;
    private final String label;
    private final int maxPixels;
    private final int minPixels;
    public static final VideoResolution P480 = new VideoResolution("P480", 0, "480p", 480, 854);
    public static final VideoResolution P720 = new VideoResolution("P720", 1, "720p", 720, VideoUtils.VIDEO_RESOLUTION_1280);
    public static final VideoResolution P1080 = new VideoResolution("P1080", 2, "1080p", VideoUtils.VIDEO_RESOLUTION_1080, VideoUtils.VIDEO_RESOLUTION_1920);
    public static final VideoResolution K2 = new VideoResolution("K2", 3, "2K", VideoUtils.VIDEO_RESOLUTION_1440, 2560);
    public static final VideoResolution K4 = new VideoResolution("K4", 4, "4K", 2160, 3840);
    public static final a Companion = new a();

    /* compiled from: VideoResolution.kt */
    @SourceDebugExtension({"SMAP\nVideoResolution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoResolution.kt\ncom/oplus/gallery/videoeditorpage/video/business/canvas/VideoResolution$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a {
    }

    private static final /* synthetic */ VideoResolution[] $values() {
        return new VideoResolution[]{P480, P720, P1080, K2, K4};
    }

    static {
        VideoResolution[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private VideoResolution(String str, int i, String str2, int i2, int i3) {
        this.label = str2;
        this.minPixels = i2;
        this.maxPixels = i3;
    }

    public static EnumEntries<VideoResolution> getEntries() {
        return $ENTRIES;
    }

    public static VideoResolution valueOf(String str) {
        return (VideoResolution) Enum.valueOf(VideoResolution.class, str);
    }

    public static VideoResolution[] values() {
        return (VideoResolution[]) $VALUES.clone();
    }

    public final Size calcSizeByMaxPixels(float f) {
        boolean z;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException("Aspect ratio must be greater than zero".toString());
        } else if (f <= 1.0f) {
            return new Size(MathKt.roundToInt(((float) this.maxPixels) * f), this.maxPixels);
        } else {
            int i = this.maxPixels;
            return new Size(i, MathKt.roundToInt(((float) i) / f));
        }
    }

    public final Size calcSizeByMinPixels(float f) {
        boolean z;
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException("Aspect ratio must be greater than zero".toString());
        } else if (f > 1.0f) {
            return new Size(MathKt.roundToInt(((float) this.minPixels) * f), this.minPixels);
        } else {
            int i = this.minPixels;
            return new Size(i, MathKt.roundToInt(((float) i) / f));
        }
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getMaxPixels() {
        return this.maxPixels;
    }

    public final int getMinPixels() {
        return this.minPixels;
    }
}
