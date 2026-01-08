package com.oplus.aiunit.vision;

import com.oplus.gallery.plugins.slowmotion.function.SlowMotionAlgoImpl;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: SlowMotionAlgoImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.plugins.slowmotion.function.SlowMotionAlgoImpl$doAlgo$1", f = "SlowMotionAlgoImpl.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class byk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Float $encodeBitrate;
    final /* synthetic */ String $fpAuthority;
    final /* synthetic */ String $inputFilePath;
    final /* synthetic */ String $inputSplitDirPath;
    final /* synthetic */ boolean $needLowClear;
    final /* synthetic */ String $outputFileDirPath;
    final /* synthetic */ String $outputResolution;
    final /* synthetic */ String $outputSplitDirPath;
    final /* synthetic */ float $overtimeRatio;
    final /* synthetic */ IPluginArgumentsAccessor $this_doAlgo;
    int label;
    final /* synthetic */ SlowMotionAlgoImpl this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public byk(SlowMotionAlgoImpl slowMotionAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, String str, String str2, String str3, String str4, String str5, boolean z, Float f, float f2, String str6, Continuation<? super byk> continuation) {
        super(2, continuation);
        this.this$0 = slowMotionAlgoImpl;
        this.$this_doAlgo = iPluginArgumentsAccessor;
        this.$inputSplitDirPath = str;
        this.$outputSplitDirPath = str2;
        this.$outputResolution = str3;
        this.$fpAuthority = str4;
        this.$outputFileDirPath = str5;
        this.$needLowClear = z;
        this.$encodeBitrate = f;
        this.$overtimeRatio = f2;
        this.$inputFilePath = str6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new byk(this.this$0, this.$this_doAlgo, this.$inputSplitDirPath, this.$outputSplitDirPath, this.$outputResolution, this.$fpAuthority, this.$outputFileDirPath, this.$needLowClear, this.$encodeBitrate, this.$overtimeRatio, this.$inputFilePath, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            go0 go0 = new go0(this.this$0.d, this.$this_doAlgo, this.$inputSplitDirPath, this.$outputSplitDirPath, this.$outputResolution, this.$fpAuthority, this.$outputFileDirPath, this.$needLowClear, this.$encodeBitrate, this.$overtimeRatio);
            String str = this.$inputFilePath;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getDefault(), new ho0(str, go0, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((byk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
