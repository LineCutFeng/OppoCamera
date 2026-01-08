package com.oplus.tbluniformeditor.plugins.portraitblur.node.blur;

import android.content.Context;
import com.oplus.aiunit.vision.cj0;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.blur.BlurParam;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.SourceType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BlurNode.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0002H\u0016J\u0012\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0018\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0002H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\f\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/BaseNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurParam;", "context", "Landroid/content/Context;", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "(Landroid/content/Context;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;)V", "inputType", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "getInputType", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "isSupportFrontBlur", "", "()Z", "isSupportFrontBlur$delegate", "Lkotlin/Lazy;", "isSupportRearBlur", "isSupportRearBlur$delegate", "realBlurNode", "init", "nodeSource", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "param", "isIpuSupportHdr", "processUnit", "", "process", "recycle", "", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BlurNode extends BaseNode<BlurParam> {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "BlurNode";
    private final IPluginArgumentsAccessor accessor;
    private final Context context;
    private final SourceType inputType = SourceType.CPU;
    private final Lazy isSupportFrontBlur$delegate = LazyKt.lazy(new Function0<Boolean>(this) { // from class: com.oplus.tbluniformeditor.plugins.portraitblur.node.blur.BlurNode$isSupportFrontBlur$2
        final /* synthetic */ BlurNode this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(IPUClient.b(this.this$0.context, IPUClient.IPUFeature.FRONT_BLUR));
        }
    });
    private final Lazy isSupportRearBlur$delegate = LazyKt.lazy(new Function0<Boolean>(this) { // from class: com.oplus.tbluniformeditor.plugins.portraitblur.node.blur.BlurNode$isSupportRearBlur$2
        final /* synthetic */ BlurNode this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(IPUClient.b(this.this$0.context, IPUClient.IPUFeature.BACK_BLUR));
        }
    });
    private BaseNode<BlurParam> realBlurNode;

    /* compiled from: BlurNode.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/blur/BlurNode$Companion;", "", "()V", "TAG", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BlurNode(Context context, IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        super(TAG);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        this.context = context;
        this.accessor = iPluginArgumentsAccessor;
    }

    private final boolean isSupportFrontBlur() {
        return ((Boolean) this.isSupportFrontBlur$delegate.getValue()).booleanValue();
    }

    private final boolean isSupportRearBlur() {
        return ((Boolean) this.isSupportRearBlur$delegate.getValue()).booleanValue();
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.INode
    public SourceType getInputType() {
        return this.inputType;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode
    public boolean isIpuSupportHdr(Object obj) {
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode, com.oplus.tbluniformeditor.plugins.portraitblur.node.INode, com.oplus.aiunit.vision.nja
    public void recycle() {
        BaseNode<BlurParam> baseNode = this.realBlurNode;
        if (baseNode != null) {
            baseNode.recycle();
        }
    }

    public boolean init(INodeSource iNodeSource, BlurParam blurParam) {
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(blurParam, "param");
        cj0.c(TAG, "[init], isSupportFrontBlur = " + isSupportFrontBlur() + ", isSupportRearBlur = " + isSupportRearBlur());
        BaseNode<BlurParam> baseNode = this.realBlurNode;
        if (baseNode == null) {
            if (blurParam instanceof BlurParam.FrontBlurParam) {
                baseNode = isSupportFrontBlur() ? new FrontBlurNode(this.context, this.accessor) : new ArcSoftFrontBlurNode(this.context, this.accessor);
            } else if (blurParam instanceof BlurParam.RearBlurParam) {
                baseNode = isSupportRearBlur() ? new RearBlurNode(this.context, this.accessor) : new ArcSoftRearBlurNode(this.context, this.accessor);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.realBlurNode = baseNode;
        return baseNode.init(iNodeSource, blurParam);
    }

    public boolean process(INodeSource iNodeSource, BlurParam blurParam) {
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(blurParam, "param");
        BaseNode<BlurParam> baseNode = this.realBlurNode;
        if (baseNode != null) {
            return baseNode.process(iNodeSource, blurParam);
        }
        return false;
    }
}
