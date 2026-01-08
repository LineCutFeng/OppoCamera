package com.oplus.gallery.videoeditorpage.resource.data;

import android.content.Context;
import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.am4;
import com.oplus.aiunit.vision.cw7;
import com.oplus.aiunit.vision.dea;
import com.oplus.aiunit.vision.s6i;
import com.oplus.aiunit.vision.tt7;
import com.oplus.gallery.framework.abilities.download.networkrequest.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResourceRequest.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 $2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001$B?\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016X\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00038\u0016XD¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\u0007R*\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u000f8\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00148\u0016X\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/data/DownloadFileRequest;", "Lcom/oplus/gallery/framework/abilities/download/networkrequest/a;", "Lcom/oplus/aiunit/vision/tt7;", "", MapBundleKey.MapObjKey.OBJ_URL, "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "logTag", "getLogTag", "", Downloads.Impl.RequestHeaders.COLUMN_HEADER, "Ljava/util/Map;", "getHeader", "()Ljava/util/Map;", "Lcom/oplus/aiunit/vision/cw7;", "responseConvert", "Lcom/oplus/aiunit/vision/cw7;", "getResponseConvert", "()Lcom/oplus/aiunit/vision/cw7;", "Lcom/oplus/aiunit/vision/am4;", "callbackConvert", "Lcom/oplus/aiunit/vision/am4;", "getCallbackConvert", "()Lcom/oplus/aiunit/vision/am4;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/dea;", "allowRequestRule", "filePath", "Lcom/oplus/aiunit/vision/s6i;", "downloadListener", "", "filterContentType", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/dea;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/s6i;Z)V", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class DownloadFileRequest extends a<tt7> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DownloadFileRequest";
    private final am4<tt7> callbackConvert;
    private final Map<String, String> header;
    private final String logTag;
    private final cw7 responseConvert;
    private final String url;

    /* compiled from: ResourceRequest.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/data/DownloadFileRequest$Companion;", "", "()V", "TAG", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ DownloadFileRequest(Context context, dea dea, String str, String str2, s6i s6i, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, dea, str, str2, s6i, (i & 32) != 0 ? true : z);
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

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadFileRequest(Context context, dea dea, String str, String str2, s6i s6i, boolean z) {
        super(context, dea, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str2, "filePath");
        this.url = str;
        this.logTag = TAG;
        this.responseConvert = new cw7(new tt7(str2), s6i, z);
        this.callbackConvert = new am4<>();
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public am4<tt7> getCallbackConvert() {
        return this.callbackConvert;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public cw7 getResponseConvert() {
        return this.responseConvert;
    }
}
