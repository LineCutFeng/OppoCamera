package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.StrategyType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PetModelApi.kt */
/* loaded from: classes9.dex */
public final class i4f implements t1a {

    /* renamed from: a  reason: collision with root package name */
    public static final i4f f5344a = new i4f();
    public static boolean b;

    public static final boolean a(xpa xpa) {
        Intrinsics.checkNotNullParameter(xpa, "<this>");
        if (((StrategyType) han.b(xpa, "PageManagementVM/StrategyType")) == StrategyType.SPECIFIC_PAGE) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.t1a
    public void g(boolean z) {
        b = z;
    }

    @Override // com.oplus.aiunit.vision.t1a
    public boolean isDownloading() {
        return b;
    }
}
