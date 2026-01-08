package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.HashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrintMatUtil.kt */
/* loaded from: classes9.dex */
public final class bwh extends Lambda implements Function0<String> {
    public static final bwh INSTANCE = new bwh();

    /* compiled from: PrintMatUtil.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<PointF, CharSequence> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: float : 0x000a: IGET  (r0v0 float A[REMOVE]) = (r2v0 android.graphics.PointF) android.graphics.PointF.x float), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: float : 0x0014: IGET  (r2v1 float A[REMOVE]) = (r2v0 android.graphics.PointF) android.graphics.PointF.y float)] */
        public final CharSequence invoke(PointF pointF) {
            Intrinsics.checkNotNullParameter(pointF, "it");
            StringBuilder sb = new StringBuilder();
            sb.append(pointF.x);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(pointF.y);
            return sb.toString();
        }
    }

    public bwh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return CollectionsKt___CollectionsKt.joinToString$default((HashSet) zvh.c.getValue(), "\n", null, null, 0, null, a.INSTANCE, 30, null);
    }
}
