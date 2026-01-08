package com.oplus.gallery.addon.oshare;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.q8j;
import com.oplus.aiunit.vision.xdo;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.Constants;
import com.oplus.oshare.IOplusOshareCallback;
import com.oplus.oshare.IOplusOshareInitListener;
import com.oplus.oshare.IOplusOshareService;
import com.oplus.oshare.OplusOshareDevice;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OShareServiceUtil.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 02\u00020\u0001:\u00010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0014\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J\u0006\u0010\u001e\u001a\u00020\u0018J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\u0014H\u0016J\b\u0010\"\u001a\u00020\u0018H\u0016J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0012H\u0016J\b\u0010%\u001a\u00020\u0018H\u0002J\b\u0010&\u001a\u00020\u0018H\u0016J\b\u0010'\u001a\u00020\u0018H\u0016J\u0018\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001aH\u0016J\b\u0010,\u001a\u00020\u0018H\u0016J\u0010\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u0014H\u0016J\u0010\u0010/\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0012H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/oplus/gallery/addon/oshare/OShareServiceUtil;", "Lcom/oplus/oshare/IOplusOshareService$Stub;", "mContext", "Landroid/content/Context;", "mInitListener", "Lcom/oplus/oshare/IOplusOshareInitListener;", "(Landroid/content/Context;Lcom/oplus/oshare/IOplusOshareInitListener;)V", "binder", "Landroid/os/IBinder;", "deathRecipient", "Landroid/os/IBinder$DeathRecipient;", "getDeathRecipient", "()Landroid/os/IBinder$DeathRecipient;", "deathRecipient$delegate", "Lkotlin/Lazy;", "oService", "Lcom/oplus/oshare/IOplusOshareService;", "oShareCallback", "Lcom/oplus/oshare/IOplusOshareCallback;", "serviceConnected", "", "serviceConnection", "Landroid/content/ServiceConnection;", "cancelTask", "", "device", "Lcom/oplus/oshare/OplusOshareDevice;", "getOShareServiceInfo", "Lkotlin/Pair;", "", "initShareEngine", "isPackageExist", "packageName", "isSendOn", Action.LIFE_CIRCLE_VALUE_PAUSE, "registerCallback", Constants.METHOD_CALLBACK, "release", Action.LIFE_CIRCLE_VALUE_RESUME, "scan", "sendData", Constants.MessagerConstants.INTENT_KEY, "Landroid/content/Intent;", TypedValues.AttributesType.S_TARGET, Action.LIFE_CIRCLE_VALUE_STOP, "switchSend", "isOn", "unregisterCallback", "Companion", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOShareServiceUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OShareServiceUtil.kt\ncom/oplus/gallery/addon/oshare/OShareServiceUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1#2:302\n*E\n"})
/* loaded from: classes6.dex */
public final class OShareServiceUtil extends IOplusOshareService.Stub {
    public static final Companion Companion = new Companion(null);
    private static final String OSHARE_ACTION_CLIENT = "com.coloros.oshare.OShareClient";
    private static final String OSHARE_OP_ACTION_CLIENT = "com.oplus.oshare.OShareClient";
    private static final String OSHARE_OP_PACKAGE_NAME = "com.oneplus.oshare";
    private static final String OSHARE_PACKAGE_NAME = "com.coloros.oshare";
    private static final String TAG = "OShareServiceUtil";
    private static final String TEXT_EMPTY = "";
    private IBinder binder;
    private final Context mContext;
    private IOplusOshareInitListener mInitListener;
    private IOplusOshareService oService;
    private final IOplusOshareCallback oShareCallback;
    private volatile boolean serviceConnected;
    private final Lazy deathRecipient$delegate = LazyKt.lazy(new OShareServiceUtil$deathRecipient$2(this));
    private final ServiceConnection serviceConnection = new ServiceConnection(this) { // from class: com.oplus.gallery.addon.oshare.OShareServiceUtil$serviceConnection$1
        final /* synthetic */ OShareServiceUtil this$0;

        {
            this.this$0 = r1;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Object obj;
            Intrinsics.checkNotNullParameter(componentName, "name");
            Intrinsics.checkNotNullParameter(iBinder, NotificationCompat.CATEGORY_SERVICE);
            this.this$0.serviceConnected = true;
            OShareServiceUtil oShareServiceUtil = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                IOplusOshareService asInterface = IOplusOshareService.Stub.asInterface(iBinder);
                Intrinsics.checkNotNull(asInterface, "null cannot be cast to non-null type com.oplus.oshare.IOplusOshareService");
                oShareServiceUtil.oService = asInterface;
                q8j.e("OShareServiceUtil", "[onServiceConnected] oService= " + oShareServiceUtil.oService + " , mInitListener = " + oShareServiceUtil.mInitListener);
                IOplusOshareInitListener iOplusOshareInitListener = oShareServiceUtil.mInitListener;
                if (iOplusOshareInitListener != null) {
                    iOplusOshareInitListener.onShareInit();
                }
                IOplusOshareService iOplusOshareService = oShareServiceUtil.oService;
                if (iOplusOshareService != null) {
                    iOplusOshareService.registerCallback(oShareServiceUtil.oShareCallback);
                    iOplusOshareService.scan();
                }
                oShareServiceUtil.binder = iBinder;
                iBinder.linkToDeath(oShareServiceUtil.getDeathRecipient(), 0);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                q8j.f("OShareServiceUtil", "Exception of onServiceConnected ", r3);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "name");
            this.this$0.serviceConnected = false;
            q8j.e("OShareServiceUtil", "[onServiceDisconnected] oService= " + this.this$0.oService + " , mInitListener = " + this.this$0.mInitListener);
            this.this$0.release();
            this.this$0.mInitListener = null;
        }
    };

    /* compiled from: OShareServiceUtil.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/addon/oshare/OShareServiceUtil$Companion;", "", "()V", "OSHARE_ACTION_CLIENT", "", "OSHARE_OP_ACTION_CLIENT", "OSHARE_OP_PACKAGE_NAME", "OSHARE_PACKAGE_NAME", "TAG", "TEXT_EMPTY", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public OShareServiceUtil(Context context, IOplusOshareInitListener iOplusOshareInitListener) {
        Intrinsics.checkNotNullParameter(context, "mContext");
        this.mContext = context;
        this.mInitListener = iOplusOshareInitListener;
    }

    /* access modifiers changed from: private */
    public final IBinder.DeathRecipient getDeathRecipient() {
        return (IBinder.DeathRecipient) this.deathRecipient$delegate.getValue();
    }

    private final Pair<String, String> getOShareServiceInfo() {
        String str;
        String[] strArr = {OSHARE_PACKAGE_NAME, OSHARE_OP_PACKAGE_NAME};
        int i = 0;
        while (true) {
            if (i >= 2) {
                str = null;
                break;
            }
            str = strArr[i];
            if (isPackageExist(str)) {
                break;
            }
            i++;
        }
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        if (Intrinsics.areEqual(str, OSHARE_PACKAGE_NAME)) {
            str2 = OSHARE_ACTION_CLIENT;
        } else if (Intrinsics.areEqual(str, OSHARE_OP_PACKAGE_NAME)) {
            str2 = OSHARE_OP_ACTION_CLIENT;
        }
        return new Pair<>(str, str2);
    }

    private final boolean isPackageExist(String str) {
        Boolean bool;
        try {
            Result.Companion companion = Result.Companion;
            boolean z = false;
            if (this.mContext.getPackageManager().getPackageInfo(str, 0) != null) {
                z = true;
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(bool);
        if (r3 != null) {
            q8j.f(TAG, "[isPackageExist] Package not exist : ", r3);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    /* access modifiers changed from: private */
    public final void release() {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            IBinder iBinder = this.binder;
            if (iBinder != null) {
                iBinder.unlinkToDeath(getDeathRecipient(), 0);
            }
            IOplusOshareInitListener iOplusOshareInitListener = this.mInitListener;
            if (iOplusOshareInitListener != null) {
                iOplusOshareInitListener.onShareUninit();
            }
            IOplusOshareService iOplusOshareService = this.oService;
            if (iOplusOshareService != null) {
                iOplusOshareService.unregisterCallback(this.oShareCallback);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            q8j.f(TAG, "Exception of release ", r1);
        }
        this.binder = null;
        this.oService = null;
    }

    public void cancelTask(OplusOshareDevice oplusOshareDevice) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(oplusOshareDevice, "device");
        q8j.e(TAG, "[cancelTask] device = " + oplusOshareDevice);
        try {
            Result.Companion companion = Result.Companion;
            IOplusOshareService iOplusOshareService = this.oService;
            if (iOplusOshareService != null) {
                iOplusOshareService.cancelTask(oplusOshareDevice);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f(TAG, "Exception of cancelTask ", r2);
        }
    }

    public final void initShareEngine() {
        boolean z;
        Pair<String, String> oShareServiceInfo = getOShareServiceInfo();
        String first = oShareServiceInfo.getFirst();
        String second = oShareServiceInfo.getSecond();
        boolean z2 = false;
        if (first.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (second.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                StringBuilder a2 = xdo.a("[initShareEngine] packageName = ", first, " , action = ", second, " , serviceConnected = ");
                a2.append(this.serviceConnected);
                q8j.e(TAG, a2.toString());
                if (!this.serviceConnected) {
                    Intent intent = new Intent(second);
                    intent.setPackage(first);
                    this.mContext.bindService(intent, this.serviceConnection, 1);
                    return;
                }
                return;
            }
        }
        q8j.f(TAG, "[initShareEngine] Error : PackageName or action is null!", null);
    }

    public boolean isSendOn() {
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            IOplusOshareService iOplusOshareService = this.oService;
            if (iOplusOshareService != null) {
                z = iOplusOshareService.isSendOn();
            } else {
                z = false;
            }
            q8j.e(TAG, "[isSendOn] isSendOn = " + z + ' ');
            return z;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Object r4 = Result.m99constructorimpl(ResultKt.createFailure(th));
            Throwable r1 = Result.m102exceptionOrNullimpl(r4);
            if (r1 != null) {
                q8j.f(TAG, "Exception of isSendOn ", r1);
            }
            if (Result.m105isFailureimpl(r4)) {
                r4 = null;
            }
            Void r42 = (Void) r4;
            return false;
        }
    }

    public void pause() {
        Object obj;
        Unit unit;
        q8j.e(TAG, "[pause] serviceConnected = " + this.serviceConnected + " , serviceConnection = " + this.serviceConnection);
        try {
            Result.Companion companion = Result.Companion;
            IOplusOshareService iOplusOshareService = this.oService;
            if (iOplusOshareService != null) {
                iOplusOshareService.pause();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f(TAG, "Exception of pause ", r2);
        }
    }

    public void registerCallback(IOplusOshareCallback iOplusOshareCallback) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(iOplusOshareCallback, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
        q8j.e(TAG, "[registerCallback] callback = " + iOplusOshareCallback);
        try {
            Result.Companion companion = Result.Companion;
            IOplusOshareService iOplusOshareService = this.oService;
            if (iOplusOshareService != null) {
                iOplusOshareService.registerCallback(iOplusOshareCallback);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f(TAG, "Exception of registerCallback ", r2);
        }
    }

    public void resume() {
        Object obj;
        Unit unit;
        q8j.e(TAG, "[resume] serviceConnected = " + this.serviceConnected + " , serviceConnection = " + this.serviceConnection);
        try {
            Result.Companion companion = Result.Companion;
            IOplusOshareService iOplusOshareService = this.oService;
            if (iOplusOshareService != null) {
                iOplusOshareService.resume();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f(TAG, "Exception of resume ", r2);
        }
    }

    public void scan() {
        Object obj;
        q8j.e(TAG, "[scan]");
        IOplusOshareService iOplusOshareService = this.oService;
        if (iOplusOshareService != null) {
            try {
                Result.Companion companion = Result.Companion;
                iOplusOshareService.scan();
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                q8j.f(TAG, "Exception of scan ", r2);
            }
        }
    }

    public void sendData(Intent intent, OplusOshareDevice oplusOshareDevice) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(oplusOshareDevice, TypedValues.AttributesType.S_TARGET);
        q8j.e(TAG, "[sendData] intent = " + intent + " , target = " + oplusOshareDevice + ' ');
        try {
            Result.Companion companion = Result.Companion;
            IOplusOshareService iOplusOshareService = this.oService;
            if (iOplusOshareService != null) {
                iOplusOshareService.sendData(intent, oplusOshareDevice);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f(TAG, "Exception of sendData ", r2);
        }
    }

    public void stop() {
        Object obj;
        Object obj2;
        Unit unit;
        q8j.e(TAG, "[stop] serviceConnected = " + this.serviceConnected + " , serviceConnection = " + this.serviceConnection);
        try {
            Result.Companion companion = Result.Companion;
            IOplusOshareService iOplusOshareService = this.oService;
            if (iOplusOshareService != null) {
                iOplusOshareService.stop();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            q8j.f(TAG, "Exception of stop ", r0);
        }
        if (this.serviceConnected) {
            try {
                this.mContext.unbindService(this.serviceConnection);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj2);
            if (r3 != null) {
                q8j.f(TAG, "Exception of unbindService ", r3);
            }
        }
    }

    public void switchSend(boolean z) {
        Object obj;
        Unit unit;
        q8j.e(TAG, "[switchSend] isOn = " + z);
        try {
            Result.Companion companion = Result.Companion;
            IOplusOshareService iOplusOshareService = this.oService;
            if (iOplusOshareService != null) {
                iOplusOshareService.switchSend(z);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f(TAG, "Exception of switchSend ", r2);
        }
    }

    public void unregisterCallback(IOplusOshareCallback iOplusOshareCallback) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(iOplusOshareCallback, com.oplus.channel.client.utils.Constants.METHOD_CALLBACK);
        q8j.e(TAG, "[unregisterCallback] callback = " + iOplusOshareCallback);
        try {
            Result.Companion companion = Result.Companion;
            IOplusOshareService iOplusOshareService = this.oService;
            if (iOplusOshareService != null) {
                iOplusOshareService.unregisterCallback(iOplusOshareCallback);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            q8j.f(TAG, "Exception of unregisterCallback ", r2);
        }
    }
}
