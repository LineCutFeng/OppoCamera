package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.pictureeditorpage.app.watermark.OperationType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddWatermarkDecoratorCallback.kt */
/* loaded from: classes10.dex */
public final class pu implements na1.c<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final vn6 f8687a;
    public final myn b;
    public final Function2<yyl, Bitmap, Unit> c;
    public final isn d;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.yyl, ? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public pu(vn6 vn6, myn myn, Function2<? super yyl, ? super Bitmap, Unit> function2) {
        isn isn;
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        Intrinsics.checkNotNullParameter(myn, "watermarkProcessor");
        Intrinsics.checkNotNullParameter(function2, Constants.METHOD_CALLBACK);
        this.f8687a = vn6;
        this.b = myn;
        this.c = function2;
        sua sua = vn6.b.f11340a;
        if (sua instanceof isn) {
            isn = (isn) sua;
        } else {
            isn = null;
        }
        this.d = isn;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.na1.c
    public final void a(yyl yyl) {
        yyl yyl2 = yyl;
        if (yyl2 == null) {
            this.c.invoke(null, null);
        } else {
            this.f8687a.h.b(new rcj(yyl2), new na1.c(yyl2) { // from class: com.oplus.aiunit.vision.lu
                public final /* synthetic */ yyl b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.na1.c
                public final void a(Object obj) {
                    boolean z;
                    jsn jsn;
                    Bitmap bitmap = (Bitmap) obj;
                    pu puVar = pu.this;
                    Intrinsics.checkNotNullParameter(puVar, "this$0");
                    isn isn = puVar.d;
                    if (isn != null) {
                        z = isn.j();
                    } else {
                        z = false;
                    }
                    yyl yyl3 = this.b;
                    isn isn2 = puVar.d;
                    if (z) {
                        Intrinsics.checkNotNull(bitmap);
                        ou ouVar = new ou(puVar, bitmap, yyl3);
                        if (isn2 == null) {
                            kg8.K("AddWatermarkDecoratorCallback", "[addWatermark] can't add because watermarkImagePack is null", null);
                            ouVar.invoke((ou) null, (Object) null);
                            return;
                        }
                        puVar.b.b(bitmap, isn2.c(), false, new nu(puVar, ouVar, isn2));
                        return;
                    }
                    ewn ewn = puVar.f8687a.f11337a;
                    OperationType operationType = OperationType.WATERMARK_OPERATION_NONE;
                    if (isn2 != null) {
                        jsn = isn2.c();
                    } else {
                        jsn = null;
                    }
                    ewn.b(operationType, jsn, null);
                    puVar.c.invoke(yyl3, bitmap);
                }
            });
        }
    }
}
