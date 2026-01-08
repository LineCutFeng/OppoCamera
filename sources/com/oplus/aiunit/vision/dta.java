package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageExtendedDataReader.kt */
@SourceDebugExtension({"SMAP\nImageExtendedDataReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageExtendedDataReader.kt\ncom/oplus/gallery/framework/editingability/codec/image/extend/ImageExtendedDataReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n1#2:114\n1855#3,2:115\n*S KotlinDebug\n*F\n+ 1 ImageExtendedDataReader.kt\ncom/oplus/gallery/framework/editingability/codec/image/extend/ImageExtendedDataReader\n*L\n69#1:115,2\n*E\n"})
/* loaded from: classes9.dex */
public final class dta {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3408a;
    public final Uri b;
    public boolean c;
    public final LinkedHashMap d = new LinkedHashMap();
    public final LinkedHashMap e = new LinkedHashMap();

    public dta(Application application, Uri uri) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(uri, "source");
        this.f3408a = application;
        this.b = uri;
    }

    public static ExtendStruct a(byte[] bArr, Class cls) {
        Object obj;
        ExtendStruct extendStruct;
        ExtendStruct extendStruct2 = null;
        try {
            Result.Companion companion = Result.Companion;
            Constructor constructor = cls.getConstructor(byte[].class);
            constructor.setAccessible(true);
            Object newInstance = constructor.newInstance(bArr);
            if (newInstance instanceof ExtendStruct) {
                extendStruct = (ExtendStruct) newInstance;
            } else {
                extendStruct = null;
            }
            obj = Result.m99constructorimpl(extendStruct);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            f96.b(kg8.f6299a, "Codec#ImageExtendedDataReader", new bta(r6));
        }
        if (!Result.m105isFailureimpl(obj)) {
            extendStruct2 = obj;
        }
        return extendStruct2;
    }

    public final synchronized Object b(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "key");
        obj = this.d.get(str);
        if (obj == null) {
            FileExtendedContainer c = c();
            byte[] extensionData = c.getExtensionData(str);
            this.d.put(str, extensionData);
            CloseableKt.closeFinally(c, null);
            obj = extensionData;
        }
        return obj;
    }

    public final FileExtendedContainer c() {
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        fileExtendedContainer.setDataSource(this.f3408a, this.b, OpenFileMode.MODE_READ);
        if (!this.c) {
            this.c = true;
            f96.a(kg8.f6299a, "Codec#ImageExtendedDataReader", cta.INSTANCE);
        }
        return fileExtendedContainer;
    }
}
