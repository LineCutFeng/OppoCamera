package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.a37;
import com.oplus.aiunit.vision.y27;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import kotlinx.coroutines.Job;

/* compiled from: IEliminateEngine.kt */
/* loaded from: classes10.dex */
public interface l9a {
    n9a a(yyl yyl, Bitmap bitmap, EliminateType eliminateType, t17 t17, y27.c cVar);

    void b(Bitmap bitmap, sqj sqj, a37.a aVar);

    vkb d(Bitmap bitmap, Bitmap bitmap2);

    boolean e(u17 u17, EliminateType eliminateType);

    boolean f();

    Bitmap h(Bitmap bitmap);

    Job i(Bitmap bitmap, n37 n37);

    void init();

    void release();
}
