package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoSliceRetriever.kt */
/* loaded from: classes8.dex */
public final class ain extends Lambda implements Function0<uin> {
    final /* synthetic */ xhn this$0;

    /* compiled from: VideoSliceRetriever.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ xhn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xhn xhn) {
            super(0);
            this.this$0 = xhn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[thumbnailDecoder] setDataSource, id=" + ((String) this.this$0.e.getValue());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ain(xhn xhn) {
        super(0);
        this.this$0 = xhn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final uin invoke() {
        z85 a2 = e5m.a(this.this$0.c, bq4.e("feature_is_support_dolby_video_hardware_decoder", false, 6));
        boolean e = bq4.e("feature_is_support_dolby_video_hardware_decoder", false, 6);
        boolean e2 = bq4.e("is_support_dolby_gpu_decode", false, 6);
        uin a3 = vin.a(e5m.b(a2, new wn9(e, e2, e && e2 && bq4.e("feature_is_p010_model_platform", false, 6))), false);
        xhn xhn = this.this$0;
        if (!xhn.d) {
            kg8.i("VideoSliceRetriever", new a(xhn), 2);
            Context context = xhn.f12127a;
            Uri e3 = xhn.c.e();
            Intrinsics.checkNotNullExpressionValue(e3, "getContentUri(...)");
            a3.setDataSource(context, e3);
        }
        return a3;
    }
}
