package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class te9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Function1<Boolean, Unit> $canOperateOptimization;
    final /* synthetic */ boolean $hasExpressionOpt;
    final /* synthetic */ Uri $uri;
    final /* synthetic */ re9 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public te9(re9 re9, Function1<? super Boolean, Unit> function1, Uri uri, Bitmap bitmap, boolean z) {
        super(0);
        this.this$0 = re9;
        this.$canOperateOptimization = function1;
        this.$uri = uri;
        this.$bitmap = bitmap;
        this.$hasExpressionOpt = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        re9 re9 = this.this$0;
        s3j s3j = re9.r;
        if (s3j != null) {
            Function1<Boolean, Unit> function1 = this.$canOperateOptimization;
            Uri uri = this.$uri;
            Bitmap bitmap = this.$bitmap;
            boolean z = this.$hasExpressionOpt;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            lba i0 = re9.i0();
            if (i0 != null) {
                i0.P3(uri, bitmap, z, s3j);
            }
        }
    }
}
