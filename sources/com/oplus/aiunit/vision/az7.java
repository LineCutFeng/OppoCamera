package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import com.oplus.aiunit.vision.pel;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.Constant;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: FilterFileOperator.kt */
/* loaded from: classes10.dex */
public final class az7 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public FileExtendedContainer f2158a;

    /* compiled from: FilterFileOperator.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close]";
        }
    }

    /* compiled from: FilterFileOperator.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.BooleanRef $isOpenSuccess;
        final /* synthetic */ FileExtendedContainer $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(FileExtendedContainer fileExtendedContainer, Ref.BooleanRef booleanRef) {
            super(0);
            this.$this_apply = fileExtendedContainer;
            this.$isOpenSuccess = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[open] extender.tag = " + this.$this_apply.getTag() + ", isOpenSuccess=" + this.$isOpenSuccess.element;
        }
    }

    public static rz7 m(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "filterInfoData");
        sz7 sz7 = new sz7();
        sz7.setByteBuffer(ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN), 0);
        rz7 rz7 = new rz7(0);
        pel.c cVar = sz7.f10152a;
        rz7.f9701a = cVar.c();
        rz7.b = sz7.b.c();
        rz7.c = sz7.c.c();
        rz7.d = sz7.d.c();
        rz7.e = sz7.e.c();
        rz7.f = sz7.f.c();
        rz7.g = sz7.g.c();
        rz7.h = sz7.h.c();
        if (cVar.c() >= 2.0f) {
            rz7.i = Float.valueOf(sz7.i.c());
        }
        if (cVar.c() >= 4.0f) {
            rz7.j = Float.valueOf(sz7.j.c());
            rz7.k = Float.valueOf(sz7.k.c());
        }
        return rz7;
    }

    public final zy4 a() {
        byte[] extensionData;
        FileExtendedContainer fileExtendedContainer = this.f2158a;
        if (fileExtendedContainer == null || (extensionData = fileExtendedContainer.getExtensionData(Constant.KEY_PORTRAIT_BLUR_CAMERA_CROP_REGION)) == null) {
            kg8.K("FilterFileOperator", "[getCropRegion], cropRegionData [EXTENSION_KEY_CROP_REGION] does not exist, return null ", null);
            return null;
        }
        az4 az4 = new az4();
        az4.setByteBuffer(ByteBuffer.wrap(extensionData).order(ByteOrder.LITTLE_ENDIAN), 0);
        zy4 zy4 = new zy4(0);
        zy4.f13184a = az4.f2155a.c();
        zy4.b = new RectF((float) az4.b.c(), (float) az4.c.c(), (float) az4.d.c(), (float) az4.e.c());
        return zy4;
    }

    public final boolean c(Context context, Uri uri, OpenFileMode openFileMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(openFileMode, "openFileMode");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        booleanRef.element = fileExtendedContainer.setDataSource(context, uri, openFileMode);
        kg8.i("FilterFileOperator", new b(fileExtendedContainer, booleanRef), 2);
        this.f2158a = fileExtendedContainer;
        return booleanRef.element;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        kg8.i("FilterFileOperator", a.INSTANCE, 2);
        FileExtendedContainer fileExtendedContainer = this.f2158a;
        if (fileExtendedContainer != null) {
            fileExtendedContainer.close();
        }
        this.f2158a = null;
    }

    public final byte[] k() {
        byte[] extensionData;
        FileExtendedContainer fileExtendedContainer = this.f2158a;
        if (fileExtendedContainer != null && (extensionData = fileExtendedContainer.getExtensionData("filter.info")) != null) {
            return extensionData;
        }
        kg8.K("FilterFileOperator", "[parseFilterInfo], extensionData [EXTENSION_KEY_FILTER_INFO] does not exist, return null ", null);
        return null;
    }
}
