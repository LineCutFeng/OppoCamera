package com.oplus.aiunit.vision;

import android.text.Editable;
import android.text.TextWatcher;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextView.kt */
@SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$3\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 CustomInfoEditDialogHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/dialog/CustomInfoEditDialogHelper\n+ 5 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,97:1\n78#2:98\n71#3:99\n274#4:100\n275#4,2:124\n107#5:101\n79#5,22:102\n*S KotlinDebug\n*F\n+ 1 CustomInfoEditDialogHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/dialog/CustomInfoEditDialogHelper\n*L\n274#1:101\n274#1:102,22\n*E\n"})
/* loaded from: classes10.dex */
public final class z05 implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CustomInfoEditDialogHelper f12782a;

    public z05(CustomInfoEditDialogHelper customInfoEditDialogHelper) {
        this.f12782a = customInfoEditDialogHelper;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String str;
        String obj;
        int i4;
        boolean z;
        if (charSequence == null || (obj = charSequence.toString()) == null) {
            str = null;
        } else {
            int length = obj.length() - 1;
            int i5 = 0;
            boolean z2 = false;
            while (i5 <= length) {
                if (!z2) {
                    i4 = i5;
                } else {
                    i4 = length;
                }
                if (Intrinsics.compare((int) obj.charAt(i4), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i5++;
                    }
                } else if (!z) {
                    break;
                } else {
                    length--;
                }
            }
            str = obj.subSequence(i5, length + 1).toString();
        }
        CustomInfoEditDialogHelper.a aVar = this.f12782a.m;
        if (aVar != null) {
            aVar.b(str);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
