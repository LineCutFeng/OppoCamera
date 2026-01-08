package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkEditableState;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PrivacyWatermarkAbility.kt */
@SourceDebugExtension({"SMAP\nPrivacyWatermarkAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyWatermarkAbility.kt\ncom/oplus/gallery/framework/abilities/watermark/PrivacyWatermarkAbility\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,255:1\n1549#2:256\n1620#2,3:257\n215#3,2:260\n*S KotlinDebug\n*F\n+ 1 PrivacyWatermarkAbility.kt\ncom/oplus/gallery/framework/abilities/watermark/PrivacyWatermarkAbility\n*L\n203#1:256\n203#1:257,3\n212#1:260,2\n*E\n"})
/* loaded from: classes9.dex */
public final class u3i implements cja {

    /* compiled from: PrivacyWatermarkAbility.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getPrivacyWatermarkEditableState] masked path :" + que.b.a(this.$mediaItem.w()) + " is editable state because it's in cardCase album.";
        }
    }

    /* compiled from: PrivacyWatermarkAbility.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getPrivacyWatermarkEditableState] masked path :" + que.b.a(this.$mediaItem.w()) + " is editable state because its' format is FORMAT_CREDENTIAL";
        }
    }

    /* compiled from: PrivacyWatermarkAbility.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getPrivacyWatermarkEditableState] masked path :" + que.b.a(this.$mediaItem.w()) + " is uneditable state because it's scanned and its' format is not FORMAT_CREDENTIAL";
        }
    }

    /* compiled from: PrivacyWatermarkAbility.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getPrivacyWatermarkEditableState] masked path :" + que.b.a(this.$mediaItem.w()) + " is unknown state.";
        }
    }

    @Override // com.oplus.aiunit.vision.cja
    public final PrivacyWatermarkEditableState G8(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        if (c(qlc)) {
            kg8.i("PrivacyWatermarkAbility", new a(qlc), 2);
            return PrivacyWatermarkEditableState.EDITABLE;
        } else if (qlc.O(16777216) == 16777216) {
            kg8.i("PrivacyWatermarkAbility", new b(qlc), 2);
            return PrivacyWatermarkEditableState.EDITABLE;
        } else if (qlc.V(16777216L)) {
            kg8.i("PrivacyWatermarkAbility", new c(qlc), 2);
            return PrivacyWatermarkEditableState.UNEDITABLE;
        } else {
            kg8.i("PrivacyWatermarkAbility", new d(qlc), 2);
            return PrivacyWatermarkEditableState.UNKNOWN;
        }
    }

    @Override // com.oplus.aiunit.vision.cja
    @WorkerThread
    public final synchronized PrivacyWatermarkEditableState X7(qlc qlc, HashSet hashSet) {
        ArrayList arrayList;
        PrivacyWatermarkEditableState privacyWatermarkEditableState;
        PrivacyWatermarkEditableState privacyWatermarkEditableState2;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(hashSet, "cardCaseSceneIdSet");
        if (hashSet.isEmpty()) {
            return PrivacyWatermarkEditableState.UNKNOWN;
        }
        String w = qlc.w();
        Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
        ArrayList m = cjj.m(w);
        if (m != null) {
            kg8.i("PrivacyWatermarkAbility", new s3i(m), 2);
            if (!CollectionsKt.intersect(m, hashSet).isEmpty()) {
                m(qlc, true);
                privacyWatermarkEditableState2 = PrivacyWatermarkEditableState.EDITABLE;
            } else {
                m(qlc, false);
                privacyWatermarkEditableState2 = PrivacyWatermarkEditableState.UNEDITABLE;
            }
            return privacyWatermarkEditableState2;
        }
        String w2 = qlc.w();
        Intrinsics.checkNotNullExpressionValue(w2, "getFilePath(...)");
        qwb o = fwb.o(w2);
        if (o != null) {
            arrayList = e01.i().t(o, true);
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            kg8.i("PrivacyWatermarkAbility", new t3i(arrayList), 2);
            if (!CollectionsKt.intersect(arrayList, hashSet).isEmpty()) {
                m(qlc, true);
                privacyWatermarkEditableState = PrivacyWatermarkEditableState.EDITABLE;
            } else {
                m(qlc, false);
                privacyWatermarkEditableState = PrivacyWatermarkEditableState.UNEDITABLE;
            }
            return privacyWatermarkEditableState;
        }
        return PrivacyWatermarkEditableState.UNKNOWN;
    }

    @WorkerThread
    public final void a(HashMap hashMap, HashSet hashSet) {
        long j;
        Intrinsics.checkNotNullParameter(hashMap, "mediaLabelsMap");
        Intrinsics.checkNotNullParameter(hashSet, "cardCaseSceneIdSet");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            qlc qlc = (qlc) entry.getKey();
            ArrayList<sib> arrayList2 = (ArrayList) entry.getValue();
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            for (sib sib : arrayList2) {
                arrayList3.add(Integer.valueOf(sib.q));
            }
            if (!CollectionsKt.intersect(arrayList3, hashSet).isEmpty()) {
                j = qlc.u() | 4;
            } else {
                j = qlc.u() & -5;
            }
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new s7a(j, qlc.M() | 2) { // from class: com.oplus.aiunit.vision.q3i

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ long f8800a;
                public final /* synthetic */ int b;

                {
                    this.f8800a = r1;
                    this.b = r3;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj) {
                    Void r4 = (Void) obj;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("ext_tag_flags", Long.valueOf(this.f8800a));
                    contentValues.put("scan_state", Integer.valueOf(this.b));
                    return contentValues;
                }
            };
            aVar.g = "(_data = ? ) AND ((scan_state & 2) != 2)";
            aVar.h = new String[]{qlc.w()};
            h6n h6n = new h6n(aVar);
            Intrinsics.checkNotNull(h6n);
            arrayList.add(h6n);
        }
        nz1.a aVar2 = new nz1.a();
        aVar2.f6623a = 0;
        aVar2.b(arrayList);
        new nz1(aVar2).a();
    }

    public final boolean c(qlc qlc) {
        boolean z;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (!hh2.e(context)) {
            return false;
        }
        qlc B = vlc.B(qlc);
        if (B != null) {
            z = eg2.c().contains(Integer.valueOf(B.r));
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final void k(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        m(qlc, false);
    }

    @WorkerThread
    public final synchronized void m(qlc qlc, boolean z) {
        long j;
        kg8.i("PrivacyWatermarkAbility", new v3i(qlc, true, z), 2);
        if (z) {
            j = qlc.u() | 4;
        } else {
            j = qlc.u() & -5;
        }
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new s7a(j, qlc.M() | 2) { // from class: com.oplus.aiunit.vision.r3i

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ long f9263a;
            public final /* synthetic */ int b;

            {
                this.f9263a = r1;
                this.b = r3;
            }

            @Override // com.oplus.aiunit.vision.s7a
            public final Object convert(Object obj) {
                Void r4 = (Void) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("ext_tag_flags", Long.valueOf(this.f9263a));
                contentValues.put("scan_state", Integer.valueOf(this.b));
                return contentValues;
            }
        };
        aVar.g = "_data = ?";
        aVar.h = new String[]{qlc.w()};
        new h6n(aVar).a();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
