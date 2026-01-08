package androidx.graphics;

import android.hardware.HardwareBuffer;
import androidx.annotation.WorkerThread;
import androidx.graphics.RenderQueue;
import androidx.graphics.utils.HandlerThreadExecutor;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.tri;
import com.oplus.aiunit.vision.uri;
import com.oplus.aiunit.vision.vri;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RenderQueue.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001:\u0003\u001f !B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0016\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0015J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0015H\u0003J\b\u0010\u001b\u001a\u00020\u0012H\u0002J\u0006\u0010\u001c\u001a\u00020\u0012J\u001e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00122\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fR\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Landroidx/graphics/RenderQueue;", "", "handlerThread", "Landroidx/graphics/utils/HandlerThreadExecutor;", "frameProducer", "Landroidx/graphics/RenderQueue$FrameProducer;", "frameCallback", "Landroidx/graphics/RenderQueue$FrameCallback;", "(Landroidx/graphics/utils/HandlerThreadExecutor;Landroidx/graphics/RenderQueue$FrameProducer;Landroidx/graphics/RenderQueue$FrameCallback;)V", "cancelRequestsRunnable", "Ljava/lang/Runnable;", "mIsCancelling", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mIsReleasing", "mReleaseCallback", "Lkotlin/Function0;", "", "mRequestPending", "", "mRequests", "Lkotlin/collections/ArrayDeque;", "Landroidx/graphics/RenderQueue$Request;", "cancelPending", "enqueue", SearchProtocol.ARG_REQUEST, "executeReleaseCallback", "executeRequest", "isPendingRequest", "isReleased", "release", "onReleaseComplete", "FrameCallback", "FrameProducer", "Request", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class RenderQueue {
    private final FrameCallback frameCallback;
    private final FrameProducer frameProducer;
    private final HandlerThreadExecutor handlerThread;
    private Function0<Unit> mReleaseCallback;
    private boolean mRequestPending;
    private final AtomicBoolean mIsCancelling = new AtomicBoolean(false);
    private final ArrayDeque<Request> mRequests = new ArrayDeque<>();
    private final AtomicBoolean mIsReleasing = new AtomicBoolean(false);
    private final Runnable cancelRequestsRunnable = new tri(this, 0);

    /* compiled from: RenderQueue.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/graphics/RenderQueue$FrameCallback;", "", "onFrameCancelled", "", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "fence", "Landroidx/hardware/SyncFenceCompat;", "onFrameComplete", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface FrameCallback {
        void onFrameCancelled(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat);

        void onFrameComplete(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat);
    }

    /* compiled from: RenderQueue.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00030\u0007H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/graphics/RenderQueue$FrameProducer;", "", "renderFrame", "", "executor", "Ljava/util/concurrent/Executor;", "requestComplete", "Lkotlin/Function2;", "Landroid/hardware/HardwareBuffer;", "Landroidx/hardware/SyncFenceCompat;", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface FrameProducer {
        void renderFrame(Executor executor, Function2<? super HardwareBuffer, ? super SyncFenceCompat, Unit> function2);
    }

    public RenderQueue(HandlerThreadExecutor handlerThreadExecutor, FrameProducer frameProducer, FrameCallback frameCallback) {
        Intrinsics.checkNotNullParameter(handlerThreadExecutor, "handlerThread");
        Intrinsics.checkNotNullParameter(frameProducer, "frameProducer");
        Intrinsics.checkNotNullParameter(frameCallback, "frameCallback");
        this.handlerThread = handlerThreadExecutor;
        this.frameProducer = frameProducer;
        this.frameCallback = frameCallback;
    }

    /* access modifiers changed from: private */
    public static final void cancelRequestsRunnable$lambda$2(RenderQueue renderQueue) {
        Intrinsics.checkNotNullParameter(renderQueue, "this$0");
        renderQueue.mRequests.clear();
        if (!renderQueue.mRequestPending) {
            renderQueue.mIsCancelling.set(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void enqueue$lambda$0(Request request, RenderQueue renderQueue) {
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(renderQueue, "this$0");
        request.onEnqueued();
        renderQueue.executeRequest(request);
    }

    /* access modifiers changed from: private */
    public final void executeReleaseCallback() {
        Function0<Unit> function0 = this.mReleaseCallback;
        if (function0 != null) {
            function0.invoke();
        }
        this.mReleaseCallback = null;
    }

    /* access modifiers changed from: private */
    @WorkerThread
    public final void executeRequest(Request request) {
        if (!this.mRequestPending) {
            this.mRequestPending = true;
            request.execute();
            this.frameProducer.renderFrame(this.handlerThread, new Function2<HardwareBuffer, SyncFenceCompat, Unit>(this, request) { // from class: androidx.graphics.RenderQueue$executeRequest$1
                final /* synthetic */ RenderQueue.Request $request;
                final /* synthetic */ RenderQueue this$0;

                {
                    this.this$0 = r1;
                    this.$request = r2;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
                    invoke(hardwareBuffer, syncFenceCompat);
                    return Unit.INSTANCE;
                }

                public final void invoke(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
                    Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
                    RenderQueue.access$setMRequestPending$p(this.this$0, false);
                    if (!RenderQueue.access$getMIsCancelling$p(this.this$0).getAndSet(false)) {
                        RenderQueue.access$getFrameCallback$p(this.this$0).onFrameComplete(hardwareBuffer, syncFenceCompat);
                    } else {
                        RenderQueue.access$getFrameCallback$p(this.this$0).onFrameCancelled(hardwareBuffer, syncFenceCompat);
                    }
                    this.$request.onComplete();
                    if (!RenderQueue.access$getMRequests$p(this.this$0).isEmpty()) {
                        RenderQueue renderQueue = this.this$0;
                        RenderQueue.access$executeRequest(renderQueue, (RenderQueue.Request) RenderQueue.access$getMRequests$p(renderQueue).removeFirst());
                    } else if (RenderQueue.access$getMIsReleasing$p(this.this$0).get()) {
                        RenderQueue.access$executeReleaseCallback(this.this$0);
                    }
                }
            });
            return;
        }
        Request lastOrNull = this.mRequests.lastOrNull();
        if (!request.isMergeable() || lastOrNull == null || lastOrNull.getId() != request.getId()) {
            this.mRequests.add(request);
        }
    }

    private final boolean isPendingRequest() {
        if (this.mRequestPending || (!this.mRequests.isEmpty())) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void release$lambda$1(RenderQueue renderQueue, Function0 function0) {
        Intrinsics.checkNotNullParameter(renderQueue, "this$0");
        renderQueue.mReleaseCallback = function0;
        if (!renderQueue.isPendingRequest()) {
            renderQueue.executeReleaseCallback();
        }
    }

    public final void cancelPending() {
        if (!this.mIsReleasing.get()) {
            this.mIsCancelling.set(true);
            this.handlerThread.removeCallbacksAndMessages(this);
            this.handlerThread.post(this.cancelRequestsRunnable);
        }
    }

    public final void enqueue(Request request) {
        Intrinsics.checkNotNullParameter(request, SearchProtocol.ARG_REQUEST);
        if (!this.mIsReleasing.get()) {
            this.handlerThread.post(this, new uri(0, request, this));
        }
    }

    public final boolean isReleased() {
        return this.mIsReleasing.get();
    }

    public final void release(boolean z, Function0<Unit> function0) {
        if (!this.mIsReleasing.get()) {
            if (z) {
                cancelPending();
            }
            this.handlerThread.post(new vri(0, this, function0));
            this.mIsReleasing.set(true);
        }
    }

    /* compiled from: RenderQueue.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H'J\b\u0010\u000b\u001a\u00020\u0007H\u0017R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/graphics/RenderQueue$Request;", "", "id", "", "getId", "()I", "execute", "", "isMergeable", "", "onComplete", "onEnqueued", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface Request {
        @WorkerThread
        void execute();

        int getId();

        default boolean isMergeable() {
            return true;
        }

        @WorkerThread
        void onComplete();

        @WorkerThread
        default void onEnqueued() {
        }
    }
}
