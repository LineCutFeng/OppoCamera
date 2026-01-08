package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class zfg extends Lambda implements Function0<FlowCollector<? super jj5>> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoOliveSection f12978a;

        public a(PhotoOliveSection photoOliveSection) {
            this.f12978a = photoOliveSection;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            jj5 jj5 = (jj5) obj;
            PhotoOliveSection photoOliveSection = this.f12978a;
            if (photoOliveSection.D().M().o) {
                PhotoOliveSection.d0(photoOliveSection, e7j.g(photoOliveSection.D().H()), true);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zfg(PhotoOliveSection photoOliveSection) {
        super(0);
        this.this$0 = photoOliveSection;
    }

    /* Return type fixed from 'kotlinx.coroutines.flow.FlowCollector<com.oplus.aiunit.vision.jj5>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final FlowCollector<? super jj5> invoke() {
        return new a(this.this$0);
    }
}
