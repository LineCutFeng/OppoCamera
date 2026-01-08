package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StdIdManager.kt */
@SourceDebugExtension({"SMAP\nStdIdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StdIdManager.kt\ncom/oplus/gallery/foundation/util/stdid/StdIdManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n1#2:149\n*E\n"})
/* loaded from: classes9.dex */
public final class v8l {
    public static final Lazy<v8l> i = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);
    public volatile boolean c;

    /* renamed from: a  reason: collision with root package name */
    public final u8l f11141a = new u8l();
    public final ArrayList b = new ArrayList();
    public volatile String d = "";
    public volatile String e = "";
    public volatile String f = "";
    public volatile String g = "";
    public final Lazy h = LazyKt.lazy(new c(this));

    /* compiled from: StdIdManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<v8l> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final v8l invoke() {
            return new v8l();
        }
    }

    /* compiled from: StdIdManager.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        public static v8l a() {
            return v8l.i.getValue();
        }
    }

    /* compiled from: StdIdManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ v8l this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(v8l v8l) {
            super(0);
            this.this$0 = v8l;
        }

        /* JADX WARN: Type inference failed for: r8v1, types: [boolean] */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x004d A[Catch: IOException -> 0x0074, all -> 0x0071, TRY_LEAVE, TryCatch #1 {all -> 0x0071, blocks: (B:17:0x0047, B:19:0x004d, B:20:0x0058, B:33:0x0076), top: B:41:0x0047 }] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String invoke() {
            /*
                r11 = this;
                com.oplus.aiunit.vision.v8l r11 = r11.this$0
                android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
                r1 = 0
                if (r0 == 0) goto L_0x0008
                goto L_0x000e
            L_0x0008:
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                r0 = r1
            L_0x000e:
                kotlin.Lazy<com.oplus.aiunit.vision.v8l> r2 = com.oplus.aiunit.vision.v8l.i
                r11.getClass()
                java.lang.String r11 = "UUID"
                java.lang.String r2 = "getNetworkRequestID"
                java.lang.String r3 = "StdIdManager"
                java.lang.String r4 = "UUID.INFO"
                java.lang.String r5 = ""
                java.util.Properties r6 = new java.util.Properties
                r6.<init>()
                r7 = 3
                java.io.FileInputStream r8 = r0.openFileInput(r4)     // Catch: IOException -> 0x003f, all -> 0x003d
                r6.load(r8)     // Catch: IOException -> 0x003b, all -> 0x0038
                java.lang.String r9 = r6.getProperty(r11, r5)     // Catch: IOException -> 0x003b, all -> 0x0038
                java.lang.String r10 = "getProperty(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)     // Catch: IOException -> 0x003b, all -> 0x0038
                com.oplus.aiunit.vision.yfa.a(r8)
                r5 = r9
                goto L_0x0047
            L_0x0038:
                r11 = move-exception
                r1 = r8
                goto L_0x0082
            L_0x003b:
                r9 = move-exception
                goto L_0x0041
            L_0x003d:
                r11 = move-exception
                goto L_0x0082
            L_0x003f:
                r9 = move-exception
                r8 = r1
            L_0x0041:
                com.oplus.aiunit.vision.kg8.l(r3, r7, r2, r9)     // Catch: all -> 0x0038
                com.oplus.aiunit.vision.yfa.a(r8)
            L_0x0047:
                boolean r8 = android.text.TextUtils.isEmpty(r5)     // Catch: IOException -> 0x0074, all -> 0x0071
                if (r8 == 0) goto L_0x0079
                java.util.UUID r8 = java.util.UUID.randomUUID()     // Catch: IOException -> 0x0074, all -> 0x0071
                java.lang.String r8 = r8.toString()     // Catch: IOException -> 0x0074, all -> 0x0071
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: IOException -> 0x0074, all -> 0x0071
                kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: IOException -> 0x006d, all -> 0x0071
                r6.setProperty(r11, r8)     // Catch: IOException -> 0x006d, all -> 0x0071
                r11 = 0
                java.io.FileOutputStream r11 = r0.openFileOutput(r4, r11)     // Catch: IOException -> 0x006d, all -> 0x0071
                r6.store(r11, r1)     // Catch: IOException -> 0x006a, all -> 0x0068
                r1 = r11
                r5 = r8
                goto L_0x0079
            L_0x0068:
                r0 = move-exception
                goto L_0x007e
            L_0x006a:
                r0 = move-exception
                r1 = r11
                goto L_0x006f
            L_0x006d:
                r11 = move-exception
                r0 = r11
            L_0x006f:
                r5 = r8
                goto L_0x0076
            L_0x0071:
                r11 = move-exception
                r0 = r11
                goto L_0x007d
            L_0x0074:
                r11 = move-exception
                r0 = r11
            L_0x0076:
                com.oplus.aiunit.vision.kg8.l(r3, r7, r2, r0)     // Catch: all -> 0x0071
            L_0x0079:
                com.oplus.aiunit.vision.yfa.a(r1)
                return r5
            L_0x007d:
                r11 = r1
            L_0x007e:
                com.oplus.aiunit.vision.yfa.a(r11)
                throw r0
            L_0x0082:
                com.oplus.aiunit.vision.yfa.a(r1)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v8l.c.invoke():java.lang.String");
        }
    }
}
