package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.io.ByteArrayInputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LocalHdrConfig.kt */
@SourceDebugExtension({"SMAP\nLocalHdrConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalHdrConfig.kt\ncom/oplus/gallery/framework/abilities/hardware/localhdr/LocalHdrConfig\n+ 2 CloseableExt.kt\ncom/oplus/gallery/foundation/util/ext/CloseableExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,125:1\n25#2,6:126\n31#2,2:133\n1#3:132\n1#3:135\n*S KotlinDebug\n*F\n+ 1 LocalHdrConfig.kt\ncom/oplus/gallery/framework/abilities/hardware/localhdr/LocalHdrConfig\n*L\n60#1:126,6\n60#1:133,2\n60#1:132\n*E\n"})
/* loaded from: classes9.dex */
public final class ovb extends rk {
    public static final ovb j = new ovb();
    public static m7a k;

    /* compiled from: LocalHdrConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @SerializedName("version")

        /* renamed from: a  reason: collision with root package name */
        private String f8239a = null;
        @SerializedName("content")
        private String b = null;

        public final String a() {
            return this.b;
        }

        public final String b() {
            return this.f8239a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f8239a, aVar.f8239a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            String str = this.f8239a;
            int i2 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i3 = i * 31;
            String str2 = this.b;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RemoteXmlContent(version=");
            sb.append(this.f8239a);
            sb.append(", content=");
            return q15.a(sb, this.b, ')');
        }
    }

    /* compiled from: LocalHdrConfig.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadDefaultConfig:" + ovb.j.f;
        }
    }

    /* compiled from: LocalHdrConfig.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadRemoteConfig:" + ovb.j.e;
        }
    }

    /* compiled from: LocalHdrConfig.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ a $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar) {
            super(0);
            this.$this_run = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "version: " + this.$this_run.b() + ", content: " + this.$this_run.a();
        }
    }

    /* compiled from: LocalHdrConfig.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("saveContentToSp failure: "));
        }
    }

    public ovb() {
        super("app_gallery_localhdr_config", "default_local_hdr_config.xml", "local_hdr_config_version");
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        kg8.i("LocalHdrConfig", b.INSTANCE, 2);
        return false;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        kg8.i("LocalHdrConfig", c.INSTANCE, 2);
        ByteArrayInputStream b2 = b();
        Unit unit = null;
        if (b2 != null) {
            try {
                o(b2);
                unit = Unit.INSTANCE;
                Result.Companion companion = Result.Companion;
                b2.close();
                Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.m99constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (unit != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean m() {
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.VisibleForTesting
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(java.io.InputStream r7) {
        /*
            r6 = this;
            java.lang.String r6 = "LocalHdrConfig"
            r0 = 2
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x006a
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: all -> 0x006a
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: all -> 0x006a
            r2.<init>(r7, r3)     // Catch: all -> 0x006a
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch: all -> 0x0063
            r7.<init>(r2)     // Catch: all -> 0x0063
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x005c
            r3.<init>()     // Catch: all -> 0x005c
        L_0x0017:
            java.lang.String r4 = r7.readLine()     // Catch: all -> 0x005c
            if (r4 == 0) goto L_0x0021
            r3.append(r4)     // Catch: all -> 0x005c
            goto L_0x0017
        L_0x0021:
            java.lang.String r3 = r3.toString()     // Catch: all -> 0x005c
            java.lang.String r4 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)     // Catch: all -> 0x005c
            java.lang.Class<com.oplus.aiunit.vision.ovb$a> r4 = com.oplus.aiunit.vision.ovb.a.class
            java.lang.Object r3 = com.oplus.aiunit.vision.ydb.c(r3, r4)     // Catch: all -> 0x005c
            com.oplus.aiunit.vision.ovb$a r3 = (com.oplus.aiunit.vision.ovb.a) r3     // Catch: all -> 0x005c
            if (r3 == 0) goto L_0x0050
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: all -> 0x005c
            com.oplus.aiunit.vision.ovb$d r4 = new com.oplus.aiunit.vision.ovb$d     // Catch: all -> 0x005c
            r4.<init>(r3)     // Catch: all -> 0x005c
            com.oplus.aiunit.vision.kg8.i(r6, r4, r0)     // Catch: all -> 0x005c
            com.oplus.aiunit.vision.m7a r4 = com.oplus.aiunit.vision.ovb.k     // Catch: all -> 0x005c
            if (r4 == 0) goto L_0x0050
            java.lang.String r5 = "local_hdr_rus_content"
            java.lang.String r3 = r3.a()     // Catch: all -> 0x005c
            r4.d0(r5, r3)     // Catch: all -> 0x005c
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x005c
            goto L_0x0051
        L_0x0050:
            r3 = r1
        L_0x0051:
            kotlin.io.CloseableKt.closeFinally(r7, r1)     // Catch: all -> 0x0063
            kotlin.io.CloseableKt.closeFinally(r2, r1)     // Catch: all -> 0x006a
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x006a
            goto L_0x0075
        L_0x005c:
            r3 = move-exception
            throw r3     // Catch: all -> 0x005e
        L_0x005e:
            r4 = move-exception
            kotlin.io.CloseableKt.closeFinally(r7, r3)     // Catch: all -> 0x0063
            throw r4     // Catch: all -> 0x0063
        L_0x0063:
            r7 = move-exception
            throw r7     // Catch: all -> 0x0065
        L_0x0065:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r7)     // Catch: all -> 0x006a
            throw r3     // Catch: all -> 0x006a
        L_0x006a:
            r7 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x0075:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r7)
            if (r7 == 0) goto L_0x0083
            com.oplus.aiunit.vision.ovb$e r2 = new com.oplus.aiunit.vision.ovb$e
            r2.<init>(r7)
            com.oplus.aiunit.vision.kg8.u(r6, r1, r2, r0)
        L_0x0083:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ovb.o(java.io.InputStream):void");
    }
}
