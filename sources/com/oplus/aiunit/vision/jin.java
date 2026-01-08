package com.oplus.aiunit.vision;

import android.media.MediaExtractor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: VideoSplitWorker.kt */
@DebugMetadata(c = "com.oplus.gallery.plugins.slowmotion.video.VideoSplitWorker$split$1", f = "VideoSplitWorker.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {162, 191}, m = "invokeSuspend", n = {"$this$flow", "segmentIndex", "mediaMuxer", "frameCount", Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, "bufferInfo", "segKeyFrames", "sampleTime", "videoTrackIndex", "targetSegmentDuration", "segmentStartTimeUs", "canSplit", "segmentIndex", "mediaMuxer", "videoTrackIndex"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "J$0", "J$1", "I$1", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class jin extends SuspendLambda implements Function2<FlowCollector<? super File>, Continuation<? super Unit>, Object> {
    final /* synthetic */ MediaExtractor $extractor;
    final /* synthetic */ File $inputFile;
    final /* synthetic */ int $maxSliceCount;
    final /* synthetic */ File $outputDir;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ hin this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jin(hin hin, MediaExtractor mediaExtractor, int i, File file, File file2, Continuation<? super jin> continuation) {
        super(2, continuation);
        this.this$0 = hin;
        this.$extractor = mediaExtractor;
        this.$maxSliceCount = i;
        this.$outputDir = file;
        this.$inputFile = file2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        jin jin = new jin(this.this$0, this.$extractor, this.$maxSliceCount, this.$outputDir, this.$inputFile, continuation);
        jin.L$0 = obj;
        return jin;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0087 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x032a, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0333, code lost:
        r27 = r8;
        r8 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0397, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0398, code lost:
        r3 = r2;
        r4 = r7;
        r2 = r8;
        r8 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x040e, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0158, code lost:
        com.oplus.aiunit.vision.cj0.m(r8, "split: coroutine is inactive, break", null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x015e, code lost:
        r25 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x017b, code lost:
        com.oplus.aiunit.vision.cj0.m(r8, "split: sampleTime < 0, break", null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0261, code lost:
        com.oplus.aiunit.vision.cj0.c(r8, r34 + r7.element + r30 + r5.element + "us, frameCount:" + r9.element + ", keyFrames:" + r13.size());
        r35.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x029a, code lost:
        r2 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x029c, code lost:
        r3 = r2.c;
        r34.L$0 = r29;
        r34.L$1 = r7;
        r34.L$2 = r2;
        r34.L$3 = r9;
        r34.L$4 = r14;
        r34.L$5 = r28;
        r34.L$6 = r13;
        r34.L$7 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x02b6, code lost:
        r27 = r8;
        r8 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x02ba, code lost:
        r34.I$0 = r8;
        r34.J$0 = r11;
        r34.J$1 = r14;
        r34.I$1 = r0;
        r34.label = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x02cd, code lost:
        if (r29.emit(r3, r34) != r3) goto L_0x02d0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x02cf, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x02d0, code lost:
        r17 = r14;
        r15 = r0;
        r34 = r29;
        r14 = r14;
        r4 = r3;
        r10 = r28;
        r6 = r6;
        r3 = r2;
        r2 = r8;
        r8 = r27;
     */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0362  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x039f  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x03aa A[Catch: Exception -> 0x0410, all -> 0x040e, TRY_LEAVE, TryCatch #11 {Exception -> 0x0410, blocks: (B:118:0x0352, B:127:0x03a0, B:130:0x03aa), top: B:187:0x0352 }] */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0414  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x041f A[LOOP:0: B:208:0x0141->B:147:0x041f, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x0468 A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #5 {all -> 0x002e, blocks: (B:7:0x0029, B:166:0x0461, B:168:0x0468), top: B:182:0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x024a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:203:0x0158 A[EDGE_INSN: B:203:0x0158->B:33:0x0158 ?: BREAK  , EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x03a8 A[EDGE_INSN: B:214:0x03a8->B:129:0x03a8 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x016d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) {
        /*
        // Method dump skipped, instructions count: 1172
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jin.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(FlowCollector<? super File> flowCollector, Continuation<? super Unit> continuation) {
        return ((jin) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
