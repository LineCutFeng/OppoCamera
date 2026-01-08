package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipSelectType;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.platform.usercenter.account.ams.apis.AcInnerCallbackWrapper;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class i40 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5339a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i40(int i, Object obj, Object obj2, Object obj3) {
        this.f5339a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5339a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                l40 l40 = (l40) obj3;
                p6f p6f = (p6f) obj2;
                vy4 vy4 = (vy4) obj;
                Intrinsics.checkNotNullParameter(l40, "this$0");
                Intrinsics.checkNotNullParameter(p6f, "$entry");
                Intrinsics.checkNotNullParameter(vy4, "$cropRect");
                if (!l40.w) {
                    l40.t = p6f;
                    l40.v = vy4;
                    zd6 zd6 = l40.e;
                    Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.EditorAiIDPhotoBaseState");
                    g50 g50 = ((yb6) zd6).q;
                    rug rug = null;
                    if (g50 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoPreviewManager");
                        g50 = null;
                    }
                    PhotoEditorView photoEditorView = l40.d;
                    Intrinsics.checkNotNullExpressionValue(photoEditorView, "access$getMPhotoView$p$s-1209206718(...)");
                    y40 c0 = l40.c0();
                    if (c0 != null) {
                        rug = c0.d;
                    }
                    g50.b(photoEditorView, l40.e0(rug, p6f, vy4), true);
                    xb6 xb6 = l40.z;
                    if (xb6 != null) {
                        xb6.y0(true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                igm igm = (igm) obj3;
                nc3 nc3 = (nc3) obj2;
                ClipViewWrapper F = igm.F(nc3, (ClipSelectType) obj);
                if (F == null) {
                    igm.u = false;
                    return;
                }
                igm.f(nc3.f7530a, nc3.b);
                TrackLayout trackLayout = igm.b;
                int layoutScrollX = trackLayout.getLayoutScrollX();
                int f = ((int) xmm.f(nc3.e)) + 1;
                int f2 = ((int) xmm.f(nc3.h())) - 1;
                if (f > layoutScrollX) {
                    trackLayout.c.f(f);
                } else if (f2 < layoutScrollX) {
                    trackLayout.c.f(f2);
                } else {
                    igm.u = false;
                }
                if (F.getTrackIndex() != 0) {
                    Rect rect = new Rect();
                    if (F.getLocalVisibleRect(rect)) {
                        int height = F.getHeight() - (rect.bottom - rect.top);
                        if (height > 0) {
                            if (F.getBottom() > trackLayout.getLayoutScrollY() + rect.bottom) {
                                trackLayout.f.smoothScrollTo(0, height);
                                return;
                            }
                            if (F.getTop() < trackLayout.getLayoutScrollY() + rect.top) {
                                trackLayout.f.smoothScrollTo(0, -height);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    trackLayout.f.smoothScrollTo(0, F.getTop());
                    return;
                }
                return;
            default:
                AcAccountScheduler.requestFinishImpl$lambda$5$lambda$4((AcAccountScheduler) obj3, (AcInnerCallbackWrapper) obj2, obj);
                return;
        }
    }
}
