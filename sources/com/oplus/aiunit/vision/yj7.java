package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.AbstractMap;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CompletableDeferred;

/* compiled from: ExportVideoOperation.kt */
/* loaded from: classes8.dex */
public final class yj7 implements opm {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1<Integer, Unit> f12574a;
    public final /* synthetic */ Ref.BooleanRef b;
    public final /* synthetic */ uoa c;
    public final /* synthetic */ CompletableDeferred<Boolean> d;
    public final /* synthetic */ tj7 e;
    public final /* synthetic */ tt7 f;

    /* compiled from: ExportVideoOperation.kt */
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
            return "onError:code = " + this.$code;
        }
    }

    /* compiled from: ExportVideoOperation.kt */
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
            return "exportVideoPartClip, onFinish:isCanceled = " + this.$isCanceled;
        }
    }

    /* compiled from: ExportVideoOperation.kt */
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
            return "exportVideoPartClip, onNoStorage = " + this.$type;
        }
    }

    public yj7(fk7 fk7, Ref.BooleanRef booleanRef, uoa uoa, CompletableDeferred completableDeferred, tj7 tj7, tt7 tt7) {
        this.f12574a = fk7;
        this.b = booleanRef;
        this.c = uoa;
        this.d = completableDeferred;
        this.e = tj7;
        this.f = tt7;
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void a(HashMap hashMap, AbstractMap abstractMap) {
        Intrinsics.checkNotNullParameter(abstractMap, "filePathToUriMap");
        Intrinsics.checkNotNullParameter(hashMap, "convertedStatusMaps");
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void b(boolean z) {
        kg8.c("ExportVideoOperation", 5, new b(z));
        if (!z) {
            this.e.getClass();
            MediaStoreScannerHelper.h(tj7.G(), this.f.f(), true, null);
            this.b.element = true;
        }
        this.c.release();
        this.d.complete(Boolean.valueOf(!z));
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void c(OplusEnvironment.StorageType storageType) {
        Intrinsics.checkNotNullParameter(storageType, "type");
        kg8.c("ExportVideoOperation", 5, new c(storageType));
        this.c.release();
        this.d.complete(Boolean.FALSE);
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onError(int i) {
        kg8.s("ExportVideoOperation", 5, null, new a(i), 4);
        this.b.element = false;
        this.c.release();
        this.d.complete(Boolean.FALSE);
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onProgress(int i) {
        this.f12574a.invoke(Integer.valueOf(i));
    }

    @Override // com.oplus.aiunit.vision.opm
    public final void onStart() {
    }
}
