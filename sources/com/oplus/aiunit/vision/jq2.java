package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.Toast;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.recyclebinpage.R$plurals;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class jq2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5996a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jq2(int i, int i2, Object obj) {
        this.f5996a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5996a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                PhotoPager photoPager = (PhotoPager) obj;
                Intrinsics.checkNotNullParameter(photoPager, "$it");
                photoPager.o(i2, false);
                return;
            default:
                Context context = (Context) obj;
                Object obj2 = qki.d;
                Toast.makeText(context, context.getResources().getQuantityString(R$plurals.recyclebin_recycle_image_filter_failed_tip, i2, Integer.valueOf(i2)), 1).show();
                return;
        }
    }
}
