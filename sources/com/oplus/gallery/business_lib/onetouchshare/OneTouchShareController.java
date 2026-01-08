package com.oplus.gallery.business_lib.onetouchshare;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.ax9;
import com.oplus.aiunit.vision.cpj;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.g8k;
import com.oplus.aiunit.vision.hga;
import com.oplus.aiunit.vision.i8k;
import com.oplus.aiunit.vision.i9k;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l7k;
import com.oplus.aiunit.vision.m6k;
import com.oplus.aiunit.vision.m7k;
import com.oplus.aiunit.vision.m9k;
import com.oplus.aiunit.vision.mdi;
import com.oplus.aiunit.vision.mq;
import com.oplus.aiunit.vision.n7k;
import com.oplus.aiunit.vision.n9k;
import com.oplus.aiunit.vision.nna;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.p7k;
import com.oplus.aiunit.vision.q7k;
import com.oplus.aiunit.vision.s9k;
import com.oplus.aiunit.vision.sbe;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.tbe;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.u9a;
import com.oplus.aiunit.vision.ube;
import com.oplus.aiunit.vision.vbe;
import com.oplus.aiunit.vision.wbe;
import com.oplus.aiunit.vision.x8b;
import com.oplus.aiunit.vision.xbe;
import com.oplus.aiunit.vision.xl9;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.zn4;
import com.oplus.aiunit.vision.zt4;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.addon.oshare.OShareServiceManager;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.interconnect.share.sdk.ShareAgent;
import com.oplus.interconnect.share.sdk.data.Alignment;
import com.oplus.interconnect.share.sdk.data.CardContent;
import com.oplus.interconnect.share.sdk.data.CardOptions;
import com.oplus.interconnect.share.sdk.data.CardType;
import com.oplus.interconnect.share.sdk.data.RejectReason;
import com.oplus.interconnect.share.sdk.data.ResultCode;
import com.oplus.interconnect.share.sdk.data.SharedData;
import com.oplus.interconnect.share.sdk.data.TaskResult;
import com.oplus.interconnect.share.sdk.data.Thumbnail;
import com.oplus.interconnect.share.sdk.data.ThumbnailContent;
import com.oplus.interconnect.share.sdk.data.ThumbnailTemplate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OneTouchShareController.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/onetouchshare/OneTouchShareController;", "Landroidx/lifecycle/LifecycleEventObserver;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOneTouchShareController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneTouchShareController.kt\ncom/oplus/gallery/business_lib/onetouchshare/OneTouchShareController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,730:1\n1#2:731\n*E\n"})
/* loaded from: classes8.dex */
public final class OneTouchShareController implements LifecycleEventObserver {

    /* renamed from: a  reason: collision with root package name */
    public final LifecycleOwner f13595a;
    public final iwh b;
    public final OShareServiceManager c;
    public final Function1<Set<fue>, Unit> d;
    public final WeakReference<Activity> e;
    public hga f;
    public OShareServiceManager g;
    public nna h;
    public int i;
    public Intent j;
    public boolean k;
    public Set<fue> l;
    public boolean m;
    public final mdi n;
    public final d o;
    public final Lazy p;

    /* compiled from: OneTouchShareController.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13596a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13596a = iArr;
        }
    }

    /* compiled from: OneTouchShareController.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Intent, Unit> {
        final /* synthetic */ ShareAgent $agent;
        final /* synthetic */ ArrayList<fue> $pathList;
        final /* synthetic */ OneTouchShareController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(OneTouchShareController oneTouchShareController, ShareAgent shareAgent, ArrayList<fue> arrayList) {
            super(1);
            this.this$0 = oneTouchShareController;
            this.$agent = shareAgent;
            this.$pathList = arrayList;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
            invoke(intent);
            return Unit.INSTANCE;
        }

        public final void invoke(Intent intent) {
            if (intent == null) {
                kg8.G(3, "OneTouchShareController", "[downloadOrigAndSecureShare] Failed : Secure share intent is null!");
                this.this$0.k = false;
                return;
            }
            if (this.$agent != null) {
                kg8.b("OneTouchShareController", 3, "[downloadOrigAndSecureShare] download complete, resume share");
                OneTouchShareController oneTouchShareController = this.this$0;
                ShareAgent shareAgent = this.$agent;
                synchronized (oneTouchShareController) {
                    kg8.b("OneTouchShareController", 3, "[downloadOrigAndSecureShare] isContracting = " + oneTouchShareController.m);
                    if (oneTouchShareController.m) {
                        shareAgent.resumeShare(ShareUtils.a(intent.getType(), ShareUtils.f(intent)));
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                OShareServiceManager oShareServiceManager = this.this$0.g;
                if (oShareServiceManager != null) {
                    oShareServiceManager.sendData(intent);
                }
            }
            OneTouchShareController oneTouchShareController2 = this.this$0;
            oneTouchShareController2.k = false;
            oneTouchShareController2.d.invoke(CollectionsKt.toSet(this.$pathList));
        }
    }

    /* compiled from: OneTouchShareController.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController$enable$1", f = "OneTouchShareController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nOneTouchShareController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneTouchShareController.kt\ncom/oplus/gallery/business_lib/onetouchshare/OneTouchShareController$enable$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,730:1\n29#2:731\n29#2:733\n81#3:732\n81#3:734\n*S KotlinDebug\n*F\n+ 1 OneTouchShareController.kt\ncom/oplus/gallery/business_lib/onetouchshare/OneTouchShareController$enable$1\n*L\n181#1:731\n189#1:733\n181#1:732\n189#1:734\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OneTouchShareController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(OneTouchShareController oneTouchShareController, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = oneTouchShareController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            hga hga;
            OShareServiceManager oShareServiceManager;
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            int i;
            GalleryApplication galleryApplication2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                StringBuilder b = kj1.b(obj, "[enable] OSVersion: ");
                b.append(csd.a());
                kg8.b("OneTouchShareController", 3, b.toString());
                nna nna = null;
                AutoCloseable autoCloseable2 = null;
                if (csd.b(37)) {
                    OneTouchShareController oneTouchShareController = this.this$0;
                    BaseActivity e = oneTouchShareController.e();
                    if (e != null) {
                        Context applicationContext = e.getApplicationContext();
                        if (applicationContext instanceof GalleryApplication) {
                            galleryApplication2 = (GalleryApplication) applicationContext;
                        } else {
                            galleryApplication2 = null;
                        }
                        if (galleryApplication2 != null) {
                            autoCloseable2 = galleryApplication2.a(nna.class);
                        }
                        nna = (nna) autoCloseable2;
                    }
                    oneTouchShareController.h = nna;
                    StringBuilder sb = new StringBuilder("[enable] getAppAbility: ");
                    sb.append(this.this$0.h);
                    sb.append('(');
                    nna nna2 = this.this$0.h;
                    if (nna2 != null) {
                        i = nna2.hashCode();
                    } else {
                        i = 0;
                    }
                    sb.append(i);
                    sb.append(')');
                    kg8.w("OneTouchShareController", 3, sb.toString());
                    if (this.this$0.h == null) {
                        kg8.G(3, "OneTouchShareController", "[enable] Failed : SuperShare ability is null!");
                        return Unit.INSTANCE;
                    }
                } else {
                    OneTouchShareController oneTouchShareController2 = this.this$0;
                    BaseActivity e2 = oneTouchShareController2.e();
                    if (e2 != null) {
                        Context applicationContext2 = e2.getApplicationContext();
                        if (applicationContext2 instanceof GalleryApplication) {
                            galleryApplication = (GalleryApplication) applicationContext2;
                        } else {
                            galleryApplication = null;
                        }
                        if (galleryApplication != null) {
                            autoCloseable = galleryApplication.a(hga.class);
                        } else {
                            autoCloseable = null;
                        }
                        hga = (hga) autoCloseable;
                    } else {
                        hga = null;
                    }
                    oneTouchShareController2.f = hga;
                    kg8.w("OneTouchShareController", 3, "[enable] getAppAbility: " + this.this$0.f);
                    OneTouchShareController oneTouchShareController3 = this.this$0;
                    if (oneTouchShareController3.f == null) {
                        kg8.G(3, "OneTouchShareController", "[enable] Failed : OneTouchShare ability is null!");
                        return Unit.INSTANCE;
                    }
                    if (oneTouchShareController3.g == null) {
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        oneTouchShareController3.g = new OShareServiceManager(context, y41.f12395a);
                    }
                    Lifecycle f = this.this$0.f();
                    if (f != null) {
                        OneTouchShareController oneTouchShareController4 = this.this$0;
                        if (f.getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0 && (oShareServiceManager = oneTouchShareController4.g) != null) {
                            oShareServiceManager.resume();
                        }
                    }
                    kg8.e("OneTouchShareController", "[enable] Success : oneTouchSharingAbility = " + this.this$0.f + " , oShareServiceManager = " + this.this$0.g, null);
                }
                this.this$0.g();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OneTouchShareController.kt */
    /* loaded from: classes8.dex */
    public static final class d implements u9a {

        /* renamed from: a  reason: collision with root package name */
        public int f13597a = 1;
        public int b;
        public int c;
        public final /* synthetic */ OneTouchShareController d;

        public d(OneTouchShareController oneTouchShareController) {
            this.d = oneTouchShareController;
            this.c = oneTouchShareController.i;
        }

        @Override // com.oplus.aiunit.vision.u9a
        public final int getCount() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.u9a
        public final int i() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.u9a
        public final void j(Bundle bundle) {
            Bundle bundle2;
            Intrinsics.checkNotNullParameter(bundle, "forwardBundle");
            kg8.b("OneTouchShareController", 3, "[onTransmitReady] forwardBundle = " + bundle);
            OneTouchShareController oneTouchShareController = this.d;
            Intent intent = oneTouchShareController.j;
            StringBuilder sb = new StringBuilder("[replayTransmitReady] isTransmitExecuting = ");
            sb.append(oneTouchShareController.k);
            sb.append(", Extras = ");
            if (intent != null) {
                bundle2 = intent.getExtras();
            } else {
                bundle2 = null;
            }
            sb.append(bundle2);
            sb.append(" , forwardBundle = ");
            sb.append(bundle);
            kg8.b("OneTouchShareController", 3, sb.toString());
            if (oneTouchShareController.k || intent == null) {
                kg8.G(3, "OneTouchShareController", "[replayTransmitReady] Ignore : Transmit is executing or intent is null!");
                return;
            }
            String[] strArr = ShareUtils.f13714a;
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            intent.putExtra("transmit_ready_target_id", bundle.getByteArray("transmit_ready_target_id"));
            kg8.c("ShareUtils", 3, new s9k(intent));
            oneTouchShareController.c(intent, null);
            oneTouchShareController.m(false, true);
        }

        @Override // com.oplus.aiunit.vision.u9a
        public final void k(boolean z) {
            u4c.a("[onRegistered] result = ", z, "OneTouchShareController", 3);
        }

        @Override // com.oplus.aiunit.vision.u9a
        public final boolean l() {
            boolean z;
            ij8.b(new StringBuilder("[onTransmitPreparing] current count = "), this.b, "OneTouchShareController", 3);
            int i = this.b;
            OneTouchShareController oneTouchShareController = this.d;
            oneTouchShareController.getClass();
            kg8.b("OneTouchShareController", 3, "[replayTransmitPreparing] selectedCount = " + i);
            Lazy lazy = l7k.f6653a;
            Context context = null;
            if (l7k.d(i, l7k.c())) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new q7k(null), 2, null);
                z = true;
            } else {
                z = false;
            }
            if (z) {
                oneTouchShareController.m(false, true);
                kg8.G(3, "OneTouchShareController", "[replayTransmitPreparing] OverLimit >> Abort!");
            } else {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                Set<fue> set = oneTouchShareController.l;
                if (set != null) {
                    Context context2 = zt4.f13129a;
                    if (context2 != null) {
                        context = context2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    wbe wbe = new wbe(booleanRef);
                    oneTouchShareController.n.getClass();
                    mdi.b(context, set, wbe);
                    if (booleanRef.element) {
                        oneTouchShareController.m(false, true);
                        kg8.G(3, "OneTouchShareController", "[replayTransmitPreparing] hasQuick >> Abort!");
                    }
                }
                oneTouchShareController.m(true, true);
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.u9a
        public final int m() {
            return this.f13597a;
        }

        @Override // com.oplus.aiunit.vision.u9a
        public final void onAgentFound(ShareAgent shareAgent) {
            Integer num;
            String str;
            String str2;
            CompletableFuture<TaskResult> completableFuture;
            e8k e8k;
            List a2;
            Bundle extras;
            Intrinsics.checkNotNullParameter(shareAgent, "agent");
            kg8.b("OneTouchShareController", 3, "[onAgentFound] agent = " + shareAgent);
            OneTouchShareController oneTouchShareController = this.d;
            Intent intent = oneTouchShareController.j;
            StringBuilder sb = new StringBuilder("[replayAgentFound] isTransmitExecuting = ");
            sb.append(oneTouchShareController.k);
            sb.append(", Extras size = ");
            CardContent cardContent = null;
            if (intent == null || (extras = intent.getExtras()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(extras.size());
            }
            sb.append(num);
            sb.append(", intentAction = ");
            if (intent != null) {
                str = intent.getAction();
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", intentType = ");
            if (intent != null) {
                str2 = intent.getType();
            } else {
                str2 = null;
            }
            t58.c(sb, str2, "OneTouchShareController", 3);
            if (oneTouchShareController.k || intent == null) {
                kg8.G(3, "OneTouchShareController", "[replayAgentFound] Ignore : Transmit is executing or intent is null!");
                return;
            }
            vbe vbe = new vbe(intent, oneTouchShareController, shareAgent);
            kg8.b("OneTouchShareController", 3, "[replayAgentFound] optionCallback = " + vbe);
            shareAgent.registerShareOperationCallback(vbe);
            String[] strArr = ShareUtils.f13714a;
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            Intrinsics.checkNotNullParameter(shareAgent, "agent");
            kg8.c("ShareUtils", 3, new m9k(intent, true));
            ArrayList<Uri> f = ShareUtils.f(intent);
            if (f.isEmpty()) {
                kg8.H("ShareUtils", 3, n9k.INSTANCE);
                shareAgent.rejectShare(RejectReason.NO_CONTENT);
                completableFuture = CompletableFuture.completedFuture(new TaskResult(ResultCode.INTERNAL_ERROR.getValue()));
                Intrinsics.checkNotNullExpressionValue(completableFuture, "completedFuture(...)");
            } else {
                int intExtra = intent.getIntExtra("extra_first_media_type", 0);
                if (intExtra == 1) {
                    e8k = new g8k();
                } else if (intExtra != 2) {
                    e8k = null;
                } else {
                    e8k = new i8k(Integer.valueOf(intent.getIntExtra("extra_first_media_video_duration", 0)));
                }
                SharedData a3 = ShareUtils.a(intent.getType(), f);
                Uri uri = f.get(0);
                Intrinsics.checkNotNullExpressionValue(uri, "get(...)");
                ThumbnailContent thumbnailContent = new ThumbnailContent(CollectionsKt.listOf(new Thumbnail(null, uri.toString(), ThumbnailTemplate.THUMBNAIL_FULL_IMG)));
                CardType cardType = CardType.IMAGE;
                if (!(e8k == null || (a2 = e8k.a()) == null)) {
                    cardContent = new CardContent(a2);
                }
                Intrinsics.checkNotNullParameter(cardType, "cardType");
                completableFuture = shareAgent.share(a3, new CardOptions(cardType, "", Alignment.CENTER, null, null, cardContent, thumbnailContent, null), true);
            }
            completableFuture.whenComplete((BiConsumer<? super TaskResult, ? super Throwable>) new sbe(0, new ube(oneTouchShareController)));
        }

        @Override // com.oplus.aiunit.vision.u9a
        public final void onError(int i) {
            LifecycleCoroutineScope lifecycleCoroutineScope;
            mq.b("[onError] errorCode = ", i, "OneTouchShareController", 3);
            OneTouchShareController oneTouchShareController = this.d;
            oneTouchShareController.getClass();
            kg8.b("OneTouchShareController", 3, "[replyNfcError] errorCode = " + i);
            String[] strArr = ShareUtils.f13714a;
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("isSendByNfc", true);
            intent.putExtra("errorCode", i);
            kg8.H("ShareUtils", 3, new i9k(intent));
            LifecycleOwner lifecycleOwner = oneTouchShareController.f13595a;
            if (lifecycleOwner != null) {
                lifecycleCoroutineScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
            } else {
                lifecycleCoroutineScope = null;
            }
            if (lifecycleCoroutineScope != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, Dispatchers.getIO(), null, new xbe(oneTouchShareController, intent, null), 2, null);
            }
            oneTouchShareController.m(false, false);
        }
    }

    /* compiled from: OneTouchShareController.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController$registerShareEvent$1", f = "OneTouchShareController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $pathCount;
        int label;
        final /* synthetic */ OneTouchShareController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, OneTouchShareController oneTouchShareController, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$pathCount = i;
            this.this$0 = oneTouchShareController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$pathCount, this.this$0, continuation);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:40:0x00bc, code lost:
            if (r7.equals("android.intent.action.SEND") == false) goto L_0x00be;
         */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0071  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0079  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x00c1  */
        /* JADX WARNING: Removed duplicated region for block: B:53:0x00e8  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
            // Method dump skipped, instructions count: 416
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OneTouchShareController.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<m6k> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final m6k invoke() {
            String[] strArr = ShareUtils.f13714a;
            boolean z = false;
            m6k m6k = new m6k(0);
            Context context = zt4.f13129a;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            m6k.f7063a = zn4.b(context, "pref_security_share_send_erase_location", false);
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context2 = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            m6k.b = zn4.b(context2, "pref_security_share_send_erase_take_photo", false);
            ax9.a();
            if (ax9.c) {
                ax9.a();
                if (ax9.b) {
                    z = true;
                }
            }
            m6k.c = z;
            m6k.d = xl9.b();
            return m6k;
        }
    }

    /* compiled from: OneTouchShareController.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController$unRegisterShareEvent$1", f = "OneTouchShareController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isCloseAbility;
        int label;
        final /* synthetic */ OneTouchShareController this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(OneTouchShareController oneTouchShareController, boolean z, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = oneTouchShareController;
            this.$isCloseAbility = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, this.$isCloseAbility, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (csd.b(37)) {
                    OneTouchShareController oneTouchShareController = this.this$0;
                    nna nna = oneTouchShareController.h;
                    if (nna != null) {
                        nna.e(oneTouchShareController.o);
                    }
                    if (this.$isCloseAbility) {
                        nna nna2 = this.this$0.h;
                        if (nna2 != null) {
                            nna2.close();
                        }
                        this.this$0.h = null;
                        StringBuilder sb = new StringBuilder("[unRegisterShareEvent] superSharingAbility(");
                        nna nna3 = this.this$0.h;
                        if (nna3 != null) {
                            i = nna3.hashCode();
                        } else {
                            i = 0;
                        }
                        sb.append(i);
                        sb.append(") = ");
                        sb.append(this.this$0.h);
                        kg8.b("OneTouchShareController", 3, sb.toString());
                    }
                } else {
                    OneTouchShareController oneTouchShareController2 = this.this$0;
                    hga hga = oneTouchShareController2.f;
                    if (hga != null) {
                        hga.e(oneTouchShareController2.o);
                    }
                    if (this.$isCloseAbility) {
                        hga hga2 = this.this$0.f;
                        if (hga2 != null) {
                            hga2.close();
                        }
                        this.this$0.f = null;
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.Set<com.oplus.aiunit.vision.fue>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public OneTouchShareController(Activity activity, LifecycleOwner lifecycleOwner, iwh iwh, OShareServiceManager oShareServiceManager, Function1<? super Set<fue>, Unit> function1) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(function1, "onShared");
        this.f13595a = lifecycleOwner;
        this.b = iwh;
        this.c = oShareServiceManager;
        this.d = function1;
        this.e = new WeakReference<>(activity);
        this.i = 1;
        this.n = new mdi();
        this.o = new d(this);
        this.p = LazyKt.lazy(f.INSTANCE);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    public final void b() {
        kg8.b("OneTouchShareController", 3, "[disable]");
        l(true);
        OShareServiceManager oShareServiceManager = this.g;
        if (oShareServiceManager != null) {
            oShareServiceManager.destroy();
        }
        this.g = null;
    }

    public final void c(Intent intent, ShareAgent shareAgent) {
        BaseActivity e2 = e();
        if (e2 == null) {
            kg8.l("OneTouchShareController", 3, "[downloadOrigAndSecureShare] Error: activity is null or can't cast to BaseActivity", null);
            return;
        }
        ArrayList<fue> k = ShareUtils.k(intent);
        if (k.isEmpty()) {
            kg8.G(3, "OneTouchShareController", "[downloadOrigAndSecureShare] Failed : pathList is empty!");
            if (shareAgent != null) {
                shareAgent.rejectShare(RejectReason.NO_CONTENT);
                return;
            }
            return;
        }
        kg8.b("OneTouchShareController", 3, "[downloadOrigAndSecureShare] shareIntent = " + intent.getExtras() + " , pathList size = " + k.size());
        this.k = true;
        Lifecycle f2 = f();
        if (f2 != null) {
            iwh iwh = this.b;
            b bVar = new b(this, shareAgent, k);
            Lazy lazy = l7k.f6653a;
            Intrinsics.checkNotNullParameter(e2, "activity");
            Intrinsics.checkNotNullParameter(f2, "lifecycle");
            Intrinsics.checkNotNullParameter(iwh, "session");
            Intrinsics.checkNotNullParameter(k, "selectedItems");
            Intrinsics.checkNotNullParameter(bVar, "handleShareAction");
            Intrinsics.checkNotNullParameter(e2, "activity");
            Intrinsics.checkNotNullParameter(iwh, "workerSession");
            cpj cpj = new cpj(e2, iwh, null, (m6k) this.p.getValue());
            kg8.i("ShareHelper", new m7k(cpj), 2);
            n7k n7k = new n7k(e2, cpj, iwh, k, bVar, intent);
            Intrinsics.checkNotNullParameter(f2, "lifecycle");
            Intrinsics.checkNotNullParameter(iwh, "session");
            Intrinsics.checkNotNullParameter(k, "selectedItems");
            kg8.e("ShareHelper", "[downloadOriginalPhoto] Execute file process task", null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(e2), tfj.i(Dispatchers.INSTANCE), null, new p7k(e2, k, iwh, n7k, f2, null), 2, null);
        }
    }

    public final void d() {
        StringBuilder sb = new StringBuilder("[enable] oShareManager = ");
        OShareServiceManager oShareServiceManager = this.c;
        sb.append(oShareServiceManager);
        kg8.b("OneTouchShareController", 3, sb.toString());
        this.g = oShareServiceManager;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new c(this, null), 2, null);
    }

    public final BaseActivity e() {
        BaseActivity baseActivity;
        Activity activity = this.e.get();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            return (BaseActivity) new WeakReference(baseActivity).get();
        }
        return null;
    }

    public final Lifecycle f() {
        LifecycleOwner lifecycleOwner = this.f13595a;
        if (lifecycleOwner != null) {
            return lifecycleOwner.getLifecycle();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (r6 != false) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006c, code lost:
        if (r6 != false) goto L_0x0096;
     */
    @android.annotation.SuppressLint({"NewApi"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g() {
        /*
            r14 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[registerShareEvent] pathSetToShare = "
            r0.<init>(r1)
            java.util.Set<com.oplus.aiunit.vision.fue> r1 = r14.l
            r2 = 0
            if (r1 == 0) goto L_0x0015
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x0016
        L_0x0015:
            r1 = r2
        L_0x0016:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "OneTouchShareController"
            r3 = 3
            com.oplus.aiunit.vision.kg8.b(r1, r3, r0)
            r0 = 37
            boolean r0 = com.oplus.aiunit.vision.csd.b(r0)
            com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController$d r4 = r14.o
            java.lang.String r5 = "[registerShareEvent] Unregister share event because selectedItems is empty!"
            r6 = 1
            r7 = 0
            if (r0 == 0) goto L_0x0056
            com.oplus.aiunit.vision.nna r0 = r14.h
            if (r0 != 0) goto L_0x003b
            java.lang.String r14 = "[registerShareEvent] Failed : SuperShare ability is null!"
            com.oplus.aiunit.vision.kg8.G(r3, r1, r14)
            return
        L_0x003b:
            java.util.Set<com.oplus.aiunit.vision.fue> r0 = r14.l
            if (r0 == 0) goto L_0x0049
            boolean r0 = r0.isEmpty()
            if (r0 != r6) goto L_0x0046
            goto L_0x0047
        L_0x0046:
            r6 = r7
        L_0x0047:
            if (r6 == 0) goto L_0x006f
        L_0x0049:
            com.oplus.aiunit.vision.kg8.G(r3, r1, r5)
            r4.b = r7
            com.oplus.aiunit.vision.nna r14 = r14.h
            if (r14 == 0) goto L_0x0055
            r14.u6()
        L_0x0055:
            return
        L_0x0056:
            com.oplus.aiunit.vision.hga r0 = r14.f
            if (r0 != 0) goto L_0x0060
            java.lang.String r14 = "[registerShareEvent] Failed : OneTouchShare ability is null!"
            com.oplus.aiunit.vision.kg8.G(r3, r1, r14)
            return
        L_0x0060:
            java.util.Set<com.oplus.aiunit.vision.fue> r0 = r14.l
            if (r0 == 0) goto L_0x0096
            boolean r0 = r0.isEmpty()
            if (r0 != r6) goto L_0x006b
            goto L_0x006c
        L_0x006b:
            r6 = r7
        L_0x006c:
            if (r6 == 0) goto L_0x006f
            goto L_0x0096
        L_0x006f:
            java.util.Set<com.oplus.aiunit.vision.fue> r0 = r14.l
            if (r0 == 0) goto L_0x0077
            int r7 = r0.size()
        L_0x0077:
            androidx.lifecycle.LifecycleOwner r0 = r14.f13595a
            if (r0 == 0) goto L_0x0081
            androidx.lifecycle.LifecycleCoroutineScope r0 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r0)
            r8 = r0
            goto L_0x0082
        L_0x0081:
            r8 = r2
        L_0x0082:
            if (r8 == 0) goto L_0x0095
            kotlinx.coroutines.Dispatchers r0 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.ExecutorCoroutineDispatcher r9 = com.oplus.aiunit.vision.tfj.h(r0)
            r10 = 0
            com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController$e r11 = new com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController$e
            r11.<init>(r7, r14, r2)
            r12 = 2
            r13 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)
        L_0x0095:
            return
        L_0x0096:
            com.oplus.aiunit.vision.kg8.G(r3, r1, r5)
            r4.b = r7
            com.oplus.aiunit.vision.hga r14 = r14.f
            if (r14 == 0) goto L_0x00a2
            r14.r1()
        L_0x00a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController.g():void");
    }

    public final void h(boolean z, boolean z2) {
        kg8.b("OneTouchShareController", 3, x8b.a("[setOrUpdateConvertFormatConfig] isImageConvertFormat = ", z, " , isVideoConvertFormat = ", z2));
        m6k m6k = (m6k) this.p.getValue();
        m6k.c = z;
        m6k.d = z2;
    }

    public final void i(boolean z, boolean z2) {
        kg8.b("OneTouchShareController", 3, x8b.a("[setOrUpdateErasePrivacyConfig] isEraseLocation = ", z, " , isEraseShotInfo = ", z2));
        m6k m6k = (m6k) this.p.getValue();
        m6k.f7063a = z;
        m6k.b = z2;
    }

    public final void j(Set<fue> set) {
        Intrinsics.checkNotNullParameter(set, "pathSet");
        StringBuilder sb = new StringBuilder("[setOrUpdateSharePaths] pathSet size = ");
        sb.append(set.size());
        sb.append(" , isNfcContracting = ");
        al2.b(sb, this.m, "OneTouchShareController", 3);
        this.l = set;
        synchronized (this) {
            if (!this.m) {
                Unit unit = Unit.INSTANCE;
                g();
            }
        }
    }

    public final void k() {
        kg8.b("OneTouchShareController", 3, "[terminate]");
        if (csd.b(37)) {
            nna nna = this.h;
            if (nna != null) {
                nna.u();
            }
        } else {
            hga hga = this.f;
            if (hga != null) {
                hga.u();
            }
        }
        OShareServiceManager oShareServiceManager = this.g;
        if (oShareServiceManager != null) {
            oShareServiceManager.destroy();
        }
        this.g = null;
    }

    public final void l(boolean z) {
        u4c.a("[unRegisterShareEvent] isCloseAbility = ", z, "OneTouchShareController", 3);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new g(this, z, null), 2, null);
    }

    public final void m(boolean z, boolean z2) {
        Integer num;
        StringBuilder b2 = nx9.b("[updateNfcContractState] isNfcContracting = ", z, " , isNeedRestore = ", z2, ", pathSize = ");
        Set<fue> set = this.l;
        if (set != null) {
            num = Integer.valueOf(set.size());
        } else {
            num = null;
        }
        b2.append(num);
        kg8.b("OneTouchShareController", 3, b2.toString());
        synchronized (this) {
            this.m = z;
            if (!z && z2) {
                g();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        int i = a.f13596a[event.ordinal()];
        if (i == 1) {
            kg8.b("OneTouchShareController", 3, "[ON_RESUME] source = " + lifecycleOwner);
            OShareServiceManager oShareServiceManager = this.g;
            if (oShareServiceManager != null) {
                oShareServiceManager.resume();
            }
            g();
        } else if (i == 2) {
            kg8.b("OneTouchShareController", 3, "[ON_PAUSE] source = " + lifecycleOwner);
            OShareServiceManager oShareServiceManager2 = this.g;
            if (oShareServiceManager2 != null) {
                oShareServiceManager2.pause();
            }
        } else if (i != 3) {
            kg8.b("OneTouchShareController", 3, "[onStateChanged] source = " + lifecycleOwner + " , event = " + event);
        } else {
            kg8.b("OneTouchShareController", 3, "[ON_STOP] source = " + lifecycleOwner);
            l(false);
        }
    }

    public /* synthetic */ OneTouchShareController(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, iwh iwh, OShareServiceManager oShareServiceManager, int i) {
        this((i & 1) != 0 ? null : fragmentActivity, (i & 2) != 0 ? null : lifecycleOwner, iwh, (i & 8) != 0 ? null : oShareServiceManager, (i & 16) != 0 ? tbe.INSTANCE : null);
    }
}
