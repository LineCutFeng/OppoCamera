package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSuperTextSection.kt */
/* loaded from: classes9.dex */
public final class tyg extends Lambda implements Function1<SuperTextSelectionLayout, Unit> {
    final /* synthetic */ o90 $ocrResult;
    final /* synthetic */ PhotoSuperTextSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tyg(PhotoSuperTextSection photoSuperTextSection, o90 o90) {
        super(1);
        this.this$0 = photoSuperTextSection;
        this.$ocrResult = o90;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SuperTextSelectionLayout superTextSelectionLayout) {
        invoke(superTextSelectionLayout);
        return Unit.INSTANCE;
    }

    public final void invoke(SuperTextSelectionLayout superTextSelectionLayout) {
        Intrinsics.checkNotNullParameter(superTextSelectionLayout, "selectionLayout");
        superTextSelectionLayout.setImageMatrix(this.this$0.g);
        n90 n90 = this.$ocrResult.b;
        superTextSelectionLayout.setData(n90 != null ? n90.a() : null);
    }
}
