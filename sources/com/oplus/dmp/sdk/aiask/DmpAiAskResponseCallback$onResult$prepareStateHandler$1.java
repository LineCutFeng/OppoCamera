package com.oplus.dmp.sdk.aiask;

import com.oplus.aiunit.vision.bic;
import com.oplus.dmp.sdk.aiask.PrepareState;
import com.oplus.dmp.sdk.common.log.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: DmpAiAskResponseCallback.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DmpAiAskResponseCallback$onResult$prepareStateHandler$1 extends Lambda implements Function1<Integer, Unit> {
    public static final DmpAiAskResponseCallback$onResult$prepareStateHandler$1 INSTANCE = new DmpAiAskResponseCallback$onResult$prepareStateHandler$1();

    public DmpAiAskResponseCallback$onResult$prepareStateHandler$1() {
        super(1);
    }

    public final void invoke(int i) {
        Logger.d("DmpAiAskResponseCallback", bic.a("sdk transparent prepareState ", i), new Object[0]);
        PrepareState.PrepareStateEnum fromInt = PrepareState.Companion.fromInt(i);
        if (fromInt != null) {
            DmpAiAskResponseCallback.callback.onAIAskStateChanged(new PrepareState(fromInt));
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
