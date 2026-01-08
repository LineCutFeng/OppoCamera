package com.heytap.usercenter.accountsdk;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.heytap.usercenter.accountsdk.helper.AccountHelper;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.heytap.usercenter.accountsdk.utils.UCAccountXor8Provider;
import com.platform.usercenter.tools.os.Version;

/* compiled from: AccountAgentV320.java */
@Deprecated
/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1578a;
    public static final Uri b;
    private static final String[] c = {"accountName", "authToken"};
    private static final String[] d = {"accountName", "authToken", "ssoid"};
    private static final String[] e = {"country"};

    static {
        String providerUrlUsercenterOpOpenXor8 = UCAccountXor8Provider.getProviderUrlUsercenterOpOpenXor8();
        f1578a = providerUrlUsercenterOpOpenXor8;
        b = Uri.parse(providerUrlUsercenterOpOpenXor8 + "/DBAccountEntity");
    }

    private static ContentProviderClient a(Context context, Uri uri) {
        if (Version.hasJellyBean()) {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }
        return context.getContentResolver().acquireContentProviderClient(uri);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 1, insn: 0x00c3: MOVE  (r3 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:40:0x00c3
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    private static com.heytap.usercenter.accountsdk.model.AccountEntity b(
/*
[228] Method generation error in method: com.heytap.usercenter.accountsdk.c.b(android.content.Context):com.heytap.usercenter.accountsdk.model.AccountEntity, file: classes6.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:195)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:344)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    
*/

    public static AccountEntity a(Context context) {
        return b(context);
    }

    private static String a() {
        String[] strArr = c;
        return String.format("%s AND %s", String.format("(%s is not null)", strArr[0]), String.format("(%s is not null)", strArr[1]));
    }

    private static AccountEntity a(Context context, Cursor cursor) {
        if (cursor == null || cursor.getCount() < 1) {
            return null;
        }
        cursor.moveToFirst();
        AccountEntity accountEntity = new AccountEntity();
        String[] strArr = c;
        accountEntity.accountName = cursor.getString(cursor.getColumnIndex(strArr[0]));
        accountEntity.authToken = cursor.getString(cursor.getColumnIndex(strArr[1]));
        if (AccountHelper.getUserCenterVersionCode(context) < 420) {
            return accountEntity;
        }
        accountEntity.ssoid = cursor.getString(cursor.getColumnIndex(d[2]));
        return accountEntity;
    }
}
