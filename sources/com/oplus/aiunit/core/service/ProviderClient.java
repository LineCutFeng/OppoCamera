package com.oplus.aiunit.core.service;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.data.ConfigKt;
import com.oplus.aiunit.core.data.ParamsKt;
import com.oplus.aiunit.core.data.ServiceType;
import com.oplus.aiunit.core.data.SimpleUnitInfo;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.core.utils.AuthUtil;
import com.oplus.aiunit.vision.it1;
import com.oplus.dmp.sdk.BusinessConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.IOUtils;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/core/service/ProviderClient;", "", "()V", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ProviderClient {
    public static final Companion Companion = new Companion(null);
    private static final String TAG;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0007J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0007J0\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00142\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0007J \u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/core/service/ProviderClient$Companion;", "", "()V", "TAG", "", NotificationCompat.CATEGORY_CALL, "Landroid/os/Bundle;", "context", "Landroid/content/Context;", "type", "Lcom/oplus/aiunit/core/data/ServiceType;", BusinessConstants.PARAM_ARG, "extras", "method", "callUnitSupported", "", "detectName", "queryUnitInfo", "Ljava/util/ArrayList;", "Lcom/oplus/aiunit/core/data/SimpleUnitInfo;", "Lkotlin/collections/ArrayList;", "queryUnitSupported", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ServiceType.values().length];
                try {
                    iArr[ServiceType.AIUNIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ServiceType.OCRSERVICE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Bundle call$default(Companion companion, Context context, ServiceType serviceType, String str, Bundle bundle, String str2, int i, Object obj) {
            if ((i & 16) != 0) {
                str2 = ParamsKt.METHOD_COMMON_CALL;
            }
            return companion.call(context, serviceType, str, bundle, str2);
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:0x0033 */
        /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: android.content.Context */
        /* JADX DEBUG: Multi-variable search result rejected for r10v1, resolved type: android.content.ContentProviderClient */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference failed for: r10v13 */
        /* JADX WARN: Type inference failed for: r10v14 */
        @JvmStatic
        public final Bundle call(Context context, ServiceType serviceType, String str, Bundle bundle, String str2) {
            String str3;
            long currentTimeMillis;
            long j;
            RemoteException e;
            ContentProviderClient contentProviderClient;
            Throwable th;
            String str4;
            Bundle bundle2;
            Integer num;
            String str5 = "] ms";
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(serviceType, "type");
            Intrinsics.checkNotNullParameter(bundle, "extras");
            Intrinsics.checkNotNullParameter(str2, "method");
            int i = WhenMappings.$EnumSwitchMapping$0[serviceType.ordinal()];
            if (i == 1) {
                str3 = ConfigKt.AIUNIT_OPEN_PROVIDER_URI;
            } else if (i != 2) {
                return null;
            } else {
                str3 = ConfigKt.OCRSERVICE_OPEN_PROVIDER_URI;
            }
            try {
                currentTimeMillis = System.currentTimeMillis();
                try {
                    Uri parse = Uri.parse(str3);
                    Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                    contentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(parse);
                    try {
                        if (serviceType == ServiceType.AIUNIT) {
                            str4 = ConfigKt.AIUNIT_OPEN_AUTHORITY;
                        } else {
                            str4 = ConfigKt.OCRSERVICE_OPEN_AUTHORITY;
                        }
                        if (contentProviderClient != null) {
                            bundle2 = contentProviderClient.call(str4, str2, str, bundle);
                        } else {
                            bundle2 = null;
                        }
                        StringBuilder sb = new StringBuilder("call: code = ");
                        if (bundle2 != null) {
                            num = Integer.valueOf(bundle2.getInt(ParamsKt.PARAM_KEY_ERROR_CODE, 0));
                        } else {
                            num = null;
                        }
                        sb.append(num);
                        sb.append(", result = ");
                        sb.append(bundle2);
                        AILog.i(ProviderClient.TAG, sb.toString());
                        return bundle2;
                    } catch (RemoteException e2) {
                        e = e2;
                        AILog.w(ProviderClient.TAG, "call " + bundle + " remote failed. " + e.getMessage());
                        if (contentProviderClient != null) {
                            contentProviderClient.close();
                        }
                        j = System.currentTimeMillis();
                        context = new StringBuilder("call ");
                        context.append(serviceType);
                        context.append(" cost[");
                        context.append(j - currentTimeMillis);
                        context.append(str5);
                        str5 = context.toString();
                        AILog.i(ProviderClient.TAG, str5);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        AILog.e(ProviderClient.TAG, "call " + bundle + " failed. " + th.getMessage());
                        if (contentProviderClient != null) {
                            contentProviderClient.close();
                        }
                        j = System.currentTimeMillis();
                        context = new StringBuilder("call ");
                        context.append(serviceType);
                        context.append(" cost[");
                        context.append(j - currentTimeMillis);
                        context.append(str5);
                        str5 = context.toString();
                        AILog.i(ProviderClient.TAG, str5);
                        return null;
                    }
                } catch (RemoteException e3) {
                    e = e3;
                    contentProviderClient = null;
                } catch (Throwable th3) {
                    th = th3;
                    contentProviderClient = null;
                }
            } finally {
                if (context != 0) {
                    context.close();
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                AILog.i(ProviderClient.TAG, "call " + serviceType + " cost[" + (currentTimeMillis2 - currentTimeMillis) + str5);
            }
        }

        @JvmStatic
        public final boolean callUnitSupported(Context context, String str, ServiceType serviceType) {
            String str2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            Intrinsics.checkNotNullParameter(serviceType, "type");
            ContentResolver contentResolver = context.getContentResolver();
            Bundle bundle = new Bundle();
            bundle.putInt(ParamsKt.PARAM_KEY_SDK_VERSION, 207);
            bundle.putString("package::unit_name", str);
            bundle.putString(ParamsKt.PARAM_KEY_AUTH_STYLE, AuthUtil.getAuthStyle(context));
            Bundle bundle2 = null;
            try {
                if (serviceType == ServiceType.AIUNIT) {
                    str2 = ConfigKt.AIUNIT_OPEN_AUTHORITY;
                } else {
                    str2 = ConfigKt.OCRSERVICE_OPEN_AUTHORITY;
                }
                bundle2 = contentResolver.call(str2, ParamsKt.METHOD_CHECK_UNIT_SUPPORTED, (String) null, bundle);
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("callUnitSupported ");
                sb.append(serviceType);
                sb.append(' ');
                sb.append(str);
                sb.append(" err. ");
                it1.b(e, sb, ProviderClient.TAG);
            }
            boolean z = false;
            if (bundle2 != null) {
                z = bundle2.getBoolean(ParamsKt.PARAM_KEY_UNIT_CHECK_SUPPORTED_RESULT, false);
            }
            AILog.i(ProviderClient.TAG, "callUnitSupported " + serviceType + ' ' + str + ": " + z + ' ');
            return z;
        }

        @JvmStatic
        public final ArrayList<SimpleUnitInfo> queryUnitInfo(Context context, String str, ServiceType serviceType) {
            String str2;
            int i;
            String str3;
            int i2;
            int i3;
            boolean z;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            Intrinsics.checkNotNullParameter(serviceType, "type");
            ContentResolver contentResolver = context.getContentResolver();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                if (serviceType == ServiceType.AIUNIT) {
                    str2 = ConfigKt.AIUNIT_QUERY_DETECT_INFO_URI;
                } else {
                    str2 = ConfigKt.OCRSERVICE_QUERY_DETECT_INFO_URI;
                }
                Cursor query = contentResolver.query(Uri.parse(str2 + IOUtils.DIR_SEPARATOR_UNIX + str), null, "enable_internet = ?", null, null);
                if (query != null && query.getCount() > 0) {
                    int columnIndex = query.getColumnIndex(ConfigKt.COLUMN_UNIT_ID);
                    int columnIndex2 = query.getColumnIndex(ConfigKt.COLUMN_UNIT_NAME);
                    int columnIndex3 = query.getColumnIndex(ConfigKt.COLUMN_UNIT_STATE);
                    int columnIndex4 = query.getColumnIndex(ConfigKt.COLUMN_UNIT_AVAILABLE);
                    int columnIndex5 = query.getColumnIndex(ConfigKt.COLUMN_UNIT_UNSUPPORTED_BY_SELF);
                    ArrayList<SimpleUnitInfo> arrayList = new ArrayList<>();
                    while (query.moveToNext()) {
                        if (columnIndex >= 0) {
                            i = query.getInt(columnIndex);
                        } else {
                            i = -1;
                        }
                        if (i > 0) {
                            if (columnIndex2 >= 0) {
                                str3 = query.getString(columnIndex2);
                            } else {
                                str3 = "";
                            }
                            if (columnIndex3 >= 0) {
                                i2 = columnIndex;
                                i3 = query.getInt(columnIndex3);
                            } else {
                                i2 = columnIndex;
                                i3 = 0;
                            }
                            Intrinsics.checkNotNull(str3);
                            SimpleUnitInfo simpleUnitInfo = new SimpleUnitInfo(i, str3, i3);
                            boolean z2 = true;
                            if (columnIndex4 >= 0) {
                                if (query.getInt(columnIndex4) == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                simpleUnitInfo.setAvailable(z);
                            }
                            if (columnIndex5 >= 0) {
                                if (query.getInt(columnIndex5) != 1) {
                                    z2 = false;
                                }
                                simpleUnitInfo.setUnsupportedBySelf(z2);
                            }
                            arrayList.add(simpleUnitInfo);
                            columnIndex = i2;
                        }
                    }
                    query.close();
                    long currentTimeMillis2 = System.currentTimeMillis();
                    AILog.i(ProviderClient.TAG, "queryUnitInfo " + serviceType + ' ' + str + ": [" + arrayList + "]. cost " + (currentTimeMillis2 - currentTimeMillis));
                    return arrayList;
                }
                AILog.d(ProviderClient.TAG, "queryUnitInfo failed by cursor is empty!");
                return new ArrayList<>();
            } catch (Exception e) {
                AILog.e(ProviderClient.TAG, "queryUnitInfo " + serviceType + ' ' + str + " err. " + e.getMessage());
                return new ArrayList<>();
            }
        }

        @JvmStatic
        public final boolean queryUnitSupported(Context context, String str, ServiceType serviceType) {
            String str2;
            String str3;
            int i;
            boolean z;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            Intrinsics.checkNotNullParameter(serviceType, "type");
            ContentResolver contentResolver = context.getContentResolver();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                if (serviceType == ServiceType.AIUNIT) {
                    str2 = ConfigKt.AIUNIT_QUERY_UNIT_URI;
                } else {
                    str2 = ConfigKt.OCRSERVICE_QUERY_UNIT_URI;
                }
                Cursor query = contentResolver.query(Uri.parse(str2 + IOUtils.DIR_SEPARATOR_UNIX + str), null, null, null);
                if (query != null && query.getCount() > 0) {
                    query.moveToNext();
                    int columnIndex = query.getColumnIndex(ConfigKt.COLUMN_UNIT_NAME);
                    int columnIndex2 = query.getColumnIndex(ConfigKt.COLUMN_UNIT_ID);
                    int columnIndex3 = query.getColumnIndex("enabled");
                    if (columnIndex >= 0) {
                        str3 = query.getString(columnIndex);
                    } else {
                        str3 = str;
                    }
                    if (columnIndex2 >= 0) {
                        i = query.getInt(columnIndex2);
                    } else {
                        i = 0;
                    }
                    if (columnIndex3 < 0 || query.getInt(columnIndex3) <= 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    query.close();
                    long currentTimeMillis2 = System.currentTimeMillis();
                    AILog.i(ProviderClient.TAG, "queryUnitSupported " + serviceType + ' ' + str + ": [" + str3 + ", " + i + ", " + z + "]. cost " + (currentTimeMillis2 - currentTimeMillis));
                    return z;
                }
                AILog.d(ProviderClient.TAG, "queryUnitSupported false by cursor is empty!");
                return false;
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("queryUnitSupported ");
                sb.append(serviceType);
                sb.append(' ');
                sb.append(str);
                sb.append(" err. ");
                it1.b(e, sb, ProviderClient.TAG);
                return false;
            }
        }
    }

    @JvmStatic
    public static final Bundle call(Context context, ServiceType serviceType, String str, Bundle bundle, String str2) {
        return Companion.call(context, serviceType, str, bundle, str2);
    }

    @JvmStatic
    public static final boolean callUnitSupported(Context context, String str, ServiceType serviceType) {
        return Companion.callUnitSupported(context, str, serviceType);
    }

    @JvmStatic
    public static final ArrayList<SimpleUnitInfo> queryUnitInfo(Context context, String str, ServiceType serviceType) {
        return Companion.queryUnitInfo(context, str, serviceType);
    }

    @JvmStatic
    public static final boolean queryUnitSupported(Context context, String str, ServiceType serviceType) {
        return Companion.queryUnitSupported(context, str, serviceType);
    }
}
