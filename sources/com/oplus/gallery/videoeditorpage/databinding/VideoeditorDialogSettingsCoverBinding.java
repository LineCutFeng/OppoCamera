package com.oplus.gallery.videoeditorpage.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import com.coui.appcompat.dialog.widget.COUIAlertDialogClipCornerLinearLayout;

/* loaded from: classes11.dex */
public final class VideoeditorDialogSettingsCoverBinding implements ViewBinding {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final COUIAlertDialogClipCornerLinearLayout f15636a;
    @NonNull
    public final AppCompatTextView b;
    @NonNull
    public final View c;
    @NonNull
    public final AppCompatTextView d;
    @NonNull
    public final View e;

    public VideoeditorDialogSettingsCoverBinding(@NonNull COUIAlertDialogClipCornerLinearLayout cOUIAlertDialogClipCornerLinearLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull View view, @NonNull AppCompatTextView appCompatTextView3, @NonNull View view2) {
        this.f15636a = cOUIAlertDialogClipCornerLinearLayout;
        this.b = appCompatTextView2;
        this.c = view;
        this.d = appCompatTextView3;
        this.e = view2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.f15636a;
    }
}
