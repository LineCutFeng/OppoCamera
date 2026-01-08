package com.oplus.gallery.settingpage;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingVisibilityProvider.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J$\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016JQ\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J3\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0010\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingVisibilityProvider;", "Landroid/content/ContentProvider;", "", "onCreate", "", "method", BusinessConstants.PARAM_ARG, "Landroid/os/Bundle;", "extras", NotificationCompat.CATEGORY_CALL, "Landroid/net/Uri;", "uri", "", "projection", "selection", "selectionArgs", "sortOrder", "Landroid/database/Cursor;", AIAskManager.KEY_QUERY, "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "getType", "Landroid/content/ContentValues;", "values", "insert", "", IndexProtocol.METHOD_DELETE, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", IndexProtocol.METHOD_UPDATE, "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "<init>", "()V", "Companion", com.baidu.mapauto.auth.net.a.b, "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SettingVisibilityProvider extends ContentProvider {
    public static final String AUTOMATIC_CODING = "automaticcoding";
    public static final a Companion = new a();
    public static final String KEY_SETTING_ITEM_VISIBLE = "com.oplus.settings.item_visible";
    public static final String PRIVACY_WATERMARK = "privacywatermark";
    public static final String SECURITY_SHARE = "securityshare";
    public static final int VALUE_SETTING_ITEM_ASH = 2;
    public static final int VALUE_SETTING_ITEM_GONE = 1;
    public static final int VALUE_SETTING_ITEM_VISIBLE = 0;

    /* compiled from: SettingVisibilityProvider.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "method");
        kg8.e("PicturePrivacyItemVisibilityProvider", " method = " + str + " arg =" + str2 + " extras = " + bundle, null);
        Bundle bundle2 = new Bundle();
        if (!bq4.e("feature_is_support_system_settings_display_insertion", false, 6)) {
            bundle2.putInt(KEY_SETTING_ITEM_VISIBLE, 1);
            return bundle2;
        }
        int hashCode = str.hashCode();
        if (hashCode == -1816417963) {
            if (str.equals(AUTOMATIC_CODING)) {
                if (bq4.e("feature_is_support_privacy_protection_assistant", false, 6)) {
                    bundle2.putInt(KEY_SETTING_ITEM_VISIBLE, 0);
                } else {
                    bundle2.putInt(KEY_SETTING_ITEM_VISIBLE, 1);
                }
                return bundle2;
            }
            bundle2.putInt(KEY_SETTING_ITEM_VISIBLE, 0);
            return bundle2;
        } else if (hashCode != -686071649) {
            if (hashCode == 815906268 && str.equals(PRIVACY_WATERMARK)) {
                if (bq4.e("feature_is_support_privacy_watermark", false, 6)) {
                    bundle2.putInt(KEY_SETTING_ITEM_VISIBLE, 0);
                } else {
                    bundle2.putInt(KEY_SETTING_ITEM_VISIBLE, 1);
                }
                return bundle2;
            }
            bundle2.putInt(KEY_SETTING_ITEM_VISIBLE, 0);
            return bundle2;
        } else {
            if (str.equals(SECURITY_SHARE)) {
                if (bq4.e("feature_is_support_show_security_share", false, 6)) {
                    bundle2.putInt(KEY_SETTING_ITEM_VISIBLE, 0);
                } else {
                    bundle2.putInt(KEY_SETTING_ITEM_VISIBLE, 1);
                }
                return bundle2;
            }
            bundle2.putInt(KEY_SETTING_ITEM_VISIBLE, 0);
            return bundle2;
        }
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
