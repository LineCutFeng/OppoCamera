package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.q99;
import com.oplus.gallery.framework.abilities.groupphoto.engine.GroupPhotoStatus;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class p99 implements g5i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s3j f8396a;
    public final /* synthetic */ q99 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Bitmap d;
    public final /* synthetic */ long e;

    public /* synthetic */ p99(s3j s3j, q99 q99, boolean z, Bitmap bitmap, long j) {
        this.f8396a = s3j;
        this.b = q99;
        this.c = z;
        this.d = bitmap;
        this.e = j;
    }

    public final void a(GroupPhotoStatus groupPhotoStatus, byte[] bArr) {
        Bitmap bitmap;
        s3j s3j = this.f8396a;
        Intrinsics.checkNotNullParameter(s3j, "$resultCallback");
        q99 q99 = this.b;
        Intrinsics.checkNotNullParameter(q99, "this$0");
        Bitmap bitmap2 = this.d;
        Intrinsics.checkNotNullParameter(bitmap2, "$inputImage");
        Intrinsics.checkNotNullParameter(groupPhotoStatus, "state");
        int i = q99.a.f8876a[groupPhotoStatus.ordinal()];
        boolean z = true;
        if (i == 1) {
            kg8.l("GroupPhotoAbilityImpl", 3, "<processImageData> SDK processing image failed, callback null result!", null);
            s3j.b(null);
            q99.O3();
        } else if (i == 2) {
            s3j.onCanceled();
            if (q99.f) {
                q99.O3();
            } else {
                q99.q3().releaseMemory();
            }
        } else if (i == 3) {
            if (bArr != null) {
                s3j.c(new cwi(bArr), this.c);
                bitmap = q99.q3().G(bitmap2, bArr);
            } else {
                bitmap = null;
            }
            if (bitmap == null || !bitmap.isRecycled()) {
                z = false;
            }
            if (z) {
                kg8.G(3, "GroupPhotoAbilityImpl", "<processImageData> pasteFaces fail! out imageData is empty.");
                s3j.b(null);
                q99.O3();
                return;
            }
            s3j.onCompleted(bitmap);
            q99.O3();
            kg8.c("GroupPhotoAbilityImpl", 5, new ja9(bitmap, this.e));
        }
    }
}
