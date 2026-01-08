package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ComplexSetModel.kt */
@SourceDebugExtension({"SMAP\nComplexSetModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComplexSetModel.kt\ncom/oplus/gallery/framework/abilities/data/model/ComplexSetModel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,280:1\n13309#2,2:281\n13309#2,2:283\n13374#2,3:285\n13309#2,2:288\n13309#2,2:290\n13309#2,2:292\n13309#2,2:294\n13309#2,2:296\n*S KotlinDebug\n*F\n+ 1 ComplexSetModel.kt\ncom/oplus/gallery/framework/abilities/data/model/ComplexSetModel\n*L\n115#1:281,2\n130#1:283,2\n208#1:285,3\n245#1:288,2\n252#1:290,2\n263#1:292,2\n269#1:294,2\n276#1:296,2\n*E\n"})
/* loaded from: classes9.dex */
public final class mn4 extends vi0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f7241a;
    public final boolean b;
    public final y41 c;
    public final vi0[] d;
    public final long[] e;
    public Job f;
    public int g;
    public long h;

    public /* synthetic */ mn4(String str, boolean z, a[] aVarArr) {
        this(str, "", false, z, aVarArr);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void clearDirty() {
        super.clearDirty();
        for (vi0 vi0 : this.d) {
            vi0.clearDirty();
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final List<fue> getAllPath() {
        ArrayList arrayList = new ArrayList();
        for (vi0 vi0 : this.d) {
            arrayList.addAll(vi0.getAllPath());
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final int getCount() {
        if (!this.b) {
            int i = 0;
            for (vi0 vi0 : this.d) {
                i += vi0.getCount();
            }
            this.g = i;
        }
        return this.g;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final List<wmc> getItems(int i, int i2) {
        int count = getCount();
        if (count <= 0) {
            return CollectionsKt.emptyList();
        }
        int i3 = count - 1;
        int intValue = ((Number) tgc.f(Integer.valueOf(i), 0, Integer.valueOf(i3))).intValue();
        int intValue2 = ((Number) tgc.f(Integer.valueOf((i + i2) - 1), 0, Integer.valueOf(i3))).intValue();
        ArrayList arrayList = new ArrayList();
        vi0[] vi0Arr = this.d;
        int i4 = 0;
        for (vi0 vi0 : vi0Arr) {
            int count2 = vi0.getCount();
            if (count2 == -1) {
                vi0.reload();
                count2 = vi0.getCount();
            }
            int intValue3 = ((Number) tgc.g(Integer.valueOf(intValue - i4), 0)).intValue();
            int intValue4 = ((Number) tgc.g(Integer.valueOf(intValue2 - i4), 0)).intValue() - intValue3;
            if (intValue4 >= 0 && count2 > 0 && arrayList.size() < i2) {
                int intValue5 = ((Number) tgc.s(Integer.valueOf(intValue4 + 1), Integer.valueOf(count2 - intValue3))).intValue();
                if (intValue3 >= 0 && intValue3 < count2 && intValue5 > 0) {
                    arrayList.addAll(vi0.getItems(intValue3, intValue5));
                }
                i4 += count2;
            } else if (arrayList.size() >= i2) {
                break;
            }
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final String getName() {
        return this.f7241a;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final boolean isLoading() {
        for (vi0 vi0 : this.d) {
            if (vi0.isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void registerContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.registerContentChangedListener(o9e);
        for (vi0 vi0 : this.d) {
            vi0.registerContentChangedListener(o9e);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final long reload() {
        long j;
        boolean z;
        if (this.b) {
            if (this.f != null) {
                kg8.A("ComplexModel", "[asynchronousReload] asynchronous reload for ComplexModel('" + this.f7241a + "') is running, ignore this request");
            } else {
                this.f = BuildersKt__Builders_commonKt.launch$default(this.c, Dispatchers.getIO(), null, new ln4(this, null), 2, null);
            }
            return this.h;
        }
        vi0[] vi0Arr = this.d;
        int length = vi0Arr.length;
        int i = 0;
        boolean z2 = false;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            long reload = vi0Arr[i].reload();
            long[] jArr = this.e;
            if (jArr[i2] != reload) {
                z = true;
            } else {
                z = false;
            }
            z2 |= z;
            jArr[i2] = reload;
            i++;
            i2 = i3;
        }
        if (z2) {
            j = MediaObject.k();
        } else {
            j = this.h;
        }
        this.h = j;
        return j;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void setPositiveOrder(boolean z) {
        super.setPositiveOrder(z);
        for (vi0 vi0 : this.d) {
            vi0.setPositiveOrder(z);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("(modelSet=");
        String arrays = Arrays.toString(this.d);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        sb.append(')');
        return sb.toString();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void unregisterContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.unregisterContentChangedListener(o9e);
        for (vi0 vi0 : this.d) {
            vi0.unregisterContentChangedListener(o9e);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mn4(String str, String str2, boolean z, boolean z2, a<? extends MediaObject>... aVarArr) {
        super(str2, z2);
        vi0 vi0;
        Intrinsics.checkNotNullParameter(str, "modelName");
        Intrinsics.checkNotNullParameter(str2, "modelType");
        Intrinsics.checkNotNullParameter(aVarArr, "models");
        this.f7241a = str;
        this.b = z;
        this.c = y41.f12395a;
        int length = aVarArr.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = -1;
        }
        this.e = jArr;
        int length2 = aVarArr.length;
        vi0[] vi0Arr = new vi0[length2];
        for (int i2 = 0; i2 < length2; i2++) {
            a<? extends MediaObject> aVar = aVarArr[i2];
            if (aVar instanceof dh0) {
                dh0 dh0 = (dh0) aVar;
                Intrinsics.checkNotNullParameter(this, "<this>");
                Intrinsics.checkNotNullParameter(dh0, RequestData.TYPE_MODEL);
                vi0 = new hrk(dh0, new grk(dh0));
            } else if (aVar instanceof vi0) {
                vi0 = (vi0) aVar;
            } else {
                throw new IllegalArgumentException("Models should be subclass of AlbumModel or AlbumSetModel");
            }
            vi0Arr[i2] = vi0;
        }
        this.d = vi0Arr;
    }
}
