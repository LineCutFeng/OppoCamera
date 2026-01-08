package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import androidx.window.layout.WindowLayoutInfo;
import androidx.window.layout.adapter.sidecar.SidecarWindowBackend;
import com.oplus.aiunit.meowai.client.InpaintClient;
import com.oplus.aiunit.vision.a3a;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import com.oplus.gallery.explorepage.label.LabelAlbumSetFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class xmk implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12189a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xmk(int i, Object obj, Object obj2) {
        this.f12189a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12189a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                SidecarWindowBackend.WindowLayoutChangeCallbackWrapper.accept$lambda$0((SidecarWindowBackend.WindowLayoutChangeCallbackWrapper) obj2, (WindowLayoutInfo) obj);
                return;
            case 1:
                InpaintClient.InternalPaintCallback.a((ValueAnimator) obj2, (InpaintClient.InternalPaintCallback) obj);
                return;
            case 2:
                LabelAlbumSetFragment.c.a((LabelAlbumSetFragment) obj2, (FloatingTipsView) obj);
                return;
            default:
                i2d i2d = (i2d) obj2;
                l6i l6i = (l6i) obj;
                Intrinsics.checkNotNullParameter(i2d, "this$0");
                a3a.a<D> aVar = i2d.f10877a;
                if (aVar != 0) {
                    aVar.a(i2d.b, i2d.d);
                }
                if (l6i != null) {
                    l6i.dismiss();
                    return;
                }
                return;
        }
    }
}
