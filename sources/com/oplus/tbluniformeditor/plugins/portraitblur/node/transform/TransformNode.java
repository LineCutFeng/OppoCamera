package com.oplus.tbluniformeditor.plugins.portraitblur.node.transform;

import android.graphics.RectF;
import com.oplus.aiunit.vision.deh;
import com.oplus.aiunit.vision.fri;
import com.oplus.aiunit.vision.hsi;
import com.oplus.aiunit.vision.qkd;
import com.oplus.aiunit.vision.teb;
import com.oplus.aiunit.vision.vjd;
import com.oplus.aiunit.vision.zqm;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.GpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.SourceType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformNode.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\"\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u000bH\u0002J\u0014\u0010\u0016\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/transform/TransformNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/BaseNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/transform/TransformParam;", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;)V", "inputType", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "getInputType", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "init", "", "nodeSource", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "param", "isIpuSupportHdr", "processUnit", "", "process", "transformProcess", "", "isGainMap", "scale", "Landroid/graphics/RectF;", "factor", "", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TransformNode extends BaseNode<TransformParam> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "TransformNode";
    private final IPluginArgumentsAccessor accessor;
    private final SourceType inputType = SourceType.GPU;

    /* compiled from: TransformNode.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/transform/TransformNode$Companion;", "", "()V", "TAG", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TransformNode(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        super(TAG);
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        this.accessor = iPluginArgumentsAccessor;
    }

    private final RectF scale(RectF rectF, float f) {
        return new RectF(rectF.left / f, rectF.top / f, rectF.right / f, rectF.bottom / f);
    }

    private final void transformProcess(INodeSource iNodeSource, TransformParam transformParam, boolean z) {
        float f;
        deh deh;
        boolean z2;
        Intrinsics.checkNotNull(iNodeSource, "null cannot be cast to non-null type com.oplus.tbluniformeditor.plugins.portraitblur.node.source.GpuNodeSource");
        GpuNodeSource gpuNodeSource = (GpuNodeSource) iNodeSource;
        Integer photoRotation = transformParam.getPhotoRotation();
        float f2 = 0.0f;
        if (photoRotation != null) {
            f = (float) photoRotation.intValue();
        } else {
            f = 0.0f;
        }
        Integer configRotation = transformParam.getConfigRotation();
        if (configRotation != null) {
            f2 = (float) configRotation.intValue();
        }
        Boolean bool = (Boolean) this.accessor.getArg(Constant.KEY_PORTRAIT_BLUR_IS_PREVIEW, Boolean.FALSE);
        RectF clipRectF = transformParam.getClipRectF();
        deh pluginTexture = gpuNodeSource.toPluginTexture();
        if (!z) {
            if (clipRectF != null) {
                Intrinsics.checkNotNullExpressionValue(bool, "isPreview");
                if (bool.booleanValue()) {
                    clipRectF = scale(clipRectF, 2.0f);
                }
            }
            GpuNodeSource outputSource = getOutputSource();
            Intrinsics.checkNotNull(outputSource);
            deh = outputSource.toPluginTexture();
        } else {
            if (clipRectF != null) {
                GpuNodeSource outputSource2 = getOutputSource();
                Intrinsics.checkNotNull(outputSource2);
                GpuNodeSource outputSource3 = getOutputSource();
                Intrinsics.checkNotNull(outputSource3);
                GpuNodeSource gainMapNodeSource = outputSource3.getGainMapNodeSource();
                Intrinsics.checkNotNull(gainMapNodeSource);
                clipRectF = scale(clipRectF, ((float) outputSource2.getWidth()) / ((float) gainMapNodeSource.getWidth()));
            }
            GpuNodeSource outputSource4 = getOutputSource();
            Intrinsics.checkNotNull(outputSource4);
            GpuNodeSource gainMapNodeSource2 = outputSource4.getGainMapNodeSource();
            Intrinsics.checkNotNull(gainMapNodeSource2);
            deh = gainMapNodeSource2.toPluginTexture();
        }
        Boolean shouldMirror = transformParam.getShouldMirror();
        if (shouldMirror != null) {
            z2 = shouldMirror.booleanValue();
        } else {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(pluginTexture, "inputTexture");
        Intrinsics.checkNotNullParameter(deh, "outputTexture");
        vjd<fri> vjd = fri.c;
        fri a2 = fri.c.a();
        a2.f(qkd.e);
        teb.m mVar = teb.d;
        a2.j(teb.k.getValue(), Boolean.valueOf(z2));
        a2.j(teb.i.getValue(), Float.valueOf(f));
        a2.j(teb.j.getValue(), Float.valueOf(f2));
        a2.j(teb.l.getValue(), clipRectF);
        a2.j(teb.m.b(), pluginTexture);
        a2.j(teb.m.a(), deh);
        hsi.a aVar = hsi.c;
        hsi.i((zqm) hsi.c.a(zqm.class), a2);
    }

    public static /* synthetic */ void transformProcess$default(TransformNode transformNode, INodeSource iNodeSource, TransformParam transformParam, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        transformNode.transformProcess(iNodeSource, transformParam, z);
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.INode
    public SourceType getInputType() {
        return this.inputType;
    }

    public boolean init(INodeSource iNodeSource, TransformParam transformParam) {
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(transformParam, "param");
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode
    public boolean isIpuSupportHdr(Object obj) {
        return true;
    }

    public boolean process(INodeSource iNodeSource, TransformParam transformParam) {
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(transformParam, "param");
        transformProcess$default(this, iNodeSource, transformParam, false, 4, null);
        GpuNodeSource gainMapNodeSource = ((GpuNodeSource) iNodeSource).getGainMapNodeSource();
        if (gainMapNodeSource != null) {
            transformProcess(gainMapNodeSource, transformParam, true);
        }
        iNodeSource.recycle();
        return true;
    }
}
