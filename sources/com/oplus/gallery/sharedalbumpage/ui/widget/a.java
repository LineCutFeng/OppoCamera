package com.oplus.gallery.sharedalbumpage.ui.widget;

import android.view.View;
import com.google.android.material.chip.ChipDrawable;
import com.oplus.gallery.sharedalbumpage.ui.widget.ChipEditText;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChipEditText.kt */
/* loaded from: classes10.dex */
public final class a extends ChipEditText.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ChipEditText f15446a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(ChipEditText chipEditText, ChipDrawable chipDrawable) {
        super(chipDrawable);
        this.f15446a = chipEditText;
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.widget.ChipEditText.a
    public final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "widget");
        int i = ChipEditText.e;
        this.f15446a.getClass();
    }
}
