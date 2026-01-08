package androidx.test.core.view;

import androidx.test.platform.graphics.HardwareRendererCompat;
import kotlin.Metadata;

/* compiled from: WindowCapture.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes.dex */
public final class WindowCapture$captureRegionToBitmap$1 implements Runnable {
    public static final WindowCapture$captureRegionToBitmap$1 INSTANCE = new WindowCapture$captureRegionToBitmap$1();

    @Override // java.lang.Runnable
    public final void run() {
        HardwareRendererCompat.setDrawingEnabled(false);
    }
}
