package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.constraintlayout.helper.widget.Carousel;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.oplus.aiunit.eraser.client.InpaintClient;
import com.oplus.aiunit.vision.rc5;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoSection;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.videoeditorpage.VideoEditorModule;
import com.oplus.gallery.videoeditorpage.memories.util.VideoStorageHelper;
import com.oplus.gallery.videoeditorpage.video.business.base.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d73 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3140a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d73(Object obj, int i) {
        this.f3140a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uri;
        Uri uri2;
        int i = this.f3140a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Carousel.a((Carousel) obj);
                return;
            case 1:
                ProfileInstallerInitializer.c((Context) obj);
                return;
            case 2:
                InpaintClient.InternalPaintCallback.a((InpaintClient.InternalPaintCallback) obj);
                return;
            case 3:
                TimelineView timelineView = (TimelineView) obj;
                KProperty<Object>[] kPropertyArr = TimelineView.i0;
                Intrinsics.checkNotNullParameter(timelineView, "this$0");
                FastScrollerButtonView fastScrollerButtonView = timelineView.q;
                if (fastScrollerButtonView != null) {
                    fastScrollerButtonView.setVisibility(8);
                    return;
                }
                return;
            case 4:
                AILogoSection aILogoSection = (AILogoSection) obj;
                doj doj = AILogoSection.u;
                Intrinsics.checkNotNullParameter(aILogoSection, "this$0");
                aILogoSection.y0();
                return;
            case 5:
                at6 at6 = (at6) obj;
                Intrinsics.checkNotNullParameter(at6, "this$0");
                at6.h.V();
                at6.b.F.h(at6);
                return;
            case 6:
                PanelDialog.M1((PanelDialog) obj);
                return;
            case 7:
                VideoEditorModule videoEditorModule = (VideoEditorModule) obj;
                Intrinsics.checkNotNullParameter(videoEditorModule, "this$0");
                Application application = videoEditorModule.f15340a;
                String e = rdn.e(application, "key_video_editor_temp_save_name_pref", null);
                String e2 = rdn.e(application, "key_video_editor_temp_save_dir_pref", null);
                String e3 = rdn.e(application, "key_video_editor_temp_save_uri_pref", null);
                if (!TextUtils.isEmpty(e) && !TextUtils.isEmpty(e2)) {
                    try {
                        tt7 tt7 = new tt7(e2, e);
                        rc5.a aVar = new rc5.a();
                        aVar.f9367a = tt7;
                        if (TextUtils.isEmpty(e3)) {
                            uri2 = null;
                        } else {
                            uri2 = Uri.parse(e3);
                        }
                        aVar.c = uri2;
                        aVar.b = Boolean.FALSE;
                        if (ut7.j().d(zt4.f13129a, new rc5(aVar))) {
                            kg8.e("VideoStorageHelper", "deleteTemporaryVideoFile found and delete success", null);
                            rdn.h(application, "key_video_editor_temp_save_name_pref", null);
                            rdn.h(application, "key_video_editor_temp_save_dir_pref", null);
                            rdn.h(application, "key_video_editor_temp_save_uri_pref", null);
                        } else {
                            kg8.K("VideoStorageHelper", "deleteTemporaryVideoFile, delete temporary file failed. temporaryFile = " + tt7, null);
                        }
                    } catch (Exception e4) {
                        kg8.K("VideoStorageHelper", "deleteTemporaryVideoFile, e: ", e4);
                    }
                }
                VideoStorageHelper.a(VideoStorageHelper.VideoType.MEMORIES, OplusEnvironment.StorageType.PHONE_STORAGE, oj5.i.f());
                String e5 = rdn.e(application, "key_memories_video_pref", null);
                String e6 = rdn.e(application, "key_memories_video_uri_pref", null);
                if (VideoStorageHelper.f15692a != null && !TextUtils.isEmpty(e5)) {
                    try {
                        tt7 tt72 = new tt7(VideoStorageHelper.f15692a, e5);
                        rc5.a aVar2 = new rc5.a();
                        aVar2.f9367a = tt72;
                        if (TextUtils.isEmpty(e6)) {
                            uri = null;
                        } else {
                            uri = Uri.parse(e6);
                        }
                        aVar2.c = uri;
                        aVar2.b = Boolean.FALSE;
                        if (ut7.j().d(zt4.f13129a, new rc5(aVar2))) {
                            kg8.e("VideoStorageHelper", "deleteMemoriesTempFile found and delete success", null);
                            rdn.h(application, "key_memories_video_pref", null);
                            rdn.h(application, "key_memories_video_uri_pref", null);
                            return;
                        }
                        kg8.K("VideoStorageHelper", "deleteMemoriesTempFile, delete temporary file failed. temporaryFile = " + tt72, null);
                        return;
                    } catch (Exception e7) {
                        kg8.K("VideoStorageHelper", "deleteMemoriesTempFile, e: ", e7);
                        return;
                    }
                } else {
                    return;
                }
            default:
                c cVar = (c) obj;
                int i2 = c.x;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                cVar.b1(0);
                return;
        }
    }
}
