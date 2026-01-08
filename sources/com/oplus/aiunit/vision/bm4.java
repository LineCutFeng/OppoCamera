package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.decoder.CommonCodec;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CommonCodecUtil.kt */
@SourceDebugExtension({"SMAP\nCommonCodecUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonCodecUtil.kt\ncom/oplus/gallery/settingpage/decoder/CommonCodecUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
/* loaded from: classes10.dex */
public final class bm4 {
    @JvmStatic
    public static final void a(String str, String str2) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(str, "source");
        Intrinsics.checkNotNullParameter(str2, TypedValues.AttributesType.S_TARGET);
        File file = new File(str);
        File file2 = new File(str2);
        try {
            File parentFile = file2.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            FileOutputStream fileInputStream = new FileInputStream(file);
            fileInputStream = new FileOutputStream(file2);
            try {
                byte[] bArr2 = new byte[2097152];
                while (true) {
                    int read = fileInputStream.read(bArr2);
                    if (read != -1) {
                        if (read < 2097152) {
                            bArr = Arrays.copyOf(bArr2, read);
                            Intrinsics.checkNotNullExpressionValue(bArr, "copyOf(...)");
                        } else {
                            bArr = bArr2;
                        }
                        fileInputStream.write(CommonCodec.encodeByteArray(bArr));
                    } else {
                        Unit unit = Unit.INSTANCE;
                        th = null;
                        CloseableKt.closeFinally(fileInputStream, th);
                        return;
                    }
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } catch (IOException e) {
            kg8.o("CommonCodecUtil", k03.b("encode IO error, source: ", str, ", target: ", str2), e);
            throw e;
        }
    }
}
