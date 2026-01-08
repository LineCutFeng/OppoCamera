package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Parcel;
import com.oplus.gallery.bitmap.ICameraTransBitmap;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import java.util.function.BiConsumer;
import kotlin.jvm.functions.Function2;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class j5a implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5756a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j5a(Object obj, int i) {
        this.f5756a = i;
        this.b = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.f5756a;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                ICameraTransBitmap.Stub.lambda$onTransact$0((Parcel) obj3, (String) obj, (Bitmap) obj2);
                return;
            default:
                COERenderer._init_$lambda$2((Function2) obj3, obj, obj2);
                return;
        }
    }
}
