package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageAnimationEvent;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class f0h extends Lambda implements Function1<PhotoPageAnimationEvent, Unit> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3913a;

        static {
            int[] iArr = new int[PhotoPageAnimationEvent.values().length];
            try {
                iArr[PhotoPageAnimationEvent.ANIMATION_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoPageAnimationEvent.ANIMATION_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3913a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f0h(PhotoThumbLineSection photoThumbLineSection) {
        super(1);
        this.this$0 = photoThumbLineSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageAnimationEvent photoPageAnimationEvent) {
        invoke(photoPageAnimationEvent);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageAnimationEvent photoPageAnimationEvent) {
        int i;
        PhotoMenuSection photoMenuSection = (PhotoMenuSection) ((PhotoFragment) this.this$0.f13946a.w1()).getSections().a(PhotoMenuSection.class);
        if (photoMenuSection != null ? photoMenuSection.l0() : false) {
            if (photoPageAnimationEvent == null) {
                i = -1;
            } else {
                i = a.f3913a[photoPageAnimationEvent.ordinal()];
            }
            if (i == 1) {
                ThumbLineRecyclerView thumbLineRecyclerView = this.this$0.g;
                if (thumbLineRecyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
                    thumbLineRecyclerView = null;
                }
                thumbLineRecyclerView.setBackgroundColor(0);
            } else if (i == 2) {
                PhotoThumbLineSection.c0(this.this$0);
            }
        }
    }
}
