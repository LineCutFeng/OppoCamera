package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.google.gson.annotations.SerializedName;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AndesSearchRusConfig.kt */
@SourceDebugExtension({"SMAP\nAndesSearchRusConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndesSearchRusConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/AndesSearchRusConfig\n+ 2 CloseableExt.kt\ncom/oplus/gallery/foundation/util/ext/CloseableExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n25#2,6:333\n31#2,2:340\n1#3:339\n*S KotlinDebug\n*F\n+ 1 AndesSearchRusConfig.kt\ncom/oplus/gallery/business_lib/model/config/allowlist/AndesSearchRusConfig\n*L\n89#1:333,6\n89#1:340,2\n89#1:339\n*E\n"})
/* loaded from: classes8.dex */
public final class ev0 extends rk {
    public static final ev0 j;
    public static a k;
    public static b l = new b(0);
    public static long m;

    /* compiled from: AndesSearchRusConfig.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a();
    }

    /* compiled from: AndesSearchRusConfig.kt */
    /* loaded from: classes8.dex */
    public static final class b {
        @SerializedName("version")

        /* renamed from: a  reason: collision with root package name */
        private final String f3856a;
        @SerializedName("isAndesSearchEnabled")
        private final Boolean b;
        @SerializedName("isIndexEngineEnabled")
        private final Boolean c;
        @SerializedName("isMultiModalEnabled")
        private final Boolean d;
        @SerializedName("isOcrEmbeddingEnabled")
        private final Boolean e;
        @SerializedName("isCaptionEnabled")
        private final Boolean f;
        @SerializedName("searchTimeout")
        private final Long g;
        @SerializedName("customEntityDict")
        private String h;
        @SerializedName("incompatibleLabelDict")
        private String i;
        @SerializedName("isSingleKeywordMMSearchEnabled")
        private Boolean j;
        @SerializedName("correctionDictDir")
        private String k;
        @SerializedName("sensitiveDictDir")
        private String l;
        @SerializedName("stopWordDictDir")
        private String m;
        @SerializedName("sceneWordDict")
        private String n;
        @SerializedName("isPoiSdkEnabled")
        private boolean o;
        @SerializedName("isPoiSearchEnabled")
        private boolean p;

        public b() {
            this(0);
        }

        public final String a() {
            return this.k;
        }

        public final String b() {
            return this.h;
        }

        public final String c() {
            return this.i;
        }

        public final String d() {
            return this.n;
        }

        public final Long e() {
            return this.g;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f3856a, bVar.f3856a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d) && Intrinsics.areEqual(this.e, bVar.e) && Intrinsics.areEqual(this.f, bVar.f) && Intrinsics.areEqual(this.g, bVar.g) && Intrinsics.areEqual(this.h, bVar.h) && Intrinsics.areEqual(this.i, bVar.i) && Intrinsics.areEqual(this.j, bVar.j) && Intrinsics.areEqual(this.k, bVar.k) && Intrinsics.areEqual(this.l, bVar.l) && Intrinsics.areEqual(this.m, bVar.m) && Intrinsics.areEqual(this.n, bVar.n) && this.o == bVar.o && this.p == bVar.p) {
                return true;
            }
            return false;
        }

        public final String f() {
            return this.l;
        }

        public final String g() {
            return this.m;
        }

        public final Boolean h() {
            return this.b;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            int i12;
            int i13;
            String str = this.f3856a;
            int i14 = 0;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            int i15 = i * 31;
            Boolean bool = this.b;
            if (bool == null) {
                i2 = 0;
            } else {
                i2 = bool.hashCode();
            }
            int i16 = (i15 + i2) * 31;
            Boolean bool2 = this.c;
            if (bool2 == null) {
                i3 = 0;
            } else {
                i3 = bool2.hashCode();
            }
            int i17 = (i16 + i3) * 31;
            Boolean bool3 = this.d;
            if (bool3 == null) {
                i4 = 0;
            } else {
                i4 = bool3.hashCode();
            }
            int i18 = (i17 + i4) * 31;
            Boolean bool4 = this.e;
            if (bool4 == null) {
                i5 = 0;
            } else {
                i5 = bool4.hashCode();
            }
            int i19 = (i18 + i5) * 31;
            Boolean bool5 = this.f;
            if (bool5 == null) {
                i6 = 0;
            } else {
                i6 = bool5.hashCode();
            }
            int i20 = (i19 + i6) * 31;
            Long l = this.g;
            if (l == null) {
                i7 = 0;
            } else {
                i7 = l.hashCode();
            }
            int i21 = (i20 + i7) * 31;
            String str2 = this.h;
            if (str2 == null) {
                i8 = 0;
            } else {
                i8 = str2.hashCode();
            }
            int i22 = (i21 + i8) * 31;
            String str3 = this.i;
            if (str3 == null) {
                i9 = 0;
            } else {
                i9 = str3.hashCode();
            }
            int i23 = (i22 + i9) * 31;
            Boolean bool6 = this.j;
            if (bool6 == null) {
                i10 = 0;
            } else {
                i10 = bool6.hashCode();
            }
            int i24 = (i23 + i10) * 31;
            String str4 = this.k;
            if (str4 == null) {
                i11 = 0;
            } else {
                i11 = str4.hashCode();
            }
            int i25 = (i24 + i11) * 31;
            String str5 = this.l;
            if (str5 == null) {
                i12 = 0;
            } else {
                i12 = str5.hashCode();
            }
            int i26 = (i25 + i12) * 31;
            String str6 = this.m;
            if (str6 == null) {
                i13 = 0;
            } else {
                i13 = str6.hashCode();
            }
            int i27 = (i26 + i13) * 31;
            String str7 = this.n;
            if (str7 != null) {
                i14 = str7.hashCode();
            }
            return Boolean.hashCode(this.p) + rd5.a(this.o, (i27 + i14) * 31, 31);
        }

        public final Boolean i() {
            return this.f;
        }

        public final Boolean j() {
            return this.d;
        }

        public final Boolean k() {
            return this.e;
        }

        public final boolean l() {
            return this.p;
        }

        public final void m(String str) {
            this.k = str;
        }

        public final void n(String str) {
            this.h = str;
        }

        public final void o(String str) {
            this.i = str;
        }

        public final void p(String str) {
            this.n = str;
        }

        public final void q(String str) {
            this.l = str;
        }

        public final void r(String str) {
            this.m = str;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RemoteJsonContent(version=");
            sb.append(this.f3856a);
            sb.append(", isAndesSearchEnabled=");
            sb.append(this.b);
            sb.append(", isIndexEngineEnabled=");
            sb.append(this.c);
            sb.append(", isMultiModalEnabled=");
            sb.append(this.d);
            sb.append(", isOcrEmbeddingEnabled=");
            sb.append(this.e);
            sb.append(", isCaptionEnabled=");
            sb.append(this.f);
            sb.append(", searchTimeout=");
            sb.append(this.g);
            sb.append(", customEntityDict=");
            sb.append(this.h);
            sb.append(", incompatibleLabelDict=");
            sb.append(this.i);
            sb.append(", isSingleKeywordMMSearchEnabled=");
            sb.append(this.j);
            sb.append(", correctionDictDir=");
            sb.append(this.k);
            sb.append(", sensitiveDictDir=");
            sb.append(this.l);
            sb.append(", stopWordDictDir=");
            sb.append(this.m);
            sb.append(", sceneWordDict=");
            sb.append(this.n);
            sb.append(", isPoiSdkEnabled=");
            sb.append(this.o);
            sb.append(", isPoiSearchEnabled=");
            return lg2.c(sb, this.p, ')');
        }

        public b(int i) {
            Boolean bool = Boolean.TRUE;
            this.f3856a = null;
            this.b = bool;
            this.c = bool;
            this.d = bool;
            this.e = bool;
            this.f = bool;
            this.g = 2000L;
            this.h = null;
            this.i = null;
            this.j = null;
            this.k = null;
            this.l = null;
            this.m = null;
            this.n = null;
            this.o = false;
            this.p = true;
        }
    }

    /* compiled from: AndesSearchRusConfig.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ long $currentVersion;
        final /* synthetic */ String $dictFileName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, long j) {
            super(0);
            this.$dictFileName = str;
            this.$currentVersion = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkDictUpdate dictFileName:" + this.$dictFileName + ", defaultVersion:" + ev0.m + ", currentVersion:" + this.$currentVersion;
        }
    }

    /* compiled from: AndesSearchRusConfig.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadDefaultConfig:" + ev0.j.f;
        }
    }

    /* compiled from: AndesSearchRusConfig.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("loadFileFromAssetsToDict, result=");
            ev0.j.getClass();
            sb.append(ev0.l);
            return sb.toString();
        }
    }

    /* compiled from: AndesSearchRusConfig.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadRemoteConfig:" + ev0.j.e;
        }
    }

    /* compiled from: AndesSearchRusConfig.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ b $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(b bVar) {
            super(0);
            this.$result = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "parseBlock, result=" + this.$result;
        }
    }

    /* compiled from: AndesSearchRusConfig.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[parseBlock] get config failure: "));
        }
    }

    static {
        ev0 ev0 = new ev0();
        j = ev0;
        ev0.e();
        if (bi8.V()) {
            p();
            a aVar = k;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    public ev0() {
        super("app_gallery_andes_search_config", "default_andes_search_config.xml", "andes_search_config_version");
    }

    public static boolean o(String str) {
        try {
            Result.Companion companion = Result.Companion;
            k71 f2 = k71.f();
            Context context = zt4.f13129a;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            f2.getClass();
            m = (long) k71.e(context, str);
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context2 = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            long e2 = r8j.e(context2, "pref_component", str, 0);
            kg8.c("AndesSearchRusConfig", 3, new c(str, e2));
            if (m > e2) {
                return true;
            }
            Result.m99constructorimpl(Unit.INSTANCE);
            return false;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    @JvmStatic
    public static final void p() {
        j.getClass();
        q("andes_entity_dict.txt", "custom_dict");
        q("incompatible_label_dict.txt", "incompatible");
        q("correction.txt", "correction");
        q("sensitive.txt", TrackHelper.KEY_IS_SENSITIVE);
        q("stop_words.txt", "stop_words");
        q("scene_words.txt", "scene_words");
        q("correction_en.txt", "correction");
        q("sensitive_en.txt", TrackHelper.KEY_IS_SENSITIVE);
        q("stop_words_en.txt", "stop_words");
        kg8.c("AndesSearchRusConfig", 3, e.INSTANCE);
    }

    @WorkerThread
    public static void q(String str, String str2) {
        Object obj;
        Context context;
        File file;
        String str3;
        File file2;
        try {
            Result.Companion companion = Result.Companion;
            Context context2 = zt4.f13129a;
            context = null;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            String path = context2.getFilesDir().getPath();
            StringBuilder sb = new StringBuilder();
            sb.append(path);
            String str4 = File.separator;
            sb.append(str4);
            sb.append("dict");
            sb.append(str4);
            sb.append(str2);
            file = new File(sb.toString());
            if (!file.exists()) {
                file.mkdirs();
            }
            str3 = file.getPath() + str4 + str;
            file2 = new File(str3);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!file2.isFile() || !file2.exists() || file2.length() <= 0 || o(str)) {
            Context context3 = zt4.f13129a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            InputStream open = context3.getAssets().open(str);
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            ByteStreamsKt.copyTo$default(open, fileOutputStream, 0, 2, null);
            s(file, str, str3);
            Context context4 = zt4.f13129a;
            if (context4 != null) {
                context = context4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            r8j.k(context, "pref_component", str, m);
            yfa.a(open);
            yfa.a(fileOutputStream);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
            Throwable r8 = Result.m102exceptionOrNullimpl(obj);
            if (r8 != null) {
                kg8.o("AndesSearchRusConfig", "[loadFileFromAssetsToDict] fail", r8);
                return;
            }
            return;
        }
        s(file, str, str3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void s(java.io.File r1, java.lang.String r2, java.lang.String r3) {
        /*
            int r0 = r2.hashCode()
            switch(r0) {
                case -1871416546: goto L_0x0096;
                case -1779846228: goto L_0x0080;
                case -1176494664: goto L_0x006d;
                case -1107432480: goto L_0x0064;
                case -928087654: goto L_0x004e;
                case -513887826: goto L_0x0043;
                case 988010601: goto L_0x002e;
                case 1220460312: goto L_0x0014;
                case 1932359028: goto L_0x0009;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x00ac
        L_0x0009:
            java.lang.String r3 = "sensitive_en.txt"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x001f
            goto L_0x00ac
        L_0x0014:
            java.lang.String r3 = "sensitive.txt"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x001f
            goto L_0x00ac
        L_0x001f:
            com.oplus.aiunit.vision.ev0$b r2 = com.oplus.aiunit.vision.ev0.l
            if (r2 != 0) goto L_0x0025
            goto L_0x00ac
        L_0x0025:
            java.lang.String r1 = r1.getAbsolutePath()
            r2.q(r1)
            goto L_0x00ac
        L_0x002e:
            java.lang.String r1 = "incompatible_label_dict.txt"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x0038
            goto L_0x00ac
        L_0x0038:
            com.oplus.aiunit.vision.ev0$b r1 = com.oplus.aiunit.vision.ev0.l
            if (r1 != 0) goto L_0x003e
            goto L_0x00ac
        L_0x003e:
            r1.o(r3)
            goto L_0x00ac
        L_0x0043:
            java.lang.String r3 = "stop_words.txt"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x00a0
            goto L_0x00ac
        L_0x004e:
            java.lang.String r3 = "andes_entity_dict.txt"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0057
            goto L_0x00ac
        L_0x0057:
            com.oplus.aiunit.vision.ev0$b r2 = com.oplus.aiunit.vision.ev0.l
            if (r2 != 0) goto L_0x005c
            goto L_0x00ac
        L_0x005c:
            java.lang.String r1 = r1.getAbsolutePath()
            r2.n(r1)
            goto L_0x00ac
        L_0x0064:
            java.lang.String r3 = "correction.txt"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0089
            goto L_0x00ac
        L_0x006d:
            java.lang.String r1 = "scene_words.txt"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x0077
            goto L_0x00ac
        L_0x0077:
            com.oplus.aiunit.vision.ev0$b r1 = com.oplus.aiunit.vision.ev0.l
            if (r1 != 0) goto L_0x007c
            goto L_0x00ac
        L_0x007c:
            r1.p(r3)
            goto L_0x00ac
        L_0x0080:
            java.lang.String r3 = "correction_en.txt"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x0089
            goto L_0x00ac
        L_0x0089:
            com.oplus.aiunit.vision.ev0$b r2 = com.oplus.aiunit.vision.ev0.l
            if (r2 != 0) goto L_0x008e
            goto L_0x00ac
        L_0x008e:
            java.lang.String r1 = r1.getAbsolutePath()
            r2.m(r1)
            goto L_0x00ac
        L_0x0096:
            java.lang.String r3 = "stop_words_en.txt"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L_0x00a0
            goto L_0x00ac
        L_0x00a0:
            com.oplus.aiunit.vision.ev0$b r2 = com.oplus.aiunit.vision.ev0.l
            if (r2 != 0) goto L_0x00a5
            goto L_0x00ac
        L_0x00a5:
            java.lang.String r1 = r1.getAbsolutePath()
            r2.r(r1)
        L_0x00ac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ev0.s(java.io.File, java.lang.String, java.lang.String):void");
    }

    @Override // com.oplus.aiunit.vision.rk
    public final String c() {
        return "AndesSearchRusConfig";
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        kg8.i("AndesSearchRusConfig", d.INSTANCE, 2);
        return false;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        kg8.i("AndesSearchRusConfig", f.INSTANCE, 2);
        ByteArrayInputStream b2 = b();
        Unit unit = null;
        if (b2 != null) {
            try {
                j.r(b2);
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

    /* JADX INFO: finally extract failed */
    @WorkerThread
    public final void r(InputStream inputStream) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            try {
                b bVar = (b) ydb.c(TextStreamsKt.readText(bufferedReader), b.class);
                if (bVar != null) {
                    Intrinsics.checkNotNull(bVar);
                    kg8.c("AndesSearchRusConfig", 3, new g(bVar));
                    l = bVar;
                    Unit unit = Unit.INSTANCE;
                }
                CloseableKt.closeFinally(bufferedReader, null);
                CloseableKt.closeFinally(inputStreamReader, null);
                StringBuilder sb = new StringBuilder("[parseBlock] costTime:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.e("AndesSearchRusConfig", sb.toString(), null);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.u("AndesSearchRusConfig", null, new h(r8), 2);
        }
        p();
        a aVar = k;
        if (aVar != null) {
            aVar.a();
        }
    }
}
