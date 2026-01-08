package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoFunctionalSection.kt */
@SourceDebugExtension({"SMAP\nPhotoFunctionalSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoFunctionalSection.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/PhotoFunctionalSection$notifyFunctionalAreaWhenOffsetIfNeed$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,578:1\n1855#2,2:579\n*S KotlinDebug\n*F\n+ 1 PhotoFunctionalSection.kt\ncom/oplus/gallery/photo_page/ui/section/photofunctional/PhotoFunctionalSection$notifyFunctionalAreaWhenOffsetIfNeed$1\n*L\n115#1:579,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ztf extends Lambda implements Function1<Rect, Unit> {
    final /* synthetic */ PhotoFunctionalSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ztf(PhotoFunctionalSection photoFunctionalSection) {
        super(1);
        this.this$0 = photoFunctionalSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Rect rect) {
        invoke(rect);
        return Unit.INSTANCE;
    }

    public final void invoke(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "offset");
        PhotoFunctionalSection photoFunctionalSection = this.this$0;
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = PhotoFunctionalSection.p;
        for (mtf mtf : photoFunctionalSection.e0().values()) {
            mtf.c(rect);
        }
    }
}
