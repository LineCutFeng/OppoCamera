package com.oplus.tbluniformeditor.plugins.aicomposition;

import android.graphics.Bitmap;
import com.oplus.aiunit.eraser.client.AICompositionCallback;
import com.oplus.aiunit.eraser.data.AICompositionResult;
import com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionAlgoImpl$execute$1;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes12.dex */
public final /* synthetic */ class a implements AICompositionCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IPluginArgumentsAccessor f16205a;
    public final /* synthetic */ AiCompositionAlgoImpl b;
    public final /* synthetic */ Bitmap c;

    public /* synthetic */ a(IPluginArgumentsAccessor iPluginArgumentsAccessor, AiCompositionAlgoImpl aiCompositionAlgoImpl, Bitmap bitmap) {
        this.f16205a = iPluginArgumentsAccessor;
        this.b = aiCompositionAlgoImpl;
        this.c = bitmap;
    }

    @Override // com.oplus.aiunit.eraser.client.AICompositionCallback
    public final void onComposeResult(AICompositionResult aICompositionResult) {
        AiCompositionAlgoImpl$execute$1.AnonymousClass1.invokeSuspend$lambda$1(this.f16205a, this.b, this.c, aICompositionResult);
    }
}
