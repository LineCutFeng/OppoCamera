package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.editingvvm.beauty.ipu.FaceBeautyBean;
import com.oplus.gallery.photoeditor.editingvvm.beauty.ipu.FaceBeautyBeanKt;
import com.oplus.gallery.photoeditor.track.EditErrorCode;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiIDPhotoIpuBeautySheet.kt */
@SourceDebugExtension({"SMAP\nAiIDPhotoIpuBeautySheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiIDPhotoIpuBeautySheet.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/beauty/AiIDPhotoIpuBeautySheet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,252:1\n1#2:253\n766#3:254\n857#3,2:255\n1864#3,3:257\n*S KotlinDebug\n*F\n+ 1 AiIDPhotoIpuBeautySheet.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/beauty/AiIDPhotoIpuBeautySheet\n*L\n71#1:254\n71#1:255,2\n72#1:257,3\n*E\n"})
/* loaded from: classes10.dex */
public final class z40 extends hp {
    public final ArrayList<sl6> x = new ArrayList<>();

    /* compiled from: AiIDPhotoIpuBeautySheet.kt */
    /* loaded from: classes10.dex */
    public static final class a implements re8.a<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final z40 f12835a;

        public a(z40 z40) {
            Intrinsics.checkNotNullParameter(z40, "mSheet");
            this.f12835a = z40;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean a(re8.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "jc");
            return true;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final Object b(re8.c cVar) {
            p40 b0;
            s9b s9b;
            Intrinsics.checkNotNullParameter(cVar, "jc");
            if (!(cVar.b || (b0 = this.f12835a.b0()) == null || (s9b = b0.f) == null)) {
                s9b.f();
            }
            return null;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean onRelease() {
            return false;
        }
    }

    public z40() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.hp, com.oplus.aiunit.vision.ljk
    public final void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        List<FaceBeautyBean> list;
        int i;
        z40 z40 = this;
        Intrinsics.checkNotNullParameter(q8h, "pictureContext");
        Intrinsics.checkNotNullParameter(photoEditorView, "photoView");
        Intrinsics.checkNotNullParameter(zd6, "editorBase");
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        super.A(q8h, photoEditorView, zd6, vn6);
        p40 b0 = b0();
        if (b0 != null && (list = b0.h) != null) {
            zd6 zd62 = z40.e;
            if (zd62 instanceof zb6) {
                pe6 pe6 = zd62.h;
                if (pe6 instanceof cc6) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    HashMap hashMap = new HashMap();
                    List<FaceBeautyBean> list2 = list;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (!((FaceBeautyBean) obj).isSingleItem()) {
                            arrayList.add(obj);
                        }
                    }
                    int size = arrayList.size();
                    Iterator<T> it = list2.iterator();
                    int i2 = 0;
                    while (true) {
                        boolean hasNext = it.hasNext();
                        ArrayList<sl6> arrayList2 = z40.x;
                        if (hasNext) {
                            Object next = it.next();
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            FaceBeautyBean faceBeautyBean = (FaceBeautyBean) next;
                            linkedHashMap.put(Integer.valueOf(FaceBeautyBeanKt.getViewId(faceBeautyBean)), gq1.a(faceBeautyBean, i2));
                            Context t = t();
                            Intrinsics.checkNotNullExpressionValue(t, "getContext(...)");
                            sl6 A = gq1.A(faceBeautyBean, t);
                            if (A != null) {
                                arrayList2.add(A);
                            }
                            if (arrayList2.isEmpty()) {
                                kim.g(R$string.picture3d_editor_text_beauty_can_not_use_for_the_moment);
                                int i4 = R$id.strategy_ai_id_photo_beauty;
                                int ordinal = EditExceptionType.CAMERA_EXCEPTION.ordinal();
                                int ordinal2 = EditErrorCode.CAMERA_RESOURCE_EXCEPTION.ordinal();
                                qlc.a aVar = qlc.U;
                                Intrinsics.checkNotNull(aVar);
                                sh6.a(ordinal, ordinal2, "getCameraResourceFailed", i4, aVar);
                                z40.e.t();
                                return;
                            }
                            if (!faceBeautyBean.isSingleItem()) {
                                int[] iArr = new int[list.size()];
                                int i5 = 0;
                                for (FaceBeautyBean faceBeautyBean2 : list) {
                                    int i6 = i5 + 1;
                                    Context t2 = t();
                                    Intrinsics.checkNotNullExpressionValue(t2, "getContext(...)");
                                    Integer a2 = new wx2(t2).a(faceBeautyBean2.getDefaultValueName());
                                    if (a2 != null) {
                                        i = a2.intValue();
                                    } else {
                                        Context t3 = t();
                                        Intrinsics.checkNotNullExpressionValue(t3, "getContext(...)");
                                        new wx2(t3);
                                        i = wx2.e(i5 - size, faceBeautyBean2.isSingleItem());
                                    }
                                    iArr[i5] = i;
                                    i5 = i6;
                                }
                                hashMap.put(gq1.a(faceBeautyBean, i2), iArr);
                            }
                            z40 = this;
                            i2 = i3;
                        } else {
                            cc6 cc6 = (cc6) pe6;
                            cc6.getClass();
                            Intrinsics.checkNotNullParameter(arrayList2, "menuItemDataList");
                            ArrayList arrayList3 = cc6.F;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList2);
                            Intrinsics.checkNotNullParameter(linkedHashMap, "configMaps");
                            LinkedHashMap linkedHashMap2 = cc6.B;
                            linkedHashMap2.clear();
                            linkedHashMap2.putAll(linkedHashMap);
                            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                                ((Number) entry.getKey()).intValue();
                                BeautyEntry beautyEntry = (BeautyEntry) entry.getValue();
                                if (beautyEntry != null) {
                                    cc6.R.put(beautyEntry, 0);
                                }
                            }
                            cc6.A = (BeautyEntry) linkedHashMap2.get(Integer.valueOf(((sl6) arrayList3.get(0)).getViewId()));
                            Intrinsics.checkNotNullParameter(hashMap, "presetConfigMap");
                            LinkedHashMap linkedHashMap3 = cc6.D;
                            linkedHashMap3.clear();
                            linkedHashMap3.putAll(hashMap);
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.oplus.aiunit.vision.a4a] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.hp, com.oplus.aiunit.vision.ljk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void F() {
        /*
        // Method dump skipped, instructions count: 238
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z40.F():void");
    }

    @Override // com.oplus.aiunit.vision.m40, com.oplus.aiunit.vision.ljk
    public final void G() {
        super.G();
        this.f.a(new a(this));
    }

    @Override // com.oplus.aiunit.vision.hp, com.oplus.aiunit.vision.ljk
    public final void H(re8.c cVar) {
        s9b s9b;
        Intrinsics.checkNotNullParameter(cVar, "jc");
        p40 b0 = b0();
        if (!(b0 == null || (s9b = b0.f) == null)) {
            s9b.c(null, 0, 0);
        }
        super.H(cVar);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void J() {
        s9b s9b;
        this.p = null;
        p40 b0 = b0();
        if (b0 != null && (s9b = b0.f) != null) {
            s9b.f();
        }
    }

    @Override // com.oplus.aiunit.vision.hp, com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(bVar, "listener");
        p40 b0 = b0();
        if (b0 != null) {
            y40 c0 = c0();
            if (c0 != null) {
                bitmap = c0.h;
            } else {
                bitmap = null;
            }
            b0.k = bitmap;
        }
        return super.L(bVar);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void O() {
        s9b s9b;
        V();
        p40 b0 = b0();
        if (b0 != null && (s9b = b0.f) != null) {
            s9b.j();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void S() {
        U();
        W();
    }

    @Override // com.oplus.aiunit.vision.hp
    public final void g0(BeautyEntry beautyEntry, HashMap hashMap, int i, boolean z) {
        s9b s9b;
        s9b s9b2;
        boolean z2;
        p40 b0 = b0();
        if (b0 != null) {
            s9b = b0.f;
        } else {
            s9b = null;
        }
        if (s9b == null) {
            kg8.o("AiIDPhotoIpuBeautySheet", "doJob, beautyProcessor is NULL!", null);
        } else if (beautyEntry == null) {
            kg8.o("AiIDPhotoIpuBeautySheet", "doJob, entry is NULL!", null);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(hashMap);
            p40 b02 = b0();
            if (b02 != null && (s9b2 = b02.f) != null) {
                if (i == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a50 a50 = new a50(this);
                Intrinsics.checkNotNullParameter(linkedHashMap, "beautyConfigMap");
                s9b2.r = a50;
                s9b2.i(new y9b(s9b2, z2, z, linkedHashMap));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.hp
    public final void h0() {
        s9b s9b;
        p40 b0 = b0();
        if (b0 != null && (s9b = b0.f) != null) {
            s9b.g(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk, com.oplus.aiunit.vision.kae
    public final void k(yyl yyl) {
        super.k(yyl);
    }
}
