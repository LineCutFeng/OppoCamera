package com.oplus.gallery.business_lib.seniorpicked.layout.data;

import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GridConfigs.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/business_lib/seniorpicked/layout/data/GridConfigItem;", "", "type", "", "x", "", "y", "(ILjava/lang/String;Ljava/lang/String;)V", "getType", "()I", "setType", "(I)V", "getX", "()Ljava/lang/String;", "setX", "(Ljava/lang/String;)V", "getY", "setY", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class GridConfigItem {
    private int type;
    private String x;
    private String y;

    public GridConfigItem() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ GridConfigItem copy$default(GridConfigItem gridConfigItem, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = gridConfigItem.type;
        }
        if ((i2 & 2) != 0) {
            str = gridConfigItem.x;
        }
        if ((i2 & 4) != 0) {
            str2 = gridConfigItem.y;
        }
        return gridConfigItem.copy(i, str, str2);
    }

    public final int component1() {
        return this.type;
    }

    public final String component2() {
        return this.x;
    }

    public final String component3() {
        return this.y;
    }

    public final GridConfigItem copy(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "x");
        Intrinsics.checkNotNullParameter(str2, "y");
        return new GridConfigItem(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GridConfigItem)) {
            return false;
        }
        GridConfigItem gridConfigItem = (GridConfigItem) obj;
        if (this.type == gridConfigItem.type && Intrinsics.areEqual(this.x, gridConfigItem.x) && Intrinsics.areEqual(this.y, gridConfigItem.y)) {
            return true;
        }
        return false;
    }

    public final int getType() {
        return this.type;
    }

    public final String getX() {
        return this.x;
    }

    public final String getY() {
        return this.y;
    }

    public int hashCode() {
        return this.y.hashCode() + nl.b(this.x, Integer.hashCode(this.type) * 31, 31);
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setX(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.x = str;
    }

    public final void setY(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.y = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GridConfigItem(type=");
        sb.append(this.type);
        sb.append(", x=");
        sb.append(this.x);
        sb.append(", y=");
        return q15.a(sb, this.y, ')');
    }

    public GridConfigItem(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "x");
        Intrinsics.checkNotNullParameter(str2, "y");
        this.type = i;
        this.x = str;
        this.y = str2;
    }

    public /* synthetic */ GridConfigItem(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "0" : str, (i2 & 4) != 0 ? "0" : str2);
    }
}
