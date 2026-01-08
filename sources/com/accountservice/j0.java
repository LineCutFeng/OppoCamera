package com.accountservice;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.platform.usercenter.common.util.AcLogUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcSpUtils.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bJ!\u0010\f\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u0002H\r¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u0003\u0018\u00010\u0012J\u0018\u0010\u0013\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u0001J\u0010\u0010\u0015\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/platform/usercenter/common/util/AcSpHelper;", "", "sp", "Landroid/content/SharedPreferences;", "isEncrypted", "", "fileName", "", "(Landroid/content/SharedPreferences;ZLjava/lang/String;)V", IndexProtocol.METHOD_CLEAR, "context", "Landroid/content/Context;", "get", ExifInterface.GPS_DIRECTION_TRUE, "key", "defaultObject", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getAll", "", "put", "value", EventType.STATE_PACKAGE_CHANGED_REMOVE, "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f430a;
    public final boolean b;
    public final String c;

    public j0(SharedPreferences sharedPreferences, boolean z, String str) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sp");
        Intrinsics.checkNotNullParameter(str, "fileName");
        this.f430a = sharedPreferences;
        this.b = z;
        this.c = str;
    }

    public final <T> T a(String str, T t) {
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            if (t instanceof String) {
                return (T) this.f430a.getString(str, (String) t);
            }
            if (t instanceof Integer) {
                return (T) Integer.valueOf(this.f430a.getInt(str, ((Number) t).intValue()));
            }
            if (t instanceof Boolean) {
                return (T) Boolean.valueOf(this.f430a.getBoolean(str, ((Boolean) t).booleanValue()));
            }
            if (t instanceof Float) {
                return (T) Float.valueOf(this.f430a.getFloat(str, ((Number) t).floatValue()));
            }
            return t instanceof Long ? (T) Long.valueOf(this.f430a.getLong(str, ((Number) t).longValue())) : t;
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "get error: " + th);
            return t;
        }
    }

    public final boolean b(String str, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "value");
        try {
            SharedPreferences.Editor edit = this.f430a.edit();
            if (obj instanceof String) {
                edit.putString(str, (String) obj);
            } else if (obj instanceof Integer) {
                edit.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Boolean) {
                edit.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                edit.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Long) {
                edit.putLong(str, ((Number) obj).longValue());
            } else {
                edit.putString(str, obj.toString());
            }
            return edit.commit();
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "put error: " + th);
            return false;
        }
    }

    public final boolean a(String str) {
        try {
            SharedPreferences.Editor edit = this.f430a.edit();
            edit.remove(str);
            return edit.commit();
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "remove error: " + th);
            return false;
        }
    }

    public final boolean a(Context context) {
        try {
            SharedPreferences.Editor edit = this.f430a.edit();
            edit.clear();
            return edit.commit();
        } catch (Throwable th) {
            AcLogUtil.e("AcSpUtils", "clear error: " + th);
            if (!this.b || context == null) {
                return false;
            }
            return context.getSharedPreferences(this.c, 0).edit().clear().commit();
        }
    }
}
