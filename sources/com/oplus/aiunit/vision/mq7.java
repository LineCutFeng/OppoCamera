package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: FastCaptureBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class mq7 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<Bitmap> $resultBitmap;
    final /* synthetic */ long $startTime;
    final /* synthetic */ zp7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mq7(long j, zp7 zp7, Ref.ObjectRef<Bitmap> objectRef) {
        super(0);
        this.$startTime = j;
        this.this$0 = zp7;
        this.$resultBitmap = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<request> total=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, "ms, id=");
        sb.append(this.this$0.b.f10117a.z());
        sb.append(", ");
        sb.append(this.this$0.c);
        sb.append(", size=");
        Bitmap bitmap = this.$resultBitmap.element;
        Boolean bool = null;
        sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
        sb.append('x');
        Bitmap bitmap2 = this.$resultBitmap.element;
        sb.append(bitmap2 != null ? Integer.valueOf(bitmap2.getHeight()) : null);
        sb.append(", hasGain=");
        Bitmap bitmap3 = this.$resultBitmap.element;
        if (bitmap3 != null) {
            bool = Boolean.valueOf(a42.i(bitmap3));
        }
        sb.append(bool);
        return sb.toString();
    }
}
