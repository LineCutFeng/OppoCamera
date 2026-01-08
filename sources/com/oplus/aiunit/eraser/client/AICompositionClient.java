package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.callback.IProcessCallback;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.client.AICompositionClient$messenger$2;
import com.oplus.aiunit.eraser.client.AICompositionClient$stopProcessCallback$2;
import com.oplus.aiunit.eraser.data.AICompositionResult;
import com.oplus.aiunit.eraser.detector.AICompositionDetector;
import com.oplus.aiunit.eraser.slot.AICompositionOutputSlot;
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
public final class AICompositionClient extends AIConnector<BitmapInputSlot, AICompositionOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public AICompositionCallback f1625a;
    public final List<String> b = Collections.synchronizedList(new ArrayList());
    public String c = "";
    public final Lazy d = LazyKt.lazy(new Function0<AICompositionClient$messenger$2.AnonymousClass1>(this) { // from class: com.oplus.aiunit.eraser.client.AICompositionClient$messenger$2

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AICompositionClient f1627a;

        {
            this.f1627a = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final AICompositionClient aICompositionClient = this.f1627a;
            return new IAIMessenger.Stub() { // from class: com.oplus.aiunit.eraser.client.AICompositionClient$messenger$2.1
                /* JADX WARNING: Code restructure failed: missing block: B:13:0x010c, code lost:
                    if (r8 != null) goto L_0x013d;
                 */
                @Override // com.oplus.aiunit.core.callback.IAIMessenger
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public int send(com.oplus.aiunit.core.FramePackage r9) {
                    /*
                    // Method dump skipped, instructions count: 324
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.eraser.client.AICompositionClient$messenger$2.AnonymousClass1.send(com.oplus.aiunit.core.FramePackage):int");
                }
            };
        }
    });
    public AtomicBoolean e = new AtomicBoolean(false);
    public final Lazy f = LazyKt.lazy(new Function0<AICompositionClient$stopProcessCallback$2.AnonymousClass1>(this) { // from class: com.oplus.aiunit.eraser.client.AICompositionClient$stopProcessCallback$2

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AICompositionClient f1629a;

        {
            this.f1629a = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AnonymousClass1 invoke() {
            final AICompositionClient aICompositionClient = this.f1629a;
            return new IProcessCallback.Stub() { // from class: com.oplus.aiunit.eraser.client.AICompositionClient$stopProcessCallback$2.1
                @Override // com.oplus.aiunit.core.callback.IProcessCallback
                public String name() {
                    return "stop_process_callback";
                }

                @Override // com.oplus.aiunit.core.callback.IProcessCallback
                public int onCallback(ParamPackage paramPackage) {
                    Intrinsics.checkNotNullParameter(paramPackage, "paramPackage");
                    return AICompositionClient.access$getProcessCancelControl$p(aICompositionClient).get() ? 1 : 0;
                }
            };
        }
    });

    /* loaded from: classes6.dex */
    public final class AICompositionAction implements AIConnector.Action<ErrorCode> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1626a;
        public AICompositionCallback b;
        public int c;
        public boolean d = true;
        public boolean e;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public AICompositionAction() {
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public ErrorCode failure(ErrorCode errorCode, String str) {
            Intrinsics.checkNotNullParameter(errorCode, "code");
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            AILog.e(AICompositionClient.this.getTAG(), "SDK method: failure()");
            AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            AICompositionCallback aICompositionCallback = AICompositionClient.this.f1625a;
            if (aICompositionCallback != null) {
                AICompositionResult aICompositionResult = new AICompositionResult();
                aICompositionResult.setCode(errorCode.value());
                aICompositionResult.setMessage(str);
                aICompositionCallback.onComposeResult(aICompositionResult);
            }
            return errorCode;
        }

        public final Bitmap getBitmap() {
            return this.f1626a;
        }

        public final AICompositionCallback getCallback() {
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
            AILog.i(AICompositionClient.this.getTAG(), "SDK method: run()");
            Bitmap bitmap = this.f1626a;
            if (bitmap == null) {
                AICompositionCallback aICompositionCallback = AICompositionClient.this.f1625a;
                if (aICompositionCallback != null) {
                    AICompositionResult aICompositionResult = new AICompositionResult();
                    aICompositionResult.setCode(ErrorCode.kErrorInvalidParam.value());
                    aICompositionResult.setMessage("source bitmap is empty.");
                    aICompositionCallback.onComposeResult(aICompositionResult);
                }
                return ErrorCode.kErrorInvalidParam;
            }
            AICompositionClient aICompositionClient = AICompositionClient.this;
            bitmap.getColorSpace();
            aICompositionClient.getClass();
            String tag = AICompositionClient.this.getTAG();
            String simpleString = InpaintClientKt.toSimpleString(bitmap);
            AILog.i(tag, "process bitmap = " + simpleString);
            String tag2 = AICompositionClient.this.getTAG();
            int i = this.c;
            boolean z = this.d;
            boolean z2 = this.e;
            AILog.i(tag2, "tiltVersion = " + i + ", tiltXEnable = " + z + ", tiltYEnable = " + z2);
            FrameInputSlot createInputSlot = AICompositionClient.this.getDetector().createInputSlot();
            Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
            if (bitmapInputSlot.setValue(bitmap, true, true) == 0) {
                String access$createMessageId = AICompositionClient.access$createMessageId(AICompositionClient.this);
                AICompositionClient.this.c = access$createMessageId;
                String tag3 = AICompositionClient.this.getTAG();
                String str = AICompositionClient.this.c;
                AILog.i(tag3, "resultId = " + str);
                AICompositionClient.this.b.add(access$createMessageId);
                bitmapInputSlot.setCustomParam("key_source_session_id", access$createMessageId);
                bitmapInputSlot.setCustomParam("tiltVersion", String.valueOf(this.c));
                bitmapInputSlot.setCustomParam("tiltXEnable", String.valueOf(this.d));
                bitmapInputSlot.setCustomParam("tiltYEnable", String.valueOf(this.e));
                bitmapInputSlot.setProcessCallback(AICompositionClient.access$getStopProcessCallback(AICompositionClient.this));
                bitmapInputSlot.setMessenger(AICompositionClient.access$getMessenger(AICompositionClient.this));
                FrameOutputSlot createOutputSlot = AICompositionClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                ErrorCode process = AICompositionClient.this.getDetector().process(bitmapInputSlot, (AICompositionOutputSlot) createOutputSlot);
                String tag4 = AICompositionClient.this.getTAG();
                AILog.i(tag4, "errorCode = " + process);
                Intrinsics.checkNotNull(process);
                return process;
            }
            AICompositionCallback aICompositionCallback2 = AICompositionClient.this.f1625a;
            if (aICompositionCallback2 != null) {
                AICompositionResult aICompositionResult2 = new AICompositionResult();
                aICompositionResult2.setCode(ErrorCode.kErrorProcessFail.value());
                aICompositionResult2.setMessage("set bitmap to share memory failed.");
                aICompositionCallback2.onComposeResult(aICompositionResult2);
            }
            return ErrorCode.kErrorProcessFail;
        }

        public final void setBitmap(Bitmap bitmap) {
            this.f1626a = bitmap;
        }

        public final void setCallback(AICompositionCallback aICompositionCallback) {
            this.b = aICompositionCallback;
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
    public AICompositionClient(Context context) {
        super(context, new AICompositionDetector(context), "AICompositionClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final String access$createMessageId(AICompositionClient aICompositionClient) {
        aICompositionClient.getClass();
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        return uuid;
    }

    public static final IAIMessenger access$getMessenger(AICompositionClient aICompositionClient) {
        return (IAIMessenger) aICompositionClient.d.getValue();
    }

    public static final IProcessCallback access$getStopProcessCallback(AICompositionClient aICompositionClient) {
        return (IProcessCallback) aICompositionClient.f.getValue();
    }

    public static /* synthetic */ ErrorCode process$default(AICompositionClient aICompositionClient, Bitmap bitmap, AICompositionCallback aICompositionCallback, int i, boolean z, boolean z2, int i2, Object obj) {
        int i3;
        boolean z3;
        if ((i2 & 2) != 0) {
            aICompositionCallback = null;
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
        return aICompositionClient.process(bitmap, aICompositionCallback, i3, z, z3);
    }

    public final ErrorCode process(Bitmap bitmap, AICompositionCallback aICompositionCallback, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String tag = getTAG();
        int unstableRunningType = getDetector().getUnstableRunningType();
        AILog.i(tag, "process runType = " + unstableRunningType);
        this.e.set(false);
        this.b.clear();
        this.f1625a = aICompositionCallback;
        this.c = "";
        AICompositionAction aICompositionAction = new AICompositionAction();
        aICompositionAction.setBitmap(bitmap);
        aICompositionAction.setCallback(aICompositionCallback);
        aICompositionAction.setTiltVersion(i);
        aICompositionAction.setTiltXEnable(z);
        aICompositionAction.setTiltYEnable(z2);
        ErrorCode errorCode = (ErrorCode) runAction(aICompositionAction);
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
