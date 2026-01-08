package com.oplus.gallery.framework.abilities.download;

import android.content.Context;
import com.oplus.aiunit.vision.a2a;
import com.oplus.aiunit.vision.b3d;
import com.oplus.aiunit.vision.bx2;
import com.oplus.aiunit.vision.c5i;
import com.oplus.aiunit.vision.did;
import com.oplus.aiunit.vision.fl;
import com.oplus.aiunit.vision.gid;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.it5;
import com.oplus.aiunit.vision.jq;
import com.oplus.aiunit.vision.jt5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lom;
import com.oplus.aiunit.vision.pyi;
import com.oplus.aiunit.vision.rn;
import com.oplus.aiunit.vision.x41;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.yt5;
import com.oplus.aiunit.vision.z1a;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest;
import com.oplus.gallery.framework.abilities.download.networkrequest.d;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: DownloadAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class a extends fl implements IDownloadAbility {
    public final a b = this;
    public h7a c;

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.c = (h7a) ((AppAbilityBrokerImpl) z1a).c(h7a.class);
    }

    @Override // com.oplus.gallery.framework.abilities.download.IDownloadAbility
    public final c5i N0(b3d b3d, rn.a aVar) {
        Intrinsics.checkNotNullParameter(b3d, "template");
        jt5.f6040a.getClass();
        Intrinsics.checkNotNullParameter(b3d, "template");
        if (aVar != null) {
            b3d.getClass();
            Intrinsics.checkNotNullParameter(aVar, "loadingListener");
            b3d.b.add(aVar);
        }
        return b3d.d();
    }

    @Override // com.oplus.gallery.framework.abilities.download.IDownloadAbility
    public final void Q5(int i) {
        synchronized (jt5.f6040a) {
            StringBuilder sb = new StringBuilder("cancel, id=");
            sb.append(i);
            sb.append(" runningMap=");
            LinkedHashMap linkedHashMap = jt5.c;
            sb.append(linkedHashMap);
            sb.append(", waitMap=");
            LinkedHashMap linkedHashMap2 = jt5.d;
            sb.append(linkedHashMap2);
            kg8.e("DownloadManager", sb.toString(), null);
            if (linkedHashMap.containsKey(Integer.valueOf(i))) {
                yt5 yt5 = (yt5) linkedHashMap.get(Integer.valueOf(i));
                kg8.e("DownloadManager", "cancel, runningMap contain, task=" + yt5, null);
                if (yt5 != null) {
                    kg8.e("DownloadTask", TrackHelper.KEY_CANCEL, null);
                    yt5.d.a();
                }
                return;
            }
            if (linkedHashMap2.containsKey(Integer.valueOf(i))) {
                kg8.e("DownloadManager", "cancel, waitMap contain, task=" + ((yt5) linkedHashMap2.get(Integer.valueOf(i))), null);
                yt5 yt52 = (yt5) linkedHashMap2.remove(Integer.valueOf(i));
                if (yt52 != null) {
                    yt5 yt53 = (yt5) jt5.e.remove(yt52.d.b());
                }
            }
        }
    }

    @Override // com.oplus.gallery.framework.abilities.download.IDownloadAbility
    public final boolean T2() {
        boolean z;
        synchronized (jt5.f6040a) {
            if (jt5.c.isEmpty()) {
                if (jt5.d.isEmpty()) {
                    z = true;
                }
            }
            z = false;
        }
        return z;
    }

    @Override // com.oplus.gallery.framework.abilities.download.IDownloadAbility
    public final String Y(Context context, x41 x41, NetworkRequest networkRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkRequest, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(x41, "appResultCallback");
        did.f3289a.getClass();
        return did.b(context, x41, networkRequest);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.aiunit.vision.pyi, T] */
    /* JADX WARN: Type inference failed for: r8v10, types: [com.oplus.aiunit.vision.pyi, T] */
    /* JADX WARN: Type inference failed for: r8v11, types: [com.oplus.aiunit.vision.pyi, T] */
    @Override // com.oplus.gallery.framework.abilities.download.IDownloadAbility
    public final pyi b5(Context context, d dVar) {
        Object obj;
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, SearchProtocol.ARG_REQUEST);
        did.f3289a.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, SearchProtocol.ARG_REQUEST);
        kg8.e("NetworkExecutor", "execute, request=" + dVar, null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            Result.Companion companion = Result.Companion;
            lom trafficStrategy = dVar.getTrafficStrategy();
            if (trafficStrategy == null) {
                objectRef.element = did.a(dVar);
            } else if (!trafficStrategy.b()) {
                objectRef.element = did.c(context, dVar);
            } else {
                objectRef.element = did.a(dVar);
                bx2<T> callbackConvert = dVar.getCallbackConvert();
                if (callbackConvert != 0) {
                    callbackConvert.a((pyi) objectRef.element, new did.a(null, new gid(dVar, objectRef, trafficStrategy, context)));
                }
            }
            obj = Result.m99constructorimpl((pyi) objectRef.element);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            jq.a("execute, failed! error=", r8, "NetworkExecutor", null);
        }
        StringBuilder sb = new StringBuilder("execute, responseBean.code=");
        pyi pyi = (pyi) objectRef.element;
        if (pyi != null) {
            num = Integer.valueOf(pyi.a());
        } else {
            num = null;
        }
        yn.c(sb, num, "NetworkExecutor", null);
        return (pyi) objectRef.element;
    }

    @Override // com.oplus.gallery.framework.abilities.download.IDownloadAbility
    public final boolean c2(int i) {
        jt5.f6040a.getClass();
        if (jt5.c(i) != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.download.IDownloadAbility
    public final Integer j4(IDownloadAbility.Priority priority, rn.a aVar, rn rnVar, boolean z) {
        Intrinsics.checkNotNullParameter(rnVar, "template");
        Intrinsics.checkNotNullParameter(priority, IMediaFormat.KEY_PRIORITY);
        return jt5.f6040a.a(priority, aVar, rnVar, z);
    }

    @Override // com.oplus.gallery.framework.abilities.download.IDownloadAbility
    public final void l7(int i, rn.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "loadingListener");
        synchronized (jt5.f6040a) {
            Intrinsics.checkNotNullParameter(aVar, "loadingListener");
            kg8.e("DownloadManager", "removeLoadingListener, downloadTaskId=" + i + " runningMap=" + jt5.c + ", waitMap=" + jt5.d, null);
            jt5.b(i, new it5(aVar));
        }
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
