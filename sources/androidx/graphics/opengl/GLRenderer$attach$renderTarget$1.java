package androidx.graphics.opengl;

import android.os.Handler;
import android.view.TextureView;
import androidx.annotation.WorkerThread;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GLRenderer.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class GLRenderer$attach$renderTarget$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CountDownLatch $detachLatch;
    final /* synthetic */ TextureView $textureView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GLRenderer$attach$renderTarget$1(TextureView textureView, CountDownLatch countDownLatch) {
        super(0);
        this.$textureView = textureView;
        this.$detachLatch = countDownLatch;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(TextureView textureView) {
        Intrinsics.checkNotNullParameter(textureView, "$textureView");
        textureView.setSurfaceTextureListener(null);
    }

    @Override // kotlin.jvm.functions.Function0
    @WorkerThread
    public final void invoke() {
        Handler handler = this.$textureView.getHandler();
        if (handler != null) {
            handler.post(new Runnable(this.$textureView) { // from class: androidx.graphics.opengl.b

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ TextureView f54a;

                {
                    this.f54a = r1;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    GLRenderer$attach$renderTarget$1.invoke$lambda$0(this.f54a);
                }
            });
        }
        this.$detachLatch.countDown();
    }
}
