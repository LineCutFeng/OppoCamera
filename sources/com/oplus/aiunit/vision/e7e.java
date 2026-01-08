package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.yrn;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OliveFileExtenderContainerHelper;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.olive_editor.OLiveCreator;
import com.oplus.gallery.olive_editor.OLiveEditor;
import java.io.File;
import java.io.FileInputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* compiled from: WatermarkFileOperation.kt */
@SourceDebugExtension({"SMAP\nWatermarkFileOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkFileOperation.kt\ncom/oplus/gallery/openabilitypage/watermark/filesaver/OliveWatermarkFileOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,633:1\n1#2:634\n*E\n"})
/* loaded from: classes9.dex */
public final class e7e extends lrn {
    public final String c;
    public final String d;
    public final String e;
    public final a f;
    public final Function1<File, Boolean> g;
    public File h;

    /* compiled from: WatermarkFileOperation.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f3571a;
        public final long b;
        public final Boolean c;
        public final Boolean d;
        public final long e;
        public final Long f;
        public final String g;
        public final String h;
        public final Integer i;

        public a(long j, long j2, Boolean bool, Boolean bool2, long j3, Long l, String str, String str2, Integer num) {
            Intrinsics.checkNotNullParameter(str, "owner");
            Intrinsics.checkNotNullParameter(str2, "videoMimeType");
            this.f3571a = j;
            this.b = j2;
            this.c = bool;
            this.d = bool2;
            this.e = j3;
            this.f = l;
            this.g = str;
            this.h = str2;
            this.i = num;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f3571a == aVar.f3571a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && this.e == aVar.e && Intrinsics.areEqual(this.f, aVar.f) && Intrinsics.areEqual(this.g, aVar.g) && Intrinsics.areEqual(this.h, aVar.h) && Intrinsics.areEqual(this.i, aVar.i)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int a2 = u8b.a(this.b, Long.hashCode(this.f3571a) * 31, 31);
            int i4 = 0;
            Boolean bool = this.c;
            if (bool == null) {
                i = 0;
            } else {
                i = bool.hashCode();
            }
            int i5 = (a2 + i) * 31;
            Boolean bool2 = this.d;
            if (bool2 == null) {
                i2 = 0;
            } else {
                i2 = bool2.hashCode();
            }
            int a3 = u8b.a(this.e, (i5 + i2) * 31, 31);
            Long l = this.f;
            if (l == null) {
                i3 = 0;
            } else {
                i3 = l.hashCode();
            }
            int b = nl.b(this.h, nl.b(this.g, (a3 + i3) * 31, 31), 31);
            Integer num = this.i;
            if (num != null) {
                i4 = num.hashCode();
            }
            return b + i4;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OliveInfo(videoStartUs=");
            sb.append(this.f3571a);
            sb.append(", videoEndUs=");
            sb.append(this.b);
            sb.append(", oliveEnable=");
            sb.append(this.c);
            sb.append(", oliveSoundEnable=");
            sb.append(this.d);
            sb.append(", coverTimeUs=");
            sb.append(this.e);
            sb.append(", primaryPictureTimeUs=");
            sb.append(this.f);
            sb.append(", owner=");
            sb.append(this.g);
            sb.append(", videoMimeType=");
            sb.append(this.h);
            sb.append(", editorFlag=");
            return wr3.b(sb, this.i, ')');
        }
    }

    /* compiled from: WatermarkFileOperation.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onRun] Given pictureFilePath is not exist";
        }
    }

    /* compiled from: WatermarkFileOperation.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$result = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onRun] Failed to set video, result: " + this.$result;
        }
    }

    /* compiled from: WatermarkFileOperation.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onRun] olive creator is null";
        }
    }

    /* compiled from: WatermarkFileOperation.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onRun] olive editor is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e7e(Uri uri, Uri uri2, String str, String str2, String str3, a aVar, yrn.c.b bVar) {
        super(uri, uri2);
        Intrinsics.checkNotNullParameter(uri, "srcUri");
        Intrinsics.checkNotNullParameter(uri2, "dstUri");
        Intrinsics.checkNotNullParameter(str, "pictureFilePath");
        Intrinsics.checkNotNullParameter(str2, "videoFilePath");
        Intrinsics.checkNotNullParameter(aVar, "oliveInfo");
        Intrinsics.checkNotNullParameter(bVar, "onBeforeExport");
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = aVar;
        this.g = bVar;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Throwable, java.io.File] */
    @Override // com.oplus.aiunit.vision.lrn
    public final File k() {
        boolean z;
        a aVar = this.f;
        String str = this.d;
        File file = new File(this.c);
        th = 0;
        if (!file.exists()) {
            kg8.s("ExportModifiedOliveOperation", 3, th, b.INSTANCE, 4);
            return th;
        }
        this.h = file;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        OLiveCreator create = OLiveCreator.create(context, file.getPath());
        if (create == null) {
            kg8.s("ExportModifiedOliveOperation", 3, th, d.INSTANCE, 4);
            return th;
        }
        FileInputStream fileExtendedContainer = new FileExtendedContainer();
        try {
            fileExtendedContainer.setDataSource(str, OpenFileMode.MODE_READ_AND_WRITE);
            fileExtendedContainer.eraseExtensionData();
            CloseableKt.closeFinally(fileExtendedContainer, th);
            fileExtendedContainer = new FileInputStream(str);
            try {
                int videoData = create.setVideoData(fileExtendedContainer, aVar.e, aVar.h, aVar.g);
                if (videoData != 0) {
                    kg8.s("ExportModifiedOliveOperation", 3, th, new c(videoData), 4);
                    return th;
                }
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = th;
                }
                OLiveEditor create2 = OLiveEditor.create(context2, file.getPath());
                if (create2 == null) {
                    kg8.s("ExportModifiedOliveOperation", 3, th, e.INSTANCE, 4);
                    return th;
                }
                Long l = aVar.f;
                if (l != null) {
                    long longValue = l.longValue();
                    if (longValue == -1) {
                        kg8.c("ExportModifiedOliveOperation", 3, j7e.INSTANCE);
                    } else {
                        yvh xmpData = create2.getXmpData();
                        if (xmpData != null) {
                            if (xmpData.g != longValue) {
                                kg8.c("ExportModifiedOliveOperation", 3, new k7e(longValue));
                                xmpData.g = longValue;
                                create2.writeXmpData(xmpData);
                            } else {
                                kg8.c("ExportModifiedOliveOperation", 3, l7e.INSTANCE);
                            }
                        }
                    }
                } else {
                    kg8.c("ExportModifiedOliveOperation", 3, m7e.INSTANCE);
                }
                Boolean bool = aVar.c;
                if (bool != null) {
                    create2.setOLiveEnable(bool.booleanValue());
                }
                Integer num = aVar.i;
                if (num != null) {
                    create2.setOLiveEditorFlag(num.intValue());
                }
                long j = aVar.f3571a;
                long j2 = aVar.b;
                kg8.c("ExportModifiedOliveOperation", 5, new n7e(j, j2));
                if (j < j2) {
                    z = create2.setVideoTrimRange(j, j2);
                } else {
                    z = true;
                }
                if (!z) {
                    kg8.s("ExportModifiedOliveOperation", 3, th, f7e.INSTANCE, 4);
                }
                return this.h;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lrn
    public final void m(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2) {
        Object obj;
        File file;
        Intrinsics.checkNotNullParameter(parcelFileDescriptor, "srcPfd");
        Intrinsics.checkNotNullParameter(parcelFileDescriptor2, "dstPfd");
        File file2 = this.h;
        if (file2 != null && this.g.invoke(file2).booleanValue()) {
            String str = this.e;
            if (str != null) {
                String str2 = this.c;
                th = null;
                try {
                    Result.Companion companion = Result.Companion;
                    file = new File(str);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                if (!file.exists()) {
                    kg8.s("ExportModifiedOliveOperation", 3, th, g7e.INSTANCE, 4);
                } else {
                    FileExtendedContainer fileInputStream = new FileInputStream(file);
                    int length = (int) file.length();
                    byte[] bArr = new byte[length];
                    int read = fileInputStream.read(bArr);
                    if (read != length) {
                        kg8.s("ExportModifiedOliveOperation", 3, th, new h7e(read, bArr), 4);
                    } else {
                        fileInputStream = new FileExtendedContainer();
                        try {
                            fileInputStream.setDataSource(str2, OpenFileMode.MODE_READ_AND_WRITE);
                            FileExtendedContainer.Editor editor = new FileExtendedContainer.Editor(fileInputStream);
                            editor.removeExtensionData("live.subVideo");
                            FileExtendedContainer.Editor.addExtensionData$default(editor, "live.subVideo", bArr, 0, 4, null);
                            editor.removeExtensionData("live.subVideoSize");
                            byte[] bytes = String.valueOf(length).getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            FileExtendedContainer.Editor.addExtensionData$default(editor, "live.subVideoSize", bytes, 0, 4, null);
                            editor.commit();
                            CloseableKt.closeFinally(fileInputStream, th);
                            CloseableKt.closeFinally(fileInputStream, th);
                            obj = Result.m99constructorimpl(Unit.INSTANCE);
                            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                            if (r0 != null) {
                                kg8.s("ExportModifiedOliveOperation", 3, th, new i7e(r0), 4);
                            }
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
            }
            OliveFileExtenderContainerHelper oliveFileExtenderContainerHelper = OliveFileExtenderContainerHelper.INSTANCE;
            String path = file2.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            oliveFileExtenderContainerHelper.refreshOliveVideoLength(path);
        }
    }
}
