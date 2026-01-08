package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import com.oplus.dmp.sdk.BusinessConstants;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.io.FilenameUtils;

/* compiled from: CaptionResourceHelper.kt */
@SourceDebugExtension({"SMAP\nCaptionResourceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionResourceHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/util/CaptionResourceHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
/* loaded from: classes11.dex */
public final class q13 {
    /* JADX INFO: finally extract failed */
    @JvmStatic
    @SuppressLint({"UnsafeHashAlgorithmDetector"})
    public static final String a(File file) {
        Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read != -1) {
                    instance.update(bArr, 0, read);
                } else {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                    byte[] digest = instance.digest();
                    Intrinsics.checkNotNullExpressionValue(digest, "digest(...)");
                    return ArraysKt___ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) a.INSTANCE, 30, (Object) null);
                }
            }
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @JvmStatic
    public static final String b(String str) {
        Intrinsics.checkNotNullParameter(str, "fileName");
        int i = StringsKt__StringsKt.lastIndexOf$default(str, (char) FilenameUtils.EXTENSION_SEPARATOR, 0, false, 6, (Object) null);
        if (i == -1 || i >= str.length() - 1) {
            return "";
        }
        String substring = str.substring(i);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    @JvmStatic
    public static final boolean c(File file) {
        Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        boolean z = false;
        if (file.length() < 4) {
            return false;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[4];
            fileInputStream.read(bArr);
            if (bArr[0] == 80 && bArr[1] == 75 && bArr[2] == 3) {
                if (bArr[3] == 4) {
                    z = true;
                }
            }
            th = null;
            return z;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @JvmStatic
    public static final String d(String str) {
        tt7 tt7;
        Intrinsics.checkNotNullParameter(str, "zipFilePath");
        StringBuilder sb = new StringBuilder();
        Context context = zt4.f13129a;
        String str2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        sb.append(context.getFilesDir().getAbsolutePath());
        sb.append("/caption/fonts/download");
        ArrayList<tt7> A = pv7.A(str, sb.toString());
        if (!(A == null || (tt7 = (tt7) CollectionsKt.firstOrNull((List<? extends Object>) A)) == null)) {
            str2 = tt7.f();
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    /* compiled from: CaptionResourceHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<Byte, CharSequence> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final CharSequence invoke(byte b) {
            return gg8.b(new Object[]{Byte.valueOf(b)}, 1, "%02x", "format(...)");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
            return invoke(b.byteValue());
        }
    }
}
