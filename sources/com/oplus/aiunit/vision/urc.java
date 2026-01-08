package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamVideoThumbnailDecoder.kt */
/* loaded from: classes10.dex */
public final class urc extends Lambda implements Function0<Unit> {
    final /* synthetic */ qrc this$0;

    /* compiled from: MeicamVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qrc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qrc qrc) {
            super(0);
            this.this$0 = qrc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return q62.a(que.b, this.this$0.d, new StringBuilder("decodeFrameBitmapAtTime: decodeFrameBitmapAtTime failed, crash file = "));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public urc(qrc qrc) {
        super(0);
        this.this$0 = qrc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.H("MeicamVideoThumbnailDecoder", 3, new a(this.this$0));
    }
}
