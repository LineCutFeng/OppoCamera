package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntentRouter.kt */
/* loaded from: classes9.dex */
public final class ka7 {

    /* renamed from: a  reason: collision with root package name */
    public final Intent f6245a;
    public final Lazy b = LazyKt.lazy(new b(this));
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: IntentRouter.kt */
    @SourceDebugExtension({"SMAP\nIntentRouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntentRouter.kt\ncom/oplus/gallery/foundation/uikit/intentrouter/EnsuredIntent$isDataValid$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,254:1\n1#2:255\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ ka7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ka7 ka7) {
            super(0);
            this.this$0 = ka7;
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x004e  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x004f A[Catch: all -> 0x0085, TryCatch #0 {all -> 0x0085, blocks: (B:6:0x0011, B:7:0x0019, B:9:0x001d, B:12:0x0026, B:15:0x002f, B:18:0x0038, B:21:0x0041, B:24:0x004a, B:27:0x004f, B:28:0x0055, B:31:0x0060, B:32:0x0064, B:35:0x0078, B:37:0x007c), top: B:46:0x0011 }] */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x005f  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0077  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r5 = this;
                com.oplus.aiunit.vision.ka7 r5 = r5.this$0
                android.content.Intent r5 = r5.f6245a
                android.net.Uri r5 = r5.getData()
                r0 = 0
                if (r5 == 0) goto L_0x00a0
                java.lang.String r1 = r5.getScheme()
                if (r1 == 0) goto L_0x00a0
                kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x0085
                int r2 = r1.hashCode()     // Catch: all -> 0x0085
                r3 = 0
                r4 = 1
                switch(r2) {
                    case -368816979: goto L_0x0041;
                    case 3143036: goto L_0x0038;
                    case 3213448: goto L_0x002f;
                    case 99617003: goto L_0x0026;
                    case 951530617: goto L_0x001d;
                    default: goto L_0x001c;
                }     // Catch: all -> 0x0085
            L_0x001c:
                goto L_0x0064
            L_0x001d:
                java.lang.String r2 = "content"
                boolean r1 = r1.equals(r2)     // Catch: all -> 0x0085
                if (r1 == 0) goto L_0x0064
                goto L_0x004a
            L_0x0026:
                java.lang.String r2 = "https"
                boolean r1 = r1.equals(r2)     // Catch: all -> 0x0085
                if (r1 != 0) goto L_0x007c
                goto L_0x0064
            L_0x002f:
                java.lang.String r2 = "http"
                boolean r1 = r1.equals(r2)     // Catch: all -> 0x0085
                if (r1 != 0) goto L_0x007c
                goto L_0x0064
            L_0x0038:
                java.lang.String r2 = "file"
                boolean r1 = r1.equals(r2)     // Catch: all -> 0x0085
                if (r1 != 0) goto L_0x004a
                goto L_0x0064
            L_0x0041:
                java.lang.String r2 = "android.resource"
                boolean r1 = r1.equals(r2)     // Catch: all -> 0x0085
                if (r1 != 0) goto L_0x004a
                goto L_0x0064
            L_0x004a:
                android.content.Context r1 = com.oplus.aiunit.vision.zt4.f13129a     // Catch: all -> 0x0085
                if (r1 == 0) goto L_0x004f
                goto L_0x0055
            L_0x004f:
                java.lang.String r1 = "context"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)     // Catch: all -> 0x0085
                r1 = r3
            L_0x0055:
                android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: all -> 0x0085
                java.io.InputStream r5 = r1.openInputStream(r5)     // Catch: all -> 0x0085
                if (r5 == 0) goto L_0x0060
                r0 = r4
            L_0x0060:
                kotlin.io.CloseableKt.closeFinally(r5, r3)     // Catch: all -> 0x0085
                goto L_0x007b
            L_0x0064:
                java.net.URI r1 = new java.net.URI     // Catch: all -> 0x0085
                java.lang.String r5 = r5.toString()     // Catch: all -> 0x0085
                r1.<init>(r5)     // Catch: all -> 0x0085
                java.net.URL r5 = r1.toURL()     // Catch: all -> 0x0085
                java.io.InputStream r5 = r5.openStream()     // Catch: all -> 0x0085
                if (r5 == 0) goto L_0x0078
                r0 = r4
            L_0x0078:
                kotlin.io.CloseableKt.closeFinally(r5, r3)     // Catch: all -> 0x0085
            L_0x007b:
                r4 = r0
            L_0x007c:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r4)     // Catch: all -> 0x0085
                java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x0085
                goto L_0x0090
            L_0x0085:
                r5 = move-exception
                kotlin.Result$Companion r0 = kotlin.Result.Companion
                java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
                java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
            L_0x0090:
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                boolean r1 = kotlin.Result.m105isFailureimpl(r5)
                if (r1 == 0) goto L_0x0099
                r5 = r0
            L_0x0099:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                r0 = r5
            L_0x00a0:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ka7.a.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: IntentRouter.kt */
    @SourceDebugExtension({"SMAP\nIntentRouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntentRouter.kt\ncom/oplus/gallery/foundation/uikit/intentrouter/EnsuredIntent$mineType$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,254:1\n1#2:255\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ka7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ka7 ka7) {
            super(0);
            this.this$0 = ka7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String type = this.this$0.f6245a.getType();
            if (type != null) {
                return type;
            }
            Uri data = this.this$0.f6245a.getData();
            Context context = null;
            if (data == null) {
                return null;
            }
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            return context.getContentResolver().getType(data);
        }
    }

    public ka7(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        this.f6245a = intent;
    }
}
