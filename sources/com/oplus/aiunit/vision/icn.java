package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaMuxer;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoCombineWorker.kt */
@SourceDebugExtension({"SMAP\nVideoCombineWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoCombineWorker.kt\ncom/oplus/gallery/plugins/slowmotion/video/VideoCombineWorker$doCombine$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,208:1\n1864#2,3:209\n*S KotlinDebug\n*F\n+ 1 VideoCombineWorker.kt\ncom/oplus/gallery/plugins/slowmotion/video/VideoCombineWorker$doCombine$1\n*L\n57#1:209,3\n*E\n"})
/* loaded from: classes10.dex */
public final class icn extends Lambda implements Function0<Boolean> {
    final /* synthetic */ jcn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public icn(jcn jcn) {
        super(0);
        this.this$0 = jcn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Object obj;
        Object obj2;
        Object obj3;
        if (this.this$0.f5842a.isEmpty()) {
            return Boolean.FALSE;
        }
        int i = 0;
        MediaMuxer mediaMuxer = new MediaMuxer(this.this$0.b.getAbsolutePath(), 0);
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(((File) CollectionsKt.first((List<? extends Object>) this.this$0.f5842a)).getAbsolutePath());
        this.this$0.getClass();
        int addTrack = mediaMuxer.addTrack(mediaExtractor.getTrackFormat(jcn.b(mediaExtractor)));
        this.this$0.getClass();
        mediaMuxer.setOrientationHint(mediaExtractor.getTrackFormat(jcn.b(mediaExtractor)).getInteger(IMediaFormat.KEY_ROTATION, 0));
        mediaExtractor.release();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(4194304);
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        mediaMuxer.start();
        jcn jcn = this.this$0;
        try {
            Result.Companion companion = Result.Companion;
            long j = 0;
            for (Object obj4 : jcn.f5842a) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                File file = (File) obj4;
                cj0.c("VideoSplitWorker", "doCombine: combine video " + i + " ：" + file);
                Intrinsics.checkNotNullExpressionValue(allocateDirect, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
                j = jcn.a(jcn, mediaMuxer, addTrack, allocateDirect, bufferInfo, file, j);
                i = i2;
            }
            obj = Result.m99constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            cj0.f("VideoSplitWorker", "doCombine: ", r3);
        }
        obj = Boolean.FALSE;
        if (Result.m105isFailureimpl(obj)) {
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        this.this$0.getClass();
        try {
            mediaMuxer.stop();
            obj2 = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
        if (r0 != null) {
            cj0.f("VideoSplitWorker", "safeStop: stop MediaMuxer error", r0);
        }
        this.this$0.getClass();
        try {
            mediaMuxer.release();
            obj3 = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            obj3 = Result.m99constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable r02 = Result.m102exceptionOrNullimpl(obj3);
        if (r02 != null) {
            cj0.m("VideoSplitWorker", "safeRelease: release MediaMuxer error", r02);
        }
        return Boolean.valueOf(booleanValue);
    }
}
