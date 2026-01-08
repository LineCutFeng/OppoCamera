package com.oplus.aiunit.vision;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeLineHeaderCloudSyncTipsContainer.kt */
/* loaded from: classes10.dex */
public final class r9m extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUIDefaultTopTips f9344a;

    public r9m(COUIDefaultTopTips cOUIDefaultTopTips) {
        this.f9344a = cOUIDefaultTopTips;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f9344a.getRadius());
    }
}
