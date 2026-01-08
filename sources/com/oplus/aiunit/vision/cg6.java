package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorCoverHelper.kt */
/* loaded from: classes11.dex */
public final class cg6 extends Lambda implements Function2<Boolean, Bitmap, Unit> {
    final /* synthetic */ Function2<Boolean, Bitmap, Unit> $invoke;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cg6(Function2<? super Boolean, ? super Bitmap, Unit> function2) {
        super(2);
        this.$invoke = function2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Bitmap bitmap) {
        invoke(bool.booleanValue(), bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Bitmap bitmap) {
        if (bitmap == null) {
            this.$invoke.invoke(Boolean.FALSE, null);
            kg8.l("EditorCoverHelper", 3, "updateCover frameSize bitmap is null.", null);
            return;
        }
        this.$invoke.invoke(Boolean.valueOf(z), bitmap);
    }
}
