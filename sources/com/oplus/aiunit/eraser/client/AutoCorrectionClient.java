package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.callback.IProcessCallback;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.client.AutoCorrectionClient$messenger$2;
import com.oplus.aiunit.eraser.client.AutoCorrectionClient$stopProcessCallback$2;
import com.oplus.aiunit.eraser.data.AutoCorrectionResult;
import com.oplus.aiunit.eraser.detector.AutoCorrectionDetector;
import com.oplus.aiunit.eraser.slot.AutoCorrectionOutputSlot;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AutoCorrectionClient extends AIConnector<BitmapInputSlot, AutoCorrectionOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public AutoCorrectionCallback f1631a;
    public final List<String> b = Collections.synchronizedList(new ArrayList());
    public String c = "";
    public final Lazy d = LazyKt.lazy(new Function0<AutoCorrectionClient$messenger$2.AnonymousClass1>(this) { // from class: com.oplus.aiunit.eraser.client.AutoCorrectionClient$messenger$2

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AutoCorrectionClient f1633a;

        {
            this.f1633a = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final AutoCorrectionClient autoCorrectionClient = this.f1633a;
            return new IAIMessenger.Stub() { // from class: com.oplus.aiunit.eraser.client.AutoCorrectionClient$messenger$2.1
                /* JADX WARNING: Code restructure failed: missing block: B:13:0x012e, code lost:
                    if (r8 != null) goto L_0x015f;
                 */
                @Override // com.oplus.aiunit.core.callback.IAIMessenger
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public int send(com.oplus.aiunit.core.FramePackage r9) {
                    /*
                    // Method dump skipped, instructions count: 358
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.eraser.client.AutoCorrectionClient$messenger$2.AnonymousClass1.send(com.oplus.aiunit.core.FramePackage):int");
                }
            };
        }
    });
    public AtomicBoolean e = new AtomicBoolean(false);
    public final Lazy f = LazyKt.lazy(new Function0<AutoCorrectionClient$stopProcessCallback$2.AnonymousClass1>(this) { // from class: com.oplus.aiunit.eraser.client.AutoCorrectionClient$stopProcessCallback$2

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AutoCorrectionClient f1635a;

        {
            this.f1635a = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final AutoCorrectionClient autoCorrectionClient = this.f1635a;
            return new IProcessCallback.Stub() { // from class: com.oplus.aiunit.eraser.client.AutoCorrectionClient$stopProcessCallback$2.1
                @Override // com.oplus.aiunit.core.callback.IProcessCallback
                public String name() {
                    return "stop_process_callback";
                }

                @Override // com.oplus.aiunit.core.callback.IProcessCallback
                public int onCallback(ParamPackage paramPackage) {
                    Intrinsics.checkNotNullParameter(paramPackage, "paramPackage");
                    return AutoCorrectionClient.access$getProcessCancelControl$p(autoCorrectionClient).get() ? 1 : 0;
                }
            };
        }
    });

    /* loaded from: classes6.dex */
    public final class AutoCorrectionAction implements AIConnector.Action<ErrorCode> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1632a;
        public AutoCorrectionCallback b;
        public int c;
        public boolean d = true;
        public boolean e;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public AutoCorrectionAction() {
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public ErrorCode failure(ErrorCode errorCode, String str) {
            Intrinsics.checkNotNullParameter(errorCode, "code");
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            AILog.e(AutoCorrectionClient.this.getTAG(), "SDK method: failure()");
            AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            AutoCorrectionCallback autoCorrectionCallback = AutoCorrectionClient.this.f1631a;
            if (autoCorrectionCallback != null) {
                AutoCorrectionResult autoCorrectionResult = new AutoCorrectionResult();
                autoCorrectionResult.setCode(errorCode.value());
                autoCorrectionResult.setMessage(str);
                autoCorrectionCallback.onCorrectionResult(autoCorrectionResult);
            }
            return errorCode;
        }

        public final Bitmap getBitmap() {
            return this.f1632a;
        }

        public final AutoCorrectionCallback getCallback() {
            return this.b;
        }

        public final int getTiltVersion() {
            return this.c;
        }

        public final boolean getTiltXEnable() {
            return this.d;
        }

        public final boolean getTiltYEnable() {
            return this.e;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public ErrorCode run() {
            AILog.i(AutoCorrectionClient.this.getTAG(), "SDK method: run()");
            Bitmap bitmap = this.f1632a;
            if (bitmap == null) {
                AutoCorrectionCallback autoCorrectionCallback = AutoCorrectionClient.this.f1631a;
                if (autoCorrectionCallback != null) {
                    AutoCorrectionResult autoCorrectionResult = new AutoCorrectionResult();
                    autoCorrectionResult.setCode(ErrorCode.kErrorInvalidParam.value());
                    autoCorrectionResult.setMessage("source bitmap is empty.");
                    autoCorrectionCallback.onCorrectionResult(autoCorrectionResult);
                }
                return ErrorCode.kErrorInvalidParam;
            }
            AutoCorrectionClient autoCorrectionClient = AutoCorrectionClient.this;
            bitmap.getColorSpace();
            autoCorrectionClient.getClass();
            String tag = AutoCorrectionClient.this.getTAG();
            String simpleString = InpaintClientKt.toSimpleString(bitmap);
            AILog.i(tag, "process bitmap " + simpleString);
            String tag2 = AutoCorrectionClient.this.getTAG();
            int i = this.c;
            boolean z = this.d;
            boolean z2 = this.e;
            AILog.i(tag2, "tiltVersion = " + i + ", tiltXEnable = " + z + ", tiltYEnable = " + z2);
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) AutoCorrectionClient.this.getDetector().createInputSlot();
            if (bitmapInputSlot.setValue(bitmap, true, true) == 0) {
                String access$createMessageId = AutoCorrectionClient.access$createMessageId(AutoCorrectionClient.this);
                AutoCorrectionClient.this.c = access$createMessageId;
                String tag3 = AutoCorrectionClient.this.getTAG();
                String str = AutoCorrectionClient.this.c;
                AILog.i(tag3, "resultId = " + str);
                AutoCorrectionClient.this.b.add(access$createMessageId);
                bitmapInputSlot.setCustomParam("key_source_session_id", access$createMessageId);
                bitmapInputSlot.setCustomParam("tiltVersion", String.valueOf(this.c));
                bitmapInputSlot.setCustomParam("tiltXEnable", String.valueOf(this.d));
                bitmapInputSlot.setCustomParam("tiltYEnable", String.valueOf(this.e));
                bitmapInputSlot.setProcessCallback(AutoCorrectionClient.access$getStopProcessCallback(AutoCorrectionClient.this));
                bitmapInputSlot.setMessenger(AutoCorrectionClient.access$getMessenger(AutoCorrectionClient.this));
                ErrorCode process = AutoCorrectionClient.this.getDetector().process(bitmapInputSlot, (AutoCorrectionOutputSlot) AutoCorrectionClient.this.getDetector().createOutputSlot());
                String tag4 = AutoCorrectionClient.this.getTAG();
                AILog.i(tag4, "errorCode = " + process);
                Intrinsics.checkNotNull(process);
                return process;
            }
            AutoCorrectionCallback autoCorrectionCallback2 = AutoCorrectionClient.this.f1631a;
            if (autoCorrectionCallback2 != null) {
                AutoCorrectionResult autoCorrectionResult2 = new AutoCorrectionResult();
                autoCorrectionResult2.setCode(ErrorCode.kErrorProcessFail.value());
                autoCorrectionResult2.setMessage("set bitmap to share memory failed.");
                autoCorrectionCallback2.onCorrectionResult(autoCorrectionResult2);
            }
            return ErrorCode.kErrorProcessFail;
        }

        public final void setBitmap(Bitmap bitmap) {
            this.f1632a = bitmap;
        }

        public final void setCallback(AutoCorrectionCallback autoCorrectionCallback) {
            this.b = autoCorrectionCallback;
        }

        public final void setTiltVersion(int i) {
            this.c = i;
        }

        public final void setTiltXEnable(boolean z) {
            this.d = z;
        }

        public final void setTiltYEnable(boolean z) {
            this.e = z;
        }
    }

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AutoCorrectionClient(Context context) {
        super(context, new AutoCorrectionDetector(context), "AutoCorrectionClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final String access$createMessageId(AutoCorrectionClient autoCorrectionClient) {
        autoCorrectionClient.getClass();
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        return uuid;
    }

    public static final IAIMessenger access$getMessenger(AutoCorrectionClient autoCorrectionClient) {
        return (IAIMessenger) autoCorrectionClient.d.getValue();
    }

    public static final IProcessCallback access$getStopProcessCallback(AutoCorrectionClient autoCorrectionClient) {
        return (IProcessCallback) autoCorrectionClient.f.getValue();
    }

    public static /* synthetic */ ErrorCode process$default(AutoCorrectionClient autoCorrectionClient, Bitmap bitmap, AutoCorrectionCallback autoCorrectionCallback, int i, boolean z, boolean z2, int i2, Object obj) {
        int i3;
        boolean z3;
        if ((i2 & 2) != 0) {
            autoCorrectionCallback = null;
        }
        if ((i2 & 4) != 0) {
            i3 = 0;
        } else {
            i3 = i;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        if ((i2 & 16) != 0) {
            z3 = false;
        } else {
            z3 = z2;
        }
        return autoCorrectionClient.process(bitmap, autoCorrectionCallback, i3, z, z3);
    }

    public final ErrorCode process(Bitmap bitmap, AutoCorrectionCallback autoCorrectionCallback, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String tag = getTAG();
        int unstableRunningType = getDetector().getUnstableRunningType();
        AILog.i(tag, "process runType = " + unstableRunningType);
        this.e.set(false);
        this.b.clear();
        this.f1631a = autoCorrectionCallback;
        this.c = "";
        AutoCorrectionAction autoCorrectionAction = new AutoCorrectionAction();
        autoCorrectionAction.setBitmap(bitmap);
        autoCorrectionAction.setCallback(autoCorrectionCallback);
        autoCorrectionAction.setTiltVersion(i);
        autoCorrectionAction.setTiltXEnable(z);
        autoCorrectionAction.setTiltYEnable(z2);
        ErrorCode errorCode = (ErrorCode) runAction(autoCorrectionAction);
        if (errorCode == null) {
            return ErrorCode.kErrorProcessFail;
        }
        return errorCode;
    }

    @Override // com.oplus.aiunit.core.AIConnector
    public void stop() {
        AILog.i(getTAG(), "SDK method: stopProcess()");
        this.e.set(true);
        super.stop();
    }
}
