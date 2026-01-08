package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.ArrayMap;
import com.oplus.aiunit.vision.d4a;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.FileMetadataType;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFrameMetaAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlgoArgumentAccessor.kt */
@SourceDebugExtension({"SMAP\nAlgoArgumentAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlgoArgumentAccessor.kt\ncom/oplus/gallery/framework/editingability/pipeline/accessor/AlgoArgumentAccessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,217:1\n1#2:218\n1855#3,2:219\n*S KotlinDebug\n*F\n+ 1 AlgoArgumentAccessor.kt\ncom/oplus/gallery/framework/editingability/pipeline/accessor/AlgoArgumentAccessor\n*L\n109#1:219,2\n*E\n"})
/* loaded from: classes9.dex */
public final class yn0 implements IPluginArgumentsAccessor {

    /* renamed from: a  reason: collision with root package name */
    public p3a f12620a;
    public final Map<String, Object> e;
    public final Map<String, Object> f;
    public IPluginFrameMetaAccessor b = null;
    public IPluginPipelineAccessor c = null;
    public IPluginFileMetadataAccessor d = null;
    public final ArrayMap<String, Object> g = new ArrayMap<>();

    /* compiled from: AlgoArgumentAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $msg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$msg = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getArg], get key error " + this.$msg;
        }
    }

    /* compiled from: AlgoArgumentAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $key;
        final /* synthetic */ T $value;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, T t) {
            super(0);
            this.$key = str;
            this.$value = t;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setStoreAbleArg], algorithm context information key = " + this.$key + ", value = " + this.$value + ", valueClass = " + this.$value.getClass().getSimpleName();
        }
    }

    /* compiled from: AlgoArgumentAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $resultInfoCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Integer num) {
            super(0);
            this.$resultInfoCode = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setTemporaryArg], algorithm execution status information, resultInfoCode = " + this.$resultInfoCode;
        }
    }

    /* compiled from: AlgoArgumentAccessor.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ String $resultInfoMsg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.$resultInfoMsg = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setTemporaryArg], algorithm execution status information, resultInfoMsg = " + this.$resultInfoMsg;
        }
    }

    public yn0(fh1 fh1) {
        Intrinsics.checkNotNullParameter(fh1, "argumentAccessor");
        this.f12620a = fh1;
        Map<String, Object> synchronizedMap = Collections.synchronizedMap(new ArrayMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap, "synchronizedMap(...)");
        this.e = synchronizedMap;
        Map<String, Object> synchronizedMap2 = Collections.synchronizedMap(new ArrayMap());
        Intrinsics.checkNotNullExpressionValue(synchronizedMap2, "synchronizedMap(...)");
        this.f = synchronizedMap2;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    public final int allocate(int i, int i2, int i3) {
        IPluginPipelineAccessor iPluginPipelineAccessor = this.c;
        if (iPluginPipelineAccessor != null) {
            return iPluginPipelineAccessor.allocate(i, i2, i3);
        }
        return -1;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor
    public final <T> T getArg(String str, T t) {
        T t2;
        Intrinsics.checkNotNullParameter(str, "key");
        try {
            Result.Companion companion = Result.Companion;
            Object obj = this.e.get(str);
            Object obj2 = null;
            if (obj == null) {
                obj = null;
            }
            if (obj == null) {
                obj = this.g.get(str);
                if (obj == null) {
                    obj = null;
                }
                if (obj == null) {
                    Object obj3 = this.f.get(str);
                    if (obj3 != null) {
                        obj2 = obj3;
                    }
                    if (obj2 == null) {
                        obj = this.f12620a.a(str);
                        if (obj == null) {
                            obj = t;
                        }
                    } else {
                        obj = obj2;
                    }
                }
            }
            t2 = (T) Result.m99constructorimpl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            t2 = (T) Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(t2);
        if (r3 != null) {
            f96.a(kg8.f6299a, "AlgoArgumentAccessor", new a(r3));
        }
        return Result.m105isFailureimpl(t2) ? t : t2;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFrameMetaAccessor
    public final Map<String, Object> getMeta(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        IPluginFrameMetaAccessor iPluginFrameMetaAccessor = this.b;
        if (iPluginFrameMetaAccessor != null) {
            return iPluginFrameMetaAccessor.getMeta(str);
        }
        return null;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor
    public final Map<String, Object> getMetadata(String str, FileMetadataType fileMetadataType) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(fileMetadataType, "fileMetadataType");
        IPluginFileMetadataAccessor iPluginFileMetadataAccessor = this.d;
        if (iPluginFileMetadataAccessor != null) {
            return iPluginFileMetadataAccessor.getMetadata(str, fileMetadataType);
        }
        return null;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor
    public final byte[] getMetadataBytes(String str, FileMetadataType fileMetadataType) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(fileMetadataType, "fileMetadataType");
        IPluginFileMetadataAccessor iPluginFileMetadataAccessor = this.d;
        if (iPluginFileMetadataAccessor != null) {
            return iPluginFileMetadataAccessor.getMetadataBytes(str, fileMetadataType);
        }
        return null;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFileMetadataAccessor
    public final Object getMetadataObj(String str, FileMetadataType fileMetadataType) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(fileMetadataType, "fileMetadataType");
        IPluginFileMetadataAccessor iPluginFileMetadataAccessor = this.d;
        if (iPluginFileMetadataAccessor != null) {
            return iPluginFileMetadataAccessor.getMetadataObj(str, fileMetadataType);
        }
        return null;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    public final void reuse(int i) {
        IPluginPipelineAccessor iPluginPipelineAccessor = this.c;
        if (iPluginPipelineAccessor != null) {
            iPluginPipelineAccessor.reuse(i);
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor
    public final <T> void setImmediateArg(String str, T t) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(t, "value");
        this.f.put(str, t);
        ArrayList arrayList = new ArrayList();
        Set set = (Set) this.f12620a.d().get(str);
        if (set == null) {
            set = SetsKt.emptySet();
        }
        arrayList.addAll(set);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d4a.a) it.next()).a(t, str);
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor
    public final <T> void setStoreAbleArg(String str, T t) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(t, "value");
        if (bi8.t()) {
            f96.a(kg8.f6299a, "AlgoArgumentAccessor", new b(str, t));
        }
        synchronized (this.g) {
            this.g.put(str, t);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor
    public final <T> void setTemporaryArg(String str, T t) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(t, "value");
        if (bi8.t()) {
            String str2 = null;
            if (Intrinsics.areEqual(Constants.GLOBAL_KEY_RESULT_CODE, str)) {
                if (t instanceof Integer) {
                    num = (Integer) t;
                } else {
                    num = null;
                }
                f96.f(kg8.f6299a, "AlgoArgumentAccessor", new c(num));
            }
            if (Intrinsics.areEqual(Constants.GLOBAL_KEY_RESULT_MSG, str)) {
                if (t instanceof String) {
                    str2 = (String) t;
                }
                f96.f(kg8.f6299a, "AlgoArgumentAccessor", new d(str2));
            }
        }
        this.e.put(str, t);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    public final Bitmap toBitmap(int i) {
        IPluginPipelineAccessor iPluginPipelineAccessor = this.c;
        Intrinsics.checkNotNull(iPluginPipelineAccessor);
        Bitmap bitmap = iPluginPipelineAccessor.toBitmap(i);
        Intrinsics.checkNotNullExpressionValue(bitmap, "toBitmap(...)");
        return bitmap;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    public final int toTexture(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        IPluginPipelineAccessor iPluginPipelineAccessor = this.c;
        if (iPluginPipelineAccessor != null) {
            return iPluginPipelineAccessor.toTexture(bitmap);
        }
        return -1;
    }

    public final void w() {
        synchronized (this.g) {
            this.g.clear();
            Unit unit = Unit.INSTANCE;
        }
        this.e.clear();
        this.f.clear();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    public final Bitmap allocate(int i, int i2, Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        IPluginPipelineAccessor iPluginPipelineAccessor = this.c;
        Intrinsics.checkNotNull(iPluginPipelineAccessor);
        Bitmap allocate = iPluginPipelineAccessor.allocate(i, i2, config);
        Intrinsics.checkNotNullExpressionValue(allocate, "allocate(...)");
        return allocate;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginPipelineAccessor
    public final void reuse(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        IPluginPipelineAccessor iPluginPipelineAccessor = this.c;
        if (iPluginPipelineAccessor != null) {
            iPluginPipelineAccessor.reuse(bitmap);
        }
    }
}
