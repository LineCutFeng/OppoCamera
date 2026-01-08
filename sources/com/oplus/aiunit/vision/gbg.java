package com.oplus.aiunit.vision;

import android.support.v4.media.session.PlaybackStateCompat;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.aiunit.vision.ywc;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FileUtils;

/* compiled from: PhotoMenuDefinition.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuDefinition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuDefinition.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/PhotoMenuItemInfoTable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,601:1\n1855#2:602\n1855#2,2:603\n1856#2:605\n*S KotlinDebug\n*F\n+ 1 PhotoMenuDefinition.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/PhotoMenuItemInfoTable\n*L\n316#1:602\n317#1:603,2\n316#1:605\n*E\n"})
/* loaded from: classes8.dex */
public final class gbg {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f4509a;

    public gbg() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a(linkedHashMap, R$id.action_google_pass_scan, 144115188075855872L, false, false, null);
        int i = R$id.action_recycle;
        int i2 = R$drawable.photopage_ic_menu_recycle_selector;
        int i3 = R$drawable.photopage_ic_menu_recycle_selector_light;
        a(linkedHashMap, i, 1, false, false, new ywc.c(i2, i3));
        a(linkedHashMap, R$id.action_restore_recycled, 1, false, false, new ywc.c(R$drawable.photopage_ic_menu_restore_selector, R$drawable.photopage_ic_menu_restore_selector_light));
        a(linkedHashMap, R$id.action_delete_recycled, 1, false, false, new ywc.c(i2, i3));
        int i4 = com.oplus.gallery.basebiz.R$id.action_free_face_from_group;
        a(linkedHashMap, i4, 1, false, false, null);
        a(linkedHashMap, R$id.action_share, 4, false, false, new ywc.c(R$drawable.photopage_ic_menu_share_selector, R$drawable.photopage_ic_menu_share_selector_light));
        a(linkedHashMap, R$id.action_setas_wallpaper, 32, false, false, null);
        a(linkedHashMap, R$id.action_transform_heif_to_jpeg, 256, false, true, null);
        a(linkedHashMap, R$id.action_edit, 512, false, true, new ywc.c(R$drawable.photopage_ic_menu_edit_selector, R$drawable.photopage_ic_menu_edit_selector_light));
        a(linkedHashMap, R$id.action_details, 1024, true, false, new ywc.c(R$drawable.photopage_ic_menu_details_selector, R$drawable.photopage_ic_menu_details_selector_light));
        a(linkedHashMap, R$id.action_import, 2048, false, false, new ywc.c(R$drawable.photopage_ic_menu_import_selector, R$drawable.photopage_ic_menu_import_selector_light));
        a(linkedHashMap, R$id.action_favorites, 8192, true, false, new ywc.c(R$drawable.photopage_ic_menu_favorites_selector, R$drawable.photopage_ic_menu_favorites_selector_light));
        a(linkedHashMap, R$id.action_setas_contact, 16384, false, false, null);
        a(linkedHashMap, R$id.action_encrypt, 32768, false, false, null);
        a(linkedHashMap, R$id.action_more, PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH, false, true, new ywc.c(R$drawable.photopage_ic_menu_more_selector, R$drawable.photopage_ic_menu_more_selector_light));
        a(linkedHashMap, R$id.action_slideshow, 131072, false, false, null);
        a(linkedHashMap, i4, 262144, false, false, null);
        int i5 = R$id.action_save;
        int i6 = R$drawable.photopage_ic_menu_save_selector;
        int i7 = R$drawable.photopage_ic_menu_save_selector_light;
        a(linkedHashMap, i5, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED, false, false, new ywc.c(i6, i7));
        a(linkedHashMap, com.oplus.gallery.basebiz.R$id.action_photo_jigsaw, 1048576, false, false, null);
        a(linkedHashMap, com.oplus.gallery.basebiz.R$id.action_move_to, 2097152, false, false, null);
        a(linkedHashMap, R$id.action_cshot, NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS, false, false, new ywc.c(R$drawable.photopage_ic_menu_cshot_selector, R$drawable.photopage_ic_menu_cshot_selector_light));
        a(linkedHashMap, R$id.action_enhancetext, 33554432, false, false, new ywc.c(R$drawable.photopage_ic_menu_enhancetext_selector, R$drawable.photopage_ic_menu_enhancetext_selector_light));
        a(linkedHashMap, com.oplus.gallery.basebiz.R$id.action_dlna, 67108864, false, false, null);
        a(linkedHashMap, R$id.action_getvideoframe, 134217728, false, false, new ywc.c(R$drawable.photopage_ic_menu_getvideoframe_selector, R$drawable.photopage_ic_menu_getvideoframe_selector_light));
        a(linkedHashMap, R$id.action_transform_to_sdr, 4294967296L, false, true, null);
        a(linkedHashMap, com.oplus.gallery.basebiz.R$id.action_remove_from_label, 8589934592L, false, false, null);
        a(linkedHashMap, R$id.action_rename_file, 34359738368L, false, true, null);
        a(linkedHashMap, R$id.action_convert_photo_to_pdf, 72057594037927936L, false, true, null);
        a(linkedHashMap, R$id.action_custom_remove_from_widget_list, 137438953472L, false, true, null);
        a(linkedHashMap, R$id.action_recommended_remove_from_widget_list, 2251799813685248L, false, true, null);
        a(linkedHashMap, R$id.action_aiidphoto, 274877906944L, false, false, new ywc.c(R$drawable.photopage_ic_menu_aiidphoto_selector, R$drawable.photopage_ic_menu_aiidphoto_selector_light));
        a(linkedHashMap, R$id.action_portrait_blur, 8796093022208L, false, true, new ywc.c(R$drawable.photopage_ic_menu_portrait_blur_selector, R$drawable.photopage_ic_menu_portrait_blur_selector_light));
        a(linkedHashMap, R$id.action_shared_media_tip, 549755813888L, false, false, new ywc.c(R$drawable.photopage_ic_menu_shared_media_upload_failed_tip, R$drawable.photopage_ic_menu_shared_media_upload_failed_tip_light));
        a(linkedHashMap, R$id.action_shared_media_delete, 1099511627776L, false, false, new ywc.c(i2, i3));
        a(linkedHashMap, R$id.action_shared_media_save, 2199023255552L, false, false, new ywc.c(i6, i7));
        a(linkedHashMap, R$id.action_self_splitting, 4398046511104L, false, true, new ywc.c(R$drawable.photopage_ic_menu_selfsplit_selector, R$drawable.photopage_ic_menu_selfsplit_selector_light));
        a(linkedHashMap, R$id.action_cloud_download, 35184372088832L, false, false, new ywc.c(R$drawable.photopage_ic_menu_cloud_download_selector, R$drawable.photopage_ic_menu_cloud_download_selector_light));
        a(linkedHashMap, R$id.action_save_to_gif, 17592186044416L, false, true, null);
        a(linkedHashMap, R$id.action_copy_to, NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_SSH, false, false, null);
        a(linkedHashMap, R$id.action_preview_check, 281474976710656L, true, false, new ywc.c(R$drawable.base_shape_btn_check_photo_menu, R$drawable.photopage_ic_menu_btn_check_light));
        a(linkedHashMap, R$id.action_group_photo, 140737488355328L, false, true, new ywc.c(R$drawable.photopage_ic_menu_group_photo_selector, R$drawable.photopage_ic_menu_group_photo_selector_light));
        a(linkedHashMap, R$id.action_olive_photo, 562949953421312L, false, true, new ywc.c(R$drawable.photopage_ic_menu_olive_selector, R$drawable.photopage_ic_menu_olive_selector_light));
        a(linkedHashMap, R$id.action_export_video, FileUtils.ONE_PB, false, true, null);
        a(linkedHashMap, R$id.action_preview_selected, 4503599627370496L, true, false, new ywc.c(com.oplus.gallery.basebiz.R$drawable.base_editor_ic_done_normal, R$drawable.photopage_ic_menu_done_normal_light));
        a(linkedHashMap, R$id.action_set_cover, 18014398509481984L, false, false, null);
        a(linkedHashMap, R$id.action_open_in_system_player, 288230376151711744L, false, false, null);
        a(linkedHashMap, R$id.action_export_olive, 576460752303423488L, false, false, null);
        this.f4509a = linkedHashMap;
    }

    public static final void a(LinkedHashMap linkedHashMap, int i, long j, boolean z, boolean z2, ywc ywc) {
        linkedHashMap.put(Integer.valueOf(i), new axc(i, j, z, z2, ywc));
    }
}
