package com.customer.feedback.sdk.model;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\t\u0003\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData;", "", "()V", "Brand", "Companion", "Contact", "Feedback", "Log", ExifInterface.TAG_MODEL, "OpenId", "Os", "Statistics", "Lcom/customer/feedback/sdk/model/RequestData$Brand;", "Lcom/customer/feedback/sdk/model/RequestData$Contact;", "Lcom/customer/feedback/sdk/model/RequestData$Feedback;", "Lcom/customer/feedback/sdk/model/RequestData$Log;", "Lcom/customer/feedback/sdk/model/RequestData$Model;", "Lcom/customer/feedback/sdk/model/RequestData$OpenId;", "Lcom/customer/feedback/sdk/model/RequestData$Os;", "Lcom/customer/feedback/sdk/model/RequestData$Statistics;", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class RequestData {
    public static final Companion Companion = new Companion(null);
    public static final String TYPE_BRAND = "brand";
    public static final String TYPE_CONTACT = "contact";
    public static final String TYPE_FEEDBACK = "feedback";
    public static final String TYPE_LOG = "log";
    public static final String TYPE_MODEL = "model";
    public static final String TYPE_OPEN_ID = "openId";
    public static final String TYPE_OS = "os";
    public static final String TYPE_STATISTICS = "statistics";

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Brand;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Brand extends RequestData {
        private final String content;
        private final String des;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public Brand(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "des");
            Intrinsics.checkNotNullParameter(str2, "content");
            this.des = str;
            this.content = str2;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Companion;", "", "()V", "TYPE_BRAND", "", "TYPE_CONTACT", "TYPE_FEEDBACK", "TYPE_LOG", "TYPE_MODEL", "TYPE_OPEN_ID", "TYPE_OS", "TYPE_STATISTICS", "fromString", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "content", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RequestData fromString(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "des");
            Intrinsics.checkNotNullParameter(str2, "content");
            switch (str.hashCode()) {
                case -1010580219:
                    if (str.equals(RequestData.TYPE_OPEN_ID)) {
                        return new OpenId(str, str2);
                    }
                    break;
                case -191501435:
                    if (str.equals(RequestData.TYPE_FEEDBACK)) {
                        return new Feedback(str, str2);
                    }
                    break;
                case -94588637:
                    if (str.equals(RequestData.TYPE_STATISTICS)) {
                        return new Statistics(str, str2);
                    }
                    break;
                case 3556:
                    if (str.equals(RequestData.TYPE_OS)) {
                        return new Os(str, str2);
                    }
                    break;
                case 107332:
                    if (str.equals(RequestData.TYPE_LOG)) {
                        return new Log(str, str2);
                    }
                    break;
                case 93997959:
                    if (str.equals(RequestData.TYPE_BRAND)) {
                        return new Brand(str, str2);
                    }
                    break;
                case 104069929:
                    if (str.equals(RequestData.TYPE_MODEL)) {
                        return new Model(str, str2);
                    }
                    break;
                case 951526432:
                    if (str.equals(RequestData.TYPE_CONTACT)) {
                        return new Contact(str, str2);
                    }
                    break;
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Contact;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Contact extends RequestData {
        private final String content;
        private final String des;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public Contact(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "des");
            Intrinsics.checkNotNullParameter(str2, "content");
            this.des = str;
            this.content = str2;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Feedback;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Feedback extends RequestData {
        private final String content;
        private final String des;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public Feedback(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "des");
            Intrinsics.checkNotNullParameter(str2, "content");
            this.des = str;
            this.content = str2;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Log;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Log extends RequestData {
        private final String content;
        private final String des;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public Log(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "des");
            Intrinsics.checkNotNullParameter(str2, "content");
            this.des = str;
            this.content = str2;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Model;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Model extends RequestData {
        private final String content;
        private final String des;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public Model(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "des");
            Intrinsics.checkNotNullParameter(str2, "content");
            this.des = str;
            this.content = str2;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$OpenId;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class OpenId extends RequestData {
        private final String content;
        private final String des;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public OpenId(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "des");
            Intrinsics.checkNotNullParameter(str2, "content");
            this.des = str;
            this.content = str2;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Os;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Os extends RequestData {
        private final String content;
        private final String des;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public Os(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "des");
            Intrinsics.checkNotNullParameter(str2, "content");
            this.des = str;
            this.content = str2;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/model/RequestData$Statistics;", "Lcom/customer/feedback/sdk/model/RequestData;", "des", "", "content", "(Ljava/lang/String;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getDes", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Statistics extends RequestData {
        private final String content;
        private final String des;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public Statistics(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "des");
            Intrinsics.checkNotNullParameter(str2, "content");
            this.des = str;
            this.content = str2;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDes() {
            return this.des;
        }
    }

    private RequestData() {
    }

    public /* synthetic */ RequestData(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
