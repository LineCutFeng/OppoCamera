package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import com.oplus.gallery.photopager.d;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoSuperTextSection.kt */
/* loaded from: classes9.dex */
public final class wyg extends Lambda implements Function1<rc8, Unit> {
    final /* synthetic */ PhotoSuperTextSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wyg(PhotoSuperTextSection photoSuperTextSection) {
        super(1);
        this.this$0 = photoSuperTextSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(rc8 rc8) {
        invoke(rc8);
        return Unit.INSTANCE;
    }

    public final void invoke(rc8 rc8) {
        d e0;
        o90 o90;
        PhotoSuperTextSection photoSuperTextSection = this.this$0;
        Intrinsics.checkNotNull(rc8);
        photoSuperTextSection.getClass();
        int i = PhotoSuperTextSection.a.f14477a[rc8.f9368a.ordinal()];
        if (i == 1) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(photoSuperTextSection.D(), tfj.i(Dispatchers.INSTANCE), null, new syg(photoSuperTextSection, null), 2, null);
            photoSuperTextSection.c0();
            ajl ajl = photoSuperTextSection.e;
            if (ajl != null) {
                PhotoPagerSection b0 = photoSuperTextSection.b0();
                if (!(b0 == null || (e0 = b0.e0(photoSuperTextSection.W())) == null)) {
                    e0.d(ajl);
                }
                photoSuperTextSection.e = null;
            }
        } else if (i == 2) {
            Iterator<T> it = rc8.c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    o90 = null;
                    break;
                }
                FuncItem funcItem = (FuncItem) it.next();
                if (funcItem instanceof FuncItem.i) {
                    o90 = ((FuncItem.i) funcItem).b;
                    continue;
                } else {
                    o90 = null;
                    continue;
                }
                if (o90 != null) {
                    break;
                }
            }
            if (o90 == null) {
                kg8.G(3, "PhotoSuperTextSection", "refreshSelectionState ocrResult is null");
            } else if (o90.b()) {
                kg8.b("PhotoSuperTextSection", 3, "refreshSelectionState, slot has text, so bind selectionLayout");
                tyg tyg = new tyg(photoSuperTextSection, o90);
                SuperTextSelectionLayout superTextSelectionLayout = photoSuperTextSection.d;
                if (superTextSelectionLayout != null) {
                    tyg.invoke((tyg) superTextSelectionLayout);
                } else {
                    Context P = photoSuperTextSection.f13946a.P();
                    if (P == null) {
                        kg8.o("PhotoSuperTextSection", "ensureSelectionLayout, can't create selectionLayout because pageContext is null", null);
                    } else {
                        Job unused2 = BuildersKt__Builders_commonKt.launch$default(photoSuperTextSection.D(), Dispatchers.getDefault(), null, new pyg(P, photoSuperTextSection, tyg, null), 2, null);
                    }
                }
                PhotoPagerSection b02 = photoSuperTextSection.b0();
                if (b02 != null) {
                    b02.w0(photoSuperTextSection.f);
                }
            } else {
                kg8.b("PhotoSuperTextSection", 3, "refreshSelectionState, slot has no text, ");
            }
        }
    }
}
