package com.oplus.tbluniformeditor.plugins.aihd.engine;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* compiled from: IAihdEngine.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/engine/UploadParams;", "", "()V", "Request", "Response", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class UploadParams {
    public static final UploadParams INSTANCE = new UploadParams();

    /* compiled from: IAihdEngine.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/engine/UploadParams$Request;", "", "()V", "HEIGHT", "", "IMG", ExifInterface.TAG_RW2_ISO, "IS_FROM_CAMERA", "PRODUCT_ID", "TELEPHOTO", "WIDTH", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Request {
        public static final String HEIGHT = "height";
        public static final String IMG = "img";
        public static final Request INSTANCE = new Request();
        public static final String ISO = "iso";
        public static final String IS_FROM_CAMERA = "isFromCamera";
        public static final String PRODUCT_ID = "product_id";
        public static final String TELEPHOTO = "telephoto";
        public static final String WIDTH = "width";

        private Request() {
        }
    }

    /* compiled from: IAihdEngine.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/engine/UploadParams$Response;", "", "()V", "CODE", "", "MESSAGE", "REFUSED_TYPE", "REQUEST_ID", "SUCCESS", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Response {
        public static final String CODE = "code";
        public static final Response INSTANCE = new Response();
        public static final String MESSAGE = "message";
        public static final String REFUSED_TYPE = "refusedType";
        public static final String REQUEST_ID = "requestId";
        public static final String SUCCESS = "success";

        private Response() {
        }
    }

    private UploadParams() {
    }
}
