package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 MosaicSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicSection\n*L\n1#1,432:1\n72#2:433\n73#2:437\n878#3,3:434\n*E\n"})
/* loaded from: classes10.dex */
public final class j5d implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MosaicSection f5758a;

    public j5d(MosaicSection mosaicSection) {
        this.f5758a = mosaicSection;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
        MosaicSection mosaicSection = this.f5758a;
        mosaicSection.b1(false);
        mosaicSection.c1(false);
    }
}
