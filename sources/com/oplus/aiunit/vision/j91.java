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
public final class j91 implements opm {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CollagePrebuildArtifact f5807a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ v81 c;
    public final /* synthetic */ File d;
    public final /* synthetic */ CompletableDeferred<Boolean> e;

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
            return "[transcodeVideoForPopout], onError:" + this.$code;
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
            return "[transcodeVideoForPopout], onFinish:isCanceled = " + this.$isCanceled;
        }
    }

    public j91(CollagePrebuildArtifact collagePrebuildArtifact, Uri uri, v81 v81, File file, CompletableDeferred<Boolean> completableDeferred) {
        this.f5807a = collagePrebuildArtifact;
        this.b = uri;
        this.c = v81;
        this.d = file;
        this.e = completableDeferred;
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void a(HashMap hashMap, AbstractMap abstractMap) {
        Intrinsics.checkNotNullParameter(abstractMap, "filePathToUriMap");
        Intrinsics.checkNotNullParameter(hashMap, "convertedStatusMaps");
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void b(boolean z) {
        kg8.c("AssetsPrebuildViewModel", 5, new b(z));
        this.f5807a.g(CollagePrebuildArtifact.ArtifactType.TRANSCODE_FOR_POPOUT, m81.a(this.c.f, this.d));
        this.e.complete(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void c(OplusEnvironment.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "type");
        this.f5807a.e(CollagePrebuildArtifact.ArtifactType.TRANSCODE_FOR_POPOUT, new sf4.k("storage not enough."));
        this.c.e.invoke(TemporaryFileCategory.Transcode, this.d);
        this.e.complete(Boolean.FALSE);
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onError(int i) {
        boolean z;
        kg8.s("AssetsPrebuildViewModel", 5, null, new a(i), 4);
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        CollagePrebuildArtifact collagePrebuildArtifact = this.f5807a;
        if (z) {
            collagePrebuildArtifact.g(CollagePrebuildArtifact.ArtifactType.TRANSCODE_FOR_POPOUT, this.b);
        } else {
            collagePrebuildArtifact.e(CollagePrebuildArtifact.ArtifactType.TRANSCODE_FOR_POPOUT, new sf4.k(String.valueOf(i)));
        }
        this.c.e.invoke(TemporaryFileCategory.Transcode, this.d);
        this.e.complete(Boolean.valueOf(z));
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onProgress(int i) {
        this.f5807a.f(CollagePrebuildArtifact.ArtifactType.TRANSCODE_FOR_POPOUT, (float) i);
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onStart() {
        this.f5807a.f(CollagePrebuildArtifact.ArtifactType.TRANSCODE_FOR_POPOUT, 0.0f);
    }
}
