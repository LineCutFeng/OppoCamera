package com.oplus.aiunit.vision;

import android.text.Editable;
import android.text.TextWatcher;
import com.coui.appcompat.edittext.COUIEditText;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextView.kt */
@SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 SingleEditWithCountDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/SingleEditWithCountDialog\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n261#2,2:98\n71#3:100\n77#4:101\n*E\n"})
/* loaded from: classes9.dex */
public final class yrk implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wrk f12685a;
    public final /* synthetic */ COUIEditText b;

    public yrk(COUIEditText cOUIEditText, wrk wrk) {
        this.f12685a = wrk;
        this.b = cOUIEditText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Editable text = this.b.getText();
        if (text != null) {
            Intrinsics.checkNotNull(text);
            text.length();
        }
        this.f12685a.getClass();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
