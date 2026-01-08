package com.oplus.aiunit.vision;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.oplus.aiunit.vision.sie;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: VideoDecoder.java */
/* loaded from: classes5.dex */
public final class kcn<T> implements hxi<T, Bitmap> {
    public static final sie<Long> d = new sie<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());
    public static final sie<Integer> e = new sie<>("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());
    public static final f f = new f();
    public static final List<String> g = Collections.unmodifiableList(Arrays.asList("TP1A", "TD1A.220804.031"));

    /* renamed from: a  reason: collision with root package name */
    public final e<T> f6260a;
    public final u42 b;
    public final f c = f;

    /* compiled from: VideoDecoder.java */
    /* loaded from: classes5.dex */
    public class a implements sie.b<Long> {

        /* renamed from: a  reason: collision with root package name */
        public final ByteBuffer f6261a = ByteBuffer.allocate(8);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [byte[], java.lang.Object, java.security.MessageDigest] */
        @Override // com.oplus.aiunit.vision.sie.b
        public final void a(@NonNull byte[] bArr, @NonNull Long l, @NonNull MessageDigest messageDigest) {
            Long l2 = l;
            messageDigest.update(bArr);
            synchronized (this.f6261a) {
                this.f6261a.position(0);
                messageDigest.update(this.f6261a.putLong(l2.longValue()).array());
            }
        }
    }

    /* compiled from: VideoDecoder.java */
    /* loaded from: classes5.dex */
    public class b implements sie.b<Integer> {

        /* renamed from: a  reason: collision with root package name */
        public final ByteBuffer f6262a = ByteBuffer.allocate(4);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [byte[], java.lang.Object, java.security.MessageDigest] */
        @Override // com.oplus.aiunit.vision.sie.b
        public final void a(@NonNull byte[] bArr, @NonNull Integer num, @NonNull MessageDigest messageDigest) {
            Integer num2 = num;
            if (num2 != null) {
                messageDigest.update(bArr);
                synchronized (this.f6262a) {
                    this.f6262a.position(0);
                    messageDigest.update(this.f6262a.putInt(num2.intValue()).array());
                }
            }
        }
    }

    /* compiled from: VideoDecoder.java */
    @RequiresApi(16)
    /* loaded from: classes5.dex */
    public static final class c implements e<AssetFileDescriptor> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.media.MediaExtractor, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.kcn.e
        public final void a(MediaExtractor mediaExtractor, AssetFileDescriptor assetFileDescriptor) {
            AssetFileDescriptor assetFileDescriptor2 = assetFileDescriptor;
            mediaExtractor.setDataSource(assetFileDescriptor2.getFileDescriptor(), assetFileDescriptor2.getStartOffset(), assetFileDescriptor2.getLength());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.media.MediaMetadataRetriever, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.kcn.e
        public final void b(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            AssetFileDescriptor assetFileDescriptor2 = assetFileDescriptor;
            mediaMetadataRetriever.setDataSource(assetFileDescriptor2.getFileDescriptor(), assetFileDescriptor2.getStartOffset(), assetFileDescriptor2.getLength());
        }
    }

    /* compiled from: VideoDecoder.java */
    @RequiresApi(23)
    /* loaded from: classes5.dex */
    public static final class d implements e<ByteBuffer> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.media.MediaExtractor, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.kcn.e
        public final void a(MediaExtractor mediaExtractor, ByteBuffer byteBuffer) {
            mediaExtractor.setDataSource(new lcn(byteBuffer));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.media.MediaMetadataRetriever, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.kcn.e
        public final void b(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new lcn(byteBuffer));
        }
    }

    /* compiled from: VideoDecoder.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public interface e<T> {
        @RequiresApi(16)
        void a(MediaExtractor mediaExtractor, T t);

        void b(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    /* compiled from: VideoDecoder.java */
    @VisibleForTesting
    /* loaded from: classes5.dex */
    public static class f {
    }

    /* compiled from: VideoDecoder.java */
    /* loaded from: classes5.dex */
    public static final class g implements e<ParcelFileDescriptor> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.media.MediaExtractor, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.kcn.e
        @RequiresApi(16)
        public final void a(MediaExtractor mediaExtractor, ParcelFileDescriptor parcelFileDescriptor) {
            mediaExtractor.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.media.MediaMetadataRetriever, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.kcn.e
        public final void b(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    /* compiled from: VideoDecoder.java */
    /* loaded from: classes5.dex */
    public static final class h extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        public h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    public kcn(u42 u42, e<T> eVar) {
        this.b = u42;
        this.f6260a = eVar;
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.hxi
    public final zwi<Bitmap> a(@NonNull T t, int i, int i2, @NonNull uie uie) {
        long longValue = ((Long) uie.c(d)).longValue();
        if (longValue >= 0 || longValue == -1) {
            Integer num = (Integer) uie.c(e);
            if (num == null) {
                num = 2;
            }
            DownsampleStrategy downsampleStrategy = (DownsampleStrategy) uie.c(DownsampleStrategy.f);
            if (downsampleStrategy == null) {
                downsampleStrategy = DownsampleStrategy.e;
            }
            this.c.getClass();
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                this.f6260a.b(mediaMetadataRetriever, t);
                Bitmap c2 = c(t, mediaMetadataRetriever, longValue, num.intValue(), i, i2, downsampleStrategy);
                mediaMetadataRetriever.close();
                return h52.b(c2, this.b);
            } catch (Throwable th) {
                mediaMetadataRetriever.close();
                throw th;
            }
        } else {
            throw new IllegalArgumentException(aw.a("Requested frame must be non-negative, or DEFAULT_FRAME, given: ", longValue));
        }
    }

    @Override // com.oplus.aiunit.vision.hxi
    public final boolean b(@NonNull T t, @NonNull uie uie) {
        return true;
    }

    @Nullable
    public final Bitmap c(@NonNull T t, MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, DownsampleStrategy downsampleStrategy) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        MediaExtractor mediaExtractor;
        Throwable th;
        String str = Build.DEVICE;
        boolean z5 = false;
        if (str == null || !str.matches(".+_cheets|cheets_.+")) {
            z = false;
        } else {
            z = true;
        }
        Bitmap bitmap = null;
        if (z) {
            try {
            } catch (Throwable th2) {
                th = th2;
                mediaExtractor = null;
            }
            if ("video/webm".equals(mediaMetadataRetriever.extractMetadata(12))) {
                mediaExtractor = new MediaExtractor();
                try {
                    this.f6260a.a(mediaExtractor, t);
                    int trackCount = mediaExtractor.getTrackCount();
                    for (int i4 = 0; i4 < trackCount; i4++) {
                        if ("video/x-vnd.on2.vp8".equals(mediaExtractor.getTrackFormat(i4).getString(IMediaFormat.KEY_MIME))) {
                            mediaExtractor.release();
                            z2 = true;
                            break;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        if (Log.isLoggable("VideoDecoder", 3)) {
                            Log.d("VideoDecoder", "Exception trying to extract track info for a webm video on CrOS.", th);
                        }
                    } finally {
                        if (mediaExtractor != null) {
                            mediaExtractor.release();
                        }
                    }
                }
            }
        }
        z2 = false;
        if (!z2) {
            if (!(i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || downsampleStrategy == DownsampleStrategy.d)) {
                try {
                    int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                    int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                    int parseInt3 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
                    if (parseInt3 == 90 || parseInt3 == 270) {
                        parseInt2 = parseInt;
                        parseInt = parseInt2;
                    }
                    float b2 = downsampleStrategy.b(parseInt, parseInt2, i2, i3);
                    bitmap = mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(((float) parseInt) * b2), Math.round(b2 * ((float) parseInt2)));
                } catch (Throwable th4) {
                    if (Log.isLoggable("VideoDecoder", 3)) {
                        Log.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th4);
                    }
                }
            }
            if (bitmap == null) {
                bitmap = mediaMetadataRetriever.getFrameAtTime(j, i);
            }
            if (Build.MODEL.startsWith("Pixel") && Build.VERSION.SDK_INT == 33) {
                for (String str2 : g) {
                    if (Build.ID.startsWith(str2)) {
                        z3 = true;
                        break;
                    }
                }
            }
            z3 = false;
            if (z3) {
                try {
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(36);
                    String extractMetadata2 = mediaMetadataRetriever.extractMetadata(35);
                    int parseInt4 = Integer.parseInt(extractMetadata);
                    int parseInt5 = Integer.parseInt(extractMetadata2);
                    if ((parseInt4 == 7 || parseInt4 == 6) && parseInt5 == 6) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        if (Math.abs(Integer.parseInt(mediaMetadataRetriever.extractMetadata(24))) == 180) {
                            z5 = true;
                        }
                    }
                } catch (NumberFormatException unused) {
                    if (Log.isLoggable("VideoDecoder", 3)) {
                        Log.d("VideoDecoder", "Exception trying to extract HDR transfer function or rotation");
                    }
                }
                if (z5) {
                    if (Log.isLoggable("VideoDecoder", 3)) {
                        Log.d("VideoDecoder", "Applying HDR 180 deg thumbnail correction");
                    }
                    Matrix matrix = new Matrix();
                    matrix.postRotate(180.0f, ((float) bitmap.getWidth()) / 2.0f, ((float) bitmap.getHeight()) / 2.0f);
                    bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                }
            }
            if (bitmap != null) {
                return bitmap;
            }
            throw new h();
        }
        throw new IllegalStateException("Cannot decode VP8 video on CrOS.");
    }
}
