package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.aiunit.vision.vii;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineAnimator;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoThumbLineAnimator.kt */
@SourceDebugExtension({"SMAP\nPhotoThumbLineAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoThumbLineAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineAnimator$animateLayout$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,635:1\n766#2:636\n857#2,2:637\n1855#2,2:639\n*S KotlinDebug\n*F\n+ 1 PhotoThumbLineAnimator.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/PhotoThumbLineAnimator$animateLayout$1\n*L\n383#1:636\n383#1:637,2\n383#1:639,2\n*E\n"})
/* loaded from: classes9.dex */
public final class i extends Lambda implements Function0<Unit> {
    final /* synthetic */ RecyclerView.ViewHolder $holder;
    final /* synthetic */ PhotoThumbLineAnimator this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i(PhotoThumbLineAnimator photoThumbLineAnimator, RecyclerView.ViewHolder viewHolder) {
        super(0);
        this.this$0 = photoThumbLineAnimator;
        this.$holder = viewHolder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoThumbLineAnimator photoThumbLineAnimator = this.this$0;
        Lazy<COUISpringInterpolator> lazy = PhotoThumbLineAnimator.s;
        RecyclerView.ViewHolder viewHolder = this.$holder;
        ArrayList<PhotoThumbLineAnimator.c> arrayList = new ArrayList();
        for (Object obj : photoThumbLineAnimator.f()) {
            if (Intrinsics.areEqual(((PhotoThumbLineAnimator.c) obj).f14493a, viewHolder)) {
                arrayList.add(obj);
            }
        }
        PhotoThumbLineAnimator photoThumbLineAnimator2 = this.this$0;
        for (PhotoThumbLineAnimator.c cVar : arrayList) {
            vii vii = cVar.e;
            if (vii != null) {
                vii.d();
            }
            cVar.d.b(false);
            photoThumbLineAnimator2.f().remove(cVar);
        }
    }
}
