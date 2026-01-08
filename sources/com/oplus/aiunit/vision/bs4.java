package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatTextView;
import com.customer.feedback.sdk.widget.ContainerView;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorDialogSettingsCoverBinding;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitEraserMenu;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.EraserType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bs4 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2493a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bs4(Object obj, int i) {
        this.f2493a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Function1<View, Unit> function1;
        AppCompatTextView appCompatTextView;
        int i = this.f2493a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ContainerView) obj).feedbacka(view);
                return;
            case 1:
                ba7 ba7 = (ba7) obj;
                Intrinsics.checkNotNullParameter(ba7, "this$0");
                if (!e8k.h(500) && (function1 = ba7.e) != null) {
                    Intrinsics.checkNotNull(view);
                    function1.invoke(view);
                    return;
                }
                return;
            case 2:
                j3k j3k = (j3k) obj;
                Intrinsics.checkNotNullParameter(j3k, "this$0");
                View.OnClickListener onClickListener = j3k.b;
                VideoeditorDialogSettingsCoverBinding videoeditorDialogSettingsCoverBinding = j3k.c;
                if (videoeditorDialogSettingsCoverBinding != null) {
                    appCompatTextView = videoeditorDialogSettingsCoverBinding.b;
                } else {
                    appCompatTextView = null;
                }
                onClickListener.onClick(appCompatTextView);
                VideoEditorTrackerHelper.b("114", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                AlertDialog alertDialog = j3k.d;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    return;
                }
                return;
            default:
                DeToolkitEraserMenu deToolkitEraserMenu = (DeToolkitEraserMenu) obj;
                int i2 = DeToolkitEraserMenu.l;
                Intrinsics.checkNotNullParameter(deToolkitEraserMenu, "this$0");
                deToolkitEraserMenu.a(view);
                deToolkitEraserMenu.c(EraserType.ClearEraser);
                deToolkitEraserMenu.h = true;
                return;
        }
    }
}
