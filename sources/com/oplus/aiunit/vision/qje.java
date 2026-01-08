package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.annotation.VisibleForTesting;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.fje;
import com.oplus.aiunit.vision.sje;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OrigDownloadTask.kt */
@SourceDebugExtension({"SMAP\nOrigDownloadTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrigDownloadTask.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,515:1\n1549#2:516\n1620#2,3:517\n1#3:520\n*S KotlinDebug\n*F\n+ 1 OrigDownloadTask.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadTask\n*L\n65#1:516\n65#1:517,3\n*E\n"})
/* loaded from: classes8.dex */
public final class qje extends mp1 {
    public final List<fue> k;
    public final FileProcessScene l;
    public final czk m;
    public final Lazy n;
    public final WeakReference<Activity> o;
    public boolean p;
    public final Lazy q;
    public er4 r;
    public final pje s;
    public final xje t;
    public boolean u;
    public final Lazy v;
    public final wje w;

    /* compiled from: OrigDownloadTask.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.fileprocessor.origdownload.OrigDownloadTask$cancel$1", f = "OrigDownloadTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ qje this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qje qje, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = qje;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            mp1 a2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qje qje = this.this$0;
                if (qje.g()) {
                    kg8.e("OrigDownloadTask", "[onCancel] but isDone true, return", null);
                } else {
                    k3c.a(new StringBuilder("[onCancel] isDownloading: "), qje.p, "OrigDownloadTask", null);
                    if (qje.p) {
                        e01.c().h0(qje.b);
                        if (1 == qje.b.size() && (a2 = wv7.a(qje.f7267a, qje.b.get(0).intValue())) != null && !Intrinsics.areEqual(a2, qje)) {
                            a2.a();
                        }
                    }
                    CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    vid.i(context, qje.t);
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    vid.i(context2, qje.s);
                    e01.c().D((sje.a) qje.v.getValue());
                    wje wje = qje.w;
                    Intrinsics.checkNotNullParameter(wje, "listener");
                    vid.f11277a.remove(wje);
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new lp1(qje, null), 2, null);
                    wv7.b.remove(qje);
                    qje.u = true;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OrigDownloadTask.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.fileprocessor.origdownload.OrigDownloadTask$doDownloadOriginAction$2", f = "OrigDownloadTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ qje this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qje qje, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = qje;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.g()) {
                    kg8.e("OrigDownloadTask", "[doDownloadOriginAction] task has been cancelled, return", null);
                    return Unit.INSTANCE;
                }
                this.this$0.h(0);
                this.this$0.p = true;
                e01.c().j(this.this$0.b);
                qje qje = this.this$0;
                qje.getClass();
                e01.c().O((sje.a) qje.v.getValue());
                CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                wje wje = qje.w;
                Intrinsics.checkNotNullParameter(wje, "listener");
                vid.f11277a.addIfAbsent(wje);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public qje(android.app.Activity r4, java.util.List r5, com.oplus.aiunit.vision.cke.a r6, com.oplus.gallery.business_lib.fileprocessor.FileProcessScene r7, com.oplus.aiunit.vision.czk r8) {
        /*
            r3 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "paths"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = r5
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = kotlin.collections.CollectionsKt.h(r0)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x0021:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0037
            java.lang.Object r2 = r0.next()
            com.oplus.aiunit.vision.fue r2 = (com.oplus.aiunit.vision.fue) r2
            java.lang.String r2 = r2.b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.add(r2)
            goto L_0x0021
        L_0x0037:
            r3.<init>(r1, r6)
            r3.k = r5
            r3.l = r7
            r3.m = r8
            com.oplus.aiunit.vision.rje r5 = new com.oplus.aiunit.vision.rje
            r5.<init>(r3)
            kotlin.Lazy r5 = kotlin.LazyKt.lazy(r5)
            r3.n = r5
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            r5.<init>(r4)
            r3.o = r5
            com.oplus.aiunit.vision.vje r4 = com.oplus.aiunit.vision.vje.INSTANCE
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r3.q = r4
            java.lang.Object r5 = r4.getValue()
            android.os.Handler r5 = (android.os.Handler) r5
            com.oplus.aiunit.vision.pje r6 = new com.oplus.aiunit.vision.pje
            r6.<init>(r3, r5)
            r3.s = r6
            java.lang.Object r4 = r4.getValue()
            android.os.Handler r4 = (android.os.Handler) r4
            com.oplus.aiunit.vision.xje r5 = new com.oplus.aiunit.vision.xje
            r5.<init>(r3, r4)
            r3.t = r5
            r4 = 1
            r3.h = r4
            com.oplus.aiunit.vision.sje r4 = new com.oplus.aiunit.vision.sje
            r4.<init>(r3)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r3.v = r4
            com.oplus.aiunit.vision.wje r4 = new com.oplus.aiunit.vision.wje
            r4.<init>(r3)
            r3.w = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qje.<init>(android.app.Activity, java.util.List, com.oplus.aiunit.vision.cke$a, com.oplus.gallery.business_lib.fileprocessor.FileProcessScene, com.oplus.aiunit.vision.czk):void");
    }

    public static final void c(qje qje, boolean z) {
        qje.getClass();
        y41 y41 = y41.f12395a;
        Lazy lazy = wv7.f11873a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, wv7.b(Dispatchers.INSTANCE), null, new yje(qje, z, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.mp1
    public final void a() {
        y41 y41 = y41.f12395a;
        Lazy lazy = wv7.f11873a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, wv7.b(Dispatchers.INSTANCE), null, new a(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.mp1
    public final void b(boolean z) {
        Context context = null;
        if (g()) {
            kg8.e("OrigDownloadTask", "[onDone] but isDone true, return", null);
            return;
        }
        nl.f("[onDone] success: ", z, "OrigDownloadTask", null);
        Lazy lazy = this.v;
        boolean z2 = true;
        if (z) {
            fwb.j(this.k, true);
        } else {
            if (this.p && !((sje.a) lazy.getValue()).f9956a.isEmpty()) {
                kg8.e("OrigDownloadTask", "[onDone] success: false, there is some file not finish, cancel them", null);
                e01.c().h0(this.b);
            }
            if (this.h) {
                CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                boolean b2 = vid.b(true);
                WeakReference<Activity> weakReference = this.o;
                if (!b2) {
                    kg8.e("OrigDownloadTask", "[onDone] success: false, isAllStateAvailable: false", null);
                    Activity activity = weakReference.get();
                    if (activity != null) {
                        fje.c(activity, f());
                    }
                } else {
                    Activity activity2 = weakReference.get();
                    StringBuilder sb = new StringBuilder("[onDone] success: false, isAllStateAvailable: true,activity null? =");
                    if (activity2 != null) {
                        z2 = false;
                    }
                    k3c.a(sb, z2, "OrigDownloadTask", null);
                    if (activity2 != null) {
                        fje.b(activity2, f());
                    }
                }
            }
        }
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList2 = vid.f11277a;
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        vid.i(context2, this.t);
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        vid.i(context, this.s);
        e01.c().D((sje.a) lazy.getValue());
        wje wje = this.w;
        Intrinsics.checkNotNullParameter(wje, "listener");
        vid.f11277a.remove(wje);
        super.b(z);
    }

    @VisibleForTesting(otherwise = 2)
    public final void d(Activity activity) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (3 == fo7.j("debug.gallery.original_download", 0)) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (!NetworkMonitor.b() || e01.c().e())) {
            e();
        } else if (!vid.c()) {
            List<wt5> f = f();
            nje nje = new nje(this, 0);
            Intrinsics.checkNotNullParameter(activity, "context");
            Intrinsics.checkNotNullParameter(f, "downloadStates");
            Intrinsics.checkNotNullParameter(nje, "listener");
            fje.a a2 = fje.a(f);
            if (a2.b == 0) {
                i = R$string.base_use_mobilenetwork_download_original_photo_tips;
            } else if (a2.f4167a == 0) {
                i = R$string.base_use_mobilenetwork_download_original_video_tips;
            } else {
                i = R$string.base_use_mobilenetwork_download_original_photo_and_video_tips;
            }
            er4.a aVar = new er4.a(activity);
            int i2 = R$string.base_original_download_mobile_yes;
            dje dje = new dje();
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setPositiveButton(i2, (DialogInterface.OnClickListener) dje);
            cOUIAlertDialogBuilder.setNegativeButton(R$string.base_cancel, (DialogInterface.OnClickListener) new eje(nje, 0));
            cOUIAlertDialogBuilder.setMessage((CharSequence) activity.getResources().getString(i));
            aVar.j(activity.getResources().getString(R$string.original_download_image_title));
            aVar.e(false);
            er4 k = aVar.a();
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new hje(k, null), 2, null);
            this.r = k;
            CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
            Intrinsics.checkNotNullParameter(activity, "context");
            pje pje = this.s;
            Intrinsics.checkNotNullParameter(pje, "observer");
            tcd.c(activity, "preference_allow_use_download_edit_zip_on_mobile", pje);
        } else {
            e();
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void e() {
        kg8.e("OrigDownloadTask", "[doDownloadOriginAction] count=" + this.b.size(), null);
        boolean z = false;
        if (6 == fo7.j("debug.gallery.original_download", 0)) {
            z = true;
        }
        if (z) {
            Activity activity = this.o.get();
            if (activity != null) {
                fje.b(activity, f());
            }
            a();
            return;
        }
        y41 y41 = y41.f12395a;
        Lazy lazy = wv7.f11873a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, wv7.b(Dispatchers.INSTANCE), null, new b(this, null), 2, null);
    }

    public final List<wt5> f() {
        return (List) this.n.getValue();
    }

    public final boolean g() {
        if (!this.u || wcl.f11653a) {
            return false;
        }
        return true;
    }

    public final void h(int i) {
        if (g()) {
            kg8.e("OrigDownloadTask", "[notifyProgressUpdate] but isDone true, return", null);
            return;
        }
        sum.a("[notifyProgressUpdate] progress: ", i, "OrigDownloadTask", null);
        if (i != this.j) {
            this.j = i;
            Iterator<z6i> it = this.g.iterator();
            while (it.hasNext()) {
                it.next().onProgressUpdate(i);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0082  */
    @Override // java.lang.Runnable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
        // Method dump skipped, instructions count: 343
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qje.run():void");
    }
}
