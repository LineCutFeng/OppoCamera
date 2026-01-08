package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.poplist.COUIPopupWindow;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.VerticalWrapperLayout;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MosaicSeekBarPopupWindow.kt */
/* loaded from: classes10.dex */
public final class u5d extends COUIPopupWindow {
    @SuppressLint({"InflateParams"})

    /* renamed from: a  reason: collision with root package name */
    public final View f10651a;
    public final COUISeekBar b;
    public final VerticalWrapperLayout c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u5d(BaseActivity baseActivity) {
        super(baseActivity);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        View inflate = LayoutInflater.from(baseActivity).inflate(R$layout.photo_editor_mosaic_seekbar, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.f10651a = inflate;
        View findViewById = inflate.findViewById(R$id.mosaic_stroke_seek_bar);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.b = (COUISeekBar) findViewById;
        View findViewById2 = inflate.findViewById(R$id.seekBar_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.c = (VerticalWrapperLayout) findViewById2;
        setContentView(inflate);
    }
}
