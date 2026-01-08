package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.AlbumGroupSortFragment;
import com.oplus.gallery.foundation.ui.widget.BlockingSnackBar;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.ui.AIGraffitiGuideDialog;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class gm2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4645a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gm2(Object obj, int i) {
        this.f4645a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f4645a;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIUserStatementDialog.initTinyView$lambda$35$lambda$34((COUIUserStatementDialog) obj, view);
                return;
            case 1:
                xf0.invoke$lambda$2((AlbumGroupSortFragment) obj, view);
                return;
            case 2:
                AIGraffitiGuideDialog aIGraffitiGuideDialog = (AIGraffitiGuideDialog) obj;
                int i2 = AIGraffitiGuideDialog.d;
                Intrinsics.checkNotNullParameter(aIGraffitiGuideDialog, "this$0");
                if (!e8k.g()) {
                    aIGraffitiGuideDialog.getClass();
                    AlertDialog alertDialog = aIGraffitiGuideDialog.c;
                    if (alertDialog != null) {
                        if (!alertDialog.isShowing()) {
                            alertDialog = null;
                        }
                        if (alertDialog != null) {
                            alertDialog.dismiss();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                OliveSection oliveSection = (OliveSection) obj;
                doj doj = OliveSection.j0;
                Intrinsics.checkNotNullParameter(oliveSection, "this$0");
                if (!e8k.g()) {
                    BlockingSnackBar blockingSnackBar = oliveSection.Q;
                    if (blockingSnackBar != null) {
                        blockingSnackBar.a();
                    }
                    vpa vpa = oliveSection.j;
                    laj laj = (laj) han.b(vpa, "OliveVM/ExportPhotoData");
                    if (laj != null) {
                        Object obj2 = (rba) laj.a("KEY_HDR_IMAGE_CONTENT", "OliveSection");
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        han.e(vpa, "OliveVM/UpdateCustomizeHdrDrawable", obj2);
                        han.e(vpa, "OutputVM/LookExportFile", laj);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
