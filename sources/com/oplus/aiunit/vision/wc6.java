package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;

/* compiled from: EditorAiIDPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class wc6 implements BaseRecyclerAdapter.a<sl6> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ uc6 f11641a;

    public wc6(uc6 uc6) {
        this.f11641a = uc6;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, sl6 sl6) {
        this.f11641a.getClass();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void J(View view, int i, sl6 sl6) {
        this.f11641a.getClass();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, sl6 sl6) {
        ItemStatus itemStatus;
        boolean z;
        Integer num;
        String str;
        String str2;
        sl6 sl62 = sl6;
        if (sl62 != null) {
            itemStatus = sl62.getStatus();
        } else {
            itemStatus = null;
        }
        if (itemStatus == ItemStatus.DEFAULT || itemStatus == ItemStatus.READY_LOAD) {
            if (i != 2 || sl62.isEnable()) {
                z = false;
            } else {
                z = true;
            }
            uc6 uc6 = this.f11641a;
            rug rug = uc6.S;
            kge<Integer> kge = c9h.f2690a;
            if (sl62 != null) {
                num = Integer.valueOf(sl62.getViewId());
            } else {
                num = null;
            }
            int i2 = R$id.picture3d_editor_id_aiidphoto_tab_size;
            if (num != null && num.intValue() == i2) {
                str = "size";
            } else {
                int i3 = R$id.picture3d_editor_id_aiidphoto_tab_beauty;
                if (num != null && num.intValue() == i3) {
                    str = "beauty";
                } else {
                    int i4 = R$id.picture3d_editor_id_aiidphoto_tab_bg;
                    if (num != null && num.intValue() == i4) {
                        str = MeicamBackgroundStoryboard.JSON_TYPE_NAME;
                    } else {
                        str = null;
                    }
                }
            }
            if (str != null) {
                if (rug != null) {
                    int i5 = rug.g;
                    if (i5 == 1) {
                        str2 = "1";
                    } else if (i5 == 4) {
                        str2 = "2";
                    } else if (i5 == 10001) {
                        str2 = "3";
                    }
                    c9h.f(str, z, str2, null, 8);
                }
                str2 = null;
                c9h.f(str, z, str2, null, 8);
            }
            if (z) {
                rug rug2 = uc6.S;
                if (rug2 != null) {
                    int i6 = rug2.g;
                    if (i6 == 1) {
                        kim.g(R$string.picture3d_aiidphoto_idcard_only_support_white_bg);
                    } else if (i6 == 4) {
                        kim.g(R$string.picture3d_aiidphoto_drive_license_only_support_white_bg);
                    } else if (i6 == 10001) {
                        kim.g(R$string.picture3d_aiidphoto_social_secure_card_only_support_white_bg);
                    }
                }
            } else {
                uc6.i(view, i, sl62);
            }
        }
    }
}
