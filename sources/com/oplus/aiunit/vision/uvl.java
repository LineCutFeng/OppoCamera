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
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

@SourceDebugExtension({"SMAP\nTextEmbeddingEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextEmbeddingEngine.kt\ncom/ai/slp/engine/TextEmbeddingEngine\n+ 2 TimeUtils.kt\ncom/ai/slp/utils/TimeUtils\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1175:1\n910#1,35:1199\n910#1,35:1241\n910#1,35:1285\n910#1,35:1327\n910#1,35:1396\n910#1,35:1431\n910#1,35:1466\n910#1,35:1501\n910#1,35:1536\n910#1,35:1571\n19#2,7:1176\n19#2,7:1183\n19#2,7:1190\n19#2,2:1197\n21#2,5:1234\n19#2,2:1239\n21#2,5:1276\n19#2,2:1281\n21#2,5:1320\n19#2,2:1325\n21#2,5:1362\n19#2,7:1367\n19#2,7:1374\n19#2,7:1381\n19#2,7:1388\n215#3,2:1283\n1#4:1395\n*S KotlinDebug\n*F\n+ 1 TextEmbeddingEngine.kt\ncom/ai/slp/engine/TextEmbeddingEngine\n*L\n287#1:1199,35\n336#1:1241,35\n379#1:1285,35\n534#1:1327,35\n1053#1:1396,35\n1059#1:1431,35\n1065#1:1466,35\n1071#1:1501,35\n1077#1:1536,35\n1083#1:1571,35\n169#1:1176,7\n199#1:1183,7\n233#1:1190,7\n273#1:1197,2\n273#1:1234,5\n324#1:1239,2\n324#1:1276,5\n361#1:1281,2\n361#1:1320,5\n501#1:1325,2\n501#1:1362,5\n581#1:1367,7\n712#1:1374,7\n750#1:1381,7\n759#1:1388,7\n374#1:1283,2\n*E\n"})
/* loaded from: classes.dex */
public final class uvl extends ip1 implements CoroutineScope {
    @JvmField
    public static final ate A = new ate(null);
    @JvmField
    public static final ate B = new ate(Float.valueOf(-1.0f));
    public static final ate C = new ate(null);
    public final String f;
    public final int g;
    public wan l;
    public mgd m;
    public String n;
    public Float p;
    public Float q;
    public Float r;
    public String s;
    public Integer t;
    public CompareParam u;
    public CompareParam v;
    public volatile boolean w;
    public volatile boolean x;
    public final boolean h = false;
    public final /* synthetic */ CoroutineScope i = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
    public final j5o j = new j5o();
    public final j5o k = new j5o();
    public float o = -1.0f;
    public final vvl y = new vvl(this);
    public final Lazy z = LazyKt.lazy(new wvl(this));

    @DebugMetadata(c = "com.ai.slp.engine.TextEmbeddingEngine$error$1$1", f = "TextEmbeddingEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uvl(Context context, String str, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.f = str;
        this.g = i;
    }

    public static boolean t(uvl uvl, long j, String str) {
        boolean z;
        ae8 ae8;
        String str2;
        List a2;
        List a3;
        synchronized (uvl) {
            Intrinsics.checkNotNullParameter(str, "text");
            System.currentTimeMillis();
            z = false;
            if (!uvl.d()) {
                mzb.a(uvl.p(), "processText failed: engine is not started");
                uvl.m(-2, "processText failed: engine is not started");
            } else {
                if (uvl.w) {
                    try {
                        mzb.c(uvl.p(), "aiunit disconnect, wait some time for oaa destroy");
                        Thread.sleep(150);
                    } catch (Exception unused) {
                    }
                }
                mgd mgd = uvl.m;
                Integer num = null;
                if (mgd == null || (a3 = mgd.a(mgd, CollectionsKt.listOf(str), false, uvl.g)) == null) {
                    ae8 = null;
                } else {
                    ae8 = (ae8) CollectionsKt.firstOrNull((List<? extends Object>) a3);
                }
                if (uvl.w) {
                    mzb.c(uvl.p(), "aiunit disconnected:" + uvl.w);
                }
                if (ae8 == null && uvl.w) {
                    try {
                        mzb.c(uvl.p(), "aiunit disconnect, wait some time for oaa destroy");
                        Thread.sleep(150);
                    } catch (Exception unused2) {
                    }
                    mzb.c(uvl.p(), "aiunit disconnected, try again");
                    uvl.w();
                    mgd mgd2 = uvl.m;
                    if (mgd2 == null || (a2 = mgd.a(mgd2, CollectionsKt.listOf(str), false, uvl.g)) == null) {
                        ae8 = null;
                    } else {
                        ae8 = (ae8) CollectionsKt.firstOrNull((List<? extends Object>) a2);
                    }
                }
                if (uvl.x) {
                    mzb.c(uvl.p(), "pluginHasDestroy is true");
                    uvl.x = false;
                    String str3 = uvl.s;
                    mgd mgd3 = uvl.m;
                    if (mgd3 != null) {
                        str2 = mgd3.f();
                    } else {
                        str2 = null;
                    }
                    if (!Intrinsics.areEqual(str3, str2)) {
                        mzb.c(uvl.p(), "model version change, need restart");
                        uvl.i();
                    }
                }
                uvl.w = false;
                if (ae8 == null) {
                    mzb.a(uvl.p(), "processText failed: embedding failed, data is null");
                } else {
                    VectorData vectorData = new VectorData(j, ae8.f1895a, ae8.b);
                    wan wan = uvl.l;
                    if (wan != null) {
                        num = Integer.valueOf(wan.Y2(j, vectorData));
                    }
                    if (num != null && num.intValue() > 0) {
                        z = true;
                    }
                    mzb.a(uvl.p(), "processText failed: insert failed:" + num);
                    uvl.m(-5, "processText failed: insert failed:" + num);
                }
            }
            System.currentTimeMillis();
        }
        return z;
    }

    public final boolean A(String str) {
        String a2;
        boolean d = this.k.d(str);
        String p = p();
        mzb.b(p, "white_word -> " + d);
        if (d || (a2 = this.j.a(str)) == null) {
            return true;
        }
        mzb.a(p(), "Text Include Sensitive words -> ".concat(a2));
        return false;
    }

    @Override // com.oplus.aiunit.vision.ip1
    public final void e() {
        System.currentTimeMillis();
        wan wan = this.l;
        if (wan != null) {
            wan.close();
        }
        mgd mgd = this.m;
        if (mgd != null) {
            mgd.c();
        }
        this.j.f5763a.f5764a.f5765a.clear();
        this.k.f5763a.f5764a.f5765a.clear();
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        Unit unit = Unit.INSTANCE;
        System.currentTimeMillis();
    }

    /* JADX WARNING: Removed duplicated region for block: B:116:0x02cf  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0361  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x03f3  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x0485  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x0515  */
    /* JADX WARNING: Removed duplicated region for block: B:293:0x066d  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x067a  */
    /* JADX WARNING: Removed duplicated region for block: B:302:0x068d  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0176  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01c7  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01d0  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01e2  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01eb  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01fb  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0214  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x021d  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x023d  */
    @Override // com.oplus.aiunit.vision.ip1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f() {
        /*
        // Method dump skipped, instructions count: 1895
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uvl.f():boolean");
    }

    @Override // com.oplus.aiunit.vision.ip1
    public final void g() {
        System.currentTimeMillis();
        wan wan = this.l;
        if (wan != null) {
            wan.flush();
        }
        wan wan2 = this.l;
        if (wan2 != null) {
            wan2.close();
        }
        mgd mgd = this.m;
        if (mgd != null) {
            mgd.c();
        }
        this.s = null;
        this.t = null;
        this.r = null;
        this.q = null;
        this.p = null;
        this.u = null;
        Unit unit = Unit.INSTANCE;
        System.currentTimeMillis();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.i.getCoroutineContext();
    }

    public final void m(int i, String str) {
        s9a s9a = this.b;
        if (s9a != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, null, null, new a(s9a, i, str, null), 3, null);
        }
    }

    @WorkerThread
    public final synchronized boolean n() {
        boolean z;
        System.currentTimeMillis();
        if (!d()) {
            mzb.a(p(), "flushData failed: engine is not started");
            m(-2, "flushData failed: engine is not started");
            z = false;
        } else {
            wan wan = this.l;
            if (wan != null) {
                wan.flush();
            }
            z = true;
        }
        System.currentTimeMillis();
        return z;
    }

    public final String o() {
        return "embedding_data_" + this.f;
    }

    public final String p() {
        return (String) this.z.getValue();
    }

    @WorkerThread
    public final synchronized String q() {
        if (!d()) {
            mzb.a(p(), "getModelVersion failed: engine is not started");
            m(-2, "getModelVersion failed: engine is not started");
            return null;
        }
        return this.s;
    }

    public final boolean r() {
        String[] list;
        if (TextUtils.isEmpty(this.n)) {
            return false;
        }
        File file = new File(this.n, "slp_ocr");
        if (!file.exists() || (list = file.list()) == null) {
            return false;
        }
        boolean z = false;
        for (String str : list) {
            File file2 = new File(str);
            if (file2.exists()) {
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt__StringsJVMKt.startsWith$default(name, "ocr_text_data", false, 2, null)) {
                    z = true;
                }
            }
        }
        if (z) {
            mzb.b(p(), "hasOldModelData");
        }
        return z;
    }

    public final skj u(VectorData vectorData, CompareParam compareParam) {
        Integer num;
        ArrayList arrayList = new ArrayList();
        wan wan = this.l;
        if (wan != null) {
            num = Integer.valueOf(hpa.a.a(wan, vectorData, arrayList, compareParam, 2000, 8));
        } else {
            num = null;
        }
        if (num == null || num.intValue() < 0) {
            mzb.a(p(), "queryData failed: query failed:" + num);
            m(-7, "queryData failed: query failed:" + num);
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

    public final String v(String str) {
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
            mzb.a(p(), "read white_words failed" + e.getMessage());
            return null;
        }
    }

    public final void w() {
        mzb.c(p(), "recreateClient");
        mgd mgd = this.m;
        if (mgd != null) {
            mgd.c();
        }
        mgd a2 = kgb.d.a(this.f5581a);
        this.m = a2;
        vvl vvl = this.y;
        Intrinsics.checkNotNullParameter(vvl, "error");
        a2.b = vvl;
    }

    public final void x() {
        String[] list;
        if (!TextUtils.isEmpty(this.n)) {
            File file = new File(this.n, "slp_ocr");
            if (file.exists() && (list = file.list()) != null) {
                for (String str : list) {
                    File file2 = new File(str);
                    if (file2.exists()) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt__StringsJVMKt.startsWith$default(name, "ocr_text_data", false, 2, null)) {
                            if (!file2.delete()) {
                                mzb.a(p(), "remove old sdk data failed:" + file2.getName());
                            } else {
                                mzb.b(p(), "remove old data:" + file2.getName());
                            }
                        }
                    }
                }
            }
        }
    }

    @WorkerThread
    public final synchronized skj y(String str) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(str, "text");
        if (!d()) {
            mzb.a(p(), "searchByText failed: engine is not started");
            m(-2, "searchByText failed: engine is not started");
            return null;
        }
        CompareParam compareParam = this.u;
        if (compareParam != null) {
            f = compareParam.embeddingWeight;
        } else {
            f = 1.0f;
        }
        if (compareParam != null) {
            f2 = compareParam.sparseWeight;
        } else {
            f2 = 0.0f;
        }
        return z(str, new CompareParam(f, f2, 0.0f));
    }

    @WorkerThread
    public final synchronized skj z(String str, CompareParam compareParam) {
        skj skj;
        ae8 ae8;
        String str2;
        List a2;
        List a3;
        CompareParam compareParam2;
        Intrinsics.checkNotNullParameter(str, "text");
        System.currentTimeMillis();
        skj = null;
        if (!d()) {
            mzb.a(p(), "searchByText failed: engine is not started");
            m(-2, "searchByText failed: engine is not started");
        } else {
            if (compareParam == null) {
                compareParam = this.v;
                if (compareParam == null) {
                    float f = this.o;
                    float f2 = 0.0f;
                    float f3 = 1.0f;
                    if (f == -1.0f) {
                        compareParam = this.u;
                        if (compareParam == null) {
                            Float f4 = this.p;
                            if (f4 != null) {
                                compareParam2 = new CompareParam(1.0f, 0.0f, f4.floatValue());
                            } else {
                                compareParam = null;
                            }
                        }
                    } else {
                        CompareParam compareParam3 = this.u;
                        if (compareParam3 != null) {
                            f3 = compareParam3.embeddingWeight;
                        }
                        if (compareParam3 != null) {
                            f2 = compareParam3.sparseWeight;
                        }
                        compareParam2 = new CompareParam(f3, f2, f);
                    }
                    compareParam = compareParam2;
                }
                Intrinsics.checkNotNull(compareParam);
            }
            if (compareParam == null) {
                mzb.a(p(), "searchByText failed: cant get threshold");
                m(-8, "searchByText failed: cant get threshold");
            } else {
                mzb.b(p(), "search text compareParam:" + compareParam);
                if (!A(str)) {
                    m(-6, "searchByText failed: has sensitive");
                } else {
                    if (this.w) {
                        try {
                            mzb.c(p(), "aiunit disconnect, wait some time for oaa destroy");
                            Thread.sleep(150);
                        } catch (Exception unused) {
                        }
                    }
                    mgd mgd = this.m;
                    if (mgd == null || (a3 = mgd.a(mgd, CollectionsKt.listOf(str), true, this.g)) == null) {
                        ae8 = null;
                    } else {
                        ae8 = (ae8) CollectionsKt.firstOrNull((List<? extends Object>) a3);
                    }
                    if (this.w) {
                        mzb.c(p(), "aiunit disconnected:" + this.w);
                    }
                    if (ae8 == null && this.w) {
                        try {
                            mzb.c(p(), "aiunit disconnect, wait some time for oaa destroy");
                            Thread.sleep(150);
                        } catch (Exception unused2) {
                        }
                        mzb.c(p(), "aiunit disconnected, try again");
                        w();
                        mgd mgd2 = this.m;
                        if (mgd2 == null || (a2 = mgd.a(mgd2, CollectionsKt.listOf(str), true, this.g)) == null) {
                            ae8 = null;
                        } else {
                            ae8 = (ae8) CollectionsKt.firstOrNull((List<? extends Object>) a2);
                        }
                    }
                    if (this.x) {
                        mzb.c(p(), "pluginHasDestroy is true");
                        this.x = false;
                        String str3 = this.s;
                        mgd mgd3 = this.m;
                        if (mgd3 != null) {
                            str2 = mgd3.f();
                        } else {
                            str2 = null;
                        }
                        if (!Intrinsics.areEqual(str3, str2)) {
                            mzb.c(p(), "model version change, need restart");
                            i();
                        }
                    }
                    this.w = false;
                    if (ae8 == null) {
                        mzb.a(p(), "searchByText failed: embedding failed");
                    } else {
                        skj = u(new VectorData(0, ae8.f1895a, ae8.b), compareParam);
                    }
                }
            }
        }
        System.currentTimeMillis();
        return skj;
    }
}
