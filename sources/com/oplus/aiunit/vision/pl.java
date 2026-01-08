package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import java.util.List;

/* compiled from: AbsFuncFactory.kt */
/* loaded from: classes8.dex */
public abstract class pl {
    @WorkerThread
    public abstract List<FuncItem> a(qlc qlc);

    public abstract rl b(Bitmap bitmap, qlc qlc);

    public abstract void c();
}
