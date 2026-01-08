package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExtKt;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* compiled from: GalleryProducedArtifactAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nGalleryProducedArtifactAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryProducedArtifactAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/galleryartifact/GalleryProducedArtifactAbilityImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,124:1\n1639#2,6:125\n1747#2,6:131\n3801#2:137\n4317#2,2:138\n*S KotlinDebug\n*F\n+ 1 GalleryProducedArtifactAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/galleryartifact/GalleryProducedArtifactAbilityImpl\n*L\n86#1:125,6\n87#1:131,6\n91#1:137\n91#1:138,2\n*E\n"})
/* loaded from: classes9.dex */
public final class hm8 extends fl implements eba {
    public final hm8 b = this;

    /* compiled from: GalleryProducedArtifactAbilityImpl.kt */
    @SourceDebugExtension({"SMAP\nGalleryProducedArtifactAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryProducedArtifactAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/galleryartifact/GalleryProducedArtifactAbilityImpl$writeSaveInfo$1\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,124:1\n46#2,3:125\n*S KotlinDebug\n*F\n+ 1 GalleryProducedArtifactAbilityImpl.kt\ncom/oplus/gallery/framework/abilities/galleryartifact/GalleryProducedArtifactAbilityImpl$writeSaveInfo$1\n*L\n51#1:125,3\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<FileExtendedContainer, Boolean> {
        final /* synthetic */ aj8 $info;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(aj8 aj8) {
            super(1);
            this.$info = aj8;
        }

        public final Boolean invoke(FileExtendedContainer fileExtendedContainer) {
            Intrinsics.checkNotNullParameter(fileExtendedContainer, "extContainer");
            FileExtendedContainer.Editor editor = fileExtendedContainer.editor();
            if (editor == null) {
                kg8.K("GalleryProducedArtifactAbilityImpl", "getOrLog: [writeSaveInfo] failed to create editor is null.", null);
                editor = null;
            }
            if (editor == null) {
                return Boolean.FALSE;
            }
            String h = ydb.h(this.$info);
            Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
            byte[] bytes = h.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            FileExtendedContainer.Editor.addExtensionData$default(editor, "gallery.artifact.info", ArraysKt.plus(bytes, (byte) 0), 0, 4, null);
            editor.setTag(FileExtendedContainerExtKt.FILE_EXTENDED_CONTAINER_TAG);
            return Boolean.valueOf(editor.commit());
        }
    }

    public hm8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.eba
    public final Boolean a6(Context context, Uri uri, aj8 aj8) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(aj8, "info");
        OpenFileMode openFileMode = OpenFileMode.MODE_READ_AND_WRITE;
        a aVar = new a(aj8);
        FileExtendedContainer fileExtendedContainer = new FileExtendedContainer();
        Boolean bool = null;
        if (!fileExtendedContainer.setDataSource(context, uri, openFileMode)) {
            kg8.s("GalleryProducedArtifactAbilityImpl", 3, null, new fm8(uri, openFileMode), 4);
        } else {
            try {
                Result.Companion companion = Result.Companion;
                Boolean invoke = aVar.invoke((a) fileExtendedContainer);
                CloseableKt.closeFinally(fileExtendedContainer, null);
                obj = Result.m99constructorimpl(invoke);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj) == null) {
                bool = obj;
            } else {
                kg8.s("GalleryProducedArtifactAbilityImpl", 3, null, gm8.INSTANCE, 4);
            }
        }
        Boolean bool2 = bool;
        if (bool2 == null) {
            return Boolean.FALSE;
        }
        return bool2;
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
