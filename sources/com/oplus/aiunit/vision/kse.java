package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExtKt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* compiled from: ParameterizeOperator.kt */
@SourceDebugExtension({"SMAP\nParameterizeOperator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParameterizeOperator.kt\ncom/oplus/gallery/framework/abilities/parameterization/ParameterizeOperator\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1639#2,6:104\n1747#2,6:110\n3801#2:116\n4317#2,2:117\n1#3:119\n*S KotlinDebug\n*F\n+ 1 ParameterizeOperator.kt\ncom/oplus/gallery/framework/abilities/parameterization/ParameterizeOperator\n*L\n66#1:104,6\n67#1:110,6\n71#1:116\n71#1:117,2\n*E\n"})
/* loaded from: classes9.dex */
public final class kse implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public FileExtendedContainer f6453a;

    /* compiled from: ParameterizeOperator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ byte[] $extensionData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(byte[] bArr) {
            super(0);
            this.$extensionData = bArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "readEntity: " + this.$extensionData;
        }
    }

    /* compiled from: ParameterizeOperator.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "readEntity: data is null.";
        }
    }

    /* compiled from: ParameterizeOperator.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ byte[] $extensionData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(byte[] bArr) {
            super(0);
            this.$extensionData = bArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "readRecord: " + this.$extensionData;
        }
    }

    /* compiled from: ParameterizeOperator.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "readRecord: data is null.";
        }
    }

    public static byte[] k(byte[] bArr) {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int length = bArr.length;
        int i2 = 0;
        while (true) {
            i = -1;
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            if (bArr[i2] != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                break;
            }
            i2++;
        }
        int length2 = bArr.length - 1;
        if (length2 >= 0) {
            while (true) {
                int i3 = length2 - 1;
                if (bArr[length2] != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    i = length2;
                    break;
                } else if (i3 < 0) {
                    break;
                } else {
                    length2 = i3;
                }
            }
        }
        if (i >= i2) {
            return ArraysKt.copyOfRange(bArr, i2, i + 1);
        }
        ArrayList arrayList = new ArrayList();
        for (byte b2 : bArr) {
            if (b2 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList.add(Byte.valueOf(b2));
            }
        }
        return CollectionsKt.toByteArray(arrayList);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final String a() {
        byte[] extensionData;
        String str;
        FileExtendedContainer fileExtendedContainer = this.f6453a;
        String str2 = "";
        if (fileExtendedContainer == null || (extensionData = fileExtendedContainer.getExtensionData("edit.project.entity")) == null) {
            kg8.H("ParameterOperator", 3, b.INSTANCE);
            return str2;
        }
        kg8.c("ParameterOperator", 3, new a(extensionData));
        try {
            Result.Companion companion = Result.Companion;
            str = Result.m99constructorimpl(new String(k(extensionData), Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            str = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m105isFailureimpl(str)) {
            str2 = str;
        }
        return str2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final String c() {
        byte[] extensionData;
        String str;
        FileExtendedContainer fileExtendedContainer = this.f6453a;
        String str2 = "";
        if (fileExtendedContainer == null || (extensionData = fileExtendedContainer.getExtensionData("edit.project.config")) == null) {
            kg8.H("ParameterOperator", 3, d.INSTANCE);
            return str2;
        }
        kg8.c("ParameterOperator", 3, new c(extensionData));
        try {
            Result.Companion companion = Result.Companion;
            str = Result.m99constructorimpl(new String(k(extensionData), Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            str = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m105isFailureimpl(str)) {
            str2 = str;
        }
        return str2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        FileExtendedContainer fileExtendedContainer = this.f6453a;
        if (fileExtendedContainer != null) {
            fileExtendedContainer.close();
        }
        this.f6453a = null;
    }

    public final boolean m(String str, String str2) {
        FileExtendedContainer.Editor editor;
        Intrinsics.checkNotNullParameter(str, "record");
        Intrinsics.checkNotNullParameter(str2, Downloads.Impl.COLUMN_APP_DATA);
        FileExtendedContainer fileExtendedContainer = this.f6453a;
        if (fileExtendedContainer == null || (editor = fileExtendedContainer.editor()) == null) {
            return false;
        }
        Charset charset = Charsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        FileExtendedContainer.Editor.addExtensionData$default(editor, "edit.project.config", ArraysKt.plus(bytes, (byte) 0), 0, 4, null);
        byte[] bytes2 = str2.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        FileExtendedContainer.Editor.addExtensionData$default(editor, "edit.project.entity", ArraysKt.plus(bytes2, (byte) 0), 0, 4, null);
        editor.setTag(FileExtendedContainerExtKt.FILE_EXTENDED_CONTAINER_TAG);
        return editor.commit();
    }
}
