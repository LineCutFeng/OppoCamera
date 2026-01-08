package com.oplus.aiunit.vision;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.io.Closeable;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: VideoSplitWorker.kt */
@SourceDebugExtension({"SMAP\nVideoSplitWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoSplitWorker.kt\ncom/oplus/gallery/plugins/slowmotion/video/VideoSplitWorker\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,325:1\n1282#2,2:326\n*S KotlinDebug\n*F\n+ 1 VideoSplitWorker.kt\ncom/oplus/gallery/plugins/slowmotion/video/VideoSplitWorker\n*L\n223#1:326,2\n*E\n"})
/* loaded from: classes10.dex */
public final class hin {

    /* renamed from: a  reason: collision with root package name */
    public final File f5098a;
    public final File b;
    public final int c = 9;
    public final int d = 20;

    /* compiled from: VideoSplitWorker.kt */
    /* loaded from: classes10.dex */
    public static final class a implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        public final MediaMuxer f5099a;
        public final int b;
        public final File c;
        public boolean d;

        public a(MediaMuxer mediaMuxer, int i, File file) {
            Intrinsics.checkNotNullParameter(mediaMuxer, "mediaMuxer");
            Intrinsics.checkNotNullParameter(file, "outputFile");
            this.f5099a = mediaMuxer;
            this.b = i;
            this.c = file;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            Object obj;
            Object obj2;
            MediaMuxer mediaMuxer = this.f5099a;
            if (!this.d) {
                try {
                    Result.Companion companion = Result.Companion;
                    mediaMuxer.stop();
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r1 = Result.m102exceptionOrNullimpl(obj);
                if (r1 != null) {
                    cj0.f("VideoSplitWorker", "safeStop: stop MediaMuxer error", r1);
                }
                try {
                    mediaMuxer.release();
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                if (r0 != null) {
                    cj0.m("VideoSplitWorker", "safeRelease: release MediaMuxer error", r0);
                }
                this.d = true;
            }
        }
    }

    public hin(File file, File file2) {
        Intrinsics.checkNotNullParameter(file, "inputFile");
        Intrinsics.checkNotNullParameter(file2, "outputDir");
        this.f5098a = file;
        this.b = file2;
    }

    public static final a a(hin hin, MediaExtractor mediaExtractor, File file, String str, int i) {
        hin.getClass();
        File file2 = new File(file, str + "_slice_" + i + ".mp4");
        file2.delete();
        file2.createNewFile();
        MediaMuxer mediaMuxer = new MediaMuxer(file2.getAbsolutePath(), 0);
        int addTrack = mediaMuxer.addTrack(mediaExtractor.getTrackFormat(c(mediaExtractor)));
        mediaMuxer.setOrientationHint(mediaExtractor.getTrackFormat(c(mediaExtractor)).getInteger(IMediaFormat.KEY_ROTATION, 0));
        return new a(mediaMuxer, addTrack, file2);
    }

    public static final boolean b(hin hin, MediaExtractor mediaExtractor, long j) {
        Integer num;
        boolean z;
        hin.getClass();
        cj0.c("VideoSplitWorker", "seek: try seek to " + j + "us");
        Integer[] numArr = {2, 1, 0};
        int i = 0;
        while (true) {
            if (i >= 3) {
                num = null;
                break;
            }
            num = numArr[i];
            mediaExtractor.seekTo(j, num.intValue());
            if (mediaExtractor.getSampleTime() >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                break;
            }
            i++;
        }
        if (num != null) {
            return true;
        }
        return false;
    }

    public static int c(MediaExtractor mediaExtractor) {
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
}
