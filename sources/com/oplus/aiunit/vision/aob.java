package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.statement.COUICheckBoxItemView;
import com.oplus.gallery.foundation.authorizing.ui.ListStatementBuilder;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.widget.EditorBottomActionBar;
import com.oplus.gallery.pictureeditorpage.app.text.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class aob implements COUICheckBox.OnStateChangeListener, EditorBottomActionBar.c, GestureRecognizerView.a, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f2012a;

    public /* synthetic */ aob(Object obj) {
        this.f2012a = obj;
    }

    @Override // com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.a
    public final void a() {
        PhotoEditorView photoEditorView = ((a) this.f2012a).p.c;
        if (photoEditorView != null) {
            photoEditorView.t();
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.EditorBottomActionBar.c
    public final void b(View view) {
        int i;
        OperatingSection operatingSection = (OperatingSection) this.f2012a;
        doj doj = OperatingSection.x;
        Intrinsics.checkNotNullParameter(operatingSection, "this$0");
        if (!e8k.g()) {
            vpa vpa = operatingSection.j;
            Object[] objArr = new Object[1];
            if (view != null) {
                i = view.getId();
            } else {
                i = -1;
            }
            objArr[0] = new qde(i);
            han.e(vpa, "OperatingVM/Action", objArr);
        }
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        String str = jzj.f6102a;
        return sn4.a("startService exception=", (Exception) this.f2012a);
    }

    @Override // com.coui.appcompat.checkbox.COUICheckBox.OnStateChangeListener
    public final void onStateChanged(COUICheckBox cOUICheckBox, int i) {
        ListStatementBuilder listStatementBuilder = (ListStatementBuilder) this.f2012a;
        int i2 = ListStatementBuilder.h;
        Intrinsics.checkNotNullParameter(listStatementBuilder, "this$0");
        LinearLayout linearLayout = listStatementBuilder.c;
        if (linearLayout != null) {
            boolean z = false;
            if (linearLayout.getChildCount() > 1) {
                int childCount = linearLayout.getChildCount();
                for (int i3 = 1; i3 < childCount; i3++) {
                    View childAt = linearLayout.getChildAt(i3);
                    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.coui.appcompat.statement.COUICheckBoxItemView");
                    if (((COUICheckBoxItemView) childAt).isChecked()) {
                        z = true;
                    }
                }
            }
            AlertDialog alertDialog = listStatementBuilder.g;
            if (alertDialog != null) {
                alertDialog.getButton(-1).setEnabled(z);
            }
        }
    }
}
