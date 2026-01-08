package com.oplus.aiunit.vision;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.edittext.COUIEditText;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextView.kt */
@SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 CustomInfoEditDialogHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/dialog/CustomInfoEditDialogHelper\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n270#2,3:98\n71#3:101\n77#4:102\n*E\n"})
/* loaded from: classes10.dex */
public final class y05 implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CustomInfoEditDialogHelper f12341a;
    public final /* synthetic */ COUIEditText b;

    public y05(CustomInfoEditDialogHelper customInfoEditDialogHelper, COUIEditText cOUIEditText) {
        this.f12341a = customInfoEditDialogHelper;
        this.b = cOUIEditText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Button button;
        boolean z;
        CustomInfoEditDialogHelper.b bVar;
        CustomInfoEditDialogHelper customInfoEditDialogHelper = this.f12341a;
        int i = customInfoEditDialogHelper.l;
        if (!(i == 0 || (bVar = customInfoEditDialogHelper.n) == null)) {
            bVar.a(i);
        }
        j16 j16 = customInfoEditDialogHelper.f15066a;
        if (j16 != null) {
            Editable text = this.b.getText();
            boolean z2 = false;
            if (text != null) {
                Intrinsics.checkNotNull(text);
                if (text.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    z2 = true;
                }
            }
            AlertDialog alertDialog = j16.b;
            if (alertDialog != null) {
                button = alertDialog.getButton(-1);
            } else {
                button = null;
            }
            if (button != null) {
                button.setEnabled(z2);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
