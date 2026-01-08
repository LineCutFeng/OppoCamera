package com.oplus.aiunit.vision;

import android.view.ActionMode;
import android.view.Menu;
import androidx.annotation.IdRes;
import androidx.collection.ArraySet;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class vxf implements yob {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoLnSSection f11456a;

    public vxf(PhotoLnSSection photoLnSSection) {
        this.f11456a = photoLnSSection;
    }

    @Override // com.oplus.aiunit.vision.yob
    public final void a(ActionMode actionMode) {
        Intrinsics.checkNotNullParameter(actionMode, RequestParamConstant.RSP_KEY_MODE);
    }

    @Override // com.oplus.aiunit.vision.yob
    public final void b(tob tob, Menu menu) {
        Intrinsics.checkNotNullParameter(tob, "lnSActionMenu");
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        int i = PhotoLnSSection.F;
        tob.d(menu, this.f11456a.i0());
    }

    @Override // com.oplus.aiunit.vision.yob
    public final boolean c(@IdRes int i) {
        int i2 = R$id.lns_menu_action_copy;
        PhotoLnSSection photoLnSSection = this.f11456a;
        if (i == i2) {
            int i3 = PhotoLnSSection.F;
            photoLnSSection.getClass();
            photoLnSSection.c0(new azf(photoLnSSection));
            photoLnSSection.g0().m("copy", photoLnSSection.d0().a());
            photoLnSSection.h0("performCopyClick");
            return true;
        } else if (i == R$id.lns_menu_action_save) {
            int i4 = PhotoLnSSection.F;
            photoLnSSection.getClass();
            photoLnSSection.c0(new bzf(photoLnSSection));
            photoLnSSection.g0().m("save", photoLnSSection.d0().a());
            photoLnSSection.h0("performSaveClick");
            return true;
        } else if (i == R$id.lns_menu_action_share) {
            int i5 = PhotoLnSSection.F;
            photoLnSSection.getClass();
            photoLnSSection.c0(new dzf(photoLnSSection));
            photoLnSSection.g0().m("share", photoLnSSection.d0().a());
            photoLnSSection.h0("performShareClick");
            return true;
        } else {
            int i6 = 0;
            if (i == R$id.lns_menu_action_select_all) {
                int i7 = PhotoLnSSection.F;
                rqb rqb = photoLnSSection.d0().f11328a;
                rqb.getClass();
                ArraySet arraySet = new ArraySet();
                List<prb> list = rqb.e;
                if (list != null) {
                    for (Object obj : list) {
                        int i8 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        prb prb = (prb) obj;
                        if (!rqb.f.contains(Integer.valueOf(i6))) {
                            arraySet.add(Integer.valueOf(i6));
                        }
                        i6 = i8;
                    }
                }
                rqb.c(arraySet);
                photoLnSSection.g0().d.d.b = true;
                return true;
            } else if (i != R$id.lns_menu_action_save_to_sticker) {
                return false;
            } else {
                int i9 = PhotoLnSSection.F;
                photoLnSSection.getClass();
                photoLnSSection.c0(new czf(photoLnSSection));
                photoLnSSection.g0().m("save_as_sticker", photoLnSSection.d0().a());
                photoLnSSection.h0("performSaveToStickerClick");
                return true;
            }
        }
    }
}
