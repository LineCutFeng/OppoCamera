package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;
import java.util.Base64;
import java.util.LinkedHashSet;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;

/* compiled from: BaseLabelGraphModelDownloadConfig.kt */
/* loaded from: classes9.dex */
public abstract class qq1 {

    /* compiled from: BaseLabelGraphModelDownloadConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ qq1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qq1 qq1, Context context) {
            super(1);
            this.this$0 = qq1;
            this.$context = context;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke(str);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            Object obj;
            Intrinsics.checkNotNullParameter(str, "it");
            qq1 qq1 = this.this$0;
            Context context = this.$context;
            qq1.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "password");
            Intrinsics.checkNotNullParameter(str, "data");
            boolean z = true;
            try {
                Result.Companion companion = Result.Companion;
                Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
                instance.init(1, rib.a());
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] doFinal = instance.doFinal(bytes);
                Base64.Encoder encoder = Base64.getEncoder();
                byte[] iv = instance.getIV();
                Intrinsics.checkNotNullExpressionValue(iv, "getIV(...)");
                Intrinsics.checkNotNull(doFinal);
                obj = Result.m99constructorimpl(encoder.encodeToString(ArraysKt.plus(iv, doFinal)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.o("LabelGraphSecurityUtil", "[encryptWithKeyStore] error:", r3);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            String str2 = (String) obj;
            if (str2 == null || str2.length() == 0) {
                kg8.l(qq1.l(), 3, "[saveLabelGraphEncryptKey] save key error", null);
                z = false;
            } else {
                r8j.l(context, "pref_component", qq1.e(), str2);
                kg8.b(qq1.l(), 3, "[saveLabelGraphEncryptKey] save key success");
            }
            qq1 qq12 = this.this$0;
            Context context2 = this.$context;
            u4c.a("onSuccess saveLabelGraphEncryptKey result=", z, qq12.l(), 3);
            if (!z) {
                qq12.n(context2);
                qq12.p(context2, false);
            }
        }
    }

    public final boolean a(Context context) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.b(l(), 3, "copyCVDatabase start.");
        int i = 0;
        do {
            i++;
            if (context.getDatabasePath(d()).exists()) {
                o(context);
            }
            try {
                Result.Companion companion = Result.Companion;
                File databasePath = context.getDatabasePath(d());
                File databasePath2 = context.getDatabasePath(f());
                if (databasePath2.exists()) {
                    boolean renameTo = databasePath2.renameTo(databasePath);
                    kg8.b(l(), 3, "backupDatabase 备份状态: " + renameTo);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj) != null) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                z = pv7.g(new tt7(context.getFilesDir(), b() + tt7.c + f()), new tt7(context.getDatabasePath(f()).getPath()));
                u4c.a("copyCVDatabase copied state: ", z, l(), 3);
                if (z) {
                    File databasePath3 = context.getDatabasePath(d());
                    if (databasePath3.exists()) {
                        u4c.a("backupDatabase 删除老版本的备份文件: ", databasePath3.delete(), l(), 3);
                    }
                    p(context, true);
                    mq.b("copyCVDatabase copied success. tryCopyTimes： ", i, l(), 3);
                    return true;
                }
                o(context);
            }
            if (z) {
                break;
            }
        } while (i < 5);
        mq.b("copyCVDatabase copied failed tryCopyTimes： ", i, l(), 3);
        return false;
    }

    public abstract String b();

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public final String g(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        String g = r8j.g(context, "pref_component", e(), str);
        if (g == null) {
            kg8.l(l(), 3, "[getLabelGraphKey] get encrypt key error", null);
        } else {
            Intrinsics.checkNotNullParameter(g, "encryptedString");
            boolean z = false;
            try {
                Result.Companion companion = Result.Companion;
                byte[] decode = Base64.getDecoder().decode(g);
                Intrinsics.checkNotNull(decode);
                byte[] copyOfRange = ArraysKt.copyOfRange(decode, 0, 16);
                byte[] copyOfRange2 = ArraysKt.copyOfRange(decode, 16, decode.length);
                Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
                instance.init(2, rib.a(), new IvParameterSpec(copyOfRange));
                byte[] doFinal = instance.doFinal(copyOfRange2);
                Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
                obj = Result.m99constructorimpl(new String(doFinal, Charsets.UTF_8));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r5 = Result.m102exceptionOrNullimpl(obj);
            if (r5 != null) {
                kg8.o("LabelGraphSecurityUtil", "[decryptWithKeyStore] error:", r5);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            String str2 = (String) obj;
            if (str2 != null) {
                str = str2;
            }
            if (str.length() == 0) {
                z = true;
            }
            if (z) {
                kg8.l(l(), 3, "[getLabelGraphKey] get encrypt key error", null);
            } else {
                kg8.b(l(), 3, "[getLabelGraphKey] get encrypt key success");
            }
        }
        return str;
    }

    public abstract String h();

    public final boolean i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean b = r8j.b(context, "pref_component", h(), false);
        u4c.a("isCopySuccessfully = ", b, l(), 3);
        return b;
    }

    public final int j(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int d = r8j.d(context, "pref_component", c(), 0);
        mq.b("getModelVersion version = ", d, l(), 3);
        return d;
    }

    public final LinkedHashSet<String> k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String f = new tt7(context.getFilesDir(), b()).f();
        Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
        if (j(context) > 5) {
            return SetsKt.linkedSetOf(vdo.a(wdo.a(f), tt7.c, "libsqlcipher.so"));
        }
        StringBuilder a2 = wdo.a(f);
        String str = tt7.c;
        return SetsKt.linkedSetOf(vdo.a(a2, str, "libcv_label_graph.so"), fq.a(f, str, "libsqlcipher.so"));
    }

    public abstract String l();

    public final void m(Context context, int i, Function3<? super Context, ? super Integer, ? super Function1<? super String, Unit>, Unit> function3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function3, "func");
        p(context, false);
        boolean a2 = a(context);
        String l = l();
        kg8.b(l, 3, "onDownloadSuccess, copyResult=" + a2 + ", modelVersion=" + i);
        if (!a2) {
            kg8.b(l(), 3, "onDownloadSuccess, copied label graph db failed");
            n(context);
        } else if (i > 5) {
            function3.invoke(context, Integer.valueOf(i), new a(this, context));
        }
    }

    public final void n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        kg8.b(l(), 3, "resetLabelGraphModel");
        q(0, context);
    }

    public final void o(Context context) {
        File databasePath = context.getDatabasePath(f());
        if (databasePath.exists()) {
            databasePath.delete();
        }
        File databasePath2 = context.getDatabasePath(d());
        if (databasePath2.exists()) {
            try {
                Result.Companion companion = Result.Companion;
                boolean renameTo = databasePath2.renameTo(databasePath);
                String l = l();
                kg8.b(l, 3, "restoreDatabase 还原状态: " + renameTo);
                Result.m99constructorimpl(Boolean.valueOf(renameTo));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.m99constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void p(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        String l = l();
        kg8.b(l, 3, "getLabelGraphSourceCopiedState state = " + z);
        r8j.h(context, "pref_component", h(), z);
    }

    public final void q(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String l = l();
        kg8.b(l, 3, "setModelVersion version = " + i);
        r8j.j(context, "pref_component", c(), i);
    }
}
