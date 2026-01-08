package com.oplus.gallery.framework.editingability.algo;

import com.oplus.aiunit.vision.irl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IpuExtraParameter.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/framework/editingability/algo/IpuExtraParameter;", "", "hdrEditSchemes", "", "", "(Ljava/util/List;)V", "getHdrEditSchemes", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class IpuExtraParameter {
    private final List<String> hdrEditSchemes;

    public IpuExtraParameter(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "hdrEditSchemes");
        this.hdrEditSchemes = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.framework.editingability.algo.IpuExtraParameter */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IpuExtraParameter copy$default(IpuExtraParameter ipuExtraParameter, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = ipuExtraParameter.hdrEditSchemes;
        }
        return ipuExtraParameter.copy(list);
    }

    public final List<String> component1() {
        return this.hdrEditSchemes;
    }

    public final IpuExtraParameter copy(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "hdrEditSchemes");
        return new IpuExtraParameter(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof IpuExtraParameter) && Intrinsics.areEqual(this.hdrEditSchemes, ((IpuExtraParameter) obj).hdrEditSchemes)) {
            return true;
        }
        return false;
    }

    public final List<String> getHdrEditSchemes() {
        return this.hdrEditSchemes;
    }

    public int hashCode() {
        return this.hdrEditSchemes.hashCode();
    }

    public String toString() {
        return irl.a(new StringBuilder("IpuExtraParameter(hdrEditSchemes="), this.hdrEditSchemes, ')');
    }
}
