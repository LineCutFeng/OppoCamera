package com.oplus.gallery.foundation.util.storage;

import android.content.Context;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.text.TextUtils;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.ycl;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.io.File;

/* loaded from: classes9.dex */
public final class StorageLimitHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f14066a;

    /* loaded from: classes9.dex */
    public enum Scene {
        NONE,
        COPY_TO,
        CREATE_ALBUM,
        EXPORT_VIDEO
    }

    /* loaded from: classes9.dex */
    public enum State {
        OK,
        NO_SPACE,
        BROKEN
    }

    /* loaded from: classes9.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14067a;

        static {
            int[] iArr = new int[OplusEnvironment.StorageType.values().length];
            f14067a = iArr;
            try {
                iArr[OplusEnvironment.StorageType.PHONE_STORAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14067a[OplusEnvironment.StorageType.SDCARD_STORAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes9.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public OplusEnvironment.StorageType f14068a;
        public State b;
    }

    static {
        boolean z;
        if (bi8.f2380a) {
            z = ((Boolean) ci8.V2.getValue()).booleanValue();
        } else {
            z = false;
        }
        f14066a = z;
    }

    public static boolean a(Context context, OplusEnvironment.StorageType storageType) {
        String str;
        StorageVolume storageVolume;
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            int i = a.f14067a[storageType.ordinal()];
            if (i == 1) {
                str = OplusEnvironment.g();
            } else if (i != 2) {
                str = null;
            } else {
                str = OplusEnvironment.e();
            }
            if (storageManager == null || TextUtils.isEmpty(str) || (storageVolume = storageManager.getStorageVolume(new tt7(str).b)) == null) {
                return false;
            }
            if ((ycl.a(storageVolume) & 3) == 0) {
                if (storageType != OplusEnvironment.StorageType.SDCARD_STORAGE) {
                    return false;
                }
                if (!g(context)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            kg8.o("StorageLimitHelper", "checkStorageBroken: ", e);
            return false;
        }
    }

    public static tt7 b(Context context) {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            kg8.n("StorageLimitHelper", "checkCacheStorageEnough, file is null!");
            return null;
        }
        tt7 tt7 = new tt7(externalFilesDir);
        String o = tt7.o();
        kg8.B("StorageLimitHelper", "checkCacheStorageEnough new fileDir: " + o);
        if (!tt7.e()) {
            if (!tt7.w()) {
                kg8.n("StorageLimitHelper", "createFolder Error tempDirPath = " + o);
                return null;
            }
            kg8.B("StorageLimitHelper", "createFolder file success");
        }
        return tt7;
    }

    public static State c(Context context, OplusEnvironment.StorageType storageType) {
        if (!f(storageType, 0)) {
            return State.NO_SPACE;
        }
        if (a(context, storageType)) {
            return State.BROKEN;
        }
        return State.OK;
    }

    public static long d(OplusEnvironment.StorageType storageType) {
        String str;
        int i = a.f14067a[storageType.ordinal()];
        if (i == 1) {
            str = OplusEnvironment.g();
        } else if (i != 2) {
            str = null;
        } else {
            str = OplusEnvironment.e();
        }
        if (str == null) {
            kg8.K("StorageLimitHelper", "getStorageAvailable return 0, because path is null", null);
            return 0;
        }
        try {
            return Math.max(new StatFs(str).getAvailableBytes() - 1048576, 0L);
        } catch (Exception e) {
            kg8.o("StorageLimitHelper", "getStorageAvailable StatFs exception:", e);
            return 0;
        }
    }

    public static long e(String str) {
        String j = OplusEnvironment.j(str);
        if (j == null) {
            kg8.I("StorageLimitHelper", "getStorageAvailableByPath 0 by rootPath is null");
            return 0;
        }
        try {
            return Math.max(new StatFs(j).getAvailableBytes() - 1048576, 0L);
        } catch (Exception e) {
            kg8.o("StorageLimitHelper", "getStorageAvailableByPath StatFs exception:", e);
            return 0;
        }
    }

    public static boolean f(OplusEnvironment.StorageType storageType, long j) {
        long d = d(storageType);
        if (!f14066a && d > j) {
            return true;
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 9, insn: 0x00d5: MOVE  (r6 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:39:0x00d5
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public static boolean g(
/*
[224] Method generation error in method: com.oplus.gallery.foundation.util.storage.StorageLimitHelper.g(android.content.Context):boolean, file: classes9.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v0 ??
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
}
