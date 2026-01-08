package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.tab.TabFragment;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.oplus.aiunit.core.callback.ConnectionCallback;
import com.oplus.aiunit.core.service.ServiceManager;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSettingsActivity;
import com.oplus.gallery.framework.abilities.scan.manager.GalleryScanSyncTaskManager;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerViewPagerAdapter;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class aql implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2036a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aql(Object obj, int i) {
        this.f2036a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2036a;
        StickerViewPagerAdapter stickerViewPagerAdapter = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                TabFragment tabFragment = (TabFragment) obj;
                int i2 = TabFragment.f1;
                Intrinsics.checkNotNullParameter(tabFragment, "this$0");
                tabFragment.Z3(false);
                return;
            case 1:
                MaterialTimePicker.M1((MaterialTimePicker) obj);
                return;
            case 2:
                ServiceManager.init$lambda$3((ConnectionCallback) obj);
                return;
            case 3:
                ((y0b) obj).c();
                return;
            case 4:
                CloudSettingsActivity cloudSettingsActivity = (CloudSettingsActivity) obj;
                int i3 = CloudSettingsActivity.F;
                Intrinsics.checkNotNullParameter(cloudSettingsActivity, "this$0");
                Boolean bool = cloudSettingsActivity.C;
                if (bool != null) {
                    do3.l(cloudSettingsActivity, bool.booleanValue(), true, null);
                }
                cloudSettingsActivity.C = null;
                return;
            case 5:
                GalleryScanSyncTaskManager.a((GalleryScanSyncTaskManager) obj);
                return;
            case 6:
                EliminateSection eliminateSection = (EliminateSection) obj;
                Intrinsics.checkNotNullParameter(eliminateSection, "this$0");
                doj doj = EliminateSection.g0;
                eliminateSection.G0();
                return;
            case 7:
                ((g90) obj).f4473a.f0();
                return;
            case 8:
                EditorStickerUIController editorStickerUIController = (EditorStickerUIController) obj;
                int i4 = EditorStickerUIController.a0;
                Intrinsics.checkNotNullParameter(editorStickerUIController, "this$0");
                StickerViewPagerAdapter stickerViewPagerAdapter2 = editorStickerUIController.R;
                if (stickerViewPagerAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewpagerAdapter");
                    stickerViewPagerAdapter2 = null;
                }
                stickerViewPagerAdapter2.getClass();
                sal sal = editorStickerUIController.E;
                Intrinsics.checkNotNullParameter(sal, "stickerRecyclerViewConfig");
                stickerViewPagerAdapter2.f = sal;
                StickerViewPagerAdapter stickerViewPagerAdapter3 = editorStickerUIController.R;
                if (stickerViewPagerAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewpagerAdapter");
                } else {
                    stickerViewPagerAdapter = stickerViewPagerAdapter3;
                }
                stickerViewPagerAdapter.notifyDataSetChanged();
                return;
            default:
                EditorTransformUIController.d.a((EditorTransformUIController) obj);
                return;
        }
    }
}
