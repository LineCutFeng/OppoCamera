package com.oplus.aiunit.ocr.client;

import android.graphics.Bitmap;
import com.google.common.net.HttpHeaders;
import com.google.gson.Gson;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.ocr.result.OCRCloudParams;
import com.oplus.aiunit.ocr.result.OCRCloudResult;
import com.oplus.aiunit.ocr.result.OCRResult;
import com.oplus.aiunit.ocr.result.OcrCompatResult;
import com.oplus.aiunit.ocr.util.PropUtil;
import com.oplus.aiunit.tools.odinheader.OdinHeaderTools;
import com.oplus.aiunit.vision.fq;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.lda;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tblplayer.Constants;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: OcrHttpClient.kt */
@SourceDebugExtension({"SMAP\nOcrHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrHttpClient.kt\ncom/oplus/aiunit/ocr/client/OcrHttpClient\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,287:1\n215#2,2:288\n215#2,2:290\n*S KotlinDebug\n*F\n+ 1 OcrHttpClient.kt\ncom/oplus/aiunit/ocr/client/OcrHttpClient\n*L\n157#1:288,2\n183#1:290,2\n*E\n"})
/* loaded from: classes7.dex */
public final class OcrHttpClient {
    private static final String TAG = "OcrHttpClient";
    private final OkHttpClient httpClient;
    public static final Companion Companion = new Companion(null);
    private static final long httpTimeout = PropUtil.INSTANCE.getTimeoutPeriod();

    /* compiled from: OcrHttpClient.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OcrHttpClient initClient() {
            OkHttpClient.Builder newBuilder = new OkHttpClient().newBuilder();
            long j = OcrHttpClient.httpTimeout;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient.Builder connectTimeout = newBuilder.readTimeout(j, timeUnit).connectTimeout(OcrHttpClient.httpTimeout, timeUnit);
            if (PropUtil.INSTANCE.isDebug()) {
                connectTimeout.eventListenerFactory(new RequestLoggingEventListenerFactory());
            }
            return new OcrHttpClient(connectTimeout.build());
        }

        private Companion() {
        }
    }

    public OcrHttpClient(OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(okHttpClient, "httpClient");
        this.httpClient = okHttpClient;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r0v3 long), (r6v5 int)] */
    private final Request buildRequest(String str, RequestBody requestBody, Map<String, String> map) {
        Request.Builder builder = new Request.Builder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.addHeader(entry.getKey(), entry.getValue());
        }
        builder.addHeader(HttpHeaders.CONTENT_TYPE, "multipart/form-data");
        builder.addHeader("source", "ocr-cloud");
        long currentTimeMillis = System.currentTimeMillis();
        int hashCode = requestBody.hashCode();
        StringBuilder sb = new StringBuilder();
        sb.append(currentTimeMillis);
        sb.append(hashCode);
        String sb2 = sb.toString();
        AILog.d(TAG, "[buildRequest] AI SDK, x-trace-id: " + sb2);
        Unit unit = Unit.INSTANCE;
        builder.addHeader("x-trace-id", sb2);
        return builder.url(str).post(requestBody).build();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.aiunit.ocr.client.OcrHttpClient */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Request buildRequest$default(OcrHttpClient ocrHttpClient, String str, RequestBody requestBody, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = new LinkedHashMap();
        }
        return ocrHttpClient.buildRequest(str, requestBody, map);
    }

    private final Request buildRequestWifi(String str, RequestBody requestBody) {
        Request.Builder builder = new Request.Builder();
        for (Map.Entry entry : OdinHeaderTools.get$default(OdinHeaderTools.INSTANCE, null, 1, null).entrySet()) {
            if (checkValue((String) entry.getValue(), (String) entry.getKey())) {
                builder.addHeader((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return builder.url(str).post(requestBody).build();
    }

    private final String buildTaskUrl() {
        String str;
        if (PropUtil.INSTANCE.isTest()) {
            str = "https://aitool-curocr-cn.wanyol.com/nps/cui/api/v1/ocr_file";
        } else {
            str = "https://aitool-cuiocr-cn.heytapmobi.com/nps/cui/api/v1/ocr_file";
        }
        AILog.i(TAG, "SRW url: ".concat(str));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", "ocr_cui");
        linkedHashMap.put(AddressInfo.COLUMN_TIMESTAMP, String.valueOf(System.currentTimeMillis()));
        linkedHashMap.put("once", String.valueOf(Random.Default.nextInt(1000, 10000)));
        SortedMap b = MapsKt.b(linkedHashMap);
        b.remove("signs");
        Set entrySet = b.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
        linkedHashMap.put("signs", sha256(if3.a("3fa1e8eb47e55158aa3db8739d03204c/cui/api/v1/ocr_file", CollectionsKt___CollectionsKt.joinToString$default(entrySet, "", null, null, 0, null, OcrHttpClient$buildTaskUrl$theOriginal$1.INSTANCE, 30, null), "3fa1e8eb47e55158aa3db8739d03204c")));
        Set entrySet2 = linkedHashMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet2, "<get-entries>(...)");
        String a2 = fq.a(str, Constants.STRING_VALUE_UNSET, CollectionsKt___CollectionsKt.joinToString$default(entrySet2, BuildHeader.CONNECT_CHAR, null, null, 0, null, OcrHttpClient$buildTaskUrl$queryString$1.INSTANCE, 30, null));
        AILog.d(TAG, "[buildTaskUrl] AI SDK, url: " + a2);
        return a2;
    }

    private final String buildTaskUrlWifi() {
        PropUtil.INSTANCE.isTest();
        AILog.i(TAG, "SRW url: ".concat("https://odin-deployment-cn.wanyol.com/wifiPhotos/infer"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", "ocr_cui");
        linkedHashMap.put(AddressInfo.COLUMN_TIMESTAMP, String.valueOf(System.currentTimeMillis()));
        linkedHashMap.put("once", String.valueOf(Random.Default.nextInt(1000, 10000)));
        SortedMap b = MapsKt.b(linkedHashMap);
        b.remove("signs");
        Set entrySet = b.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
        linkedHashMap.put("signs", sha256(if3.a("3fa1e8eb47e55158aa3db8739d03204c/wifiPhotos/infer", CollectionsKt___CollectionsKt.joinToString$default(entrySet, "", null, null, 0, null, OcrHttpClient$buildTaskUrlWifi$theOriginal$1.INSTANCE, 30, null), "3fa1e8eb47e55158aa3db8739d03204c")));
        Set entrySet2 = linkedHashMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet2, "<get-entries>(...)");
        String b2 = lda.b("https://odin-deployment-cn.wanyol.com/wifiPhotos/infer?", CollectionsKt___CollectionsKt.joinToString$default(entrySet2, BuildHeader.CONNECT_CHAR, null, null, 0, null, OcrHttpClient$buildTaskUrlWifi$queryString$1.INSTANCE, 30, null));
        AILog.d(TAG, "[buildTaskUrl] AI SDK, url: " + b2);
        return b2;
    }

    private final String bytesToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    private final boolean checkValue(String str, String str2) {
        if (Intrinsics.areEqual(str2, "operator") || Intrinsics.areEqual(str2, "specialModel")) {
            return false;
        }
        return true;
    }

    private final MultipartBody createBody(OCRCloudParams oCRCloudParams) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        oCRCloudParams.getFile().compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        MultipartBody.Builder addFormDataPart = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM).addFormDataPart("phone_model", oCRCloudParams.getPhone_model()).addFormDataPart("source_language", oCRCloudParams.getSource_language()).addFormDataPart("require_single_text_cords", String.valueOf(oCRCloudParams.getRequire_single_text_cords())).addFormDataPart("require_text_alignment", String.valueOf(oCRCloudParams.getRequire_text_alignment())).addFormDataPart("text_candidates", String.valueOf(oCRCloudParams.getText_candidates())).addFormDataPart("no_rotation", String.valueOf(oCRCloudParams.getNo_rotation()));
        RequestBody.Companion companion = RequestBody.Companion;
        MediaType parse = MediaType.Companion.parse("image/jpeg");
        Intrinsics.checkNotNull(byteArray);
        return addFormDataPart.addFormDataPart(BusinessConstants.AI_RECALL_RESOURCE_FILE, "image.jpg", RequestBody.Companion.create$default(companion, parse, byteArray, 0, 0, 12, (Object) null)).build();
    }

    private final String sha256(String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] digest = instance.digest(bytes);
            Intrinsics.checkNotNull(digest);
            obj = Result.m99constructorimpl(bytesToHex(digest));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            String message = r4.getMessage();
            AILog.e(TAG, "[sha256] AI SDK, error: " + message);
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            obj = "";
        }
        return (String) obj;
    }

    public final OcrCompatResult process(OCRCloudParams oCRCloudParams) {
        Object obj;
        OcrCompatResult ocrCompatResult;
        Intrinsics.checkNotNullParameter(oCRCloudParams, "params");
        Request buildRequest$default = buildRequest$default(this, buildTaskUrl(), createBody(oCRCloudParams), null, 4, null);
        long currentTimeMillis = System.currentTimeMillis();
        AILog.d(TAG, "SRW [process] AI SDK,start to request cloud api. start time: " + currentTimeMillis);
        try {
            Result.Companion companion = Result.Companion;
            Response execute = this.httpClient.newCall(buildRequest$default).execute();
            AILog.d(TAG, "SRW [process] AI SDK, Cloud api request completed. time: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
            ResponseBody body = execute.body();
            if (!execute.isSuccessful() || body == null) {
                ocrCompatResult = new OcrCompatResult(new OCRResult(), String.valueOf(body));
            } else {
                String string = body.string();
                AILog.d(TAG, "SRW [process] AI SDK, responseString: " + string);
                ocrCompatResult = OCRCloudResult.Companion.toOcrCompatResult((OCRCloudResult) new Gson().fromJson(string, (Class<Object>) OCRCloudResult.class));
            }
            obj = Result.m99constructorimpl(ocrCompatResult);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            String message = r10.getMessage();
            AILog.e(TAG, "SRW [process] AI SDK, request error. " + message);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (OcrCompatResult) obj;
    }

    public final OcrCompatResult processWifi(OCRCloudParams oCRCloudParams) {
        Object obj;
        OcrCompatResult ocrCompatResult;
        Intrinsics.checkNotNullParameter(oCRCloudParams, "params");
        Request buildRequestWifi = buildRequestWifi(buildTaskUrlWifi(), createBody(oCRCloudParams));
        long currentTimeMillis = System.currentTimeMillis();
        AILog.d(TAG, "SRW [process] AI SDK,start to request cloud api. start time: " + currentTimeMillis);
        AILog.i(TAG, "SRW request: " + buildRequestWifi);
        Bitmap file = oCRCloudParams.getFile();
        AILog.i(TAG, "SRW request params: " + file + "}");
        String phone_model = oCRCloudParams.getPhone_model();
        AILog.i(TAG, "SRW request params: " + phone_model + "}");
        try {
            Result.Companion companion = Result.Companion;
            Response execute = this.httpClient.newCall(buildRequestWifi).execute();
            AILog.d(TAG, "SRW [process] AI SDK, Cloud api request completed. time: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
            ResponseBody body = execute.body();
            boolean isSuccessful = execute.isSuccessful();
            AILog.d(TAG, "SRW [process] AI SDK, response.isSuccessful: " + isSuccessful + ", responseBody: " + body);
            if (!execute.isSuccessful() || body == null) {
                ocrCompatResult = new OcrCompatResult(new OCRResult(), String.valueOf(body));
            } else {
                String string = body.string();
                AILog.d(TAG, "SRW [process] AI SDK, responseString: " + string);
                ocrCompatResult = OCRCloudResult.Companion.toOcrCompatResult((OCRCloudResult) new Gson().fromJson(string, (Class<Object>) OCRCloudResult.class));
            }
            obj = Result.m99constructorimpl(ocrCompatResult);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r11 = Result.m102exceptionOrNullimpl(obj);
        if (r11 != null) {
            String message = r11.getMessage();
            AILog.e(TAG, "SRW [process] AI SDK, request error. " + message);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (OcrCompatResult) obj;
    }
}
