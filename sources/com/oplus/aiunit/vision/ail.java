package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.fl5;
import com.oplus.aiunit.vision.g5a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextDiskLRUCache.kt */
@SourceDebugExtension({"SMAP\nSuperTextDiskLRUCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextDiskLRUCache.kt\ncom/oplus/gallery/framework/abilities/caching/SuperTextDiskLRUCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,170:1\n1#2:171\n*E\n"})
/* loaded from: classes9.dex */
public final class ail implements g5a.c {

    /* renamed from: a  reason: collision with root package name */
    public final Context f1948a;
    public fl5 b;

    /* compiled from: SuperTextDiskLRUCache.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ ail $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ail ail) {
            super(0);
            this.$this_runCatching = ail;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.K("SuperTextDiskLRUCache", "putOcrResult, diskLruCache is " + this.$this_runCatching.b + ", edit is null", null);
        }
    }

    public ail(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f1948a = context;
    }

    public static String d(cwb cwb) {
        return mhc.d(cwb.e + cwb.b + cwb.f + cwb.g);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0061, code lost:
        if (r5 == null) goto L_0x006b;
     */
    @Override // com.oplus.aiunit.vision.g5a.c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.aiunit.vision.lu2 r5, byte[] r6) {
        /*
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "byteArray"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.oplus.aiunit.vision.s6o.b()
            boolean r0 = r5 instanceof com.oplus.aiunit.vision.cwb
            r1 = 0
            if (r0 == 0) goto L_0x0016
            r0 = r5
            com.oplus.aiunit.vision.cwb r0 = (com.oplus.aiunit.vision.cwb) r0
            goto L_0x0017
        L_0x0016:
            r0 = r1
        L_0x0017:
            java.lang.String r2 = "SuperTextDiskLRUCache"
            if (r0 == 0) goto L_0x0090
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x0075
            android.content.Context r0 = r4.f1948a     // Catch: all -> 0x0075
            r4.e(r0)     // Catch: all -> 0x0075
            com.oplus.aiunit.vision.fl5 r0 = r4.b     // Catch: all -> 0x0075
            if (r0 == 0) goto L_0x006b
            com.oplus.aiunit.vision.cwb r5 = (com.oplus.aiunit.vision.cwb) r5     // Catch: all -> 0x0075
            java.lang.String r5 = d(r5)     // Catch: all -> 0x0075
            com.oplus.aiunit.vision.fl5$b r5 = r0.n(r5)     // Catch: all -> 0x0075
            if (r5 == 0) goto L_0x006b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: all -> 0x0075
            java.io.BufferedOutputStream r0 = new java.io.BufferedOutputStream     // Catch: all -> 0x0075
            com.oplus.aiunit.vision.fl5$b$a r3 = r5.c()     // Catch: all -> 0x0075
            r0.<init>(r3)     // Catch: all -> 0x0075
            r0.write(r6)     // Catch: all -> 0x0064
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0064
            kotlin.io.CloseableKt.closeFinally(r0, r1)     // Catch: all -> 0x0075
            r5.b()     // Catch: all -> 0x0075
            com.oplus.aiunit.vision.fl5 r5 = r4.b     // Catch: all -> 0x0075
            if (r5 == 0) goto L_0x0060
            monitor-enter(r5)     // Catch: all -> 0x0075
            r5.c()     // Catch: all -> 0x005d
            r5.q1()     // Catch: all -> 0x005d
            java.io.BufferedWriter r6 = r5.i     // Catch: all -> 0x005d
            r6.flush()     // Catch: all -> 0x005d
            monitor-exit(r5)     // Catch: all -> 0x0075
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0075
            goto L_0x0061
        L_0x005d:
            r4 = move-exception
            monitor-exit(r5)     // Catch: all -> 0x0075
            throw r4     // Catch: all -> 0x0075
        L_0x0060:
            r5 = r1
        L_0x0061:
            if (r5 != 0) goto L_0x0070
            goto L_0x006b
        L_0x0064:
            r4 = move-exception
            throw r4     // Catch: all -> 0x0066
        L_0x0066:
            r5 = move-exception
            kotlin.io.CloseableKt.closeFinally(r0, r4)     // Catch: all -> 0x0075
            throw r5     // Catch: all -> 0x0075
        L_0x006b:
            com.oplus.aiunit.vision.ail$a r5 = new com.oplus.aiunit.vision.ail$a     // Catch: all -> 0x0075
            r5.<init>(r4)     // Catch: all -> 0x0075
        L_0x0070:
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x0075
            goto L_0x0080
        L_0x0075:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r4)
        L_0x0080:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r4)
            if (r5 == 0) goto L_0x008c
            java.lang.String r6 = "putOcrResult, read error e: "
            com.oplus.aiunit.vision.kk.c(r6, r5, r2, r1)
        L_0x008c:
            kotlin.Result.m98boximpl(r4)
            goto L_0x00a2
        L_0x0090:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "putOcrResult, wrong type key "
            r4.<init>(r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.oplus.aiunit.vision.kg8.K(r2, r4, r1)
        L_0x00a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ail.a(com.oplus.aiunit.vision.lu2, byte[]):void");
    }

    @Override // com.oplus.aiunit.vision.g5a.c
    public final Boolean b(lu2 lu2) {
        cwb cwb;
        Intrinsics.checkNotNullParameter(lu2, "key");
        s6o.b();
        if (lu2 instanceof cwb) {
            cwb = (cwb) lu2;
        } else {
            cwb = null;
        }
        if (cwb != null) {
            fl5 fl5 = this.b;
            if (fl5 != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    e(this.f1948a);
                    return Boolean.valueOf(fl5.a1(d((cwb) lu2)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Throwable c = vp1.c(th);
                    if (c != null) {
                        kg8.K("SuperTextDiskLRUCache", "removeOcrResult, error: " + c + ", return false", null);
                    }
                }
            }
        } else {
            kg8.K("SuperTextDiskLRUCache", "removeOcrResult, wrong type key " + lu2 + ", return false", null);
        }
        return Boolean.FALSE;
    }

    @Override // com.oplus.aiunit.vision.g5a.c
    public final byte[] c(lu2 lu2) {
        Object obj;
        Object obj2;
        fl5.d s;
        Intrinsics.checkNotNullParameter(lu2, "key");
        s6o.b();
        try {
            Result.Companion companion = Result.Companion;
            if (lu2 instanceof cwb) {
                obj2 = (cwb) lu2;
            } else {
                obj2 = null;
            }
            if (obj2 != null) {
                e(this.f1948a);
                fl5 fl5 = this.b;
                if (!(fl5 == null || (s = fl5.s(d((cwb) lu2))) == null)) {
                    Intrinsics.checkNotNull(s);
                    InputStream inputStream = s.f4188a[0];
                    if (inputStream != null) {
                        Intrinsics.checkNotNull(inputStream);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read != -1) {
                                byteArrayOutputStream.write(bArr, 0, read);
                            } else {
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                CloseableKt.closeFinally(byteArrayOutputStream, null);
                                CloseableKt.closeFinally(inputStream, null);
                                return byteArray;
                            }
                        }
                    }
                }
            } else {
                kg8.K("SuperTextDiskLRUCache", "getOcrResult, wrong type key " + lu2 + ", return null", null);
                obj2 = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kk.c("getOcrResult, insert error e: ", r6, "SuperTextDiskLRUCache", null);
        }
        return null;
    }

    public final void e(Context context) {
        Object obj;
        Unit unit;
        boolean z;
        fl5 fl5 = this.b;
        boolean z2 = false;
        if (fl5 != null) {
            if (fl5.i == null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                z2 = true;
            }
        }
        if (!z2) {
            s6o.b();
            try {
                Result.Companion companion = Result.Companion;
                File externalCacheDir = context.getExternalCacheDir();
                if (externalCacheDir != null) {
                    tt7 tt7 = new tt7(externalCacheDir);
                    this.b = fl5.X(new tt7(tt7.f() + tt7.c + "supertext"), 1, 1, 52428800, false);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r8 = Result.m102exceptionOrNullimpl(obj);
            if (r8 != null) {
                kg8.e("SuperTextDiskLRUCache", "openCache, fail : " + r8, null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.g5a.c
    public final l8n getUsage() {
        long j;
        long j2;
        fl5 fl5 = this.b;
        if (fl5 != null) {
            synchronized (fl5) {
                j = fl5.h;
            }
            synchronized (fl5) {
                j2 = fl5.h;
            }
            return new l8n(j, 52428800 - j2);
        }
        kg8.e("SuperTextDiskLRUCache", "getUsage, diskLruCache is null, return null", null);
        return null;
    }
}
