package com.oplus.gallery.framework.abilities.cloudsync;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.session.SessionToken;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.f9e;
import com.oplus.aiunit.vision.fu3;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hae;
import com.oplus.aiunit.vision.hu2;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nu7;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.rs5;
import com.oplus.aiunit.vision.rt3;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.wt5;
import com.oplus.aiunit.vision.xc3;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zr2;
import com.oplus.aiunit.vision.zt4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.api.ICloudSyncDM;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType;
import com.oplus.gallery.business_lib.cloudsync.OnCloudSwitchListener;
import com.oplus.gallery.business_lib.cloudsync.SyncStateInfo;
import com.oplus.gallery.foundation.util.ext.LazyObservable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudSyncProxyDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/cloudsync/CloudSyncProxyDM;", "Lcom/oplus/gallery/business_lib/api/ICloudSyncProxyDM;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "d", "cloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCloudSyncProxyDM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncProxyDM.kt\ncom/oplus/gallery/framework/abilities/cloudsync/CloudSyncProxyDM\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,746:1\n17#2,6:747\n1855#3,2:753\n*S KotlinDebug\n*F\n+ 1 CloudSyncProxyDM.kt\ncom/oplus/gallery/framework/abilities/cloudsync/CloudSyncProxyDM\n*L\n113#1:747,6\n153#1:753,2\n*E\n"})
/* loaded from: classes9.dex */
public final class CloudSyncProxyDM implements ICloudSyncProxyDM {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f14085a = new ArrayList();
    public final a b = new a();
    public final LazyObservable c = com.oplus.gallery.foundation.util.ext.a.a(Delegates.INSTANCE, new f(this), LazyObservable.Type.SYNCHRONIZED, new g(this));
    public static final /* synthetic */ KProperty<Object>[] e = {it1.a(CloudSyncProxyDM.class, "cloudSyncChannelType", "getCloudSyncChannelType()Lcom/oplus/gallery/business_lib/api/CloudSyncChannelType;", 0)};
    public static final d d = new d();
    public static final Lazy<Long> f = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<Boolean> g = LazyKt.lazy(c.INSTANCE);

    /* compiled from: CloudSyncProxyDM.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ConcurrentHashMap<CloudSyncChannelType, fu3> f14086a = new ConcurrentHashMap<>();

        /* compiled from: CloudSyncProxyDM.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.cloudsync.CloudSyncProxyDM$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0784a extends Lambda implements Function1<CloudSyncChannelType, fu3> {
            final /* synthetic */ CloudSyncChannelType $key;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0784a(CloudSyncChannelType cloudSyncChannelType) {
                super(1);
                this.$key = cloudSyncChannelType;
            }

            public final fu3 invoke(CloudSyncChannelType cloudSyncChannelType) {
                Intrinsics.checkNotNullParameter(cloudSyncChannelType, "it");
                return new fu3(this.$key);
            }
        }

        public final ICloudSyncDM a(CloudSyncChannelType cloudSyncChannelType) {
            Intrinsics.checkNotNullParameter(cloudSyncChannelType, "key");
            return (ICloudSyncDM) this.f14086a.computeIfAbsent(cloudSyncChannelType, new rt3(new C0784a(cloudSyncChannelType), 0)).c.getValue();
        }
    }

    /* compiled from: CloudSyncProxyDM.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Long> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            CloudSyncProxyDM.d.getClass();
            return Long.valueOf(CloudSyncProxyDM.g.getValue().booleanValue() ? 700 : 500);
        }
    }

    /* compiled from: CloudSyncProxyDM.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light", false, 6));
        }
    }

    /* compiled from: CloudSyncProxyDM.kt */
    /* loaded from: classes9.dex */
    public static final class d {
    }

    /* compiled from: CloudSyncProxyDM.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cloudsync.CloudSyncProxyDM$cancelFileTask$1", f = "CloudSyncProxyDM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $taskId;
        int label;
        final /* synthetic */ CloudSyncProxyDM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(CloudSyncProxyDM cloudSyncProxyDM, int i, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = cloudSyncProxyDM;
            this.$taskId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, this.$taskId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.l1().c1(this.$taskId);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CloudSyncProxyDM.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<CloudSyncChannelType> {
        final /* synthetic */ CloudSyncProxyDM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(CloudSyncProxyDM cloudSyncProxyDM) {
            super(0);
            this.this$0 = cloudSyncProxyDM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CloudSyncChannelType invoke() {
            if (s6o.j()) {
                kg8.o("ThreadUtils", "assertInSubThreadWithError:This method must not be executed on the main thread !!!", null);
            }
            if (!xc3.f12048a) {
                kg8.e("CloudSyncProxyDM", "cloudSyncChannelType: sleep start", null);
                CloudSyncProxyDM.d.getClass();
                Thread.sleep(CloudSyncProxyDM.f.getValue().longValue());
                kg8.e("CloudSyncProxyDM", "cloudSyncChannelType: sleep end", null);
            }
            CloudSyncProxyDM cloudSyncProxyDM = this.this$0;
            d dVar = CloudSyncProxyDM.d;
            CloudSyncChannelType k1 = cloudSyncProxyDM.k1();
            kg8.e("CloudSyncProxyDM", "[cloudSyncChannelType] channel type is " + k1, null);
            this.this$0.b.a(k1).J();
            CloudSyncProxyDM.j1(this.this$0, null, k1);
            return k1;
        }
    }

    /* compiled from: CloudSyncProxyDM.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function2<CloudSyncChannelType, CloudSyncChannelType, Unit> {
        final /* synthetic */ CloudSyncProxyDM this$0;

        /* compiled from: CloudSyncProxyDM.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ CloudSyncChannelType $newValue;
            final /* synthetic */ CloudSyncChannelType $oldValue;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(CloudSyncChannelType cloudSyncChannelType, CloudSyncChannelType cloudSyncChannelType2) {
                super(0);
                this.$oldValue = cloudSyncChannelType;
                this.$newValue = cloudSyncChannelType2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[cloudSyncChannelType] change cloudSyncChannelType, " + this.$oldValue + " to " + this.$newValue;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(CloudSyncProxyDM cloudSyncProxyDM) {
            super(2);
            this.this$0 = cloudSyncProxyDM;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(CloudSyncChannelType cloudSyncChannelType, CloudSyncChannelType cloudSyncChannelType2) {
            invoke(cloudSyncChannelType, cloudSyncChannelType2);
            return Unit.INSTANCE;
        }

        public final void invoke(CloudSyncChannelType cloudSyncChannelType, CloudSyncChannelType cloudSyncChannelType2) {
            kg8.i("CloudSyncProxyDM", new a(cloudSyncChannelType2, cloudSyncChannelType), 2);
            if (cloudSyncChannelType2 != null) {
                this.this$0.b.a(cloudSyncChannelType2).h();
            }
            if (cloudSyncChannelType != null) {
                this.this$0.b.a(cloudSyncChannelType).J();
            }
            CloudSyncProxyDM.j1(this.this$0, cloudSyncChannelType2, cloudSyncChannelType);
        }
    }

    /* compiled from: CloudSyncProxyDM.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getCloudSyncChannel] cloudSyncChannelType is null";
        }
    }

    /* compiled from: CloudSyncProxyDM.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cloudsync.CloudSyncProxyDM$requestDisallowSync$1", f = "CloudSyncProxyDM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $disallowSync;
        final /* synthetic */ String $tag;
        int label;
        final /* synthetic */ CloudSyncProxyDM this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(CloudSyncProxyDM cloudSyncProxyDM, boolean z, String str, Continuation<? super i> continuation) {
            super(2, continuation);
            this.this$0 = cloudSyncProxyDM;
            this.$disallowSync = z;
            this.$tag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, this.$disallowSync, this.$tag, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.l1().H(this.$disallowSync, this.$tag);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void j1(CloudSyncProxyDM cloudSyncProxyDM, CloudSyncChannelType cloudSyncChannelType, CloudSyncChannelType cloudSyncChannelType2) {
        cloudSyncProxyDM.getClass();
        kg8.e("CloudSyncProxyDM", "notifyChanged: " + cloudSyncChannelType + " to " + cloudSyncChannelType2, null);
        ArrayList arrayList = new ArrayList();
        synchronized (cloudSyncProxyDM.f14085a) {
            arrayList.addAll(cloudSyncProxyDM.f14085a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ICloudSyncProxyDM.a) it.next()).a();
        }
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void A(FragmentActivity fragmentActivity, CloudUpgradeDialogFromType cloudUpgradeDialogFromType) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(cloudUpgradeDialogFromType, "fromType");
        l1().A(fragmentActivity, cloudUpgradeDialogFromType);
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final boolean A0(int i2) {
        return l1().A0(i2);
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final void B(WeakReference<? extends Activity> weakReference, String str, ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(weakReference, "activityRef");
        Intrinsics.checkNotNullParameter(arrayList, "mediaIds");
        l1().B(weakReference, str, arrayList);
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final String B0() {
        return l1().B0();
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final void C(boolean z) {
        l1().C(z);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final boolean C0(int i2) {
        return l1().C0(i2);
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final void D(nu7 nu7) {
        Intrinsics.checkNotNullParameter(nu7, "listener");
        l1().D(nu7);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void D0() {
        l1().D0();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void E(OnCloudSwitchListener onCloudSwitchListener) {
        l1().E(onCloudSwitchListener);
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncProxyDM
    public final Boolean E0() {
        boolean z;
        if (m1() == CloudSyncChannelType.GOOGLE_CHANNEL) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncProxyDM
    public final boolean F(CloudSyncChannelType cloudSyncChannelType) {
        Intrinsics.checkNotNullParameter(cloudSyncChannelType, "channelType");
        return this.b.a(cloudSyncChannelType).I();
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final int F0(rs5 rs5) {
        Intrinsics.checkNotNullParameter(rs5, "downloadData");
        return l1().F0(rs5);
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final void G(Activity activity, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        l1().G(activity, onDismissListener);
    }

    @Override // com.oplus.aiunit.vision.x6a
    public final void G0(Activity activity, long j) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        l1().G0(activity, j);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void H(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.g(Dispatchers.INSTANCE), null, new i(this, z, str, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void H0(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "opPath");
        l1().H0(str, list);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean I() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncProxyDM
    public final Boolean I0() {
        boolean z;
        if (m1() == CloudSyncChannelType.OPLUS_CHANNEL) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncProxyDM
    public final void J0(ICloudSyncProxyDM.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        synchronized (this.f14085a) {
            this.f14085a.remove(aVar);
        }
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final boolean K(DownloadSpec downloadSpec) {
        Intrinsics.checkNotNullParameter(downloadSpec, "downloadSpec");
        return l1().K(downloadSpec);
    }

    @Override // com.oplus.aiunit.vision.t6a
    public final void K0(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "allowContinue");
        l1().K0(function0);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean L() {
        return l1().L();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void L0(boolean z) {
        l1().L0(z);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void M(hae hae) {
        Intrinsics.checkNotNullParameter(hae, "listener");
        l1().M(hae);
    }

    @Override // com.oplus.aiunit.vision.t6a
    public final void M0(String[] strArr, boolean z, long j) {
        Intrinsics.checkNotNullParameter(strArr, "filePath");
        l1().M0(strArr, z, j);
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final long N() {
        return l1().N();
    }

    @Override // com.oplus.aiunit.vision.y6a
    public final String N0() {
        return l1().N0();
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final void O(nu7 nu7) {
        Intrinsics.checkNotNullParameter(nu7, "listener");
        l1().O(nu7);
    }

    @Override // com.oplus.aiunit.vision.x6a
    public final void O0(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        l1().O0(activity);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean P() {
        return l1().P();
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void P0() {
        l1().P0();
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void Q() {
        l1().Q();
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void Q0(List<String> list) {
        l1().Q0(list);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void R(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        Intrinsics.checkNotNullParameter(onSharedPreferenceChangeListener, "listener");
        l1().R(onSharedPreferenceChangeListener);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean R0() {
        return l1().R0();
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void S() {
        l1().S();
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void S0(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        l1().S0(activity);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final Boolean T() {
        return l1().T();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void T0(OnCloudSwitchListener onCloudSwitchListener) {
        Intrinsics.checkNotNullParameter(onCloudSwitchListener, "listener");
        l1().T0(onCloudSwitchListener);
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void U(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        l1().U(activity);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean U0() {
        return l1().U0();
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void V(wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        l1().V(wmc);
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final void V0(Activity activity, boolean z, Function0<Boolean> function0, Function0<Boolean> function02) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function0, "onEnable");
        Intrinsics.checkNotNullParameter(function02, "onDisable");
        l1().V0(activity, z, function0, function02);
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void W() {
        this.b.a(CloudSyncChannelType.OPLUS_CHANNEL).W();
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void W0() {
        l1().W0();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void X(boolean z) {
        l1().X(z);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void X0(int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "whereClause");
        l1().X0(i2, str);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final Long Y() {
        return l1().Y();
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final boolean Y0() {
        return l1().Y0();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean Z() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void Z0(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "listener");
        l1().Z0(function0);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean a(long j) {
        return l1().a(j);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final boolean a0(String str) {
        Intrinsics.checkNotNullParameter(str, "syncFrom");
        return l1().a0(str);
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void a1(AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "activity");
        l1().a1(appCompatActivity);
    }

    @Override // com.oplus.aiunit.vision.t6a
    public final void b(List<fue> list) {
        l1().b(list);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final Pair<Long, Long> b0() {
        return l1().b0();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean b1() {
        return l1().b1();
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean c() {
        return l1().c();
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final String c0() {
        return l1().c0();
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final void c1(int i2) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new e(this, i2, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean d() {
        return l1().d();
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final Long d0() {
        return l1().d0();
    }

    @Override // com.oplus.aiunit.vision.x6a
    public final void d1(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        l1().d1(activity);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean e() {
        return l1().e();
    }

    @Override // com.oplus.aiunit.vision.x6a
    public final void e0(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        l1().e0(activity);
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final void e1(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "tipStr");
        l1().e1(str, z);
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final boolean f() {
        return l1().f();
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncProxyDM
    public final void f0(ICloudSyncProxyDM.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        kg8.e("CloudSyncProxyDM", "registerChannelChangeListener, start", null);
        synchronized (this.f14085a) {
            if (!this.f14085a.contains(aVar)) {
                this.f14085a.add(aVar);
            }
            Unit unit = Unit.INSTANCE;
        }
        kg8.e("CloudSyncProxyDM", "registerChannelChangeListener, end", null);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void f1(f9e f9e) {
        Intrinsics.checkNotNullParameter(f9e, "listener");
        l1().f1(f9e);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean g() {
        return l1().g();
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final void g0() {
        l1().g0();
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final boolean g1(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return l1().g1(activity);
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final void h0(List<Integer> list) {
        l1().h0(list);
    }

    @Override // com.oplus.aiunit.vision.y6a
    public final String h1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return l1().h1(context);
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final HashMap<Integer, wt5> i(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "galleryIds");
        return l1().i(list);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void i0() {
        l1().i0();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean i1() {
        return l1().i1();
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final void j(List<Integer> list) {
        Object obj = LongBgTaskQuotaManager.f13303a;
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        LongBgTaskQuotaManager.a(context, "CloudSyncProxyDM.downloadFiles");
        l1().j(list);
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        LongBgTaskQuotaManager.d(context2, "CloudSyncProxyDM.downloadFiles");
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void j0() {
        l1().j0();
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final boolean k() {
        return l1().k();
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final SyncStateInfo k0(Context context, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return l1().k0(context, i2);
    }

    public final CloudSyncChannelType k1() {
        CloudSyncChannelType cloudSyncChannelType = CloudSyncChannelType.NONE_CHANNEL;
        qi8.d("CloudSyncProxyDM.decideCloudChannel");
        long currentTimeMillis = System.currentTimeMillis();
        boolean c2 = e01.j().c();
        a aVar = this.b;
        int i2 = 0;
        if (!c2 || bq4.e("is_region_cn", false, 6)) {
            CloudSyncChannelType[] values = CloudSyncChannelType.values();
            int length = values.length;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                CloudSyncChannelType cloudSyncChannelType2 = values[i2];
                if (aVar.a(cloudSyncChannelType2).Z()) {
                    cloudSyncChannelType = cloudSyncChannelType2;
                    break;
                }
                i2++;
            }
            qi8.g();
            StringBuilder sb = new StringBuilder("decideCloudChannel: ");
            sb.append(cloudSyncChannelType);
            sb.append(" cost ");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            zr2.e(sb, " ms", "CloudSyncProxyDM", null);
            return cloudSyncChannelType;
        }
        CloudSyncChannelType cloudSyncChannelType3 = CloudSyncChannelType.OPLUS_CHANNEL;
        if (aVar.a(cloudSyncChannelType3).b1()) {
            return cloudSyncChannelType3;
        }
        return CloudSyncChannelType.GOOGLE_CHANNEL;
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void l(f9e f9e) {
        Intrinsics.checkNotNullParameter(f9e, "listener");
        l1().l(f9e);
    }

    @Override // com.oplus.aiunit.vision.t6a
    public final void l0(List<String> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "filePathList");
        l1().l0(list, z);
    }

    public final ICloudSyncDM l1() {
        CloudSyncChannelType m1 = m1();
        if (m1 != null) {
            return this.b.a(m1);
        }
        kg8.u("CloudSyncProxyDM", null, h.INSTANCE, 2);
        throw new IllegalArgumentException("[getCloudSyncChannel] cloudSyncChannelType is null");
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean m() {
        return l1().m();
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void m0(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "listener");
        l1().m0(function0);
    }

    public final CloudSyncChannelType m1() {
        return (CloudSyncChannelType) this.c.getValue(this, e[0]);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void n(Activity activity, boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cloudSyncOpenEntrance, "entrance");
        l1().n(activity, z, cloudSyncOpenEntrance, z2);
    }

    @Override // com.oplus.aiunit.vision.s6a
    public final void n0() {
        l1().n0();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void o(Context context, Bundle bundle, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        l1().o(context, bundle, z);
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final boolean o0() {
        return l1().o0();
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final SessionToken p(String str) {
        Intrinsics.checkNotNullParameter(str, "cloudGlobalId");
        return l1().p(str);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void p0(String str) {
        l1().p0(str);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void q(List<String> list) {
        l1().q(list);
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncProxyDM
    public final ICloudSyncDM q0(CloudSyncChannelType cloudSyncChannelType) {
        Intrinsics.checkNotNullParameter(cloudSyncChannelType, "channelType");
        return this.b.a(cloudSyncChannelType);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void r(boolean z) {
        l1().r(z);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void r0(boolean z) {
        l1().r0(z);
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final boolean s() {
        return l1().s();
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void s0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        l1().s0(context);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void t(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "syncMode");
        Intrinsics.checkNotNullParameter(str2, "syncType");
        l1().t(str, str2);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean t0() {
        return l1().t0();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean u() {
        return l1().u();
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final wt5 u0(int i2) {
        return l1().u0(i2);
    }

    @Override // com.oplus.aiunit.vision.o6a
    public final int v(boolean z) {
        return l1().v(z);
    }

    @Override // com.oplus.aiunit.vision.l6a
    public final void v0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        l1().v0(context);
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncProxyDM
    public final boolean w() {
        if (m1() != CloudSyncChannelType.NONE_CHANNEL) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void w0(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        Intrinsics.checkNotNullParameter(onSharedPreferenceChangeListener, "listener");
        l1().w0(onSharedPreferenceChangeListener);
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncProxyDM
    public final void x() {
        CloudSyncChannelType k1 = k1();
        this.c.setValue(this, e[0], k1);
    }

    @Override // com.oplus.aiunit.vision.q6a
    public final void x0(String str, boolean z) {
        l1().x0(str, z);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final boolean y() {
        return l1().y();
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final hu2 y0(String str) {
        Intrinsics.checkNotNullParameter(str, "cloudGlobalId");
        return l1().y0(str);
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final Boolean z() {
        return l1().z();
    }

    @Override // com.oplus.aiunit.vision.yaa
    public final void z0() {
        l1().z0();
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void J() {
    }

    @Override // com.oplus.aiunit.vision.v6a
    public final void h() {
    }
}
