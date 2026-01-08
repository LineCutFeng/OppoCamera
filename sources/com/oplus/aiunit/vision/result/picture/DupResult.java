package com.oplus.aiunit.vision.result.picture;

import com.oplus.aiunit.vision.q15;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DupResult.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B;\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\b\u0010\u000f\u001a\u00020\bH\u0016R\u001f\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/DupResult;", "", EventType.EventAssociationExtra.THRESHOLD, "", "featureList", "", "", "dupList", "", "(FLjava/util/List;Ljava/util/List;)V", "getDupList", "()Ljava/util/List;", "getFeatureList", "getThreshold", "()F", "toString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDupResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DupResult.kt\ncom/oplus/aiunit/vision/result/picture/DupResult\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,30:1\n37#2,2:31\n37#2,2:33\n*S KotlinDebug\n*F\n+ 1 DupResult.kt\ncom/oplus/aiunit/vision/result/picture/DupResult\n*L\n27#1:31,2\n28#1:33,2\n*E\n"})
/* loaded from: classes7.dex */
public final class DupResult {

    /* renamed from: a  reason: collision with root package name */
    public final float f9421a;
    public final List<float[]> b;
    public final List<List<String>> c;

    public DupResult() {
        this(0.0f, null, null, 7, null);
    }

    public final List<List<String>> getDupList() {
        return this.c;
    }

    public final List<float[]> getFeatureList() {
        return this.b;
    }

    public final float getThreshold() {
        return this.f9421a;
    }

    public String toString() {
        float[][] fArr;
        StringBuilder sb = new StringBuilder("DupResult[threshold:");
        sb.append(this.f9421a);
        sb.append(", featureList:");
        List<float[]> list = this.b;
        List[] listArr = null;
        if (list != null) {
            fArr = (float[][]) list.toArray(new float[0]);
        } else {
            fArr = null;
        }
        sb.append(Arrays.toString(fArr));
        sb.append(", dupList:");
        List<List<String>> list2 = this.c;
        if (list2 != null) {
            listArr = (List[]) list2.toArray(new List[0]);
        }
        return q15.a(sb, Arrays.toString(listArr), ']');
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends java.util.List<java.lang.String>> */
    /* JADX WARN: Multi-variable type inference failed */
    public DupResult(float f, List<float[]> list, List<? extends List<String>> list2) {
        this.f9421a = f;
        this.b = list;
        this.c = list2;
    }

    public /* synthetic */ DupResult(float f, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2);
    }
}
