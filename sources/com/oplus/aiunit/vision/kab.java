package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Size;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.operating.ipu.IpuRecoverType;

/* compiled from: IpuRecover.kt */
/* loaded from: classes10.dex */
public interface kab {
    Bitmap a(Application application, Size size, qlc qlc, Uri uri, Bitmap bitmap);

    void b(Application application, EditingVM editingVM, b65 b65, qlc qlc);

    yde c();

    boolean d();

    boolean e();

    boolean f(Application application);

    IpuRecoverType getType();

    void release();
}
