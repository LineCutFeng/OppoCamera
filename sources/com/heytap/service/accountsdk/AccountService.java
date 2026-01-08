package com.heytap.service.accountsdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.heytap.service.accountsdk.CallInfoAgent;
import com.nearme.aidl.UserEntity;
import com.oplus.aiunit.vision.td1;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.tools.ApkInfoHelper;

@Keep
/* loaded from: classes6.dex */
public class AccountService {
    private static volatile CallInfoAgent callInfoAgent;

    public static void forcReqSwitchAccount(Context context, Handler handler, String str) {
        if (!hasServicePackage(context)) {
            sendNoPackageMessage(handler);
        } else if (getUCServiceVersionCode(context) >= 230) {
            getInstance(context).getClass();
            CallInfoAgent.c();
            CallInfoAgent instance = getInstance(context);
            instance.getClass();
            if (CallInfoAgent.h == null) {
                CallInfoAgent.h = handler;
                instance.d();
                CallInfoAgent.c cVar = new CallInfoAgent.c(3, str);
                instance.f = cVar;
                cVar.start();
                return;
            }
            CallInfoAgent.h();
        } else {
            sendLowVersionSDK(handler);
        }
    }

    private static void forceReqCheckPwd(Context context, Handler handler) {
        if (hasServicePackage(context)) {
            getInstance(context).getClass();
            CallInfoAgent.c();
            CallInfoAgent instance = getInstance(context);
            instance.getClass();
            if (CallInfoAgent.h == null) {
                CallInfoAgent.h = handler;
                instance.a();
                CallInfoAgent.d dVar = new CallInfoAgent.d(3);
                instance.d = dVar;
                dVar.start();
                return;
            }
            CallInfoAgent.h();
            return;
        }
        sendNoPackageMessage(handler);
    }

    private static void forceReqReSignin(Context context, Handler handler) {
        if (hasServicePackage(context)) {
            getInstance(context).getClass();
            CallInfoAgent.c();
            CallInfoAgent instance = getInstance(context);
            instance.getClass();
            if (CallInfoAgent.h == null) {
                CallInfoAgent.h = handler;
                instance.a();
                CallInfoAgent.d dVar = new CallInfoAgent.d(2);
                instance.d = dVar;
                dVar.start();
                return;
            }
            CallInfoAgent.h();
            return;
        }
        sendNoPackageMessage(handler);
    }

    private static void forceReqToken(Context context, Handler handler) {
        if (hasServicePackage(context)) {
            getInstance(context).getClass();
            CallInfoAgent.c();
            getInstance(context).f(handler);
            return;
        }
        sendNoPackageMessage(handler);
    }

    private static CallInfoAgent getInstance(Context context) {
        if (callInfoAgent == null) {
            synchronized (AccountService.class) {
                if (callInfoAgent == null) {
                    callInfoAgent = new CallInfoAgent(context);
                }
            }
        }
        return callInfoAgent;
    }

    public static String getKekeNameByUserName(Context context, String str) {
        if (getUCServiceVersionCode(context) < 230) {
            return "";
        }
        try {
            Context createPackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
            if (createPackageContext != null) {
                return createPackageContext.getSharedPreferences("KEKE_NAME_RECORD_INFO", 4).getString(str, "");
            }
            return "";
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    private static String getNameByProvider(Context context) {
        int i;
        boolean z = false;
        String str = "";
        Cursor cursor = null;
        Context context2 = null;
        r3 = null;
        Cursor cursor2 = null;
        cursor = null;
        if (hasServicePackage(context)) {
            try {
                i = ApkInfoHelper.getVersionCode(context, UCCommonXor8Provider.getUCServicePackageName());
            } catch (Exception e) {
                e.printStackTrace();
                i = 0;
            }
            if (i >= 210) {
                z = true;
            }
            if (z) {
                try {
                    context2 = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
                } catch (PackageManager.NameNotFoundException e2) {
                    e2.printStackTrace();
                }
                if (context2 != null) {
                    return context2.getSharedPreferences("USER_INFO", 4).getString("USER_INFO_UNAME", str);
                }
                return str;
            }
            try {
                cursor = context.getContentResolver().query(Uri.parse(UCCommonXor8Provider.getNormalStrByDecryptXOR8("kgf|mf|2''kge&gxxg&{mz~akm&ikkg}f|&|gcmfxzg~almz")), null, null, null, null);
                cursor.moveToFirst();
                str = cursor.getString(1);
            } catch (Exception unused) {
            } catch (Throwable th) {
                try {
                    cursor.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
            try {
                cursor.close();
                return str;
            } catch (Exception unused3) {
                return str;
            }
        } else if (!hasOldCenterPackage(context)) {
            return null;
        } else {
            try {
                cursor2 = context.getContentResolver().query(Uri.parse(UCCommonXor8Provider.getNormalStrByDecryptXOR8("kgf|mf|2''kge&gxxg&}{mzkmf|mz&ikkg}f|afng")), null, null, null, null);
                cursor2.moveToFirst();
                String string = cursor2.getString(0);
                if (!TextUtils.isEmpty(string)) {
                    try {
                        cursor2.close();
                    } catch (Exception unused4) {
                    }
                    return string;
                }
            } catch (Exception unused5) {
            } catch (Throwable th2) {
                try {
                    cursor2.close();
                } catch (Exception unused6) {
                }
                throw th2;
            }
            try {
                cursor2.close();
                return str;
            } catch (Exception unused7) {
                return str;
            }
        }
    }

    private static String getTokenByProvider(Context context) {
        if (hasServicePackage(context)) {
            return td1.a(context);
        }
        if (hasOldCenterPackage(context)) {
            return td1.c(context);
        }
        return null;
    }

    public static int getUCServiceVersionCode(Context context) {
        try {
            return ApkInfoHelper.getVersionCode(context, UCCommonXor8Provider.getUCServicePackageName());
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int getUserCenterVersionCode(Context context) {
        try {
            int versionCode = ApkInfoHelper.getVersionCode(context, UCCommonXor8Provider.getPkgnameUcHtXor8());
            if (versionCode > 0) {
                return versionCode;
            }
            return ApkInfoHelper.getVersionCode(context, UCCommonXor8Provider.getUCPackageName());
        } catch (Exception unused) {
            return 0;
        }
    }

    private static boolean hasOldCenterPackage(Context context) {
        int i;
        try {
            i = ApkInfoHelper.getVersionCode(context, UCCommonXor8Provider.getUCPackageName());
        } catch (Exception e) {
            e.printStackTrace();
            i = 0;
        }
        if (i >= 130 || i <= 110) {
            return false;
        }
        return true;
    }

    public static boolean hasServiceAPK(Context context) {
        return hasServicePackage(context);
    }

    private static boolean hasServicePackage(Context context) {
        if (ApkInfoHelper.getVersionCode(context, UCCommonXor8Provider.getUCServicePackageName()) > 0) {
            return true;
        }
        return false;
    }

    public static void initAgent() {
        callInfoAgent = null;
    }

    public static boolean isLogin(Context context) {
        if (hasServicePackage(context)) {
            String a2 = td1.a(context);
            return a2 != null && !a2.equals("");
        } else if (!hasOldCenterPackage(context)) {
            return false;
        } else {
            String c = td1.c(context);
            return !c.equals("0") && !c.equals("");
        }
    }

    public static void jumpToFuc(Context context, String str) {
        if (getUserCenterVersionCode(context) < 230 || getUCServiceVersionCode(context) < 230) {
            if (isLogin(context)) {
                Intent intent = new Intent(UCCommonXor8Provider.getNormalStrByDecryptXOR8("gxxg&af|mf|&ik|agf&n}fk|agffi~aoi|agf"));
                intent.setFlags(536870912);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                try {
                    context.startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else if (isLogin(context, str)) {
            Intent intent2 = new Intent(UCCommonXor8Provider.getNormalStrByDecryptXOR8("gxxg&af|mf|&ik|agf&{mdmk|&ikkg}f|"));
            intent2.putExtra("AccountName", getNameByProvider(context, str));
            intent2.setFlags(536870912);
            if (!(context instanceof Activity)) {
                intent2.addFlags(268435456);
            }
            try {
                context.startActivity(intent2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private static void reqCheckPwd(Context context, Handler handler) {
        if (hasServicePackage(context)) {
            CallInfoAgent instance = getInstance(context);
            instance.getClass();
            if (CallInfoAgent.h == null) {
                CallInfoAgent.h = handler;
                instance.a();
                CallInfoAgent.d dVar = new CallInfoAgent.d(3);
                instance.d = dVar;
                dVar.start();
                return;
            }
            CallInfoAgent.h();
            return;
        }
        sendNoPackageMessage(handler);
    }

    private static void reqReSignin(Context context, Handler handler) {
        if (hasServicePackage(context)) {
            CallInfoAgent instance = getInstance(context);
            instance.getClass();
            if (CallInfoAgent.h == null) {
                CallInfoAgent.h = handler;
                instance.a();
                CallInfoAgent.d dVar = new CallInfoAgent.d(2);
                instance.d = dVar;
                dVar.start();
                return;
            }
            CallInfoAgent.h();
            return;
        }
        sendNoPackageMessage(handler);
    }

    public static void reqSwitchAccount(Context context, Handler handler, String str) {
        if (!hasServicePackage(context)) {
            sendNoPackageMessage(handler);
        } else if (getUCServiceVersionCode(context) >= 230) {
            CallInfoAgent instance = getInstance(context);
            instance.getClass();
            if (CallInfoAgent.h == null) {
                CallInfoAgent.h = handler;
                instance.d();
                CallInfoAgent.c cVar = new CallInfoAgent.c(3, str);
                instance.f = cVar;
                cVar.start();
                return;
            }
            CallInfoAgent.h();
        } else {
            sendLowVersionSDK(handler);
        }
    }

    private static void reqToken(Context context, Handler handler) {
        if (hasServicePackage(context)) {
            getInstance(context).f(handler);
        } else {
            sendNoPackageMessage(handler);
        }
    }

    private static void sendLowVersionSDK(Handler handler) {
        Message message = new Message();
        message.obj = new UserEntity(30003041, "UCService Version Too Low!", "", "");
        handler.sendMessage(message);
    }

    private static void sendNoPackageMessage(Handler handler) {
        Message message = new Message();
        message.obj = new UserEntity(30003042, "Account number is zero!", "", "");
        handler.sendMessage(message);
    }

    private static void sendNoneAccount(Handler handler) {
        Message message = new Message();
        message.obj = new UserEntity(30003042, "Account number is zero!", "", "");
        handler.sendMessage(message);
    }

    public static void reqToken(Context context, Handler handler, String str) {
        if (!hasServicePackage(context)) {
            sendNoPackageMessage(handler);
        } else if (getUCServiceVersionCode(context) >= 230) {
            CallInfoAgent instance = getInstance(context);
            instance.getClass();
            if (CallInfoAgent.h == null) {
                CallInfoAgent.h = handler;
                instance.d();
                CallInfoAgent.c cVar = new CallInfoAgent.c(1, str);
                instance.f = cVar;
                cVar.start();
                return;
            }
            CallInfoAgent.h();
        } else {
            reqToken(context, handler);
        }
    }

    public static void forceReqToken(Context context, Handler handler, String str) {
        if (!hasServicePackage(context)) {
            sendNoPackageMessage(handler);
        } else if (getUCServiceVersionCode(context) >= 230) {
            getInstance(context).getClass();
            CallInfoAgent.c();
            CallInfoAgent instance = getInstance(context);
            instance.getClass();
            if (CallInfoAgent.h == null) {
                CallInfoAgent.h = handler;
                instance.d();
                CallInfoAgent.c cVar = new CallInfoAgent.c(1, str);
                instance.f = cVar;
                cVar.start();
                return;
            }
            CallInfoAgent.h();
        } else {
            forceReqToken(context, handler);
        }
    }

    public static String getTokenByProvider(Context context, String str) {
        if (getUCServiceVersionCode(context) >= 230) {
            return td1.b(context, str);
        }
        return getTokenByProvider(context);
    }

    public static boolean isLogin(Context context, String str) {
        if (getUCServiceVersionCode(context) < 230) {
            return isLogin(context);
        }
        if (!td1.e(context) || !td1.d(context, str)) {
            String b = td1.b(context, str);
            if (b == null || b.equals("")) {
                return false;
            }
            return true;
        }
        Intent intent = new Intent(UCCommonXor8Provider.getNormalStrByDecryptXOR8("kge&gxxg&{mz~akm&ikkg}f|&}xli|mikkg}f|afngzmkma~mz"));
        intent.putExtra(UCCommonXor8Provider.getNormalStrByDecryptXOR8("IxxKglm"), str);
        intent.setPackage(UCCommonXor8Provider.getUCServicePackageName());
        context.sendBroadcast(intent);
        return true;
    }

    public static void reqReSignin(Context context, Handler handler, String str) {
        if (!hasServicePackage(context)) {
            sendNoPackageMessage(handler);
        } else if (getUCServiceVersionCode(context) >= 230) {
            CallInfoAgent instance = getInstance(context);
            instance.getClass();
            if (CallInfoAgent.h == null) {
                CallInfoAgent.h = handler;
                instance.d();
                CallInfoAgent.c cVar = new CallInfoAgent.c(2, str);
                instance.f = cVar;
                cVar.start();
                return;
            }
            CallInfoAgent.h();
        } else {
            reqReSignin(context, handler);
        }
    }

    public static void forceReqReSignin(Context context, Handler handler, String str) {
        if (!hasServicePackage(context)) {
            sendNoPackageMessage(handler);
        } else if (getUCServiceVersionCode(context) >= 230) {
            getInstance(context).getClass();
            CallInfoAgent.c();
            CallInfoAgent instance = getInstance(context);
            instance.getClass();
            if (CallInfoAgent.h == null) {
                CallInfoAgent.h = handler;
                instance.d();
                CallInfoAgent.c cVar = new CallInfoAgent.c(2, str);
                instance.f = cVar;
                cVar.start();
                return;
            }
            CallInfoAgent.h();
        } else {
            forceReqReSignin(context, handler);
        }
    }

    public static String getNameByProvider(Context context, String str) {
        if (getUCServiceVersionCode(context) < 230) {
            return getNameByProvider(context);
        }
        if (!td1.e(context) || !td1.d(context, str)) {
            try {
                Context createPackageContext = context.createPackageContext(UCCommonXor8Provider.getUCServicePackageName(), 2);
                if (createPackageContext != null) {
                    return createPackageContext.getSharedPreferences("USER_NAME_INFO", 4).getString(str, "");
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
                    return createPackageContext2.getSharedPreferences("APP_LOGIN_RECORD_INFO", 4).getString("NameWhenOneAccount", "");
                }
                return "";
            } catch (PackageManager.NameNotFoundException e2) {
                e2.printStackTrace();
                return "";
            }
        }
    }
}
