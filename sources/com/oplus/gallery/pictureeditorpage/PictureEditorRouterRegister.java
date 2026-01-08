package com.oplus.gallery.pictureeditorpage;

import com.oplus.aiunit.vision.k1b;
import com.oplus.aiunit.vision.t6j;
import com.oplus.aiunit.vision.tn4;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.v6j;
import com.oplus.aiunit.vision.xn4;
import com.oplus.gallery.basebiz.dfm.IPictureEditorRouterRegister;
import kotlin.Metadata;

/* compiled from: PictureEditorRouterRegister.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/PictureEditorRouterRegister;", "Lcom/oplus/gallery/basebiz/dfm/IPictureEditorRouterRegister;", "<init>", "()V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PictureEditorRouterRegister implements IPictureEditorRouterRegister {
    @Override // com.oplus.aiunit.vision.nka
    public final void a() {
        t6j t6j = u6j.f10683a;
        t6j.a(new v6j("router://picture3d/crop_image_fragment", "com.oplus.gallery.pictureeditorpage.CropImageFragment"));
        t6j.a(new v6j("router://picture3d/gallery_action_transit_activity", "com.oplus.gallery.pictureeditorpage.GalleryActionTransitActivity"));
        t6j.a(new v6j("router://picture3d/photoeditor_activity", "com.oplus.gallery.pictureeditorpage.PhotoEditorActivity"));
        t6j.a(new v6j("router://main/picture_extend_activity", "com.oplus.gallery.pictureeditorpage.picture.PictureExtendActivity"));
        t6j.a(new v6j("router://picture/set_as_wallpaper_activity", "com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity"));
        t6j.a(new v6j("router://main/eliminate_introduction_panel_dialog", "com.oplus.gallery.pictureeditorpage.app.eliminate.ui.EliminateIntroductionDialog"));
        t6j.a(new v6j("router://main/group_photo_guide_panel_dialog", "com.oplus.gallery.pictureeditorpage.app.groupphoto.ui.GroupPhotoGuideDialog"));
        t6j.a(new v6j("router://photoedit/editing_fragment", "com.oplus.gallery.photoeditor.EditingFragment"));
        t6j.a(new v6j("router://picture3d/photoeditor_fragment", "com.oplus.gallery.pictureeditorpage.PhotoEditorFragment"));
    }

    @Override // com.oplus.aiunit.vision.nka
    public final void b() {
        tn4 tn4 = u6j.b;
        tn4.a(new xn4("com.oplus.gallery.business_lib.api.IEditorAiDM", "com.oplus.gallery.pictureeditorpage.EditorAiDM"));
        tn4.a(new xn4("com.oplus.gallery.business_lib.api.IPictureEditorDM", "com.oplus.gallery.pictureeditorpage.PictureEditorDM"));
    }

    @Override // com.oplus.aiunit.vision.nka
    public final void c() {
        u6j.c.a(new k1b("com.oplus.gallery.pictureeditorpage.PhotoEditModule", new String[]{"com.coloros.gallery3d", "com.oneplus.gallery"}, 100));
    }
}
