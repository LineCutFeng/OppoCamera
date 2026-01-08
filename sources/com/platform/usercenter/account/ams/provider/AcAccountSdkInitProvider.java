package com.platform.usercenter.account.ams.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import com.accountservice.j0;
import com.accountservice.k0;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.yxh;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.platform.usercenter.account.ams.apis.beans.MethodConstant;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcAccountSdkInitProvider.kt */
@Keep
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0002J1\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0010\u0010\u0015\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u0016H\u0016¢\u0006\u0002\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001c\u0010\u001c\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016JO\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0012\u001a\u00020\u00132\u0010\u0010!\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0010\u0010\u0015\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u00162\b\u0010\"\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010#J\u001a\u0010$\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0002J;\u0010%\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0010\u0010\u0015\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u0016H\u0016¢\u0006\u0002\u0010&R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006("}, d2 = {"Lcom/platform/usercenter/account/ams/provider/AcAccountSdkInitProvider;", "Landroid/content/ContentProvider;", "()V", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "getLock", "()Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "lock$delegate", "Lkotlin/Lazy;", NotificationCompat.CATEGORY_CALL, "Landroid/os/Bundle;", "method", "", "fileName", "extras", "clearCache", IndexProtocol.METHOD_DELETE, "", "uri", "Landroid/net/Uri;", "selection", "selectionArgs", "", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "getType", "insert", "values", "Landroid/content/ContentValues;", "loadFromFile", "onCreate", "", AIAskManager.KEY_QUERY, "Landroid/database/Cursor;", "projection", "sortOrder", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "saveToFile", IndexProtocol.METHOD_UPDATE, "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "Companion", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcAccountSdkInitProvider extends ContentProvider {
    public static final a Companion = new a();
    public static final String EXTRA_RESULT = "EXTRA_RESULT";
    public static final String EXTRA_SP_KEY = "EXTRA_SP_KEY";
    public static final String EXTRA_SP_MUST_ENCRYPTED = "EXTRA_SP_MUST_ENCRYPTED";
    public static final String EXTRA_SP_VALUE = "EXTRA_SP_VALUE";
    private static final String TAG = "AcAccountSdkInitProvider";
    private final Lazy lock$delegate = LazyKt.lazy(b.INSTANCE);

    /* compiled from: AcAccountSdkInitProvider.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/platform/usercenter/account/ams/provider/AcAccountSdkInitProvider$Companion;", "", "()V", AcAccountSdkInitProvider.EXTRA_RESULT, "", AcAccountSdkInitProvider.EXTRA_SP_KEY, AcAccountSdkInitProvider.EXTRA_SP_MUST_ENCRYPTED, AcAccountSdkInitProvider.EXTRA_SP_VALUE, "TAG", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class a {
    }

    /* compiled from: AcAccountSdkInitProvider.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class b extends Lambda implements Function0<ReentrantReadWriteLock> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ReentrantReadWriteLock invoke() {
            return new ReentrantReadWriteLock();
        }
    }

    private final Bundle clearCache(String str, Bundle bundle) {
        boolean z;
        j0 j0Var;
        String str2;
        boolean a2;
        Context context = getContext();
        Bundle bundle2 = new Bundle();
        boolean z2 = false;
        if (context == null) {
            AcLogUtil.e(TAG, "clearCache error! context is null");
            bundle2.putBoolean(EXTRA_RESULT, false);
            return bundle2;
        }
        if (bundle != null) {
            try {
                z = bundle.getBoolean(EXTRA_SP_MUST_ENCRYPTED, false);
            } catch (Throwable th) {
                AcLogUtil.e(TAG, "clearCache file " + str + " error! " + th);
            }
        } else {
            z = false;
        }
        if (z) {
            j0Var = k0.a(str, context);
        } else {
            j0Var = k0.c(str, context);
        }
        if (bundle != null) {
            str2 = bundle.getString(EXTRA_SP_KEY);
        } else {
            str2 = null;
        }
        if (j0Var != null) {
            if (str2 != null) {
                a2 = j0Var.a(str2);
            } else {
                a2 = j0Var.a(context);
            }
            z2 = a2;
        }
        AcLogUtil.i(TAG, "clearCache file " + str + ' ' + z2);
        bundle2.putBoolean(EXTRA_RESULT, z2);
        return bundle2;
    }

    private final ReentrantReadWriteLock getLock() {
        return (ReentrantReadWriteLock) this.lock$delegate.getValue();
    }

    private final Bundle loadFromFile(String str, Bundle bundle) {
        boolean z;
        j0 j0Var;
        String str2;
        boolean z2;
        if (bundle == null) {
            AcLogUtil.e(TAG, "loadFromFile " + str + " error! extras is null.");
            return null;
        }
        String string = bundle.getString(EXTRA_SP_KEY);
        boolean z3 = true;
        if (string == null || string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AcLogUtil.e(TAG, "loadFromFile " + str + " error! sp key is null.");
            return null;
        }
        if (bundle.getBoolean(EXTRA_SP_MUST_ENCRYPTED, false)) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            j0Var = k0.a(str, context);
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            j0Var = k0.c(str, context2);
        }
        if (j0Var != null) {
            str2 = (String) j0Var.a(string, "");
        } else {
            str2 = null;
        }
        StringBuilder a2 = yxh.a("loadFromFile ", str, " finish, value is null? ");
        if (str2 == null || str2.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        a2.append(z2);
        AcLogUtil.i(TAG, a2.toString());
        if (!(str2 == null || str2.length() == 0)) {
            z3 = false;
        }
        if (!z3) {
            return yn.a(EXTRA_RESULT, str2);
        }
        return null;
    }

    private final Bundle saveToFile(String str, Bundle bundle) {
        boolean z;
        j0 j0Var;
        Bundle bundle2 = new Bundle();
        boolean z2 = false;
        if (bundle == null) {
            bundle2.putBoolean(EXTRA_RESULT, false);
            AcLogUtil.e(TAG, "saveToFile " + str + " error! extras is null.");
            return bundle2;
        }
        String string = bundle.getString(EXTRA_SP_KEY);
        boolean z3 = true;
        if (string == null || string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            bundle2.putBoolean(EXTRA_RESULT, false);
            AcLogUtil.e(TAG, "saveToFile " + str + " error! sp key is null.");
            return bundle2;
        }
        String string2 = bundle.getString(EXTRA_SP_VALUE);
        if (!(string2 == null || string2.length() == 0)) {
            z3 = false;
        }
        if (z3) {
            bundle2.putBoolean(EXTRA_RESULT, false);
            AcLogUtil.e(TAG, "saveToFile " + str + " error! sp value is null.");
            return bundle2;
        }
        if (bundle.getBoolean(EXTRA_SP_MUST_ENCRYPTED, false)) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            j0Var = k0.a(str, context);
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            j0Var = k0.c(str, context2);
        }
        if (j0Var != null) {
            z2 = j0Var.b(string, string2);
        }
        AcLogUtil.i(TAG, "write file " + str + ' ' + z2);
        bundle2.putBoolean(EXTRA_RESULT, z2);
        return bundle2;
    }

    /* JADX INFO: finally extract failed */
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        boolean z;
        ReentrantReadWriteLock.ReadLock readLock;
        int i;
        ReentrantReadWriteLock.WriteLock writeLock;
        int i2;
        Intrinsics.checkNotNullParameter(str, "method");
        AcLogUtil.i(TAG, "call method: " + str + ", fileName: " + str2);
        int i3 = 0;
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        int hashCode = str.hashCode();
        if (hashCode != 2342118) {
            if (hashCode != 2537853) {
                if (hashCode == 1810940624 && str.equals(MethodConstant.CLEAR_CACHE)) {
                    ReentrantReadWriteLock lock = getLock();
                    readLock = lock.readLock();
                    if (lock.getWriteHoldCount() == 0) {
                        i = lock.getReadHoldCount();
                    } else {
                        i = 0;
                    }
                    for (int i4 = 0; i4 < i; i4++) {
                        readLock.unlock();
                    }
                    writeLock = lock.writeLock();
                    writeLock.lock();
                    try {
                        Bundle clearCache = clearCache(str2, bundle);
                        while (i3 < i) {
                            readLock.lock();
                            i3++;
                        }
                        writeLock.unlock();
                        return clearCache;
                    } finally {
                    }
                }
            } else if (str.equals(MethodConstant.SAVE)) {
                ReentrantReadWriteLock lock2 = getLock();
                readLock = lock2.readLock();
                if (lock2.getWriteHoldCount() == 0) {
                    i2 = lock2.getReadHoldCount();
                } else {
                    i2 = 0;
                }
                for (int i5 = 0; i5 < i; i5++) {
                    readLock.unlock();
                }
                writeLock = lock2.writeLock();
                writeLock.lock();
                try {
                    Bundle saveToFile = saveToFile(str2, bundle);
                    while (i3 < i) {
                        readLock.lock();
                        i3++;
                    }
                    writeLock.unlock();
                    return saveToFile;
                } finally {
                }
            }
        } else if (str.equals(MethodConstant.LOAD)) {
            ReentrantReadWriteLock.ReadLock readLock2 = getLock().readLock();
            readLock2.lock();
            try {
                Bundle loadFromFile = loadFromFile(str2, bundle);
                readLock2.unlock();
                return loadFromFile;
            } catch (Throwable th) {
                readLock2.unlock();
                throw th;
            }
        }
        return super.call(str, str2, bundle);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            AcLogUtil.e(TAG, "initialization context is null ");
            return false;
        }
        AcLogUtil.i(TAG, "initialization accountSDKVersion=" + AcAppHelper.getSdkVersionName() + " pkg name = " + context.getPackageName());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return 0;
    }
}
