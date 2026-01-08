package com.oplus.gallery.framework.abilities.mediadbsync;

import android.content.Context;
import android.database.Cursor;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ConditionVariable;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.map.MapController;
import com.heytap.addon.app.OplusWhiteListManager;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.ecm;
import com.oplus.aiunit.vision.eqj;
import com.oplus.aiunit.vision.et4;
import com.oplus.aiunit.vision.goc;
import com.oplus.aiunit.vision.hoc;
import com.oplus.aiunit.vision.ijl;
import com.oplus.aiunit.vision.joc;
import com.oplus.aiunit.vision.jwb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.loc;
import com.oplus.aiunit.vision.man;
import com.oplus.aiunit.vision.mie;
import com.oplus.aiunit.vision.nj5;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.nwb;
import com.oplus.aiunit.vision.qe7;
import com.oplus.aiunit.vision.qu3;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.sae;
import com.oplus.aiunit.vision.tvi;
import com.oplus.aiunit.vision.tw1;
import com.oplus.aiunit.vision.ui7;
import com.oplus.aiunit.vision.uvi;
import com.oplus.aiunit.vision.vvi;
import com.oplus.aiunit.vision.y31;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yic;
import com.oplus.aiunit.vision.ykd;
import com.oplus.aiunit.vision.zbm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.business_lib.api.IMediaDBSyncDM;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MediaDBSyncDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/abilities/mediadbsync/MediaDBSyncDM;", "Lcom/oplus/gallery/business_lib/api/IMediaDBSyncDM;", "<init>", "()V", "mediadbsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MediaDBSyncDM implements IMediaDBSyncDM {

    /* renamed from: a  reason: collision with root package name */
    public final loc f14166a;

    public MediaDBSyncDM() {
        if (loc.p == null) {
            synchronized (loc.class) {
                if (loc.p == null) {
                    loc.p = new loc(zt4.f13129a);
                }
            }
        }
        this.f14166a = loc.p;
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void a(String str) {
        Intrinsics.checkNotNullParameter("GalleryScan.MediaScanner", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        goc.c("sync_info", new Function1(str) { // from class: com.oplus.aiunit.vision.doc

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f3363a = "GalleryScan.MediaScanner";
            public final /* synthetic */ String b;

            {
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SingleTrack singleTrack = (SingleTrack) obj;
                singleTrack.putProperty(TriggerEvent.NOTIFICATION_TAG, this.f3363a);
                singleTrack.putProperty("detail", this.b);
                return null;
            }
        });
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void b(y31 y31) {
        Intrinsics.checkNotNullParameter(y31, "allowDoMediaSyncSupplier");
        if (loc.p == null) {
            synchronized (loc.class) {
                if (loc.p == null) {
                    loc.p = new loc(zt4.f13129a);
                }
            }
        }
        loc.p.g = y31;
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void c(Uri[] uriArr) {
        Intrinsics.checkNotNullParameter(uriArr, "uris");
        this.f14166a.e(uriArr);
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void d() {
        ykd.b().d = null;
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void e(long j, long j2, long j3, String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        String str2 = man.f7100a;
        if (bi8.f2380a && j > 0 && !TextUtils.isEmpty(str)) {
            BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2(j, j3, j2, str) { // from class: com.oplus.aiunit.vision.lan

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ long f6687a;
                public final /* synthetic */ long b;
                public final /* synthetic */ String c;
                public final /* synthetic */ long d;

                {
                    this.f6687a = r1;
                    this.b = r3;
                    this.c = r7;
                    this.d = r5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    long j4 = this.f6687a;
                    long j5 = this.b;
                    String str3 = this.c;
                    long j6 = this.d;
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        hte hte = new hte(2, j4);
                        hte.g = j5;
                        hte.f = j5;
                        man.h(str3, j6, j5, new ExifInterface(str3), hte);
                        ebi.a aVar = new ebi.a();
                        aVar.f6623a = 3;
                        aVar.b = 0;
                        aVar.f = new String[]{"datetaken"};
                        aVar.g = "_id = " + j4;
                        aVar.m = new t0c("datetaken");
                        Long l = (Long) aVar.b().a();
                        StringBuilder sb = new StringBuilder("debugImageDatetaken, parseDetail:");
                        sb.append(hte);
                        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                        sb.append(uam.j(hte.d));
                        sb.append(", datetakenInMediaProvider:");
                        sb.append(l);
                        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                        sb.append(uam.j(l.longValue()));
                        sb.append(", cost = ");
                        kg8 kg8 = kg8.f6299a;
                        sb.append(System.currentTimeMillis() - currentTimeMillis);
                        sb.append(" ms");
                        kg8.d("ValueCheckUtils", sb.toString());
                        return null;
                    } catch (Exception e) {
                        kg8.o("ValueCheckUtils", "debugImageDatetaken fail:", e);
                        return null;
                    }
                }
            });
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void f(qwb qwb, ecm ecm) {
        Intrinsics.checkNotNullParameter(qwb, MapController.ITEM_LAYER_TAG);
        Intrinsics.checkNotNullParameter(ecm, Constants.METHOD_CALLBACK);
        jwb jwb = jwb.c;
        nwb nwb = new nwb(jwb.b, qwb, new yic(ecm));
        zbm zbm = jwb.f6073a;
        if (zbm.b.contains(Long.valueOf(nwb.b()))) {
            kg8.e("TimelineLocalMediaThreadPool", "submit, contains work, return. date: " + nwb.b(), null);
            return;
        }
        zbm.f12924a.execute(new zbm.b(nwb, nwb));
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void g() {
        ktl ktl = this.f14166a.h;
        synchronized (ktl.h) {
            if (ktl.l) {
                kg8.e("TaskDispatcher", Action.LIFE_CIRCLE_VALUE_RESUME, null);
                ktl.l = false;
                ktl.c(nj5.b(3, null));
                ktl.h.notify();
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void h(qu3 qu3) {
        Intrinsics.checkNotNullParameter(qu3, Constants.METHOD_CALLBACK);
        ykd.b().d = new ui7(qu3);
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void i() {
        loc loc = this.f14166a;
        synchronized (loc) {
            if (!loc.m && loc.n) {
                kg8.e("MediaSyncManager", "enableAutoSync", null);
                nt ntVar = nt.f7752a;
                nt.a(loc.c);
                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                loc.a aVar = loc.b;
                Context context = loc.i;
                et4.a(context, uri, true, aVar);
                et4.a(context, MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, aVar);
                loc.h();
                loc.m = true;
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void j(sae sae) {
        Intrinsics.checkNotNullParameter(sae, "listener");
        this.f14166a.h.a(sae);
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final boolean k() {
        Boolean bool;
        qe7.f8943a.getClass();
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            boolean z = false;
            aVar.f6623a = 0;
            aVar.b = 32;
            aVar.f = new String[]{" 1 "};
            aVar.g = qe7.b;
            aVar.l = " 1 ";
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Cursor cursor2 = cursor;
                if (cursor2.getCount() == 0) {
                    z = true;
                }
                CloseableKt.closeFinally(cursor2, null);
            } else {
                kg8.b.k("mediadbsyncability", "ExpandParseManager", 3, "isExpandDataParseFinished, cursor is null", null);
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(bool);
        if (r5 != null) {
            kg8.b.k("mediadbsyncability", "ExpandParseManager", 3, "isExpandDataParseFinished, failed! error = ", r5);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void l() {
        ykd b = ykd.b();
        kg8.A("NomediaScanner", "startNomediaCheckTask, done count is " + b.c);
        if (b.f12587a == null) {
            b.f12587a = new Handler(de3.a("Nomedia").getLooper());
            b.b = new ijl(b, 1);
        }
        b.f12587a.removeCallbacks(b.b);
        b.f12587a.post(b.b);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: long[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void m(long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "ids");
        loc loc = this.f14166a;
        loc.getClass();
        kg8.c("MediaSyncManager", 3, new hoc(jArr, 0));
        if (jArr.length > 0) {
            loc.d(nj5.b(0, jArr));
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void n(sae sae) {
        Intrinsics.checkNotNullParameter(sae, "listener");
        ktl ktl = this.f14166a.h;
        if (sae == null) {
            ktl.getClass();
            kg8.K("TaskDispatcher", "removeMediaSyncListener listener is null!", null);
        } else if (!ktl.d.isEmpty()) {
            synchronized (ktl.d) {
                ktl.d.remove(sae);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void o() {
        ktl ktl = this.f14166a.h;
        synchronized (ktl.h) {
            if (!ktl.l) {
                kg8.e("TaskDispatcher", Action.LIFE_CIRCLE_VALUE_PAUSE, null);
                ktl.l = true;
                synchronized (ktl.i) {
                    tw1 tw1 = ktl.m;
                    if (tw1 != null) {
                        tw1.d = true;
                        while (ktl.m != null) {
                            try {
                                ktl.n = true;
                                kg8.e("TaskDispatcher", "pause wait...", null);
                                ktl.i.wait();
                            } catch (Exception e) {
                                kg8.K("TaskDispatcher", "pause error:", e);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final List<String> p(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "filePaths");
        loc loc = this.f14166a;
        if (!loc.g()) {
            return Collections.emptyList();
        }
        d3c.a(new StringBuilder("executeFilePathSync: size = "), strArr.length, "MediaSyncManager", null);
        if (strArr.length == 0) {
            return Collections.emptyList();
        }
        kg8.e("MediaSyncManager", "addStageProtect", null);
        Context context = loc.i;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = LazyKt.lazy(new mie(context));
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        ((OplusWhiteListManager) lazy.getValue()).addStageProtectInfo(packageName, 180000);
        HashMap hashMap = new HashMap();
        ConditionVariable conditionVariable = new ConditionVariable();
        MediaStoreScannerHelper.d(context, strArr, new joc(hashMap, conditionVariable));
        conditionVariable.block(180000);
        loc.e((Uri[]) hashMap.values().toArray(new Uri[0]));
        kg8.e("MediaSyncManager", "removeStageProtect", null);
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy2 = LazyKt.lazy(new mie(context));
        String packageName2 = context.getPackageName();
        Intrinsics.checkNotNullParameter(packageName2, "packageName");
        ((OplusWhiteListManager) lazy2.getValue()).removeStageProtectInfo(packageName2);
        hashMap.keySet().removeIf(new eqj(hashMap, 1));
        return new ArrayList(hashMap.keySet());
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void q() {
        qe7.f8943a.getClass();
        qe7.e();
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final ArrayList<String> r() {
        return (ArrayList) ykd.e.clone();
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void s(String str) {
        Intrinsics.checkNotNullParameter("FastCaptureHelper", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void t() {
        jwb jwb = jwb.c;
        StringBuilder sb = new StringBuilder("clearAllTask size:");
        zbm zbm = jwb.f6073a;
        LinkedBlockingDeque linkedBlockingDeque = zbm.c;
        sb.append(linkedBlockingDeque.size());
        kg8.e("TimelineLocalMediaThreadPool", sb.toString(), null);
        linkedBlockingDeque.clear();
        zbm.b.clear();
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void u() {
        AtomicInteger atomicInteger = uvi.f10997a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(tvi.f10550a, null, null, new vvi(null), 3, null);
    }

    @Override // com.oplus.gallery.business_lib.api.IMediaDBSyncDM
    public final void v() {
        loc loc = this.f14166a;
        loc.getClass();
        loc.c(nj5.b(1, null));
    }
}
