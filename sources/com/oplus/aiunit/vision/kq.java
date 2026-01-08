package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformType;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AbstractVideoTransformChannel.kt */
/* loaded from: classes6.dex */
public abstract class kq extends wx1 {
    public tpa j;
    public long l;
    public long m;
    public xjn n;
    public int o;
    public int p;
    public int q;
    public final ConcurrentHashMap<String, Uri> i = new ConcurrentHashMap<>();
    public final HashMap<String, Pair<String, String>> k = MapsKt.hashMapOf(TuplesKt.to("hdr_video_key", new Pair("0", null)));
    public final e r = new e(this, Looper.getMainLooper());
    public final c s = new c(this);

    /* compiled from: AbstractVideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return TrackHelper.KEY_CANCEL;
        }
    }

    /* compiled from: AbstractVideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getType";
        }
    }

    /* compiled from: AbstractVideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class c implements eu9 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kq f6423a;

        public c(kq kqVar) {
            this.f6423a = kqVar;
        }

        @Override // com.oplus.aiunit.vision.eu9
        public final void a(int i) {
            c(i);
        }

        @Override // com.oplus.aiunit.vision.eu9
        public final void b(int i) {
            kq kqVar = this.f6423a;
            mq.b("TransformEngineListener state = ", i, kqVar.i(), 3);
            if (i == 2) {
                kq.k(kqVar, "complete", new oq(kqVar, this));
            } else if (i == 3) {
                kg8.b(kqVar.i(), 3, "onExportStatusChange, is canceled!");
                kqVar.h(-1, true);
            } else if (i == 4) {
                kqVar.h(5, false);
            }
        }

        public final void c(int i) {
            kq kqVar = this.f6423a;
            xjn xjn = kqVar.n;
            if (xjn != null) {
                int i2 = ((int) ((((float) xjn.c) / ((float) kqVar.l)) * ((float) i))) + kqVar.p;
                if (i2 >= 100) {
                    kqVar.q = 100;
                } else if (kqVar.q < i2) {
                    kqVar.q = i2;
                }
                opm opm = kqVar.g;
                if (opm != null) {
                    opm.onProgress(kqVar.q);
                }
            }
        }
    }

    /* compiled from: AbstractVideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return GalleryOpenProvider.IS_SUPPORT;
        }
    }

    /* compiled from: AbstractVideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class e extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kq f6424a;

        /* compiled from: AbstractVideoTransformChannel.kt */
        /* loaded from: classes6.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ kq this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(kq kqVar) {
                super(0);
                this.this$0 = kqVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                tpa tpa = this.this$0.j;
                if (tpa != null) {
                    tpa.clear();
                }
                kq kqVar = this.this$0;
                kqVar.o++;
                kq.f(kqVar);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(kq kqVar, Looper looper) {
            super(looper);
            this.f6424a = kqVar;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, "message");
            int i = message.what;
            kq kqVar = this.f6424a;
            switch (i) {
                case 1:
                    kg8.b(kqVar.i(), 3, "MSG_TRANSFORM_END");
                    kqVar.release();
                    Pair<String, String> pair = new Pair<>("1", null);
                    HashMap<String, Pair<String, String>> hashMap = kqVar.k;
                    hashMap.put("hdr_video_key", pair);
                    opm opm = kqVar.g;
                    if (opm != null) {
                        opm.a(hashMap, kqVar.i);
                    }
                    opm opm2 = kqVar.g;
                    if (opm2 != null) {
                        opm2.b(false);
                        return;
                    }
                    return;
                case 2:
                    kg8.b(kqVar.i(), 3, "MSG_TRANSFORM_NEXT");
                    kq.k(kqVar, "next", new a(kqVar));
                    return;
                case 3:
                    kg8.b(kqVar.i(), 3, "MSG_TRANSFORM_EXIT_WITH_LISTENER");
                    kqVar.release();
                    Pair<String, String> pair2 = new Pair<>("3", null);
                    HashMap<String, Pair<String, String>> hashMap2 = kqVar.k;
                    hashMap2.put("hdr_video_key", pair2);
                    opm opm3 = kqVar.g;
                    ConcurrentHashMap<String, Uri> concurrentHashMap = kqVar.i;
                    if (opm3 != null) {
                        opm3.a(hashMap2, concurrentHashMap);
                    }
                    concurrentHashMap.clear();
                    opm opm4 = kqVar.g;
                    if (opm4 != null) {
                        opm4.b(true);
                        return;
                    }
                    return;
                case 4:
                    kg8.b(kqVar.i(), 3, "MSG_TRANSFORM_EXIT_IS_CANCELED");
                    kqVar.release();
                    Pair<String, String> pair3 = new Pair<>("0", null);
                    HashMap<String, Pair<String, String>> hashMap3 = kqVar.k;
                    hashMap3.put("hdr_video_key", pair3);
                    opm opm5 = kqVar.g;
                    ConcurrentHashMap<String, Uri> concurrentHashMap2 = kqVar.i;
                    if (opm5 != null) {
                        opm5.a(hashMap3, concurrentHashMap2);
                    }
                    concurrentHashMap2.clear();
                    opm opm6 = kqVar.g;
                    if (opm6 != null) {
                        opm6.b(true);
                        return;
                    }
                    return;
                case 5:
                    kg8.b(kqVar.i(), 3, "MSG_TRANSFORM_EXIT");
                    kqVar.release();
                    Pair<String, String> pair4 = new Pair<>("2", null);
                    HashMap<String, Pair<String, String>> hashMap4 = kqVar.k;
                    hashMap4.put("hdr_video_key", pair4);
                    opm opm7 = kqVar.g;
                    ConcurrentHashMap<String, Uri> concurrentHashMap3 = kqVar.i;
                    if (opm7 != null) {
                        opm7.a(hashMap4, concurrentHashMap3);
                    }
                    concurrentHashMap3.clear();
                    opm opm8 = kqVar.g;
                    if (opm8 != null) {
                        opm8.onError(message.arg1);
                        return;
                    }
                    return;
                case 6:
                    Object obj = message.obj;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    kqVar.s.c(((Integer) obj).intValue());
                    kq.g(kqVar);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: AbstractVideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "release";
        }
    }

    /* compiled from: AbstractVideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ kq this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(kq kqVar) {
            super(0);
            this.this$0 = kqVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            tpa tpa = this.this$0.j;
            if (tpa != null) {
                tpa.release();
            }
            kq kqVar = this.this$0;
            kqVar.j = null;
            kqVar.r.removeCallbacksAndMessages(null);
        }
    }

    /* compiled from: AbstractVideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "start";
        }
    }

    /* compiled from: AbstractVideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ opm $callback;
        final /* synthetic */ kq this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(kq kqVar, opm opm) {
            super(0);
            this.this$0 = kqVar;
            this.$callback = opm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            boolean z;
            kq kqVar = this.this$0;
            opm opm = this.$callback;
            if (kqVar.j == null) {
                kqVar.j = kqVar.j();
            }
            tpa tpa = kqVar.j;
            if (tpa == null || tpa.e(kqVar.m, opm)) {
                z = true;
            } else {
                kg8.G(3, kqVar.i(), "checkSupportTransform, storage is not enough, exit!");
                kqVar.h(0, false);
                z = false;
            }
            if (z) {
                kq kqVar2 = this.this$0;
                kqVar2.o = 0;
                kq.f(kqVar2);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kq(Context context, t5o t5o, TransformMode transformMode) {
        super(context, t5o, null, transformMode);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t5o, "workerSession");
        Intrinsics.checkNotNullParameter(transformMode, "transformMode");
    }

    public static final void f(kq kqVar) {
        xjn xjn;
        int i2 = kqVar.o;
        ArrayList arrayList = kqVar.d;
        if (i2 < arrayList.size()) {
            Object obj = arrayList.get(kqVar.o);
            if (obj instanceof xjn) {
                xjn = (xjn) obj;
            } else {
                xjn = null;
            }
            if (xjn != null) {
                kqVar.n = xjn;
                tpa tpa = kqVar.j;
                if (tpa == null) {
                    return;
                }
                if (tpa.d(xjn.b.toString(), xjn.f12307a, xjn.f)) {
                    tpa.f(xjn.e);
                    return;
                }
                kg8.l(kqVar.i(), 3, "init videoTransformManager error!", null);
                kqVar.h(6, false);
                return;
            }
            return;
        }
        e eVar = kqVar.r;
        eVar.removeMessages(1);
        eVar.sendEmptyMessageDelayed(1, 1000);
    }

    public static final void g(kq kqVar) {
        if (kqVar.q < 100) {
            Message obtain = Message.obtain();
            obtain.what = 6;
            obtain.obj = Integer.valueOf(kqVar.q + 1);
            kqVar.r.sendMessageDelayed(obtain, 200);
        }
    }

    public static void k(kq kqVar, String str, Function0 function0) {
        kqVar.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.e(Dispatchers.INSTANCE), null, new pq(kqVar, str, function0, null, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void a(opm opm) {
        kg8.c(i(), 3, h.INSTANCE);
        this.p = 0;
        this.q = 0;
        this.g = opm;
        if (opm != null) {
            opm.onStart();
        }
        k(this, "start", new i(this, opm));
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "targetPackageName");
        kg8.c(i(), 3, d.INSTANCE);
        return false;
    }

    @Override // com.oplus.aiunit.vision.uoa
    public boolean c() {
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                jq.a("cleanHdrCache error: ", c2, "TransformCacheTool", null);
            }
        }
        if (ps7.k()) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            if (context.getExternalFilesDir("hdrshare") == null) {
                kg8.o("TransformCacheTool", "cleanHdrCache, file is null!", null);
                return false;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new jpm(null), 2, null);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void cancel() {
        kg8.c(i(), 3, a.INSTANCE);
        h(-1, true);
    }

    @Override // com.oplus.aiunit.vision.uoa
    public final void e(List<xx1> list) {
        xjn xjn;
        Intrinsics.checkNotNullParameter(list, "infoList");
        this.l = 0;
        this.m = 0;
        ArrayList arrayList = this.d;
        arrayList.clear();
        arrayList.addAll(list);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            xx1 xx1 = (xx1) it.next();
            if (xx1 instanceof xjn) {
                xjn = (xjn) xx1;
            } else {
                xjn = null;
            }
            if (xjn != null) {
                this.l += xjn.c;
                this.m += xjn.d;
            } else {
                kg8.l(i(), 3, "setDataSource. infoList is not HdrVideoTransformInfo!", null);
            }
        }
        kg8.b(i(), 3, "setDataSource. " + this.l + ", " + this.m);
    }

    @Override // com.oplus.aiunit.vision.uoa
    public TransformType getType() {
        kg8.c(i(), 3, b.INSTANCE);
        return TransformType.HDR_VIDEO;
    }

    public final void h(int i2, boolean z) {
        i77 i77 = i77.k;
        t5o t5o = this.b;
        if (Intrinsics.areEqual(t5o, i77)) {
            tpa tpa = this.j;
            if (tpa != null) {
                tpa.b();
            }
        } else {
            t5o.j(new lq(this));
        }
        e eVar = this.r;
        if (z) {
            eVar.removeMessages(4);
            eVar.sendEmptyMessage(4);
            return;
        }
        eVar.removeMessages(5);
        Message message = new Message();
        message.what = 5;
        message.arg1 = i2;
        eVar.sendMessage(message);
    }

    public abstract String i();

    public abstract tpa j();

    @Override // com.oplus.aiunit.vision.uoa
    public final void release() {
        kg8.c(i(), 3, f.INSTANCE);
        CpuFrequencyManager.a(CpuFrequencyManager.Action.STORAGE_BOOST, 1);
        k(this, "release", new g(this));
    }
}
