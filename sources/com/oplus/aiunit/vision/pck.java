package com.oplus.aiunit.vision;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextView.kt */
@SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$3\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 SharedAlbumEditDialogHelper.kt\ncom/oplus/gallery/sharedalbumpage/view/SharedAlbumEditDialogHelper\n*L\n1#1,97:1\n78#2:98\n71#3:99\n103#4,3:100\n*E\n"})
/* loaded from: classes10.dex */
public final class pck implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AlertDialog f8437a;

    public pck(AlertDialog alertDialog) {
        this.f8437a = alertDialog;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        if (charSequence == null || charSequence.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        Button button = this.f8437a.getButton(-1);
        if (button != null) {
            button.setEnabled(z2);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
