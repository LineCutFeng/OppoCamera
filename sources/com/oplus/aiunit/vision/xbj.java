package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.mi7;
import com.oplus.gallery.foundation.fileaccess.extension.OliveFileExtenderContainerHelper;
import com.oplus.gallery.olive_editor.OLiveEditor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SaveOliveFileTask.kt */
@SourceDebugExtension({"SMAP\nSaveOliveFileTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveOliveFileTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/SaveOliveFileTask\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,179:1\n29#2:180\n81#3:181\n*S KotlinDebug\n*F\n+ 1 SaveOliveFileTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/SaveOliveFileTask\n*L\n93#1:180\n93#1:181\n*E\n"})
/* loaded from: classes11.dex */
public final class xbj extends hbj {
    public final ibj h;

    /* compiled from: SaveOliveFileTask.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $flag;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$flag = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "saveDataForSpecialType, setOliveFeatureFlag=" + this.$flag;
        }
    }

    /* compiled from: SaveOliveFileTask.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$e = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveExtendData] write tagflags error: " + this.$e;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xbj(ibj ibj, mi7.c cVar) {
        super(ibj, cVar);
        Intrinsics.checkNotNullParameter(ibj, "saveFileTaskData");
        Intrinsics.checkNotNullParameter(cVar, "isStopped");
        this.h = ibj;
    }

    @Override // com.oplus.aiunit.vision.hbj
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        Long l = this.h.i;
        if (l != null) {
            long longValue = l.longValue();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            OLiveEditor create = OLiveEditor.create(context, str);
            if (create != null) {
                create.setOliveFeatureFlag(longValue);
                kg8.c("SaveOliveFileTask", 3, new a(longValue));
            }
        }
        OliveFileExtenderContainerHelper.INSTANCE.refreshOliveVideoLength(str);
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Throwable, java.lang.String] */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0102, code lost:
        if (r3 == null) goto L_0x010e;
     */
    @Override // com.oplus.aiunit.vision.hbj
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(android.net.Uri r31, com.oplus.aiunit.vision.tt7 r32, android.content.ContentValues r33, android.content.ContentValues r34) {
        /*
        // Method dump skipped, instructions count: 530
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xbj.c(android.net.Uri, com.oplus.aiunit.vision.tt7, android.content.ContentValues, android.content.ContentValues):void");
    }
}
