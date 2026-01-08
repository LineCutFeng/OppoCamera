package com.oplus.aiunit.vision;

import androidx.graphics.lowlatency.GLFrontBufferedRenderer;
import com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.PullLayout;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import com.platform.usercenter.basic.core.mvvm.NetworkBoundResource;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class df8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3245a;
    public final /* synthetic */ Object b;

    public /* synthetic */ df8(Object obj, int i) {
        this.f3245a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3245a) {
            case 0:
                GLFrontBufferedRenderer.c((GLFrontBufferedRenderer) this.b);
                return;
            case 1:
                CloudIOScheduler.b((CloudIOScheduler) this.b);
                return;
            case 2:
                efk efk = (efk) this.b;
                int i = efk.A;
                efk.p = false;
                efk.W(null);
                return;
            case 3:
                PullLayout.a((PullLayout) this.b);
                return;
            case 4:
                na7 na7 = (na7) this.b;
                Intrinsics.checkNotNullParameter(na7, "this$0");
                boolean areEqual = Intrinsics.areEqual(han.b(na7.f7509a.K(), "PreviewVM/PreviewAnimationState"), d.a.f14998a);
                na7.c = areEqual;
                if (!areEqual) {
                    han.l(na7.f7509a.K(), "PreviewVM/PreviewAnimationState", na7.d);
                    return;
                }
                ArrayList arrayList = na7.b;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                arrayList.clear();
                return;
            default:
                NetworkBoundResource.c((NetworkBoundResource) this.b);
                return;
        }
    }
}
