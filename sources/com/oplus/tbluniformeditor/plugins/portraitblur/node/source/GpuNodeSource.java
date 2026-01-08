package com.oplus.tbluniformeditor.plugins.portraitblur.node.source;

import android.graphics.ColorSpace;
import com.oplus.aiunit.vision.deh;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.zk4;
import com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: INodeSource.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\n\u0012\b\b\u0002\u0010\u0015\u001a\u00020\f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b<\u0010=J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0005\u001a\u00020\u0004J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\u0006HÆ\u0003J\t\u0010\u000b\u001a\u00020\nHÆ\u0003J\t\u0010\r\u001a\u00020\fHÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0000HÆ\u0003J\t\u0010\u0010\u001a\u00020\u000fHÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u000fHÆ\u0001J\t\u0010\u001a\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003R\"\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b%\u0010\"R\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b&\u0010\"R\"\u0010\u0014\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u0010\u0015\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010,\u001a\u0004\b-\u0010.R$\u0010\u0016\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0017\u0010\u0017\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0017\u00104\u001a\u0004\b5\u00106R\u001a\u00108\u001a\u0002078\u0016X\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "", "recycle", "Lcom/oplus/aiunit/vision/deh;", "toPluginTexture", "", "component1", "component2", "component3", "Lcom/oplus/tbluniformeditor/common/opengl2/texture/TexConfig;", "component4", "Landroid/graphics/ColorSpace;", "component5", "component6", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginPipelineAccessor;", "component7", "textureId", "width", "height", "texConfig", "colorSpace", "gainMapNodeSource", "pipelineAccessor", "copy", "", "toString", "hashCode", "", "other", "", "equals", "I", "getTextureId", "()I", "setTextureId", "(I)V", "getWidth", "getHeight", "Lcom/oplus/tbluniformeditor/common/opengl2/texture/TexConfig;", "getTexConfig", "()Lcom/oplus/tbluniformeditor/common/opengl2/texture/TexConfig;", "setTexConfig", "(Lcom/oplus/tbluniformeditor/common/opengl2/texture/TexConfig;)V", "Landroid/graphics/ColorSpace;", "getColorSpace", "()Landroid/graphics/ColorSpace;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;", "getGainMapNodeSource", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;", "setGainMapNodeSource", "(Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;)V", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginPipelineAccessor;", "getPipelineAccessor", "()Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginPipelineAccessor;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "sourceType", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "getSourceType", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "<init>", "(IIILcom/oplus/tbluniformeditor/common/opengl2/texture/TexConfig;Landroid/graphics/ColorSpace;Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginPipelineAccessor;)V", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nINodeSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 INodeSource.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
/* loaded from: classes3.dex */
public final class GpuNodeSource implements INodeSource {
    private final ColorSpace colorSpace;
    private GpuNodeSource gainMapNodeSource;
    private final int height;
    private final IPluginPipelineAccessor pipelineAccessor;
    private final SourceType sourceType;
    private TexConfig texConfig;
    private int textureId;
    private final int width;

    public GpuNodeSource(int i, int i2, int i3, TexConfig texConfig, ColorSpace colorSpace, GpuNodeSource gpuNodeSource, IPluginPipelineAccessor iPluginPipelineAccessor) {
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        Intrinsics.checkNotNullParameter(iPluginPipelineAccessor, "pipelineAccessor");
        this.textureId = i;
        this.width = i2;
        this.height = i3;
        this.texConfig = texConfig;
        this.colorSpace = colorSpace;
        this.gainMapNodeSource = gpuNodeSource;
        this.pipelineAccessor = iPluginPipelineAccessor;
        this.sourceType = SourceType.GPU;
    }

    public static /* synthetic */ GpuNodeSource copy$default(GpuNodeSource gpuNodeSource, int i, int i2, int i3, TexConfig texConfig, ColorSpace colorSpace, GpuNodeSource gpuNodeSource2, IPluginPipelineAccessor iPluginPipelineAccessor, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = gpuNodeSource.textureId;
        }
        if ((i4 & 2) != 0) {
            i2 = gpuNodeSource.width;
        }
        if ((i4 & 4) != 0) {
            i3 = gpuNodeSource.height;
        }
        if ((i4 & 8) != 0) {
            texConfig = gpuNodeSource.texConfig;
        }
        if ((i4 & 16) != 0) {
            colorSpace = gpuNodeSource.colorSpace;
        }
        if ((i4 & 32) != 0) {
            gpuNodeSource2 = gpuNodeSource.gainMapNodeSource;
        }
        if ((i4 & 64) != 0) {
            iPluginPipelineAccessor = gpuNodeSource.pipelineAccessor;
        }
        return gpuNodeSource.copy(i, i2, i3, texConfig, colorSpace, gpuNodeSource2, iPluginPipelineAccessor);
    }

    public final int component1() {
        return this.textureId;
    }

    public final int component2() {
        return this.width;
    }

    public final int component3() {
        return this.height;
    }

    public final TexConfig component4() {
        return this.texConfig;
    }

    public final ColorSpace component5() {
        return this.colorSpace;
    }

    public final GpuNodeSource component6() {
        return this.gainMapNodeSource;
    }

    public final IPluginPipelineAccessor component7() {
        return this.pipelineAccessor;
    }

    public final GpuNodeSource copy(int i, int i2, int i3, TexConfig texConfig, ColorSpace colorSpace, GpuNodeSource gpuNodeSource, IPluginPipelineAccessor iPluginPipelineAccessor) {
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        Intrinsics.checkNotNullParameter(iPluginPipelineAccessor, "pipelineAccessor");
        return new GpuNodeSource(i, i2, i3, texConfig, colorSpace, gpuNodeSource, iPluginPipelineAccessor);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GpuNodeSource)) {
            return false;
        }
        GpuNodeSource gpuNodeSource = (GpuNodeSource) obj;
        if (this.textureId == gpuNodeSource.textureId && this.width == gpuNodeSource.width && this.height == gpuNodeSource.height && this.texConfig == gpuNodeSource.texConfig && Intrinsics.areEqual(this.colorSpace, gpuNodeSource.colorSpace) && Intrinsics.areEqual(this.gainMapNodeSource, gpuNodeSource.gainMapNodeSource) && Intrinsics.areEqual(this.pipelineAccessor, gpuNodeSource.pipelineAccessor)) {
            return true;
        }
        return false;
    }

    public final ColorSpace getColorSpace() {
        return this.colorSpace;
    }

    public final GpuNodeSource getGainMapNodeSource() {
        return this.gainMapNodeSource;
    }

    public final int getHeight() {
        return this.height;
    }

    public final IPluginPipelineAccessor getPipelineAccessor() {
        return this.pipelineAccessor;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource
    public SourceType getSourceType() {
        return this.sourceType;
    }

    public final TexConfig getTexConfig() {
        return this.texConfig;
    }

    public final int getTextureId() {
        return this.textureId;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i;
        int a2 = l65.a(this.height, l65.a(this.width, Integer.hashCode(this.textureId) * 31, 31), 31);
        int hashCode = (this.colorSpace.hashCode() + ((this.texConfig.hashCode() + a2) * 31)) * 31;
        GpuNodeSource gpuNodeSource = this.gainMapNodeSource;
        if (gpuNodeSource == null) {
            i = 0;
        } else {
            i = gpuNodeSource.hashCode();
        }
        return this.pipelineAccessor.hashCode() + ((hashCode + i) * 31);
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource, com.oplus.aiunit.vision.nja
    public void recycle() {
        this.pipelineAccessor.reuse(this.textureId);
        GpuNodeSource gpuNodeSource = this.gainMapNodeSource;
        if (gpuNodeSource != null) {
            gpuNodeSource.recycle();
        }
        this.gainMapNodeSource = null;
    }

    public final void setGainMapNodeSource(GpuNodeSource gpuNodeSource) {
        this.gainMapNodeSource = gpuNodeSource;
    }

    public final void setTexConfig(TexConfig texConfig) {
        Intrinsics.checkNotNullParameter(texConfig, "<set-?>");
        this.texConfig = texConfig;
    }

    public final void setTextureId(int i) {
        this.textureId = i;
    }

    public final deh toPluginTexture() {
        return new deh(this.textureId, this.width, this.height, this.texConfig, this.colorSpace, new Function0<Unit>(this) { // from class: com.oplus.tbluniformeditor.plugins.portraitblur.node.source.GpuNodeSource$toPluginTexture$1
            final /* synthetic */ GpuNodeSource this$0;

            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.recycle();
            }
        });
    }

    public String toString() {
        return "GpuNodeSource(textureId=" + this.textureId + ", width=" + this.width + ", height=" + this.height + ", texConfig=" + this.texConfig + ", colorSpace=" + this.colorSpace + ", gainMapNodeSource=" + this.gainMapNodeSource + ", pipelineAccessor=" + this.pipelineAccessor + ')';
    }

    public /* synthetic */ GpuNodeSource(int i, int i2, int i3, TexConfig texConfig, ColorSpace colorSpace, GpuNodeSource gpuNodeSource, IPluginPipelineAccessor iPluginPipelineAccessor, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, (i4 & 8) != 0 ? TexConfig.ARGB_8888 : texConfig, (i4 & 16) != 0 ? zk4.c() : colorSpace, (i4 & 32) != 0 ? null : gpuNodeSource, iPluginPipelineAccessor);
    }
}
