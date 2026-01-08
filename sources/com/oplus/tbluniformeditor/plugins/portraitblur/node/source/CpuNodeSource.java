package com.oplus.tbluniformeditor.plugins.portraitblur.node.source;

import android.graphics.Bitmap;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: INodeSource.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0000HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J)\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\b\u0010 \u001a\u00020!H\u0016J\t\u0010\"\u001a\u00020#HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0000X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/CpuNodeSource;", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/INodeSource;", "bitmap", "Landroid/graphics/Bitmap;", "gainMapNodeSource", "pipelineAccessor", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginPipelineAccessor;", "(Landroid/graphics/Bitmap;Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/CpuNodeSource;Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginPipelineAccessor;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "getGainMapNodeSource", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/CpuNodeSource;", "setGainMapNodeSource", "(Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/CpuNodeSource;)V", "getPipelineAccessor", "()Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginPipelineAccessor;", "sourceType", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "getSourceType", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/SourceType;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "recycle", "", "toString", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CpuNodeSource implements INodeSource {
    private Bitmap bitmap;
    private CpuNodeSource gainMapNodeSource;
    private final IPluginPipelineAccessor pipelineAccessor;
    private final SourceType sourceType;

    public CpuNodeSource(Bitmap bitmap, CpuNodeSource cpuNodeSource, IPluginPipelineAccessor iPluginPipelineAccessor) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(iPluginPipelineAccessor, "pipelineAccessor");
        this.bitmap = bitmap;
        this.gainMapNodeSource = cpuNodeSource;
        this.pipelineAccessor = iPluginPipelineAccessor;
        this.sourceType = SourceType.CPU;
    }

    public static /* synthetic */ CpuNodeSource copy$default(CpuNodeSource cpuNodeSource, Bitmap bitmap, CpuNodeSource cpuNodeSource2, IPluginPipelineAccessor iPluginPipelineAccessor, int i, Object obj) {
        if ((i & 1) != 0) {
            bitmap = cpuNodeSource.bitmap;
        }
        if ((i & 2) != 0) {
            cpuNodeSource2 = cpuNodeSource.gainMapNodeSource;
        }
        if ((i & 4) != 0) {
            iPluginPipelineAccessor = cpuNodeSource.pipelineAccessor;
        }
        return cpuNodeSource.copy(bitmap, cpuNodeSource2, iPluginPipelineAccessor);
    }

    public final Bitmap component1() {
        return this.bitmap;
    }

    public final CpuNodeSource component2() {
        return this.gainMapNodeSource;
    }

    public final IPluginPipelineAccessor component3() {
        return this.pipelineAccessor;
    }

    public final CpuNodeSource copy(Bitmap bitmap, CpuNodeSource cpuNodeSource, IPluginPipelineAccessor iPluginPipelineAccessor) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(iPluginPipelineAccessor, "pipelineAccessor");
        return new CpuNodeSource(bitmap, cpuNodeSource, iPluginPipelineAccessor);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CpuNodeSource)) {
            return false;
        }
        CpuNodeSource cpuNodeSource = (CpuNodeSource) obj;
        if (Intrinsics.areEqual(this.bitmap, cpuNodeSource.bitmap) && Intrinsics.areEqual(this.gainMapNodeSource, cpuNodeSource.gainMapNodeSource) && Intrinsics.areEqual(this.pipelineAccessor, cpuNodeSource.pipelineAccessor)) {
            return true;
        }
        return false;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final CpuNodeSource getGainMapNodeSource() {
        return this.gainMapNodeSource;
    }

    public final IPluginPipelineAccessor getPipelineAccessor() {
        return this.pipelineAccessor;
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource
    public SourceType getSourceType() {
        return this.sourceType;
    }

    public int hashCode() {
        int i;
        int hashCode = this.bitmap.hashCode() * 31;
        CpuNodeSource cpuNodeSource = this.gainMapNodeSource;
        if (cpuNodeSource == null) {
            i = 0;
        } else {
            i = cpuNodeSource.hashCode();
        }
        return this.pipelineAccessor.hashCode() + ((hashCode + i) * 31);
    }

    @Override // com.oplus.tbluniformeditor.plugins.portraitblur.node.source.INodeSource, com.oplus.aiunit.vision.nja
    public void recycle() {
        this.pipelineAccessor.reuse(this.bitmap);
        CpuNodeSource cpuNodeSource = this.gainMapNodeSource;
        if (cpuNodeSource != null) {
            cpuNodeSource.recycle();
        }
        this.gainMapNodeSource = null;
    }

    public final void setBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
        this.bitmap = bitmap;
    }

    public final void setGainMapNodeSource(CpuNodeSource cpuNodeSource) {
        this.gainMapNodeSource = cpuNodeSource;
    }

    public String toString() {
        return "CpuNodeSource(bitmap=" + this.bitmap + ", gainMapNodeSource=" + this.gainMapNodeSource + ", pipelineAccessor=" + this.pipelineAccessor + ')';
    }

    public /* synthetic */ CpuNodeSource(Bitmap bitmap, CpuNodeSource cpuNodeSource, IPluginPipelineAccessor iPluginPipelineAccessor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap, (i & 2) != 0 ? null : cpuNodeSource, iPluginPipelineAccessor);
    }
}
