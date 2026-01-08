package com.oplus.aiunit.vision;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextView.kt */
@SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 LocalAudioFragment.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/local/LocalAudioFragment\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n545#2,9:98\n71#3:107\n77#4:108\n*E\n"})
/* loaded from: classes11.dex */
public final class yub implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Button f12719a;

    public yub(Button button) {
        this.f12719a = button;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        if (editable == null || editable.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Button button = this.f12719a;
        if (z) {
            button.setEnabled(false);
            button.setAlpha(0.3f);
            return;
        }
        button.setEnabled(true);
        button.setAlpha(1.0f);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
