package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.room.Ignore;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: TextViewData.kt */
/* loaded from: classes8.dex */
public class tyl extends pya {
    @Ignore
    private Bitmap image;
    @Ignore
    private int itemId;
    @Ignore
    private int masterType;
    @Ignore
    private CharSequence text;
    @Ignore
    private int textId;

    public /* synthetic */ tyl(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i6 & 2) != 0 ? false : z, (i6 & 4) != 0 ? true : z2, (i6 & 8) != 0 ? false : z3, (i6 & 16) != 0 ? 0 : i2, (i6 & 32) != 0 ? null : charSequence, (i6 & 64) != 0 ? 0 : i3, (i6 & 128) != 0 ? -1 : i4, (i6 & 256) == 0 ? bitmap : null, (i6 & 512) == 0 ? i5 : 0);
    }

    public final Bitmap getImage() {
        return this.image;
    }

    public final int getItemId() {
        return this.itemId;
    }

    public final int getMasterType() {
        return this.masterType;
    }

    public CharSequence getText() {
        return this.text;
    }

    public int getTextId() {
        return this.textId;
    }

    public final void setImage(Bitmap bitmap) {
        this.image = bitmap;
    }

    public final void setItemId(int i) {
        this.itemId = i;
    }

    public final void setMasterType(int i) {
        this.masterType = i;
    }

    public void setText(CharSequence charSequence) {
        this.text = charSequence;
    }

    public void setTextId(int i) {
        this.textId = i;
    }

    public tyl(int i, boolean z, boolean z2, boolean z3, int i2, CharSequence charSequence, int i3, int i4, Bitmap bitmap, int i5) {
        super(i, z, z2, z3, i2, 0, 32, null);
        this.text = charSequence;
        this.textId = i3;
        this.itemId = i4;
        this.image = bitmap;
        this.masterType = i5;
    }
}
