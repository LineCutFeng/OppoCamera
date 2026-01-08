package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class de9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<Boolean, Unit> $canOperateOptimization;
    final /* synthetic */ nc9 $exceptState;
    final /* synthetic */ Uri $uri;
    final /* synthetic */ re9 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public de9(re9 re9, Uri uri, nc9 nc9, Function1<? super Boolean, Unit> function1) {
        super(0);
        this.this$0 = re9;
        this.$uri = uri;
        this.$exceptState = nc9;
        this.$canOperateOptimization = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        re9 re9 = this.this$0;
        Uri uri = this.$uri;
        nc9 nc9 = this.$exceptState;
        Function1<Boolean, Unit> function1 = this.$canOperateOptimization;
        if (function1 != null) {
            re9.getClass();
            function1.invoke(Boolean.TRUE);
        }
        Bitmap m0 = re9.m0();
        if (m0 == null) {
            kg8.H("GroupPhotoSheet", 3, sf9.INSTANCE);
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        tf9 tf9 = new tf9(re9, nc9, function1);
        lba i0 = re9.i0();
        if (i0 != null) {
            i0.P3(uri, m0, false, tf9);
        }
    }
}
