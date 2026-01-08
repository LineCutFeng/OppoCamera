package com.oplus.vfxsdk.naive.parse;

import androidx.annotation.Keep;
import com.oplus.vfxsdk.common.Uniform;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COERenderer.kt */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/oplus/vfxsdk/naive/parse/SystemUniform;", "", "passIndex", "", "uniform", "Lcom/oplus/vfxsdk/common/Uniform;", "(ILcom/oplus/vfxsdk/common/Uniform;)V", "getPassIndex", "()I", "getUniform", "()Lcom/oplus/vfxsdk/common/Uniform;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SystemUniform {
    private final int passIndex;
    private final Uniform uniform;

    public SystemUniform(int i, Uniform uniform) {
        Intrinsics.checkNotNullParameter(uniform, "uniform");
        this.passIndex = i;
        this.uniform = uniform;
    }

    public static /* synthetic */ SystemUniform copy$default(SystemUniform systemUniform, int i, Uniform uniform, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = systemUniform.passIndex;
        }
        if ((i2 & 2) != 0) {
            uniform = systemUniform.uniform;
        }
        return systemUniform.copy(i, uniform);
    }

    public final int component1() {
        return this.passIndex;
    }

    public final Uniform component2() {
        return this.uniform;
    }

    public final SystemUniform copy(int i, Uniform uniform) {
        Intrinsics.checkNotNullParameter(uniform, "uniform");
        return new SystemUniform(i, uniform);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemUniform)) {
            return false;
        }
        SystemUniform systemUniform = (SystemUniform) obj;
        if (this.passIndex == systemUniform.passIndex && Intrinsics.areEqual(this.uniform, systemUniform.uniform)) {
            return true;
        }
        return false;
    }

    public final int getPassIndex() {
        return this.passIndex;
    }

    public final Uniform getUniform() {
        return this.uniform;
    }

    public int hashCode() {
        return this.uniform.hashCode() + (Integer.hashCode(this.passIndex) * 31);
    }

    public String toString() {
        int i = this.passIndex;
        Uniform uniform = this.uniform;
        return "SystemUniform(passIndex=" + i + ", uniform=" + uniform + ")";
    }
}
