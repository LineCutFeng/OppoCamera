package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumTimelineTopTipView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ppg implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8601a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ppg(Object obj, int i) {
        this.f8601a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f8601a;
        boolean z = false;
        Object obj = this.b;
        switch (i) {
            case 0:
                PhotoPlaybackOverlay photoPlaybackOverlay = (PhotoPlaybackOverlay) obj;
                Intrinsics.checkNotNullParameter(photoPlaybackOverlay, "this$0");
                if (e8k.g()) {
                    kg8.K("PhotoPlaybackOverlay", "playbackOverlayBtn.onClick isFastDoubleClick", null);
                    return;
                } else if (!photoPlaybackOverlay.i.n()) {
                    photoPlaybackOverlay.g();
                    return;
                } else {
                    vch vch = photoPlaybackOverlay.e;
                    if (vch != null && !vch.f) {
                        z = true;
                    }
                    if (z) {
                        kg8.i("PhotoPlaybackOverlay", upg.INSTANCE, 2);
                        return;
                    }
                    Context context = photoPlaybackOverlay.b.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    vch vch2 = new vch(context, photoPlaybackOverlay.f14467a.B0());
                    photoPlaybackOverlay.e = vch2;
                    vch2.c = new vpg(photoPlaybackOverlay);
                    vch2.a();
                    return;
                }
            case 1:
                uc6 uc6 = (uc6) obj;
                Intrinsics.checkNotNullParameter(uc6, "this$0");
                if (!uc6.D0() && uc6.U != null) {
                    COUIToolTips cOUIToolTips = uc6.T;
                    Context context2 = uc6.c;
                    if (cOUIToolTips == null) {
                        COUIToolTips cOUIToolTips2 = new COUIToolTips(context2, 1);
                        cOUIToolTips2.setDismissOnTouchOutside(true);
                        uc6.T = cOUIToolTips2;
                    }
                    COUIToolTips cOUIToolTips3 = uc6.T;
                    if (cOUIToolTips3 != null && cOUIToolTips3.isShowing()) {
                        z = true;
                    }
                    if (!z) {
                        COUIToolTips cOUIToolTips4 = uc6.T;
                        if (cOUIToolTips4 != null) {
                            cOUIToolTips4.setContent(context2.getString(R$string.picture3d_aiidphoto_desc_one) + '\n' + context2.getString(R$string.picture3d_aiidphoto_desc_two));
                            cOUIToolTips4.show(uc6.U);
                            return;
                        }
                        return;
                    }
                    uc6.C0();
                    return;
                }
                return;
            case 2:
                COUICheckBox cOUICheckBox = (COUICheckBox) obj;
                cOUICheckBox.setChecked(!cOUICheckBox.isChecked());
                return;
            default:
                Function0 function0 = (Function0) obj;
                int i2 = SharedAlbumTimelineTopTipView.g;
                Intrinsics.checkNotNullParameter(function0, "$click");
                function0.invoke();
                return;
        }
    }
}
