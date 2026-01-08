package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.supertext.interfaces.PopupItem;
import com.oplus.supertext.interfaces.SelectTextType;
import com.oplus.supertext.interfaces.ToolbarItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuperTextEventAdapter.kt */
/* loaded from: classes.dex */
public abstract class bil implements cil {
    @Override // com.oplus.aiunit.vision.cil
    public void c(ToolbarItem toolbarItem) {
        Intrinsics.checkNotNullParameter(toolbarItem, "toolbarItem");
    }

    @Override // com.oplus.aiunit.vision.cil
    public void e(Rect rect, Rect rect2) {
        Intrinsics.checkNotNullParameter(rect, "rect1");
        Intrinsics.checkNotNullParameter(rect2, "rect2");
    }

    @Override // com.oplus.aiunit.vision.cil
    public final void f(PopupItem popupItem) {
        Intrinsics.checkNotNullParameter(popupItem, "popupItem");
    }

    @Override // com.oplus.aiunit.vision.cil
    public final void h(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "link");
    }

    @Override // com.oplus.aiunit.vision.cil
    public final void j(SelectTextType selectTextType) {
        Intrinsics.checkNotNullParameter(selectTextType, "selectTextType");
    }

    @Override // com.oplus.aiunit.vision.cil
    public final void a() {
    }

    @Override // com.oplus.aiunit.vision.cil
    public void b() {
    }

    @Override // com.oplus.aiunit.vision.cil
    public final void g() {
    }

    @Override // com.oplus.aiunit.vision.cil
    public void i() {
    }

    @Override // com.oplus.aiunit.vision.cil
    public void d(boolean z) {
    }
}
