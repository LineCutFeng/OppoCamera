package androidx.graphics;

import android.graphics.HardwareBufferRenderer;
import androidx.graphics.CanvasBufferedRendererV34;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ androidx.core.util.Consumer f51a;
    public final /* synthetic */ CanvasBufferedRendererV34.HardwareBufferProvider b;

    public /* synthetic */ a(androidx.core.util.Consumer consumer, CanvasBufferedRendererV34.HardwareBufferProvider hardwareBufferProvider) {
        this.f51a = consumer;
        this.b = hardwareBufferProvider;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        CanvasBufferedRendererV34.draw$lambda$6$lambda$5$lambda$4$lambda$3(this.f51a, this.b, (HardwareBufferRenderer.RenderResult) obj);
    }
}
