package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.graphics.opengl.GLRenderer;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.business_lib.supertext.a;
import com.oplus.gallery.business_lib.supertext.b;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class of8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8022a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ of8(int i, Object obj, Object obj2, Object obj3) {
        this.f8022a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8022a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                GLRenderer.stop$lambda$4((ArrayList) obj3, (Function1) obj2, (GLRenderer) obj);
                return;
            default:
                r97 r97 = (r97) obj3;
                Bitmap bitmap = (Bitmap) obj2;
                yil yil = (yil) obj;
                r97.getClass();
                a aVar = new a(r97.b.r0());
                Intrinsics.checkNotNullParameter(yil, Constants.METHOD_CALLBACK);
                if (bitmap == null || bitmap.isRecycled()) {
                    kg8.K("SuperTextAbility", "ocrBitmap, bitmap is null or is recycled", null);
                    yil.onError(1001);
                    return;
                }
                aVar.m(new b(aVar, bitmap, yil));
                return;
        }
    }
}
