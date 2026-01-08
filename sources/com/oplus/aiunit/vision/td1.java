package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.tools.ApkInfoHelper;

/* compiled from: AuthTokenProvider.java */
/* loaded from: classes6.dex */
public final class td1 {
    public static String a(Context context) {
        int i;
        boolean z;
        try {
            i = ApkInfoHelper.getVersionCode(context, UCCommonXor8Provider.getUCServicePackageName());
        } catch (Exception e) {
            e.printStackTrace();
            i = 0;
        }
        if (i >= 210) {
            z = true;
        } else {
            z = false;
        }
        Cursor cursor = null;
        Context context2 = null;
        cursor = null;
        if (z) {
            try {
                context2 = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
            }
            if (context2 != null) {
                return context2.getSharedPreferences("USER_INFO", 4).getString("USER_INFO_TOKEN", "");
            }
            return "";
        }
        try {
            try {
                cursor = context.getContentResolver().query(Uri.parse(UCCommonXor8Provider.getNormalStrByDecryptXOR8("kgf|mf|2''kge&gxxg&{mz~akm&ikkg}f|&|gcmfxzg~almz")), null, null, null, null);
                cursor.moveToFirst();
                String string = cursor.getString(0);
                try {
                    cursor.close();
                    return string;
                } catch (Exception unused) {
                    return string;
                }
            } catch (Exception unused2) {
                return "";
            }
        } catch (Exception unused3) {
            cursor.close();
            return "";
        } catch (Throwable th) {
            try {
                cursor.close();
            } catch (Exception unused4) {
            }
            throw th;
        }
    }

    public static String b(Context context, String str) {
        if (!e(context) || !d(context, str)) {
            try {
                Context createPackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
                if (createPackageContext != null) {
                    return createPackageContext.getSharedPreferences("USER_TOKEN_INFO", 4).getString(str, "");
                }
                return "";
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return "";
            }
        } else {
            try {
                Context createPackageContext2 = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
                if (createPackageContext2 != null) {
                    return createPackageContext2.getSharedPreferences("APP_LOGIN_RECORD_INFO", 4).getString("TokenWhenOneAccount", "");
                }
                return "";
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
                return "";
            }
        }
    }

    public static String c(Context context) {
        Cursor cursor = null;
        try {
            try {
                cursor = context.getContentResolver().query(Uri.parse(UCCommonXor8Provider.getNormalStrByDecryptXOR8("kgf|mf|2''kge&gxxg&}{mzkmf|mz&ikkg}f|afng")), null, null, null, null);
                cursor.moveToFirst();
                String string = cursor.getString(1);
                if (TextUtils.isEmpty(string)) {
                    try {
                        cursor.close();
                    } catch (Exception unused) {
                    }
                    return "0";
                } else if (string.equals("-1")) {
                    try {
                        cursor.close();
                    } catch (Exception unused2) {
                    }
                    return "0";
                } else {
                    try {
                        cursor.close();
                    } catch (Exception unused3) {
                    }
                    return string;
                }
            } catch (Exception unused4) {
                return "0";
            }
        } catch (Exception unused5) {
            cursor.close();
            return "0";
        } catch (Throwable th) {
            try {
                cursor.close();
            } catch (Exception unused6) {
            }
            throw th;
        }
    }

    public static boolean d(Context context, String str) {
        try {
            Context createPackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
            if (createPackageContext != null) {
                return createPackageContext.getSharedPreferences("APP_LOGIN_RECORD_INFO", 4).getBoolean(str, true);
            }
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return true;
        }
    }

    public static boolean e(Context context) {
        try {
            Context createPackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
            if (createPackageContext != null) {
                return createPackageContext.getSharedPreferences("APP_LOGIN_RECORD_INFO", 4).getBoolean("IsOneAccount", false);
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
}
