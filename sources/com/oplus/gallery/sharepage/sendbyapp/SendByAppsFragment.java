package com.oplus.gallery.sharepage.sendbyapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.cpj;
import com.oplus.aiunit.vision.dn9;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.et4;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.ivj;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kvj;
import com.oplus.aiunit.vision.lsj;
import com.oplus.aiunit.vision.lvj;
import com.oplus.aiunit.vision.q6k;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rs;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.foundation.uikit.lifecycle.LocalBroadcastRegister;
import com.oplus.gallery.sharepage.GalleryShareDialog;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SendByAppsFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharepage/sendbyapp/SendByAppsFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "Lcom/oplus/aiunit/vision/rs;", "<init>", "()V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSendByAppsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendByAppsFragment.kt\ncom/oplus/gallery/sharepage/sendbyapp/SendByAppsFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,506:1\n1855#2,2:507\n1855#2,2:510\n1#3:509\n*S KotlinDebug\n*F\n+ 1 SendByAppsFragment.kt\ncom/oplus/gallery/sharepage/sendbyapp/SendByAppsFragment\n*L\n191#1:507,2\n294#1:510,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class SendByAppsFragment extends BaseFragment implements rs {
    public static final /* synthetic */ int R = 0;
    public Function2<? super Activity, ? super Function1<? super Set<fue>, Unit>, Unit> C;
    public cpj D;
    public GalleryShareDialog E;
    public lsj<fue> F;
    public Intent G;
    public q6k H;
    public final Lazy O = LazyKt.lazy(d.INSTANCE);
    public final Lazy P = LazyKt.lazy(c.INSTANCE);
    public final b Q = new b(this, new Handler(Looper.getMainLooper()));

    /* compiled from: SendByAppsFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ SendByAppsFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SendByAppsFragment sendByAppsFragment) {
            super(0);
            this.this$0 = sendByAppsFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Set<fue> set;
            SendByAppsFragment sendByAppsFragment = this.this$0;
            int i = SendByAppsFragment.R;
            FragmentActivity activity = sendByAppsFragment.getActivity();
            if (activity instanceof BaseActivity) {
                BaseActivity baseActivity = (BaseActivity) activity;
                iwh c2 = sendByAppsFragment.c2();
                lsj<fue> lsj = sendByAppsFragment.F;
                if (lsj != null) {
                    AtomicInteger atomicInteger = lsj.h;
                    set = lsj.h(false);
                } else {
                    set = null;
                }
                sendByAppsFragment.H = new q6k(baseActivity, c2, set, new ivj(activity, sendByAppsFragment));
            }
            SendByAppsFragment sendByAppsFragment2 = this.this$0;
            Context context = sendByAppsFragment2.getContext();
            if (context == null) {
                kg8.e("SendByAppsFragment", "registerCloudFuncChangeListener: context is null", null);
            } else {
                Lifecycle lifecycle = sendByAppsFragment2.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                Lifecycle.State state = Lifecycle.State.RESUMED;
                IntentFilter intentFilter = new IntentFilter("com.oplus.gallery.cloudsync.function.change");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                Intrinsics.checkNotNullParameter(state, "atLeastState");
                Intrinsics.checkNotNullParameter(intentFilter, "filter");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                kvj kvj = new kvj(sendByAppsFragment2);
                Intrinsics.checkNotNullParameter("com.oplus.gallery.cloudsync.function.change", TrackHelper.KEY_ACTION_NAME);
                Intrinsics.checkNotNullParameter(kvj, "func");
                linkedHashMap.put("com.oplus.gallery.cloudsync.function.change", kvj);
                LocalBroadcastRegister localBroadcastRegister = new LocalBroadcastRegister(context, lifecycle, state, intentFilter, linkedHashMap);
                localBroadcastRegister.b.addObserver(localBroadcastRegister);
            }
            SendByAppsFragment sendByAppsFragment3 = this.this$0;
            Context context2 = sendByAppsFragment3.getContext();
            if (context2 != null) {
                Uri uriFor = Settings.Secure.getUriFor("gallery_pin_list");
                Intrinsics.checkNotNullExpressionValue(uriFor, "getUriFor(...)");
                et4.a(context2, uriFor, false, sendByAppsFragment3.Q);
            }
        }
    }

    /* compiled from: SendByAppsFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends dn9 {
        public final /* synthetic */ SendByAppsFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SendByAppsFragment sendByAppsFragment, Handler handler) {
            super(handler);
            this.b = sendByAppsFragment;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            kg8.e("SendByAppsFragment", "onChange: galleryPinContentObserver", null);
            SendByAppsFragment sendByAppsFragment = this.b;
            if (sendByAppsFragment.isVisible()) {
                sendByAppsFragment.H1();
            }
        }
    }

    /* compiled from: SendByAppsFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(ShareUtils.g());
        }
    }

    /* compiled from: SendByAppsFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(ShareUtils.e() == ShareUtils.OShareShowType.SHOW_IN_APP_LIST);
        }
    }

    /* compiled from: SendByAppsFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ int $position;
        final /* synthetic */ SendByAppsFragment this$0;

        /* compiled from: SendByAppsFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment$onItemClick$1$1", f = "SendByAppsFragment.kt", i = {}, l = {Constant.CODE_REACH_DAY_LIMIT_ERROR}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Set<fue> $it;
            final /* synthetic */ int $position;
            int label;
            final /* synthetic */ SendByAppsFragment this$0;

            /* compiled from: SendByAppsFragment.kt */
            @DebugMetadata(c = "com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment$onItemClick$1$1$1", f = "SendByAppsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment$e$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C1004a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Set<fue> $it;
                final /* synthetic */ int $position;
                int label;
                final /* synthetic */ SendByAppsFragment this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C1004a(SendByAppsFragment sendByAppsFragment, int i, Set<fue> set, Continuation<? super C1004a> continuation) {
                    super(2, continuation);
                    this.this$0 = sendByAppsFragment;
                    this.$position = i;
                    this.$it = set;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1004a(this.this$0, this.$position, this.$it, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        SendByAppsFragment.G2(this.this$0, this.$position, this.$it);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C1004a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(SendByAppsFragment sendByAppsFragment, int i, Set<fue> set, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = sendByAppsFragment;
                this.$position = i;
                this.$it = set;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$position, this.$it, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SendByAppsFragment sendByAppsFragment = this.this$0;
                    int i2 = this.$position;
                    int i3 = SendByAppsFragment.R;
                    sendByAppsFragment.getClass();
                    ArrayList arrayList = new ArrayList();
                    lsj<fue> lsj = sendByAppsFragment.F;
                    boolean z = false;
                    if (lsj != null) {
                        AtomicInteger atomicInteger = lsj.h;
                        for (fue fue : lsj.h(false)) {
                            MediaObject g = j45.g(fue);
                            if (g instanceof qlc) {
                                String w = ((qlc) g).w();
                                if (!TextUtils.isEmpty(w)) {
                                    arrayList.add(w);
                                }
                            }
                        }
                    }
                    ResolveInfo H2 = sendByAppsFragment.H2(i2);
                    if (H2 != null) {
                        z = e01.l().l(H2, arrayList);
                    }
                    if (z) {
                        kg8.K("SendByAppsFragment", "[onItemClick] handle intercept", null);
                        return Unit.INSTANCE;
                    }
                    MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                    C1004a aVar = new C1004a(this.this$0, this.$position, this.$it, null);
                    this.label = 1;
                    if (BuildersKt.withContext(immediate, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SendByAppsFragment sendByAppsFragment, int i) {
            super(1);
            this.this$0 = sendByAppsFragment;
            this.$position = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            SendByAppsFragment sendByAppsFragment = this.this$0;
            int i = this.$position;
            int i2 = SendByAppsFragment.R;
            ResolveInfo H2 = sendByAppsFragment.H2(i);
            if (H2 != null ? H2.activityInfo.name.equals("com.oplus.gallery.framework.abilities.ocloudsync.ui.ShareToCloudAlbumActivity") : false) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), Dispatchers.getIO(), null, new a(this.this$0, this.$position, set, null), 2, null);
            } else {
                SendByAppsFragment.G2(this.this$0, this.$position, set);
            }
        }
    }

    public SendByAppsFragment() {
        c2().f7848a = "SendByAppsFragment";
        c2().m();
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0099 A[Catch: all -> 0x0102, TryCatch #0 {all -> 0x0102, blocks: (B:33:0x0067, B:35:0x006b, B:38:0x0073, B:40:0x007b, B:42:0x007f, B:44:0x0087, B:52:0x0099, B:54:0x00a7, B:56:0x00ac, B:61:0x00b8, B:63:0x00be, B:71:0x00d0, B:73:0x00d6, B:75:0x00e1, B:76:0x00fb, B:77:0x00fd), top: B:85:0x0067 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00e1 A[Catch: all -> 0x0102, TryCatch #0 {all -> 0x0102, blocks: (B:33:0x0067, B:35:0x006b, B:38:0x0073, B:40:0x007b, B:42:0x007f, B:44:0x0087, B:52:0x0099, B:54:0x00a7, B:56:0x00ac, B:61:0x00b8, B:63:0x00be, B:71:0x00d0, B:73:0x00d6, B:75:0x00e1, B:76:0x00fb, B:77:0x00fd), top: B:85:0x0067 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void G2(com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment r7, int r8, java.util.Set r9) {
        /*
        // Method dump skipped, instructions count: 285
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment.G2(com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment, int, java.util.Set):void");
    }

    public static boolean I2(ResolveInfo resolveInfo) {
        if (!Intrinsics.areEqual(resolveInfo.activityInfo.name, "com.oplus.oshare.ui.IOSShareActivity") || (!Intrinsics.areEqual(resolveInfo.activityInfo.packageName, "com.coloros.oshare") && !Intrinsics.areEqual(resolveInfo.activityInfo.packageName, "com.oneplus.oshare"))) {
            return false;
        }
        return true;
    }

    public static void N2(SendByAppsFragment sendByAppsFragment) {
        sendByAppsFragment.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.f(Dispatchers.INSTANCE), null, new lvj(sendByAppsFragment, null), 2, null);
    }

    public abstract ResolveInfo H2(int i);

    public abstract void J2();

    public abstract void K2(Intent intent, boolean z, boolean z2);

    public abstract void L2(List<? extends ResolveInfo> list);

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        qi8.b("SendByAppsFragment.doViewCreated", new a(this));
    }

    @Override // com.oplus.aiunit.vision.rs
    public final void b(int i, View view) {
        Function2<? super Activity, ? super Function1<? super Set<fue>, Unit>, Unit> function2 = this.C;
        if (function2 != null) {
            function2.invoke(getActivity(), new e(this, i));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Context context = getContext();
        if (context != null) {
            et4.b(context, this.Q);
        }
        kg8.e("SendByAppsFragment", "onDestroy.", null);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        kg8.e("SendByAppsFragment", "onPause", null);
        c2().e(2);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        kg8.e("SendByAppsFragment", "onResume", null);
        c2().e(4);
    }

    public void M2(boolean z) {
    }
}
