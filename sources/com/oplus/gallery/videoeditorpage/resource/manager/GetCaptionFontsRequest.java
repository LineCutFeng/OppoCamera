package com.oplus.gallery.videoeditorpage.resource.manager;

import android.content.Context;
import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.am4;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.dea;
import com.oplus.aiunit.vision.f1a;
import com.oplus.aiunit.vision.rhe;
import com.oplus.aiunit.vision.tdb;
import com.oplus.aiunit.vision.uhe;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.framework.abilities.download.networkrequest.a;
import com.oplus.gallery.videoeditorpage.resource.data.CaptionFontResponseBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CaptionFontResourceManager.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \"2\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u001a\u0010\u0006\u001a\u00020\u00058\u0016XD¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u00058\u0016X\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\tR@\u0010\u0013\u001a(\u0012$\u0012\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003 \u0012*\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00020\u00020\u00118\u0016X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R,\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u00178\u0016X\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006#"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/GetCaptionFontsRequest;", "Lcom/oplus/gallery/framework/abilities/download/networkrequest/a;", "Lcom/oplus/aiunit/vision/uhe;", "", "Lcom/oplus/gallery/videoeditorpage/resource/data/CaptionFontResponseBean;", "", "logTag", "Ljava/lang/String;", "getLogTag", "()Ljava/lang/String;", "", Downloads.Impl.RequestHeaders.COLUMN_HEADER, "Ljava/util/Map;", "getHeader", "()Ljava/util/Map;", MapBundleKey.MapObjKey.OBJ_URL, "getUrl", "Lcom/oplus/aiunit/vision/tdb;", "kotlin.jvm.PlatformType", "responseConvert", "Lcom/oplus/aiunit/vision/tdb;", "getResponseConvert", "()Lcom/oplus/aiunit/vision/tdb;", "Lcom/oplus/aiunit/vision/am4;", "callbackConvert", "Lcom/oplus/aiunit/vision/am4;", "getCallbackConvert", "()Lcom/oplus/aiunit/vision/am4;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/dea;", "allowRequestRule", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/dea;)V", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class GetCaptionFontsRequest extends a<uhe<List<? extends CaptionFontResponseBean>>> {
    private static final String CONTENT_TYPE_JSON = "application/json; charset=utf-8";
    public static final Companion Companion = new Companion(null);
    private static final String FONT_API = "/api/videoeditor/v1/font-config/get";
    private static final String TAG = "GetCaptionFontsRequest";
    private final am4<uhe<List<CaptionFontResponseBean>>> callbackConvert;
    private final Map<String, String> header;
    private final String logTag = TAG;
    private final tdb<uhe<List<CaptionFontResponseBean>>> responseConvert;
    private final String url;

    /* compiled from: CaptionFontResourceManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/manager/GetCaptionFontsRequest$Companion;", "", "()V", "CONTENT_TYPE_JSON", "", "FONT_API", "TAG", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GetCaptionFontsRequest(Context context, dea dea) {
        super(context, dea, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dea, "allowRequestRule");
        boolean z = false;
        if (!bq4.d("is_region_cn", false, true) && y11.i.a()) {
            z = true;
        }
        LinkedHashMap a2 = f1a.a(z);
        a2.put("content-type", "application/json; charset=utf-8");
        this.header = a2;
        rhe.a.f9485a.getClass();
        String a3 = rhe.a(FONT_API);
        Intrinsics.checkNotNullExpressionValue(a3, "buildUrl(...)");
        this.url = a3;
        this.responseConvert = new tdb<>(new TypeToken<uhe<List<? extends CaptionFontResponseBean>>>() { // from class: com.oplus.gallery.videoeditorpage.resource.manager.GetCaptionFontsRequest$responseConvert$1
        });
        this.callbackConvert = new am4<>();
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public Map<String, String> getHeader() {
        return this.header;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public String getLogTag() {
        return this.logTag;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public String getUrl() {
        return this.url;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public am4<uhe<List<CaptionFontResponseBean>>> getCallbackConvert() {
        return this.callbackConvert;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public tdb<uhe<List<CaptionFontResponseBean>>> getResponseConvert() {
        return this.responseConvert;
    }
}
