package com.oplus.gallery.framework.abilities.download.utils;

import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.fxi;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.ydb;
import java.io.FileInputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConfigChecker.kt */
/* loaded from: classes9.dex */
public final class ConfigChecker {

    /* renamed from: a  reason: collision with root package name */
    public static final ConfigChecker f14091a = new ConfigChecker();

    /* compiled from: ConfigChecker.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "md5Check, file name is null";
        }
    }

    /* compiled from: ConfigChecker.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $fileName;
        final /* synthetic */ fxi.a $resourceItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, fxi.a aVar) {
            super(0);
            this.$fileName = str;
            this.$resourceItem = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("md5Check, fileName:");
            sb.append(this.$fileName);
            sb.append(" != resourceItem:");
            fxi.a aVar = this.$resourceItem;
            sb.append(aVar != null ? aVar.b() : null);
            return sb.toString();
        }
    }

    /* compiled from: ConfigChecker.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $fileName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.$fileName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("md5Check, fileName:"), this.$fileName, " md5 check failed");
        }
    }

    public static boolean a(tt7 tt7, tt7 tt72) {
        Object obj;
        FileInputStream fileInputStream;
        fxi fxi;
        Intrinsics.checkNotNullParameter(tt7, "tempFile");
        Intrinsics.checkNotNullParameter(tt72, "componentPath");
        if (!tt72.e()) {
            kg8.e("ConfigChecker", "checkConfig, component dir not exists.", null);
            return false;
        }
        tt7 tt73 = new tt7(tt72.b, "config.json");
        if (!tt73.e()) {
            kg8.o("ConfigChecker", "checkConfig, can't find config file.", null);
            tt7.d();
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            fileInputStream = new FileInputStream(tt73.b);
            fxi = (fxi) ydb.a(fileInputStream, new TypeToken<fxi>() { // from class: com.oplus.gallery.framework.abilities.download.utils.ConfigChecker$checkConfig$1$1$resourceConfig$1
            });
            kg8.e("ConfigChecker", "checkConfig: resourceConfig=" + fxi.a(), null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!b(tt72, fxi)) {
            kg8.K("ConfigChecker", "checkConfig, md5check failed.", null);
            CloseableKt.closeFinally(fileInputStream, null);
            return false;
        }
        Unit unit = Unit.INSTANCE;
        CloseableKt.closeFinally(fileInputStream, null);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.o("ConfigChecker", "checkConfig, json parse failed.", r8);
        }
        tt7.d();
        kg8.e("ConfigChecker", "checkConfig, check successful.", null);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x004f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(com.oplus.aiunit.vision.tt7 r10, com.oplus.aiunit.vision.fxi r11) {
        /*
            java.util.Map r0 = r11.a()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0011
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L_0x000f
            goto L_0x0011
        L_0x000f:
            r3 = r2
            goto L_0x0012
        L_0x0011:
            r3 = r1
        L_0x0012:
            r4 = 0
            java.lang.String r5 = "ConfigChecker"
            if (r3 == 0) goto L_0x0029
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "md5Check, config or config.mItems is null. config = "
            r10.<init>(r0)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            com.oplus.aiunit.vision.kg8.K(r5, r10, r4)
            return r2
        L_0x0029:
            boolean r11 = r10.e()
            if (r11 != 0) goto L_0x0035
            java.lang.String r10 = "md5Check, component dir is not exist."
            com.oplus.aiunit.vision.kg8.K(r5, r10, r4)
            return r2
        L_0x0035:
            com.oplus.aiunit.vision.tt7[] r10 = r10.u()
            if (r10 == 0) goto L_0x0046
            int r11 = r10.length
            if (r11 != 0) goto L_0x0040
            r11 = r1
            goto L_0x0041
        L_0x0040:
            r11 = r2
        L_0x0041:
            if (r11 == 0) goto L_0x0044
            goto L_0x0046
        L_0x0044:
            r11 = r2
            goto L_0x0047
        L_0x0046:
            r11 = r1
        L_0x0047:
            if (r11 == 0) goto L_0x004f
            java.lang.String r10 = "md5Check, component file is not exist."
            com.oplus.aiunit.vision.kg8.K(r5, r10, r4)
            return r2
        L_0x004f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            int r11 = r10.length
            r3 = r2
        L_0x0054:
            if (r3 >= r11) goto L_0x00ab
            r4 = r10[r3]
            java.lang.String r6 = r4.j()
            r7 = 3
            if (r6 != 0) goto L_0x0065
            com.oplus.gallery.framework.abilities.download.utils.ConfigChecker$a r10 = com.oplus.gallery.framework.abilities.download.utils.ConfigChecker.a.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r5, r7, r10)
            return r2
        L_0x0065:
            java.lang.String r8 = "config.json"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r6)
            if (r8 == 0) goto L_0x006e
            goto L_0x009f
        L_0x006e:
            boolean r8 = r4.p()
            if (r8 == 0) goto L_0x0075
            goto L_0x009f
        L_0x0075:
            java.lang.Object r8 = r0.get(r6)
            com.oplus.aiunit.vision.fxi$a r8 = (com.oplus.aiunit.vision.fxi.a) r8
            if (r8 == 0) goto L_0x00a2
            java.lang.String r9 = r8.b()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r9)
            if (r9 != 0) goto L_0x0088
            goto L_0x00a2
        L_0x0088:
            java.lang.String r4 = r4.f()
            java.lang.String r8 = r8.a()
            boolean r4 = com.oplus.aiunit.vision.mhc.k(r4, r8)
            if (r4 != 0) goto L_0x009f
            com.oplus.gallery.framework.abilities.download.utils.ConfigChecker$c r10 = new com.oplus.gallery.framework.abilities.download.utils.ConfigChecker$c
            r10.<init>(r6)
            com.oplus.aiunit.vision.kg8.H(r5, r7, r10)
            return r2
        L_0x009f:
            int r3 = r3 + 1
            goto L_0x0054
        L_0x00a2:
            com.oplus.gallery.framework.abilities.download.utils.ConfigChecker$b r10 = new com.oplus.gallery.framework.abilities.download.utils.ConfigChecker$b
            r10.<init>(r6, r8)
            com.oplus.aiunit.vision.kg8.H(r5, r7, r10)
            return r2
        L_0x00ab:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.download.utils.ConfigChecker.b(com.oplus.aiunit.vision.tt7, com.oplus.aiunit.vision.fxi):boolean");
    }
}
