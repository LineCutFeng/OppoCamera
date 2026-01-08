package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Log;
import com.cvimage.cvinpainting.CvInpaintingJNILib;
import com.oplus.aiunit.vision.a37;
import com.oplus.aiunit.vision.y27;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* compiled from: MagicEliminateEngine.kt */
/* loaded from: classes10.dex */
public final class o2c implements l9a {

    /* renamed from: a  reason: collision with root package name */
    public final rtl f7876a;
    public final stl b;

    public o2c(rtl rtl) {
        Intrinsics.checkNotNullParameter(rtl, "taskManager");
        this.f7876a = rtl;
        Intrinsics.checkNotNullParameter(rtl, "<this>");
        this.b = new stl(rtl);
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final n9a a(yyl yyl, Bitmap bitmap, EliminateType eliminateType, t17 t17, y27.c cVar) {
        Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(eliminateType, "eliminateType");
        Intrinsics.checkNotNullParameter(t17, "eliminateOptionsParams");
        Intrinsics.checkNotNullParameter(cVar, "eliminateListener");
        return new r2c(this.b, new d27(yyl, bitmap, t17.c, null, null, null, false), cVar);
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final void b(Bitmap bitmap, sqj sqj, a37.a aVar) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(sqj, "segmentResult");
        Intrinsics.checkNotNullParameter(aVar, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final vkb d(Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(bitmap, "originBitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "selectedMask");
        return null;
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final boolean e(u17 u17, EliminateType eliminateType) {
        Intrinsics.checkNotNullParameter(u17, "eliminatePath");
        Intrinsics.checkNotNullParameter(eliminateType, "eliminateType");
        if (u17.b() > 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final boolean f() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final Bitmap h(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return null;
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final Job i(Bitmap bitmap, n37 n37) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(n37, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
        n37.invoke((n37) null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final void init() {
        this.f7876a.c.f7693a.a(new p2c(), null);
    }

    @Override // com.oplus.aiunit.vision.l9a
    public final void release() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            synchronized (b25.f2193a) {
                a25 a25 = (a25) b25.b.getValue();
                long j = a25.f1758a;
                if (j == -1) {
                    Log.w("CV_INPAINTING", "Inpainting has not been init!");
                } else {
                    CvInpaintingJNILib.release(j);
                    a25.f1758a = -1;
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.o("MagicEliminateEngine", "[release] release CvInpaintingImpl error", r6);
        }
    }
}
