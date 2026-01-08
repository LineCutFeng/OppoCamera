package com.oplus.tbluniformeditor.plugins.portraitblur.data;

import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.CpuNodeSource;
import com.oplus.tbluniformeditor.plugins.portraitblur.node.source.GpuNodeSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SourceInfo.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/SourceInfo;", "", "inputSource", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/CpuNodeSource;", "outputSource", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;", "(Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/CpuNodeSource;Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;)V", "getInputSource", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/CpuNodeSource;", "setInputSource", "(Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/CpuNodeSource;)V", "getOutputSource", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/node/source/GpuNodeSource;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SourceInfo {
    private CpuNodeSource inputSource;
    private final GpuNodeSource outputSource;

    public SourceInfo(CpuNodeSource cpuNodeSource, GpuNodeSource gpuNodeSource) {
        Intrinsics.checkNotNullParameter(cpuNodeSource, "inputSource");
        Intrinsics.checkNotNullParameter(gpuNodeSource, "outputSource");
        this.inputSource = cpuNodeSource;
        this.outputSource = gpuNodeSource;
    }

    public static /* synthetic */ SourceInfo copy$default(SourceInfo sourceInfo, CpuNodeSource cpuNodeSource, GpuNodeSource gpuNodeSource, int i, Object obj) {
        if ((i & 1) != 0) {
            cpuNodeSource = sourceInfo.inputSource;
        }
        if ((i & 2) != 0) {
            gpuNodeSource = sourceInfo.outputSource;
        }
        return sourceInfo.copy(cpuNodeSource, gpuNodeSource);
    }

    public final CpuNodeSource component1() {
        return this.inputSource;
    }

    public final GpuNodeSource component2() {
        return this.outputSource;
    }

    public final SourceInfo copy(CpuNodeSource cpuNodeSource, GpuNodeSource gpuNodeSource) {
        Intrinsics.checkNotNullParameter(cpuNodeSource, "inputSource");
        Intrinsics.checkNotNullParameter(gpuNodeSource, "outputSource");
        return new SourceInfo(cpuNodeSource, gpuNodeSource);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SourceInfo)) {
            return false;
        }
        SourceInfo sourceInfo = (SourceInfo) obj;
        if (Intrinsics.areEqual(this.inputSource, sourceInfo.inputSource) && Intrinsics.areEqual(this.outputSource, sourceInfo.outputSource)) {
            return true;
        }
        return false;
    }

    public final CpuNodeSource getInputSource() {
        return this.inputSource;
    }

    public final GpuNodeSource getOutputSource() {
        return this.outputSource;
    }

    public int hashCode() {
        return this.outputSource.hashCode() + (this.inputSource.hashCode() * 31);
    }

    public final void setInputSource(CpuNodeSource cpuNodeSource) {
        Intrinsics.checkNotNullParameter(cpuNodeSource, "<set-?>");
        this.inputSource = cpuNodeSource;
    }

    public String toString() {
        return "SourceInfo(inputSource=" + this.inputSource + ", outputSource=" + this.outputSource + ')';
    }
}
