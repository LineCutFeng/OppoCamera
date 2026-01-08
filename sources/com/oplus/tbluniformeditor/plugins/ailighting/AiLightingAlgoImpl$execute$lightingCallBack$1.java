package com.oplus.tbluniformeditor.plugins.ailighting;

import com.oplus.aiunit.filllight.callback.CloudFillLightCallback;
import com.oplus.aiunit.filllight.data.CloudFillLightRespData;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.dl2;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiLightingAlgoImpl.kt */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"com/oplus/tbluniformeditor/plugins/ailighting/AiLightingAlgoImpl$execute$lightingCallBack$1", "Lcom/oplus/aiunit/filllight/callback/CloudFillLightCallback;", "onDataAvailable", "", "data", "Lcom/oplus/aiunit/filllight/data/CloudFillLightRespData;", "onError", "errorCode", "", "errorMsg", "", "libailightingplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AiLightingAlgoImpl$execute$lightingCallBack$1 implements CloudFillLightCallback {
    final /* synthetic */ IPluginArgumentsAccessor $accessor;
    final /* synthetic */ Boolean[] $success;
    final /* synthetic */ AiLightingAlgoImpl this$0;

    public AiLightingAlgoImpl$execute$lightingCallBack$1(AiLightingAlgoImpl aiLightingAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, Boolean[] boolArr) {
        this.this$0 = aiLightingAlgoImpl;
        this.$accessor = iPluginArgumentsAccessor;
        this.$success = boolArr;
    }

    @Override // com.oplus.aiunit.filllight.callback.CloudFillLightCallback
    public void onDataAvailable(CloudFillLightRespData cloudFillLightRespData) {
        Intrinsics.checkNotNullParameter(cloudFillLightRespData, "data");
        this.this$0.onFillLightResponse(this.$accessor, cloudFillLightRespData, new Function1<Boolean, Unit>(this.$success) { // from class: com.oplus.tbluniformeditor.plugins.ailighting.AiLightingAlgoImpl$execute$lightingCallBack$1$onDataAvailable$1
            final /* synthetic */ Boolean[] $success;

            {
                this.$success = r1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                this.$success[0] = Boolean.valueOf(z);
            }
        });
    }

    @Override // com.oplus.aiunit.filllight.callback.CloudFillLightCallback
    public void onError(int i, String str) {
        cj0.f(AiLightingAlgoImpl.TAG, dl2.a("[execute] end, errorCode=", i, ", errorMsg = ", str), null);
        this.$success[0] = Boolean.FALSE;
        this.this$0.setResult(this.$accessor, null, i, str);
        this.this$0.notifyEnd();
    }
}
