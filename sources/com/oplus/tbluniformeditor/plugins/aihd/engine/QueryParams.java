package com.oplus.tbluniformeditor.plugins.aihd.engine;

import kotlin.Metadata;

/* compiled from: IAihdEngine.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/engine/QueryParams;", "", "()V", "Request", "Response", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class QueryParams {
    public static final QueryParams INSTANCE = new QueryParams();

    /* compiled from: IAihdEngine.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/engine/QueryParams$Request;", "", "()V", "REQUEST_ID", "", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Request {
        public static final Request INSTANCE = new Request();
        public static final String REQUEST_ID = "requestId";

        private Request() {
        }
    }

    /* compiled from: IAihdEngine.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/engine/QueryParams$Response;", "", "()V", "CODE", "", "IMAGE", "STATUS", "SUCCESS", "Status", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Response {
        public static final String CODE = "code";
        public static final String IMAGE = "image";
        public static final Response INSTANCE = new Response();
        public static final String STATUS = "status";
        public static final String SUCCESS = "success";

        /* compiled from: IAihdEngine.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/engine/QueryParams$Response$Status;", "", "()V", "FAILURE", "", "NEW_WORK", "NOT_FACE", "PROCESSING", "SUCCESS", "TIMEOUT", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes2.dex */
        public static final class Status {
            public static final int FAILURE = 3;
            public static final Status INSTANCE = new Status();
            public static final int NEW_WORK = 0;
            public static final int NOT_FACE = 20;
            public static final int PROCESSING = 1;
            public static final int SUCCESS = 2;
            public static final int TIMEOUT = 4;

            private Status() {
            }
        }

        private Response() {
        }
    }

    private QueryParams() {
    }
}
