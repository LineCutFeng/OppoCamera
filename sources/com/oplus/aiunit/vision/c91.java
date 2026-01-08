package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.sf4;
import com.oplus.gallery.collagepage.cache.TemporaryFileCategory;
import com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.io.File;
import java.util.AbstractMap;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CompletableDeferred;

/* compiled from: AssetsPrebuildViewModel.kt */
/* loaded from: classes8.dex */
public final class c91 implements opm {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CollagePrebuildArtifact f2686a;
    public final /* synthetic */ v81 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ CompletableDeferred<Boolean> d;

    /* compiled from: AssetsPrebuildViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$code = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[transcodeVideo], onError:" + this.$code;
        }
    }

    /* compiled from: AssetsPrebuildViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isCanceled;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$isCanceled = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[transcodeVideo], onFinish:isCanceled = " + this.$isCanceled;
        }
    }

    /* compiled from: AssetsPrebuildViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ OplusEnvironment.StorageType $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(OplusEnvironment.StorageType storageType) {
            super(0);
            this.$type = storageType;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[transcodeVideo], onNoStorage, type = " + this.$type;
        }
    }

    public c91(CollagePrebuildArtifact collagePrebuildArtifact, v81 v81, File file, CompletableDeferred<Boolean> completableDeferred) {
        this.f2686a = collagePrebuildArtifact;
        this.b = v81;
        this.c = file;
        this.d = completableDeferred;
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void a(HashMap hashMap, AbstractMap abstractMap) {
        Intrinsics.checkNotNullParameter(abstractMap, "filePathToUriMap");
        Intrinsics.checkNotNullParameter(hashMap, "convertedStatusMaps");
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void b(boolean z) {
        kg8.c("AssetsPrebuildViewModel", 5, new b(z));
        File file = this.c;
        Intrinsics.checkNotNullParameter(file, "<this>");
        Uri fromFile = Uri.fromFile(file);
        Intrinsics.checkNotNullExpressionValue(fromFile, "fromFile(...)");
        this.f2686a.g(CollagePrebuildArtifact.ArtifactType.TRANSCODE, fromFile);
        this.d.complete(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void c(OplusEnvironment.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "type");
        kg8.c("AssetsPrebuildViewModel", 5, new c(storageType));
        this.f2686a.e(CollagePrebuildArtifact.ArtifactType.TRANSCODE, sf4.h.f9894a);
        this.b.e.invoke(TemporaryFileCategory.Transcode, this.c);
        this.d.complete(Boolean.FALSE);
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onError(int i) {
        kg8.s("AssetsPrebuildViewModel", 5, null, new a(i), 4);
        this.f2686a.e(CollagePrebuildArtifact.ArtifactType.TRANSCODE, sf4.j.f9896a);
        this.b.e.invoke(TemporaryFileCategory.Transcode, this.c);
        this.d.complete(Boolean.FALSE);
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onProgress(int i) {
        this.f2686a.f(CollagePrebuildArtifact.ArtifactType.TRANSCODE, (float) i);
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onStart() {
        this.f2686a.f(CollagePrebuildArtifact.ArtifactType.TRANSCODE, 0.0f);
    }
}
