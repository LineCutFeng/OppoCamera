package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class ua9 implements fl7 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f10724a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ q99 c;
    public final /* synthetic */ Uri d;
    public final /* synthetic */ s3j e;

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(0);
            this.$it = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<onCompleted> isRecycled=");
            sb.append(this.$it.isRecycled());
            sb.append(" size=[");
            mqa.a(this.$it, sb, ", ");
            sb.append(this.$it.getHeight());
            sb.append(']');
            return sb.toString();
        }
    }

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $errorCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Integer num) {
            super(0);
            this.$errorCode = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<startExpOptimized> optimizeExpression failed, error code=" + this.$errorCode + "! return!";
        }
    }

    public ua9(Bitmap bitmap, boolean z, q99 q99, Uri uri, s3j s3j) {
        this.f10724a = bitmap;
        this.b = z;
        this.c = q99;
        this.d = uri;
        this.e = s3j;
    }

    @Override // com.oplus.aiunit.vision.fl7
    public final void a(uu8 uu8) {
        Intrinsics.checkNotNullParameter(uu8, "expressionResult");
        this.e.a(uu8);
    }

    @Override // com.oplus.aiunit.vision.fl7
    public final void b(Integer num) {
        kg8.s("GroupPhotoAbilityImpl", 3, null, new b(num), 4);
        this.e.b(num);
    }

    @Override // com.oplus.aiunit.vision.fl7
    public final void onCompleted(Bitmap bitmap) {
        s3j s3j = this.e;
        if (bitmap == null) {
            s3j.b(null);
            return;
        }
        qb9.a(bitmap, this.f10724a);
        if (this.b) {
            this.c.P3(this.d, bitmap, true, s3j);
        } else {
            s3j.onCompleted(bitmap);
        }
        kg8.c("GroupPhotoAbilityImpl", 5, new a(bitmap));
    }
}
