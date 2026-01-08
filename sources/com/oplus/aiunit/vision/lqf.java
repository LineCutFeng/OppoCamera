package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoDetailsPanelSection.kt */
/* loaded from: classes9.dex */
public final class lqf extends Lambda implements Function0<FlowCollector<? super jj5>> {
    final /* synthetic */ PhotoDetailsPanelSection this$0;

    /* compiled from: PhotoDetailsPanelSection.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoDetailsPanelSection f6877a;

        public a(PhotoDetailsPanelSection photoDetailsPanelSection) {
            this.f6877a = photoDetailsPanelSection;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            jj5 jj5 = (jj5) obj;
            PhotoDetailsPanelSection.a0(this.f6877a);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lqf(PhotoDetailsPanelSection photoDetailsPanelSection) {
        super(0);
        this.this$0 = photoDetailsPanelSection;
    }

    /* Return type fixed from 'kotlinx.coroutines.flow.FlowCollector<com.oplus.aiunit.vision.jj5>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final FlowCollector<? super jj5> invoke() {
        return new a(this.this$0);
    }
}
