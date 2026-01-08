package com.oplus.gallery.videoeditor.utils;

import android.util.Size;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.xsk;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoResolutionType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u001b\b\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/videoeditor/utils/VideoResolutionType;", "", "", "width", "I", "getWidth", "()I", "height", "getHeight", "resolution", "getResolution", "minLen", "getMinLen", "maxLen", "getMaxLen", "<init>", "(Ljava/lang/String;III)V", "Companion", "b", "R_720P", "R_1080P", "R_2K", "R_2K_U", "R_3K", "R_4K", "R_4K_U", "R_6K", "R_8K", "R_8K_U", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class VideoResolutionType extends Enum<VideoResolutionType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VideoResolutionType[] $VALUES;
    private final int height;
    private final int maxLen;
    private final int minLen;
    private final int resolution;
    private final int width;
    public static final VideoResolutionType R_720P = new VideoResolutionType("R_720P", 0, VideoUtils.VIDEO_RESOLUTION_1280, 720);
    public static final VideoResolutionType R_1080P = new VideoResolutionType("R_1080P", 1, VideoUtils.VIDEO_RESOLUTION_1920, VideoUtils.VIDEO_RESOLUTION_1080);
    public static final VideoResolutionType R_2K = new VideoResolutionType("R_2K", 2, 2560, VideoUtils.VIDEO_RESOLUTION_1440);
    public static final VideoResolutionType R_2K_U = new VideoResolutionType("R_2K_U", 3, 2560, 2560);
    public static final VideoResolutionType R_3K = new VideoResolutionType("R_3K", 4, ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4);
    public static final VideoResolutionType R_4K = new VideoResolutionType("R_4K", 5, 3840, 2160);
    public static final VideoResolutionType R_4K_U = new VideoResolutionType("R_4K_U", 6, 3840, 3840);
    public static final VideoResolutionType R_6K = new VideoResolutionType("R_6K", 7, BmLocated.HALF_LEFT_BOTTOM, 3456);
    public static final VideoResolutionType R_8K = new VideoResolutionType("R_8K", 8, 7680, 4320);
    public static final VideoResolutionType R_8K_U = new VideoResolutionType("R_8K_U", 9, 8192, 4320);
    public static final b Companion = new b();
    private static final Lazy<List<VideoResolutionType>> standard$delegate = LazyKt.lazy(a.INSTANCE);

    /* compiled from: VideoResolutionType.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<List<? extends VideoResolutionType>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<com.oplus.gallery.videoeditor.utils.VideoResolutionType>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends VideoResolutionType> invoke() {
            return CollectionsKt.listOf((Object[]) new VideoResolutionType[]{VideoResolutionType.R_720P, VideoResolutionType.R_1080P, VideoResolutionType.R_2K, VideoResolutionType.R_4K, VideoResolutionType.R_8K});
        }
    }

    /* compiled from: VideoResolutionType.kt */
    /* loaded from: classes11.dex */
    public static final class b {
        public static VideoResolutionType a(Size size) {
            Object obj;
            boolean z;
            Intrinsics.checkNotNullParameter(size, "size");
            Iterator<E> it = VideoResolutionType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                VideoResolutionType videoResolutionType = (VideoResolutionType) obj;
                if (xsk.c(size) > videoResolutionType.getMaxLen() || xsk.d(size) > videoResolutionType.getMinLen()) {
                    z = false;
                    continue;
                } else {
                    z = true;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            VideoResolutionType videoResolutionType2 = (VideoResolutionType) obj;
            if (videoResolutionType2 == null) {
                return (VideoResolutionType) CollectionsKt.last((List<? extends Object>) VideoResolutionType.getEntries());
            }
            return videoResolutionType2;
        }
    }

    private static final /* synthetic */ VideoResolutionType[] $values() {
        return new VideoResolutionType[]{R_720P, R_1080P, R_2K, R_2K_U, R_3K, R_4K, R_4K_U, R_6K, R_8K, R_8K_U};
    }

    static {
        VideoResolutionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private VideoResolutionType(String str, int i, int i2, int i3) {
        this.width = i2;
        this.height = i3;
        this.resolution = i2 * i3;
        this.minLen = Math.min(i2, i3);
        this.maxLen = Math.max(i2, i3);
    }

    public static EnumEntries<VideoResolutionType> getEntries() {
        return $ENTRIES;
    }

    public static VideoResolutionType valueOf(String str) {
        return (VideoResolutionType) Enum.valueOf(VideoResolutionType.class, str);
    }

    public static VideoResolutionType[] values() {
        return (VideoResolutionType[]) $VALUES.clone();
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getMaxLen() {
        return this.maxLen;
    }

    public final int getMinLen() {
        return this.minLen;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final int getWidth() {
        return this.width;
    }
}
