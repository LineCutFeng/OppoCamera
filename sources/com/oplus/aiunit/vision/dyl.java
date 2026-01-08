package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$BoldStateEntry;
import com.oplus.gallery.photoeditor.common.drawable.EditableDrawable;
import com.oplus.gallery.photoeditor.editingvvm.text.TextBeanId;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextUiBean.kt */
/* loaded from: classes10.dex */
public final class dyl {

    /* renamed from: a  reason: collision with root package name */
    public TextBeanId f3477a;
    public ColorSizeEntry$BoldStateEntry b;
    public boolean c;
    public int d;
    public final EditableDrawable e;

    public dyl() {
        this(null, null, false, 0, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dyl)) {
            return false;
        }
        dyl dyl = (dyl) obj;
        if (this.f3477a == dyl.f3477a && this.b == dyl.b && this.c == dyl.c && this.d == dyl.d && Intrinsics.areEqual(this.e, dyl.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.b.hashCode();
        int a2 = l65.a(this.d, rd5.a(this.c, (hashCode + (this.f3477a.hashCode() * 31)) * 31, 31), 31);
        EditableDrawable editableDrawable = this.e;
        if (editableDrawable == null) {
            i = 0;
        } else {
            i = editableDrawable.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        return "TextUiBean(id=" + this.f3477a + ", boldState=" + this.b + ", isAddBg=" + this.c + ", colorIndex=" + this.d + ", doodleDrawable=" + this.e + ')';
    }

    public dyl(TextBeanId textBeanId, ColorSizeEntry$BoldStateEntry colorSizeEntry$BoldStateEntry, boolean z, int i, EditableDrawable editableDrawable, int i2) {
        textBeanId = (i2 & 1) != 0 ? TextBeanId.NONE : textBeanId;
        colorSizeEntry$BoldStateEntry = (i2 & 2) != 0 ? ColorSizeEntry$BoldStateEntry.NORMAL : colorSizeEntry$BoldStateEntry;
        z = (i2 & 4) != 0 ? false : z;
        i = (i2 & 8) != 0 ? 0 : i;
        editableDrawable = (i2 & 16) != 0 ? null : editableDrawable;
        Intrinsics.checkNotNullParameter(textBeanId, "id");
        Intrinsics.checkNotNullParameter(colorSizeEntry$BoldStateEntry, "boldState");
        this.f3477a = textBeanId;
        this.b = colorSizeEntry$BoldStateEntry;
        this.c = z;
        this.d = i;
        this.e = editableDrawable;
    }
}
