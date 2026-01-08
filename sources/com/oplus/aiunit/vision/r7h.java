package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickerPrivacyErasureHelper.kt */
@SourceDebugExtension({"SMAP\nPickerPrivacyErasureHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerPrivacyErasureHelper.kt\ncom/oplus/gallery/openabilitypage/photopicker/securityshare/PickerPrivacyErasureHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n1#2:306\n*E\n"})
/* loaded from: classes9.dex */
public final class r7h implements qoj {
    public static final a n = new a();
    public static volatile r7h o;

    /* renamed from: a  reason: collision with root package name */
    public t5o f9311a;
    public String b;
    public List<fue> c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public poj h;
    public xoj i;
    public final LinkedHashMap j = new LinkedHashMap();
    public final LinkedHashMap k = new LinkedHashMap();
    public final Lazy l = LazyKt.lazy(new d(this));
    public c m;

    /* compiled from: PickerPrivacyErasureHelper.kt */
    @SourceDebugExtension({"SMAP\nPickerPrivacyErasureHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerPrivacyErasureHelper.kt\ncom/oplus/gallery/openabilitypage/photopicker/securityshare/PickerPrivacyErasureHelper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n1#2:306\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {
    }

    /* compiled from: PickerPrivacyErasureHelper.kt */
    @SourceDebugExtension({"SMAP\nPickerPrivacyErasureHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickerPrivacyErasureHelper.kt\ncom/oplus/gallery/openabilitypage/photopicker/securityshare/PickerPrivacyErasureHelper$MainThreadHandler\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,305:1\n215#2,2:306\n*S KotlinDebug\n*F\n+ 1 PickerPrivacyErasureHelper.kt\ncom/oplus/gallery/openabilitypage/photopicker/securityshare/PickerPrivacyErasureHelper$MainThreadHandler\n*L\n235#1:306,2\n*E\n"})
    /* loaded from: classes9.dex */
    public final class b extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ r7h f9312a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(r7h r7h, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.f9312a = r7h;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            int i = message.what;
            r7h r7h = this.f9312a;
            if (i != 1) {
                t5o t5o = null;
                if (i == 2) {
                    kg8.b("PickerPrivacyErasureHelper", 3, "MainThreadHandler user_cancel");
                    c cVar = r7h.m;
                    if (cVar != null) {
                        cVar.a(null, 2);
                    }
                } else if (i == 4) {
                    kg8.e("PickerPrivacyErasureHelper", "MainThreadHandler erase_failed", null);
                    c cVar2 = r7h.m;
                    if (cVar2 != null) {
                        cVar2.a(null, 4);
                    }
                } else if (i == 5) {
                    kg8.b("PickerPrivacyErasureHelper", 3, "MainThreadHandler data_filter_finished");
                    Object obj = message.obj;
                    if (obj != null) {
                        xoj xoj = new xoj(new mpj(r7h.b, (HashMap) obj, r7h.d, r7h.e, r7h.f, r7h.g), r7h);
                        r7h.i = xoj;
                        t5o t5o2 = r7h.f9311a;
                        if (t5o2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("workerSession");
                        } else {
                            t5o = t5o2;
                        }
                        t5o.h(xoj);
                    }
                } else if (i == 6) {
                    kg8.b("PickerPrivacyErasureHelper", 3, "MainThreadHandler data_filter_failed");
                    c cVar3 = r7h.m;
                    if (cVar3 != null) {
                        cVar3.a(null, 6);
                    }
                } else if (i == 8) {
                    kg8.b("PickerPrivacyErasureHelper", 3, "MainThreadHandler data_no_space");
                    c cVar4 = r7h.m;
                    if (cVar4 != null) {
                        cVar4.a(null, 8);
                    }
                }
            } else {
                kg8.b("PickerPrivacyErasureHelper", 3, "MainThreadHandler erase_success");
                Object obj2 = message.obj;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.util.HashMap<com.oplus.gallery.business_lib.model.data.base.Path, android.net.Uri>{ kotlin.collections.TypeAliasesKt.HashMap<com.oplus.gallery.business_lib.model.data.base.Path, android.net.Uri> }");
                HashMap hashMap = (HashMap) obj2;
                for (Map.Entry entry : hashMap.entrySet()) {
                    kg8.b("PickerPrivacyErasureHelper", 3, "handleMessage origin mapresult: " + ((fue) entry.getKey()) + ", " + ((Uri) entry.getValue()));
                }
                c cVar5 = r7h.m;
                if (cVar5 != null) {
                    cVar5.a(hashMap, 1);
                }
            }
        }
    }

    /* compiled from: PickerPrivacyErasureHelper.kt */
    /* loaded from: classes9.dex */
    public interface c {
        void a(HashMap hashMap, int i);
    }

    /* compiled from: PickerPrivacyErasureHelper.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<b> {
        final /* synthetic */ r7h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(r7h r7h) {
            super(0);
            this.this$0 = r7h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            r7h r7h = this.this$0;
            Looper mainLooper = Looper.getMainLooper();
            Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper(...)");
            return new b(r7h, mainLooper);
        }
    }

    @Override // com.oplus.aiunit.vision.qoj
    public final void a(HashMap<fue, Uri> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "mapResult");
        Handler e = e();
        Message obtain = Message.obtain();
        obtain.obj = hashMap;
        obtain.what = 1;
        e.sendMessage(obtain);
    }

    @Override // com.oplus.aiunit.vision.qoj
    public final void b(int i) {
        Handler e = e();
        Message obtain = Message.obtain();
        obtain.arg1 = i;
        obtain.what = 3;
        e.sendMessage(obtain);
    }

    @Override // com.oplus.aiunit.vision.qoj
    public final void c(String str) {
        kg8.b("PickerPrivacyErasureHelper", 3, "onEraseFailed errorReason = " + str);
        e().sendEmptyMessage(4);
    }

    public final void d() {
        kg8.b("PickerPrivacyErasureHelper", 3, "cancelTask");
        poj poj = this.h;
        if (poj != null) {
            poj.c = true;
        }
        this.h = null;
        xoj xoj = this.i;
        if (xoj != null) {
            kg8.b("SecurityShareExecuteTask", 3, TrackHelper.KEY_CANCEL);
            xoj.c = true;
            moj moj = xoj.d;
            if (moj != null) {
                moj.c();
            }
            xoj.d = null;
        }
        this.c = null;
        this.h = null;
        this.i = null;
        this.b = null;
        this.j.clear();
        this.k.clear();
        e().sendEmptyMessage(2);
        c9k.b(false, true, null, new pwj(this.d, this.e, this.f, this.g));
    }

    public final Handler e() {
        return (Handler) this.l.getValue();
    }

    public final void f(iwh iwh, ArrayList arrayList, m6k m6k) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(iwh, "workerSession");
        this.f9311a = iwh;
        this.c = arrayList;
        boolean z4 = true;
        if (m6k == null || !m6k.f7063a) {
            z = false;
        } else {
            z = true;
        }
        this.d = z;
        if (m6k == null || !m6k.b) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.e = z2;
        if (m6k == null || !m6k.c) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.f = z3;
        if (m6k == null || !m6k.d) {
            z4 = false;
        }
        this.g = z4;
    }

    public final void g(String str) {
        if (str == null) {
            str = "";
        }
        this.b = str;
        if (this.c == null) {
            kg8.G(3, "PickerPrivacyErasureHelper", "startSecurityShare : selection is null");
            c cVar = this.m;
            if (cVar != null) {
                cVar.a(null, -3);
            }
        }
        List<fue> list = this.c;
        if (list != null) {
            kg8.b("PickerPrivacyErasureHelper", 3, "submitDataFilterTask");
            e().removeMessages(7);
            e().sendEmptyMessageDelayed(7, 500);
            poj poj = new poj(list);
            t5o t5o = this.f9311a;
            if (t5o == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workerSession");
                t5o = null;
            }
            t5o.i(poj, new wd8() { // from class: com.oplus.aiunit.vision.p7h
                @Override // com.oplus.aiunit.vision.wd8
                public final void a(Future future) {
                    r7h r7h = r7h.this;
                    Intrinsics.checkNotNullParameter(r7h, "this$0");
                    Intrinsics.checkNotNullParameter(future, "future");
                    r7h.getClass();
                    kg8.b("PickerPrivacyErasureHelper", 3, "onDetectFinished");
                    Map map = (Map) future.get();
                    if (map == null) {
                        r7h.e().sendEmptyMessage(6);
                        return;
                    }
                    long j = 0;
                    for (Map.Entry entry : map.entrySet()) {
                        j += ((qlc) entry.getValue()).x();
                    }
                    if (!StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, j)) {
                        r7h.e().sendEmptyMessage(8);
                        return;
                    }
                    Handler e = r7h.e();
                    Message obtain = Message.obtain();
                    obtain.obj = map;
                    obtain.what = 5;
                    e.sendMessage(obtain);
                }
            });
            this.h = poj;
        }
        StringBuilder sb = new StringBuilder("startSecurityShare selection:");
        sb.append(this.c);
        sb.append(" , eraseLoc:");
        sb.append(this.d);
        sb.append(" , eraseShot:");
        sb.append(this.e);
        sb.append(" , needConvertImage:");
        sb.append(this.f);
        sb.append(" , needConvertVideo:");
        k3c.a(sb, this.g, "PickerPrivacyErasureHelper", null);
    }
}
