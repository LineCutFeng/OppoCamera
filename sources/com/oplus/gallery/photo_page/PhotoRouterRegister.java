package com.oplus.gallery.photo_page;

import com.oplus.aiunit.vision.k1b;
import com.oplus.aiunit.vision.t6j;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.v6j;
import com.oplus.gallery.basebiz.dfm.IPhotoRouterRegister;
import kotlin.Metadata;

/* compiled from: PhotoRouterRegister.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photo_page/PhotoRouterRegister;", "Lcom/oplus/gallery/basebiz/dfm/IPhotoRouterRegister;", "<init>", "()V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PhotoRouterRegister implements IPhotoRouterRegister {
    @Override // com.oplus.aiunit.vision.nka
    public final void a() {
        t6j t6j = u6j.f10683a;
        t6j.a(new v6j("router://photopage/cshot_activity", "com.oplus.gallery.cshot_page.ui.CShotActivity"));
        t6j.a(new v6j("router://picture3d/picture_fragment", "com.oplus.gallery.photo_page.ui.PhotoFragment"));
        t6j.a(new v6j("router://selfsplit/selfsplit_activity", "com.oplus.gallery.photo_page.ui.PhotoSelfSplitActivity"));
        t6j.a(new v6j("router://main/view_gallery_activity", "com.oppo.gallery3d.app.ViewGallery"));
        t6j.a(new v6j("router://main/inner_gallery_activity", "com.oppo.gallery3d.app.ViewGalleryInner"));
    }

    @Override // com.oplus.aiunit.vision.nka
    public final void c() {
        u6j.c.a(new k1b("com.oplus.gallery.photo_page.PhotoModule", new String[]{"com.coloros.gallery3d", "com.oneplus.gallery"}, 100));
    }

    @Override // com.oplus.aiunit.vision.nka
    public final void b() {
    }
}
