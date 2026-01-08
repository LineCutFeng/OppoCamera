package com.oplus.gallery.frameextractor_lib;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Size;
import com.oplus.channel.client.data.Action;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.io.FileDescriptor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IMediaMetadataRetriever.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 %2\u00020\u0001:\u0002%&J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0007H&J*\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H&J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0007H\u0016J\b\u0010\u001a\u001a\u00020\u0003H&J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H&J \u0010\u001b\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\tH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0005H&¨\u0006'"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/IMediaMetadataRetriever;", "Ljava/lang/AutoCloseable;", "close", "", "extractMetadata", "", "keyCode", "", "getBitRate", "", "getCodecType", "getColorStandard", "getColorTransfer", "getFps", "", "getFrameAtTime", "Landroid/graphics/Bitmap;", "timeUs", "option", "getScaledFrameAtTime", "dstWidth", "dstHeight", "getVideoHeight", "getVideoResolution", "Landroid/util/Size;", "getVideoWidth", "release", "setDataSource", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "fd", "Ljava/io/FileDescriptor;", "offset", SearchProtocol.QUERY_LENGTH, "path", "Companion", "MediaMetadataRetrieverVendor", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public interface IMediaMetadataRetriever extends AutoCloseable {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int METADATA_KEY_VIDEO_CODEC_MIME_TYPE = 40;

    /* compiled from: IMediaMetadataRetriever.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/IMediaMetadataRetriever$Companion;", "", "()V", "METADATA_KEY_VIDEO_CODEC_MIME_TYPE", "", Action.LIFE_CIRCLE_VALUE_CREATE, "Lcom/oplus/gallery/frameextractor_lib/IMediaMetadataRetriever;", "mediaMetadataRetrieverVendor", "Lcom/oplus/gallery/frameextractor_lib/IMediaMetadataRetriever$MediaMetadataRetrieverVendor;", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int METADATA_KEY_VIDEO_CODEC_MIME_TYPE = 40;

        /* compiled from: IMediaMetadataRetriever.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes9.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MediaMetadataRetrieverVendor.values().length];
                try {
                    iArr[MediaMetadataRetrieverVendor.DEFAULT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MediaMetadataRetrieverVendor.TBL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public static /* synthetic */ IMediaMetadataRetriever create$default(Companion companion, MediaMetadataRetrieverVendor mediaMetadataRetrieverVendor, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaMetadataRetrieverVendor = MediaMetadataRetrieverVendor.DEFAULT;
            }
            return companion.create(mediaMetadataRetrieverVendor);
        }

        @JvmStatic
        public final IMediaMetadataRetriever create(MediaMetadataRetrieverVendor mediaMetadataRetrieverVendor) {
            Intrinsics.checkNotNullParameter(mediaMetadataRetrieverVendor, "mediaMetadataRetrieverVendor");
            int i = WhenMappings.$EnumSwitchMapping$0[mediaMetadataRetrieverVendor.ordinal()];
            if (i == 1) {
                return new MediaMetadataRetrieverWrapper();
            }
            if (i == 2) {
                return new TBLMediaMetadataRetrieverWrapper();
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* compiled from: IMediaMetadataRetriever.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        public static void close(IMediaMetadataRetriever iMediaMetadataRetriever) {
            iMediaMetadataRetriever.release();
        }

        public static long getBitRate(IMediaMetadataRetriever iMediaMetadataRetriever) {
            return 0;
        }

        public static String getCodecType(IMediaMetadataRetriever iMediaMetadataRetriever) {
            return "";
        }

        public static int getColorStandard(IMediaMetadataRetriever iMediaMetadataRetriever) {
            return 0;
        }

        public static int getColorTransfer(IMediaMetadataRetriever iMediaMetadataRetriever) {
            return 0;
        }

        public static float getFps(IMediaMetadataRetriever iMediaMetadataRetriever) {
            return 0.0f;
        }

        public static int getVideoHeight(IMediaMetadataRetriever iMediaMetadataRetriever) {
            return 0;
        }

        public static Size getVideoResolution(IMediaMetadataRetriever iMediaMetadataRetriever) {
            return null;
        }

        public static int getVideoWidth(IMediaMetadataRetriever iMediaMetadataRetriever) {
            return 0;
        }
    }

    /* compiled from: IMediaMetadataRetriever.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/frameextractor_lib/IMediaMetadataRetriever$MediaMetadataRetrieverVendor;", "", "(Ljava/lang/String;I)V", "DEFAULT", "TBL", "libframeextractor_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class MediaMetadataRetrieverVendor extends Enum<MediaMetadataRetrieverVendor> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MediaMetadataRetrieverVendor[] $VALUES;
        public static final MediaMetadataRetrieverVendor DEFAULT = new MediaMetadataRetrieverVendor("DEFAULT", 0);
        public static final MediaMetadataRetrieverVendor TBL = new MediaMetadataRetrieverVendor("TBL", 1);

        private static final /* synthetic */ MediaMetadataRetrieverVendor[] $values() {
            return new MediaMetadataRetrieverVendor[]{DEFAULT, TBL};
        }

        static {
            MediaMetadataRetrieverVendor[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MediaMetadataRetrieverVendor(String str, int i) {
        }

        public static EnumEntries<MediaMetadataRetrieverVendor> getEntries() {
            return $ENTRIES;
        }

        public static MediaMetadataRetrieverVendor valueOf(String str) {
            return (MediaMetadataRetrieverVendor) Enum.valueOf(MediaMetadataRetrieverVendor.class, str);
        }

        public static MediaMetadataRetrieverVendor[] values() {
            return (MediaMetadataRetrieverVendor[]) $VALUES.clone();
        }
    }

    @JvmStatic
    static IMediaMetadataRetriever create(MediaMetadataRetrieverVendor mediaMetadataRetrieverVendor) {
        return Companion.create(mediaMetadataRetrieverVendor);
    }

    @Override // java.lang.AutoCloseable
    void close();

    String extractMetadata(int i);

    long getBitRate();

    String getCodecType();

    int getColorStandard();

    int getColorTransfer();

    float getFps();

    Bitmap getFrameAtTime(long j, int i);

    Bitmap getScaledFrameAtTime(long j, int i, int i2, int i3);

    int getVideoHeight();

    Size getVideoResolution();

    int getVideoWidth();

    void release();

    void setDataSource(Context context, Uri uri);

    void setDataSource(FileDescriptor fileDescriptor);

    void setDataSource(FileDescriptor fileDescriptor, long j, long j2);

    void setDataSource(String str);
}
