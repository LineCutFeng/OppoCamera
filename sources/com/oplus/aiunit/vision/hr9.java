package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrImageExtendDataWriter.kt */
/* loaded from: classes10.dex */
public final class hr9 implements aaa {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5186a;
    public final Bitmap b;
    public final up9 c;

    /* compiled from: HdrImageExtendDataWriter.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5187a;

        static {
            int[] iArr = new int[HdrImageType.values().length];
            try {
                iArr[HdrImageType.LHDR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HdrImageType.UHDR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5187a = iArr;
        }
    }

    public hr9(Context context, Bitmap bitmap, up9 up9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(up9, "hdrDrawable");
        this.f5186a = context;
        this.b = bitmap;
        this.c = up9;
    }

    @Override // com.oplus.aiunit.vision.aaa
    public final int a() {
        up9 up9 = this.c;
        return up9.f10921a.getAllocationByteCount() + up9.b.size();
    }

    @Override // com.oplus.aiunit.vision.aaa
    public final boolean b(Uri uri) {
        Throwable th;
        byte[] bArr;
        Intrinsics.checkNotNullParameter(uri, "fileUri");
        up9 up9 = this.c;
        int i = a.f5187a[up9.a().ordinal()];
        boolean z = true;
        if (i == 1) {
            ihe.f5501a.getClass();
            byte[] a2 = ihe.a(up9.f10921a);
            if (a2 == null) {
                return false;
            }
            FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
            try {
                fileExtendedContainer.setDataSource(this.f5186a, uri, OpenFileMode.MODE_READ_AND_WRITE);
                FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
                if (editor == null) {
                    kg8.P("HdrImageExtendDataWriter", null, ir9.INSTANCE, 2);
                    th = null;
                } else {
                    FileExtendedContainer.Editor.addExtensionData$default(editor, "local.hdr.linear.mask", a2, 0, 4, null);
                    Object metadata = up9.b.getMetadata();
                    if (metadata instanceof byte[]) {
                        bArr = (byte[]) metadata;
                    } else {
                        bArr = null;
                    }
                    if (bArr != null) {
                        th = null;
                        FileExtendedContainer.Editor.addExtensionData$default(editor, "local.hdr.meta.data", bArr, 0, 4, null);
                        editor.commit();
                        return z;
                    }
                    th = null;
                    kg8.P("HdrImageExtendDataWriter", null, jr9.INSTANCE, 2);
                }
                z = false;
                return z;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    CloseableKt.closeFinally(fileExtendedContainer, th2);
                }
            }
        } else if (i == 2) {
            return true;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.oplus.aiunit.vision.aaa
    public final long c() {
        return this.c.a().getTagFlag();
    }

    @Override // com.oplus.aiunit.vision.aaa
    public final boolean prepare() {
        UltraHdrInfo ultraHdrInfo;
        up9 up9 = this.c;
        int i = a.f5187a[up9.a().ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        } else if (!h01.c()) {
            return true;
        } else {
            Bitmap bitmap = this.b;
            if (bitmap != null) {
                Object metadata = up9.getMetadata().getMetadata();
                if (metadata instanceof UltraHdrInfo) {
                    ultraHdrInfo = (UltraHdrInfo) metadata;
                } else {
                    ultraHdrInfo = null;
                }
                if (ultraHdrInfo != null) {
                    bitmap.setGainmap(com.oplus.gallery.addon.graphics.a.d(up9.f(), ultraHdrInfo));
                    return true;
                }
            }
            return false;
        }
    }
}
