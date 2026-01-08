package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.eraser.client.PasserbyRecognitionClient;
import com.oplus.aiunit.eraser.data.PasserbyRecognitionResult;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PasserbyDetectClient.kt */
@SourceDebugExtension({"SMAP\nPasserbyDetectClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasserbyDetectClient.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/PasserbyDetectClient\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,97:1\n13738#2,14:98\n11185#2:112\n11305#2,4:113\n*S KotlinDebug\n*F\n+ 1 PasserbyDetectClient.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/PasserbyDetectClient\n*L\n78#1:98,14\n80#1:112\n80#1:113,4\n*E\n"})
/* loaded from: classes10.dex */
public final class ste {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10071a;
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: PasserbyDetectClient.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<PasserbyRecognitionClient> {
        final /* synthetic */ ste this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ste ste) {
            super(0);
            this.this$0 = ste;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PasserbyRecognitionClient invoke() {
            return new PasserbyRecognitionClient(this.this$0.f10071a);
        }
    }

    public ste(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10071a = context;
    }

    public static sqj a(PasserbyRecognitionResult passerbyRecognitionResult) {
        Bitmap bitmap;
        int[] passerById;
        int[] passerByInfo;
        boolean z;
        boolean z2;
        String str;
        if (passerbyRecognitionResult == null || (bitmap = passerbyRecognitionResult.getBitmap()) == null || (passerById = passerbyRecognitionResult.getPasserById()) == null || (passerByInfo = passerbyRecognitionResult.getPasserByInfo()) == null) {
            return null;
        }
        byte[] t = a42.t(bitmap);
        int i = 0;
        if (passerById.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.e("PasserbyDetectClient", "[parsePasserbyResult] no person layer", null);
            return new sqj(bitmap, t, new zqj(CollectionsKt.emptyList(), null));
        } else if (passerById.length != passerByInfo.length) {
            StringBuilder sb = new StringBuilder("[parsePasserbyResult] layers size is invalid:");
            sb.append(passerById.length);
            sb.append(", infoSize:");
            gf2.a(sb, passerByInfo.length, "PasserbyDetectClient", null);
            return null;
        } else {
            if (passerById.length == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                int i2 = passerById[0];
                int lastIndex = ArraysKt.getLastIndex(passerById);
                if (lastIndex != 0) {
                    IntIterator b = l65.b(1, lastIndex);
                    while (b.hasNext()) {
                        int i3 = passerById[b.nextInt()];
                        if (i2 < i3) {
                            i2 = i3;
                        }
                    }
                }
                int[] d = k17.d(t, i2 + 1);
                ArrayList arrayList = new ArrayList(passerById.length);
                int length = passerById.length;
                int i4 = 0;
                boolean z3 = false;
                while (i < length) {
                    int i5 = passerById[i];
                    int i6 = i4 + 1;
                    if (passerByInfo[i4] == 1) {
                        z3 = true;
                    }
                    int i7 = d[i4];
                    if (z3) {
                        str = "passerby";
                    } else {
                        str = "";
                    }
                    arrayList.add(new yqj(i7, i5, str));
                    i++;
                    z3 = false;
                    i4 = i6;
                }
                List list = CollectionsKt.toList(arrayList);
                kg8.e("PasserbyDetectClient", "[parsePasserbyResult] segmentLayer:" + list, null);
                return new sqj(bitmap, t, new zqj(list, null));
            }
            throw new NoSuchElementException();
        }
    }
}
