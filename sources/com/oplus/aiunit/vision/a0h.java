package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class a0h extends Lambda implements Function1<DetailsPanelTransitionStatus, Unit> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1741a;

        static {
            int[] iArr = new int[DetailsPanelTransitionStatus.values().length];
            try {
                iArr[DetailsPanelTransitionStatus.EnterStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailsPanelTransitionStatus.ExitStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f1741a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a0h(PhotoThumbLineSection photoThumbLineSection) {
        super(1);
        this.this$0 = photoThumbLineSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DetailsPanelTransitionStatus detailsPanelTransitionStatus) {
        invoke(detailsPanelTransitionStatus);
        return Unit.INSTANCE;
    }

    public final void invoke(DetailsPanelTransitionStatus detailsPanelTransitionStatus) {
        int i;
        this.this$0.y = null;
        if (detailsPanelTransitionStatus == null) {
            i = -1;
        } else {
            i = a.f1741a[detailsPanelTransitionStatus.ordinal()];
        }
        if (i == 1) {
            PhotoThumbLineSection photoThumbLineSection = this.this$0;
            photoThumbLineSection.y = photoThumbLineSection.z;
        } else if (i == 2) {
            this.this$0.y = Boolean.FALSE;
        }
    }
}
