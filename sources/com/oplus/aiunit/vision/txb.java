package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.gm;
import com.oplus.aiunit.vision.j2l;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalVideoBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class txb extends gm {
    public static final /* synthetic */ int w = 0;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;

    /* compiled from: LocalVideoBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ z1a $abilityBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(z1a z1a) {
            super(0);
            this.$abilityBus = z1a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            h7a h7a = (h7a) this.$abilityBus.c(h7a.class);
            boolean z = false;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("feature_is_p010_model_platform", false);
                    th = null;
                    if (l6 != null) {
                        z = l6.booleanValue();
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: LocalVideoBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ z1a $abilityBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(z1a z1a) {
            super(0);
            this.$abilityBus = z1a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            h7a h7a = (h7a) this.$abilityBus.c(h7a.class);
            boolean z = false;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("is_support_dolby_gpu_decode", false);
                    th = null;
                    if (l6 != null) {
                        z = l6.booleanValue();
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: LocalVideoBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ z1a $abilityBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(z1a z1a) {
            super(0);
            this.$abilityBus = z1a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            h7a h7a = (h7a) this.$abilityBus.c(h7a.class);
            boolean z = false;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("feature_is_support_dolby_video_hardware_decoder", false);
                    th = null;
                    if (l6 != null) {
                        z = l6.booleanValue();
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: LocalVideoBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "LocalVideo.origin";
        }
    }

    /* compiled from: LocalVideoBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<dsa> {
        final /* synthetic */ k5a $cancelable;
        final /* synthetic */ gm.h $decodeOption;
        final /* synthetic */ rxi $options;
        final /* synthetic */ int $type;
        final /* synthetic */ txb this$0;

        /* compiled from: LocalVideoBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ gm.h $decodeOption;
            final /* synthetic */ long $time;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(gm.h hVar, long j) {
                super(0);
                this.$decodeOption = hVar;
                this.$time = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("getMediaThumbnail: ");
                sb.append(this.$decodeOption.c);
                sb.append(" cost: ");
                return lh0.a(System.currentTimeMillis(), this.$time, sb, "ms");
            }
        }

        /* compiled from: LocalVideoBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ dsa $imageData;
            final /* synthetic */ txb this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(txb txb, dsa dsa) {
                super(0);
                this.this$0 = txb;
                this.$imageData = dsa;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onDecodeOriginal] decode fail, Key=" + this.this$0.b + ' ' + this.$imageData;
            }
        }

        /* compiled from: LocalVideoBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ gm.h $decodeOption;
            final /* synthetic */ long $time;
            final /* synthetic */ int $type;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i, gm.h hVar, long j) {
                super(0);
                this.$type = i;
                this.$decodeOption = hVar;
                this.$time = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onDecodeOriginal:type=" + this.$type + ",mid=" + this.$decodeOption.c + ",cost:" + (System.currentTimeMillis() - this.$time) + FileHighlighter.PARAMS_DIVIDER + this.$decodeOption.f4641a;
            }
        }

        /* compiled from: LocalVideoBitmapRequester.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ dsa $imageData;
            final /* synthetic */ txb this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(txb txb, dsa dsa) {
                super(0);
                this.this$0 = txb;
                this.$imageData = dsa;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onDecodeOriginal] isCancelled Key = " + this.this$0.b + ' ' + this.$imageData;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(txb txb, rxi rxi, gm.h hVar, int i, k5a k5a) {
            super(0);
            this.this$0 = txb;
            this.$options = rxi;
            this.$decodeOption = hVar;
            this.$type = i;
            this.$cancelable = k5a;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x0103 */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00e5 A[Catch: all -> 0x00f8, TRY_LEAVE, TryCatch #2 {all -> 0x00f8, blocks: (B:36:0x00db, B:38:0x00e5), top: B:74:0x00db }] */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00ef  */
        /* JADX WARNING: Removed duplicated region for block: B:51:0x0118  */
        /* JADX WARNING: Removed duplicated region for block: B:54:0x0126  */
        /* JADX WARNING: Removed duplicated region for block: B:57:0x012b  */
        /* JADX WARNING: Removed duplicated region for block: B:65:0x0151  */
        /* JADX WARNING: Removed duplicated region for block: B:69:0x015b  */
        /* JADX WARNING: Removed duplicated region for block: B:71:0x0166 A[RETURN] */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final com.oplus.aiunit.vision.dsa invoke() {
            /*
            // Method dump skipped, instructions count: 359
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.txb.e.invoke():com.oplus.aiunit.vision.dsa");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public txb(Context context, swb swb, rxi rxi, z1a z1a, g5a g5a, c7a c7a, k5a k5a) {
        super(context, swb, rxi, z1a, g5a, c7a, k5a, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(swb, "key");
        Intrinsics.checkNotNullParameter(rxi, "option");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.t = LazyKt.lazy(new c(z1a));
        this.u = LazyKt.lazy(new b(z1a));
        this.v = LazyKt.lazy(new a(z1a));
    }

    @Override // com.oplus.aiunit.vision.gm
    public final String f() {
        return "LocalVideoBitmapRequester";
    }

    @Override // com.oplus.aiunit.vision.gm
    public final dsa g(gm.h hVar, int i, rxi rxi, k5a k5a) {
        Intrinsics.checkNotNullParameter(hVar, "decodeOption");
        Intrinsics.checkNotNullParameter(rxi, "options");
        return (dsa) qi8.c(d.INSTANCE, new e(this, rxi, hVar, i, k5a));
    }

    @Override // com.oplus.aiunit.vision.gm
    public final Bitmap j() {
        if (this.c.h.a(j2l.c.b)) {
            return b(new gm.h(this.b), true);
        }
        return null;
    }

    public final uin l() {
        boolean z;
        qwb qwb = this.b.f10117a;
        Lazy lazy = this.t;
        z85 a2 = e5m.a(qwb, ((Boolean) lazy.getValue()).booleanValue());
        boolean booleanValue = ((Boolean) lazy.getValue()).booleanValue();
        boolean booleanValue2 = ((Boolean) this.u.getValue()).booleanValue();
        boolean booleanValue3 = ((Boolean) this.v.getValue()).booleanValue();
        if (!booleanValue || !booleanValue2 || !booleanValue3) {
            z = false;
        } else {
            z = true;
        }
        return vin.a(e5m.b(a2, new wn9(booleanValue, booleanValue2, z)), this.c.j);
    }
}
