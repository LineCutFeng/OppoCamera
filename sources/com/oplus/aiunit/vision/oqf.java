package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.kxg;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoDetailsPanelSection.kt */
/* loaded from: classes9.dex */
public final class oqf<T extends kxg> implements b.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoDetailsPanelSection f8169a;

    public oqf(PhotoDetailsPanelSection photoDetailsPanelSection) {
        this.f8169a = photoDetailsPanelSection;
    }

    @Override // com.oplus.gallery.photo_page.ui.b.c
    public final void a(Context context, int i, b.f fVar) {
        Intrinsics.checkNotNullParameter(context, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(fVar, Constants.METHOD_CALLBACK);
        une une = (une) this.f8169a.e0().b.getValue();
        kxg kxg = (kxg) une.c.acquire();
        if (kxg == null) {
            kxg = (kxg) une.b.invoke();
        }
        fVar.invoke((b.f) ((lpf) kxg));
    }
}
