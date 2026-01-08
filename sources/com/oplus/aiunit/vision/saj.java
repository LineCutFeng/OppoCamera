package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.system.Os;
import android.system.OsConstants;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.standard_lib.codec.drawable.HdrImageType;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SaveExtendDataTask.kt */
@SourceDebugExtension({"SMAP\nSaveExtendDataTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveExtendDataTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/SaveExtendDataTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,211:1\n1855#2,2:212\n*S KotlinDebug\n*F\n+ 1 SaveExtendDataTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/SaveExtendDataTask\n*L\n67#1:212,2\n*E\n"})
/* loaded from: classes10.dex */
public final class saj extends jv1 {
    public final String b = "SaveExtendDataTask";
    public final LinkedList<tka> c;

    /* compiled from: SaveExtendDataTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends jv1 {
        public final String b = "SaveExtendTagTask";

        /* compiled from: SaveExtendDataTask.kt */
        /* renamed from: com.oplus.aiunit.vision.saj$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0453a extends Lambda implements Function0<String> {
            public static final C0453a INSTANCE = new C0453a();

            public C0453a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[writeExtendData] skip commit editor , cause editor is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(laj laj) {
            super(laj);
            Intrinsics.checkNotNullParameter(laj, "saveData");
        }

        @Override // com.oplus.aiunit.vision.jv1
        public final void a() {
            Context context;
            laj laj = this.f6060a;
            Uri uri = (Uri) laj.a("KEY_TEMP_FILE_URI", "SaveExtendTagTask");
            if (uri != null && (context = (Context) laj.a("KEY_CONTEXT", "SaveExtendTagTask")) != null) {
                FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
                try {
                    fileExtendedContainer.setDataSource(context, uri, OpenFileMode.MODE_READ_AND_WRITE);
                    FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
                    th = null;
                    if (editor == null) {
                        kg8.P("SaveExtendTagTask", th, C0453a.INSTANCE, 2);
                    } else {
                        editor.setTag("jxrs");
                        editor.commit();
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.vision.tka
        public final String getName() {
            return this.b;
        }
    }

    /* compiled from: SaveExtendDataTask.kt */
    @SourceDebugExtension({"SMAP\nSaveExtendDataTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveExtendDataTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/SaveExtendDataTask$SaveHdrTransformDataTask\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,211:1\n46#2,3:212\n*S KotlinDebug\n*F\n+ 1 SaveExtendDataTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/common/SaveExtendDataTask$SaveHdrTransformDataTask\n*L\n170#1:212,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends jv1 {
        public final String b = "SaveHdrTransformDataTask";

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(laj laj) {
            super(laj);
            Intrinsics.checkNotNullParameter(laj, "saveData");
        }

        @Override // com.oplus.aiunit.vision.jv1
        public final void a() {
            Context context;
            rba rba;
            FileExtendedContainer fileExtendedContainer;
            laj laj = this.f6060a;
            Uri uri = (Uri) laj.a("KEY_TEMP_FILE_URI", "SaveHdrTransformDataTask");
            if (uri != null && (context = (Context) laj.a("KEY_CONTEXT", "SaveHdrTransformDataTask")) != null && (rba = (rba) laj.a("KEY_HDR_IMAGE_CONTENT", "SaveHdrTransformDataTask")) != null && rba.getMetadata().getHdrType() == HdrImageType.UHDR) {
                Object a2 = laj.a("key_hdr_transform_metadata", "SaveHdrTransformDataTask");
                th = null;
                if (a2 == null) {
                    kg8.K("SaveHdrTransformDataTask", "getOrLog: hdrTransformData is null.", th);
                    a2 = th;
                }
                byte[] bArr = (byte[]) a2;
                if (bArr != null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    if (!(contentResolver == null || (fileExtendedContainer = contentResolver.openFileDescriptor(uri, "r")) == null)) {
                        try {
                            Os.lseek(fileExtendedContainer.getFileDescriptor(), 0, OsConstants.SEEK_SET);
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    fileExtendedContainer = new FileExtendedContainer();
                    try {
                        fileExtendedContainer.setDataSource(context, uri, OpenFileMode.MODE_READ_AND_WRITE);
                        FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
                        if (editor == null) {
                            kg8.P("SaveHdrTransformDataTask", th, taj.INSTANCE, 2);
                        } else {
                            FileExtendedContainer.Editor.addExtensionData$default(editor, "hdr.transform.data", bArr, 0, 4, null);
                            editor.commit();
                        }
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.vision.tka
        public final String getName() {
            return this.b;
        }
    }

    /* compiled from: SaveExtendDataTask.kt */
    /* loaded from: classes10.dex */
    public static final class c extends jv1 {
        public final String b = "SaveLhdrTask";

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(laj laj) {
            super(laj);
            Intrinsics.checkNotNullParameter(laj, "saveData");
        }

        /* JADX DEBUG: Multi-variable search result rejected for r11v1, resolved type: byte[] */
        /* JADX DEBUG: Multi-variable search result rejected for r11v2, resolved type: byte[] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.jv1
        public final void a() {
            Context context;
            rba rba;
            FileExtendedContainer fileExtendedContainer;
            byte[] bArr;
            laj laj = this.f6060a;
            Uri uri = (Uri) laj.a("KEY_TEMP_FILE_URI", "SaveLhdrTask");
            if (uri != null && (context = (Context) laj.a("KEY_CONTEXT", "SaveLhdrTask")) != null && (rba = (rba) laj.a("KEY_HDR_IMAGE_CONTENT", "SaveLhdrTask")) != null && rba.getMetadata().getHdrType() == HdrImageType.LHDR) {
                ContentResolver contentResolver = context.getContentResolver();
                th = null;
                if (!(contentResolver == null || (fileExtendedContainer = contentResolver.openFileDescriptor(uri, "r")) == null)) {
                    try {
                        Os.lseek(fileExtendedContainer.getFileDescriptor(), 0, OsConstants.SEEK_SET);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                ihe ihe = ihe.f5501a;
                Bitmap f = rba.f();
                ihe.getClass();
                byte[] a2 = ihe.a(f);
                if (a2 != null) {
                    fileExtendedContainer = new FileExtendedContainer();
                    try {
                        fileExtendedContainer.setDataSource(context, uri, OpenFileMode.MODE_READ_AND_WRITE);
                        FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
                        if (editor == null) {
                            kg8.P("SaveLhdrTask", th, uaj.INSTANCE, 2);
                        } else {
                            FileExtendedContainer.Editor.addExtensionData$default(editor, "local.hdr.linear.mask", a2, 0, 4, null);
                            Object metadata = rba.getMetadata().getMetadata();
                            if (metadata instanceof byte[]) {
                                bArr = (byte[]) metadata;
                            } else {
                                bArr = th;
                            }
                            if (bArr != 0) {
                                FileExtendedContainer.Editor.addExtensionData$default(editor, "local.hdr.meta.data", bArr, 0, 4, null);
                                editor.commit();
                            } else {
                                kg8.P("SaveLhdrTask", th, vaj.INSTANCE, 2);
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
        }

        @Override // com.oplus.aiunit.vision.tka
        public final String getName() {
            return this.b;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public saj(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
        LinkedList<tka> linkedList = new LinkedList<>();
        linkedList.add(new a(laj));
        linkedList.add(new c(laj));
        linkedList.add(new b(laj));
        linkedList.add(new yse(laj));
        linkedList.add(new ycj(laj, "KEY_TEMP_FILE_URI"));
        linkedList.add(new rbj(laj));
        this.c = linkedList;
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        for (tka tka : this.c) {
            tka.run();
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
