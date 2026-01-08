package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Rect;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLiveEditUIConfig.kt */
/* loaded from: classes10.dex */
public abstract class cod implements a {
    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final Rect b(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new Rect(0, 0, 0, resources.getDimensionPixelOffset(R$dimen.olive_edit_recommend_margin_bottom));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int f() {
        Rect rect = ogj.f8043a;
        return ogj.a(kw6.n(ogj.q(j().f14055a.f14056a.intValue())));
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.a
    public final int g(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        return resources.getDimensionPixelSize(R$dimen.olive_edit_recommend_view_size);
    }
}
