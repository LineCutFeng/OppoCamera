package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuShareActionRule;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuToOcrScannerActionRule;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuExecutor.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuExecutor.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/PhotoMenuExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,447:1\n1#2:448\n1855#3,2:449\n1855#3,2:451\n1855#3,2:453\n1855#3,2:455\n1855#3,2:457\n1855#3,2:459\n*S KotlinDebug\n*F\n+ 1 PhotoMenuExecutor.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/PhotoMenuExecutor\n*L\n409#1:449,2\n416#1:451,2\n426#1:453,2\n431#1:455,2\n436#1:457,2\n441#1:459,2\n*E\n"})
/* loaded from: classes8.dex */
public final class k9g implements oxc {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f6237a;
    public final oxc b;
    public final List<j3g> c;
    public final g9g d;

    public k9g(PhotoFragment photoFragment, iwh iwh, PhotoViewModel photoViewModel, csf csf) {
        BaseActivity baseActivity;
        List<j3g> list;
        Intrinsics.checkNotNullParameter(photoFragment, "fragment");
        Intrinsics.checkNotNullParameter(iwh, "session");
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(csf, "menuScope");
        this.f6237a = photoViewModel;
        this.b = csf;
        FragmentActivity activity = photoFragment.getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity == null) {
            kg8.o("PhotoMenuExecutor", "[doAction] error, activity is null or can't cast to BaseActivity", null);
            list = CollectionsKt.emptyList();
        } else {
            BottomMenuHelper bottomMenuHelper = new BottomMenuHelper(baseActivity, null);
            int i = R$id.action_dlna;
            int i2 = com.oplus.gallery.photo_page.R$id.action_projection;
            int i3 = com.oplus.gallery.photo_page.R$id.action_screencast;
            list = CollectionsKt.listOf((Object[]) new j3g[]{new kbg(com.oplus.gallery.photo_page.R$id.action_lens, photoViewModel, baseActivity), new vcg(com.oplus.gallery.photo_page.R$id.action_save, photoViewModel, baseActivity, iwh), new vcg(com.oplus.gallery.photo_page.R$id.action_shared_media_save, photoViewModel, baseActivity, iwh), new o3g(com.oplus.gallery.photo_page.R$id.action_cshot, photoViewModel, photoFragment, new int[]{4}), new PhotoMenuShareActionRule(com.oplus.gallery.photo_page.R$id.action_share, photoViewModel, photoFragment, baseActivity, iwh), new fbg(com.oplus.gallery.photo_page.R$id.action_import, photoViewModel, baseActivity, bottomMenuHelper), new w6g(com.oplus.gallery.photo_page.R$id.action_details, photoViewModel, baseActivity), new xbg(R$id.action_move_to, photoViewModel, photoFragment, baseActivity), new kcg(com.oplus.gallery.photo_page.R$id.action_recycle, photoViewModel, baseActivity, photoFragment, bottomMenuHelper, csf), new kcg(com.oplus.gallery.photo_page.R$id.action_delete_recycled, photoViewModel, baseActivity, photoFragment, bottomMenuHelper), new kcg(com.oplus.gallery.photo_page.R$id.action_restore_recycled, photoViewModel, baseActivity, photoFragment, bottomMenuHelper), new c9g(com.oplus.gallery.photo_page.R$id.action_encrypt, photoViewModel, baseActivity, photoFragment, bottomMenuHelper), new p9g(com.oplus.gallery.photo_page.R$id.action_favorites, photoViewModel, photoFragment), new zag(com.oplus.gallery.photo_page.R$id.action_transform_to_sdr, photoViewModel, photoFragment, baseActivity, iwh), new wdg(com.oplus.gallery.photo_page.R$id.action_self_splitting, photoViewModel, photoFragment, baseActivity), new icg(i, photoViewModel, baseActivity, new int[]{i}), new icg(i2, photoViewModel, baseActivity, new int[]{i2}), new icg(i3, photoViewModel, baseActivity, new int[]{i3}), new tcg(com.oplus.gallery.photo_page.R$id.action_rename_file, photoViewModel, baseActivity), new PhotoMenuToOcrScannerActionRule(com.oplus.gallery.photo_page.R$id.action_to_ocr_scanner, PhotoMenuToOcrScannerActionRule.OcrScannerPageType.DOCUMENT_SCANNER, photoViewModel, baseActivity), new PhotoMenuToOcrScannerActionRule(com.oplus.gallery.photo_page.R$id.action_to_ocr_scanner_super_text, PhotoMenuToOcrScannerActionRule.OcrScannerPageType.SUPER_TEXT, photoViewModel, baseActivity), new dfg(com.oplus.gallery.photo_page.R$id.action_convert_photo_to_pdf, photoViewModel, baseActivity), new beg(com.oplus.gallery.photo_page.R$id.action_setas_contact, photoViewModel, baseActivity), new dbg(com.oplus.gallery.photo_page.R$id.action_transform_heif_to_jpeg, photoViewModel, photoFragment, baseActivity, iwh), new peg(com.oplus.gallery.photo_page.R$id.action_slideshow, photoViewModel, photoFragment), new heg(com.oplus.gallery.photo_page.R$id.action_setas_wallpaper, photoViewModel, baseActivity), new ibg(com.oplus.gallery.photo_page.R$id.action_gallery, photoViewModel, baseActivity, photoFragment), new q9g(com.oplus.gallery.photo_page.R$id.action_getvideoframe, photoViewModel, photoFragment), new u6g(com.oplus.gallery.photo_page.R$id.action_cloud_download, photoViewModel, baseActivity), new oeg(com.oplus.gallery.photo_page.R$id.action_shared_media_tip, photoViewModel, baseActivity), new ncg(R$id.action_remove_from_label, photoViewModel, bottomMenuHelper), new pcg(R$id.action_free_face_from_group, photoViewModel, bottomMenuHelper), new neg(com.oplus.gallery.photo_page.R$id.action_shared_media_delete, photoViewModel), new x6g(com.oplus.gallery.photo_page.R$id.action_aiidphoto, photoViewModel, photoFragment, baseActivity, PhotoEditorType.AI_ID_PHOTO, null, null, 224), new rcg(com.oplus.gallery.photo_page.R$id.action_custom_remove_from_widget_list, photoViewModel, baseActivity, bottomMenuHelper), new rcg(com.oplus.gallery.photo_page.R$id.action_recommended_remove_from_widget_list, photoViewModel, baseActivity, bottomMenuHelper), new x6g(com.oplus.gallery.photo_page.R$id.action_enhancetext, photoViewModel, photoFragment, baseActivity, PhotoEditorType.ENHANCE_TEXT, csf, new int[]{1}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_supertext, photoViewModel, photoFragment, baseActivity, PhotoEditorType.SUPER_TEXT, csf, new int[]{2}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_ai_composition, photoViewModel, photoFragment, baseActivity, PhotoEditorType.AI_COMPOSITION, csf, new int[]{20}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_ai_repair_deblur, photoViewModel, photoFragment, baseActivity, PhotoEditorType.AI_REPAIR_DEBLUR, csf, new int[]{14}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_ai_scenery, photoViewModel, photoFragment, baseActivity, PhotoEditorType.AI_SCENERY, csf, new int[]{23}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_ai_repair_dereflection, photoViewModel, photoFragment, baseActivity, PhotoEditorType.AI_REPAIR_DEREFLECTION, csf, new int[]{14}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_ai_lighting, photoViewModel, photoFragment, baseActivity, PhotoEditorType.AI_LIGHTING, csf, new int[]{22}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_olive_slow_motion, photoViewModel, photoFragment, baseActivity, PhotoEditorType.OLIVE_SLOW_MOTION, csf, new int[]{27}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_passerby_eliminate, photoViewModel, photoFragment, baseActivity, PhotoEditorType.PASSERBY_ELIMINATE, csf, new int[]{15}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_ai_eliminate, photoViewModel, photoFragment, baseActivity, PhotoEditorType.AI_ELIMINATE, csf, new int[]{15}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_portrait_blur, photoViewModel, photoFragment, baseActivity, PhotoEditorType.PORTRAIT_BLUR, csf, new int[]{6}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_edit, photoViewModel, photoFragment, baseActivity, PhotoEditorType.NORMAL, csf, new int[]{5, 3}, 128), new gag(com.oplus.gallery.photo_page.R$id.action_save_to_gif, photoViewModel, photoFragment, baseActivity, PhotoEditorType.GIF_SYNTHESIS, csf, new int[]{7}), new x6g(com.oplus.gallery.photo_page.R$id.action_privacy_watermark, photoViewModel, photoFragment, baseActivity, PhotoEditorType.PRIVACY_WATERMARK, csf, new int[]{9}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_image_quality_enhance, photoViewModel, photoFragment, baseActivity, PhotoEditorType.IMAGE_QUALITY_ENHANCE, csf, new int[]{13}, 128), new lbg(com.oplus.gallery.photo_page.R$id.action_lns_result_menu, photoViewModel, photoFragment, baseActivity, csf, new int[]{10}), new r6g(com.oplus.gallery.photo_page.R$id.action_copy_to, photoViewModel, photoFragment), new ecg(com.oplus.gallery.photo_page.R$id.action_preview_check, photoViewModel), new x6g(com.oplus.gallery.photo_page.R$id.action_group_photo, photoViewModel, photoFragment, baseActivity, PhotoEditorType.GROUP_PHOTO, csf, new int[]{11}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_drop_picture_to_edit, photoViewModel, photoFragment, baseActivity, PhotoEditorType.DROP_PICTURE, csf, new int[]{12}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_ai_best_take, photoViewModel, photoFragment, baseActivity, PhotoEditorType.AI_BESTTAKE, csf, new int[]{21}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_export_olive, photoViewModel, photoFragment, baseActivity, PhotoEditorType.EXPORT_OLIVE, csf, new int[]{24}, 128), new x6g(com.oplus.gallery.photo_page.R$id.action_crop, photoViewModel, photoFragment, baseActivity, PhotoEditorType.TRANSFORM, csf, new int[]{28}, 128), new acg(com.oplus.gallery.photo_page.R$id.action_olive_photo, photoViewModel, baseActivity), new n9g(com.oplus.gallery.photo_page.R$id.action_export_video, photoViewModel, photoFragment), new hcg(com.oplus.gallery.photo_page.R$id.action_preview_selected, photoViewModel, baseActivity, photoFragment), new deg(com.oplus.gallery.photo_page.R$id.action_set_cover, photoViewModel, photoFragment), new sag(com.oplus.gallery.photo_page.R$id.action_google_pass_scan, photoViewModel), new ccg(com.oplus.gallery.photo_page.R$id.action_open_in_system_player, photoViewModel, baseActivity)});
        }
        this.c = list;
        this.d = new g9g(this);
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(photoViewModel), Dispatchers.getMain().getImmediate(), null, new d9g(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.oxc
    public final View a() {
        return this.b.a();
    }

    @Override // com.oplus.aiunit.vision.oxc
    public final void b(int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter("router://picture3d/picture_fragment", "routerName");
        this.b.b(i, bundle);
    }

    public final void c(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        for (j3g j3g : this.c) {
            j3g.k(bVar);
        }
    }
}
