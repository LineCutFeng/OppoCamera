package com.oplus.aiunit.vision;

import androidx.room.Ignore;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: BaseViewData.kt */
/* loaded from: classes8.dex */
public class fy1 {
    @Ignore
    private boolean isEnable;
    @Ignore
    private boolean isSelectable;
    @Ignore
    private boolean isSelected;
    @Ignore
    private final int viewId;

    public fy1(int i, boolean z, boolean z2, boolean z3) {
        this.viewId = i;
        this.isEnable = z;
        this.isSelectable = z2;
        this.isSelected = z3;
    }

    public int getViewId() {
        return this.viewId;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final boolean isSelectable() {
        return this.isSelectable;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setEnable(boolean z) {
        this.isEnable = z;
    }

    public final void setSelectable(boolean z) {
        this.isSelectable = z;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public /* synthetic */ fy1(int i, boolean z, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? true : z2, (i2 & 8) != 0 ? false : z3);
    }
}
