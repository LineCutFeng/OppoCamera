package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import com.oplus.gallery.foundation.codec.extend.HdrTransformDataStruct;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExtendDataUtils.kt */
/* loaded from: classes9.dex */
public final class am7 {

    /* compiled from: ExtendDataUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getExtendData] error:" + this.$it;
        }
    }

    @JvmStatic
    public static final <R, T extends ExtendStruct<R>> R a(Uri uri, String str, Class<T> cls) {
        R r;
        Context context;
        Object obj;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        try {
            Result.Companion companion = Result.Companion;
            FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            FileExtendedContainer.setDataSource$default(fileExtendedContainer, context, uri, (OpenFileMode) null, 4, (Object) null);
            byte[] extensionData = fileExtendedContainer.getExtensionData(str);
            if (extensionData != null) {
                obj = cls.getConstructor(byte[].class).newInstance(extensionData).a();
            } else {
                obj = null;
            }
            CloseableKt.closeFinally(fileExtendedContainer, null);
            r = (R) Result.m99constructorimpl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            r = (R) Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(r);
        if (r9 != null) {
            kg8.s("HdrTransformDataUtils", 3, null, new a(r9), 4);
        }
        if (Result.m105isFailureimpl(r)) {
            return null;
        }
        return r;
    }

    @JvmStatic
    public static final Object b(ParcelFileDescriptor parcelFileDescriptor) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "pfd");
        Intrinsics.checkNotNullParameter("hdr.transform.data", "key");
        Intrinsics.checkNotNullParameter(HdrTransformDataStruct.class, "clazz");
        try {
            Result.Companion companion = Result.Companion;
            FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
            FileExtendedContainer.setDataSource$default(fileExtendedContainer, parcelFileDescriptor, (OpenFileMode) null, false, 6, (Object) null);
            byte[] extensionData = fileExtendedContainer.getExtensionData("hdr.transform.data");
            if (extensionData != null) {
                obj2 = ((ExtendStruct) HdrTransformDataStruct.class.getConstructor(byte[].class).newInstance(extensionData)).a();
            } else {
                obj2 = null;
            }
            CloseableKt.closeFinally(fileExtendedContainer, null);
            obj = Result.m99constructorimpl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.s("HdrTransformDataUtils", 3, null, new zl7(r1), 4);
        }
        if (Result.m105isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }
}
