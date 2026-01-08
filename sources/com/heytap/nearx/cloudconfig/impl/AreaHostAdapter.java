package com.heytap.nearx.cloudconfig.impl;

import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.cloudconfig.AreaHostEntity;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.api.EntityAdapter;
import com.heytap.nearx.cloudconfig.observable.Observable;
import com.heytap.nearx.cloudconfig.util.UtilsKt;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.j0c;
import com.oplus.aiunit.vision.lda;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.InetAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.FilenameUtils;

/* compiled from: AreaHostAdapter.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 (*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001(B'\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010#\u001a\u00020!\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J4\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0002J\u0016\u0010\r\u001a\u00020\f*\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004H\u0002J5\u0010\u0013\u001a\u0004\u0018\u00018\u0003\"\u0004\b\u0002\u0010\u000e\"\u0004\b\u0003\u0010\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006)"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/AreaHostAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lcom/heytap/nearx/cloudconfig/impl/EntitiesAdapterImpl;", "", "configCode", "areaCode", "sourceHost", TriggerEvent.NOTIFICATION_TAG, "", "spliceAreaHost", "code", "", "i", "ResultT", "ReturnT", "Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;", AIAskManager.KEY_QUERY_PARAMS, "queryList", "wrap", "(Lcom/heytap/nearx/cloudconfig/bean/EntityQueryParams;Ljava/util/List;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/j0c;", "logger", "Lcom/oplus/aiunit/vision/j0c;", "Lkotlin/text/Regex;", "URL_REGEX", "Lkotlin/text/Regex;", "HOST_REGEX", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfig", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "getCloudConfig", "()Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "Ljava/lang/reflect/Type;", "returnType", "entityType", "", "isAsync", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Ljava/lang/reflect/Type;Ljava/lang/reflect/Type;Z)V", "Companion", "cloudconfig-area_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class AreaHostAdapter<T, R> extends EntitiesAdapterImpl<T, R> {
    public static final Companion Companion = new Companion(null);
    private static final EntityAdapter.Factory FACTORY = new EntityAdapter.Factory() { // from class: com.heytap.nearx.cloudconfig.impl.AreaHostAdapter$Companion$FACTORY$1
        public final Type entityType(Type type, Type type2) {
            Intrinsics.checkParameterIsNotNull(type, "returnType");
            Intrinsics.checkParameterIsNotNull(type2, "entityType");
            if (Intrinsics.areEqual(type2, List.class)) {
                return UtilsKt.getRawType(UtilsKt.getParameterUpperBound(0, (ParameterizedType) type));
            }
            return type2;
        }

        @Override // com.heytap.nearx.cloudconfig.api.EntityAdapter.Factory
        public EntityAdapter<?, ?> get(Type type, Annotation[] annotationArr, CloudConfigCtrl cloudConfigCtrl) {
            Intrinsics.checkParameterIsNotNull(type, "returnType");
            Intrinsics.checkParameterIsNotNull(annotationArr, "annotations");
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfig");
            Class<?> rawType = UtilsKt.getRawType(type);
            if (Intrinsics.areEqual(entityType(type, rawType), AreaHostEntity.class)) {
                return new AreaHostAdapter(cloudConfigCtrl, type, rawType, false);
            }
            if (!(type instanceof ParameterizedType)) {
                return null;
            }
            Type parameterUpperBound = UtilsKt.getParameterUpperBound(0, (ParameterizedType) type);
            Class<?> rawType2 = UtilsKt.getRawType(parameterUpperBound);
            if ((!Intrinsics.areEqual(rawType, Observable.class)) || (!Intrinsics.areEqual(entityType(parameterUpperBound, rawType2), AreaHostEntity.class))) {
                return null;
            }
            return new AreaHostAdapter(cloudConfigCtrl, type, rawType2, true);
        }
    };
    private final CloudConfigCtrl cloudConfig;
    private final j0c logger;
    private final Regex URL_REGEX = new Regex("((http|ftp|https):\\/\\/)?[\\w\\-_]+(\\.[\\w\\-_]+)+([\\w\\-\\.,@?^=%&:/~\\+#]*[\\w\\-\\@?^=%&/~\\+#])?");
    private final Regex HOST_REGEX = new Regex("[0-9a-zA-Z]([-.\\\\w]*[0-9a-zA-Z])*(:(0-9)*)*");

    /* compiled from: AreaHostAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/AreaHostAdapter$Companion;", "", "()V", "FACTORY", "Lcom/heytap/nearx/cloudconfig/api/EntityAdapter$Factory;", "getFACTORY", "()Lcom/heytap/nearx/cloudconfig/api/EntityAdapter$Factory;", "cloudconfig-area_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public final EntityAdapter.Factory getFACTORY() {
            return AreaHostAdapter.FACTORY;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AreaHostAdapter(CloudConfigCtrl cloudConfigCtrl, Type type, Type type2, boolean z) {
        super(cloudConfigCtrl, type, type2, z);
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfig");
        Intrinsics.checkParameterIsNotNull(type, "returnType");
        Intrinsics.checkParameterIsNotNull(type2, "entityType");
        this.cloudConfig = cloudConfigCtrl;
        this.logger = cloudConfigCtrl.getLogger();
    }

    private final void i(String str, String str2) {
        j0c j0c = this.logger;
        j0c.f("DynamicAreaHost[" + str2 + ']', str, null, new Object[0]);
    }

    public static /* synthetic */ void i$default(AreaHostAdapter areaHostAdapter, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "";
        }
        areaHostAdapter.i(str, str2);
    }

    private final List<T> spliceAreaHost(String str, String str2, String str3, String str4) {
        boolean z;
        String str5;
        InetAddress[] inetAddressArr;
        List<T> list;
        List<String> groupValues;
        if (!this.cloudConfig.isNetworkAvailable()) {
            i("②>> 降级拼接域名失败，无可用网络", str);
            return CollectionsKt.emptyList();
        }
        boolean z2 = false;
        if (str3 == null || str3.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || !this.URL_REGEX.matches(str3)) {
            i(lda.b("②>> 降级拼接域名失败，未知的域名: ", str3), str);
            return CollectionsKt.emptyList();
        }
        List<T> list2 = null;
        MatchResult find$default = Regex.find$default(this.HOST_REGEX, str3, 0, 2, null);
        if (find$default == null || (groupValues = find$default.getGroupValues()) == null || (str5 = groupValues.get(0)) == null) {
            Uri parse = Uri.parse(str3);
            Intrinsics.checkExpressionValueIsNotNull(parse, "Uri.parse(sourceHost)");
            str5 = parse.getHost();
        }
        if (str5 != null) {
            String str6 = (String) StringsKt__StringsKt.split$default(str5, new char[]{FilenameUtils.EXTENSION_SEPARATOR}, false, 0, 6, (Object) null).get(0);
            StringBuilder a2 = d61.a(str6, Soundex.SILENT_MARKER);
            if (str2 != null) {
                String lowerCase = str2.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                a2.append(lowerCase);
                String str7 = StringsKt__StringsJVMKt.replace$default(str5, str6, a2.toString(), false, 4, (Object) null);
                try {
                    inetAddressArr = InetAddress.getAllByName(str7);
                } catch (Exception unused) {
                    inetAddressArr = new InetAddress[0];
                }
                Intrinsics.checkExpressionValueIsNotNull(inetAddressArr, "addresses");
                if (inetAddressArr.length == 0) {
                    z2 = true;
                }
                if (true ^ z2) {
                    i(lda.b("②>> 使用域名降级策略, 尝试拼接域名: ", str7), str);
                    StringBuilder a3 = d61.a(str6, Soundex.SILENT_MARKER);
                    String lowerCase2 = str2.toLowerCase();
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase2, "(this as java.lang.String).toLowerCase()");
                    a3.append(lowerCase2);
                    list = CollectionsKt.listOf(new AreaHostEntity(str2, StringsKt__StringsJVMKt.replace$default(str3, str6, a3.toString(), false, 4, (Object) null), str2, str4, 2));
                } else {
                    i(lda.b("②>> 降级拼接域名失败，未知的域名: ", str7), str);
                    list = CollectionsKt.emptyList();
                }
                list2 = list;
                if (list2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<T>");
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        }
        return list2;
    }

    public static /* synthetic */ List spliceAreaHost$default(AreaHostAdapter areaHostAdapter, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = "";
        }
        return areaHostAdapter.spliceAreaHost(str, str2, str3, str4);
    }

    public final CloudConfigCtrl getCloudConfig() {
        return this.cloudConfig;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006a, code lost:
        if (r2 != null) goto L_0x0072;
     */
    @Override // com.heytap.nearx.cloudconfig.impl.EntitiesAdapterImpl, com.heytap.nearx.cloudconfig.impl.IDataWrapper
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <ResultT, ReturnT> ReturnT wrap(com.heytap.nearx.cloudconfig.bean.EntityQueryParams r12, java.util.List<? extends ResultT> r13) {
        /*
        // Method dump skipped, instructions count: 282
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.impl.AreaHostAdapter.wrap(com.heytap.nearx.cloudconfig.bean.EntityQueryParams, java.util.List):java.lang.Object");
    }
}
