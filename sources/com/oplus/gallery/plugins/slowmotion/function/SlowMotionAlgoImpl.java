package com.oplus.gallery.plugins.slowmotion.function;

import android.content.Context;
import com.oplus.aiunit.vision.byk;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e61;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;

/* compiled from: SlowMotionAlgoImpl.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/plugins/slowmotion/function/SlowMotionAlgoImpl;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginFuncDelegate;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;", "context", "<init>", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;)V", "libslowmotionplugin_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes10.dex */
public final class SlowMotionAlgoImpl implements IPluginFuncDelegate, CoroutineScope {
    public static final String e;

    /* renamed from: a  reason: collision with root package name */
    public final PluginContext f15337a;
    public final /* synthetic */ CoroutineScope b = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());
    public Deferred<Boolean> c;
    public final Context d;

    /* compiled from: SlowMotionAlgoImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.plugins.slowmotion.function.SlowMotionAlgoImpl$cancel$1", f = "SlowMotionAlgoImpl.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SlowMotionAlgoImpl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SlowMotionAlgoImpl slowMotionAlgoImpl, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = slowMotionAlgoImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred<Boolean> deferred = this.this$0.c;
                if (deferred == null) {
                    return null;
                }
                this.label = 1;
                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SlowMotionAlgoImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.plugins.slowmotion.function.SlowMotionAlgoImpl$execute$1$1", f = "SlowMotionAlgoImpl.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ IPluginArgumentsAccessor $accessor;
        final /* synthetic */ Float $encodeBitrate;
        final /* synthetic */ String $fpAuthority;
        final /* synthetic */ String $inputFilePath;
        final /* synthetic */ String $inputSplitDirPath;
        final /* synthetic */ boolean $needLowClear;
        final /* synthetic */ String $outputFileDirPath;
        final /* synthetic */ String $outputResolution;
        final /* synthetic */ String $outputSplitDirPath;
        final /* synthetic */ float $overtimeRatio;
        final /* synthetic */ SlowMotionAlgoImpl $this_runCatching;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SlowMotionAlgoImpl slowMotionAlgoImpl, IPluginArgumentsAccessor iPluginArgumentsAccessor, String str, String str2, String str3, String str4, String str5, String str6, boolean z, Float f, float f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$this_runCatching = slowMotionAlgoImpl;
            this.$accessor = iPluginArgumentsAccessor;
            this.$inputSplitDirPath = str;
            this.$outputSplitDirPath = str2;
            this.$outputResolution = str3;
            this.$fpAuthority = str4;
            this.$outputFileDirPath = str5;
            this.$inputFilePath = str6;
            this.$needLowClear = z;
            this.$encodeBitrate = f;
            this.$overtimeRatio = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$this_runCatching, this.$accessor, this.$inputSplitDirPath, this.$outputSplitDirPath, this.$outputResolution, this.$fpAuthority, this.$outputFileDirPath, this.$inputFilePath, this.$needLowClear, this.$encodeBitrate, this.$overtimeRatio, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SlowMotionAlgoImpl slowMotionAlgoImpl = this.$this_runCatching;
                IPluginArgumentsAccessor iPluginArgumentsAccessor = this.$accessor;
                String str = this.$inputSplitDirPath;
                String str2 = this.$outputSplitDirPath;
                String str3 = this.$outputResolution;
                String str4 = this.$fpAuthority;
                String str5 = this.$outputFileDirPath;
                String str6 = this.$inputFilePath;
                boolean z2 = this.$needLowClear;
                Float f = this.$encodeBitrate;
                float f2 = this.$overtimeRatio;
                String str7 = SlowMotionAlgoImpl.e;
                slowMotionAlgoImpl.getClass();
                slowMotionAlgoImpl.c = BuildersKt__Builders_commonKt.async$default(slowMotionAlgoImpl, null, null, new byk(slowMotionAlgoImpl, iPluginArgumentsAccessor, str, str2, str3, str4, str5, z2, f, f2, str6, null), 3, null);
                Deferred<Boolean> deferred = this.$this_runCatching.c;
                if (deferred != null) {
                    this.label = 1;
                    obj2 = deferred.await(this);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(z);
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                obj2 = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (((Boolean) obj2).booleanValue()) {
                z = true;
            }
            return Boxing.boxBoolean(z);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        String d = e93.d("SlowMotionAlgoImpl");
        Intrinsics.checkNotNullExpressionValue(d, "getPluginsImplTag(\"SlowMotionAlgoImpl\")");
        e = d;
    }

    private SlowMotionAlgoImpl(PluginContext pluginContext) {
        this.f15337a = pluginContext;
        Context context = pluginContext.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context.context");
        this.d = context;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public final boolean cancel(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        cj0.m(e, "cancel is called.", null);
        Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new a(this, null), 1, null);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0124 A[ORIG_RETURN, RETURN] */
    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean execute(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r19) {
        /*
        // Method dump skipped, instructions count: 294
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.plugins.slowmotion.function.SlowMotionAlgoImpl.execute(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor):boolean");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public final String getAlgoPluginName() {
        String name = this.f15337a.getMeta().getName();
        Intrinsics.checkNotNullExpressionValue(name, "context.meta.name");
        return name;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public final boolean getInputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean z;
        boolean z2;
        if (iPluginArgumentsAccessor == null) {
            cj0.f(e, "[getInputInfo] fail: accessor is null", null);
            return false;
        }
        int i = e61.f3557a;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        if (Intrinsics.areEqual((String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null), "slow_motion")) {
            e61.c(iPluginArgumentsAccessor, 0);
            z = true;
        } else {
            e61.c(iPluginArgumentsAccessor, 2);
            z = false;
        }
        if (!z) {
            z2 = false;
        } else {
            e61.c(iPluginArgumentsAccessor, 0);
            z2 = true;
        }
        if (!z2) {
            return false;
        }
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_COUNT, new int[]{1});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_INPUT_SOURCE_ROAD_MAP_INDEX, new int[][]{new int[]{0}});
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public final boolean getOutputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        int i = e61.f3557a;
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "<this>");
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_FORMAT, iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null));
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_COUNT, 1);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_INDEX, new int[]{0});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_PACKAGE, new String[]{"bitmap"});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_WIDTH, new int[]{e61.b(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_WIDTH, iPluginArgumentsAccessor)});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_MAP_HEIGHT, new int[]{e61.b(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_HEIGHT, iPluginArgumentsAccessor)});
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_ROAD_MAP_SEMANTIC, new String[]{Constants.GLOBAL_VALUE_SOURCE_SEMANTIC_PRIMARY});
        e61.c(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public final boolean hasInitialized() {
        cj0.c(e, "initialize");
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public final boolean initialize(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(e, "initialize");
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public final void release() {
    }
}
