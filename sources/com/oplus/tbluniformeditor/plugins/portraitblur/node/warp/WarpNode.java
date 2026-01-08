package com.oplus.tbluniformeditor.plugins.portraitblur.node.warp;

import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.deh;
import com.oplus.aiunit.vision.fri;
import com.oplus.aiunit.vision.hsi;
import com.oplus.aiunit.vision.qkd;
import com.oplus.aiunit.vision.teb;
import com.oplus.aiunit.vision.vjd;
import com.oplus.aiunit.vision.xnn;
import com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.GpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.SourceType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WarpNode.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J\u0012\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/warp/WarpNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/BaseNode;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/warp/WarpParam;", "accessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginPipelineAccessor;", "isRear", "", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginPipelineAccessor;Z)V", "inputType", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "getInputType", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "verticesFloatArray", "", "init", "nodeSource", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "param", "isIpuSupportHdr", "processUnit", "", "process", "warpProcess", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;", "inputNodeSource", "vertices", "trianglesCount", "", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class WarpNode extends BaseNode<WarpParam> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "WarpNode";
    private final IPluginPipelineAccessor accessor;
    private final SourceType inputType = SourceType.GPU;
    private final boolean isRear;
    private float[] verticesFloatArray;

    /* compiled from: WarpNode.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/warp/WarpNode$Companion;", "", "()V", "TAG", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WarpNode(IPluginPipelineAccessor iPluginPipelineAccessor, boolean z) {
        super(TAG);
        Intrinsics.checkNotNullParameter(iPluginPipelineAccessor, "accessor");
        this.accessor = iPluginPipelineAccessor;
        this.isRear = z;
    }

    private final GpuNodeSource warpProcess(GpuNodeSource gpuNodeSource, float[] fArr, int i) {
        int i2;
        IPluginPipelineAccessor iPluginPipelineAccessor = this.accessor;
        int width = gpuNodeSource.getWidth();
        int height = gpuNodeSource.getHeight();
        TexConfig texConfig = gpuNodeSource.getTexConfig();
        Intrinsics.checkNotNullParameter(texConfig, "<this>");
        if (texConfig == TexConfig.ALPHA_8) {
            i2 = 1;
        } else if (texConfig == TexConfig.RGB_565) {
            i2 = 3;
        } else if (texConfig == TexConfig.ARGB_8888) {
            i2 = 5;
        } else if (texConfig == TexConfig.RGBA_F16) {
            i2 = 6;
        } else if (texConfig == TexConfig.RGBA_1010102) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        GpuNodeSource gpuNodeSource2 = new GpuNodeSource(iPluginPipelineAccessor.allocate(width, height, i2), gpuNodeSource.getWidth(), gpuNodeSource.getHeight(), gpuNodeSource.getTexConfig(), gpuNodeSource.getColorSpace(), null, this.accessor, 32, null);
        deh pluginTexture = gpuNodeSource.toPluginTexture();
        deh pluginTexture2 = gpuNodeSource2.toPluginTexture();
        Intrinsics.checkNotNullParameter(pluginTexture, "inputTexture");
        Intrinsics.checkNotNullParameter(pluginTexture2, "outputTexture");
        vjd<fri> vjd = fri.c;
        fri a2 = fri.c.a();
        a2.f(qkd.e);
        teb.m mVar = teb.d;
        a2.j(teb.h.getValue(), fArr);
        a2.j(teb.m.getValue(), Integer.valueOf(i));
        a2.j(teb.m.b(), pluginTexture);
        a2.j(teb.m.a(), pluginTexture2);
        hsi.a aVar = hsi.c;
        hsi.i((xnn) hsi.c.a(xnn.class), a2);
        return gpuNodeSource2;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.INode
    public SourceType getInputType() {
        return this.inputType;
    }

    public boolean init(INodeSource iNodeSource, WarpParam warpParam) {
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(warpParam, "param");
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.BaseNode
    public boolean isIpuSupportHdr(Object obj) {
        return true;
    }

    public boolean process(INodeSource iNodeSource, WarpParam warpParam) {
        Intrinsics.checkNotNullParameter(iNodeSource, "nodeSource");
        Intrinsics.checkNotNullParameter(warpParam, "param");
        cj0.c(TAG, "[process], nodeSource = " + iNodeSource + ", param = " + warpParam);
        GpuNodeSource gpuNodeSource = null;
        if (!warpParam.isCoordinateDataValid() || !warpParam.isSupportMeshWarp(this.isRear)) {
            cj0.m(TAG, "[process], param is invalid !!", null);
            return true;
        }
        GpuNodeSource gpuNodeSource2 = (GpuNodeSource) iNodeSource;
        int trianglesCount = warpParam.getTrianglesCount();
        float[] fArr = this.verticesFloatArray;
        if (fArr == null) {
            fArr = warpParam.getCoordinatesVertices();
        }
        this.verticesFloatArray = fArr;
        Intrinsics.checkNotNull(fArr);
        GpuNodeSource warpProcess = warpProcess(gpuNodeSource2, fArr, trianglesCount);
        GpuNodeSource gainMapNodeSource = gpuNodeSource2.getGainMapNodeSource();
        if (gainMapNodeSource != null) {
            float[] fArr2 = this.verticesFloatArray;
            Intrinsics.checkNotNull(fArr2);
            gpuNodeSource = warpProcess(gainMapNodeSource, fArr2, trianglesCount);
        }
        iNodeSource.recycle();
        GpuNodeSource gpuNodeSource3 = (GpuNodeSource) iNodeSource;
        gpuNodeSource3.setTextureId(warpProcess.getTextureId());
        gpuNodeSource3.setGainMapNodeSource(gpuNodeSource);
        return true;
    }
}
