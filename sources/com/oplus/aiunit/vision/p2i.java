package com.oplus.aiunit.vision;

import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementContentFragment;
import com.oplus.gallery.framework.app.GalleryApplication;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class p2i implements n2l.a, haa, COUIToolTips.OnCloseIconClickListener, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f8323a;

    public /* synthetic */ p2i(Object obj) {
        this.f8323a = obj;
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        PrivacyStatementContentFragment.e.invoke$lambda$0((PrivacyStatementContentFragment) this.f8323a);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.u6.invoke$lambda$0((jle) this.f8323a);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return ((Exception) this.f8323a).toString();
    }

    @Override // com.coui.appcompat.tooltips.COUIToolTips.OnCloseIconClickListener
    public final void onCloseIconClick() {
        zg6 zg6 = (zg6) this.f8323a;
        yla yla = (yla) ((GalleryApplication) zg6.c.getApplicationContext()).a(yla.class);
        if (yla != null) {
            yla.V2();
            yfa.b(yla);
        }
        zg6.W = null;
    }
}
