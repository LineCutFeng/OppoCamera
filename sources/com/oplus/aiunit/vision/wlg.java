package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class wlg implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11748a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wlg(int i, Object obj, Object obj2) {
        this.f11748a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11748a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhotoPageTransitionManager photoPageTransitionManager = (PhotoPageTransitionManager) obj2;
                String str = (String) obj;
                Intrinsics.checkNotNullParameter(photoPageTransitionManager, "this$0");
                Intrinsics.checkNotNullParameter(str, "$entrance");
                photoPageTransitionManager.g = null;
                photoPageTransitionManager.h = null;
                photoPageTransitionManager.a(str + "-skipWaitingFirstFrameReady");
                return;
            default:
                lt5 lt5 = (lt5) obj2;
                c5i c5i = (c5i) obj;
                Intrinsics.checkNotNullParameter(lt5, "this$0");
                Intrinsics.checkNotNullParameter(c5i, "$result");
                u2d u2d = lt5.b;
                if (u2d != null) {
                    u2d.c(c5i.f2652a.ordinal());
                    return;
                }
                return;
        }
    }
}
