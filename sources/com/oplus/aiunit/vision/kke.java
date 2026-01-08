package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.cke;
import com.oplus.aiunit.vision.mrf;
import com.oplus.gallery.business_lib.api.ICloudSyncDM;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OriginalDownloadProxy.kt */
@VisibleForTesting(otherwise = 3)
@SourceDebugExtension({"SMAP\nOriginalDownloadProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OriginalDownloadProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/cloudsync/OriginalDownloadProxy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,457:1\n1#2:458\n*E\n"})
/* loaded from: classes7.dex */
public final class kke {

    /* renamed from: a  reason: collision with root package name */
    public final ICloudSyncDM f6357a;
    public final CoroutineScope b;
    public final WeakReference<Function1<Integer, qlc>> e;
    public mp1 f;
    public qlc j;
    public final MutableLiveData<mrf> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final b g = new b(new WeakReference(this));
    public final c h = new c(this);
    public final et7 i = new et7(this);

    /* compiled from: OriginalDownloadProxy.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.cloudsync.OriginalDownloadProxy$1", f = "OriginalDownloadProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes7.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ kke this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(kke kke, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = kke;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kke kke = this.this$0;
                kke.f6357a.O(kke.g);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OriginalDownloadProxy.kt */
    /* loaded from: classes7.dex */
    public static final class b implements nu7 {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<kke> f6358a;

        public b(WeakReference<kke> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "proxyRef");
            this.f6358a = weakReference;
        }

        @Override // com.oplus.aiunit.vision.nu7
        public final void a(int i, int i2, boolean z, Uri uri) {
            kke kke = this.f6358a.get();
            if (kke != null) {
                bd2.g(kke.d, Boolean.TRUE);
                if (z) {
                    qlc qlc = kke.j;
                    if (qlc == null) {
                        kke.c();
                        Unit unit = Unit.INSTANCE;
                    } else if (qlc.z() == i) {
                        kke.d(kke.b(i), false);
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.vision.nu7
        public final void b(int i, int i2) {
            MutableLiveData<mrf> mutableLiveData;
            mrf value;
            kke kke = this.f6358a.get();
            if (kke != null) {
                qlc qlc = kke.j;
                if (qlc == null) {
                    kke.c();
                    Unit unit = Unit.INSTANCE;
                } else if (qlc.z() == i && (value = (mutableLiveData = kke.c).getValue()) != null) {
                    if (value instanceof mrf.c) {
                        mrf.c cVar = (mrf.c) value;
                        String str = cVar.f7303a;
                        long j = cVar.b;
                        String str2 = cVar.c;
                        boolean z = cVar.e;
                        int i3 = cVar.f;
                        Intrinsics.checkNotNullParameter(str, "itemPath");
                        Intrinsics.checkNotNullParameter(str2, "mimeType");
                        mrf.c cVar2 = new mrf.c(str, str2, i2, i3, j, z);
                        Intrinsics.checkNotNullParameter(cVar2, "photoCloudSyncStatus");
                        bd2.g(mutableLiveData, cVar2);
                        return;
                    }
                    kke.d(kke.b(i), false);
                }
            }
        }
    }

    /* compiled from: OriginalDownloadProxy.kt */
    /* loaded from: classes7.dex */
    public static final class c implements y18 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kke f6359a;

        public c(kke kke) {
            this.f6359a = kke;
        }

        @Override // com.oplus.aiunit.vision.y18
        public final void a(int i, String str, boolean z) {
            StringBuilder sb = new StringBuilder("[onFinished] success ");
            sb.append(z);
            sb.append(" errCode ");
            sb.append(i);
            sb.append(" errMsg ");
            zr2.e(sb, str, "OriginalDownloadProxy", null);
            if (!z) {
                CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
                if (vid.b(true)) {
                    kg8.e("OriginalDownloadProxy", "[onFinished] success: false, isAllStateAvailable: true， should show error tips.", null);
                    kke kke = this.f6359a;
                    qlc qlc = kke.j;
                    if (qlc != null) {
                        kke.d(kke.b(qlc.z()), true);
                    }
                }
            }
        }
    }

    public kke(ICloudSyncDM iCloudSyncDM, Function1<? super Integer, ? extends qlc> function1, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(iCloudSyncDM, "cloudSyncDm");
        Intrinsics.checkNotNullParameter(function1, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(coroutineScope, "queueWorkScope");
        this.f6357a = iCloudSyncDM;
        this.b = coroutineScope;
        this.e = new WeakReference<>(function1);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new a(this, null), 2, null);
    }

    public final void a() {
        cke.a aVar;
        mp1 mp1 = this.f;
        if (mp1 != null) {
            y18 y18 = mp1.e;
            if (y18 instanceof cke.a) {
                aVar = (cke.a) y18;
            } else {
                aVar = null;
            }
            if (aVar != null && Intrinsics.areEqual(aVar.f2830a, this.h)) {
                kg8.e("OriginalDownloadProxy", "[changeCurrentIndex] index changed, set finishListener as null", null);
                aVar.f2830a = null;
            }
            if (Intrinsics.areEqual(mp1.f, this.i)) {
                mp1.f = null;
            }
            this.f = null;
        }
    }

    @WorkerThread
    public final wt5 b(int i) {
        wt5 u0 = this.f6357a.u0(i);
        if (u0 == null) {
            return new wt5(i, "", 2, 0, true, 0, true);
        }
        return u0;
    }

    @VisibleForTesting(otherwise = 2)
    public final void c() {
        qlc qlc = this.j;
        if (qlc != null) {
            String fue = qlc.b.toString();
            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
            long x = qlc.x();
            String H = qlc.H();
            Intrinsics.checkNotNullExpressionValue(H, "getMimeType(...)");
            mrf.b bVar = new mrf.b(fue, x, H);
            Intrinsics.checkNotNullParameter(bVar, "photoCloudSyncStatus");
            bd2.g(this.c, bVar);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void d(wt5 wt5, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(wt5, "downloadState");
        qlc qlc = this.j;
        if (qlc != null) {
            int i = wt5.c;
            if (i == 1) {
                String fue = qlc.b.toString();
                Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                long j = wt5.f;
                String H = qlc.H();
                Intrinsics.checkNotNullExpressionValue(H, "getMimeType(...)");
                obj = new mrf.c(fue, H, wt5.d, qlc.D(), j, wt5.g);
            } else {
                long j2 = wt5.f;
                boolean z2 = wt5.e;
                if (i == 2 && z2) {
                    String fue2 = qlc.b.toString();
                    Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
                    String H2 = qlc.H();
                    Intrinsics.checkNotNullExpressionValue(H2, "getMimeType(...)");
                    obj = new mrf.b(fue2, j2, H2);
                } else if (i != 0 || z2) {
                    String fue3 = qlc.b.toString();
                    Intrinsics.checkNotNullExpressionValue(fue3, "toString(...)");
                    String H3 = qlc.H();
                    Intrinsics.checkNotNullExpressionValue(H3, "getMimeType(...)");
                    obj = new mrf.b(fue3, j2, H3);
                } else {
                    String fue4 = qlc.b.toString();
                    long j3 = wt5.f;
                    String H4 = qlc.H();
                    Intrinsics.checkNotNull(fue4);
                    Intrinsics.checkNotNull(H4);
                    obj = new mrf.a(j3, fue4, H4, z);
                }
            }
            Intrinsics.checkNotNullParameter(obj, "photoCloudSyncStatus");
            bd2.g(this.c, obj);
        }
    }
}
