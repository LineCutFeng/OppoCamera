package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.SharedMemory;
import androidx.core.app.NotificationCompat;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.callback.Callback;
import com.oplus.aiunit.eraser.callback.LivePhotoEliminationCallback;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.eraser.detector.LivePhotoEliminationDetector;
import com.oplus.aiunit.eraser.request.LivePhotoEliminationRequest;
import com.oplus.aiunit.eraser.slot.LivePhotoEliminationInputSlot;
import com.oplus.aiunit.eraser.slot.LivePhotoEliminationOutputSlot;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.oob;
import com.oplus.aiunit.vision.xr4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class LivePhotoEliminationClient extends AIConnector<LivePhotoEliminationInputSlot, LivePhotoEliminationOutputSlot> {
    public static final Companion Companion = new Companion(null);
    public static final String DETECTOR_NAME_KEY = "cloud_livephoto_elimination";
    public static final String SCENE_NAME_KEY = "ai_livephoto_elimination";

    /* renamed from: a  reason: collision with root package name */
    public SharedMemory f1656a;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public LivePhotoEliminationClient(Context context) {
        super(context, new LivePhotoEliminationDetector(context), "LivePhotoEliminationClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(FramePackage framePackage, Callback callback) {
        if (framePackage != null) {
            if (framePackage.getParamStr(RequestParamConstant.KEY_LIVEPHOTO_ELIMINATION_CALLBACK_TYPE).equals(RequestParamConstant.CALLBACK_METHOD_ONSUCCESS)) {
                AILog.i(getTAG(), "LIVEPHOTO handleInitResult onSuccess()");
                if (callback == null) {
                    return;
                }
            } else {
                String paramStr = framePackage.getParamStr("errorReason");
                boolean equals = paramStr.equals("toolkit has already init");
                String tag = getTAG();
                if (equals) {
                    AILog.i(tag, "LIVEPHOTO handleInitResult onSuccess() because toolkit has already init");
                    if (callback == null) {
                        return;
                    }
                } else {
                    AILog.i(tag, "LIVEPHOTO handleInitResult onError errorString:".concat(paramStr));
                    if (callback != null) {
                        callback.onError(paramStr);
                        return;
                    }
                    return;
                }
            }
            callback.onSuccess();
        }
    }

    public final void cancellivePhotoElimination(String str) {
        Intrinsics.checkNotNullParameter(str, SearchProtocol.ARG_REQUEST);
        AILog.i(getTAG(), "cancellivePhotoElimination()");
        a(str, (String) null, RequestParamConstant.METHOD_CANCEL_LIVEPHOTO_ELIMINATION);
    }

    public final void init(Context context, Callback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, Constants.METHOD_CALLBACK);
        AILog.init(context, true);
        AILog.i(getTAG(), "LIVEPHOTO LivePhotoEliminationClient initSDK()");
        if (!AISettings.isDetectAvailable(context, getDetectName(), null)) {
            AILog.i(getTAG(), "LIVEPHOTO LivePhotoEliminationClient isDetectAvailable not");
        }
        a((Object) null, callback, RequestParamConstant.METHOD_INIT_LIVEPHOTO_ELIMINATION);
    }

    public final void livePhotoElimination(LivePhotoEliminationRequest livePhotoEliminationRequest, LivePhotoEliminationCallback livePhotoEliminationCallback) {
        Intrinsics.checkNotNullParameter(livePhotoEliminationRequest, SearchProtocol.ARG_REQUEST);
        Intrinsics.checkNotNullParameter(livePhotoEliminationCallback, Constants.METHOD_CALLBACK);
        String tag = getTAG();
        int apiLevel = getDetector().getApiLevel();
        AILog.i(tag, "LIVEPHOTO livePhotoElimination() sdk version: " + apiLevel);
        a(livePhotoEliminationRequest, (LivePhotoEliminationRequest) livePhotoEliminationCallback, RequestParamConstant.METHOD_LIVEPHOTO_ELIMINATION);
    }

    public final void release() {
        AILog.i(getTAG(), "LivePhotoEliminationClient release()");
        a((Object) null, (Object) null, RequestParamConstant.METHOD_RELEASE_LIVEPHOTO_ELIMINATION);
    }

    public final void a(FramePackage framePackage, LivePhotoEliminationCallback livePhotoEliminationCallback) {
        AILog.i(getTAG(), "LIVEPHOTO handlelivePhotoEliminationResult");
        if (framePackage != null) {
            String paramStr = framePackage.getParamStr(RequestParamConstant.KEY_LIVEPHOTO_ELIMINATION_CALLBACK_TYPE);
            String str = null;
            if (paramStr.equals(RequestParamConstant.CALLBACK_METHOD_ONDATA)) {
                String paramStr2 = framePackage.getParamStr("package::json_source");
                framePackage.getBigDataMap();
                String tag = getTAG();
                AILog.i(tag, "LIVEPHOTO handlelivePhotoEliminationResult: " + paramStr2);
                String tag2 = getTAG();
                SharedMemory sharedMemory = this.f1656a;
                AILog.i(tag2, "LIVEPHOTO sharedMemory pre: " + sharedMemory);
                SharedMemory sharedMemory2 = this.f1656a;
                if (sharedMemory2 != null) {
                    sharedMemory2.close();
                }
                Object param = framePackage.getParamPackage().getParam("shareMemory");
                this.f1656a = param instanceof SharedMemory ? (SharedMemory) param : null;
                FrameUnit frameUnit = framePackage.getFrameUnit(0);
                frameUnit.setSharedMemory(this.f1656a);
                String tag3 = getTAG();
                String tag4 = frameUnit.getTag();
                AILog.i(tag3, "LIVEPHOTO frame_unit tag: " + tag4);
                Bitmap createBitmap = frameUnit.createBitmap();
                JsonObject asJsonObject = JsonParser.parseString(paramStr2).getAsJsonObject();
                JsonElement jsonElement = asJsonObject.get("reqId");
                if (jsonElement != null) {
                    str = jsonElement.getAsString();
                }
                int asInt = asJsonObject.get("imgType").getAsInt();
                int asInt2 = asJsonObject.get("estimatedTime").getAsInt();
                String tag5 = getTAG();
                StringBuilder b = xr4.b("LIVEPHOTO reqId:", str, " imgType:", asInt, ", estimatedTime:");
                b.append(asInt2);
                AILog.i(tag5, b.toString());
                String tag6 = getTAG();
                AILog.d(tag6, "LIVEPHOTO handlelivePhotoEliminationResult frame unit bitmap: " + createBitmap);
                AILog.i(getTAG(), "LIVEPHOTO handlelivePhotoEliminationResult onDataAvailable");
                if (livePhotoEliminationCallback != null) {
                    livePhotoEliminationCallback.onDataAvailable(createBitmap, str, asInt, asInt2);
                }
            } else if (paramStr.equals(RequestParamConstant.CALLBACK_METHOD_ONSTART)) {
                AILog.i(getTAG(), "LIVEPHOTO handlelivePhotoEliminationResult onStart");
                String paramStr3 = framePackage.getParamStr("requestId");
                if (livePhotoEliminationCallback != null) {
                    Intrinsics.checkNotNull(paramStr3);
                    livePhotoEliminationCallback.onStart(paramStr3);
                }
            } else if (paramStr.equals(RequestParamConstant.CALLBACK_METHOD_ONSTOP)) {
                AILog.i(getTAG(), "LIVEPHOTO handlelivePhotoEliminationResult onStop");
                if (livePhotoEliminationCallback != null) {
                    livePhotoEliminationCallback.onStop();
                }
            } else if (paramStr.equals(RequestParamConstant.CALLBACK_METHOD_ONFINISH)) {
                AILog.i(getTAG(), "LIVEPHOTO handlelivePhotoEliminationResult onfinish");
                try {
                    str = framePackage.getParamStr(RequestParamConstant.PARAM_KEY_LIVEPHOTO_STATUS);
                    AILog.i(getTAG(), "LIVEPHOTO handlelivePhotoEliminationResult pfd: null");
                    String tag7 = getTAG();
                    AILog.i(tag7, "LIVEPHOTO handlelivePhotoEliminationResult mStatus: " + str);
                    if (livePhotoEliminationCallback != null) {
                        livePhotoEliminationCallback.onFinished(str);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Exception e) {
                    String tag8 = this.getTAG();
                    AILog.i(tag8, "LIVEPHOTO handlelivePhotoEliminationResult onFinished catch:" + e);
                    if (livePhotoEliminationCallback != null) {
                        livePhotoEliminationCallback.onFinished(str);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            } else if (paramStr.equals(RequestParamConstant.CALLBACK_METHOD_ONERROR)) {
                String paramStr4 = framePackage.getParamStr("errorReason");
                String paramStr5 = framePackage.getParamStr("errorCode");
                Intrinsics.checkNotNullExpressionValue(paramStr5, "getParamStr(...)");
                int parseInt = Integer.parseInt(paramStr5);
                String tag9 = getTAG();
                AILog.i(tag9, "LIVEPHOTO handlelivePhotoEliminationResult onError errorCode:" + parseInt + ",errorString:" + paramStr4);
                if (livePhotoEliminationCallback != null) {
                    livePhotoEliminationCallback.onError(parseInt, paramStr4);
                }
            } else {
                AILog.i(getTAG(), "LIVEPHOTO  else default");
            }
        }
    }

    public final <T> void a(FramePackage framePackage, T t, String str) {
        LivePhotoEliminationCallback livePhotoEliminationCallback = null;
        String paramStr = framePackage != null ? framePackage.getParamStr(RequestParamConstant.KEY_LIVEPHOTO_ELIMINATION_METHOD) : null;
        if (!Intrinsics.areEqual(str, paramStr)) {
            AILog.e(getTAG(), "LIVEPHOTO handleResult() method not equals");
            return;
        }
        String tag = getTAG();
        AILog.i(tag, "LIVEPHOTO handleResult, methods: " + paramStr);
        int hashCode = paramStr.hashCode();
        if (hashCode == -1554104458) {
            paramStr.equals(RequestParamConstant.METHOD_RELEASE_LIVEPHOTO_ELIMINATION);
        } else if (hashCode != 1062240443) {
            if (hashCode == 1435232174 && paramStr.equals(RequestParamConstant.METHOD_LIVEPHOTO_ELIMINATION)) {
                if (t instanceof LivePhotoEliminationCallback) {
                    livePhotoEliminationCallback = (LivePhotoEliminationCallback) t;
                }
                a(framePackage, livePhotoEliminationCallback);
            }
        } else if (paramStr.equals(RequestParamConstant.METHOD_INIT_LIVEPHOTO_ELIMINATION)) {
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.oplus.aiunit.eraser.callback.Callback");
            a(framePackage, (Callback) t);
        }
    }

    public final <T> void a(String str, T t) {
        int i;
        String string;
        if (str != null) {
            try {
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    i = jSONObject.getInt("code");
                    string = jSONObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String tag = getTAG();
                    AILog.i(tag, "oSlot code:" + i + ",msg:" + ((Object) string));
                    if (t != null && i != 0) {
                        if (t instanceof Callback) {
                            ((Callback) t).onError(string);
                            return;
                        } else if (t instanceof LivePhotoEliminationCallback) {
                            ((LivePhotoEliminationCallback) t).onError(i, string);
                            return;
                        } else {
                            return;
                        }
                    }
                }
            } catch (Exception e) {
                String tag2 = getTAG();
                AILog.i(tag2, "oSlot catch:" + e);
                return;
            }
        }
        string = "AIUnit相关错误";
        i = -2;
        String tag = getTAG();
        AILog.i(tag, "oSlot code:" + i + ",msg:" + ((Object) string));
        if (t != null) {
        }
    }

    public final <T> void a(T t, T t2, String str) {
        if (Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            new Thread(new oob(0, this, t, t2, str)).start();
            AILog.i(getTAG(), "process()....0");
            return;
        }
        String str2 = (String) runAction(new LivePhotoEliminationClient$processEvent$1(str, t2, this, t));
        AILog.i(getTAG(), "process()....1");
    }

    public static final void a(LivePhotoEliminationClient livePhotoEliminationClient, Object obj, Object obj2, String str) {
        Intrinsics.checkNotNullParameter(livePhotoEliminationClient, "this$0");
        Intrinsics.checkNotNullParameter(str, "$methods");
        String str2 = (String) livePhotoEliminationClient.runAction(new LivePhotoEliminationClient$processEvent$1(str, obj2, livePhotoEliminationClient, obj));
    }
}
