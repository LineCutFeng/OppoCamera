package com.oplus.gallery.basebiz.widget;

import com.oplus.aiunit.vision.n4b;
import com.oplus.gallery.basebiz.widget.PresentTypeGuideView;
import com.oplus.gallery.business_lib.model.data.config.PhotoPresentType;
import com.oplus.gallery.business_lib.ui.dialog.PhotoPresentGuideDialogBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PresentTypeGuideView.kt */
@SourceDebugExtension({"SMAP\nPresentTypeGuideView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentTypeGuideView.kt\ncom/oplus/gallery/basebiz/widget/PresentCheckGroup\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,429:1\n13309#2,2:430\n13374#2,3:432\n*S KotlinDebug\n*F\n+ 1 PresentTypeGuideView.kt\ncom/oplus/gallery/basebiz/widget/PresentCheckGroup\n*L\n408#1:430,2\n413#1:432,3\n*E\n"})
/* loaded from: classes8.dex */
public final class a implements PresentTypeGuideView.a {

    /* renamed from: a  reason: collision with root package name */
    public final PresentTypeGuideView[] f13527a;
    public final AbstractC0644a b;

    /* compiled from: PresentTypeGuideView.kt */
    /* renamed from: com.oplus.gallery.basebiz.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public interface AbstractC0644a {
    }

    public a(PresentTypeGuideView[] presentTypeGuideViewArr, n4b n4b) {
        Intrinsics.checkNotNullParameter(presentTypeGuideViewArr, "items");
        this.f13527a = presentTypeGuideViewArr;
        this.b = n4b;
        for (PresentTypeGuideView presentTypeGuideView : presentTypeGuideViewArr) {
            if (presentTypeGuideView != null) {
                presentTypeGuideView.setCheckChangeListener(this);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.widget.PresentTypeGuideView.a
    public final void a(PresentTypeGuideView presentTypeGuideView, boolean z) {
        Intrinsics.checkNotNullParameter(presentTypeGuideView, "view");
        if (z) {
            PresentTypeGuideView[] presentTypeGuideViewArr = this.f13527a;
            int length = presentTypeGuideViewArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                PresentTypeGuideView presentTypeGuideView2 = presentTypeGuideViewArr[i];
                int i3 = i2 + 1;
                if (presentTypeGuideView2 == presentTypeGuideView) {
                    AbstractC0644a aVar = this.b;
                    if (aVar != null) {
                        PhotoPresentGuideDialogBuilder photoPresentGuideDialogBuilder = (PhotoPresentGuideDialogBuilder) ((n4b) aVar).f7431a;
                        PhotoPresentType[] photoPresentTypeArr = PhotoPresentGuideDialogBuilder.j;
                        Intrinsics.checkNotNullParameter(photoPresentGuideDialogBuilder, "this$0");
                        Intrinsics.checkNotNullParameter(presentTypeGuideView, "<anonymous parameter 1>");
                        photoPresentGuideDialogBuilder.b = PhotoPresentGuideDialogBuilder.j[i2];
                        photoPresentGuideDialogBuilder.a();
                    }
                } else if (presentTypeGuideView2 != null) {
                    presentTypeGuideView2.setChecked(false);
                }
                i++;
                i2 = i3;
            }
        }
    }
}
