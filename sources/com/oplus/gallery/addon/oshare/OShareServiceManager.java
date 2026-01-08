package com.oplus.gallery.addon.oshare;

import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.q8j;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import com.oplus.oshare.IOplusOshareInitListener;
import com.oplus.oshare.OplusOshareDevice;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;

/* compiled from: OShareServiceManager.kt */
@Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0010\u0018\u0000 &2\u00020\u0001:\u0002&'B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u000eJ\u0006\u0010\u0019\u001a\u00020\u0017J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001bH\u0002J\u0006\u0010\u001f\u001a\u00020\u0017J\u000e\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"J\u0016\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001cJ\u000e\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/oplus/gallery/addon/oshare/OShareServiceManager;", "", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;)V", com.oplus.channel.client.utils.Constants.METHOD_CALLBACK, "Lcom/oplus/gallery/addon/oshare/OShareServiceManager$ICallback;", "getCallback", "()Lcom/oplus/gallery/addon/oshare/OShareServiceManager$ICallback;", "setCallback", "(Lcom/oplus/gallery/addon/oshare/OShareServiceManager$ICallback;)V", "isInitiated", "", "oShareCallback", "com/oplus/gallery/addon/oshare/OShareServiceManager$oShareCallback$1", "Lcom/oplus/gallery/addon/oshare/OShareServiceManager$oShareCallback$1;", "oShareInitListener", "Lcom/oplus/oshare/IOplusOshareInitListener;", "oShareServiceUtil", "Lcom/oplus/gallery/addon/oshare/OShareServiceUtil;", Action.LIFE_CIRCLE_VALUE_DESTROY, "", "isSendOn", Action.LIFE_CIRCLE_VALUE_PAUSE, "repackageDeviceInfo", "", "Lcom/oplus/gallery/addon/oshare/OplusOshareDeviceWrapper;", "deviceList", "Lcom/oplus/oshare/OplusOshareDevice;", Action.LIFE_CIRCLE_VALUE_RESUME, "sendData", Constants.MessagerConstants.INTENT_KEY, "Landroid/content/Intent;", "device", "switchSend", "isOn", "Companion", "ICallback", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OShareServiceManager {
    private static final String DISPATCHER_NAME_SINGLE_UN_BUSY = "singleUnBusy-OShareManager";
    private static final String TAG = "OShareServiceManager";
    private ICallback callback;
    private boolean isInitiated;
    private final OShareServiceManager$oShareCallback$1 oShareCallback = new OShareServiceManager$oShareCallback$1(this);
    private final IOplusOshareInitListener oShareInitListener;
    private final OShareServiceUtil oShareServiceUtil;
    private final CoroutineScope scope;
    public static final Companion Companion = new Companion(null);
    private static final Lazy<ExecutorCoroutineDispatcher> SINGLE_UN_BUSY$delegate = LazyKt.lazy(OShareServiceManager$Companion$SINGLE_UN_BUSY$2.INSTANCE);

    /* compiled from: OShareServiceManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.oplus.gallery.addon.oshare.OShareServiceManager$1", f = "OShareServiceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nOShareServiceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OShareServiceManager.kt\ncom/oplus/gallery/addon/oshare/OShareServiceManager$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,249:1\n31#2,6:250\n*S KotlinDebug\n*F\n+ 1 OShareServiceManager.kt\ncom/oplus/gallery/addon/oshare/OShareServiceManager$1\n*L\n94#1:250,6\n*E\n"})
    /* renamed from: com.oplus.gallery.addon.oshare.OShareServiceManager$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OShareServiceManager this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                OShareServiceManager oShareServiceManager = this.this$0;
                long nanoTime = System.nanoTime();
                oShareServiceManager.oShareServiceUtil.initShareEngine();
                long nanoTime2 = System.nanoTime() - nanoTime;
                q8j.e(OShareServiceManager.TAG, "[init] initShareEngine consume=" + nanoTime2 + "ns");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OShareServiceManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001f\u0010\u0006\u001a\u00020\u0007*\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/addon/oshare/OShareServiceManager$Companion;", "", "()V", "DISPATCHER_NAME_SINGLE_UN_BUSY", "", "TAG", "SINGLE_UN_BUSY", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Dispatchers;", "getSINGLE_UN_BUSY", "(Lkotlinx/coroutines/Dispatchers;)Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "SINGLE_UN_BUSY$delegate", "Lkotlin/Lazy;", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final ExecutorCoroutineDispatcher getSINGLE_UN_BUSY(Dispatchers dispatchers) {
            return (ExecutorCoroutineDispatcher) OShareServiceManager.SINGLE_UN_BUSY$delegate.getValue();
        }

        private Companion() {
        }
    }

    /* compiled from: OShareServiceManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/addon/oshare/OShareServiceManager$ICallback;", "", "onDeviceChanged", "", "devices", "", "Lcom/oplus/gallery/addon/oshare/OplusOshareDeviceWrapper;", "onSendSwitchChanged", "isOn", "", "onShareInit", "onShareUninit", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public interface ICallback {
        void onDeviceChanged(List<OplusOshareDeviceWrapper> list);

        void onSendSwitchChanged(boolean z);

        void onShareInit();

        void onShareUninit();
    }

    public OShareServiceManager(Context context, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        this.scope = coroutineScope;
        IOplusOshareInitListener oShareServiceManager$oShareInitListener$1 = new IOplusOshareInitListener.Stub(this) { // from class: com.oplus.gallery.addon.oshare.OShareServiceManager$oShareInitListener$1
            final /* synthetic */ OShareServiceManager this$0;

            {
                this.this$0 = r1;
            }

            public void onShareInit() {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0.scope, OShareServiceManager.Companion.getSINGLE_UN_BUSY(Dispatchers.INSTANCE), null, new OShareServiceManager$oShareInitListener$1$onShareInit$1(this.this$0, null), 2, null);
            }

            public void onShareUninit() {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0.scope, OShareServiceManager.Companion.getSINGLE_UN_BUSY(Dispatchers.INSTANCE), null, new OShareServiceManager$oShareInitListener$1$onShareUninit$1(this.this$0, null), 2, null);
            }
        };
        this.oShareInitListener = oShareServiceManager$oShareInitListener$1;
        this.oShareServiceUtil = new OShareServiceUtil(context, oShareServiceManager$oShareInitListener$1);
        Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Companion.getSINGLE_UN_BUSY(Dispatchers.INSTANCE), null, new AnonymousClass1(this, null), 2, null);
    }

    /* access modifiers changed from: private */
    public final List<OplusOshareDeviceWrapper> repackageDeviceInfo(List<? extends OplusOshareDevice> list) {
        q8j.e(TAG, "[repackageDeviceInfo] deviceList = " + list);
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (OplusOshareDevice oplusOshareDevice : list) {
            arrayList.add(new OplusOshareDeviceWrapper(oplusOshareDevice));
        }
        return arrayList;
    }

    public final void destroy() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.scope, Companion.getSINGLE_UN_BUSY(Dispatchers.INSTANCE), null, new OShareServiceManager$destroy$1(this, null), 2, null);
    }

    public final ICallback getCallback() {
        return this.callback;
    }

    public final boolean isSendOn() {
        return this.oShareServiceUtil.isSendOn();
    }

    public final void pause() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.scope, Companion.getSINGLE_UN_BUSY(Dispatchers.INSTANCE), null, new OShareServiceManager$pause$1(this, null), 2, null);
    }

    public final void resume() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.scope, Companion.getSINGLE_UN_BUSY(Dispatchers.INSTANCE), null, new OShareServiceManager$resume$1(this, null), 2, null);
    }

    public final void sendData(Intent intent, OplusOshareDeviceWrapper oplusOshareDeviceWrapper) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(oplusOshareDeviceWrapper, "device");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.scope, Companion.getSINGLE_UN_BUSY(Dispatchers.INSTANCE), null, new OShareServiceManager$sendData$1(this, intent, oplusOshareDeviceWrapper, null), 2, null);
    }

    public final void setCallback(ICallback iCallback) {
        this.callback = iCallback;
    }

    public final void switchSend(boolean z) {
        if (this.oShareServiceUtil.isSendOn() != z) {
            this.oShareServiceUtil.switchSend(z);
        }
    }

    public final void sendData(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.scope, Companion.getSINGLE_UN_BUSY(Dispatchers.INSTANCE), null, new OShareServiceManager$sendData$2(this, intent, null), 2, null);
    }
}
