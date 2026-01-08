package com.oplus.tbl.exoplayer2.effect;

import androidx.annotation.GuardedBy;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* access modifiers changed from: package-private */
@UnstableApi
/* loaded from: classes11.dex */
public final class VideoFrameProcessingTaskExecutor {
    private static final long RELEASE_WAIT_TIME_MS = 500;
    private final ErrorListener errorListener;
    @GuardedBy("lock")
    private boolean shouldCancelTasks;
    private final boolean shouldShutdownExecutorService;
    private final ExecutorService singleThreadExecutorService;
    private final Object lock = new Object();
    @GuardedBy("lock")
    private final Queue<Task> highPriorityTasks = new ArrayDeque();

    /* loaded from: classes11.dex */
    public interface ErrorListener {
        void onError(VideoFrameProcessingException videoFrameProcessingException);
    }

    /* loaded from: classes11.dex */
    public interface Task {
        void run();
    }

    public VideoFrameProcessingTaskExecutor(ExecutorService executorService, boolean z, ErrorListener errorListener) {
        this.singleThreadExecutorService = executorService;
        this.shouldShutdownExecutorService = z;
        this.errorListener = errorListener;
    }

    private void handleException(Exception exc) {
        synchronized (this.lock) {
            if (!this.shouldCancelTasks) {
                this.shouldCancelTasks = true;
                this.errorListener.onError(VideoFrameProcessingException.from(exc));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$flush$1(CountDownLatch countDownLatch) {
        synchronized (this.lock) {
            this.shouldCancelTasks = false;
        }
        countDownLatch.countDown();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$wrapTaskAndSubmitToExecutorService$2(boolean z, Task task) {
        Task poll;
        try {
            synchronized (this.lock) {
                if (!this.shouldCancelTasks || z) {
                    while (true) {
                        synchronized (this.lock) {
                            poll = this.highPriorityTasks.poll();
                        }
                        if (poll == null) {
                            task.run();
                            return;
                        }
                        poll.run();
                    }
                }
            }
        } catch (Exception e) {
            handleException(e);
        }
    }

    private Future<?> wrapTaskAndSubmitToExecutorService(Task task, boolean z) {
        return this.singleThreadExecutorService.submit(new Runnable(z, task) { // from class: com.oplus.tbl.exoplayer2.effect.d1
            public final /* synthetic */ boolean b;
            public final /* synthetic */ VideoFrameProcessingTaskExecutor.Task c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                VideoFrameProcessingTaskExecutor.this.lambda$wrapTaskAndSubmitToExecutorService$2(this.b, this.c);
            }
        });
    }

    public void flush() {
        synchronized (this.lock) {
            this.shouldCancelTasks = true;
            this.highPriorityTasks.clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        wrapTaskAndSubmitToExecutorService(new Task(countDownLatch) { // from class: com.oplus.tbl.exoplayer2.effect.c1
            public final /* synthetic */ CountDownLatch b;

            {
                this.b = r2;
            }

            @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
            public final void run() {
                VideoFrameProcessingTaskExecutor.this.lambda$flush$1(this.b);
            }
        }, true);
        countDownLatch.await();
    }

    public void release(Task task) {
        synchronized (this.lock) {
            this.shouldCancelTasks = true;
            this.highPriorityTasks.clear();
        }
        wrapTaskAndSubmitToExecutorService(task, true);
        if (this.shouldShutdownExecutorService) {
            this.singleThreadExecutorService.shutdown();
            if (!this.singleThreadExecutorService.awaitTermination(500, TimeUnit.MILLISECONDS)) {
                this.errorListener.onError(new VideoFrameProcessingException("Release timed out. OpenGL resources may not be cleaned up properly."));
            }
        }
    }

    public void submit(Task task) {
        RejectedExecutionException e;
        synchronized (this.lock) {
            if (!this.shouldCancelTasks) {
                try {
                    wrapTaskAndSubmitToExecutorService(task, false);
                    e = null;
                } catch (RejectedExecutionException e2) {
                    e = e2;
                }
                if (e != null) {
                    handleException(e);
                }
            }
        }
    }

    public void submitWithHighPriority(Task task) {
        synchronized (this.lock) {
            if (!this.shouldCancelTasks) {
                this.highPriorityTasks.add(task);
                submit(new e1());
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$submitWithHighPriority$0() {
    }
}
