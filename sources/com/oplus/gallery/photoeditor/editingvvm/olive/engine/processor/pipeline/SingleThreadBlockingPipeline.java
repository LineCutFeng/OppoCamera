package com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.lui;
import com.oplus.aiunit.vision.nsk;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SingleThreadBlockingPipeline.kt */
@SourceDebugExtension({"SMAP\nSingleThreadBlockingPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleThreadBlockingPipeline.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/pipeline/SingleThreadBlockingPipeline\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,277:1\n1855#2,2:278\n*S KotlinDebug\n*F\n+ 1 SingleThreadBlockingPipeline.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/pipeline/SingleThreadBlockingPipeline\n*L\n259#1:278,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SingleThreadBlockingPipeline {
    public final boolean b;
    public lui d;
    public final Lazy h;

    /* renamed from: a  reason: collision with root package name */
    public b f14872a = null;
    public final Lazy c = LazyKt.lazy(g.INSTANCE);
    public PipelineState e = PipelineState.IDLE;
    public final Lazy f = LazyKt.lazy(new i(this));
    public final ArrayList g = new ArrayList();
    public final Lazy i = LazyKt.lazy(h.INSTANCE);
    public final Lazy j = LazyKt.lazy(f.INSTANCE);

    /* compiled from: SingleThreadBlockingPipeline.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/pipeline/SingleThreadBlockingPipeline$PipelineState;", "", "(Ljava/lang/String;I)V", "IDLE", "WORKING", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class PipelineState extends Enum<PipelineState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PipelineState[] $VALUES;
        public static final PipelineState IDLE = new PipelineState("IDLE", 0);
        public static final PipelineState WORKING = new PipelineState("WORKING", 1);

        private static final /* synthetic */ PipelineState[] $values() {
            return new PipelineState[]{IDLE, WORKING};
        }

        static {
            PipelineState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PipelineState(String str, int i) {
        }

        public static EnumEntries<PipelineState> getEntries() {
            return $ENTRIES;
        }

        public static PipelineState valueOf(String str) {
            return (PipelineState) Enum.valueOf(PipelineState.class, str);
        }

        public static PipelineState[] values() {
            return (PipelineState[]) $VALUES.clone();
        }
    }

    /* compiled from: SingleThreadBlockingPipeline.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f14873a;
        public Bitmap b;
        public UHdrMetadataPack c;
        public int d;

        public a() {
            this(0);
        }

        public final int a() {
            return this.d;
        }

        public final void b(Bitmap bitmap) {
            this.f14873a = bitmap;
        }

        public final void c(Bitmap bitmap) {
            this.b = bitmap;
        }

        public final void d(int i) {
            this.d = i;
        }

        public final void e(UHdrMetadataPack uHdrMetadataPack) {
            this.c = uHdrMetadataPack;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f14873a, aVar.f14873a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            Bitmap bitmap = this.f14873a;
            int i3 = 0;
            if (bitmap == null) {
                i = 0;
            } else {
                i = bitmap.hashCode();
            }
            int i4 = i * 31;
            Bitmap bitmap2 = this.b;
            if (bitmap2 == null) {
                i2 = 0;
            } else {
                i2 = bitmap2.hashCode();
            }
            int i5 = (i4 + i2) * 31;
            UHdrMetadataPack uHdrMetadataPack = this.c;
            if (uHdrMetadataPack != null) {
                i3 = uHdrMetadataPack.hashCode();
            }
            return Integer.hashCode(this.d) + ((i5 + i3) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PipelineData(contentBitmap=");
            sb.append(this.f14873a);
            sb.append(", gainmap=");
            sb.append(this.b);
            sb.append(", uHdrMetadataPack=");
            sb.append(this.c);
            sb.append(", progress=");
            return kj1.a(sb, this.d, ')');
        }

        public a(int i) {
            this.f14873a = null;
            this.b = null;
            this.c = null;
            this.d = 0;
        }
    }

    /* compiled from: SingleThreadBlockingPipeline.kt */
    /* loaded from: classes10.dex */
    public interface b {
        void b(PipelineState pipelineState, PipelineState pipelineState2);
    }

    public SingleThreadBlockingPipeline(Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(uri, RequestParamConstant.PARAM_KEY_IMAGE_URI);
        this.b = z;
        this.h = LazyKt.lazy(new e(uri, this));
    }

    public final void a() {
        ArrayList arrayList = this.g;
        arrayList.clear();
        arrayList.add((a) this.h.getValue());
        if (((Boolean) this.f.getValue()).booleanValue()) {
            arrayList.add((d) this.i.getValue());
        } else if (this.b && com.oplus.gallery.foundation.hdrtransform.a.b()) {
            arrayList.add((b) this.j.getValue());
        }
    }

    public final void b(lui lui) {
        if (!Intrinsics.areEqual(lui, this.d)) {
            this.d = lui;
            PipelineState pipelineState = PipelineState.WORKING;
            PipelineState pipelineState2 = this.e;
            if (pipelineState != pipelineState2) {
                this.e = pipelineState;
                b bVar = this.f14872a;
                if (bVar != null) {
                    bVar.b(pipelineState2, pipelineState);
                }
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            j jVar = new j(this);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.d(Dispatchers.INSTANCE), null, new nsk(null, new k(this, lui, objectRef), jVar, null), 2, null);
        }
    }
}
