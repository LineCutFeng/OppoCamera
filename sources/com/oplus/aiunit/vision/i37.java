package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.y27;
import com.oplus.gallery.photoeditor.screennail.PreviewScreenNail;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateSheet.kt */
/* loaded from: classes10.dex */
public final class i37 extends vn6.f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f5331a;
    public final /* synthetic */ y27 b;

    public i37(y27 y27, y27.j.a aVar) {
        this.f5331a = aVar;
        this.b = y27;
    }

    @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.d
    public final void a(yyl yyl) {
        Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
    }

    @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.d
    public final void b(PreviewScreenNail previewScreenNail) {
        Intrinsics.checkNotNullParameter(previewScreenNail, "screenNail");
    }

    @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.e
    public final void c(yyl yyl) {
        Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
    }

    @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.d
    public final void d(yyl yyl) {
        Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        kg8.e("EliminateSheet", "[onPreEffectTextureChanged] texture = " + yyl, null);
        this.f5331a.invoke();
        t3c.a().post(new k8d(3, this.b, yyl));
    }
}
