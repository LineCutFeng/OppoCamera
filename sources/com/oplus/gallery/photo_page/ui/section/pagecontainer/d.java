package com.oplus.gallery.photo_page.ui.section.pagecontainer;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.b;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoContainerSection.kt */
@SourceDebugExtension({"SMAP\nPhotoContainerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$changeBottomDecorationChildViewVisibility$1\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,3052:1\n55#2,4:3053\n*S KotlinDebug\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$changeBottomDecorationChildViewVisibility$1\n*L\n1385#1:3053,4\n*E\n"})
/* loaded from: classes9.dex */
public final class d extends Lambda implements Function0<Unit> {
    final /* synthetic */ b.a $detailsViewState;
    final /* synthetic */ boolean $show;
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(PhotoContainerSection photoContainerSection, b.a aVar, boolean z) {
        super(0);
        this.this$0 = photoContainerSection;
        this.$detailsViewState = aVar;
        this.$show = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        View view = this.this$0.h;
        ViewGroup viewGroup = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDecorationView");
            view = null;
        }
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        }
        if (viewGroup != null) {
            b.a aVar = this.$detailsViewState;
            boolean z = aVar.c;
            boolean z2 = this.$show;
            PhotoContainerSection photoContainerSection = this.this$0;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (!aVar.d.contains(Integer.valueOf(childAt.getId()))) {
                    boolean z3 = childAt.getId() == R$id.bottom_bar_container ? z2 : z;
                    if (!photoContainerSection.J0(childAt, z3)) {
                        e.d dVar = e.d.g;
                        Lazy lazy = photoContainerSection.W;
                        if (!z3) {
                            ((a) lazy.getValue()).c.add(childAt);
                            e.a aVar2 = e.b.f.b;
                            PhotoContainerSection.u0(photoContainerSection, childAt, dVar, false, aVar2.d, aVar2.e, null, 38);
                        } else if (((a) lazy.getValue()).c.contains(childAt)) {
                            e.a aVar3 = e.c.d.b;
                            PhotoContainerSection.L0(photoContainerSection, childAt, dVar, false, aVar3.d, aVar3.e, null, 18);
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
