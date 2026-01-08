package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSection.kt */
/* loaded from: classes9.dex */
public final class x7f extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoBrightenSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x7f(PhotoBrightenSection photoBrightenSection) {
        super(1);
        this.this$0 = photoBrightenSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        f v5;
        zv5<View, Drawable> zv5;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            PhotoBrightenSection photoBrightenSection = this.this$0;
            IBrightenSession.SessionEvent sessionEvent = IBrightenSession.SessionEvent.DISABLE_DOLBY_VISION;
            int i = PhotoBrightenSection.r;
            boolean q = photoBrightenSection.D().C().q();
            kg8.b("PhotoBrightenSection", 3, "updateDolbyEdrFlag. isSupport: " + q + ", flag: " + sessionEvent);
            if (q) {
                PhotoPagerSection c0 = photoBrightenSection.c0();
                d e0 = c0 != null ? c0.e0(e7j.g(photoBrightenSection.D().H())) : null;
                View v = (e0 == null || (zv5 = e0.k) == null) ? null : zv5.v();
                SurfaceView surfaceView = v instanceof SurfaceView ? (SurfaceView) v : null;
                if (surfaceView == null) {
                    kg8.l("PhotoBrightenSection", 3, "updateDolbyEdrFlag. surfaceView is null", null);
                    return;
                }
                SurfaceControl a2 = wx6.a(surfaceView);
                if (a2 == null) {
                    kg8.l("PhotoBrightenSection", 3, "updateDolbyEdrFlag. surfaceControl is null", null);
                    return;
                }
                pba pba = photoBrightenSection.d;
                if (pba != null && (v5 = pba.v5()) != null) {
                    v5.m(a2, sessionEvent);
                }
            }
        }
    }
}
