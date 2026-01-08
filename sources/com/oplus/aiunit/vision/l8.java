package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Size;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.bean.AIBestTakeState;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.tbluniformeditor.plugins.aibesttake.constvalue.Const;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIBestTakeVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeVM$replaceFace$1", f = "AIBestTakeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAIBestTakeVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$replaceFace$1\n+ 2 MapExt.kt\ncom/oplus/gallery/foundation/util/ext/MapExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2043:1\n68#2,6:2044\n288#3,2:2050\n*S KotlinDebug\n*F\n+ 1 AIBestTakeVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeVM$replaceFace$1\n*L\n1574#1:2044,6\n1586#1:2050,2\n*E\n"})
/* loaded from: classes10.dex */
public final class l8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ gn7 $faceContent;
    int label;
    final /* synthetic */ u6 this$0;

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ gn7 $faceContent;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gn7 gn7) {
            super(0);
            this.$faceContent = gn7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "replaceFace  faceContent.mainID:" + this.$faceContent.f4667a + " , faceId:" + this.$faceContent.b;
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "replaceFace  select main face.";
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $targetCvFaceInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(y15 y15) {
            super(0);
            this.$targetCvFaceInfo = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return tmc.a(new StringBuilder("replaceFace  select ["), this.$targetCvFaceInfo.f12357a, "] face.");
        }
    }

    /* compiled from: AIBestTakeVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ y15 $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(y15 y15) {
            super(0);
            this.$it = y15;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("replaceFace  fail. Get [");
            cwc<Bitmap> cwc = p1.f8306a;
            sb.append(p1.a(this.$it));
            sb.append("] OptimizedBitmap is null.");
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l8(u6 u6Var, gn7 gn7, Continuation<? super l8> continuation) {
        super(2, continuation);
        this.this$0 = u6Var;
        this.$faceContent = gn7;
    }

    private static final void invokeSuspend$replaceFaceContent(u6 u6Var, gn7 gn7, y15 y15, y15 y152) {
        y15 y153;
        ArrayList arrayList;
        int i;
        boolean z;
        u6Var.getClass();
        if (y152 == null || y15 == null) {
            y153 = null;
        } else {
            y153 = new y15();
            y153.f12357a = y152.f12357a;
            y153.d = y152.d;
            y153.F = y152.F;
            y153.G = y152.G;
            Rect t = u6.t(y152, y15.b);
            Intrinsics.checkNotNullParameter(t, "<set-?>");
            y153.b = t;
            y153.i = y15.i;
            y153.g = y15.g;
            y153.h = y15.h;
        }
        if (y153 != null) {
            Bitmap e = p1.e(y153);
            if (e == null) {
                e = p1.f(y153);
            }
            if (e != null) {
                List listOf = CollectionsKt.listOf(y153);
                l4 l4Var = new l4();
                l4Var.o(u6.r(listOf), "key_group_face_id");
                l4Var.o(Boolean.TRUE, "should_cached_for_user");
                Size size = u6Var.s;
                if (size != null) {
                    l4Var.o(Integer.valueOf(size.getWidth()), Const.PARAM_KEY_ORIGIN_IMAGE_WIDTH);
                    l4Var.o(Integer.valueOf(size.getHeight()), Const.PARAM_KEY_ORIGIN_IMAGE_HEIGHT);
                }
                Intrinsics.checkNotNullParameter(listOf, "list");
                ArrayList arrayList2 = l4Var.i;
                arrayList2.clear();
                arrayList2.addAll(listOf);
                l4Var.j.clear();
                s96.g(u6Var, l4Var, OperatingType.RECORD_AND_EFFECT, true, null, 8);
                m6 m6Var = n6.f7447a;
                Intrinsics.checkNotNullParameter(listOf, "bestTakeFaceList");
                Iterator it = listOf.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    arrayList = n6.b;
                    i = 1;
                    if (!hasNext) {
                        break;
                    }
                    y15 y154 = (y15) it.next();
                    if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (((y15) it2.next()).f12357a == y154.f12357a) {
                                z = true;
                                continue;
                            } else {
                                z = false;
                                continue;
                            }
                            if (z) {
                                break;
                            }
                        }
                    }
                    i = 0;
                    if (i == 0) {
                        arrayList.add(y154);
                    }
                }
                int size2 = arrayList.size();
                m6 m6Var2 = n6.f7447a;
                m6Var2.f = size2;
                int i2 = m6Var2.g;
                if (i2 == 0 || i2 == 2) {
                    i = 2;
                }
                m6Var2.g = i;
                k8i<gn7> k8i = u6Var.i;
                if (k8i != null) {
                    k8i.a(gn7);
                    return;
                }
                return;
            }
            kg8.H("AIBestTakeVM", 3, new d(y153));
            u6Var.x(AIBestTakeState.OPTIMIZING_FAIL);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l8(this.this$0, this.$faceContent, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Map.Entry<y15, ? extends List<? extends y15>> entry;
        boolean z;
        boolean z2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.c("AIBestTakeVM", 3, new a(this.$faceContent));
            Map<y15, ? extends List<? extends y15>> map = this.this$0.p;
            gn7 gn7 = this.$faceContent;
            Iterator<Map.Entry<y15, ? extends List<? extends y15>>> it = map.entrySet().iterator();
            while (true) {
                obj2 = null;
                if (!it.hasNext()) {
                    entry = null;
                    break;
                }
                entry = it.next();
                if (entry.getKey().f12357a == gn7.f4667a) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (z2) {
                    break;
                }
            }
            if (entry != null) {
                gn7 gn72 = this.$faceContent;
                u6 u6Var = this.this$0;
                y15 key = entry.getKey();
                long j = gn72.f4667a;
                long j2 = gn72.b;
                if (j == j2) {
                    kg8.c("AIBestTakeVM", 3, b.INSTANCE);
                    invokeSuspend$replaceFaceContent(u6Var, gn72, key, key);
                } else {
                    Iterator it2 = ((Iterable) entry.getValue()).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (((y15) next).f12357a == j2) {
                            z = true;
                            continue;
                        } else {
                            z = false;
                            continue;
                        }
                        if (z) {
                            obj2 = next;
                            break;
                        }
                    }
                    y15 y15 = (y15) obj2;
                    if (y15 != null) {
                        kg8.c("AIBestTakeVM", 3, new c(y15));
                        invokeSuspend$replaceFaceContent(u6Var, gn72, key, y15);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((l8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
