package com.oplus.gallery.business_lib.timeline.view;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.bc3;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.r67;
import com.oplus.aiunit.vision.tt3;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudSyncStateHelper.kt */
@SourceDebugExtension({"SMAP\nCloudSyncStateHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncStateHelper.kt\ncom/oplus/gallery/business_lib/timeline/view/CloudSyncStateHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n1855#2,2:201\n*S KotlinDebug\n*F\n+ 1 CloudSyncStateHelper.kt\ncom/oplus/gallery/business_lib/timeline/view/CloudSyncStateHelper\n*L\n102#1:201,2\n*E\n"})
/* loaded from: classes8.dex */
public final class a {
    public static final Lazy<HandlerThread> f = LazyKt.lazy(c.INSTANCE);
    public static final Lazy<Handler> g = LazyKt.lazy(b.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Context f13670a;
    public final int b;
    public final CopyOnWriteArrayList<e> c = new CopyOnWriteArrayList<>();
    public SyncStateInfo d = new r67();
    public final Lazy e = LazyKt.lazy(new c(this));

    /* compiled from: CloudSyncStateHelper.kt */
    /* renamed from: com.oplus.gallery.business_lib.timeline.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public final class HandlerC0683a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a f13671a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public HandlerC0683a(a aVar, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.f13671a = aVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:37:0x00b3  */
        @Override // android.os.Handler
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void handleMessage(android.os.Message r9) {
            /*
            // Method dump skipped, instructions count: 234
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.view.a.HandlerC0683a.handleMessage(android.os.Message):void");
        }
    }

    /* compiled from: CloudSyncStateHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Handler> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(a.f.getValue().getLooper());
        }
    }

    /* compiled from: CloudSyncStateHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<HandlerThread> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerThread invoke() {
            return de3.a("time_line_sync_status");
        }
    }

    /* compiled from: CloudSyncStateHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d {
        public static void a(SyncStateInfo.b bVar, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bVar, TrackHelper.KEY_ACTION_NAME);
            if (bc3.a()) {
                a.g.getValue().postDelayed(new tt3(new b(bVar, context), 0), 10);
            }
        }
    }

    /* compiled from: CloudSyncStateHelper.kt */
    /* loaded from: classes8.dex */
    public static abstract class e {

        /* renamed from: a  reason: collision with root package name */
        public volatile boolean f13672a;

        public abstract void a(SyncStateInfo syncStateInfo);
    }

    static {
        new d();
    }

    public a(FragmentActivity fragmentActivity, int i) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        this.f13670a = fragmentActivity;
        this.b = i;
    }

    public final void a(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "stateChangeListener");
        CopyOnWriteArrayList<e> copyOnWriteArrayList = this.c;
        if (!copyOnWriteArrayList.contains(eVar)) {
            copyOnWriteArrayList.add(eVar);
        }
        d(eVar);
    }

    public final HandlerC0683a b() {
        return (HandlerC0683a) this.e.getValue();
    }

    public final void c(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "stateChangeListener");
        CopyOnWriteArrayList<e> copyOnWriteArrayList = this.c;
        copyOnWriteArrayList.remove(eVar);
        SyncStateInfo.f.getValue().clear();
        if (copyOnWriteArrayList.isEmpty()) {
            b().removeMessages(1);
        }
    }

    public final void d(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "stateChangeListener");
        if (!this.c.contains(eVar)) {
            return;
        }
        if (!eVar.f13672a) {
            eVar.f13672a = true;
            b().removeMessages(1);
            b().sendEmptyMessage(1);
        } else if (!b().hasMessages(1)) {
            b().sendEmptyMessage(1);
        }
    }
}
