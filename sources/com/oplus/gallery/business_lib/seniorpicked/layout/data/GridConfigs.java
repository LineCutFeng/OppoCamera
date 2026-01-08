package com.oplus.gallery.business_lib.seniorpicked.layout.data;

import com.oplus.aiunit.vision.irl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GridConfigs.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BA\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0003HÆ\u0003JK\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R(\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR(\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/business_lib/seniorpicked/layout/data/GridConfigs;", "", "headTemplate", "", "Lcom/oplus/gallery/business_lib/seniorpicked/layout/data/GridConfigItem;", "bodyTemplates", "extraTemplates", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBodyTemplates", "()Ljava/util/List;", "setBodyTemplates", "(Ljava/util/List;)V", "getExtraTemplates", "setExtraTemplates", "getHeadTemplate", "setHeadTemplate", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class GridConfigs {
    private List<List<GridConfigItem>> bodyTemplates;
    private List<List<GridConfigItem>> extraTemplates;
    private List<GridConfigItem> headTemplate;

    public GridConfigs(List<GridConfigItem> list, List<List<GridConfigItem>> list2, List<List<GridConfigItem>> list3) {
        this.headTemplate = list;
        this.bodyTemplates = list2;
        this.extraTemplates = list3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.business_lib.seniorpicked.layout.data.GridConfigs */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridConfigs copy$default(GridConfigs gridConfigs, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = gridConfigs.headTemplate;
        }
        if ((i & 2) != 0) {
            list2 = gridConfigs.bodyTemplates;
        }
        if ((i & 4) != 0) {
            list3 = gridConfigs.extraTemplates;
        }
        return gridConfigs.copy(list, list2, list3);
    }

    public final List<GridConfigItem> component1() {
        return this.headTemplate;
    }

    public final List<List<GridConfigItem>> component2() {
        return this.bodyTemplates;
    }

    public final List<List<GridConfigItem>> component3() {
        return this.extraTemplates;
    }

    public final GridConfigs copy(List<GridConfigItem> list, List<List<GridConfigItem>> list2, List<List<GridConfigItem>> list3) {
        return new GridConfigs(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GridConfigs)) {
            return false;
        }
        GridConfigs gridConfigs = (GridConfigs) obj;
        if (Intrinsics.areEqual(this.headTemplate, gridConfigs.headTemplate) && Intrinsics.areEqual(this.bodyTemplates, gridConfigs.bodyTemplates) && Intrinsics.areEqual(this.extraTemplates, gridConfigs.extraTemplates)) {
            return true;
        }
        return false;
    }

    public final List<List<GridConfigItem>> getBodyTemplates() {
        return this.bodyTemplates;
    }

    public final List<List<GridConfigItem>> getExtraTemplates() {
        return this.extraTemplates;
    }

    public final List<GridConfigItem> getHeadTemplate() {
        return this.headTemplate;
    }

    public int hashCode() {
        int i;
        int i2;
        List<GridConfigItem> list = this.headTemplate;
        int i3 = 0;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        int i4 = i * 31;
        List<List<GridConfigItem>> list2 = this.bodyTemplates;
        if (list2 == null) {
            i2 = 0;
        } else {
            i2 = list2.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        List<List<GridConfigItem>> list3 = this.extraTemplates;
        if (list3 != null) {
            i3 = list3.hashCode();
        }
        return i5 + i3;
    }

    public final void setBodyTemplates(List<List<GridConfigItem>> list) {
        this.bodyTemplates = list;
    }

    public final void setExtraTemplates(List<List<GridConfigItem>> list) {
        this.extraTemplates = list;
    }

    public final void setHeadTemplate(List<GridConfigItem> list) {
        this.headTemplate = list;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GridConfigs(headTemplate=");
        sb.append(this.headTemplate);
        sb.append(", bodyTemplates=");
        sb.append(this.bodyTemplates);
        sb.append(", extraTemplates=");
        return irl.a(sb, this.extraTemplates, ')');
    }
}
