package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.SurfaceControl;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;

/* compiled from: ISessionExecutor.kt */
/* loaded from: classes9.dex */
public interface xla {
    void a(xe2 xe2);

    boolean b(xe2 xe2, SurfaceControl.Transaction transaction, Bitmap bitmap, px6 px6);

    void c(xe2 xe2, IBrightenSession.SessionEvent sessionEvent);

    void d(xe2 xe2);

    boolean e(xe2 xe2, ux6 ux6, SurfaceControl.Transaction transaction, px6 px6);

    boolean f(xe2 xe2, EdrFlags edrFlags);

    void h(xe2 xe2, v4a v4a);

    boolean i(xe2 xe2, IHdrMetadataPack iHdrMetadataPack);

    boolean j(xe2 xe2, SurfaceControl.Transaction transaction, v9c v9c, px6 px6);

    void k(xe2 xe2, Size size, SurfaceControl.Transaction transaction, px6 px6);

    boolean l(xe2 xe2, SurfaceControl.Transaction transaction, IHdrMetadataPack iHdrMetadataPack, px6 px6);

    IBrightenSession.ChannelState m(xe2 xe2);
}
