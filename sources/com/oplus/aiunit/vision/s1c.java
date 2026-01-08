package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.graphics.lowlatency.LowLatencyCanvasView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiEffectView;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import com.platform.usercenter.basic.core.mvvm.NetworkResource;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s1c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9720a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s1c(int i, Object obj, Object obj2) {
        this.f9720a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = this.f9720a;
        Integer num = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                LowLatencyCanvasView.commit$lambda$5$lambda$4((LowLatencyCanvasView) obj2, (Bitmap) obj);
                return;
            case 1:
                COUIToolbar cOUIToolbar = (COUIToolbar) obj2;
                m1h m1h = (m1h) obj;
                int i2 = m1h.F;
                Intrinsics.checkNotNullParameter(cOUIToolbar, "$menuView");
                Intrinsics.checkNotNullParameter(m1h, "this$0");
                ViewParent parent = cOUIToolbar.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    num = Integer.valueOf(viewGroup.getMeasuredHeight());
                }
                if (num != null) {
                    bd2.f(m1h.f7006a.B0().L().T, Integer.valueOf(num.intValue()));
                    return;
                }
                return;
            case 2:
                AIGraffitiEffectView aIGraffitiEffectView = (AIGraffitiEffectView) obj2;
                AIGraffitiSection aIGraffitiSection = (AIGraffitiSection) obj;
                doj doj = AIGraffitiSection.e0;
                Intrinsics.checkNotNullParameter(aIGraffitiEffectView, "$it");
                Intrinsics.checkNotNullParameter(aIGraffitiSection, "this$0");
                aIGraffitiEffectView.setRepairProgressListener(null);
                aIGraffitiEffectView.e();
                aIGraffitiEffectView.setDisplayRectGetter(null);
                aIGraffitiSection.u0(aIGraffitiEffectView);
                return;
            default:
                NetworkResource.a((NetworkResource) obj2, (ApiResponse) obj);
                return;
        }
    }
}
