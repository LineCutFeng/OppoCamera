package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatTextView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorDialogSettingsCoverBinding;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitEraserMenu;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.EraserType;
import com.support.dialog.R$style;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class fal implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4055a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fal(Object obj, int i) {
        this.f4055a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        AppCompatTextView appCompatTextView;
        int i = this.f4055a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ial ial = (ial) obj;
                Intrinsics.checkNotNullParameter(ial, "this$0");
                Intrinsics.checkNotNullParameter(view, "view");
                qal qal = (qal) ial;
                qal.getClass();
                Intrinsics.checkNotNullParameter(view, "view");
                er4 er4 = qal.t;
                if (er4 != null) {
                    if (er4.f()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        return;
                    }
                }
                Ref.IntRef intRef = new Ref.IntRef();
                qal.y.t(new pal(intRef));
                Context context = qal.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                er4.a aVar = new er4.a(R$style.COUIAlertDialog_BottomWarning, context, Integer.valueOf(com.support.appcompat.R$style.Theme_COUI_Dark_Yellow));
                int i2 = R$string.base_comfirm_delete;
                mal mal = new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.mal
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        qal qal2 = qal.this;
                        Intrinsics.checkNotNullParameter(qal2, "this$0");
                        qal2.y.E();
                    }
                };
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                cOUIAlertDialogBuilder.setNeutralButton(i2, (DialogInterface.OnClickListener) mal);
                cOUIAlertDialogBuilder.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) new d6k(1));
                aVar.j(qal.getContext().getResources().getString(com.oplus.gallery.photoeditor.R$string.picture_editor_sticker_manage_delete_remind, Integer.valueOf(intRef.element)));
                er4 k = aVar.a();
                k.k();
                qal.t = k;
                return;
            case 1:
                j3k j3k = (j3k) obj;
                Intrinsics.checkNotNullParameter(j3k, "this$0");
                View.OnClickListener onClickListener = j3k.f5739a;
                VideoeditorDialogSettingsCoverBinding videoeditorDialogSettingsCoverBinding = j3k.c;
                if (videoeditorDialogSettingsCoverBinding != null) {
                    appCompatTextView = videoeditorDialogSettingsCoverBinding.d;
                } else {
                    appCompatTextView = null;
                }
                onClickListener.onClick(appCompatTextView);
                VideoEditorTrackerHelper.b("113", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                AlertDialog alertDialog = j3k.d;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    return;
                }
                return;
            default:
                DeToolkitEraserMenu deToolkitEraserMenu = (DeToolkitEraserMenu) obj;
                int i3 = DeToolkitEraserMenu.l;
                Intrinsics.checkNotNullParameter(deToolkitEraserMenu, "this$0");
                deToolkitEraserMenu.a(view);
                deToolkitEraserMenu.c(EraserType.LineEraser);
                return;
        }
    }
}
