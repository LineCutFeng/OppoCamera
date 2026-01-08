package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.HttpUrl;

/* compiled from: DmpQuery.kt */
/* loaded from: classes9.dex */
public final class wn5 extends Lambda implements Function0<String> {
    final /* synthetic */ int $bucketNameIndex;
    final /* synthetic */ int $dataIndex;
    final /* synthetic */ int $latitudeIndex;
    final /* synthetic */ int $longitudeIndex;
    final /* synthetic */ Object[] $objects;
    final /* synthetic */ zn5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wn5(zn5 zn5, Object[] objArr, int i, int i2, int i3, int i4) {
        super(0);
        this.this$0 = zn5;
        this.$objects = objArr;
        this.$dataIndex = i;
        this.$latitudeIndex = i2;
        this.$longitudeIndex = i3;
        this.$bucketNameIndex = i4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String str;
        StringBuilder sb = new StringBuilder("querySearchInfoForDmp, objects: ");
        zn5 zn5 = this.this$0;
        Object[] objArr = this.$objects;
        int i = this.$dataIndex;
        int i2 = this.$latitudeIndex;
        int i3 = this.$longitudeIndex;
        int i4 = this.$bucketNameIndex;
        zn5.getClass();
        if (objArr == null) {
            str = "null";
        } else {
            int length = objArr.length - 1;
            if (length == -1) {
                str = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
            } else {
                StringBuilder sb2 = new StringBuilder("[");
                int i5 = 0;
                while (true) {
                    if (!(i5 == i || i5 == i2 || i5 == i3 || i5 == i4)) {
                        sb2.append(objArr[i5]);
                        if (i5 == length) {
                            break;
                        }
                        sb2.append(", ");
                    }
                    i5++;
                }
                str = uyj.a(sb2, "]", "toString(...)");
            }
        }
        sb.append(str);
        return sb.toString();
    }
}
