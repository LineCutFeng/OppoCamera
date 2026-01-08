package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.x5e;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import kotlin.jvm.functions.Function4;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class w5e implements uui {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f11568a;
    public final /* synthetic */ h b;
    public final /* synthetic */ Function4 c;

    public /* synthetic */ w5e(Bitmap bitmap, h hVar, Function4 function4) {
        this.f11568a = bitmap;
        this.b = hVar;
        this.c = function4;
    }

    @Override // com.oplus.aiunit.vision.lui.a
    public final void a(long j, fme fme) {
        x5e.a.invokeSuspend$lambda$1(this.f11568a, this.b, this.c, j, fme);
    }
}
