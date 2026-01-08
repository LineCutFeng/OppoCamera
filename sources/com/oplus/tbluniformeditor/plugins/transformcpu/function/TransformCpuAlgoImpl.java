package com.oplus.tbluniformeditor.plugins.transformcpu.function;

import com.oplus.aiunit.vision.cj0;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.transformcpu.TransformAlgoProtocol;
import com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformCpuAlgoParams;
import com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformCpuAlgoParamsKt;
import com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformEngine;
import com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformSource;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformCpuAlgoImpl.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000e\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\u0012\u0010\u0011\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/transformcpu/function/TransformCpuAlgoImpl;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginFuncDelegate;", "pluginContext", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/PluginContext;)V", "transformEngine", "Lcom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformEngine;", TrackHelper.KEY_CANCEL, "", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "execute", "getAlgoPluginName", "", "getInputInfo", "getOutputInfo", "hasInitialized", "initialize", "release", "", "Companion", "libtransformcpuplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformCpuAlgoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformCpuAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/transformcpu/function/TransformCpuAlgoImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n1864#2,3:163\n*S KotlinDebug\n*F\n+ 1 TransformCpuAlgoImpl.kt\ncom/oplus/tbluniformeditor/plugins/transformcpu/function/TransformCpuAlgoImpl\n*L\n114#1:163,3\n*E\n"})
/* loaded from: classes4.dex */
public final class TransformCpuAlgoImpl implements IPluginFuncDelegate {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "TransformCpuAlgoImpl";
    private final PluginContext pluginContext;
    private final TransformEngine transformEngine = new TransformEngine();

    /* compiled from: TransformCpuAlgoImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/transformcpu/function/TransformCpuAlgoImpl$Companion;", "", "()V", "TAG", "", "libtransformcpuplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public TransformCpuAlgoImpl(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.pluginContext = pluginContext;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        long currentTimeMillis = System.currentTimeMillis();
        TransformCpuAlgoParams collectTransformParams$libtransformcpuplugin_release = TransformAlgoProtocol.INSTANCE.collectTransformParams$libtransformcpuplugin_release(iPluginArgumentsAccessor);
        if (collectTransformParams$libtransformcpuplugin_release == null) {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "params error");
            cj0.f(TAG, "[execute] params error from accessor", null);
            return false;
        }
        int i = 0;
        for (Object obj : TransformCpuAlgoParamsKt.mapTransformSource(collectTransformParams$libtransformcpuplugin_release)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (!this.transformEngine.doTransform((TransformSource) obj, collectTransformParams$libtransformcpuplugin_release.getOutputImages().get(i))) {
                return false;
            }
            i = i2;
        }
        cj0.c(TAG, "[execute] cost: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.pluginContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[getInputInfo] error, accessor is null", null);
            return false;
        }
        TransformAlgoProtocol transformAlgoProtocol = TransformAlgoProtocol.INSTANCE;
        if (!transformAlgoProtocol.isCommandValid(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getInputInfo] command is invalid", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "unknown command");
            return false;
        } else if (!transformAlgoProtocol.requireBitmapInput(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getInputInfo] requireSingleBitmapInput fail", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "params error");
            return false;
        } else {
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "msg_success");
            return true;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        if (!TransformAlgoProtocol.INSTANCE.requireBitmapOutput(iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[getOutputInfo] argument from pipeline is invalidate", null);
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "params error");
            return false;
        }
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, "msg_success");
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        this.transformEngine.release();
    }
}
