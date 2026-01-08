package com.oplus.tbluniformeditor.plugins.aihd.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bhd;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.jb5;
import com.oplus.aiunit.vision.mzj;
import com.oplus.aiunit.vision.nz4;
import com.oplus.aiunit.vision.s8l;
import com.oplus.aiunit.vision.w06;
import com.oplus.channel.client.utils.Constants;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tbluniformeditor.common.network.NetworkMonitor;
import com.oplus.tbluniformeditor.plugins.aihd.engine.IAihdEngine;
import com.oplus.tbluniformeditor.plugins.aihd.engine.UploadParams;
import com.oplus.tbluniformeditor.plugins.aihd.function.AihdResultCallback;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* compiled from: AiFaceHdEngine.kt */
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000 N2\u00020\u0001:\u0001NB!\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010=\u001a\u00020\u000b\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\bL\u0010MJL\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J*\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H&J<\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J4\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00132\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010\u001c\u001a\u00020\tH\u0002JT\u0010%\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001e\u001a\u00020\u000728\u0010$\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u000e0\u001fH\u0002J\b\u0010&\u001a\u00020\u000eH\u0002J4\u0010+\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00132\"\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0(j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`)H\u0002Jl\u0010,\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b28\u0010$\u001a4\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u000e0\u001fH\u0002J\u0010\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000bH\u0002J\u0014\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002000/H\u0002J<\u00106\u001a\u0002052\u0006\u00102\u001a\u00020\u000b2\"\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0(j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`)2\u0006\u00104\u001a\u000203H\u0002J$\u00107\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0(j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`)H\u0002R\u001a\u00109\u001a\u0002088\u0004X\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010>R\u0014\u0010G\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010FR\u0014\u0010K\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010F¨\u0006O"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/engine/AiFaceHdEngine;", "Lcom/oplus/tbluniformeditor/plugins/aihd/engine/IAihdEngine;", "Landroid/graphics/Bitmap;", "bitmap", "", "telephoto", "Lkotlin/Triple;", "", "upParams", "", UploadParams.Request.IS_FROM_CAMERA, "", "productId", "iso", "", "startOptimized", "cancelProcess", "originBitmap", "getUpSampledBitmap", "Lorg/json/JSONObject;", "queryResponse", "queryCode", "errorCode", "dealQueryResult", "jsonObject", "Lcom/oplus/tbluniformeditor/plugins/aihd/function/AihdResultCallback;", Constants.METHOD_CALLBACK, "generateOutputBitmap", "hasNetwork", "requestId", "bitmapMaxLength", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", MapBundleKey.MapObjKey.OBJ_SL_OBJ, "code", "operator", "queryOptimize", "cancelOptimize", "data", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", Downloads.Impl.RequestHeaders.URI_SEGMENT, "encrypt", "uploadOptimize", "responseBodyStr", "decrypt", "", "Lcom/oplus/aiunit/vision/bhd;", "buildEciesParams", MapBundleKey.MapObjKey.OBJ_URL, "Lokhttp3/RequestBody;", TtmlNode.TAG_BODY, "Lokhttp3/Request;", "buildRequest", "buildHeaders", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "host", "Ljava/lang/String;", "Lcom/oplus/tbluniformeditor/plugins/aihd/function/AihdResultCallback;", "Lokhttp3/OkHttpClient;", "httpClient", "Lokhttp3/OkHttpClient;", "isStop", "Z", "getUploadUrl", "()Ljava/lang/String;", "uploadUrl", "getQueryUrl", "queryUrl", "getCancelUrl", "cancelUrl", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/tbluniformeditor/plugins/aihd/function/AihdResultCallback;)V", "Companion", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nAiFaceHdEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiFaceHdEngine.kt\ncom/oplus/tbluniformeditor/plugins/aihd/engine/AiFaceHdEngine\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,565:1\n215#2,2:566\n*S KotlinDebug\n*F\n+ 1 AiFaceHdEngine.kt\ncom/oplus/tbluniformeditor/plugins/aihd/engine/AiFaceHdEngine\n*L\n499#1:566,2\n*E\n"})
/* loaded from: classes2.dex */
public abstract class AiFaceHdEngine implements IAihdEngine {
    private static final int BITMAP_LENGTH_THRESHOLD;
    private static final String CIPHER;
    private static final String CRYPTO_BIZ;
    private static final String CRYPTO_SCENE;
    public static final Companion Companion = new Companion(null);
    private static final long DEFAULT_TIMEOUT;
    private static final long FIRST_WAIT_TIME;
    private static final String HEADER_DEVICE_ID;
    private static final String HEADER_MODEL;
    private static final String HEADER_REGION;
    private static final String HEADER_SDK_VERSION;
    private static final String HEADER_TIMESTAMP;
    public static final int MAX_LIMIT;
    private static final String MEDIA_TYPE;
    private static final String PRODUCT_ID_DOMESTIC;
    private static final String PRODUCT_ID_EXPORT;
    private static final int PROGRESS_25;
    private static final int PROGRESS_40;
    private static final int PROGRESS_50;
    private static final int PROGRESS_60;
    private static final int PROGRESS_90;
    private static final long QUERY_TIMEOUT;
    private static final long READ_TIMEOUT;
    public static final String TAG;
    private static final long WAIT_TIME;
    private AihdResultCallback callback;
    private final Context context;
    private String host;
    private final OkHttpClient httpClient;
    private boolean isStop;
    private String requestId;

    /* compiled from: AiFaceHdEngine.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0014\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nXT¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/engine/AiFaceHdEngine$Companion;", "", "()V", "BITMAP_LENGTH_THRESHOLD", "", "CIPHER", "", "CRYPTO_BIZ", "CRYPTO_SCENE", "DEFAULT_TIMEOUT", "", "FIRST_WAIT_TIME", "HEADER_DEVICE_ID", "HEADER_MODEL", "HEADER_REGION", "HEADER_SDK_VERSION", "HEADER_TIMESTAMP", "MAX_LIMIT", "MEDIA_TYPE", "PRODUCT_ID_DOMESTIC", "PRODUCT_ID_EXPORT", "PROGRESS_25", "PROGRESS_40", "PROGRESS_50", "PROGRESS_60", "PROGRESS_90", "QUERY_TIMEOUT", "READ_TIMEOUT", "TAG", "WAIT_TIME", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AiFaceHdEngine(Context context, String str, AihdResultCallback aihdResultCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "host");
        this.context = context;
        this.host = str;
        this.callback = aihdResultCallback;
        OkHttpClient.Builder newBuilder = new OkHttpClient().newBuilder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient build = newBuilder.readTimeout(READ_TIMEOUT, timeUnit).connectTimeout(DEFAULT_TIMEOUT, timeUnit).build();
        Intrinsics.checkNotNullExpressionValue(build, "OkHttpClient().newBuilde…TimeUnit.SECONDS).build()");
        this.httpClient = build;
    }

    private final Map<String, bhd> buildEciesParams() {
        w06 w06 = new w06();
        w06.f11504a = true;
        w06.b = CRYPTO_BIZ.getBytes(StandardCharsets.UTF_8);
        HashMap hashMap = new HashMap();
        hashMap.put(CRYPTO_SCENE, w06);
        return hashMap;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.HashMap<java.lang.String, java.lang.String> */
    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> buildHeaders() {
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        HashMap<String, String> hashMap = new HashMap<>();
        String str = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str, "MODEL");
        hashMap.put("model", str);
        hashMap.put("timestamp", String.valueOf(currentTimeMillis));
        hashMap.put(HEADER_SDK_VERSION, String.valueOf(Build.VERSION.SDK_INT));
        String str2 = s8l.b(16).f9330a;
        Intrinsics.checkNotNullExpressionValue(str2, "getStdIds(context, StdIDInfo.Type_GUID).GUID");
        hashMap.put(HEADER_DEVICE_ID, str2);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(this.context.getResources().getConfiguration().getLocales().get(0).getCountry());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m106isSuccessimpl(obj)) {
            String str3 = (String) obj;
            cj0.c(TAG, "[build] Successfully obtained request");
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            cj0.f(TAG, "[build] Failed to retrieve request parameters", null);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = "";
        }
        Intrinsics.checkNotNullExpressionValue(obj, "runCatching {\n          …       }.getOrDefault(\"\")");
        hashMap.put("region", obj);
        return hashMap;
    }

    public final Request buildRequest(String str, HashMap<String, String> hashMap, RequestBody requestBody) {
        Request.Builder builder = new Request.Builder();
        for (Map.Entry<String, String> entry : hashMap.entrySet()) {
            builder.addHeader(entry.getKey(), entry.getValue());
        }
        Request build = builder.url(str).post(requestBody).build();
        Intrinsics.checkNotNullExpressionValue(build, "builder.url(url).post(body).build()");
        return build;
    }

    private final void cancelOptimize() {
        boolean z;
        cj0.c(TAG, "[cancelOptimize] requestId: " + this.requestId);
        String str = this.requestId;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            try {
                Job unused = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AiFaceHdEngine$cancelOptimize$1(this, null), 3, null);
            } catch (Exception e) {
                cj0.f(TAG, "[cancelOptimize] onFailure", e);
            }
        }
    }

    public final void dealQueryResult(JSONObject jSONObject, int i, int i2, Triple<Float, Integer, Integer> triple) {
        if (jSONObject == null) {
            AihdResultCallback aihdResultCallback = this.callback;
            if (aihdResultCallback != null) {
                AihdResultCallback.DefaultImpls.onLoadFailed$default(aihdResultCallback, i, 0, "query response is null", 2, null);
            }
        } else if (i == 1) {
            AihdResultCallback aihdResultCallback2 = this.callback;
            if (aihdResultCallback2 != null) {
                AihdResultCallback.DefaultImpls.onLoadFailed$default(aihdResultCallback2, i, 0, "network has error", 2, null);
            }
        } else if (i == 6) {
            AihdResultCallback aihdResultCallback3 = this.callback;
            if (aihdResultCallback3 != null) {
                AihdResultCallback.DefaultImpls.onLoadFailed$default(aihdResultCallback3, i, 0, "server timeout", 2, null);
            }
        } else if (i == 8) {
            AihdResultCallback aihdResultCallback4 = this.callback;
            if (aihdResultCallback4 != null) {
                AihdResultCallback.DefaultImpls.onLoadFailed$default(aihdResultCallback4, i, 0, "not face error", 2, null);
            }
        } else if (jSONObject.optInt("code", 0) != 0) {
            AihdResultCallback aihdResultCallback5 = this.callback;
            if (aihdResultCallback5 != null) {
                aihdResultCallback5.onLoadFailed(i2, 0, "");
            }
        } else if (jSONObject.optInt("status", 0) != 2) {
            AihdResultCallback aihdResultCallback6 = this.callback;
            if (aihdResultCallback6 != null) {
                aihdResultCallback6.onLoadFailed(3, 0, "");
            }
        } else {
            generateOutputBitmap(jSONObject, triple, this.callback);
        }
    }

    public final String decrypt(String str) {
        if (!(StringsKt__StringsKt.contains$default(str, CIPHER, false, 2, (Object) null))) {
            cj0.c(TAG, "[decrypt] body not value for cipher !!!");
            return str;
        }
        mzj a2 = nz4.a(CRYPTO_BIZ);
        Intrinsics.checkNotNullExpressionValue(a2, "acquireSession(CRYPTO_BIZ)");
        String b = a2.b(str, CRYPTO_SCENE);
        Intrinsics.checkNotNullExpressionValue(b, "session.decrypt(responseBodyStr, CRYPTO_SCENE)");
        nz4.d(a2);
        return b;
    }

    public final String encrypt(JSONObject jSONObject, HashMap<String, String> hashMap) {
        mzj a2 = nz4.b().f7842a.a(CRYPTO_BIZ, buildEciesParams());
        Intrinsics.checkNotNullExpressionValue(a2, "acquireSession(CRYPTO_BIZ, params)");
        String c = a2.c(jSONObject.toString(), CRYPTO_SCENE);
        Intrinsics.checkNotNullExpressionValue(c, "session.encrypt(data.toString(), CRYPTO_SCENE)");
        String e = a2.e(CRYPTO_SCENE);
        Intrinsics.checkNotNullExpressionValue(e, "session.getHeader(CRYPTO_SCENE)");
        hashMap.put("cipherInfo", e);
        nz4.d(a2);
        return c;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c A[Catch: IOException -> 0x0042, TRY_LEAVE, TryCatch #0 {IOException -> 0x0042, blocks: (B:8:0x001c, B:10:0x0022, B:12:0x0033, B:15:0x003c), top: B:21:0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void generateOutputBitmap(org.json.JSONObject r9, kotlin.Triple<java.lang.Float, java.lang.Integer, java.lang.Integer> r10, com.oplus.tbluniformeditor.plugins.aihd.function.AihdResultCallback r11) {
        /*
            r8 = this;
            java.lang.String r0 = "image"
            java.lang.String r9 = r9.getString(r0)
            java.lang.String r0 = "AiFaceHdEngine"
            r1 = 0
            if (r9 != 0) goto L_0x001c
            java.lang.String r8 = "[generateOutputBitmap] data is null, optimized failure"
            com.oplus.aiunit.vision.cj0.f(r0, r8, r1)
            if (r11 == 0) goto L_0x001b
            r3 = 4
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            r2 = r11
            com.oplus.tbluniformeditor.plugins.aihd.function.AihdResultCallback.DefaultImpls.onLoadFailed$default(r2, r3, r4, r5, r6, r7)
        L_0x001b:
            return
        L_0x001c:
            byte[] r9 = com.oplus.tbluniformeditor.plugins.aihd.utils.BitmapUtils.base64ToBytes(r9)     // Catch: IOException -> 0x0042
            if (r9 == 0) goto L_0x0039
            int r2 = r9.length     // Catch: IOException -> 0x0042
            r3 = 0
            android.graphics.Bitmap r9 = android.graphics.BitmapFactory.decodeByteArray(r9, r3, r2)     // Catch: IOException -> 0x0042
            java.lang.String r2 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)     // Catch: IOException -> 0x0042
            android.graphics.Bitmap r8 = r8.getUpSampledBitmap(r9, r10)     // Catch: IOException -> 0x0042
            if (r11 == 0) goto L_0x0039
            r11.onCompleted(r8)     // Catch: IOException -> 0x0042
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: IOException -> 0x0042
            goto L_0x003a
        L_0x0039:
            r8 = r1
        L_0x003a:
            if (r8 != 0) goto L_0x0053
            java.lang.String r8 = "[generateOutputBitmap] data is null"
            com.oplus.aiunit.vision.cj0.f(r0, r8, r1)     // Catch: IOException -> 0x0042
            goto L_0x0053
        L_0x0042:
            r8 = move-exception
            java.lang.String r9 = "[generateOutputBitmap] optimized failure"
            com.oplus.aiunit.vision.cj0.f(r0, r9, r8)
            if (r11 == 0) goto L_0x0053
            r2 = 4
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r11
            com.oplus.tbluniformeditor.plugins.aihd.function.AihdResultCallback.DefaultImpls.onLoadFailed$default(r1, r2, r3, r4, r5, r6)
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine.generateOutputBitmap(org.json.JSONObject, kotlin.Triple, com.oplus.tbluniformeditor.plugins.aihd.function.AihdResultCallback):void");
    }

    public final boolean hasNetwork() {
        return NetworkMonitor.a();
    }

    public final void queryOptimize(String str, int i, Function2<? super JSONObject, ? super Integer, Unit> function2) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AiFaceHdEngine$queryOptimize$1(this, str, function2, null), 3, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00c9 A[Catch: UnknownHostException -> 0x014a, SocketTimeoutException -> 0x013b, IOException -> 0x012d, Exception -> 0x011e, TryCatch #2 {SocketTimeoutException -> 0x013b, UnknownHostException -> 0x014a, IOException -> 0x012d, Exception -> 0x011e, blocks: (B:7:0x006e, B:9:0x00ae, B:11:0x00b4, B:15:0x00bd, B:21:0x00c9, B:22:0x00f7), top: B:32:0x006e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void uploadOptimize(android.graphics.Bitmap r9, float r10, boolean r11, java.lang.String r12, java.lang.String r13, kotlin.jvm.functions.Function2<? super org.json.JSONObject, ? super java.lang.Integer, kotlin.Unit> r14) {
        /*
        // Method dump skipped, instructions count: 344
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine.uploadOptimize(android.graphics.Bitmap, float, boolean, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2):void");
    }

    @Override // com.oplus.tbluniformeditor.plugins.aihd.engine.IAihdEngine
    public void cancelProcess() {
        cj0.c(TAG, "[cancelProcess]");
        this.isStop = true;
        cancelOptimize();
        this.callback = null;
    }

    @Override // com.oplus.tbluniformeditor.plugins.aihd.engine.IAihdEngine, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IAihdEngine.DefaultImpls.close(this);
    }

    public abstract String getCancelUrl();

    public final Context getContext() {
        return this.context;
    }

    public abstract String getQueryUrl();

    public abstract Bitmap getUpSampledBitmap(Bitmap bitmap, Triple<Float, Integer, Integer> triple);

    public abstract String getUploadUrl();

    @Override // com.oplus.tbluniformeditor.plugins.aihd.engine.IAihdEngine
    public void startOptimized(Bitmap bitmap, float f, Triple<Float, Integer, Integer> triple, boolean z, String str, String str2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(triple, "upParams");
        Intrinsics.checkNotNullParameter(str, "productId");
        if (!hasNetwork()) {
            AihdResultCallback aihdResultCallback = this.callback;
            if (aihdResultCallback != null) {
                AihdResultCallback.DefaultImpls.onLoadFailed$default(aihdResultCallback, 5, 0, null, 6, null);
                return;
            }
            return;
        }
        AihdResultCallback aihdResultCallback2 = this.callback;
        if (aihdResultCallback2 != null) {
            aihdResultCallback2.onProgressUpdate(25);
        }
        uploadOptimize(bitmap, f, z, str, str2, new Function2<JSONObject, Integer, Unit>(this, bitmap, triple) { // from class: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine$startOptimized$1
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ Triple<Float, Integer, Integer> $upParams;
            final /* synthetic */ AiFaceHdEngine this$0;

            {
                this.this$0 = r1;
                this.$bitmap = r2;
                this.$upParams = r3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject, Integer num) {
                invoke(jSONObject, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(JSONObject jSONObject, int i) {
                AihdResultCallback access$getCallback$p = AiFaceHdEngine.access$getCallback$p(this.this$0);
                if (access$getCallback$p != null) {
                    access$getCallback$p.onProgressUpdate(40);
                }
                if (AiFaceHdEngine.access$isStop$p(this.this$0)) {
                    cj0.c(AiFaceHdEngine.TAG, "[startOptimized] isStop, return");
                    AihdResultCallback access$getCallback$p2 = AiFaceHdEngine.access$getCallback$p(this.this$0);
                    if (access$getCallback$p2 != null) {
                        AihdResultCallback.DefaultImpls.onLoadFailed$default(access$getCallback$p2, 4, 0, "stop optimized", 2, null);
                    }
                } else if (jSONObject == null) {
                    AihdResultCallback access$getCallback$p3 = AiFaceHdEngine.access$getCallback$p(this.this$0);
                    if (access$getCallback$p3 != null) {
                        AihdResultCallback.DefaultImpls.onLoadFailed$default(access$getCallback$p3, i, 0, "upload response is null", 2, null);
                    }
                } else {
                    AiFaceHdEngine aiFaceHdEngine = this.this$0;
                    Bitmap bitmap2 = this.$bitmap;
                    Triple<Float, Integer, Integer> triple2 = this.$upParams;
                    boolean z2 = false;
                    int optInt = jSONObject.optInt("code", 0);
                    String optString = jSONObject.optString("message", "");
                    if (optInt == 1) {
                        int optInt2 = jSONObject.optInt(UploadParams.Response.REFUSED_TYPE, 0);
                        cj0.c(AiFaceHdEngine.TAG, "[startOptimized] [uploadOptimize] failure, ERROR_CODE_SENSITIVE : 1, refusedType:" + optInt2);
                        AihdResultCallback access$getCallback$p4 = AiFaceHdEngine.access$getCallback$p(aiFaceHdEngine);
                        if (access$getCallback$p4 != null) {
                            access$getCallback$p4.onLoadFailed(2, optInt2, optString);
                        }
                    } else if (optInt == 2) {
                        StringBuilder a2 = be8.a("[startOptimized] [uploadOptimize] failure errorCode :", optInt, ", message:");
                        a2.append(jSONObject.optString("message", ""));
                        cj0.c(AiFaceHdEngine.TAG, a2.toString());
                        AihdResultCallback access$getCallback$p5 = AiFaceHdEngine.access$getCallback$p(aiFaceHdEngine);
                        if (access$getCallback$p5 != null) {
                            AihdResultCallback.DefaultImpls.onLoadFailed$default(access$getCallback$p5, 7, 0, optString, 2, null);
                        }
                    } else if (optInt != 0) {
                        cj0.c(AiFaceHdEngine.TAG, "[startOptimized] [uploadOptimize] failure, errorCode :" + optInt + ", message:" + optString);
                        AihdResultCallback access$getCallback$p6 = AiFaceHdEngine.access$getCallback$p(aiFaceHdEngine);
                        if (access$getCallback$p6 != null) {
                            AihdResultCallback.DefaultImpls.onLoadFailed$default(access$getCallback$p6, 4, 0, optString, 2, null);
                        }
                    } else {
                        AiFaceHdEngine.access$setRequestId$p(aiFaceHdEngine, jSONObject.optString("requestId"));
                        String access$getRequestId$p = AiFaceHdEngine.access$getRequestId$p(aiFaceHdEngine);
                        if (access$getRequestId$p == null || access$getRequestId$p.length() == 0) {
                            z2 = true;
                        }
                        if (z2) {
                            AihdResultCallback access$getCallback$p7 = AiFaceHdEngine.access$getCallback$p(aiFaceHdEngine);
                            if (access$getCallback$p7 != null) {
                                AihdResultCallback.DefaultImpls.onLoadFailed$default(access$getCallback$p7, 4, 0, optString, 2, null);
                            }
                            jb5.a("[startOptimized] [uploadOptimize] failure, requestId is empty!!!, message:", optString, AiFaceHdEngine.TAG, null);
                            return;
                        }
                        int max = Math.max(bitmap2.getWidth(), bitmap2.getHeight());
                        bitmap2.recycle();
                        AihdResultCallback access$getCallback$p8 = AiFaceHdEngine.access$getCallback$p(aiFaceHdEngine);
                        if (access$getCallback$p8 != null) {
                            access$getCallback$p8.onProgressUpdate(50);
                        }
                        AiFaceHdEngine.access$queryOptimize(aiFaceHdEngine, AiFaceHdEngine.access$getRequestId$p(aiFaceHdEngine), max, 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x011b: INVOKE  
                              (r15v1 'aiFaceHdEngine' com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine)
                              (wrap: java.lang.String : 0x0112: INVOKE  (r0v6 java.lang.String A[REMOVE]) = (r15v1 'aiFaceHdEngine' com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine) type: STATIC call: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine.access$getRequestId$p(com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine):java.lang.String)
                              (r14v4 'max' int)
                              (wrap: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine$startOptimized$1$1$1 : 0x0118: CONSTRUCTOR  (r1v2 com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine$startOptimized$1$1$1 A[REMOVE]) = 
                              (r15v1 'aiFaceHdEngine' com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine)
                              (r2v1 'optInt' int)
                              (r13v1 'triple2' kotlin.Triple<java.lang.Float, java.lang.Integer, java.lang.Integer>)
                             call: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine$startOptimized$1$1$1.<init>(com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine, int, kotlin.Triple):void type: CONSTRUCTOR)
                             type: STATIC call: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine.access$queryOptimize(com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine, java.lang.String, int, kotlin.jvm.functions.Function2):void in method: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine$startOptimized$1.invoke(org.json.JSONObject, int):void, file: classes2.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:151)
                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:170)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:147)
                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:170)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:147)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:151)
                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:170)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:147)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine$startOptimized$1$1$1, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                            	... 37 more
                            */
                        /*
                        // Method dump skipped, instructions count: 287
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aihd.engine.AiFaceHdEngine$startOptimized$1.invoke(org.json.JSONObject, int):void");
                    }
                });
            }
        }
