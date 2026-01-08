package androidx.graphics.lowlatency;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import androidx.annotation.RequiresApi;
import androidx.core.util.Consumer;
import androidx.core.view.ViewCompat;
import androidx.graphics.CanvasBufferedRenderer;
import androidx.graphics.lowlatency.PreservedBufferContentsVerifier;
import androidx.hardware.SyncFenceCompat;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PreservedBufferContentsVerifier.kt */
@RequiresApi(29)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/graphics/lowlatency/PreservedBufferContentsVerifier;", "", "()V", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "multiBufferedRenderer", "Landroidx/graphics/CanvasBufferedRenderer;", MasterWatermarkJsonReader.ElementChild.PAINT, "Landroid/graphics/Paint;", "renderNode", "Landroid/graphics/RenderNode;", "release", "", "supportsPreservedRenderedContent", "", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreservedBufferContentsVerifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreservedBufferContentsVerifier.kt\nandroidx/graphics/lowlatency/PreservedBufferContentsVerifier\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
/* loaded from: classes.dex */
public final class PreservedBufferContentsVerifier {
    public static final Companion Companion = new Companion(null);
    public static final int TEST_HEIGHT = 2;
    public static final int TEST_WIDTH = 2;
    private final CanvasBufferedRenderer multiBufferedRenderer;
    private final RenderNode renderNode;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Paint paint = new Paint();

    /* compiled from: PreservedBufferContentsVerifier.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/graphics/lowlatency/PreservedBufferContentsVerifier$Companion;", "", "()V", "TEST_HEIGHT", "", "TEST_WIDTH", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public PreservedBufferContentsVerifier() {
        RenderNode renderNode = new RenderNode("testNode");
        renderNode.setPosition(0, 0, 2, 2);
        this.renderNode = renderNode;
        CanvasBufferedRenderer build = new CanvasBufferedRenderer.Builder(2, 2).setMaxBuffers(1).setImpl$graphics_core_release(2).build();
        build.setContentRoot(renderNode);
        this.multiBufferedRenderer = build;
    }

    /* access modifiers changed from: private */
    public static final void supportsPreservedRenderedContent$lambda$3(CountDownLatch countDownLatch, CanvasBufferedRenderer.RenderResult renderResult) {
        Intrinsics.checkNotNullParameter(countDownLatch, "$firstRenderLatch");
        countDownLatch.countDown();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, android.graphics.Bitmap] */
    /* access modifiers changed from: private */
    public static final void supportsPreservedRenderedContent$lambda$5(Ref.ObjectRef objectRef, CountDownLatch countDownLatch, CanvasBufferedRenderer.RenderResult renderResult) {
        Intrinsics.checkNotNullParameter(objectRef, "$bitmap");
        Intrinsics.checkNotNullParameter(countDownLatch, "$secondRenderLatch");
        SyncFenceCompat fence = renderResult.getFence();
        if (fence != null) {
            fence.awaitForever();
        }
        objectRef.element = Bitmap.wrapHardwareBuffer(renderResult.getHardwareBuffer(), CanvasBufferedRenderer.Companion.getDefaultColorSpace());
        countDownLatch.countDown();
    }

    public final void release() {
        this.executor.shutdownNow();
        this.multiBufferedRenderer.close();
        this.renderNode.discardDisplayList();
    }

    public final boolean supportsPreservedRenderedContent() {
        RecordingCanvas beginRecording = this.renderNode.beginRecording();
        Intrinsics.checkNotNullExpressionValue(beginRecording, "renderNode.beginRecording()");
        beginRecording.drawColor(ViewCompat.MEASURED_STATE_MASK, BlendMode.CLEAR);
        Paint paint = this.paint;
        paint.setColor(-16711936);
        Unit unit = Unit.INSTANCE;
        beginRecording.drawRect(0.0f, 0.0f, 1.0f, 2.0f, paint);
        this.renderNode.endRecording();
        boolean z = true;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CanvasBufferedRenderer.RenderRequest preserveContents = this.multiBufferedRenderer.obtainRenderRequest().preserveContents(true);
        ExecutorService executorService = this.executor;
        Intrinsics.checkNotNullExpressionValue(executorService, "executor");
        preserveContents.drawAsync(executorService, new Consumer(countDownLatch) { // from class: com.oplus.aiunit.vision.gsh

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ CountDownLatch f4727a;

            {
                this.f4727a = r1;
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                PreservedBufferContentsVerifier.supportsPreservedRenderedContent$lambda$3(this.f4727a, (CanvasBufferedRenderer.RenderResult) obj);
            }
        });
        countDownLatch.await();
        RecordingCanvas beginRecording2 = this.renderNode.beginRecording();
        Intrinsics.checkNotNullExpressionValue(beginRecording2, "renderNode.beginRecording()");
        Paint paint2 = this.paint;
        paint2.setColor(-16776961);
        beginRecording2.drawRect(1.0f, 0.0f, 2.0f, 2.0f, paint2);
        beginRecording2.drawColor(-65536, BlendMode.DST_OVER);
        this.renderNode.endRecording();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        CanvasBufferedRenderer.RenderRequest preserveContents2 = this.multiBufferedRenderer.obtainRenderRequest().preserveContents(true);
        ExecutorService executorService2 = this.executor;
        Intrinsics.checkNotNullExpressionValue(executorService2, "executor");
        preserveContents2.drawAsync(executorService2, new Consumer(countDownLatch2) { // from class: com.oplus.aiunit.vision.hsh
            public final /* synthetic */ CountDownLatch b;

            {
                this.b = r2;
            }

            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                PreservedBufferContentsVerifier.supportsPreservedRenderedContent$lambda$5(Ref.ObjectRef.this, this.b, (CanvasBufferedRenderer.RenderResult) obj);
            }
        });
        countDownLatch2.await();
        Bitmap bitmap = (Bitmap) objectRef.element;
        if (bitmap == null) {
            return false;
        }
        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
        if (!(copy.getPixel(0, 0) == -16711936 && copy.getPixel(1, 1) == -16776961)) {
            z = false;
        }
        return z;
    }
}
