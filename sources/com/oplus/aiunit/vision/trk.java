package com.oplus.aiunit.vision;

import android.text.Editable;
import android.text.TextWatcher;
import com.coui.appcompat.edittext.COUIEditText;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextView.kt */
@SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 SingleEditDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/SingleEditDialog\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n282#2,2:98\n71#3:100\n77#4:101\n*E\n"})
/* loaded from: classes9.dex */
public final class trk implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ prk f10484a;
    public final /* synthetic */ COUIEditText b;

    public trk(COUIEditText cOUIEditText, prk prk) {
        this.f10484a = prk;
        this.b = cOUIEditText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable text = this.b.getText();
        if (text != null) {
            Intrinsics.checkNotNull(text);
            text.length();
        }
        this.f10484a.getClass();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
