package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.h6i;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SecurityShareHelper.kt */
/* loaded from: classes8.dex */
public final class cpj implements qoj {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f2944a;
    public final t5o b;
    public final nrj c;
    public Function1<? super Integer, Unit> d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public List<fue> j;
    public h6i k;
    public poj l;
    public xoj m;
    public String n;
    public int o;
    public Intent p;
    public final ConcurrentHashMap<fue, pwj> q;
    public final Lazy r;

    /* compiled from: SecurityShareHelper.kt */
    /* loaded from: classes8.dex */
    public final class a extends Handler {

        /* compiled from: SecurityShareHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.cpj$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0141a extends Lambda implements Function0<String> {
            final /* synthetic */ int $progress;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0141a(int i) {
                super(0);
                this.$progress = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "MainThreadHandler erase_ing progress = " + this.$progress;
            }
        }

        /* compiled from: SecurityShareHelper.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "MainThreadHandler show_dialog";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper) {
            super(looper);
            Intrinsics.checkNotNull(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            h6i h6i;
            int i;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            int i2 = message.what;
            cpj cpj = cpj.this;
            switch (i2) {
                case 2:
                    int i3 = message.arg1;
                    kg8.c("SecurityShareHelper", 3, new C0141a(i3));
                    int i4 = cpj.o;
                    h6i h6i2 = cpj.k;
                    if (h6i2 != null) {
                        h6i2.n(i4);
                    }
                    h6i h6i3 = cpj.k;
                    if (h6i3 != null) {
                        h6i3.o(i3);
                        return;
                    }
                    return;
                case 3:
                    kg8.b("SecurityShareHelper", 3, "MainThreadHandler erase_success");
                    cpj.d(cpj);
                    Function1<? super Integer, Unit> function1 = cpj.d;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(cpj.i));
                        return;
                    }
                    return;
                case 4:
                    kg8.b("SecurityShareHelper", 3, "MainThreadHandler erase_failed");
                    cpj.d(cpj);
                    kim.h(cpj.f2944a.getString(R$string.base_security_share_toast_erase_privacy_info_failed));
                    return;
                case 5:
                    kg8.b("SecurityShareHelper", 3, "MainThreadHandler data_filter_finished");
                    Object obj = message.obj;
                    if (obj != null) {
                        HashMap hashMap = (HashMap) obj;
                        cpj.o = hashMap.size();
                        xoj xoj = new xoj(new mpj(cpj.n, hashMap, cpj.e, cpj.f, cpj.g, cpj.h), cpj);
                        cpj.m = xoj;
                        Intrinsics.checkNotNull(xoj);
                        cpj.b.h(xoj);
                        return;
                    }
                    return;
                case 6:
                    cpj.d(cpj);
                    kim.h(cpj.f2944a.getString(R$string.base_security_share_toast_erase_privacy_info_failed));
                    kg8.b("SecurityShareHelper", 3, "MainThreadHandler data_filter_failed");
                    return;
                case 7:
                    kg8.b("SecurityShareHelper", 3, "MainThreadHandler data_no_space");
                    if (!cpj.f2944a.isFinishing()) {
                        Activity activity = cpj.f2944a;
                        if (!activity.isDestroyed()) {
                            OplusEnvironment.StorageType storageType = OplusEnvironment.StorageType.PHONE_STORAGE;
                            StorageLimitHelper.State state = StorageLimitHelper.State.NO_SPACE;
                            int i5 = R$string.base_send_no_storage_space;
                            wcl.c(activity, storageType, state, i5);
                            c9k.b(false, false, activity.getString(i5), new pwj(cpj.e, cpj.f, cpj.g, cpj.h));
                            return;
                        }
                        return;
                    }
                    return;
                case 8:
                    kg8.c("SecurityShareHelper", 3, b.INSTANCE);
                    Activity activity2 = cpj.f2944a;
                    if (!activity2.isFinishing() && !activity2.isDestroyed()) {
                        h6i h6i4 = cpj.k;
                        if (h6i4 == null) {
                            h6i.a aVar = new h6i.a(activity2, true);
                            COUIThemeOverlay.getInstance().applyThemeOverlays(aVar.c());
                            aVar.e(false);
                            aVar.f8573a.setPositiveButton(R$string.common_cancel, (DialogInterface.OnClickListener) new b4b(cpj, 1));
                            Intrinsics.checkNotNullParameter(activity2, "activity");
                            if (cpj.g && !cpj.h && !cpj.i()) {
                                i = R$string.base_transforming_to_compatible_format;
                            } else if (!cpj.g && cpj.h && !cpj.i()) {
                                i = R$string.base_transforming_to_compatible_format;
                            } else if (!cpj.g && !cpj.h && cpj.i()) {
                                i = R$string.base_security_share_erase_info_ing;
                            } else if (!cpj.g || !cpj.h || cpj.i()) {
                                i = R$string.base_send_processing_selection;
                            } else {
                                i = R$string.base_dialog_transforming;
                            }
                            String string = activity2.getString(i);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            aVar.j(string);
                            aVar.h(new epj(cpj));
                            aVar.g(new apj(cpj));
                            h6i k = aVar.a();
                            k.k();
                            cpj.k = k;
                            k.n(cpj.o);
                            return;
                        } else if ((!h6i4.f()) && (h6i = cpj.k) != null) {
                            h6i.k();
                            return;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                case 9:
                    kg8.b("SecurityShareHelper", 3, "MainThreadHandler erase_cancel");
                    cpj.d(cpj);
                    Function1<? super Integer, Unit> function12 = cpj.d;
                    if (function12 != null) {
                        function12.invoke(Integer.valueOf(cpj.i));
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: SecurityShareHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.securityshare.SecurityShareHelper", f = "SecurityShareHelper.kt", i = {0}, l = {188}, m = "getSendOptionInfo", n = {"sendOptionData"}, s = {"L$0"})
    /* loaded from: classes8.dex */
    public static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ cpj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cpj cpj, Continuation<? super b> continuation) {
            super(continuation);
            this.this$0 = cpj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.g(null, this);
        }
    }

    /* compiled from: SecurityShareHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$size = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSendOptionInfo] pathSet size = " + this.$size;
        }
    }

    /* compiled from: SecurityShareHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.securityshare.SecurityShareHelper$getSendOptionInfo$3", f = "SecurityShareHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<fue> $pathSet;
        final /* synthetic */ Ref.ObjectRef<pwj> $sendOptionData;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ cpj this$0;

        /* compiled from: SecurityShareHelper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getSendOptionInfo] over 500ms, all send options are included by default";
            }
        }

        /* compiled from: SecurityShareHelper.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.ObjectRef<pwj> $sendOptionData;
            final /* synthetic */ long $time;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j, Ref.ObjectRef<pwj> objectRef) {
                super(0);
                this.$time = j;
                this.$sendOptionData = objectRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[getSendOptionInfo] worst cost: ");
                mu7.b(SystemClock.uptimeMillis(), this.$time, sb, ", isHasLocation = ");
                sb.append(this.$sendOptionData.element.f8723a);
                sb.append(",isHasShotInfo = ");
                sb.append(this.$sendOptionData.element.b);
                sb.append("isHasImageConvertFormat = ");
                sb.append(this.$sendOptionData.element.c);
                sb.append(",isHasVideoConvertFormat = ");
                sb.append(this.$sendOptionData.element.d);
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Set<fue> set, cpj cpj, Ref.ObjectRef<pwj> objectRef, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$pathSet = set;
            this.this$0 = cpj;
            this.$sendOptionData = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.$pathSet, this.this$0, this.$sendOptionData, continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        /* JADX WARN: Type inference failed for: r7v0, types: [T, com.oplus.aiunit.vision.pwj] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            boolean z2;
            int i;
            boolean z3;
            Iterator<fue> it;
            ila ila;
            zwh f;
            boolean z4;
            boolean z5;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                long uptimeMillis = SystemClock.uptimeMillis();
                ax9.a();
                boolean z6 = ax9.b;
                String[] strArr = ShareUtils.f13714a;
                boolean z7 = false;
                if (!bq4.e("is_support_dolby_decode", false, 6) || !bq4.e("is_support_dolby_encode", false, 6)) {
                    z = false;
                } else {
                    z = true;
                }
                boolean e = bq4.e("is_support_hlg_encode", false, 6);
                if ((bq4.e("feature_is_support_local_hdr", false, 6) || bq4.e("feature_is_support_ultra_hdr", false, 6)) && bq4.e("feature_is_support_olive", false, 6)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Iterator<fue> it2 = this.$pathSet.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i = 3;
                        break;
                    }
                    fue next = it2.next();
                    if (SystemClock.uptimeMillis() - uptimeMillis <= 500) {
                        pwj pwj = this.this$0.q.get(next);
                        if (pwj != null) {
                            this.this$0.getClass();
                            cpj.l(this.$sendOptionData.element, pwj);
                        } else {
                            cpj cpj = this.this$0;
                            Ref.ObjectRef<pwj> objectRef = this.$sendOptionData;
                            qlc i2 = fwb.i(next, z7, z7);
                            if (i2 != null) {
                                int G = i2.G();
                                String H = i2.H();
                                if (H == null) {
                                    H = "*/*";
                                } else {
                                    Intrinsics.checkNotNull(H);
                                }
                                boolean f2 = e01.j().f();
                                boolean a2 = e01.j().a();
                                it = it2;
                                Intrinsics.checkNotNullParameter(H, "mimeType");
                                if (G != 1) {
                                    if (G != 3) {
                                        ila = null;
                                    } else {
                                        ila = new npj(a2);
                                    }
                                } else if (t0d.l(H) || t0d.k(H)) {
                                    ila = new fpj();
                                } else if (t0d.i(H)) {
                                    ila = new yoj(f2);
                                } else if (t0d.m(H)) {
                                    ila = new hpj();
                                } else {
                                    ila = new gpj();
                                }
                                if (!(ila == null || (f = ila.f(i2)) == null)) {
                                    boolean z8 = f.f13172a;
                                    boolean z9 = f.b;
                                    if (!t0d.i(i2.H()) || !z6) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    if ((!jkn.d(i2) || !z) && ((!jkn.e(i2) || !e) && (!vlc.n(i2) || !z2))) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    pwj pwj2 = new pwj(z8, z9, z4, z5);
                                    cpj.getClass();
                                    cpj.l(objectRef.element, pwj2);
                                    cpj.q.put(next, pwj2);
                                }
                            } else {
                                it = it2;
                            }
                            it2 = it;
                            z7 = false;
                        }
                    } else {
                        Ref.ObjectRef<pwj> objectRef2 = this.$sendOptionData;
                        if (z || e || z2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objectRef2.element = new pwj(true, true, z6, z3);
                        i = 3;
                        kg8.H("SecurityShareHelper", 3, a.INSTANCE);
                    }
                }
                kg8.c("SecurityShareHelper", i, new b(uptimeMillis, this.$sendOptionData));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public cpj(Activity activity, iwh iwh, AlbumViewModel albumViewModel, m6k m6k) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(iwh, "workerSession");
        this.f2944a = activity;
        this.b = iwh;
        this.c = albumViewModel;
        boolean z = false;
        this.e = m6k != null ? m6k.f7063a : false;
        this.f = m6k != null ? m6k.b : false;
        this.g = m6k != null ? m6k.c : false;
        this.h = m6k != null ? m6k.d : z;
        this.q = new ConcurrentHashMap<>();
        this.r = LazyKt.lazy(new dpj(this));
    }

    public static final void d(cpj cpj) {
        h6i h6i;
        cpj.f().removeMessages(8);
        Activity activity = cpj.f2944a;
        if (!activity.isFinishing() && !activity.isDestroyed() && (h6i = cpj.k) != null) {
            h6i.b();
        }
    }

    @VisibleForTesting
    public static void l(pwj pwj, pwj pwj2) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(pwj, "currentData");
        Intrinsics.checkNotNullParameter(pwj2, "newData");
        boolean z4 = false;
        if (pwj.f8723a || pwj2.f8723a) {
            z = true;
        } else {
            z = false;
        }
        pwj.f8723a = z;
        if (pwj.b || pwj2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        pwj.b = z2;
        if (pwj.c || pwj2.c) {
            z3 = true;
        } else {
            z3 = false;
        }
        pwj.c = z3;
        if (pwj.d || pwj2.d) {
            z4 = true;
        }
        pwj.d = z4;
    }

    @Override // com.oplus.aiunit.vision.qoj
    public final void a(HashMap<fue, Uri> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "mapResult");
        Set set = null;
        kg8.e("SecurityShareHelper", "onEraseSuccess", null);
        Intent intent = this.p;
        List<fue> list = this.j;
        if (list != null) {
            set = CollectionsKt.toSet(list);
        }
        ShareUtils.o(intent, set, hashMap);
        Handler f = f();
        Message obtain = Message.obtain();
        obtain.obj = hashMap;
        obtain.what = 3;
        f.sendMessage(obtain);
    }

    @Override // com.oplus.aiunit.vision.qoj
    public final void b(int i) {
        kg8.e("SecurityShareHelper", "onErasing", null);
        Handler f = f();
        Message obtain = Message.obtain();
        obtain.arg1 = i;
        obtain.what = 2;
        f.sendMessage(obtain);
    }

    @Override // com.oplus.aiunit.vision.qoj
    public final void c(String str) {
        kg8.e("SecurityShareHelper", "onEraseFailed errorReason = " + str, null);
        f().sendEmptyMessage(4);
    }

    public final void e() {
        kg8.e("SecurityShareHelper", "cancelTask", null);
        poj poj = this.l;
        if (poj != null) {
            poj.c = true;
        }
        this.l = null;
        xoj xoj = this.m;
        if (xoj != null) {
            kg8.b("SecurityShareExecuteTask", 3, TrackHelper.KEY_CANCEL);
            xoj.c = true;
            moj moj = xoj.d;
            if (moj != null) {
                moj.c();
            }
            xoj.d = null;
        }
        this.m = null;
        f().sendEmptyMessage(9);
        c9k.b(false, true, null, new pwj(this.e, this.f, this.g, this.h));
    }

    public final Handler f() {
        return (Handler) this.r.getValue();
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [T, com.oplus.aiunit.vision.pwj] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.util.Set<com.oplus.aiunit.vision.fue> r8, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.pwj> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.oplus.aiunit.vision.cpj.b
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.oplus.aiunit.vision.cpj$b r0 = (com.oplus.aiunit.vision.cpj.b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.vision.cpj$b r0 = new com.oplus.aiunit.vision.cpj$b
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x0071
        L_0x002d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0035:
            kotlin.ResultKt.throwOnFailure(r9)
            int r9 = r8.size()
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            com.oplus.aiunit.vision.pwj r4 = new com.oplus.aiunit.vision.pwj
            r5 = 0
            r4.<init>(r5, r5, r5, r5)
            r2.element = r4
            com.oplus.aiunit.vision.cpj$c r4 = new com.oplus.aiunit.vision.cpj$c
            r4.<init>(r9)
            java.lang.String r5 = "SecurityShareHelper"
            r6 = 3
            com.oplus.aiunit.vision.kg8.c(r5, r6, r4)
            if (r9 > 0) goto L_0x0059
            T r7 = r2.element
            return r7
        L_0x0059:
            kotlinx.coroutines.Dispatchers r9 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r9 = com.oplus.aiunit.vision.tfj.b(r9)
            com.oplus.aiunit.vision.cpj$d r4 = new com.oplus.aiunit.vision.cpj$d
            r5 = 0
            r4.<init>(r8, r7, r2, r5)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r9, r4, r0)
            if (r7 != r1) goto L_0x0070
            return r1
        L_0x0070:
            r7 = r2
        L_0x0071:
            T r7 = r7.element
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cpj.g(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean h() {
        if (this.g || this.h) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        if (this.e || this.f) {
            return true;
        }
        return false;
    }

    public final void j(int i, Intent intent, String str) {
        this.p = intent;
        this.n = str;
        this.i = i;
        nrj nrj = this.c;
        if (nrj == null) {
            kg8.K("SecurityShareHelper", "startSecurityShare : selection is null , return! ", null);
            return;
        }
        ArrayList arrayList = new ArrayList(nrj.getSelectedItems());
        this.j = arrayList;
        k(arrayList);
        kg8.F("SecurityShareHelper", "startSecurityShare selection:" + nrj + " , eraseLoc:" + this.e + " , eraseShot:" + this.f + " , needConvertImage:" + this.g + " , needConvertVideo:" + this.h);
    }

    public final void k(List<fue> list) {
        f().removeMessages(8);
        f().sendEmptyMessageDelayed(8, 500);
        poj poj = new poj(list);
        this.b.i(poj, new wd8() { // from class: com.oplus.aiunit.vision.zoj
            @Override // com.oplus.aiunit.vision.wd8
            public final void a(Future future) {
                cpj cpj = cpj.this;
                Intrinsics.checkNotNullParameter(cpj, "this$0");
                Intrinsics.checkNotNullParameter(future, "future");
                cpj.getClass();
                kg8.e("SecurityShareHelper", "onDetectFinished", null);
                Map map = (Map) future.get();
                if (map == null) {
                    cpj.f().sendEmptyMessage(6);
                    return;
                }
                long j = 0;
                for (Map.Entry entry : map.entrySet()) {
                    j += ((qlc) entry.getValue()).x();
                }
                if (!StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, j)) {
                    cpj.f().sendEmptyMessage(7);
                    return;
                }
                Handler f = cpj.f();
                Message obtain = Message.obtain();
                obtain.obj = map;
                obtain.what = 5;
                f.sendMessage(obtain);
            }
        });
        this.l = poj;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public cpj(Activity activity, iwh iwh, AlbumViewModel albumViewModel) {
        this(activity, iwh, albumViewModel, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(iwh, "workerSession");
    }
}
