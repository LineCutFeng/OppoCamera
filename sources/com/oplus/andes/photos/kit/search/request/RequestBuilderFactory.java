package com.oplus.andes.photos.kit.search.request;

import com.oplus.aiunit.vision.cvd;
import com.oplus.aiunit.vision.dv1;
import com.oplus.aiunit.vision.j5l;
import com.oplus.aiunit.vision.o13;
import com.oplus.aiunit.vision.p0b;
import com.oplus.aiunit.vision.zbd;
import com.oplus.aiunit.vision.zja;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RequestBuilderFactory.kt */
/* loaded from: classes7.dex */
public final class RequestBuilderFactory {

    /* compiled from: RequestBuilderFactory.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/andes/photos/kit/search/request/RequestBuilderFactory$RequestType;", "", "(Ljava/lang/String;I)V", "SQL", "INDEX", "MULTIMODAL", "OCR_SEMANTIC", "CAPTION", "libsearch_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class RequestType extends Enum<RequestType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RequestType[] $VALUES;
        public static final RequestType SQL = new RequestType("SQL", 0);
        public static final RequestType INDEX = new RequestType("INDEX", 1);
        public static final RequestType MULTIMODAL = new RequestType("MULTIMODAL", 2);
        public static final RequestType OCR_SEMANTIC = new RequestType("OCR_SEMANTIC", 3);
        public static final RequestType CAPTION = new RequestType("CAPTION", 4);

        private static final /* synthetic */ RequestType[] $values() {
            return new RequestType[]{SQL, INDEX, MULTIMODAL, OCR_SEMANTIC, CAPTION};
        }

        static {
            RequestType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RequestType(String str, int i) {
        }

        public static EnumEntries<RequestType> getEntries() {
            return $ENTRIES;
        }

        public static RequestType valueOf(String str) {
            return (RequestType) Enum.valueOf(RequestType.class, str);
        }

        public static RequestType[] values() {
            return (RequestType[]) $VALUES.clone();
        }
    }

    /* compiled from: RequestBuilderFactory.kt */
    /* loaded from: classes7.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13210a;

        static {
            int[] iArr = new int[RequestType.values().length];
            try {
                iArr[RequestType.INDEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RequestType.MULTIMODAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RequestType.OCR_SEMANTIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RequestType.CAPTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RequestType.SQL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13210a = iArr;
        }
    }

    @JvmStatic
    public static final zja<Object, ? extends dv1> a(RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "searchRequestType");
        int i = a.f13210a[requestType.ordinal()];
        if (i == 1) {
            return new p0b();
        }
        if (i == 2) {
            return new zbd();
        }
        if (i == 3) {
            return new cvd();
        }
        if (i == 4) {
            return new o13();
        }
        if (i == 5) {
            return new j5l();
        }
        throw new NoWhenBranchMatchedException();
    }
}
