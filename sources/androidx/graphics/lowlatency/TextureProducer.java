package androidx.graphics.lowlatency;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.AnyThread;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.graphics.SurfaceTextureRenderer;
import androidx.graphics.utils.HandlerUtilsKt;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.mzl;
import com.oplus.aiunit.vision.nzl;
import com.oplus.aiunit.vision.ozl;
import com.oplus.aiunit.vision.qim;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextureProducer.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 3*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u000223B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001e\u001a\u00020\u001fH\u0007J\b\u0010 \u001a\u00020\u001fH\u0003J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u000eH\u0007J\b\u0010#\u001a\u00020\u0010H\u0003J\b\u0010$\u001a\u00020\u001fH\u0007J\"\u0010%\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u00102\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010'H\u0007J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u000eH\u0007J\u0015\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00028\u0000H\u0007¢\u0006\u0002\u0010+J\u001a\u0010,\u001a\u00020\u001f2\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010'H\u0003J!\u0010.\u001a\u00020\u001f*\u00020\u001a2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001f00H\bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0012j\b\u0012\u0004\u0012\u00028\u0000`\u0013X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\f¨\u00064"}, d2 = {"Landroidx/graphics/lowlatency/TextureProducer;", ExifInterface.GPS_DIRECTION_TRUE, "", "width", "", "height", "callbacks", "Landroidx/graphics/lowlatency/TextureProducer$Callbacks;", "(IILandroidx/graphics/lowlatency/TextureProducer$Callbacks;)V", "getCallbacks", "()Landroidx/graphics/lowlatency/TextureProducer$Callbacks;", "getHeight", "()I", "mCancelPendingRunnable", "Ljava/lang/Runnable;", "mIsReleasing", "", "mParams", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mPendingRenders", "mProducerHandler", "Landroid/os/Handler;", "mProducerThread", "Landroid/os/HandlerThread;", "mRenderNode", "Landroid/graphics/RenderNode;", "mSurfaceTextureRenderer", "Landroidx/graphics/SurfaceTextureRenderer;", "getWidth", "cancelPending", "", "doRender", "execute", "runnable", "isPendingRendering", "markTextureConsumed", "release", "onReleaseComplete", "Lkotlin/Function0;", EventType.STATE_PACKAGE_CHANGED_REMOVE, "requestRender", "param", "(Ljava/lang/Object;)V", "teardown", "releaseCallback", "record", "block", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "Callbacks", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RequiresApi(29)
@SourceDebugExtension({"SMAP\nTextureProducer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextureProducer.kt\nandroidx/graphics/lowlatency/TextureProducer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n69#1,4:175\n1#2:174\n*S KotlinDebug\n*F\n+ 1 TextureProducer.kt\nandroidx/graphics/lowlatency/TextureProducer\n*L\n83#1:175,4\n*E\n"})
/* loaded from: classes.dex */
public final class TextureProducer<T> {
    @Deprecated
    public static final int CANCEL_PENDING;
    private static final Companion Companion = new Companion(null);
    @Deprecated
    public static final int MAX_PENDING_RENDERS;
    @Deprecated
    public static final int RELEASE;
    @Deprecated
    public static final int RENDER;
    @Deprecated
    public static final int TEXTURE_CONSUMED;
    private final Callbacks<T> callbacks;
    private final int height;
    private boolean mIsReleasing;
    private int mPendingRenders;
    private final Handler mProducerHandler;
    private final HandlerThread mProducerThread;
    private final RenderNode mRenderNode;
    private final SurfaceTextureRenderer mSurfaceTextureRenderer;
    private final int width;
    private final ArrayList<T> mParams = new ArrayList<>();
    private final Runnable mCancelPendingRunnable = new qim(this, 1);

    /* compiled from: TextureProducer.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J-\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u000eø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Landroidx/graphics/lowlatency/TextureProducer$Callbacks;", ExifInterface.GPS_DIRECTION_TRUE, "", "onTextureAvailable", "", Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE, "Landroid/graphics/SurfaceTexture;", "render", "canvas", "Landroid/graphics/Canvas;", "width", "", "height", "param", "(Landroid/graphics/Canvas;IILjava/lang/Object;)V", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public interface Callbacks<T> {
        void onTextureAvailable(SurfaceTexture surfaceTexture);

        void render(Canvas canvas, int i, int i2, T t);
    }

    /* compiled from: TextureProducer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/graphics/lowlatency/TextureProducer$Companion;", "", "()V", "CANCEL_PENDING", "", "MAX_PENDING_RENDERS", "RELEASE", "RENDER", "TEXTURE_CONSUMED", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public TextureProducer(int i, int i2, Callbacks<T> callbacks) {
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.width = i;
        this.height = i2;
        this.callbacks = callbacks;
        HandlerThread a2 = de3.a("producerThread");
        this.mProducerThread = a2;
        Handler handler = new Handler(a2.getLooper());
        this.mProducerHandler = handler;
        RenderNode renderNode = new RenderNode("node");
        renderNode.setPosition(0, 0, i, i2);
        this.mRenderNode = renderNode;
        this.mSurfaceTextureRenderer = new SurfaceTextureRenderer(renderNode, i, i2, handler, new Function1<SurfaceTexture, Unit>(this) { // from class: androidx.graphics.lowlatency.TextureProducer$mSurfaceTextureRenderer$1
            final /* synthetic */ TextureProducer<T> this$0;

            {
                this.this$0 = r1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SurfaceTexture surfaceTexture) {
                invoke(surfaceTexture);
                return Unit.INSTANCE;
            }

            public final void invoke(SurfaceTexture surfaceTexture) {
                Intrinsics.checkNotNullParameter(surfaceTexture, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
                this.this$0.getCallbacks().onTextureAvailable(surfaceTexture);
            }
        });
    }

    @WorkerThread
    private final void doRender() {
        if (this.mPendingRenders < 2 && (!this.mParams.isEmpty())) {
            RenderNode renderNode = this.mRenderNode;
            RecordingCanvas beginRecording = renderNode.beginRecording();
            Intrinsics.checkNotNullExpressionValue(beginRecording, "beginRecording()");
            Iterator<T> it = this.mParams.iterator();
            while (it.hasNext()) {
                this.callbacks.render(beginRecording, this.width, this.height, it.next());
            }
            renderNode.endRecording();
            this.mParams.clear();
            this.mPendingRenders++;
            this.mSurfaceTextureRenderer.renderFrame();
        }
    }

    @WorkerThread
    private final boolean isPendingRendering() {
        if ((!this.mParams.isEmpty()) || this.mPendingRenders > 0) {
            return true;
        }
        return false;
    }

    public static final void mCancelPendingRunnable$lambda$1(TextureProducer textureProducer) {
        Intrinsics.checkNotNullParameter(textureProducer, "this$0");
        textureProducer.mParams.clear();
    }

    public static final void markTextureConsumed$lambda$5(TextureProducer textureProducer) {
        Intrinsics.checkNotNullParameter(textureProducer, "this$0");
        textureProducer.mPendingRenders--;
        if (!textureProducer.mIsReleasing || textureProducer.isPendingRendering()) {
            textureProducer.doRender();
        } else {
            teardown$default(textureProducer, null, 1, null);
        }
    }

    private final void record(RenderNode renderNode, Function1<? super Canvas, Unit> function1) {
        RecordingCanvas beginRecording = renderNode.beginRecording();
        Intrinsics.checkNotNullExpressionValue(beginRecording, "beginRecording()");
        function1.invoke(beginRecording);
        renderNode.endRecording();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.lowlatency.TextureProducer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void release$default(TextureProducer textureProducer, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        textureProducer.release(z, function0);
    }

    public static final void release$lambda$6(TextureProducer textureProducer, Function0 function0) {
        Intrinsics.checkNotNullParameter(textureProducer, "this$0");
        textureProducer.mIsReleasing = true;
        if (!textureProducer.isPendingRendering()) {
            textureProducer.teardown(function0);
        }
    }

    public static final void requestRender$lambda$4(TextureProducer textureProducer, Object obj) {
        Intrinsics.checkNotNullParameter(textureProducer, "this$0");
        if (!textureProducer.mIsReleasing) {
            textureProducer.mParams.add(obj);
            textureProducer.doRender();
        }
    }

    @WorkerThread
    private final void teardown(Function0<Unit> function0) {
        if (function0 != null) {
            function0.invoke();
        }
        this.mSurfaceTextureRenderer.release();
        this.mProducerThread.quit();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: androidx.graphics.lowlatency.TextureProducer */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void teardown$default(TextureProducer textureProducer, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        textureProducer.teardown(function0);
    }

    @AnyThread
    public final void cancelPending() {
        this.mProducerHandler.removeCallbacksAndMessages(0);
        HandlerUtilsKt.post(this.mProducerHandler, 2, this.mCancelPendingRunnable);
    }

    @AnyThread
    public final void execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.mProducerHandler.post(runnable);
    }

    public final Callbacks<T> getCallbacks() {
        return this.callbacks;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    @AnyThread
    public final void markTextureConsumed() {
        HandlerUtilsKt.post(this.mProducerHandler, 1, new ozl(this, 0));
    }

    @AnyThread
    public final void release(boolean z, Function0<Unit> function0) {
        if (z) {
            cancelPending();
        }
        HandlerUtilsKt.post(this.mProducerHandler, 3, new mzl(0, this, function0));
    }

    @AnyThread
    public final void remove(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.mProducerHandler.removeCallbacks(runnable);
    }

    @AnyThread
    public final void requestRender(T t) {
        HandlerUtilsKt.post(this.mProducerHandler, 0, new nzl(0, this, t));
    }
}
