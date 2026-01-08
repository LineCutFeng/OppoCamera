package com.oplus.nearx.track.internal.storage.sp;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.i0c;
import com.oplus.aiunit.vision.tmm;
import com.oplus.aiunit.vision.vdo;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.nearx.track.internal.storage.BaseStorageProvider;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;

/* compiled from: MultiProcessSharedPreferencesProvider.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 -2\u00020\u0001:\u0002./B\u0007¢\u0006\u0004\b+\u0010,J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bH\u0002J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u000e\u001a\u00020\rH\u0016JQ\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\u0010\u0012\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0010\u0010\u0014\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J1\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R7\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040$j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`%8BX\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u00060"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/sp/MultiProcessSharedPreferencesProvider;", "Lcom/oplus/nearx/track/internal/storage/BaseStorageProvider;", "", "name", "", RequestParamConstant.RSP_KEY_MODE, "Landroid/content/SharedPreferences;", "getSystemSharedPreferences", "Ljava/util/ArrayList;", "keysModified", "", "notifyListeners", "makeAction", "", "onCreate", "Landroid/net/Uri;", "uri", "", "projection", "selection", "selectionArgs", "sortOrder", "Landroid/database/Cursor;", AIAskManager.KEY_QUERY, "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "getType", "Landroid/content/ContentValues;", "values", "insert", IndexProtocol.METHOD_DELETE, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", IndexProtocol.METHOD_UPDATE, "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "Landroid/content/UriMatcher;", "mUriMatcher", "Landroid/content/UriMatcher;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mListenersCount$delegate", "Lkotlin/Lazy;", "getMListenersCount", "()Ljava/util/HashMap;", "mListenersCount", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "b", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class MultiProcessSharedPreferencesProvider extends BaseStorageProvider {
    private static String AUTHORITY = null;
    private static Uri AUTHORITY_URI = null;
    private static final String TAG = "MultiProcessSharedPreferencesProvider";
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MultiProcessSharedPreferencesProvider.class), "mListenersCount", "getMListenersCount()Ljava/util/HashMap;"))};
    public static final b Companion = new b();
    private UriMatcher mUriMatcher = new UriMatcher(-1);
    private final Lazy mListenersCount$delegate = LazyKt.lazy(c.INSTANCE);

    /* compiled from: MultiProcessSharedPreferencesProvider.kt */
    /* loaded from: classes11.dex */
    public static final class a extends MatrixCursor {

        /* renamed from: a  reason: collision with root package name */
        public Bundle f15945a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bundle bundle) {
            super(new String[0], 0);
            Intrinsics.checkParameterIsNotNull(bundle, "extras");
            this.f15945a = bundle;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public final Bundle getExtras() {
            return this.f15945a;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public final Bundle respond(Bundle bundle) {
            Intrinsics.checkParameterIsNotNull(bundle, "extras");
            this.f15945a = bundle;
            return bundle;
        }
    }

    /* compiled from: MultiProcessSharedPreferencesProvider.kt */
    /* loaded from: classes11.dex */
    public static final class b {
    }

    /* compiled from: MultiProcessSharedPreferencesProvider.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<HashMap<String, Integer>> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, Integer> invoke() {
            return new HashMap<>();
        }
    }

    private final HashMap<String, Integer> getMListenersCount() {
        Lazy lazy = this.mListenersCount$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        return (HashMap) lazy.getValue();
    }

    private final SharedPreferences getSystemSharedPreferences(String str, int i) {
        Context context = getContext();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, i);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context!!.getSharedPreferences(name, mode)");
        return sharedPreferences;
    }

    private final String makeAction(String str) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%1$s_%2$s", Arrays.copyOf(new Object[]{MultiProcessSharedPreferences.class.getName(), str}, 2));
        Intrinsics.checkExpressionValueIsNotNull(format, "java.lang.String.format(format, *args)");
        return format;
    }

    private final void notifyListeners(String str, ArrayList<String> arrayList) {
        Context context;
        if (arrayList != null && (!arrayList.isEmpty()) && (context = getContext()) != null) {
            Intent intent = new Intent();
            intent.setAction(makeAction(str));
            Intrinsics.checkExpressionValueIsNotNull(context, "it");
            intent.setPackage(context.getPackageName());
            intent.putExtra("name", str);
            intent.putExtra("value", arrayList);
            context.sendBroadcast(intent);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        throw new UnsupportedOperationException("No external delete");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        throw new UnsupportedOperationException("No external call");
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        throw new UnsupportedOperationException("No external insert");
    }

    @Override // com.oplus.nearx.track.internal.storage.BaseStorageProvider, android.content.ContentProvider
    public boolean onCreate() {
        String str;
        super.onCreate();
        StringBuilder sb = new StringBuilder();
        Context context = getContext();
        if (context != null) {
            str = context.getPackageName();
        } else {
            str = null;
        }
        AUTHORITY = vdo.a(sb, str, ".Track.MultiProcessSharedPreferencesProvider");
        AUTHORITY_URI = Uri.parse(UriUtils.CONTENT_PREFIX + AUTHORITY);
        i0c.b(tmm.f10424a, TAG, "AUTHORITY:" + AUTHORITY, null, 12);
        i0c.b(tmm.f10424a, TAG, "AUTHORITY_URI:".concat(String.valueOf(AUTHORITY_URI)), null, 12);
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.mUriMatcher = uriMatcher;
        uriMatcher.addURI(AUTHORITY, "*/getAll", 1);
        this.mUriMatcher.addURI(AUTHORITY, "*/getString", 2);
        this.mUriMatcher.addURI(AUTHORITY, "*/getInt", 3);
        this.mUriMatcher.addURI(AUTHORITY, "*/getLong", 4);
        this.mUriMatcher.addURI(AUTHORITY, "*/getFloat", 5);
        this.mUriMatcher.addURI(AUTHORITY, "*/getBoolean", 6);
        this.mUriMatcher.addURI(AUTHORITY, "*/contains", 7);
        this.mUriMatcher.addURI(AUTHORITY, "*/apply", 8);
        this.mUriMatcher.addURI(AUTHORITY, "*/commit", 9);
        this.mUriMatcher.addURI(AUTHORITY, "*/registerOnSharedPreferenceChangeListener", 10);
        this.mUriMatcher.addURI(AUTHORITY, "*/unregisterOnSharedPreferenceChangeListener", 11);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        int i2;
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        boolean z = false;
        Integer num = 0;
        String str3 = uri.getPathSegments().get(0);
        if (strArr2 == null) {
            Intrinsics.throwNpe();
        }
        int parseInt = Integer.parseInt(strArr2[0]);
        String str4 = strArr2[1];
        String str5 = strArr2[2];
        Bundle bundle = new Bundle();
        switch (this.mUriMatcher.match(uri)) {
            case 1:
                Intrinsics.checkExpressionValueIsNotNull(str3, "name");
                Map<String, ?> all = getSystemSharedPreferences(str3, parseInt).getAll();
                if (all != null) {
                    bundle.putSerializable("value", (HashMap) all);
                    break;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.HashMap<kotlin.String?, *> /* = java.util.HashMap<kotlin.String?, *> */");
                }
            case 2:
                Intrinsics.checkExpressionValueIsNotNull(str3, "name");
                bundle.putString("value", getSystemSharedPreferences(str3, parseInt).getString(str4, str5));
                break;
            case 3:
                Intrinsics.checkExpressionValueIsNotNull(str3, "name");
                bundle.putInt("value", getSystemSharedPreferences(str3, parseInt).getInt(str4, Integer.parseInt(str5)));
                break;
            case 4:
                Intrinsics.checkExpressionValueIsNotNull(str3, "name");
                bundle.putLong("value", getSystemSharedPreferences(str3, parseInt).getLong(str4, Long.parseLong(str5)));
                break;
            case 5:
                Intrinsics.checkExpressionValueIsNotNull(str3, "name");
                bundle.putFloat("value", getSystemSharedPreferences(str3, parseInt).getFloat(str4, Float.parseFloat(str5)));
                break;
            case 6:
                Intrinsics.checkExpressionValueIsNotNull(str3, "name");
                bundle.putBoolean("value", getSystemSharedPreferences(str3, parseInt).getBoolean(str4, Boolean.parseBoolean(str5)));
                break;
            case 7:
                Intrinsics.checkExpressionValueIsNotNull(str3, "name");
                bundle.putBoolean("value", getSystemSharedPreferences(str3, parseInt).contains(str4));
                break;
            case 8:
            case 9:
            default:
                i0c.b(tmm.f10424a, TAG, "At query, This is Unknown Uri：" + uri + ", AUTHORITY = " + AUTHORITY, null, 12);
                break;
            case 10:
                Integer num2 = getMListenersCount().get(str3);
                if (num2 != null) {
                    i = num2.intValue();
                } else {
                    i = 0;
                }
                int i3 = i + 1;
                HashMap<String, Integer> mListenersCount = getMListenersCount();
                Intrinsics.checkExpressionValueIsNotNull(str3, "name");
                mListenersCount.put(str3, Integer.valueOf(i3));
                Integer num3 = getMListenersCount().get(str3);
                if (num3 != null) {
                    num = num3;
                }
                if ((num instanceof Integer) && i3 == num.intValue()) {
                    z = true;
                }
                bundle.putBoolean("value", z);
                break;
            case 11:
                Integer num4 = getMListenersCount().get(str3);
                if (num4 != null) {
                    i2 = num4.intValue();
                } else {
                    i2 = 0;
                }
                int i4 = i2 - 1;
                if (i4 > 0) {
                    HashMap<String, Integer> mListenersCount2 = getMListenersCount();
                    Intrinsics.checkExpressionValueIsNotNull(str3, "name");
                    mListenersCount2.put(str3, Integer.valueOf(i4));
                    Integer num5 = getMListenersCount().get(str3);
                    if (num5 != null) {
                        num = num5;
                    }
                    if ((num instanceof Integer) && i4 == num.intValue()) {
                        z = true;
                    }
                    bundle.putBoolean("value", z);
                    break;
                } else {
                    getMListenersCount().remove(str3);
                    bundle.putBoolean("value", !getMListenersCount().containsKey(str3));
                    break;
                }
                break;
        }
        return new a(bundle);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0197  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01a0  */
    @Override // android.content.ContentProvider
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int update(android.net.Uri r17, android.content.ContentValues r18, java.lang.String r19, java.lang.String[] r20) {
        /*
        // Method dump skipped, instructions count: 454
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.nearx.track.internal.storage.sp.MultiProcessSharedPreferencesProvider.update(android.net.Uri, android.content.ContentValues, java.lang.String, java.lang.String[]):int");
    }
}
