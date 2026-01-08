package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: VideoCombineWorker.kt */
@SourceDebugExtension({"SMAP\nVideoCombineWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoCombineWorker.kt\ncom/oplus/gallery/plugins/slowmotion/video/VideoCombineWorker\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,208:1\n1282#2,2:209\n*S KotlinDebug\n*F\n+ 1 VideoCombineWorker.kt\ncom/oplus/gallery/plugins/slowmotion/video/VideoCombineWorker\n*L\n138#1:209,2\n*E\n"})
/* loaded from: classes10.dex */
public final class jcn {

    /* renamed from: a  reason: collision with root package name */
    public final List<File> f5842a;
    public final File b;

    public jcn(File file, List list) {
        Intrinsics.checkNotNullParameter(list, "files");
        Intrinsics.checkNotNullParameter(file, "outputFile");
        this.f5842a = list;
        this.b = file;
    }

    public static final long a(jcn jcn, MediaMuxer mediaMuxer, int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, File file, long j) {
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(file.getAbsolutePath());
        try {
            int b = b(mediaExtractor);
            if (b < 0) {
                cj0.f("VideoSplitWorker", "doWork: cannot find video track", null);
                mediaExtractor.release();
                return j;
            }
            mediaExtractor.selectTrack(b);
            c(mediaExtractor);
            long j2 = 0;
            int i2 = 0;
            do {
                byteBuffer.clear();
                int readSampleData = mediaExtractor.readSampleData(byteBuffer, 0);
                long sampleTime = mediaExtractor.getSampleTime();
                i2++;
                if (sampleTime < 0) {
                    break;
                }
                j2 = Math.max(j2, sampleTime);
                bufferInfo.set(0, readSampleData, j + sampleTime, mediaExtractor.getSampleFlags());
                mediaMuxer.writeSampleData(i, byteBuffer, bufferInfo);
            } while (mediaExtractor.advance());
            mediaExtractor.unselectTrack(b);
            return j + j2 + (j2 / ((long) (i2 - 1)));
        } finally {
            mediaExtractor.release();
        }
    }

    public static int b(MediaExtractor mediaExtractor) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(index)");
            String string = trackFormat.getString(IMediaFormat.KEY_MIME);
            Intrinsics.checkNotNull(string);
            if (StringsKt__StringsJVMKt.startsWith$default(string, "video/", false, 2, null)) {
                return i;
            }
        }
        return -1;
    }

    public static void c(MediaExtractor mediaExtractor) {
        boolean z;
        cj0.c("VideoSplitWorker", "seek: try seek to 0us");
        Integer[] numArr = {2, 1, 0};
        for (int i = 0; i < 3; i++) {
            mediaExtractor.seekTo(0, numArr[i].intValue());
            if (mediaExtractor.getSampleTime() >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return;
            }
        }
    }
}
