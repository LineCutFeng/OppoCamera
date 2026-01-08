package com.oplus.aiunit.vision;

import com.oplus.aiunit.eraser.client.AICompositionCallback;
import com.oplus.aiunit.eraser.data.AICompositionResult;
import com.oplus.aiunit.vision.q6d;
import com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl$algoClientWrapper$1;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.io.function.IOTriConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class t6d implements q6d.h, AICompositionCallback, IOTriConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f10228a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t6d(Object obj, Object obj2) {
        this.f10228a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.q6d.h
    public final void a() {
        q6d.g0(((v6d) this.f10228a).b, (fm6) this.b);
    }

    @Override // org.apache.commons.io.function.IOTriConsumer
    public final void accept(Object obj, Object obj2, Object obj3) {
        ((IOTriConsumer) this.f10228a).lambda$andThen$0((IOTriConsumer) this.b, obj, obj2, obj3);
    }

    @Override // com.oplus.aiunit.eraser.client.AICompositionCallback
    public final void onComposeResult(AICompositionResult aICompositionResult) {
        AiCompositionAlgoImpl$algoClientWrapper$1.a((AtomicBoolean) this.f10228a, (AICompositionCallback) this.b, aICompositionResult);
    }
}
