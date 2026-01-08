package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: TextOcrComponent.kt */
@SourceDebugExtension({"SMAP\nTextOcrComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextOcrComponent.kt\ncom/oplus/gallery/photo_page/ui/section/supertext/TextOcrComponent$subscribeLiveDataFromViewModel$9\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,485:1\n1#2:486\n*E\n"})
/* loaded from: classes9.dex */
public final class ywl<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextOcrComponent f12753a;

    public ywl(TextOcrComponent textOcrComponent) {
        this.f12753a = textOcrComponent;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        ((Boolean) obj).booleanValue();
        TextOcrComponent textOcrComponent = this.f12753a;
        if (brf.j(textOcrComponent.f14479a.B0().I())) {
            return Unit.INSTANCE;
        }
        View view = textOcrComponent.b;
        if (view != null) {
            textOcrComponent.a(view);
        }
        return Unit.INSTANCE;
    }
}
