package com.oplus.tbl.exoplayer2.effect;

import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.OptIn;
import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;
import com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;

@UnstableApi
/* loaded from: classes11.dex */
final class FrameConsumptionManager implements GlShaderProgram.InputListener {
    @GuardedBy("this")
    private final Queue<Pair<GlTextureInfo, Long>> availableFrames = new ArrayDeque();
    private final GlShaderProgram consumingGlShaderProgram;
    @GuardedBy("this")
    private int consumingGlShaderProgramInputCapacity;
    private final GlObjectsProvider glObjectsProvider;
    private final VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor;

    public FrameConsumptionManager(GlObjectsProvider glObjectsProvider, GlShaderProgram glShaderProgram, VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor) {
        this.glObjectsProvider = glObjectsProvider;
        this.consumingGlShaderProgram = glShaderProgram;
        this.videoFrameProcessingTaskExecutor = videoFrameProcessingTaskExecutor;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onReadyToAcceptInputFrame$0(Pair pair) {
        this.consumingGlShaderProgram.queueInputFrame(this.glObjectsProvider, (GlTextureInfo) pair.first, ((Long) pair.second).longValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$queueInputFrame$1(GlTextureInfo glTextureInfo, long j) {
        this.consumingGlShaderProgram.queueInputFrame(this.glObjectsProvider, glTextureInfo, j);
    }

    public synchronized int getPendingFrameCount() {
        return this.availableFrames.size();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram.InputListener
    public synchronized void onFlush() {
        this.consumingGlShaderProgramInputCapacity = 0;
        this.availableFrames.clear();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram.InputListener
    @OptIn(markerClass = {UnstableApi.class})
    public synchronized void onReadyToAcceptInputFrame() {
        Pair<GlTextureInfo, Long> poll = this.availableFrames.poll();
        if (poll == null) {
            this.consumingGlShaderProgramInputCapacity++;
            return;
        }
        this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task(poll) { // from class: com.oplus.tbl.exoplayer2.effect.q0
            public final /* synthetic */ Pair b;

            {
                this.b = r2;
            }

            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                FrameConsumptionManager.this.lambda$onReadyToAcceptInputFrame$0(this.b);
            }
        });
        Pair<GlTextureInfo, Long> peek = this.availableFrames.peek();
        if (peek != null && ((Long) peek.second).longValue() == Long.MIN_VALUE) {
            VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor = this.videoFrameProcessingTaskExecutor;
            GlShaderProgram glShaderProgram = this.consumingGlShaderProgram;
            Objects.requireNonNull(glShaderProgram);
            videoFrameProcessingTaskExecutor.submit(new p0(glShaderProgram));
            this.availableFrames.remove();
        }
    }

    public synchronized void queueInputFrame(GlTextureInfo glTextureInfo, long j) {
        if (this.consumingGlShaderProgramInputCapacity > 0) {
            this.videoFrameProcessingTaskExecutor.submit(new VideoFrameProcessingTaskExecutor.Task(glTextureInfo, j) { // from class: com.oplus.tbl.exoplayer2.effect.o0
                public final /* synthetic */ GlTextureInfo b;
                public final /* synthetic */ long c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
                public final void run() {
                    FrameConsumptionManager.this.lambda$queueInputFrame$1(this.b, this.c);
                }
            });
            this.consumingGlShaderProgramInputCapacity--;
        } else {
            this.availableFrames.add(Pair.create(glTextureInfo, Long.valueOf(j)));
        }
    }

    public synchronized void signalEndOfCurrentStream() {
        if (!this.availableFrames.isEmpty()) {
            this.availableFrames.add(Pair.create(GlTextureInfo.UNSET, Long.MIN_VALUE));
        } else {
            VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor = this.videoFrameProcessingTaskExecutor;
            GlShaderProgram glShaderProgram = this.consumingGlShaderProgram;
            Objects.requireNonNull(glShaderProgram);
            videoFrameProcessingTaskExecutor.submit(new p0(glShaderProgram));
        }
    }
}
