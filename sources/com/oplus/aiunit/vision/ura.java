package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.ai.slp.data.CompareParam;
import com.ai.slp.data.QueryItemData;
import com.ai.slp.data.VectorData;
import com.oplus.aiunit.vision.hpa;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

@SourceDebugExtension({"SMAP\nImageClipEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageClipEngine.kt\ncom/ai/slp/engine/ImageClipEngine\n+ 2 TimeUtils.kt\ncom/ai/slp/utils/TimeUtils\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1010:1\n815#1,33:1034\n815#1,33:1074\n815#1,33:1114\n815#1,33:1154\n815#1,33:1221\n815#1,33:1254\n815#1,33:1287\n815#1,33:1320\n815#1,33:1353\n815#1,33:1386\n815#1,33:1419\n815#1,33:1452\n815#1,33:1485\n815#1,33:1518\n815#1,33:1551\n19#2,7:1011\n19#2,7:1018\n19#2,7:1025\n19#2,2:1032\n21#2,5:1067\n19#2,2:1072\n21#2,5:1107\n19#2,2:1112\n21#2,5:1147\n19#2,2:1152\n21#2,5:1187\n19#2,7:1192\n19#2,7:1199\n19#2,7:1206\n19#2,7:1213\n1#3:1220\n*S KotlinDebug\n*F\n+ 1 ImageClipEngine.kt\ncom/ai/slp/engine/ImageClipEngine\n*L\n291#1:1034,33\n329#1:1074,33\n372#1:1114,33\n437#1:1154,33\n860#1:1221,33\n872#1:1254,33\n878#1:1287,33\n884#1:1320,33\n890#1:1353,33\n896#1:1386,33\n923#1:1419,33\n933#1:1452,33\n939#1:1485,33\n957#1:1518,33\n966#1:1551,33\n149#1:1011,7\n181#1:1018,7\n215#1:1025,7\n268#1:1032,2\n268#1:1067,5\n322#1:1072,2\n322#1:1107,5\n356#1:1112,2\n356#1:1147,5\n426#1:1152,2\n426#1:1187,5\n475#1:1192,7\n589#1:1199,7\n631#1:1206,7\n642#1:1213,7\n*E\n"})
/* loaded from: classes.dex */
public final class ura extends ip1 implements CoroutineScope {
    @JvmField
    public static final ate A;
    @JvmField
    public static final ate B;
    @JvmField
    public static final ate z = new ate(null);
    public wan j;
    public gho k;
    public String l;
    public Integer o;
    public String p;
    public Float q;
    public Integer r;
    public String s;
    public Float t;
    public Float u;
    public Float v;
    public volatile boolean w;
    public volatile boolean x;
    public final String f = "ClipEngine";
    public final /* synthetic */ CoroutineScope g = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
    public final j5o h = new j5o();
    public final j5o i = new j5o();
    public float m = -1.0f;
    public float n = -1.0f;
    public final vra y = new vra(this);

    @DebugMetadata(c = "com.ai.slp.engine.ImageClipEngine$error$1$1", f = "ImageClipEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $code;
        final /* synthetic */ String $msg;
        final /* synthetic */ s9a $this_apply;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(s9a s9a, int i, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$this_apply = s9a;
            this.$code = i;
            this.$msg = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$this_apply, this.$code, this.$msg, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$this_apply.onError(this.$code, this.$msg);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        Float valueOf = Float.valueOf(-1.0f);
        A = new ate(valueOf);
        B = new ate(valueOf);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ura(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("ClipEngine", TriggerEvent.NOTIFICATION_TAG);
    }

    public final boolean A(String str) {
        String str2;
        boolean d = this.i.d(str);
        mzb.b("ImageClipEngine", "white_word -> " + d);
        if (d) {
            return true;
        }
        if (new Regex("^[\\d年月日十分秒天毫\t 　\\p{Punct}]+$").replace(str, "").length() == 0) {
            str2 = "This is the date text";
        } else {
            String a2 = this.h.a(str);
            if (a2 == null) {
                return true;
            }
            str2 = "Text Include Sensitive words -> ".concat(a2);
        }
        mzb.a("ImageClipEngine", str2);
        return false;
    }

    @Override // com.oplus.aiunit.vision.ip1
    public final void e() {
        System.currentTimeMillis();
        wan wan = this.j;
        if (wan != null) {
            wan.close();
        }
        gho gho = this.k;
        if (gho != null) {
            gho.a();
        }
        this.h.f5763a.f5764a.f5765a.clear();
        this.i.f5763a.f5764a.f5765a.clear();
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        Unit unit = Unit.INSTANCE;
        System.currentTimeMillis();
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0087  */
    @Override // com.oplus.aiunit.vision.ip1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f() {
        /*
        // Method dump skipped, instructions count: 1167
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ura.f():boolean");
    }

    @Override // com.oplus.aiunit.vision.ip1
    public final void g() {
        System.currentTimeMillis();
        wan wan = this.j;
        if (wan != null) {
            wan.flush();
        }
        wan wan2 = this.j;
        if (wan2 != null) {
            wan2.close();
        }
        gho gho = this.k;
        if (gho != null) {
            gho.a();
        }
        this.o = null;
        this.p = null;
        this.r = null;
        this.s = null;
        this.u = null;
        this.v = null;
        this.t = null;
        this.q = null;
        Unit unit = Unit.INSTANCE;
        System.currentTimeMillis();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.g.getCoroutineContext();
    }

    public final void m(int i, String str) {
        s9a s9a = this.b;
        if (s9a != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new a(s9a, i, str, null), 3, null);
        }
    }

    @WorkerThread
    public final synchronized boolean n() {
        boolean z2;
        System.currentTimeMillis();
        if (!d()) {
            mzb.a("ImageClipEngine", "flushData failed: engine is not started");
            m(-2, "flushData failed: engine is not started");
            z2 = false;
        } else {
            wan wan = this.j;
            if (wan != null) {
                wan.flush();
            }
            z2 = true;
        }
        System.currentTimeMillis();
        return z2;
    }

    public final String o() {
        return "clip_data_" + this.f;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0025 A[Catch: all -> 0x002c, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:8:0x0017, B:10:0x001b, B:16:0x0025, B:17:0x0028), top: B:22:0x0001 }] */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String p() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.d()     // Catch: all -> 0x002c
            if (r0 != 0) goto L_0x0017
            java.lang.String r0 = "ImageClipEngine"
            java.lang.String r1 = "getImageModelVersion failed: engine is not started"
            com.oplus.aiunit.vision.mzb.a(r0, r1)     // Catch: all -> 0x002c
            java.lang.String r0 = "getImageModelVersion failed: engine is not started"
            r1 = -2
            r2.m(r1, r0)     // Catch: all -> 0x002c
            monitor-exit(r2)
            r2 = 0
            return r2
        L_0x0017:
            java.lang.Integer r0 = r2.o     // Catch: all -> 0x002c
            if (r0 == 0) goto L_0x0022
            java.lang.String r0 = r2.p     // Catch: all -> 0x002c
            if (r0 != 0) goto L_0x0020
            goto L_0x0022
        L_0x0020:
            r0 = 0
            goto L_0x0023
        L_0x0022:
            r0 = 1
        L_0x0023:
            if (r0 == 0) goto L_0x0028
            r2.r()     // Catch: all -> 0x002c
        L_0x0028:
            java.lang.String r0 = r2.p     // Catch: all -> 0x002c
            monitor-exit(r2)
            return r0
        L_0x002c:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ura.p():java.lang.String");
    }

    public final boolean q() {
        String[] list;
        boolean z2 = false;
        if (TextUtils.isEmpty(this.l)) {
            return false;
        }
        File file = new File(this.l, "slp_clip");
        if (!file.exists() || (list = file.list()) == null) {
            return false;
        }
        int length = list.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            File file2 = new File(list[i]);
            if (file2.exists()) {
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt__StringsJVMKt.startsWith$default(name, "data-", false, 2, null)) {
                    String name2 = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (StringsKt__StringsJVMKt.endsWith$default(name2, ".kdb", false, 2, null)) {
                        z2 = true;
                        break;
                    }
                } else {
                    continue;
                }
            }
            i++;
        }
        if (z2) {
            mzb.b("ImageClipEngine", "hasOldSDKData");
        }
        return z2;
    }

    public final void r() {
        Map map;
        String str;
        Integer num;
        String str2;
        Integer num2;
        String str3;
        String str4 = null;
        this.o = null;
        this.p = null;
        if (this.w) {
            try {
                mzb.c("ImageClipEngine", "aiunit disconnect, wait some time for oaa destroy");
                Thread.sleep(200);
            } catch (Exception unused) {
            }
        }
        gho gho = this.k;
        if (gho != null) {
            map = gho.d();
        } else {
            map = null;
        }
        mzb.b("ImageClipEngine", "aiunit disconnected:" + this.w);
        if (map == null && this.w) {
            try {
                mzb.c("ImageClipEngine", "aiunit disconnect, wait some time for oaa destroy");
                Thread.sleep(200);
            } catch (Exception unused2) {
            }
            mzb.c("ImageClipEngine", "aiunit disconnected, try again");
            x();
            gho gho2 = this.k;
            if (gho2 != null) {
                map = gho2.d();
            } else {
                map = null;
            }
        }
        if (this.x) {
            mzb.c("ImageClipEngine", "pluginHasDestroy is true");
            this.x = false;
            String str5 = this.s;
            gho gho3 = this.k;
            if (gho3 != null) {
                str3 = gho3.m();
            } else {
                str3 = null;
            }
            if (!Intrinsics.areEqual(str5, str3)) {
                mzb.c("ImageClipEngine", "model version change, need restart");
                i();
            }
        }
        this.w = false;
        if (map != null && !map.isEmpty()) {
            Intrinsics.checkNotNullParameter(map, "config");
            String str6 = (String) map.get("custom_config::image_vector_size");
            if (str6 != null) {
                num2 = Integer.valueOf(Integer.parseInt(str6));
            } else {
                num2 = null;
            }
            this.o = num2;
            Intrinsics.checkNotNullParameter(map, "config");
            this.p = (String) map.get("custom_config::image_model_version");
        }
        if (this.o == null) {
            if (this.w) {
                try {
                    mzb.c("ImageClipEngine", "aiunit disconnect, wait some time for oaa destroy");
                    Thread.sleep(200);
                } catch (Exception unused3) {
                }
            }
            gho gho4 = this.k;
            if (gho4 != null) {
                num = gho4.f();
            } else {
                num = null;
            }
            mzb.b("ImageClipEngine", "aiunit disconnected:" + this.w);
            if (num == null && this.w) {
                try {
                    mzb.c("ImageClipEngine", "aiunit disconnect, wait some time for oaa destroy");
                    Thread.sleep(200);
                } catch (Exception unused4) {
                }
                mzb.c("ImageClipEngine", "aiunit disconnected, try again");
                x();
                gho gho5 = this.k;
                if (gho5 != null) {
                    num = gho5.f();
                } else {
                    num = null;
                }
            }
            if (this.x) {
                mzb.c("ImageClipEngine", "pluginHasDestroy is true");
                this.x = false;
                String str7 = this.s;
                gho gho6 = this.k;
                if (gho6 != null) {
                    str2 = gho6.m();
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(str7, str2)) {
                    mzb.c("ImageClipEngine", "model version change, need restart");
                    i();
                }
            }
            this.w = false;
            this.o = num;
        }
        if (this.p == null) {
            if (this.w) {
                try {
                    mzb.c("ImageClipEngine", "aiunit disconnect, wait some time for oaa destroy");
                    Thread.sleep(200);
                } catch (Exception unused5) {
                }
            }
            gho gho7 = this.k;
            if (gho7 != null) {
                str = gho7.e();
            } else {
                str = null;
            }
            mzb.b("ImageClipEngine", "aiunit disconnected:" + this.w);
            if (str == null && this.w) {
                try {
                    mzb.c("ImageClipEngine", "aiunit disconnect, wait some time for oaa destroy");
                    Thread.sleep(200);
                } catch (Exception unused6) {
                }
                mzb.c("ImageClipEngine", "aiunit disconnected, try again");
                x();
                gho gho8 = this.k;
                if (gho8 != null) {
                    str = gho8.e();
                } else {
                    str = null;
                }
            }
            if (this.x) {
                mzb.c("ImageClipEngine", "pluginHasDestroy is true");
                this.x = false;
                String str8 = this.s;
                gho gho9 = this.k;
                if (gho9 != null) {
                    str4 = gho9.m();
                }
                if (!Intrinsics.areEqual(str8, str4)) {
                    mzb.c("ImageClipEngine", "model version change, need restart");
                    i();
                }
            }
            this.w = false;
            this.p = str;
        }
        mzb.b("ImageClipEngine", "image config: dim size:" + this.o + ", version:" + this.p);
    }

    public final void t() {
        Map map;
        Float f;
        Float f2;
        String str;
        String str2 = null;
        this.q = null;
        if (this.w) {
            try {
                mzb.c("ImageClipEngine", "aiunit disconnect, wait some time for oaa destroy");
                Thread.sleep(200);
            } catch (Exception unused) {
            }
        }
        gho gho = this.k;
        if (gho != null) {
            map = gho.j();
        } else {
            map = null;
        }
        mzb.b("ImageClipEngine", "aiunit disconnected:" + this.w);
        if (map == null && this.w) {
            try {
                mzb.c("ImageClipEngine", "aiunit disconnect, wait some time for oaa destroy");
                Thread.sleep(200);
            } catch (Exception unused2) {
            }
            mzb.c("ImageClipEngine", "aiunit disconnected, try again");
            x();
            gho gho2 = this.k;
            if (gho2 != null) {
                map = gho2.j();
            } else {
                map = null;
            }
        }
        if (this.x) {
            mzb.c("ImageClipEngine", "pluginHasDestroy is true");
            this.x = false;
            String str3 = this.s;
            gho gho3 = this.k;
            if (gho3 != null) {
                str = gho3.m();
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str3, str)) {
                mzb.c("ImageClipEngine", "model version change, need restart");
                i();
            }
        }
        this.w = false;
        if (map != null && !map.isEmpty()) {
            Intrinsics.checkNotNullParameter(map, "config");
            String str4 = (String) map.get("custom_config::reject_threshold");
            if (str4 != null) {
                f2 = Float.valueOf(Float.parseFloat(str4));
            } else {
                f2 = null;
            }
            this.q = f2;
        }
        if (this.q == null) {
            if (this.w) {
                try {
                    mzb.c("ImageClipEngine", "aiunit disconnect, wait some time for oaa destroy");
                    Thread.sleep(200);
                } catch (Exception unused3) {
                }
            }
            gho gho4 = this.k;
            if (gho4 != null) {
                f = gho4.k();
            } else {
                f = null;
            }
            mzb.b("ImageClipEngine", "aiunit disconnected:" + this.w);
            if (f == null && this.w) {
                try {
                    mzb.c("ImageClipEngine", "aiunit disconnect, wait some time for oaa destroy");
                    Thread.sleep(200);
                } catch (Exception unused4) {
                }
                mzb.c("ImageClipEngine", "aiunit disconnected, try again");
                x();
                gho gho5 = this.k;
                if (gho5 != null) {
                    f = gho5.k();
                } else {
                    f = null;
                }
            }
            if (this.x) {
                mzb.c("ImageClipEngine", "pluginHasDestroy is true");
                this.x = false;
                String str5 = this.s;
                gho gho6 = this.k;
                if (gho6 != null) {
                    str2 = gho6.m();
                }
                if (!Intrinsics.areEqual(str5, str2)) {
                    mzb.c("ImageClipEngine", "model version change, need restart");
                    i();
                }
            }
            this.w = false;
            this.q = f;
        }
        mzb.b("ImageClipEngine", "reject config: thr:" + this.q);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x002e A[Catch: all -> 0x0159, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0010, B:6:0x001f, B:8:0x0024, B:14:0x002e, B:15:0x0031, B:20:0x003a, B:21:0x003d, B:23:0x0047, B:28:0x0056, B:29:0x008b, B:32:0x0091, B:33:0x009b, B:35:0x00a0, B:37:0x00a8, B:39:0x00bf, B:41:0x00c3, B:42:0x00cd, B:44:0x00db, B:46:0x00e3, B:48:0x00e7, B:50:0x00f6, B:52:0x00fc, B:54:0x0102, B:55:0x010c, B:57:0x0110, B:58:0x0118, B:60:0x011c, B:62:0x0126, B:66:0x012f, B:67:0x0150, B:68:0x0154), top: B:79:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003a A[Catch: all -> 0x0159, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0010, B:6:0x001f, B:8:0x0024, B:14:0x002e, B:15:0x0031, B:20:0x003a, B:21:0x003d, B:23:0x0047, B:28:0x0056, B:29:0x008b, B:32:0x0091, B:33:0x009b, B:35:0x00a0, B:37:0x00a8, B:39:0x00bf, B:41:0x00c3, B:42:0x00cd, B:44:0x00db, B:46:0x00e3, B:48:0x00e7, B:50:0x00f6, B:52:0x00fc, B:54:0x0102, B:55:0x010c, B:57:0x0110, B:58:0x0118, B:60:0x011c, B:62:0x0126, B:66:0x012f, B:67:0x0150, B:68:0x0154), top: B:79:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0056 A[Catch: all -> 0x0159, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0010, B:6:0x001f, B:8:0x0024, B:14:0x002e, B:15:0x0031, B:20:0x003a, B:21:0x003d, B:23:0x0047, B:28:0x0056, B:29:0x008b, B:32:0x0091, B:33:0x009b, B:35:0x00a0, B:37:0x00a8, B:39:0x00bf, B:41:0x00c3, B:42:0x00cd, B:44:0x00db, B:46:0x00e3, B:48:0x00e7, B:50:0x00f6, B:52:0x00fc, B:54:0x0102, B:55:0x010c, B:57:0x0110, B:58:0x0118, B:60:0x011c, B:62:0x0126, B:66:0x012f, B:67:0x0150, B:68:0x0154), top: B:79:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x008b A[Catch: all -> 0x0159, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0010, B:6:0x001f, B:8:0x0024, B:14:0x002e, B:15:0x0031, B:20:0x003a, B:21:0x003d, B:23:0x0047, B:28:0x0056, B:29:0x008b, B:32:0x0091, B:33:0x009b, B:35:0x00a0, B:37:0x00a8, B:39:0x00bf, B:41:0x00c3, B:42:0x00cd, B:44:0x00db, B:46:0x00e3, B:48:0x00e7, B:50:0x00f6, B:52:0x00fc, B:54:0x0102, B:55:0x010c, B:57:0x0110, B:58:0x0118, B:60:0x011c, B:62:0x0126, B:66:0x012f, B:67:0x0150, B:68:0x0154), top: B:79:0x0001 }] */
    @kotlin.jvm.JvmOverloads
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean u(long r9, android.graphics.Bitmap r11, boolean r12) {
        /*
        // Method dump skipped, instructions count: 348
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ura.u(long, android.graphics.Bitmap, boolean):boolean");
    }

    public final skj v(VectorData vectorData, CompareParam compareParam) {
        Integer num;
        ArrayList arrayList = new ArrayList();
        wan wan = this.j;
        if (wan != null) {
            num = Integer.valueOf(hpa.a.a(wan, vectorData, arrayList, compareParam, 0, 24));
        } else {
            num = null;
        }
        if (num == null || num.intValue() < 0) {
            mzb.a("ImageClipEngine", "queryData failed: query failed:" + num);
            m(-7, "searchImage failed: query failed:" + num);
            return null;
        }
        long[] jArr = new long[arrayList.size()];
        float[] fArr = new float[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            QueryItemData queryItemData = (QueryItemData) arrayList.get(i);
            jArr[i] = queryItemData.id;
            fArr[i] = queryItemData.score;
        }
        int intValue = num.intValue();
        float[] fArr2 = vectorData.embeddingData;
        Intrinsics.checkNotNull(fArr2);
        return new skj(intValue, jArr, fArr, fArr2);
    }

    public final String w(String str) {
        String str2;
        BufferedReader bufferedReader;
        Context context = this.f5581a;
        String[] list = context.getAssets().list("");
        if (list != null) {
            int length = list.length;
            for (int i = 0; i < length; i++) {
                str2 = list[i];
                if (Intrinsics.areEqual(str2, str)) {
                    break;
                }
            }
        }
        str2 = null;
        if (str2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            InputStream open = context.getAssets().open(str2);
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            InputStreamReader inputStreamReader = new InputStreamReader(open, charset);
            if (inputStreamReader instanceof BufferedReader) {
                bufferedReader = (BufferedReader) inputStreamReader;
            } else {
                bufferedReader = new BufferedReader(inputStreamReader, 8192);
            }
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                    sb.append("\n");
                } else {
                    String sb2 = sb.toString();
                    CloseableKt.closeFinally(bufferedReader, null);
                    return sb2;
                }
            }
        } catch (Exception e) {
            mzb.a("ImageClipEngine", "read white_words failed" + e.getMessage());
            return null;
        }
    }

    public final void x() {
        mzb.c("ImageClipEngine", "recreateClient");
        gho gho = this.k;
        if (gho != null) {
            gho.a();
        }
        gho a2 = pgo.i.a(this.f5581a);
        this.k = a2;
        vra vra = this.y;
        Intrinsics.checkNotNullParameter(vra, "error");
        a2.c = vra;
    }

    public final void y() {
        String[] list;
        if (!TextUtils.isEmpty(this.l)) {
            File file = new File(this.l, "slp_clip");
            if (file.exists() && (list = file.list()) != null) {
                for (String str : list) {
                    File file2 = new File(str);
                    if (file2.exists()) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt__StringsJVMKt.startsWith$default(name, "data-", false, 2, null)) {
                            String name2 = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            if (StringsKt__StringsJVMKt.endsWith$default(name2, ".kdb", false, 2, null)) {
                                if (!file2.delete()) {
                                    mzb.a("ImageClipEngine", "remove old sdk data failed:" + file2.getName());
                                } else {
                                    mzb.b("ImageClipEngine", "remove old data:" + file2.getName());
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x008b A[Catch: all -> 0x0113, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0011, B:6:0x0022, B:8:0x0028, B:9:0x0031, B:12:0x0037, B:13:0x0041, B:15:0x0045, B:17:0x004b, B:19:0x0062, B:21:0x0066, B:22:0x0070, B:24:0x007e, B:27:0x0086, B:29:0x008b, B:31:0x009a, B:33:0x00a0, B:35:0x00a6, B:36:0x00b0, B:39:0x00ba, B:41:0x00c7, B:42:0x00cd, B:44:0x00d3, B:47:0x00dc, B:48:0x00e0, B:49:0x010e), top: B:58:0x0001 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ba A[Catch: all -> 0x0113, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0011, B:6:0x0022, B:8:0x0028, B:9:0x0031, B:12:0x0037, B:13:0x0041, B:15:0x0045, B:17:0x004b, B:19:0x0062, B:21:0x0066, B:22:0x0070, B:24:0x007e, B:27:0x0086, B:29:0x008b, B:31:0x009a, B:33:0x00a0, B:35:0x00a6, B:36:0x00b0, B:39:0x00ba, B:41:0x00c7, B:42:0x00cd, B:44:0x00d3, B:47:0x00dc, B:48:0x00e0, B:49:0x010e), top: B:58:0x0001 }] */
    @kotlin.jvm.JvmOverloads
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.oplus.aiunit.vision.skj z(java.lang.String r10) {
        /*
        // Method dump skipped, instructions count: 278
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ura.z(java.lang.String):com.oplus.aiunit.vision.skj");
    }
}
