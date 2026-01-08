package com.oplus.aiunit.vision;

import android.content.ContentValues;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumGroupSortMediaObject.kt */
@SourceDebugExtension({"SMAP\nAlbumGroupSortMediaObject.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumGroupSortMediaObject.kt\ncom/oplus/gallery/business_lib/model/data/base/set/AlbumGroupSortMediaObject\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1549#2:145\n1620#2,3:146\n1603#2,9:149\n1855#2:158\n1856#2:160\n1612#2:161\n1864#2,3:162\n1#3:159\n1#3:165\n*S KotlinDebug\n*F\n+ 1 AlbumGroupSortMediaObject.kt\ncom/oplus/gallery/business_lib/model/data/base/set/AlbumGroupSortMediaObject\n*L\n61#1:145\n61#1:146,3\n66#1:149,9\n66#1:158\n66#1:160\n66#1:161\n75#1:162,3\n66#1:159\n*E\n"})
/* loaded from: classes8.dex */
public final class gg0 extends MediaObject implements x2a {
    public ArrayList<kg0> e = new ArrayList<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gg0(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.x2a
    @WorkerThread
    public final ArrayList<kg0> a() {
        l();
        ArrayList<kg0> arrayList = this.e;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        for (kg0 kg0 : arrayList) {
            arrayList2.add(kg0.b());
        }
        return new ArrayList<>(arrayList2);
    }

    @Override // com.oplus.aiunit.vision.x2a
    @WorkerThread
    public final boolean b(ArrayList arrayList) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(arrayList, "groupInfo");
        Ref.IntRef intRef = new Ref.IntRef();
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            kg0 kg0 = (kg0) obj2;
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 4;
            aVar.b = 6;
            aVar.g = "group_id = ?";
            aVar.e.put("no-notify", "1");
            aVar.h = new String[]{String.valueOf(kg0.f6292a.f2347a)};
            aVar.f = new s7a(i, kg0) { // from class: com.oplus.aiunit.vision.eg0

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f3670a;
                public final /* synthetic */ kg0 b;

                {
                    this.f3670a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj3) {
                    Void r3 = (Void) obj3;
                    kg0 kg02 = this.b;
                    Intrinsics.checkNotNullParameter(kg02, "$entry");
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("group_sort", Integer.valueOf(this.f3670a));
                    contentValues.put("group_display", Integer.valueOf(kg02.f6292a.d));
                    return contentValues;
                }
            };
            h6n h6n = new h6n(aVar);
            Intrinsics.checkNotNull(h6n);
            arrayList2.add(h6n);
            i = i2;
        }
        try {
            Result.Companion companion = Result.Companion;
            nz1.a aVar2 = new nz1.a();
            aVar2.f6623a = 4;
            aVar2.b(arrayList2);
            oz1[] a2 = new nz1(aVar2).a();
            if (a2 != null) {
                Intrinsics.checkNotNull(a2);
                intRef.element = a2.length;
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.l("AlbumGroupSortMediaObject", 3, "updateData error ", r1);
        }
        kg8.c("AlbumGroupSortMediaObject", 3, new fg0(intRef));
        if (intRef.element > 0) {
            z = true;
        }
        if (z) {
            this.e.clear();
            this.e.addAll(arrayList);
            u7n.b(null, 6, 4);
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.x2a
    public final List d() {
        kg0 kg0;
        l();
        ArrayList<kg0> arrayList = this.e;
        ArrayList arrayList2 = new ArrayList();
        for (kg0 kg02 : arrayList) {
            if (kg02.f6292a.d == 1) {
                kg0 = kg02.b();
            } else {
                kg0 = null;
            }
            if (kg0 != null) {
                arrayList2.add(kg0);
            }
        }
        return arrayList2;
    }

    @Override // com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final boolean i() {
        return false;
    }

    @WorkerThread
    public final void l() {
        if (this.e.isEmpty()) {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.b = 6;
            aVar.k = "group_sort";
            aVar.m = new wf0();
            this.e = (ArrayList) loi.a(aVar, "exec(...)");
        }
    }
}
