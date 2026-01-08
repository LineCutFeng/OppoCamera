package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import com.oplus.aiunit.vision.px6;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ge2 implements ypa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ je2 f4546a;

    public /* synthetic */ ge2(je2 je2) {
        this.f4546a = je2;
    }

    @Override // com.oplus.aiunit.vision.ypa
    public final void onUpdate() {
        je2 je2 = this.f4546a;
        Intrinsics.checkNotNullParameter(je2, "this$0");
        IBrightenSession iBrightenSession = je2.h;
        if (iBrightenSession != null) {
            if (!Intrinsics.areEqual(je2.e().f, je2.e)) {
                je2.e = new Size(je2.e().f.getWidth(), je2.e().f.getHeight());
                je2.f();
            }
            if (je2.j != null) {
                Rect rect = je2.d().d;
                if (je2.g()) {
                    mc3 e = je2.e();
                    e.getClass();
                    Intrinsics.checkNotNullParameter(rect, "rect");
                    rect.set(e.c);
                } else {
                    je2.e().a(rect);
                }
                int[] iArr = je2.d().c;
                if (je2.g()) {
                    iArr[0] = 0;
                    iArr[1] = 0;
                } else {
                    je2.e().b(iArr);
                }
                je2.e().d(je2.d().e);
                je2.d().e.k(je2.j);
                if (je2.g()) {
                    WeakReference weakReference = new WeakReference(je2.f5858a);
                    long j = je2.e().e;
                    Intrinsics.checkNotNullParameter(weakReference, "viewRef");
                    IBrightenSession.a.a(iBrightenSession, je2.d(), new px6.b(weakReference, j), 2);
                    return;
                }
                IBrightenSession.a.a(iBrightenSession, je2.d(), null, 6);
                return;
            }
            kg8.b("BrightenPreviewTransitionCompatLHDR", 3, "<notifyPostureStateChanged> contentScaleMatrix is null");
        }
    }
}
