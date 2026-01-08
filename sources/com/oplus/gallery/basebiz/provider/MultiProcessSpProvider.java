package com.oplus.gallery.basebiz.provider;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.k03;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m7a;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.xdo;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: MultiProcessSpProvider.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 /2\u00020\u0001:\u000201B\u0007¢\u0006\u0004\b-\u0010.J-\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0003¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u000bH\u0016JM\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J;\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J1\u0010$\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0015H\u0016¢\u0006\u0004\b$\u0010%R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020'0&8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020'0&8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010+\u001a\u00020\u000b8BX\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00062"}, d2 = {"Lcom/oplus/gallery/basebiz/provider/MultiProcessSpProvider;", "Landroid/content/ContentProvider;", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/content/Context;", "context", "", "name", "value", "", "save", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Object;)V", "", "interceptAndSave", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Object;)Z", "type", "", "getValue", "interceptGetValue", "onCreate", "Landroid/net/Uri;", "uri", "", "projection", "selection", "selectionArgs", "sortOrder", "Landroid/database/Cursor;", AIAskManager.KEY_QUERY, "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "Landroid/content/ContentValues;", "values", "insert", "", IndexProtocol.METHOD_UPDATE, "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "getType", IndexProtocol.METHOD_DELETE, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "", "Lcom/oplus/gallery/basebiz/provider/MultiProcessSpProvider$b;", "interceptSaveMap", "Ljava/util/Map;", "interceptGetMap", "isSupportHdr", "()Z", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "b", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMultiProcessSpProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiProcessSpProvider.kt\ncom/oplus/gallery/basebiz/provider/MultiProcessSpProvider\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,247:1\n29#2:248\n81#3:249\n*S KotlinDebug\n*F\n+ 1 MultiProcessSpProvider.kt\ncom/oplus/gallery/basebiz/provider/MultiProcessSpProvider\n*L\n142#1:248\n142#1:249\n*E\n"})
/* loaded from: classes8.dex */
public final class MultiProcessSpProvider extends ContentProvider {
    public static final a Companion = new a();
    private static final String INTERRUPT_SP_BRIGHTEN_COMPARE = "pref_brighten_compare_key";
    private static final String INTERRUPT_SP_LOCAL_HDR = "pref_local_hdr_key";
    private static final String TAG = "MultiProcessSpProvider";
    private final Map<String, b> interceptSaveMap = MapsKt.mapOf(TuplesKt.to(INTERRUPT_SP_BRIGHTEN_COMPARE, new b(new e(this), "brighten_compare_switch")), TuplesKt.to(INTERRUPT_SP_LOCAL_HDR, new b(new f(this), "local_hdr_switch")));
    private final Map<String, b> interceptGetMap = MapsKt.mapOf(TuplesKt.to(INTERRUPT_SP_BRIGHTEN_COMPARE, new b(new c(this), "brighten_compare_switch")), TuplesKt.to(INTERRUPT_SP_LOCAL_HDR, new b(new d(this), "local_hdr_switch_read")));

    /* compiled from: MultiProcessSpProvider.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* compiled from: MultiProcessSpProvider.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f13469a = "boolean";
        public final String b;
        public final Function0<Boolean> c;

        public b(Function0 function0, String str) {
            Intrinsics.checkNotNullParameter("boolean", "dataType");
            Intrinsics.checkNotNullParameter(str, "configKey");
            this.b = str;
            this.c = function0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f13469a, bVar.f13469a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int b = nl.b(this.b, this.f13469a.hashCode() * 31, 31);
            Function0<Boolean> function0 = this.c;
            if (function0 == null) {
                i = 0;
            } else {
                i = function0.hashCode();
            }
            return b + i;
        }

        public final String toString() {
            return "ConvertBean(dataType=" + this.f13469a + ", configKey=" + this.b + ", preCheckInvoke=" + this.c + ')';
        }
    }

    /* compiled from: MultiProcessSpProvider.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ MultiProcessSpProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(MultiProcessSpProvider multiProcessSpProvider) {
            super(0);
            this.this$0 = multiProcessSpProvider;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.isSupportHdr());
        }
    }

    /* compiled from: MultiProcessSpProvider.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ MultiProcessSpProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(MultiProcessSpProvider multiProcessSpProvider) {
            super(0);
            this.this$0 = multiProcessSpProvider;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.isSupportHdr());
        }
    }

    /* compiled from: MultiProcessSpProvider.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ MultiProcessSpProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(MultiProcessSpProvider multiProcessSpProvider) {
            super(0);
            this.this$0 = multiProcessSpProvider;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.isSupportHdr());
        }
    }

    /* compiled from: MultiProcessSpProvider.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        final /* synthetic */ MultiProcessSpProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(MultiProcessSpProvider multiProcessSpProvider) {
            super(0);
            this.this$0 = multiProcessSpProvider;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.isSupportHdr());
        }
    }

    private final Object getValue(Context context, String str, String str2) {
        kg8.b(TAG, 3, k03.b("getValue name:", str, " type:", str2));
        Object interceptGetValue = interceptGetValue(str, str2);
        if (interceptGetValue != null) {
            StringBuilder a2 = xdo.a("getValue hdr name:", str, " type:", str2, " value:");
            a2.append(interceptGetValue);
            kg8.b(TAG, 3, a2.toString());
            return interceptGetValue;
        } else if (!r8j.a(context, null, str)) {
            return null;
        } else {
            if (StringsKt__StringsJVMKt.equals(str2, "string", true)) {
                return r8j.g(context, null, str, null);
            }
            if (StringsKt__StringsJVMKt.equals(str2, "boolean", true)) {
                return Boolean.valueOf(r8j.b(context, null, str, false));
            }
            if (StringsKt__StringsJVMKt.equals(str2, "int", true)) {
                return Integer.valueOf(r8j.d(context, null, str, 0));
            }
            if (StringsKt__StringsJVMKt.equals(str2, PluginConfig.XML_TAG_LONG, true)) {
                return Long.valueOf(r8j.e(context, null, str, 0));
            }
            if (StringsKt__StringsJVMKt.equals(str2, "float", true)) {
                return Float.valueOf(r8j.c(context, null, str, 0.0f));
            }
            return null;
        }
    }

    @SuppressLint({"ConfigApiCallError"})
    private final <T> boolean interceptAndSave(Context context, String str, T t) {
        b bVar;
        boolean z;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Boolean bool;
        try {
            bVar = this.interceptSaveMap.get(str);
        } catch (Throwable th) {
            kg8.l(TAG, 3, "interruptAndSave error", th);
        }
        if (bVar == null) {
            return false;
        }
        Function0<Boolean> function0 = bVar.c;
        if (function0 == null || !function0.invoke().booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(m7a.class);
        } else {
            autoCloseable = null;
        }
        m7a m7a = (m7a) autoCloseable;
        if (Intrinsics.areEqual(bVar.f13469a, "boolean")) {
            if (t instanceof Boolean) {
                bool = (Boolean) t;
            } else {
                bool = null;
            }
            if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                if (m7a != null) {
                    m7a.w2(bVar.b, booleanValue);
                    AutoCloseableKt.closeFinally(m7a, null);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0029 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002a A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #0 {all -> 0x005c, blocks: (B:3:0x0006, B:7:0x0013, B:9:0x0018, B:15:0x002a, B:18:0x0032, B:20:0x003a, B:22:0x0044), top: B:26:0x0006 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object interceptGetValue(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "MultiProcessSpProvider"
            java.lang.String r1 = "interceptGetValue param type:"
            r2 = 3
            r3 = 0
            java.util.Map<java.lang.String, com.oplus.gallery.basebiz.provider.MultiProcessSpProvider$b> r7 = r7.interceptGetMap     // Catch: all -> 0x005c
            java.lang.Object r7 = r7.get(r8)     // Catch: all -> 0x005c
            com.oplus.gallery.basebiz.provider.MultiProcessSpProvider$b r7 = (com.oplus.gallery.basebiz.provider.MultiProcessSpProvider.b) r7     // Catch: all -> 0x005c
            if (r7 != 0) goto L_0x0011
            return r3
        L_0x0011:
            java.lang.String r8 = r7.f13469a
            kotlin.jvm.functions.Function0<java.lang.Boolean> r4 = r7.c     // Catch: all -> 0x005c
            r5 = 0
            if (r4 == 0) goto L_0x0026
            java.lang.Object r4 = r4.invoke()     // Catch: all -> 0x005c
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: all -> 0x005c
            boolean r4 = r4.booleanValue()     // Catch: all -> 0x005c
            r6 = 1
            if (r4 != r6) goto L_0x0026
            goto L_0x0027
        L_0x0026:
            r6 = r5
        L_0x0027:
            if (r6 != 0) goto L_0x002a
            return r3
        L_0x002a:
            boolean r4 = kotlin.text.StringsKt.k(r9, r8)     // Catch: all -> 0x005c
            java.lang.String r7 = r7.b
            if (r4 == 0) goto L_0x0044
            java.lang.String r9 = "boolean"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)     // Catch: all -> 0x005c
            if (r8 == 0) goto L_0x0062
            r8 = 6
            boolean r7 = com.oplus.aiunit.vision.bq4.e(r7, r5, r8)     // Catch: all -> 0x005c
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch: all -> 0x005c
            return r7
        L_0x0044:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: all -> 0x005c
            r8.<init>(r1)     // Catch: all -> 0x005c
            r8.append(r9)     // Catch: all -> 0x005c
            java.lang.String r9 = " is not equals config type:"
            r8.append(r9)     // Catch: all -> 0x005c
            r8.append(r7)     // Catch: all -> 0x005c
            java.lang.String r7 = r8.toString()     // Catch: all -> 0x005c
            com.oplus.aiunit.vision.kg8.G(r2, r0, r7)     // Catch: all -> 0x005c
            goto L_0x0062
        L_0x005c:
            r7 = move-exception
            java.lang.String r8 = "interruptGetValue error"
            com.oplus.aiunit.vision.kg8.l(r0, r2, r8, r7)
        L_0x0062:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.provider.MultiProcessSpProvider.interceptGetValue(java.lang.String, java.lang.String):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final boolean isSupportHdr() {
        if (bq4.e("feature_is_support_local_hdr", false, 6) || bq4.e("feature_is_support_ultra_hdr", false, 6)) {
            return true;
        }
        return false;
    }

    private final synchronized <T> void save(Context context, String str, T t) {
        kg8.b(TAG, 3, "save name:" + str + " value:" + t);
        if (interceptAndSave(context, str, t)) {
            kg8.b(TAG, 3, "interruptAndSave name:" + str + " value:" + t);
            return;
        }
        SharedPreferences.Editor edit = r8j.f(context, null).edit();
        if (t instanceof Boolean) {
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.Boolean");
            edit.putBoolean(str, ((Boolean) t).booleanValue());
        } else if (t instanceof String) {
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.String");
            edit.putString(str, (String) t);
        } else if (t instanceof Integer) {
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.Int");
            edit.putInt(str, ((Integer) t).intValue());
        } else if (t instanceof Long) {
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.Long");
            edit.putLong(str, ((Long) t).longValue());
        } else if (t instanceof Float) {
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type kotlin.Float");
            edit.putFloat(str, ((Float) t).floatValue());
        }
        edit.apply();
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Object obj;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Context context = getContext();
        if (context == null) {
            return null;
        }
        String str = uri.getPathSegments().get(1);
        if (!(contentValues == null || (obj = contentValues.get("value")) == null)) {
            Intrinsics.checkNotNull(str);
            save(context, str, obj);
        }
        context.getContentResolver().notifyChange(uri, null);
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Context context = getContext();
        if (context == null) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        String str3 = pathSegments.get(0);
        String str4 = pathSegments.get(1);
        Intrinsics.checkNotNull(str4);
        Intrinsics.checkNotNull(str3);
        String valueOf = String.valueOf(getValue(context, str4, str3));
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"value"});
        matrixCursor.addRow(new Object[]{valueOf});
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        insert(uri, contentValues);
        return 0;
    }
}
