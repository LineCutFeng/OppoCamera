package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.oplus.aiunit.aikit.base.constants.RequestParamConstant;
import com.oplus.aiunit.breakframe.callback.BreakFrameCallback;
import com.oplus.aiunit.breakframe.data.ImageRspData;
import com.oplus.aiunit.breakframe.data.ProcessRspData;
import com.oplus.aiunit.breakframe.data.VideoRspData;
import com.oplus.aiunit.breakframe.request.BreakFrameRequest;
import com.oplus.gallery.collagepage.cache.TemporaryFileCategory;
import com.oplus.gallery.collagepage.viewmodel.popout.PopoutResultState;
import com.oplus.gallery.collagepage.viewmodel.popout.SourceType;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.io.File;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutFetcher.kt */
/* loaded from: classes8.dex */
public final class aih implements BreakFrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BreakFrameRequest f1947a;
    public final /* synthetic */ dih<Object> b;
    public final /* synthetic */ zih c;
    public final /* synthetic */ cih d;
    public final /* synthetic */ cjh e;

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;
        final /* synthetic */ String $errorMsg;
        final /* synthetic */ String $extraMsg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, String str, String str2) {
            super(0);
            this.$code = i;
            this.$errorMsg = str;
            this.$extraMsg = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onError] code = " + this.$code + " , errorMsg = " + this.$errorMsg + ", extraMsg = " + this.$extraMsg;
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ImageRspData $imageRspData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ImageRspData imageRspData) {
            super(0);
            this.$imageRspData = imageRspData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onImageDataAvailable] imageRspData = " + this.$imageRspData;
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onImageFinish]";
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ ProcessRspData $progressRspData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ProcessRspData processRspData) {
            super(0);
            this.$progressRspData = processRspData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onProcess] progress = " + this.$progressRspData.getProcess() + " , type = " + this.$progressRspData.getType();
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ VideoRspData $videoRspData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(VideoRspData videoRspData) {
            super(0);
            this.$videoRspData = videoRspData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onVideoDataAvailable] videoRspData = " + this.$videoRspData;
        }
    }

    /* compiled from: PopoutFetcher.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onVideoFinish]";
        }
    }

    public aih(BreakFrameRequest breakFrameRequest, dih<Object> dih, zih zih, cih cih, cjh cjh) {
        this.f1947a = breakFrameRequest;
        this.b = dih;
        this.c = zih;
        this.d = cih;
        this.e = cjh;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003c, code lost:
        if (r7 == null) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006b, code lost:
        if (r7 == null) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00a7, code lost:
        if (r1 == null) goto L_0x00a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00be, code lost:
        if (r7 == null) goto L_0x00c0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r7) {
        /*
        // Method dump skipped, instructions count: 249
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.aih.a(boolean):void");
    }

    @Override // com.oplus.aiunit.aikit.base.callback.BaseCallback
    public final void onError(int i, String str, String str2) {
        PopoutResultState popoutResultState;
        File b2;
        File b3;
        kg8.H("PopoutFetcher", 3, new a(i, str, str2));
        BreakFrameRequest breakFrameRequest = this.f1947a;
        String imageBackUri = breakFrameRequest.getImageBackUri();
        cih cih = this.d;
        if (!(imageBackUri == null || (b3 = m81.b(imageBackUri)) == null)) {
            cih.f2807a.invoke(TemporaryFileCategory.Popout, b3);
        }
        String videoBackUri = breakFrameRequest.getVideoBackUri();
        if (!(videoBackUri == null || (b2 = m81.b(videoBackUri)) == null)) {
            cih.f2807a.invoke(TemporaryFileCategory.Popout, b2);
        }
        switch (i) {
            case 0:
                popoutResultState = PopoutResultState.Success;
                break;
            case 400:
                NetworkMonitor.e();
                if (!NetworkMonitor.c()) {
                    popoutResultState = PopoutResultState.NetworkDisconnected;
                    break;
                } else {
                    popoutResultState = PopoutResultState.NetworkError;
                    break;
                }
            case 401:
            case 950:
            case RequestParamConstant.ERROR_CODE_NETWORK_NOT_CONNECT:
                popoutResultState = PopoutResultState.NetworkDisconnected;
                break;
            case CloudHttpStatusCode.BizFocusServerCode.HTTP_REQUEST_TOO_FREQUENT:
                popoutResultState = PopoutResultState.BusyError;
                break;
            case 504:
            case RequestParamConstant.ERROR_CODE_UP_DOWN_LOAD_TIMEOUT:
                popoutResultState = PopoutResultState.NetworkError;
                break;
            case 400001:
                popoutResultState = PopoutResultState.LabelNotSupportError;
                break;
            case 3000429:
                popoutResultState = PopoutResultState.DailyRequestLimitError;
                break;
            case 3000502:
                popoutResultState = PopoutResultState.ServiceRequestTimeoutError;
                break;
            case 3000600:
            case 3000603:
                popoutResultState = PopoutResultState.SensitiveContentError;
                break;
            default:
                popoutResultState = PopoutResultState.OtherError;
                break;
        }
        dih<Object> dih = this.b;
        synchronized (dih.d) {
            if (popoutResultState != dih.g) {
                dih.g = popoutResultState;
            }
            if (popoutResultState != null) {
                dih.l.invoke(popoutResultState);
                Unit unit = Unit.INSTANCE;
            }
        }
        dih.f(new bjh<>(null, false, 3));
        zih zih = this.c;
        zih.getClass();
        fw4.b(y41.f12395a, new vih(zih));
        zih.d = null;
    }

    @Override // com.oplus.aiunit.breakframe.callback.BreakFrameCallback
    public final void onImageDataAvailable(ImageRspData imageRspData) {
        kg8.c("PopoutFetcher", 3, new b(imageRspData));
        this.e.c = imageRspData;
    }

    @Override // com.oplus.aiunit.breakframe.callback.BreakFrameCallback
    public final void onImageFinish() {
        kg8.c("PopoutFetcher", 3, c.INSTANCE);
        cjh cjh = this.e;
        cjh.e = true;
        a(cjh.a());
    }

    @Override // com.oplus.aiunit.breakframe.callback.BreakFrameCallback
    public final void onProcess(ProcessRspData processRspData) {
        boolean z;
        Intrinsics.checkNotNullParameter(processRspData, "progressRspData");
        kg8.c("PopoutFetcher", 3, new d(processRspData));
        zih zih = this.c;
        zih.getClass();
        Intrinsics.checkNotNullParameter(processRspData, "progressRspData");
        String type = processRspData.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Float valueOf = Float.valueOf(processRspData.getProcess());
        Map<String, Float> map = zih.c;
        map.put(type, valueOf);
        String value = SourceType.LIVE_PHOTO.getValue();
        String str = zih.f13016a;
        if (!Intrinsics.areEqual(str, value) ? !Intrinsics.areEqual(str, SourceType.VIDEO.getValue()) ? !Intrinsics.areEqual(map.get("ImageUploading"), 100.0f) || Intrinsics.areEqual(map.get("ImageDownloading"), 100.0f) : !Intrinsics.areEqual(map.get("VideoUploading"), 100.0f) || Intrinsics.areEqual(map.get("VideoDownloading"), 100.0f) : !Intrinsics.areEqual(map.get("ImageUploading"), 100.0f) || !Intrinsics.areEqual(map.get("VideoUploading"), 100.0f) || Intrinsics.areEqual(map.get("ImageDownloading"), 100.0f) || Intrinsics.areEqual(map.get("VideoDownloading"), 100.0f)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            fw4.b(y41.f12395a, new xih(zih));
            return;
        }
        fw4.b(y41.f12395a, new yih(zih));
        Function1<? super Float, Unit> function1 = zih.d;
        if (function1 != null) {
            function1.invoke(Float.valueOf(zih.a(zih.e)));
        }
    }

    @Override // com.oplus.aiunit.breakframe.callback.BreakFrameCallback
    public final void onVideoDataAvailable(VideoRspData videoRspData) {
        kg8.c("PopoutFetcher", 3, new e(videoRspData));
        this.e.b = videoRspData;
    }

    @Override // com.oplus.aiunit.breakframe.callback.BreakFrameCallback
    public final void onVideoFinish() {
        kg8.c("PopoutFetcher", 3, f.INSTANCE);
        cjh cjh = this.e;
        cjh.d = true;
        a(cjh.a());
    }
}
