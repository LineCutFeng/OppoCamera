package com.oplus.aiunit.vision;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.edittext.COUIEditText;
import com.oplus.gallery.foundation.ui.R$string;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextView.kt */
@SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$3\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 SingleEditWithCountDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/SingleEditWithCountDialog\n+ 5 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,97:1\n78#2:98\n71#3:99\n274#4,3:100\n277#4,8:126\n107#5:103\n79#5,22:104\n*S KotlinDebug\n*F\n+ 1 SingleEditWithCountDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/SingleEditWithCountDialog\n*L\n276#1:103\n276#1:104,22\n*E\n"})
/* loaded from: classes9.dex */
public final class xrk implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUIEditText f12241a;
    public final /* synthetic */ wrk b;

    public xrk(COUIEditText cOUIEditText, wrk wrk) {
        this.f12241a = cOUIEditText;
        this.b = wrk;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Button button;
        boolean z;
        boolean z2;
        int i4;
        boolean z3;
        String valueOf = String.valueOf(charSequence);
        int length = valueOf.length();
        COUIEditText cOUIEditText = this.f12241a;
        boolean z4 = false;
        if (length > 0) {
            int length2 = valueOf.length() - 1;
            int i5 = 0;
            boolean z5 = false;
            while (i5 <= length2) {
                if (!z5) {
                    i4 = i5;
                } else {
                    i4 = length2;
                }
                if (Intrinsics.compare((int) valueOf.charAt(i4), 32) <= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5) {
                    if (!z3) {
                        z5 = true;
                    } else {
                        i5++;
                    }
                } else if (!z3) {
                    break;
                } else {
                    length2--;
                }
            }
            if (valueOf.subSequence(i5, length2 + 1).toString().length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                cOUIEditText.setText("");
            }
        }
        wrk wrk = this.b;
        if (length > wrk.j) {
            Editable text = cOUIEditText.getText();
            if (text != null) {
                text.delete(i2 + i, i + i3);
            }
            kim.g(R$string.common_input_exceed_limit);
        }
        hw4 hw4 = wrk.b;
        if (hw4 != null) {
            Editable text2 = cOUIEditText.getText();
            if (text2 != null) {
                Intrinsics.checkNotNull(text2);
                if (text2.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    z4 = true;
                }
            }
            AlertDialog alertDialog = hw4.b;
            if (alertDialog != null) {
                button = alertDialog.getButton(-1);
            } else {
                button = null;
            }
            if (button != null) {
                button.setEnabled(z4);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
