package androidx.graphics.lowlatency;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.hardware.HardwareBuffer;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.graphics.CanvasBufferedRenderer;
import androidx.graphics.RenderQueue;
import androidx.graphics.utils.HandlerThreadExecutor;
import androidx.hardware.SyncFenceCompat;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SingleBufferedCanvasRenderer.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 7*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00046789B5\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0002\u0010\fBK\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0002\u0010\u0011J\u0006\u0010+\u001a\u00020,J\u0018\u0010-\u001a\u00020,2\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010/J \u00100\u001a\u00020,2\u0006\u0010+\u001a\u00020\u001b2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010/J\u0013\u00102\u001a\u00020,2\u0006\u00103\u001a\u00028\u0000¢\u0006\u0002\u00104J\b\u00105\u001a\u00020,H\u0002R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\f0\u0019R\b\u0012\u0004\u0012\u00028\u00000\u0000X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b8F@FX\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\"\u001a\u0012\u0012\u0004\u0012\u00028\u00000#j\b\u0012\u0004\u0012\u00028\u0000`$X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer;", ExifInterface.GPS_DIRECTION_TRUE, "", "width", "", "height", "bufferTransformer", "Landroidx/graphics/lowlatency/BufferTransformer;", "handlerThread", "Landroidx/graphics/utils/HandlerThreadExecutor;", "callbacks", "Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer$RenderCallbacks;", "(IILandroidx/graphics/lowlatency/BufferTransformer;Landroidx/graphics/utils/HandlerThreadExecutor;Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer$RenderCallbacks;)V", "bufferWidth", "bufferHeight", "bufferFormat", "transformHint", "(IIIIIILandroidx/graphics/utils/HandlerThreadExecutor;Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer$RenderCallbacks;)V", "colorSpace", "Landroid/graphics/ColorSpace;", "getColorSpace", "()Landroid/graphics/ColorSpace;", "setColorSpace", "(Landroid/graphics/ColorSpace;)V", "defaultClearRequest", "Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer$ClearRequest;", "value", "", "isVisible", "()Z", "setVisible", "(Z)V", "mHardwareBufferRenderer", "Landroidx/graphics/CanvasBufferedRenderer;", "mPendingParams", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mRenderNode", "Landroid/graphics/RenderNode;", "mRenderQueue", "Landroidx/graphics/RenderQueue;", "mVisibleFlag", "Ljava/util/concurrent/atomic/AtomicBoolean;", "cancelPending", "", IndexProtocol.METHOD_CLEAR, "clearComplete", "Lkotlin/Function0;", "release", "onReleaseComplete", "render", "param", "(Ljava/lang/Object;)V", "tearDown", "ClearRequest", "Companion", "DrawParamRequest", "RenderCallbacks", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RequiresApi(29)
@SourceDebugExtension({"SMAP\nSingleBufferedCanvasRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleBufferedCanvasRenderer.kt\nandroidx/graphics/lowlatency/SingleBufferedCanvasRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,234:1\n1#2:235\n*E\n"})
/* loaded from: classes.dex */
public final class SingleBufferedCanvasRenderer<T> {
    @Deprecated
    public static final int CLEAR;
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int RENDER;
    private final RenderCallbacks<T> callbacks;
    private ColorSpace colorSpace;
    private final SingleBufferedCanvasRenderer<T>.ClearRequest defaultClearRequest;
    private final int height;
    private final CanvasBufferedRenderer mHardwareBufferRenderer;
    private final ArrayList<T> mPendingParams;
    private final RenderNode mRenderNode;
    private final RenderQueue mRenderQueue;
    private final AtomicBoolean mVisibleFlag;
    private final int transformHint;
    private final int width;

    /* compiled from: SingleBufferedCanvasRenderer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tXD¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer$ClearRequest;", "Landroidx/graphics/RenderQueue$Request;", "clearRequest", "Lkotlin/Function0;", "", "(Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer;Lkotlin/jvm/functions/Function0;)V", "getClearRequest", "()Lkotlin/jvm/functions/Function0;", "id", "", "getId", "()I", "execute", "isMergeable", "", "onComplete", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public final class ClearRequest implements RenderQueue.Request {
        private final Function0<Unit> clearRequest;
        private final int id = 1;

        public ClearRequest(Function0<Unit> function0) {
            SingleBufferedCanvasRenderer.this = r1;
            this.clearRequest = function0;
        }

        @Override // androidx.graphics.RenderQueue.Request
        public void execute() {
            RecordingCanvas beginRecording = ((SingleBufferedCanvasRenderer) SingleBufferedCanvasRenderer.this).mRenderNode.beginRecording();
            Intrinsics.checkNotNullExpressionValue(beginRecording, "mRenderNode.beginRecording()");
            beginRecording.drawColor(ViewCompat.MEASURED_STATE_MASK, BlendMode.CLEAR);
            ((SingleBufferedCanvasRenderer) SingleBufferedCanvasRenderer.this).mRenderNode.endRecording();
        }

        public final Function0<Unit> getClearRequest() {
            return this.clearRequest;
        }

        @Override // androidx.graphics.RenderQueue.Request
        public int getId() {
            return this.id;
        }

        @Override // androidx.graphics.RenderQueue.Request
        public boolean isMergeable() {
            if (this.clearRequest == null) {
                return true;
            }
            return false;
        }

        @Override // androidx.graphics.RenderQueue.Request
        public void onComplete() {
            Function0<Unit> function0 = this.clearRequest;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* compiled from: SingleBufferedCanvasRenderer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer$Companion;", "", "()V", "CLEAR", "", "RENDER", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: SingleBufferedCanvasRenderer.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0017J\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH'J-\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00028\u0001H'¢\u0006\u0002\u0010\u0011ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer$RenderCallbacks;", ExifInterface.GPS_DIRECTION_TRUE, "", "onBufferCancelled", "", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "syncFenceCompat", "Landroidx/hardware/SyncFenceCompat;", "onBufferReady", "render", "canvas", "Landroid/graphics/Canvas;", "width", "", "height", "param", "(Landroid/graphics/Canvas;IILjava/lang/Object;)V", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface RenderCallbacks<T> {
        @WorkerThread
        default void onBufferCancelled(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
            Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        }

        @WorkerThread
        void onBufferReady(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat);

        @WorkerThread
        void render(Canvas canvas, int i, int i2, T t);
    }

    public SingleBufferedCanvasRenderer(int i, int i2, int i3, int i4, int i5, int i6, HandlerThreadExecutor handlerThreadExecutor, RenderCallbacks<T> renderCallbacks) {
        Intrinsics.checkNotNullParameter(handlerThreadExecutor, "handlerThread");
        Intrinsics.checkNotNullParameter(renderCallbacks, "callbacks");
        this.width = i;
        this.height = i2;
        this.transformHint = i6;
        this.callbacks = renderCallbacks;
        RenderNode renderNode = new RenderNode("node");
        renderNode.setPosition(0, 0, i, i2);
        this.mRenderNode = renderNode;
        this.mRenderQueue = new RenderQueue(handlerThreadExecutor, new SingleBufferedCanvasRenderer$mRenderQueue$1(this), new RenderQueue.FrameCallback(this) { // from class: androidx.graphics.lowlatency.SingleBufferedCanvasRenderer$mRenderQueue$2
            final /* synthetic */ SingleBufferedCanvasRenderer<T> this$0;

            {
                this.this$0 = r1;
            }

            @Override // androidx.graphics.RenderQueue.FrameCallback
            public void onFrameCancelled(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
                Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
                ((SingleBufferedCanvasRenderer) this.this$0).callbacks.onBufferCancelled(hardwareBuffer, syncFenceCompat);
            }

            @Override // androidx.graphics.RenderQueue.FrameCallback
            public void onFrameComplete(HardwareBuffer hardwareBuffer, SyncFenceCompat syncFenceCompat) {
                Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
                ((SingleBufferedCanvasRenderer) this.this$0).callbacks.onBufferReady(hardwareBuffer, syncFenceCompat);
            }
        });
        this.mVisibleFlag = new AtomicBoolean(false);
        CanvasBufferedRenderer build = new CanvasBufferedRenderer.Builder(i3, i4).setUsageFlags(FrontBufferUtils.Companion.obtainHardwareBufferUsageFlags$graphics_core_release()).setMaxBuffers(1).setBufferFormat(i5).build();
        build.setContentRoot(renderNode);
        this.mHardwareBufferRenderer = build;
        this.mPendingParams = new ArrayList<>();
        this.defaultClearRequest = new ClearRequest(null);
        this.colorSpace = CanvasBufferedRenderer.Companion.getDefaultColorSpace();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.lowlatency.SingleBufferedCanvasRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void clear$default(SingleBufferedCanvasRenderer singleBufferedCanvasRenderer, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        singleBufferedCanvasRenderer.clear(function0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.lowlatency.SingleBufferedCanvasRenderer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void release$default(SingleBufferedCanvasRenderer singleBufferedCanvasRenderer, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        singleBufferedCanvasRenderer.release(z, function0);
    }

    public final void tearDown() {
        this.mHardwareBufferRenderer.close();
    }

    public final void cancelPending() {
        this.mRenderQueue.cancelPending();
    }

    public final void clear(Function0<Unit> function0) {
        SingleBufferedCanvasRenderer<T>.ClearRequest clearRequest;
        if (function0 == null) {
            clearRequest = this.defaultClearRequest;
        } else {
            clearRequest = new ClearRequest(function0);
        }
        this.mRenderQueue.enqueue(clearRequest);
    }

    public final ColorSpace getColorSpace() {
        return this.colorSpace;
    }

    public final boolean isVisible() {
        return this.mVisibleFlag.get();
    }

    public final void release(boolean z, Function0<Unit> function0) {
        this.mRenderQueue.release(z, new Function0<Unit>(function0, this) { // from class: androidx.graphics.lowlatency.SingleBufferedCanvasRenderer$release$1
            final /* synthetic */ Function0<Unit> $onReleaseComplete;
            final /* synthetic */ SingleBufferedCanvasRenderer<T> this$0;

            {
                this.$onReleaseComplete = r1;
                this.this$0 = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Function0<Unit> function02 = this.$onReleaseComplete;
                if (function02 != null) {
                    function02.invoke();
                }
                this.this$0.tearDown();
            }
        });
    }

    public final void render(T t) {
        this.mRenderQueue.enqueue(new DrawParamRequest(t));
    }

    public final void setColorSpace(ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "<set-?>");
        this.colorSpace = colorSpace;
    }

    public final void setVisible(boolean z) {
        this.mVisibleFlag.set(z);
    }

    /* compiled from: SingleBufferedCanvasRenderer.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005XD¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer$DrawParamRequest;", "Landroidx/graphics/RenderQueue$Request;", "param", "(Landroidx/graphics/lowlatency/SingleBufferedCanvasRenderer;Ljava/lang/Object;)V", "id", "", "getId", "()I", "getParam", "()Ljava/lang/Object;", "Ljava/lang/Object;", "execute", "", "onComplete", "onEnqueued", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public final class DrawParamRequest implements RenderQueue.Request {
        private final int id;
        private final T param;

        public DrawParamRequest(T t) {
            SingleBufferedCanvasRenderer.this = r1;
            this.param = t;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: androidx.graphics.lowlatency.SingleBufferedCanvasRenderer$RenderCallbacks */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.graphics.RenderQueue.Request
        public void execute() {
            RecordingCanvas beginRecording = ((SingleBufferedCanvasRenderer) SingleBufferedCanvasRenderer.this).mRenderNode.beginRecording();
            Intrinsics.checkNotNullExpressionValue(beginRecording, "mRenderNode.beginRecording()");
            Iterator it = ((SingleBufferedCanvasRenderer) SingleBufferedCanvasRenderer.this).mPendingParams.iterator();
            while (it.hasNext()) {
                ((SingleBufferedCanvasRenderer) SingleBufferedCanvasRenderer.this).callbacks.render(beginRecording, ((SingleBufferedCanvasRenderer) SingleBufferedCanvasRenderer.this).width, ((SingleBufferedCanvasRenderer) SingleBufferedCanvasRenderer.this).height, it.next());
            }
            ((SingleBufferedCanvasRenderer) SingleBufferedCanvasRenderer.this).mPendingParams.clear();
            ((SingleBufferedCanvasRenderer) SingleBufferedCanvasRenderer.this).mRenderNode.endRecording();
        }

        @Override // androidx.graphics.RenderQueue.Request
        public int getId() {
            return this.id;
        }

        public final T getParam() {
            return this.param;
        }

        @Override // androidx.graphics.RenderQueue.Request
        public void onEnqueued() {
            ((SingleBufferedCanvasRenderer) SingleBufferedCanvasRenderer.this).mPendingParams.add(this.param);
        }

        @Override // androidx.graphics.RenderQueue.Request
        public void onComplete() {
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public SingleBufferedCanvasRenderer(int i, int i2, BufferTransformer bufferTransformer, HandlerThreadExecutor handlerThreadExecutor, RenderCallbacks<T> renderCallbacks) {
        this(i, i2, bufferTransformer.getBufferWidth(), bufferTransformer.getBufferHeight(), 1, bufferTransformer.getComputedTransform(), handlerThreadExecutor, renderCallbacks);
        Intrinsics.checkNotNullParameter(bufferTransformer, "bufferTransformer");
        Intrinsics.checkNotNullParameter(handlerThreadExecutor, "handlerThread");
        Intrinsics.checkNotNullParameter(renderCallbacks, "callbacks");
    }
}
