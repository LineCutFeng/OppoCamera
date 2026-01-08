package com.oplus.aiunit.vision;

import androidx.room.Ignore;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ImageViewData.kt */
/* loaded from: classes8.dex */
public class pya extends fy1 {
    @Ignore
    private int descriptionId;
    @Ignore
    private int iconResId;

    public /* synthetic */ pya(int i, boolean z, boolean z2, boolean z3, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i4 & 2) != 0 ? true : z, (i4 & 4) == 0 ? z2 : true, (i4 & 8) != 0 ? false : z3, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) == 0 ? i3 : 0);
    }

    public final int getDescriptionId() {
        return this.descriptionId;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final void setDescriptionId(int i) {
        this.descriptionId = i;
    }

    public final void setIconResId(int i) {
        this.iconResId = i;
    }

    public pya(int i, boolean z, boolean z2, boolean z3, int i2, int i3) {
        super(i, z, z2, z3);
        this.iconResId = i2;
        this.descriptionId = i3;
    }
}
