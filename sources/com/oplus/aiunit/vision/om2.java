package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.MutableLiveData;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.gallery.photoeditor.editingvvm.aihd.ui.AihdGuideDialogBuilder;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import com.oplus.gallery.videoeditorpage.video.business.transform.RotationOrientation;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class om2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8112a;
    public final /* synthetic */ Object b;

    public /* synthetic */ om2(Object obj, int i) {
        this.f8112a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        AlertDialog alertDialog;
        int i = this.f8112a;
        AlertDialog alertDialog2 = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIUserStatementDialog.initViewHolderBind$lambda$18$lambda$17((COUIUserStatementDialog) obj, view);
                return;
            case 1:
                AihdGuideDialogBuilder aihdGuideDialogBuilder = (AihdGuideDialogBuilder) obj;
                int i2 = AihdGuideDialogBuilder.d;
                Intrinsics.checkNotNullParameter(aihdGuideDialogBuilder, "this$0");
                if (!e8k.g() && (alertDialog = aihdGuideDialogBuilder.c) != null) {
                    if (alertDialog.isShowing()) {
                        alertDialog2 = alertDialog;
                    }
                    if (alertDialog2 != null) {
                        alertDialog2.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                EditorTransformUIController editorTransformUIController = (EditorTransformUIController) obj;
                Intrinsics.checkNotNullParameter(editorTransformUIController, "this$0");
                editorTransformUIController.l0().n();
                EditorTransformVM m0 = editorTransformUIController.m0();
                if (!m0.E()) {
                    kg8.H("EditorTransformVM", 3, new sv6(m0));
                    return;
                }
                kg8.c("EditorTransformVM", 3, tv6.INSTANCE);
                MutableLiveData<RotationOrientation> mutableLiveData = m0.g;
                RotationOrientation value = mutableLiveData.getValue();
                if (value != null) {
                    rsh rsh = (rsh) m0.c;
                    rsh.getClass();
                    kg8.c("PreviewAnimControllerImpl", 3, new osh(true));
                    rsh.d.b();
                    mutableLiveData.setValue(value.anticlockwiseRotate());
                    MutableLiveData<dfi> mutableLiveData2 = m0.l;
                    dfi value2 = mutableLiveData2.getValue();
                    if (value2 != null && value2.f3248a != 0) {
                        float f = 1.0f / value2.b;
                        Iterator<T> it = m0.k.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (((dfi) next).b == f) {
                                    z = true;
                                    continue;
                                } else {
                                    z = false;
                                    continue;
                                }
                                if (z) {
                                    alertDialog2 = next;
                                }
                            }
                        }
                        dfi dfi = (dfi) alertDialog2;
                        if (dfi != null) {
                            mutableLiveData2.setValue(dfi);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
